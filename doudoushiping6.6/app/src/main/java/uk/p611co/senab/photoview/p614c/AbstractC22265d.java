package uk.p611co.senab.photoview.p614c;

import android.content.Context;
import android.os.Build;

/* renamed from: uk.co.senab.photoview.c.d */
/* loaded from: classes.dex */
public abstract class AbstractC22265d {
    /* renamed from: a */
    public abstract void mo125a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10);

    /* renamed from: a */
    public abstract void mo123a(boolean z);

    /* renamed from: a */
    public abstract boolean mo126a();

    /* renamed from: b */
    public abstract boolean mo122b();

    /* renamed from: c */
    public abstract int mo121c();

    /* renamed from: d */
    public abstract int mo120d();

    /* renamed from: a */
    public static AbstractC22265d m124a(Context context) {
        if (Build.VERSION.SDK_INT < 9) {
            return new C22264c(context);
        }
        if (Build.VERSION.SDK_INT < 14) {
            return new C22262a(context);
        }
        return new C22263b(context);
    }
}
