package a.b.v.d;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.o0;
import a.b.v.j.d;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.support.v4.content.m.d;
import com.ali.auth.third.core.rpc.protocol.RpcException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TypefaceCompatBaseImpl.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private static final String f372a = "TypefaceCompatBaseImpl";

    /* renamed from: b  reason: collision with root package name */
    private static final String f373b = "cached_font_";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TypefaceCompatBaseImpl.java */
    /* loaded from: classes.dex */
    public class a implements c<d.h> {
        a() {
        }

        public int a(d.h hVar) {
            return hVar.d();
        }

        public boolean b(d.h hVar) {
            return hVar.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TypefaceCompatBaseImpl.java */
    /* loaded from: classes.dex */
    public class b implements c<d.d> {
        b() {
        }

        public int a(d.d dVar) {
            return dVar.e();
        }

        public boolean b(d.d dVar) {
            return dVar.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TypefaceCompatBaseImpl.java */
    /* loaded from: classes.dex */
    public interface c<T> {
        int a(T t);

        boolean b(T t);
    }

    private static <T> T a(T[] tArr, int i2, c<T> cVar) {
        int i3 = (i2 & 1) == 0 ? RpcException.ErrorCode.LIMIT_ERROR : 700;
        boolean z = (i2 & 2) != 0;
        T t = null;
        int i4 = Integer.MAX_VALUE;
        for (T t2 : tArr) {
            int abs = (Math.abs(cVar.a(t2) - i3) * 2) + (cVar.b(t2) == z ? 0 : 1);
            if (t == null || i4 > abs) {
                t = t2;
                i4 = abs;
            }
        }
        return t;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public d.h a(d.h[] hVarArr, int i2) {
        return (d.h) a(hVarArr, i2, new a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Typeface a(Context context, InputStream inputStream) {
        File a2 = m.a(context);
        if (a2 == null) {
            return null;
        }
        try {
            if (!m.a(a2, inputStream)) {
                return null;
            }
            return Typeface.createFromFile(a2.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            a2.delete();
        }
    }

    public Typeface a(Context context, @h0 CancellationSignal cancellationSignal, @g0 d.h[] hVarArr, int i2) {
        InputStream inputStream;
        Throwable th;
        InputStream inputStream2 = null;
        if (hVarArr.length < 1) {
            return null;
        }
        try {
            inputStream = context.getContentResolver().openInputStream(a(hVarArr, i2).c());
        } catch (IOException unused) {
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            Typeface a2 = a(context, inputStream);
            m.a(inputStream);
            return a2;
        } catch (IOException unused2) {
            m.a(inputStream);
            return null;
        } catch (Throwable th3) {
            th = th3;
            inputStream2 = inputStream;
            m.a(inputStream2);
            throw th;
        }
    }

    private d.d a(d.c cVar, int i2) {
        return (d.d) a(cVar.a(), i2, new b());
    }

    @h0
    public Typeface a(Context context, d.c cVar, Resources resources, int i2) {
        d.d a2 = a(cVar, i2);
        if (a2 == null) {
            return null;
        }
        return g.a(context, resources, a2.b(), a2.a(), i2);
    }

    @h0
    public Typeface a(Context context, Resources resources, int i2, String str, int i3) {
        File a2 = m.a(context);
        if (a2 == null) {
            return null;
        }
        try {
            if (!m.a(a2, resources, i2)) {
                return null;
            }
            return Typeface.createFromFile(a2.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            a2.delete();
        }
    }
}
