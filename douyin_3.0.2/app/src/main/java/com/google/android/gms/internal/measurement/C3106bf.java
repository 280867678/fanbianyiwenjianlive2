package com.google.android.gms.internal.measurement;

import android.os.Binder;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.bf */
/* loaded from: classes.dex */
public final /* synthetic */ class C3106bf {
    /* renamed from: a */
    public static <V> V m18166a(AbstractC3105be<V> beVar) {
        try {
            return beVar.mo18165a();
        } catch (SecurityException unused) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return beVar.mo18165a();
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
    }
}
