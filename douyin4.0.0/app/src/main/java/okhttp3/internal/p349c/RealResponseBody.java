package okhttp3.internal.p349c;

import javax.annotation.Nullable;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* renamed from: okhttp3.internal.c.h */
/* loaded from: classes2.dex */
public final class RealResponseBody extends ResponseBody {
    @Nullable

    /* renamed from: a */
    private final String f36788a;

    /* renamed from: b */
    private final long f36789b;

    /* renamed from: c */
    private final BufferedSource f36790c;

    public RealResponseBody(@Nullable String str, long j, BufferedSource eVar) {
        this.f36788a = str;
        this.f36789b = j;
        this.f36790c = eVar;
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: a */
    public MediaType mo1571a() {
        String str = this.f36788a;
        if (str != null) {
            return MediaType.m937b(str);
        }
        return null;
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: b */
    public long mo1570b() {
        return this.f36789b;
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: c */
    public BufferedSource mo1569c() {
        return this.f36790c;
    }
}
