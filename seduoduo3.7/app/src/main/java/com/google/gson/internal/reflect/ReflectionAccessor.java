package com.google.gson.internal.reflect;

import com.google.gson.internal.JavaVersion;
import java.lang.reflect.AccessibleObject;

/* loaded from: classes2.dex */
public abstract class ReflectionAccessor {

    /* renamed from: a */
    public static final ReflectionAccessor f27899a;

    static {
        f27899a = JavaVersion.m15350b() < 9 ? new PreJava9ReflectionAccessor() : new UnsafeReflectionAccessor();
    }

    /* renamed from: a */
    public static ReflectionAccessor m15228a() {
        return f27899a;
    }

    /* renamed from: a */
    public abstract void mo15227a(AccessibleObject accessibleObject);
}
