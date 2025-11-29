package com;

import java.io.IOException;

/* compiled from: ۖۢۢۢۖۢۖۖۢۢۖۢۢۢۢۖۖۢۢۖۢۢۖۢۖۖۢۖۢۖ */
/* renamed from: com.td */
/* loaded from: classes6.dex */
public class C12157td extends AbstractRunnableC2415ai {

    /* renamed from: b */
    public final /* synthetic */ int f41238b;

    /* renamed from: c */
    public final /* synthetic */ C13445tf f41239c;

    /* renamed from: d */
    public final /* synthetic */ int f41240d;

    /* renamed from: e */
    public final /* synthetic */ boolean f41241e;

    /* renamed from: f */
    public final /* synthetic */ C11388qU f41242f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12157td(C11388qU qUVar, String str, Object[] objArr, int i, C13445tf tfVar, int i2, boolean z) {
        super(str, objArr);
        this.f41242f = qUVar;
        this.f41238b = i;
        this.f41239c = tfVar;
        this.f41240d = i2;
        this.f41241e = z;
    }

    @Override // com.AbstractRunnableC2415ai
    /* renamed from: a */
    public void mo31154a() {
        try {
            AbstractC5157fo foVar = this.f41242f.f38980j;
            C13445tf tfVar = this.f41239c;
            int i = this.f41240d;
            if (((C5158fp) foVar) != null) {
                tfVar.skip(i);
                this.f41242f.f38987q.m55553a(this.f41238b, EnumC8090mG.CANCEL);
                synchronized (this.f41242f) {
                    this.f41242f.f38989s.remove(Integer.valueOf(this.f41238b));
                }
                return;
            }
            throw null;
        } catch (IOException unused) {
        }
    }
}
