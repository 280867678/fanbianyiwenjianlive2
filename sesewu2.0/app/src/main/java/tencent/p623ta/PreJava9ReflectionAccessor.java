package tencent.p623ta;

import java.lang.reflect.AccessibleObject;

/* renamed from: tencent.ta.a */
/* loaded from: classes.dex */
public final class PreJava9ReflectionAccessor extends ReflectionAccessor {
    @Override // tencent.p623ta.ReflectionAccessor
    /* renamed from: a */
    public void mo3345a(AccessibleObject accessibleObject) {
        accessibleObject.setAccessible(true);
    }
}
