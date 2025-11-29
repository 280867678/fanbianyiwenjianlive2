package com.bytedance.pangle.log;

/* loaded from: classes7.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile a f956a;

    public static a a() {
        if (f956a == null) {
            synchronized (a.class) {
                f956a = new a();
            }
        }
        return f956a;
    }

    private a() {
    }

    public static void b() {
        ZeusLogger.d("Zeus/DefaultReporterImpl", "skip default report");
    }
}
