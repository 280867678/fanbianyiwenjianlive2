package a.h.d;

import a.h.b.g;
import a.h.c.b.c;
import a.h.c.b.d;
import a.h.g.e;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    public ConcurrentHashMap<Long, c> f809a = new ConcurrentHashMap<>();

    /* loaded from: classes.dex */
    public class a implements b<e.c> {
        public a(j jVar) {
        }

        @Override // a.h.d.j.b
        public int a(e.c cVar) {
            return cVar.f841c;
        }

        @Override // a.h.d.j.b
        public boolean b(e.c cVar) {
            return cVar.f842d;
        }
    }

    /* loaded from: classes.dex */
    public interface b<T> {
        int a(T t);

        boolean b(T t);
    }

    public static <T> T e(T[] tArr, int i, b<T> bVar) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        T t = null;
        int i3 = Integer.MAX_VALUE;
        for (T t2 : tArr) {
            int abs = (Math.abs(bVar.a(t2) - i2) * 2) + (bVar.b(t2) == z ? 0 : 1);
            if (t == null || i3 > abs) {
                t = t2;
                i3 = abs;
            }
        }
        return t;
    }

    public static long g(Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e2) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e2);
            return 0L;
        } catch (NoSuchFieldException e3) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e3);
            return 0L;
        }
    }

    public Typeface a(Context context, c cVar, Resources resources, int i) {
        d dVar = (d) e(cVar.f774a, i, new k(this));
        if (dVar == null) {
            return null;
        }
        Typeface b2 = d.b(context, resources, dVar.f780f, dVar.f775a, i);
        long g2 = g(b2);
        if (g2 != 0) {
            this.f809a.put(Long.valueOf(g2), cVar);
        }
        return b2;
    }

    public Typeface b(Context context, CancellationSignal cancellationSignal, e.c[] cVarArr, int i) {
        InputStream inputStream;
        Throwable th;
        InputStream inputStream2 = null;
        if (cVarArr.length < 1) {
            return null;
        }
        try {
            inputStream = context.getContentResolver().openInputStream(f(cVarArr, i).f839a);
            try {
                Typeface c2 = c(context, inputStream);
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
                return c2;
            } catch (IOException unused2) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public Typeface c(Context context, InputStream inputStream) {
        File A = g.A(context);
        if (A == null) {
            return null;
        }
        try {
            if (!g.l(A, inputStream)) {
                return null;
            }
            return Typeface.createFromFile(A.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            A.delete();
        }
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File A = g.A(context);
        if (A == null) {
            return null;
        }
        try {
            if (!g.k(A, resources, i)) {
                return null;
            }
            return Typeface.createFromFile(A.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            A.delete();
        }
    }

    public e.c f(e.c[] cVarArr, int i) {
        return (e.c) e(cVarArr, i, new a(this));
    }
}
