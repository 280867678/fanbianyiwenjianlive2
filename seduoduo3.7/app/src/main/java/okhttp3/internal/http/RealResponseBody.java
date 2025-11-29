package okhttp3.internal.http;

import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* loaded from: classes3.dex */
public final class RealResponseBody extends ResponseBody {

    /* renamed from: b */
    public final String f41877b;

    /* renamed from: c */
    public final long f41878c;

    /* renamed from: d */
    public final BufferedSource f41879d;

    public RealResponseBody(String str, long j, BufferedSource bufferedSource) {
        this.f41877b = str;
        this.f41878c = j;
        this.f41879d = bufferedSource;
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: e */
    public long mo224e() {
        return this.f41878c;
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: f */
    public MediaType mo223f() {
        String str = this.f41877b;
        if (str != null) {
            return MediaType.m3229b(str);
        }
        return null;
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: g */
    public BufferedSource mo222g() {
        return this.f41879d;
    }
}
