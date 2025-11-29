package com.google.gson.internal.p242b;

import com.google.gson.internal.JavaVersion;
import java.lang.reflect.AccessibleObject;

/* renamed from: com.google.gson.internal.b.b */
/* loaded from: classes2.dex */
public abstract class ReflectionAccessor {

    /* renamed from: a */
    private static final ReflectionAccessor f25528a;

    /* renamed from: a */
    public abstract void mo16181a(AccessibleObject accessibleObject);

    static {
        f25528a = JavaVersion.m16156a() < 9 ? new PreJava9ReflectionAccessor() : new UnsafeReflectionAccessor();
    }

    /* renamed from: a */
    public static ReflectionAccessor m16182a() {
        return f25528a;
    }
}
