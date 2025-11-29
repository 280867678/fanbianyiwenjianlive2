package defpackage;

import android.content.res.Resources;

/* compiled from: DensityUtil.java */
/* renamed from: hn  reason: default package */
/* loaded from: classes2.dex */
public class hn {
    public float a = Resources.getSystem().getDisplayMetrics().density;

    public static float a(int i) {
        return i / Resources.getSystem().getDisplayMetrics().density;
    }

    public static int b(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public int a(float f) {
        return (int) ((f * this.a) + 0.5f);
    }
}
