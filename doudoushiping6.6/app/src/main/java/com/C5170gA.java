package com;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import arm.ef;

/* compiled from: ۢۖۢۢۖۢۖۖۖۢۖۢۖۢۢۢۖۖۢۖۢۖۢۖۖۖۢۖۖۖ */
/* renamed from: com.gA */
/* loaded from: classes6.dex */
public class C5170gA extends ef<Bitmap> {

    /* renamed from: d */
    public final Handler f15380d;

    /* renamed from: e */
    public final int f15381e;

    /* renamed from: f */
    public final long f15382f;

    /* renamed from: g */
    public Bitmap f15383g;

    public C5170gA(Handler handler, int i, long j) {
        this.f15380d = handler;
        this.f15381e = i;
        this.f15382f = j;
    }

    /* renamed from: a */
    public void m52392a(Drawable drawable) {
        this.f15383g = null;
    }

    /* renamed from: a */
    public void m52391a(Object obj, AbstractC7654iT iTVar) {
        this.f15383g = (Bitmap) obj;
        this.f15380d.sendMessageAtTime(this.f15380d.obtainMessage(1, this), this.f15382f);
    }
}
