package e.t.a.i.o0;

import retrofit2.Response;

/* compiled from: Result.java */
/* loaded from: classes2.dex */
public final class d<T> {
    public d(Response<T> response, Throwable th) {
    }

    public static <T> d<T> a(Throwable th) {
        if (th != null) {
            return new d<>(null, th);
        }
        throw new NullPointerException("error == null");
    }

    public static <T> d<T> a(Response<T> response) {
        if (response != null) {
            return new d<>(response, null);
        }
        throw new NullPointerException("response == null");
    }
}
