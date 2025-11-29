package tencent.p530qa;

import java.lang.reflect.Method;

/* compiled from: UnsafeAllocator.java */
/* renamed from: tencent.qa.w */
/* loaded from: classes.dex */
public class C4588w extends AbstractC4590y {

    /* renamed from: a */
    public final /* synthetic */ Method f18099a;

    public C4588w(Method method) {
        this.f18099a = method;
    }

    @Override // tencent.p530qa.AbstractC4590y
    /* renamed from: b */
    public <T> T mo4549b(Class<T> cls) {
        AbstractC4590y.m4550a(cls);
        return (T) this.f18099a.invoke(null, cls, Object.class);
    }
}
