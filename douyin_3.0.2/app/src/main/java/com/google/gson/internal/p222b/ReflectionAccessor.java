package com.google.gson.internal.p222b;

import com.google.gson.internal.JavaVersion;
import java.lang.reflect.AccessibleObject;

/* renamed from: com.google.gson.internal.b.b */
/* loaded from: classes.dex */
public abstract class ReflectionAccessor {

    /* renamed from: a */
    private static final ReflectionAccessor f23502a;

    /* renamed from: a */
    public abstract void mo13596a(AccessibleObject accessibleObject);

    static {
        f23502a = JavaVersion.m13571a() < 9 ? new PreJava9ReflectionAccessor() : new UnsafeReflectionAccessor();
    }

    /* renamed from: a */
    public static ReflectionAccessor m13597a() {
        return f23502a;
    }
}
