package tencent.p530qa;

import java.lang.reflect.Method;

/* renamed from: tencent.qa.u */
/* loaded from: classes.dex */
public class UnsafeAllocator extends AbstractC4590y {

    /* renamed from: a */
    public final /* synthetic */ Method f18095a;

    /* renamed from: b */
    public final /* synthetic */ Object f18096b;

    public UnsafeAllocator(Method method, Object obj) {
        this.f18095a = method;
        this.f18096b = obj;
    }

    @Override // tencent.p530qa.AbstractC4590y
    /* renamed from: b */
    public <T> T mo4549b(Class<T> cls) {
        AbstractC4590y.m4550a(cls);
        return (T) this.f18095a.invoke(this.f18096b, cls);
    }
}
