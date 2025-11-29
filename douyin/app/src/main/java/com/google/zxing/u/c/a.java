package com.google.zxing.u.c;

import com.google.zxing.l;

/* compiled from: AlignmentPattern.java */
/* loaded from: classes2.dex */
public final class a extends l {

    /* renamed from: c  reason: collision with root package name */
    private final float f7703c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(float f, float f2, float f3) {
        super(f, f2);
        this.f7703c = f3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(float f, float f2, float f3) {
        if (Math.abs(f2 - b()) > f || Math.abs(f3 - a()) > f) {
            return false;
        }
        float abs = Math.abs(f - this.f7703c);
        return abs <= 1.0f || abs <= this.f7703c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a b(float f, float f2, float f3) {
        return new a((a() + f2) / 2.0f, (b() + f) / 2.0f, (this.f7703c + f3) / 2.0f);
    }
}
