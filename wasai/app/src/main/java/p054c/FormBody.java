package p054c;

import com.tencent.qcloud.core.http.HttpConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import p054c.p055a.Util;
import p462d.Buffer;
import p462d.BufferedSink;

/* renamed from: c.q */
/* loaded from: classes.dex */
public final class FormBody extends RequestBody {

    /* renamed from: a */
    private static final MediaType f5056a = MediaType.m20969a(HttpConstants.ContentType.X_WWW_FORM_URLENCODED);

    /* renamed from: b */
    private final List<String> f5057b;

    /* renamed from: c */
    private final List<String> f5058c;

    FormBody(List<String> list, List<String> list2) {
        this.f5057b = Util.m21467a(list);
        this.f5058c = Util.m21467a(list2);
    }

    @Override // p054c.RequestBody
    public MediaType contentType() {
        return f5056a;
    }

    @Override // p054c.RequestBody
    public long contentLength() {
        return m21054a(null, true);
    }

    @Override // p054c.RequestBody
    public void writeTo(BufferedSink dVar) throws IOException {
        m21054a(dVar, false);
    }

    /* renamed from: a */
    private long m21054a(@Nullable BufferedSink dVar, boolean z) {
        Buffer cVar;
        if (z) {
            cVar = new Buffer();
        } else {
            cVar = dVar.mo224b();
        }
        int size = this.f5057b.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                cVar.mo237k(38);
            }
            cVar.mo243b(this.f5057b.get(i));
            cVar.mo237k(61);
            cVar.mo243b(this.f5058c.get(i));
        }
        if (!z) {
            return 0L;
        }
        long a = cVar.m312a();
        cVar.m280t();
        return a;
    }

    /* compiled from: FormBody.java */
    /* renamed from: c.q$a */
    /* loaded from: classes.dex */
    public static final class C0891a {

        /* renamed from: a */
        private final List<String> f5059a = new ArrayList();

        /* renamed from: b */
        private final List<String> f5060b = new ArrayList();

        /* renamed from: a */
        public C0891a m21052a(String str, String str2) {
            this.f5059a.add(HttpUrl.m21024a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true));
            this.f5060b.add(HttpUrl.m21024a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true));
            return this;
        }

        /* renamed from: a */
        public FormBody m21053a() {
            return new FormBody(this.f5059a, this.f5060b);
        }
    }
}
