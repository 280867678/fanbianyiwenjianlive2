package tencent.p530qa;

import java.lang.reflect.Method;

/* compiled from: UnsafeAllocator.java */
/* renamed from: tencent.qa.v */
/* loaded from: classes.dex */
public class C4587v extends AbstractC4590y {

    /* renamed from: a */
    public final /* synthetic */ Method f18097a;

    /* renamed from: b */
    public final /* synthetic */ int f18098b;

    public C4587v(Method method, int i) {
        this.f18097a = method;
        this.f18098b = i;
    }

    @Override // tencent.p530qa.AbstractC4590y
    /* renamed from: b */
    public <T> T mo4549b(Class<T> cls) {
        AbstractC4590y.m4550a(cls);
        return (T) this.f18097a.invoke(null, cls, Integer.valueOf(this.f18098b));
    }
}
