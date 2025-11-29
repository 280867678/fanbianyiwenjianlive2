package com;

import java.io.IOException;
import java.util.List;

/* compiled from: ۢۢۢۢۖۖۖۢۖۢۢۢۖۖۖۖۖۢۖۖۢۖۖۢۖۖۖۖۖۢ */
/* renamed from: com.sH */
/* loaded from: classes6.dex */
public class C11481sH extends AbstractRunnableC2415ai {

    /* renamed from: b */
    public final /* synthetic */ int f39290b;

    /* renamed from: c */
    public final /* synthetic */ List f39291c;

    /* renamed from: d */
    public final /* synthetic */ boolean f39292d;

    /* renamed from: e */
    public final /* synthetic */ C11388qU f39293e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11481sH(C11388qU qUVar, String str, Object[] objArr, int i, List list, boolean z) {
        super(str, objArr);
        this.f39293e = qUVar;
        this.f39290b = i;
        this.f39291c = list;
        this.f39292d = z;
    }

    @Override // com.AbstractRunnableC2415ai
    /* renamed from: a */
    public void mo31154a() {
        C11388qU qUVar = this.f39293e;
        AbstractC5157fo foVar = qUVar.f38980j;
        int i = this.f39290b;
        if (((C5158fp) foVar) != null) {
            try {
                qUVar.f38987q.m55553a(i, EnumC8090mG.CANCEL);
                synchronized (this.f39293e) {
                    this.f39293e.f38989s.remove(Integer.valueOf(this.f39290b));
                }
            } catch (IOException unused) {
            }
        } else {
            throw null;
        }
    }
}
