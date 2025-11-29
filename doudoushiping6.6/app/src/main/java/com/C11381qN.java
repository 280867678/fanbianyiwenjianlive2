package com;

import java.io.IOException;

/* compiled from: ۖۖۢۢۖۢۖۢۖۖۢۢۢۖۖۖۖۢۢۖۢۢۢۢۖۢۖۢۖۢ */
/* renamed from: com.qN */
/* loaded from: classes6.dex */
public class C11381qN extends AbstractRunnableC2415ai {

    /* renamed from: b */
    public final /* synthetic */ int f38952b;

    /* renamed from: c */
    public final /* synthetic */ long f38953c;

    /* renamed from: d */
    public final /* synthetic */ C11388qU f38954d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11381qN(C11388qU qUVar, String str, Object[] objArr, int i, long j) {
        super(str, objArr);
        this.f38954d = qUVar;
        this.f38952b = i;
        this.f38953c = j;
    }

    @Override // com.AbstractRunnableC2415ai
    /* renamed from: a */
    public void mo31154a() {
        try {
            this.f38954d.f38987q.m55554a(this.f38952b, this.f38953c);
        } catch (IOException unused) {
        }
    }
}
