package com;

import java.io.IOException;

/* compiled from: ۢۖۢۢۖۢۖۢۖۢۢۢۢۖۖۖۢۖۢۢۢۖۖۢۢۢۖۖۢۢ */
/* renamed from: com.qM */
/* loaded from: classes6.dex */
public class C11380qM extends AbstractRunnableC2415ai {

    /* renamed from: b */
    public final /* synthetic */ int f38949b;

    /* renamed from: c */
    public final /* synthetic */ EnumC8090mG f38950c;

    /* renamed from: d */
    public final /* synthetic */ C11388qU f38951d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11380qM(C11388qU qUVar, String str, Object[] objArr, int i, EnumC8090mG mGVar) {
        super(str, objArr);
        this.f38951d = qUVar;
        this.f38949b = i;
        this.f38950c = mGVar;
    }

    @Override // com.AbstractRunnableC2415ai
    /* renamed from: a */
    public void mo31154a() {
        try {
            C11388qU qUVar = this.f38951d;
            qUVar.f38987q.m55553a(this.f38949b, this.f38950c);
        } catch (IOException unused) {
        }
    }
}
