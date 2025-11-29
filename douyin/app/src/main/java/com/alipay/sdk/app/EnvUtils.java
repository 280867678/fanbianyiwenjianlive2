package com.alipay.sdk.app;

/* loaded from: classes.dex */
public class EnvUtils {

    /* renamed from: a  reason: collision with root package name */
    private static EnvEnum f3132a = EnvEnum.ONLINE;

    /* loaded from: classes.dex */
    public enum EnvEnum {
        ONLINE,
        SANDBOX
    }

    public static void a(EnvEnum envEnum) {
        f3132a = envEnum;
    }

    public static boolean b() {
        return f3132a == EnvEnum.SANDBOX;
    }

    public static EnvEnum a() {
        return f3132a;
    }
}
