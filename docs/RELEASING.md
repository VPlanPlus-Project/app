# Releasing

To create a new release for VPlanPlus, you need to create a branch for the specific channel:

- production - Public Release in the AppStore or Google Play Store
- open - Open testing channel, currently only available for Android
- closed - Closed testing channel - not much used, but can be used for internal testing
- internal - Internal testing channel, bleeding edge, only for developers and testers. Also used for iOS TestFlight builds.

Then, check out, which issues should be merged into your channel. The approved release track is set
as a property in each issues project card. Merge them in order with their issue-ID. also, make sure
that - unless already in main - also branches from higher release channels are included.
Then, update the ApplicationConfig.kt file in the build-logic module and set your build number and
channel. NEVER reuse a build ID, they are unique. We are using an extended version of semver,
including a fourth digit named build, which can be incremented if nothing about the app changed but
the build process was changed after a problem occurred.

Commit this change with the commit message `NOTICKET Version v<YOUR VERSION>`. Do not push this
branch. Instead, create and push a tag with the same name as the version (e.g.
`v0.4.19.4-internal`). This kicks off the right build pipeline for the specific channel.

## Android

Android Apps have a release name (which is the same as the created tag) and a build number, an
integer that gets calculated. Google Play Console accepts a lower version number if it targets a
different channel.

## iOS

iOS Apps also have a release name, but their release number is just a counter because Apple does not
accept a lower version number than the highest one uploaded. Thus, version numbers are handled by
Fastlane instead.
To keep things consistent, only one channel can build and publish at the same time.
