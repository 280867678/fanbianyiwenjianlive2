package tencent.p530qa;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import tencent.p583s1.outline;

/* compiled from: ConstructorConstructor.java */
/* renamed from: tencent.qa.h */
/* loaded from: classes.dex */
public class C4572h implements ObjectConstructor<T> {

    /* renamed from: a */
    public final /* synthetic */ Constructor f18071a;

    public C4572h(C4569g gVar, Constructor constructor) {
        this.f18071a = constructor;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Object] */
    @Override // tencent.p530qa.ObjectConstructor
    /* renamed from: a */
    public T mo4551a() {
        try {
            return this.f18071a.newInstance(null);
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (InstantiationException e2) {
            StringBuilder T = outline.m3646T("Failed to invoke ");
            T.append(this.f18071a);
            T.append(" with no args");
            throw new RuntimeException(T.toString(), e2);
        } catch (InvocationTargetException e3) {
            StringBuilder T2 = outline.m3646T("Failed to invoke ");
            T2.append(this.f18071a);
            T2.append(" with no args");
            throw new RuntimeException(T2.toString(), e3.getTargetException());
        }
    }
}
