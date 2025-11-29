package com.google.android.exoplayer2.util;

import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.vb */
/* loaded from: classes6.dex */
public final class C1959vb {
    public static boolean OooO00o;
    public static boolean OooO0O0;

    public static synchronized void OooO00o() {
        synchronized (C1959vb.class) {
            if (!OooO00o) {
                try {
                    C1922ua.OooO0OO(Class.forName("com.flurry.android.bridge.FlurryBridgeModule"));
                } catch (ClassNotFoundException | NoClassDefFoundError unused) {
                    C1779qa.OooO0OO(3, "FlurrySDK", "Ads module not available");
                }
                OooO00o = true;
            }
        }
    }

    public static synchronized void OooO0O0(Context context) {
        synchronized (C1959vb.class) {
            C1922ua.OooO0Oo(context);
        }
    }

    public static synchronized void OooO0OO(List<AbstractC1632m8> list) {
        synchronized (C1959vb.class) {
            if (!OooO0O0) {
                if (list != null) {
                    Iterator<AbstractC1632m8> it = list.iterator();
                    while (it.hasNext()) {
                        C1922ua.OooO0O0((AbstractC1958va) it.next());
                    }
                }
                OooO0O0 = true;
            }
        }
    }
}
