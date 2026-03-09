import SwiftUI
import KoverDemoShared

@main
struct iOSApp: App {
    
    init() {
        AppStartup.shared.start()
    }
    
    var body: some Scene {
        WindowGroup {
            VStack(spacing: 0) {
                Text("Hello, World!")
            }

        }
    }
}
