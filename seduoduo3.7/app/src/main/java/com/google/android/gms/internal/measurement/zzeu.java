package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzeu {
    /* renamed from: a */
    public static int m23850a(int i) {
        return (int) (Integer.rotateLeft((int) (i * (-862048943)), 15) * 461845907);
    }

    /* renamed from: a */
    public static int m23849a(Object obj) {
        return m23850a(obj == null ? 0 : obj.hashCode());
    }
}
