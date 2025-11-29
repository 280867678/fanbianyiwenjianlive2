package retrofit2.adapter.rxjava2;

import retrofit2.Response;

/* loaded from: classes3.dex */
public final class Result<T> {

    /* renamed from: a */
    public final Response<T> f44633a;

    /* renamed from: b */
    public final Throwable f44634b;

    public Result(Response<T> response, Throwable th) {
        this.f44633a = response;
        this.f44634b = th;
    }

    /* renamed from: a */
    public static <T> Result<T> m122a(Throwable th) {
        if (th != null) {
            return new Result<>(null, th);
        }
        throw new NullPointerException("error == null");
    }

    /* renamed from: a */
    public static <T> Result<T> m121a(Response<T> response) {
        if (response != null) {
            return new Result<>(response, null);
        }
        throw new NullPointerException("response == null");
    }
}
