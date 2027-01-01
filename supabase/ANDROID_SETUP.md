# JKAADP Supabase public content connection

The Android Updates screen reads published rows from the Supabase `announcements` table.

## Configure local builds
Add these entries to your local, untracked `~/.gradle/gradle.properties` file (or project-local `gradle.properties`, which must not be committed):

```properties
SUPABASE_URL=https://YOUR_PROJECT_REF.supabase.co
SUPABASE_PUBLISHABLE_KEY=YOUR_SUPABASE_PUBLISHABLE_OR_ANON_KEY
```

Then build the Android app. The app uses only the public publishable/anon key. Never put a service-role key or database password in the APK.

## Database
Run `supabase/schema.sql` in Supabase SQL Editor. The Updates screen displays only rows where `is_published = true`.

## Security boundary
This connection is for public announcements only. It does not collect, transmit, or store political membership/affiliation records. Administrator publishing must use Supabase Auth with the server-managed `app_metadata.role=admin` claim described in the schema README.
