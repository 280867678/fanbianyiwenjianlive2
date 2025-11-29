package p067e.slzhibo.library.utils.rxjava2adapter;

import retrofit2.Response;

/* compiled from: Result.java */
/* renamed from: e.t.a.i.o0.d */
/* loaded from: classes2.dex */
public final class C6042d<T> {
    public C6042d(Response<T> response, Throwable th) {
    }

    /* renamed from: a */
    public static <T> C6042d<T> m1153a(Throwable th) {
        if (th != null) {
            return new C6042d<>(null, th);
        }
        throw new NullPointerException("error == null");
    }

    /* renamed from: a */
    public static <T> C6042d<T> m1152a(Response<T> response) {
        if (response != null) {
            return new C6042d<>(response, null);
        }
        throw new NullPointerException("response == null");
    }
}
