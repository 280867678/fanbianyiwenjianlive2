package a.b.v.d;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.l0;
import a.b.a.o0;
import a.b.v.j.d;
import a.b.v.l.r;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.support.v4.content.m.d;
import android.util.Log;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: TypefaceCompatApi24Impl.java */
@l0(24)
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
class i extends l {

    /* renamed from: c  reason: collision with root package name */
    private static final String f356c = "TypefaceCompatApi24Impl";

    /* renamed from: d  reason: collision with root package name */
    private static final String f357d = "android.graphics.FontFamily";

    /* renamed from: e  reason: collision with root package name */
    private static final String f358e = "addFontWeightStyle";

    /* renamed from: f  reason: collision with root package name */
    private static final String f359f = "createFromFamiliesWithDefault";

    /* renamed from: g  reason: collision with root package name */
    private static final Class f360g;

    /* renamed from: h  reason: collision with root package name */
    private static final Constructor f361h;

    /* renamed from: i  reason: collision with root package name */
    private static final Method f362i;

    /* renamed from: j  reason: collision with root package name */
    private static final Method f363j;

    static {
        Method method;
        Method method2;
        Class<?> cls;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName(f357d);
            Constructor<?> constructor2 = cls.getConstructor(new Class[0]);
            method = cls.getMethod(f358e, ByteBuffer.class, Integer.TYPE, List.class, Integer.TYPE, Boolean.TYPE);
            method2 = Typeface.class.getMethod(f359f, Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e(f356c, e2.getClass().getName(), e2);
            cls = null;
            method2 = null;
            method = null;
        }
        f361h = constructor;
        f360g = cls;
        f362i = method;
        f363j = method2;
    }

    public static boolean a() {
        if (f362i == null) {
            Log.w(f356c, "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return f362i != null;
    }

    private static Object b() {
        try {
            return f361h.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    private static boolean a(Object obj, ByteBuffer byteBuffer, int i2, int i3, boolean z) {
        try {
            return ((Boolean) f362i.invoke(obj, byteBuffer, Integer.valueOf(i2), null, Integer.valueOf(i3), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    private static Typeface a(Object obj) {
        try {
            Object newInstance = Array.newInstance(f360g, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f363j.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // a.b.v.d.l
    public Typeface a(Context context, @h0 CancellationSignal cancellationSignal, @g0 d.h[] hVarArr, int i2) {
        Object b2 = b();
        r rVar = new r();
        for (d.h hVar : hVarArr) {
            Uri c2 = hVar.c();
            ByteBuffer byteBuffer = (ByteBuffer) rVar.get(c2);
            if (byteBuffer == null) {
                byteBuffer = m.a(context, cancellationSignal, c2);
                rVar.put(c2, byteBuffer);
            }
            if (!a(b2, byteBuffer, hVar.b(), hVar.d(), hVar.e())) {
                return null;
            }
        }
        return Typeface.create(a(b2), i2);
    }

    @Override // a.b.v.d.l
    public Typeface a(Context context, d.c cVar, Resources resources, int i2) {
        d.d[] a2;
        Object b2 = b();
        for (d.d dVar : cVar.a()) {
            ByteBuffer a3 = m.a(context, resources, dVar.b());
            if (a3 == null || !a(b2, a3, dVar.c(), dVar.e(), dVar.f())) {
                return null;
            }
        }
        return a(b2);
    }
}
