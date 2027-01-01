# JKAADP Supabase setup

This repository includes a starter schema for public app content only.

## 1. Create a Supabase project
Create a project in the Supabase dashboard and keep its credentials private.

## 2. Create the tables and security policies
Open **SQL Editor**, paste the contents of `supabase/schema.sql`, and run it.

## 3. Android configuration
The Android client will need the project URL and the publishable/anon key.
Do not commit real credentials to GitHub. Do not put a service-role key in an APK.

## 4. Administrator access
Create administrator accounts using Supabase Auth. Assign the `role=admin`
claim in trusted server-side app metadata only. Never let a client app assign
itself this role.

## Scope and privacy
The schema contains public announcements and public documents only. It does
not provide a political membership-registration database or store political
affiliation or membership records. Review applicable privacy and data-protection
requirements before publishing any personal information.
