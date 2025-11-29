package okhttp3.internal.p322c;

import javax.annotation.Nullable;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* renamed from: okhttp3.internal.c.h */
/* loaded from: classes2.dex */
public final class RealResponseBody extends ResponseBody {
    @Nullable

    /* renamed from: a */
    private final String f33270a;

    /* renamed from: b */
    private final long f33271b;

    /* renamed from: c */
    private final BufferedSource f33272c;

    public RealResponseBody(@Nullable String str, long j, BufferedSource eVar) {
        this.f33270a = str;
        this.f33271b = j;
        this.f33272c = eVar;
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: a */
    public MediaType mo1571a() {
        String str = this.f33270a;
        if (str != null) {
            return MediaType.m937b(str);
        }
        return null;
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: b */
    public long mo1570b() {
        return this.f33271b;
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: c */
    public BufferedSource mo1569c() {
        return this.f33272c;
    }
}
