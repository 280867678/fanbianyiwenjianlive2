package com;

import android.graphics.drawable.Drawable;
import arm.jf;

/* compiled from: ۖۢۢۢۢۢۢۖۖۖۖۖۖۢۖۢۖۢۖۖۖۖۢۢۢۖۖۢۢۢ */
/* renamed from: com.dJ */
/* loaded from: classes6.dex */
public abstract class AbstractC4370dJ<T> implements jf<T> {

    /* renamed from: a */
    public final int f12818a;

    /* renamed from: b */
    public final int f12819b;

    /* renamed from: c */
    public AbstractC2398aR f12820c;

    public AbstractC4370dJ() {
        if (C12065tH.m31489a(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            this.f12818a = Integer.MIN_VALUE;
            this.f12819b = Integer.MIN_VALUE;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
    }

    /* renamed from: a */
    public void m55994a() {
    }

    /* renamed from: a */
    public final void m55993a(AbstractC2398aR aRVar) {
        this.f12820c = aRVar;
    }

    /* renamed from: a */
    public final void m55992a(AbstractC2399aS aSVar) {
    }

    /* renamed from: b */
    public void m55991b() {
    }

    /* renamed from: b */
    public void m55990b(Drawable drawable) {
    }

    /* renamed from: b */
    public final void m55989b(AbstractC2399aS aSVar) {
        aSVar.m67795a(this.f12818a, this.f12819b);
    }

    /* renamed from: c */
    public final AbstractC2398aR m55988c() {
        return this.f12820c;
    }

    /* renamed from: c */
    public void m55987c(Drawable drawable) {
    }

    /* renamed from: d */
    public void m55986d() {
    }
}
