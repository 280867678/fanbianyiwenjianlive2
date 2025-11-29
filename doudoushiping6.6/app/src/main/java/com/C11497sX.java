package com;

import arm.eh;
import arm.hj;
import arm.jj;

/* compiled from: ۢۢۖۢۢۢۢۖۢۖۢۢۢۢۖۖۢۢۖۢۢۢۢۢۖۢۖۢۢۖ */
/* renamed from: com.sX */
/* loaded from: classes6.dex */
public class C11497sX extends eh<T> {

    /* renamed from: a */
    public eh<T> f39330a;

    /* renamed from: b */
    public final /* synthetic */ boolean f39331b;

    /* renamed from: c */
    public final /* synthetic */ boolean f39332c;

    /* renamed from: d */
    public final /* synthetic */ C8003kZ f39333d;

    /* renamed from: e */
    public final /* synthetic */ C5138fl f39334e;

    /* renamed from: f */
    public final /* synthetic */ C11498sY f39335f;

    public C11497sX(C11498sY sYVar, boolean z, boolean z2, C8003kZ kZVar, C5138fl flVar) {
        this.f39335f = sYVar;
        this.f39331b = z;
        this.f39332c = z2;
        this.f39333d = kZVar;
        this.f39334e = flVar;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Object] */
    /* renamed from: a */
    public T m33432a(hj hjVar) {
        if (this.f39331b) {
            hjVar.mo43600D();
            return null;
        }
        AbstractC2405aY aYVar = this.f39330a;
        if (aYVar == null) {
            aYVar = this.f39333d.m43626a(this.f39335f, this.f39334e);
            this.f39330a = aYVar;
        }
        return aYVar.m67779a(hjVar);
    }

    /* renamed from: a */
    public void m33431a(jj jjVar, T t) {
        if (this.f39332c) {
            jjVar.mo43521o();
            return;
        }
        AbstractC2405aY aYVar = this.f39330a;
        if (aYVar == null) {
            aYVar = this.f39333d.m43626a(this.f39335f, this.f39334e);
            this.f39330a = aYVar;
        }
        aYVar.m67778a(jjVar, t);
    }
}
