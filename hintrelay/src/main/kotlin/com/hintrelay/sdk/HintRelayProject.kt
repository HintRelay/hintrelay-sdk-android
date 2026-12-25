package com.hintrelay.sdk

/** A public project destination. Never pass a privileged service credential. */
class HintRelayProject(projectKey: String) {
    val projectKey = projectKey.trim()

    init {
        require(this.projectKey.isNotEmpty()) { "A project key is required." }
    }
}
