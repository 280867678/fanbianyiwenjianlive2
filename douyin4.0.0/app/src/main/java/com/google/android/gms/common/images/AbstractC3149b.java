package com.google.android.gms.common.images;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.common.internal.C3214d;
import com.google.android.gms.internal.base.C3409j;

/* renamed from: com.google.android.gms.common.images.b */
/* loaded from: classes.dex */
public abstract class AbstractC3149b {

    /* renamed from: a */
    final C3150c f21404a;

    /* renamed from: b */
    protected int f21405b;

    /* renamed from: c */
    private int f21406c = 0;

    /* renamed from: d */
    private boolean f21407d = false;

    /* renamed from: e */
    private boolean f21408e = true;

    /* renamed from: f */
    private boolean f21409f = false;

    /* renamed from: g */
    private boolean f21410g = true;

    public AbstractC3149b(Uri uri, int i) {
        this.f21405b = 0;
        this.f21404a = new C3150c(uri);
        this.f21405b = i;
    }

    /* renamed from: a */
    protected abstract void mo21673a(Drawable drawable, boolean z, boolean z2, boolean z3);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m21677a(Context context, Bitmap bitmap, boolean z) {
        C3214d.m21578b(bitmap);
        mo21673a(new BitmapDrawable(context.getResources(), bitmap), z, false, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m21676a(Context context, C3409j jVar) {
        if (this.f21410g) {
            mo21673a(null, false, true, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m21675a(Context context, C3409j jVar, boolean z) {
        int i = this.f21405b;
        mo21673a(i != 0 ? context.getResources().getDrawable(i) : null, z, false, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final boolean m21674a(boolean z, boolean z2) {
        return this.f21408e && !z2 && !z;
    }
}
