package tencent.p623ta;

import java.lang.reflect.AccessibleObject;
import tencent.p530qa.JavaVersion;

/* renamed from: tencent.ta.b */
/* loaded from: classes.dex */
public abstract class ReflectionAccessor {

    /* renamed from: a */
    public static final ReflectionAccessor f20594a;

    static {
        f20594a = JavaVersion.f18081a < 9 ? new PreJava9ReflectionAccessor() : new UnsafeReflectionAccessor();
    }

    /* renamed from: a */
    public abstract void mo3345a(AccessibleObject accessibleObject);
}
