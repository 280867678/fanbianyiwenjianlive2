package com.flurry.sdk;

import android.content.Context;
import com.flurry.android.FlurryModule;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ej {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f1975a;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f1976b;

    public static synchronized void a() {
        synchronized (ej.class) {
            if (!f1975a) {
                try {
                    db.a((Class<? extends dc>) Class.forName("com.flurry.android.bridge.FlurryBridgeModule"));
                } catch (ClassNotFoundException | NoClassDefFoundError unused) {
                    cy.a(3, "FlurrySDK", "Ads module not available");
                }
                f1975a = true;
            }
        }
    }

    public static synchronized void b() {
        synchronized (ej.class) {
            db.a();
            db.b();
            f1975a = false;
            f1976b = false;
        }
    }

    public static synchronized void a(Context context) {
        synchronized (ej.class) {
            db.b(context);
        }
    }

    public static synchronized void a(List<FlurryModule> list) {
        synchronized (ej.class) {
            if (!f1976b) {
                if (list != null) {
                    Iterator<FlurryModule> it = list.iterator();
                    while (it.hasNext()) {
                        db.a((dc) it.next());
                    }
                }
                f1976b = true;
            }
        }
    }
}
