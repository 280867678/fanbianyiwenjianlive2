package com;

import java.lang.reflect.Method;

/* compiled from: ۖۖۢۢۢۢۖۖۖۢۖۢۢۖۖۖۖۢۖۢۢۢۖۢۢۖۢۢۖۢ */
/* renamed from: com.tq */
/* loaded from: classes6.dex */
public class C15816tq {

    /* renamed from: a */
    public final int f49071a;

    /* renamed from: b */
    public final Method f49072b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C15816tq.class != obj.getClass()) {
            return false;
        }
        C15816tq tqVar = (C15816tq) obj;
        return this.f49071a == tqVar.f49071a && this.f49072b.getName().equals(tqVar.f49072b.getName());
    }

    public int hashCode() {
        return this.f49072b.getName().hashCode() + (this.f49071a * 31);
    }
}
