package com;

import arm.di;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* compiled from: ۖۖۢۢۢۖۖۢۖۢۢۖۖۖۢۢۢۖۖۖۢۖۖۢۢۖۢۢۢۢ */
/* renamed from: com.nt */
/* loaded from: classes6.dex */
public class C8559nt implements di<T> {

    /* renamed from: a */
    public final /* synthetic */ Constructor f27606a;

    public C8559nt(C8087mD mDVar, Constructor constructor) {
        this.f27606a = constructor;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Object] */
    /* renamed from: a */
    public T m42141a() {
        try {
            return this.f27606a.newInstance(null);
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (InstantiationException e2) {
            StringBuilder a = C7565hQ.m44562a("Failed to invoke ");
            a.append(this.f27606a);
            a.append(" with no args");
            throw new RuntimeException(a.toString(), e2);
        } catch (InvocationTargetException e3) {
            StringBuilder a2 = C7565hQ.m44562a("Failed to invoke ");
            a2.append(this.f27606a);
            a2.append(" with no args");
            throw new RuntimeException(a2.toString(), e3.getTargetException());
        }
    }
}
