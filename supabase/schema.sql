-- JKAADP public content database
-- Run in Supabase SQL Editor. This schema intentionally excludes membership,
-- political affiliation, and other sensitive personal registration records.

create table if not exists public.announcements (
  id uuid primary key default gen_random_uuid(),
  title text not null check (char_length(title) between 1 and 160),
  body text not null check (char_length(body) <= 10000),
  published_at timestamptz not null default now(),
  is_published boolean not null default false,
  created_at timestamptz not null default now(),
  updated_at timestamptz not null default now()
);

create table if not exists public.public_documents (
  id uuid primary key default gen_random_uuid(),
  title text not null check (char_length(title) between 1 and 160),
  description text not null default '' check (char_length(description) <= 2000),
  file_url text not null,
  published_at timestamptz not null default now(),
  is_published boolean not null default false,
  created_at timestamptz not null default now()
);

alter table public.announcements enable row level security;
alter table public.public_documents enable row level security;

drop policy if exists "Anyone can read published announcements" on public.announcements;
create policy "Anyone can read published announcements"
on public.announcements for select
to anon, authenticated
using (is_published = true);

drop policy if exists "Admins manage announcements" on public.announcements;
create policy "Admins manage announcements"
on public.announcements for all
to authenticated
using ((auth.jwt() -> 'app_metadata' ->> 'role') = 'admin')
with check ((auth.jwt() -> 'app_metadata' ->> 'role') = 'admin');

drop policy if exists "Anyone can read published documents" on public.public_documents;
create policy "Anyone can read published documents"
on public.public_documents for select
to anon, authenticated
using (is_published = true);

drop policy if exists "Admins manage public documents" on public.public_documents;
create policy "Admins manage public documents"
on public.public_documents for all
to authenticated
using ((auth.jwt() -> 'app_metadata' ->> 'role') = 'admin')
with check ((auth.jwt() -> 'app_metadata' ->> 'role') = 'admin');

create index if not exists announcements_published_at_idx
on public.announcements (published_at desc) where is_published = true;

create index if not exists public_documents_published_at_idx
on public.public_documents (published_at desc) where is_published = true;

-- Do not place a Supabase service-role key in the Android app.
