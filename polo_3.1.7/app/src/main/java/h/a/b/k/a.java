package h.a.b.k;

import h.a.b.e;
import org.greenrobot.greendao.DaoException;

/* compiled from: AbstractQuery.java */
/* loaded from: classes2.dex */
public abstract class a<T> {

    /* renamed from: a  reason: collision with root package name */
    public final h.a.b.a<T, ?> f14757a;

    /* renamed from: b  reason: collision with root package name */
    public final e<T> f14758b;

    /* renamed from: c  reason: collision with root package name */
    public final String f14759c;

    /* renamed from: d  reason: collision with root package name */
    public final String[] f14760d;

    /* renamed from: e  reason: collision with root package name */
    public final Thread f14761e = Thread.currentThread();

    public a(h.a.b.a<T, ?> aVar, String str, String[] strArr) {
        this.f14757a = aVar;
        this.f14758b = new e<>(aVar);
        this.f14759c = str;
        this.f14760d = strArr;
    }

    public static String[] a(Object[] objArr) {
        int length = objArr.length;
        String[] strArr = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            Object obj = objArr[i2];
            if (obj != null) {
                strArr[i2] = obj.toString();
            } else {
                strArr[i2] = null;
            }
        }
        return strArr;
    }

    public void a() {
        if (Thread.currentThread() != this.f14761e) {
            throw new DaoException("Method may be called only in owner thread, use forCurrentThread to get an instance for this thread");
        }
    }
}
