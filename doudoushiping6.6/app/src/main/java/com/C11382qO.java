package com;

import java.io.IOException;
import java.util.List;

/* compiled from: ۖۖۢۢۖۖۢۖۖۖۢۢۢۖۢۖۖۖۢۢۖۢۢۖۢۖۖۢۖۢ */
/* renamed from: com.qO */
/* loaded from: classes6.dex */
public class C11382qO extends AbstractRunnableC2415ai {

    /* renamed from: b */
    public final /* synthetic */ int f38955b;

    /* renamed from: c */
    public final /* synthetic */ List f38956c;

    /* renamed from: d */
    public final /* synthetic */ C11388qU f38957d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11382qO(C11388qU qUVar, String str, Object[] objArr, int i, List list) {
        super(str, objArr);
        this.f38957d = qUVar;
        this.f38955b = i;
        this.f38956c = list;
    }

    @Override // com.AbstractRunnableC2415ai
    /* renamed from: a */
    public void mo31154a() {
        C11388qU qUVar = this.f38957d;
        AbstractC5157fo foVar = qUVar.f38980j;
        int i = this.f38955b;
        if (((C5158fp) foVar) != null) {
            try {
                qUVar.f38987q.m55553a(i, EnumC8090mG.CANCEL);
                synchronized (this.f38957d) {
                    this.f38957d.f38989s.remove(Integer.valueOf(this.f38955b));
                }
            } catch (IOException unused) {
            }
        } else {
            throw null;
        }
    }
}
