package uk.p361co.senab.photoview.p364c;

import android.content.Context;
import android.os.Build;

/* renamed from: uk.co.senab.photoview.c.d */
/* loaded from: classes2.dex */
public abstract class ScrollerProxy {
    /* renamed from: a */
    public abstract void mo70a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10);

    /* renamed from: a */
    public abstract void mo68a(boolean z);

    /* renamed from: a */
    public abstract boolean mo71a();

    /* renamed from: b */
    public abstract boolean mo67b();

    /* renamed from: c */
    public abstract int mo66c();

    /* renamed from: d */
    public abstract int mo65d();

    /* renamed from: a */
    public static ScrollerProxy m69a(Context context) {
        if (Build.VERSION.SDK_INT < 9) {
            return new PreGingerScroller(context);
        }
        if (Build.VERSION.SDK_INT < 14) {
            return new GingerScroller(context);
        }
        return new IcsScroller(context);
    }
}
