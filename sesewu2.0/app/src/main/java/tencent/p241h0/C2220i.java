package tencent.p241h0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p210g0.C2068b;
import tencent.p365l0.C3011l;

/* compiled from: TypefaceCompatBaseImpl.java */
/* renamed from: tencent.h0.i */
/* loaded from: classes.dex */
public class C2220i {
    @SuppressLint({"BanConcurrentHashMap"})

    /* renamed from: a */
    public ConcurrentHashMap<Long, C2068b> f10049a = new ConcurrentHashMap<>();

    /* compiled from: TypefaceCompatBaseImpl.java */
    /* renamed from: tencent.h0.i$a */
    /* loaded from: classes.dex */
    public interface AbstractC2221a<T> {
        /* renamed from: a */
        int mo8361a(T t);

        /* renamed from: b */
        boolean mo8360b(T t);
    }

    /* renamed from: d */
    public static <T> T m8362d(T[] tArr, int i, AbstractC2221a<T> aVar) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        T t = null;
        int i3 = Integer.MAX_VALUE;
        for (T t2 : tArr) {
            int abs = (Math.abs(aVar.mo8361a(t2) - i2) * 2) + (aVar.mo8360b(t2) == z ? 0 : 1);
            if (t == null || i3 > abs) {
                t = t2;
                i3 = abs;
            }
        }
        return t;
    }

    /* renamed from: a */
    public Typeface mo8365a(Context context, C2068b bVar, Resources resources, int i) {
        throw null;
    }

    /* renamed from: b */
    public Typeface mo8364b(Context context, CancellationSignal cancellationSignal, C3011l[] lVarArr, int i) {
        throw null;
    }

    /* renamed from: c */
    public Typeface mo8363c(Context context, Resources resources, int i, String str, int i2) {
        File o = AppOpsManagerCompat.m8993o(context);
        if (o == null) {
            return null;
        }
        try {
            if (!AppOpsManagerCompat.m8999i(o, resources, i)) {
                return null;
            }
            return Typeface.createFromFile(o.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            o.delete();
        }
    }
}
