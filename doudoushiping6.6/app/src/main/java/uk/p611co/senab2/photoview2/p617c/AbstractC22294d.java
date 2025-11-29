package uk.p611co.senab2.photoview2.p617c;

import android.content.Context;
import android.os.Build;

/* renamed from: uk.co.senab2.photoview2.c.d */
/* loaded from: classes.dex */
public abstract class AbstractC22294d {
    /* renamed from: a */
    public abstract void mo52a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10);

    /* renamed from: a */
    public abstract void mo50a(boolean z);

    /* renamed from: a */
    public abstract boolean mo53a();

    /* renamed from: b */
    public abstract boolean mo49b();

    /* renamed from: c */
    public abstract int mo48c();

    /* renamed from: d */
    public abstract int mo47d();

    /* renamed from: a */
    public static AbstractC22294d m51a(Context context) {
        if (Build.VERSION.SDK_INT < 9) {
            return new C22293c(context);
        }
        if (Build.VERSION.SDK_INT < 14) {
            return new C22291a(context);
        }
        return new C22292b(context);
    }
}
