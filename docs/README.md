# Using the local module

Depend on `project(":hintrelay")` as in the example app. Pass a public project key and a localized label to the trigger.

```kotlin
val project = HintRelayProject("example")
FeedbackButton(project, "Feedback") { destination ->
    // Open the host application's feedback form.
}
```

For a View hierarchy use `feedbackButton(context, project, label, onOpen)`. Never include a privileged token in an Android build.

Before a Maven Central release, verify the namespace, license, signing setup and compatibility. Review changes weekly and tag semantic versions only after validation.

Compose UI 1.13.1 requires Android SDK 37.1 or later for compilation. The minimum runtime API level remains 24.
