package tencent.p579rs;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import tencent.p331js.RxJavaPlugins;
import tencent.p517ps.Continuation;
import tencent.p548qs.Intrinsics;
import tencent.p579rs.C5242e;
import tencent.p703vs.C5964j;

/* renamed from: tencent.rs.a */
/* loaded from: classes.dex */
public abstract class ContinuationImpl implements Continuation<Object>, Object {
    private final Continuation<Object> completion;

    public ContinuationImpl(Continuation<Object> aVar) {
        this.completion = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tencent.p517ps.Continuation
    /* renamed from: a */
    public final void mo3703a(Object obj) {
        Continuation aVar = this;
        while (true) {
            C5964j.m2153e(aVar, "frame");
            ContinuationImpl aVar2 = (ContinuationImpl) aVar;
            Continuation aVar3 = aVar2.completion;
            C5964j.m2155c(aVar3);
            try {
                obj = aVar2.mo3704b(obj);
                if (obj == Intrinsics.COROUTINE_SUSPENDED) {
                    return;
                }
            } catch (Throwable th) {
                obj = RxJavaPlugins.m7688c(th);
            }
            aVar2.mo3701d();
            if (aVar3 instanceof ContinuationImpl) {
                aVar = aVar3;
            } else {
                aVar3.mo3703a(obj);
                return;
            }
        }
    }

    /* renamed from: b */
    public abstract Object mo3704b(Object obj);

    /* renamed from: d */
    public void mo3701d() {
    }

    public String toString() {
        int i;
        String str;
        C5964j.m2153e(this, "<this>");
        DebugMetadata dVar = (DebugMetadata) getClass().getAnnotation(DebugMetadata.class);
        Object obj = null;
        if (dVar != null) {
            int v = dVar.m3695v();
            if (v <= 1) {
                int i2 = -1;
                try {
                    Field declaredField = getClass().getDeclaredField("label");
                    declaredField.setAccessible(true);
                    Object obj2 = declaredField.get(this);
                    Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                    i = (num == null ? 0 : num.intValue()) - 1;
                } catch (Exception unused) {
                    i = -1;
                }
                if (i >= 0) {
                    i2 = dVar.m3697l()[i];
                }
                C5964j.m2153e(this, "continuation");
                C5242e.C5243a aVar = C5242e.f20062c;
                if (aVar == null) {
                    try {
                        C5242e.C5243a aVar2 = new C5242e.C5243a(Class.class.getDeclaredMethod("getModule", new Class[0]), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
                        C5242e.f20062c = aVar2;
                        aVar = aVar2;
                    } catch (Exception unused2) {
                        aVar = C5242e.f20061b;
                        C5242e.f20062c = aVar;
                    }
                }
                if (aVar != C5242e.f20061b) {
                    Method method = aVar.f20063a;
                    Object invoke = method == null ? null : method.invoke(getClass(), new Object[0]);
                    if (invoke != null) {
                        Method method2 = aVar.f20064b;
                        Object invoke2 = method2 == null ? null : method2.invoke(invoke, new Object[0]);
                        if (invoke2 != null) {
                            Method method3 = aVar.f20065c;
                            Object invoke3 = method3 == null ? null : method3.invoke(invoke2, new Object[0]);
                            if (invoke3 instanceof String) {
                                obj = (String) invoke3;
                            }
                        }
                    }
                }
                if (obj == null) {
                    str = dVar.m3699c();
                } else {
                    str = obj + '/' + dVar.m3699c();
                }
                obj = new StackTraceElement(str, dVar.m3696m(), dVar.m3698f(), i2);
            } else {
                throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
            }
        }
        if (obj == null) {
            obj = getClass().getName();
        }
        return C5964j.m2149i("Continuation at ", obj);
    }
}
