package com.google.gson.internal.n;

import com.google.gson.internal.f;
import java.lang.reflect.AccessibleObject;

/* compiled from: ReflectionAccessor.java */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    private static final b f7289a;

    static {
        f7289a = f.b() < 9 ? new a() : new c();
    }

    public static b a() {
        return f7289a;
    }

    public abstract void a(AccessibleObject accessibleObject);
}
