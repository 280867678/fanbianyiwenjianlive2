package com.wilbur.clingdemo;

import java.net.InetAddress;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes3.dex */
public class Application extends android.app.Application {
    private static String hostAddress;
    private static String hostName;
    private static InetAddress inetAddress;
    private static Application sBeyondApplication;
    private ExecutorService mThreadPool = Executors.newCachedThreadPool();

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        sBeyondApplication = this;
    }

    public static void setLocalIpAddress(InetAddress inetAddress2) {
        inetAddress = inetAddress2;
    }

    public static InetAddress getLocalIpAddress() {
        return inetAddress;
    }

    public static String getHostAddress() {
        return hostAddress;
    }

    public static void setHostAddress(String str) {
        hostAddress = str;
    }

    public static String getHostName() {
        return hostName;
    }

    public static void setHostName(String str) {
        hostName = str;
    }

    public static synchronized Application getApplication() {
        Application application;
        synchronized (Application.class) {
            application = sBeyondApplication;
        }
        return application;
    }
}
