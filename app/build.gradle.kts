plugins {
    id 'com.android.application'
    id 'org.jetbrains.kotlin.android'
    id 'kotlin-kapt' // 必须：用于数据库注解处理
}

android {
    namespace 'com.yuepeicheng.a202305100128.finalb2'
    compileSdk 34 // 建议使用较新SDK

    defaultConfig {
        applicationId "com.yuepeicheng.a202305100128.finalb2"
        minSdk 30 // 满足 Android 11 要求
        targetSdk 34
        versionCode 1
        versionName "1.0"
    }

    buildFeatures {
        viewBinding true // 开启ViewBinding，加分项
    }
}

dependencies {
    // 基础组件
    implementation 'androidx.core:core-ktx:1.10.1'
    implementation 'androidx.appcompat:appcompat:1.6.1'
    implementation 'com.google.android.material:material:1.9.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'

    // 导航组件 (用于管理 Fragment)
    implementation 'androidx.navigation:navigation-fragment-ktx:2.7.0'
    implementation 'androidx.navigation:navigation-ui-ktx:2.7.0'

    // Room 数据库 (核心功能)
    def room_version = "2.5.2"
    implementation "androidx.room:room-runtime:$room_version"
    implementation "androidx.room:room-ktx:$room_version"
    kapt "androidx.room:room-compiler:$room_version"

    // Retrofit (网络请求 - 必做项)
    implementation 'com.squareup.retrofit2:retrofit:2.9.0'
    implementation 'com.squareup.retrofit2:converter-gson:2.9.0'

    // Glide (图片加载)
    implementation 'com.github.bumptech.glide:glide:4.16.0'
}