package com;

import arm.eh;

/* compiled from: ۖۖۢۢۢۢۖۢۢۖۖۖۖۢۢۖۢۢۢۖۖۢۖۢۖۢۖۢۖۖ */
/* renamed from: com.sn */
/* loaded from: classes6.dex */
public class C11775sn extends eh<Class> {
    /* renamed from: a */
    public Object m32890a(C4682fX fXVar) {
        throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
    }

    /* renamed from: a */
    public void m32889a(C7606hq hqVar, Object obj) {
        StringBuilder a = C7565hQ.m44562a("Attempted to serialize java.lang.Class: ");
        a.append(((Class) obj).getName());
        a.append(". Forgot to register a type adapter?");
        throw new UnsupportedOperationException(a.toString());
    }
}
