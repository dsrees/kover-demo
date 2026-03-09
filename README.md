## About

This is a sample app which reproduces [Kover issue 772](https://github.com/Kotlin/kotlinx-kover/issues/772)


### Project Structure
This is a Kotlin Multiplatform project targeting Android, iOS.

* [/kover-demo-android](./composeApp/src) contains the Android applications.

* [/kover-demo-ios](./iosApp/iosApp) contains the iOS applications.

* [/kover-demo-shared](./kover-demo-shared/src) contains a sqdelight db

* [/kover-demo-lib](./kover-demo-lib/src) represents a library module shared depends on.
    

### Reproduce the Issue

View `./build.gradle.kts` and uncomment the `apply<KoverGradlePlugin>` block. Then attempting to sync this project will produce the error:

```
org.gradle.api.internal.tasks.DefaultTaskContainer$TaskCreationException: Could not create task ':kover-demo-shared:testAndroidHostTest'.
	at org.gradle.api.internal.tasks.DefaultTaskContainer.taskCreationException(DefaultTaskContainer.java:729)
	at org.gradle.api.internal.tasks.DefaultTaskContainer.access$600(DefaultTaskContainer.java:78)
	at org.gradle.api.internal.tasks.DefaultTaskContainer$TaskCreatingProvider.domainObjectCreationException(DefaultTaskContainer.java:721)
	at org.gradle.api.internal.DefaultNamedDomainObjectCollection$AbstractDomainObjectCreatingProvider.tryCreate(DefaultNamedDomainObjectCollection.java:1014)
	at org.gradle.api.internal.tasks.DefaultTaskContainer$TaskCreatingProvider.access$1401(DefaultTaskContainer.java:668)
	at org.gradle.api.internal.tasks.DefaultTaskContainer$TaskCreatingProvider$1.run(DefaultTaskContainer.java:694)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$1.execute(DefaultBuildOperationRunner.java:30)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$1.execute(DefaultBuildOperationRunner.java:27)
```


