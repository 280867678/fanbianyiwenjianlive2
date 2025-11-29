package com.tencent.cos.xml.common;

/* loaded from: classes2.dex */
public class VersionInfo {
    public static final String platform = "cos-android-sdk-5.6.0";
    public static final String platformQuic = "cos-android-quic-sdk-5.6.0";
    public static final int version = 50600;

    public static String getQuicUserAgent() {
        return platformQuic;
    }

    public static String getUserAgent() {
        return platform;
    }
}
