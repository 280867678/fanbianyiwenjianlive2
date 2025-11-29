package com;

import java.io.IOException;

/* compiled from: ۖۖۢۢۖۖۢۢۢۢۖۢۢۢۖۖۢۖۖۢۢۢۖۢۖۢۖۖۢۢ */
/* renamed from: com.rx */
/* loaded from: classes6.dex */
public class C11470rx extends AbstractRunnableC2415ai {

    /* renamed from: b */
    public final /* synthetic */ boolean f39222b;

    /* renamed from: c */
    public final /* synthetic */ int f39223c;

    /* renamed from: d */
    public final /* synthetic */ int f39224d;

    /* renamed from: e */
    public final /* synthetic */ C4549eC f39225e;

    /* renamed from: f */
    public final /* synthetic */ C11388qU f39226f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11470rx(C11388qU qUVar, String str, Object[] objArr, boolean z, int i, int i2, C4549eC eCVar) {
        super(str, objArr);
        this.f39226f = qUVar;
        this.f39222b = z;
        this.f39223c = i;
        this.f39224d = i2;
        this.f39225e = eCVar;
    }

    @Override // com.AbstractRunnableC2415ai
    /* renamed from: a */
    public void mo31154a() {
        try {
            this.f39226f.m33694a(this.f39222b, this.f39223c, this.f39224d, this.f39225e);
        } catch (IOException unused) {
        }
    }
}
