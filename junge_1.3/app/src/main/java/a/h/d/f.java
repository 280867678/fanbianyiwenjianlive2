package a.h.d;

import a.e.h;
import a.h.b.g;
import a.h.c.b.c;
import a.h.c.b.d;
import a.h.g.e;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* loaded from: classes.dex */
public class f extends j {

    /* renamed from: b  reason: collision with root package name */
    public static final Class<?> f804b;

    /* renamed from: c  reason: collision with root package name */
    public static final Constructor<?> f805c;

    /* renamed from: d  reason: collision with root package name */
    public static final Method f806d;

    /* renamed from: e  reason: collision with root package name */
    public static final Method f807e;

    static {
        Method method;
        Method method2;
        Class<?> cls;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            Class<?> cls2 = Integer.TYPE;
            method = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method2 = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi24Impl", e2.getClass().getName(), e2);
            cls = null;
            method2 = null;
            method = null;
        }
        f805c = constructor;
        f804b = cls;
        f806d = method;
        f807e = method2;
    }

    public static boolean h(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) f806d.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface i(Object obj) {
        try {
            Object newInstance = Array.newInstance(f804b, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f807e.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // a.h.d.j
    public Typeface a(Context context, c cVar, Resources resources, int i) {
        Object obj;
        d[] dVarArr;
        MappedByteBuffer mappedByteBuffer;
        FileInputStream fileInputStream;
        try {
            obj = f805c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        for (d dVar : cVar.f774a) {
            int i2 = dVar.f780f;
            File A = g.A(context);
            if (A != null) {
                try {
                    if (g.k(A, resources, i2)) {
                        try {
                            fileInputStream = new FileInputStream(A);
                        } catch (IOException unused2) {
                            mappedByteBuffer = null;
                        }
                        try {
                            FileChannel channel = fileInputStream.getChannel();
                            mappedByteBuffer = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                            fileInputStream.close();
                            if (!(mappedByteBuffer == null && h(obj, mappedByteBuffer, dVar.f779e, dVar.f776b, dVar.f777c))) {
                                return null;
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                                break;
                            } finally {
                                break;
                            }
                        }
                    }
                } finally {
                    A.delete();
                }
            }
            mappedByteBuffer = null;
            if (mappedByteBuffer == null) {
                return null;
            }
        }
        return i(obj);
    }

    @Override // a.h.d.j
    public Typeface b(Context context, CancellationSignal cancellationSignal, e.c[] cVarArr, int i) {
        Object obj;
        try {
            obj = f805c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        h hVar = new h();
        for (e.c cVar : cVarArr) {
            Uri uri = cVar.f839a;
            ByteBuffer byteBuffer = (ByteBuffer) hVar.get(uri);
            if (byteBuffer == null) {
                byteBuffer = g.H(context, cancellationSignal, uri);
                hVar.put(uri, byteBuffer);
            }
            if (byteBuffer == null || !h(obj, byteBuffer, cVar.f840b, cVar.f841c, cVar.f842d)) {
                return null;
            }
        }
        Typeface i2 = i(obj);
        if (i2 == null) {
            return null;
        }
        return Typeface.create(i2, i);
    }
}
