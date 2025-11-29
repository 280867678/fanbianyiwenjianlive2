package com;

import android.graphics.Bitmap;

/* compiled from: ۢۢۢۢۖۢۖۖۖۖۖۖۢۢۖۖۢۢۢۖۖۢۖۢۢۖۢۖۢۖ */
/* renamed from: com.rM */
/* loaded from: classes6.dex */
public final class C11433rM implements AbstractC11202oz {

    /* renamed from: a */
    public final C11434rN f39146a;

    /* renamed from: b */
    public int f39147b;

    /* renamed from: c */
    public Bitmap.Config f39148c;

    public C11433rM(C11434rN rNVar) {
        this.f39146a = rNVar;
    }

    @Override // com.AbstractC11202oz
    /* renamed from: a */
    public void mo33572a() {
        this.f39146a.m43622a(this);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C11433rM)) {
            return false;
        }
        C11433rM rMVar = (C11433rM) obj;
        return this.f39147b == rMVar.f39147b && C12065tH.m31481b(this.f39148c, rMVar.f39148c);
    }

    public int hashCode() {
        int i = this.f39147b * 31;
        Bitmap.Config config = this.f39148c;
        return i + (config != null ? config.hashCode() : 0);
    }

    public String toString() {
        return C11435rO.m33567a(this.f39147b, this.f39148c);
    }
}
