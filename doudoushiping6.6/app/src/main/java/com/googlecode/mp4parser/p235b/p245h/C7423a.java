package com.googlecode.mp4parser.p235b.p245h;

import com.googlecode.mp4parser.p228a.AbstractC7232a;
import com.googlecode.mp4parser.p235b.AbstractC7318b;
import com.one.cucumber.entity.event.WatchPreEvent;
import com.p117c.p118a.p119a.C3858bk;

/* renamed from: com.googlecode.mp4parser.b.h.a */
/* loaded from: classes4.dex */
public class C7423a extends AbstractC7318b {
    public C7423a() {
        super(C3858bk.f11338b);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: w */
    public byte[] mo45268w() {
        return new byte[]{-94, 57, 79, 82, 90, -101, 79, WatchPreEvent.NO_CHIOCE, -94, 68, 108, 66, 124, 100, -115, -12};
    }

    /* renamed from: m */
    public int m45284m() {
        return this.f24396a;
    }

    /* renamed from: c */
    public void m45287c(int i) {
        this.f24396a = i;
    }

    /* renamed from: n */
    public int m45283n() {
        return this.f24397b;
    }

    /* renamed from: d */
    public void m45286d(int i) {
        this.f24397b = i;
    }

    /* renamed from: o */
    public byte[] m45282o() {
        return this.f24398c;
    }

    /* renamed from: a */
    public void m45289a(byte[] bArr) {
        this.f24398c = bArr;
    }

    @Override // com.googlecode.mp4parser.p235b.AbstractC7318b
    @AbstractC7232a
    /* renamed from: k */
    public boolean mo45285k() {
        return (mo45084o_() & 1) > 0;
    }

    @AbstractC7232a
    /* renamed from: b */
    public void m45288b(boolean z) {
        if (z) {
            mo45088b(mo45084o_() | 1);
        } else {
            mo45088b(mo45084o_() & 16777214);
        }
    }
}
