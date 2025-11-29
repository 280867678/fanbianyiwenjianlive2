package com.vivo.push.p422e;

import java.util.ArrayList;

/* renamed from: com.vivo.push.e.a */
/* loaded from: classes2.dex */
public class TestManager {

    /* renamed from: a */
    private static String[] f19155a = {"com.vivo.pushservice", "com.vivo.pushdemo.test", "com.vivo.sdk.test", "com.vivo.hybrid"};

    /* renamed from: c */
    private static volatile TestManager f19156c = null;

    /* renamed from: b */
    private ArrayList<String> f19157b;

    /* renamed from: a */
    public static TestManager m5280a() {
        if (f19156c == null) {
            synchronized (TestManager.class) {
                if (f19156c == null) {
                    f19156c = new TestManager();
                }
            }
        }
        return f19156c;
    }

    private TestManager() {
        this.f19157b = null;
        this.f19157b = new ArrayList<>();
    }

    /* renamed from: b */
    public final ArrayList<String> m5279b() {
        return new ArrayList<>(this.f19157b);
    }

    /* renamed from: c */
    public final boolean m5278c() {
        ArrayList<String> arrayList = this.f19157b;
        return (arrayList == null || arrayList.size() == 0) ? false : true;
    }
}
