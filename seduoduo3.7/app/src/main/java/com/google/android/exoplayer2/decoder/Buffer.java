package com.google.android.exoplayer2.decoder;

import com.lody.virtual.remote.InstalledAppInfo;

/* loaded from: classes.dex */
public abstract class Buffer {

    /* renamed from: a */
    public int f14826a;

    /* renamed from: b */
    public final void m29599b(int i) {
        this.f14826a = i | this.f14826a;
    }

    /* renamed from: c */
    public void mo26949c() {
        this.f14826a = 0;
    }

    /* renamed from: d */
    public final boolean m29597d() {
        return m29596d(InstalledAppInfo.FLAG_XPOSED_MODULE);
    }

    /* renamed from: e */
    public final boolean m29595e() {
        return m29596d(Integer.MIN_VALUE);
    }

    /* renamed from: f */
    public final boolean m29593f() {
        return m29596d(4);
    }

    /* renamed from: g */
    public final boolean m29592g() {
        return m29596d(1);
    }

    /* renamed from: c */
    public final void m29598c(int i) {
        this.f14826a = (~i) & this.f14826a;
    }

    /* renamed from: d */
    public final boolean m29596d(int i) {
        return (this.f14826a & i) == i;
    }

    /* renamed from: e */
    public final void m29594e(int i) {
        this.f14826a = i;
    }
}
