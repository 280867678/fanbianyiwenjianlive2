package com.google.android.gms.common.images;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.common.internal.C2851d;
import com.google.android.gms.internal.base.C3046j;

/* renamed from: com.google.android.gms.common.images.b */
/* loaded from: classes.dex */
public abstract class AbstractC2786b {

    /* renamed from: a */
    final C2787c f19378a;

    /* renamed from: b */
    protected int f19379b;

    /* renamed from: c */
    private int f19380c = 0;

    /* renamed from: d */
    private boolean f19381d = false;

    /* renamed from: e */
    private boolean f19382e = true;

    /* renamed from: f */
    private boolean f19383f = false;

    /* renamed from: g */
    private boolean f19384g = true;

    public AbstractC2786b(Uri uri, int i) {
        this.f19379b = 0;
        this.f19378a = new C2787c(uri);
        this.f19379b = i;
    }

    /* renamed from: a */
    protected abstract void mo19088a(Drawable drawable, boolean z, boolean z2, boolean z3);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m19092a(Context context, Bitmap bitmap, boolean z) {
        C2851d.m18993b(bitmap);
        mo19088a(new BitmapDrawable(context.getResources(), bitmap), z, false, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m19091a(Context context, C3046j jVar) {
        if (this.f19384g) {
            mo19088a(null, false, true, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m19090a(Context context, C3046j jVar, boolean z) {
        int i = this.f19379b;
        mo19088a(i != 0 ? context.getResources().getDrawable(i) : null, z, false, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final boolean m19089a(boolean z, boolean z2) {
        return this.f19382e && !z2 && !z;
    }
}
