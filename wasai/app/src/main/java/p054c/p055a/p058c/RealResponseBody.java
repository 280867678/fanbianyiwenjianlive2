package p054c.p055a.p058c;

import com.tencent.qcloud.core.http.HttpConstants;
import p054c.Headers;
import p054c.MediaType;
import p054c.ResponseBody;
import p462d.BufferedSource;

/* renamed from: c.a.c.h */
/* loaded from: classes.dex */
public final class RealResponseBody extends ResponseBody {

    /* renamed from: a */
    private final Headers f4548a;

    /* renamed from: b */
    private final BufferedSource f4549b;

    public RealResponseBody(Headers sVar, BufferedSource eVar) {
        this.f4548a = sVar;
        this.f4549b = eVar;
    }

    @Override // p054c.ResponseBody
    /* renamed from: a */
    public MediaType mo21140a() {
        String a = this.f4548a.m21046a(HttpConstants.Header.CONTENT_TYPE);
        if (a != null) {
            return MediaType.m20969a(a);
        }
        return null;
    }

    @Override // p054c.ResponseBody
    /* renamed from: b */
    public long mo21139b() {
        return HttpHeaders.m21450a(this.f4548a);
    }

    @Override // p054c.ResponseBody
    /* renamed from: d */
    public BufferedSource mo21138d() {
        return this.f4549b;
    }
}
