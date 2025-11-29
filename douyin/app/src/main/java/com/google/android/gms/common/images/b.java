package com.google.android.gms.common.images;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.common.internal.d;
import com.google.android.gms.internal.base.j;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    final c f5962a;

    /* renamed from: c  reason: collision with root package name */
    protected int f5964c;

    /* renamed from: b  reason: collision with root package name */
    private int f5963b = 0;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5965d = false;
    private boolean e = true;
    private boolean f = false;
    private boolean g = true;

    public b(Uri uri, int i) {
        this.f5964c = 0;
        this.f5962a = new c(uri);
        this.f5964c = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(Context context, Bitmap bitmap, boolean z) {
        d.a(bitmap);
        a(new BitmapDrawable(context.getResources(), bitmap), z, false, true);
    }

    protected abstract void a(Drawable drawable, boolean z, boolean z2, boolean z3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(Context context, j jVar) {
        if (this.g) {
            a(null, false, true, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(Context context, j jVar, boolean z) {
        int i = this.f5964c;
        a(i != 0 ? context.getResources().getDrawable(i) : null, z, false, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean a(boolean z, boolean z2) {
        return this.e && !z2 && !z;
    }
}
