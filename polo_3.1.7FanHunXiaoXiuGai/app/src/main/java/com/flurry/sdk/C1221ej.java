package com.flurry.sdk;

import android.content.Context;
import com.flurry.android.FlurryModule;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.flurry.sdk.ej */
/* loaded from: classes.dex */
public final class C1221ej {

    /* renamed from: a */
    public static boolean f2777a;

    /* renamed from: b */
    public static boolean f2778b;

    /* renamed from: a */
    public static synchronized void m19483a() {
        synchronized (C1221ej.class) {
            if (!f2777a) {
                try {
                    C1154db.m19581a((Class<? extends AbstractC1155dc>) Class.forName("com.flurry.android.bridge.FlurryBridgeModule"));
                } catch (ClassNotFoundException | NoClassDefFoundError unused) {
                    C1150cy.m19609a(3, "FlurrySDK", "Ads module not available");
                }
                f2777a = true;
            }
        }
    }

    /* renamed from: b */
    public static synchronized void m19480b() {
        synchronized (C1221ej.class) {
            C1154db.m19584a();
            C1154db.m19579b();
            f2777a = false;
            f2778b = false;
        }
    }

    /* renamed from: a */
    public static synchronized void m19482a(Context context) {
        synchronized (C1221ej.class) {
            C1154db.m19578b(context);
        }
    }

    /* renamed from: a */
    public static synchronized void m19481a(List<FlurryModule> list) {
        synchronized (C1221ej.class) {
            if (!f2778b) {
                if (list != null) {
                    Iterator<FlurryModule> it = list.iterator();
                    while (it.hasNext()) {
                        C1154db.m19582a((AbstractC1155dc) it.next());
                    }
                }
                f2778b = true;
            }
        }
    }
}
