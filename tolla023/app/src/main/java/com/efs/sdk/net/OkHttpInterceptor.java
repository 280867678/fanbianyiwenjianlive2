package com.efs.sdk.net;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.net.p315a.C4238a;
import com.efs.sdk.net.p315a.p316a.AbstractC4245f;
import com.efs.sdk.net.p315a.p316a.C4239a;
import com.efs.sdk.net.p315a.p316a.C4241c;
import com.efs.sdk.net.p315a.p316a.C4243e;
import com.efs.sdk.net.p315a.p316a.C4250g;
import com.efs.sdk.net.p315a.p316a.C4251h;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.zip.InflaterOutputStream;
import p451h.AbstractC7656d0;
import p451h.AbstractC7666f0;
import p451h.AbstractC7683j;
import p451h.AbstractC7921x;
import p451h.C7651c0;
import p451h.C7663e0;
import p451h.C7924y;
import p466i.AbstractC7953g;
import p466i.AbstractC7954h;
import p466i.C7964q;

/* loaded from: classes.dex */
public class OkHttpInterceptor implements AbstractC7921x {

    /* renamed from: a */
    private final AbstractC4245f f15568a = C4250g.m13363c();

    /* renamed from: com.efs.sdk.net.OkHttpInterceptor$a */
    /* loaded from: classes.dex */
    static class C4234a extends AbstractC7666f0 {

        /* renamed from: a */
        private final AbstractC7666f0 f15569a;

        /* renamed from: b */
        private final AbstractC7954h f15570b;

        public C4234a(AbstractC7666f0 abstractC7666f0, InputStream inputStream) {
            this.f15569a = abstractC7666f0;
            this.f15570b = C7964q.m603d(C7964q.m596k(inputStream));
        }

        @Override // p451h.AbstractC7666f0
        public final long contentLength() {
            return this.f15569a.contentLength();
        }

        @Override // p451h.AbstractC7666f0
        public final C7924y contentType() {
            return this.f15569a.contentType();
        }

        @Override // p451h.AbstractC7666f0
        public final AbstractC7954h source() {
            return this.f15570b;
        }
    }

    /* renamed from: com.efs.sdk.net.OkHttpInterceptor$b */
    /* loaded from: classes.dex */
    static class C4235b implements AbstractC4245f.AbstractC4246a {

        /* renamed from: a */
        private final String f15571a;

        /* renamed from: b */
        private final C7651c0 f15572b;

        /* renamed from: c */
        private C4251h f15573c;

        public C4235b(String str, C7651c0 c7651c0, C4251h c4251h) {
            this.f15571a = str;
            this.f15572b = c7651c0;
            this.f15573c = c4251h;
        }

        @Override // com.efs.sdk.net.p315a.p316a.AbstractC4245f.AbstractC4247b
        /* renamed from: a */
        public final String mo13371a() {
            return this.f15571a;
        }

        @Override // com.efs.sdk.net.p315a.p316a.AbstractC4245f.AbstractC4246a
        /* renamed from: b */
        public final String mo13374b() {
            return this.f15572b.m1777k().toString();
        }

        @Override // com.efs.sdk.net.p315a.p316a.AbstractC4245f.AbstractC4246a
        /* renamed from: c */
        public final String mo13373c() {
            return this.f15572b.m1780h();
        }

        @Override // com.efs.sdk.net.p315a.p316a.AbstractC4245f.AbstractC4246a
        /* renamed from: d */
        public final byte[] mo13372d() {
            AbstractC7656d0 m1787a = this.f15572b.m1787a();
            if (m1787a == null) {
                return null;
            }
            C4251h c4251h = this.f15573c;
            String m1784d = this.f15572b.m1784d("Content-Encoding");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C4239a c4239a = new C4239a(Constants.CP_GZIP.equals(m1784d) ? C4243e.m13377a(byteArrayOutputStream) : "deflate".equals(m1784d) ? new InflaterOutputStream(byteArrayOutputStream) : byteArrayOutputStream);
            c4251h.f15600c = c4239a;
            c4251h.f15599b = byteArrayOutputStream;
            AbstractC7953g m604c = C7964q.m604c(C7964q.m600g(c4239a));
            try {
                m1787a.mo315i(m604c);
                m604c.close();
                C4251h c4251h2 = this.f15573c;
                c4251h2.m13361b();
                return c4251h2.f15599b.toByteArray();
            } catch (Throwable th) {
                m604c.close();
                throw th;
            }
        }
    }

    /* renamed from: com.efs.sdk.net.OkHttpInterceptor$c */
    /* loaded from: classes.dex */
    static class C4236c implements AbstractC4245f.AbstractC4248c {

        /* renamed from: a */
        private final String f15574a;

        /* renamed from: b */
        private final C7651c0 f15575b;

        /* renamed from: c */
        private final C7663e0 f15576c;

        /* renamed from: d */
        private final AbstractC7683j f15577d;

        public C4236c(String str, C7651c0 c7651c0, C7663e0 c7663e0, AbstractC7683j abstractC7683j) {
            this.f15574a = str;
            this.f15575b = c7651c0;
            this.f15576c = c7663e0;
            this.f15577d = abstractC7683j;
        }

        @Override // com.efs.sdk.net.p315a.p316a.AbstractC4245f.AbstractC4249d
        /* renamed from: a */
        public final String mo13370a() {
            return this.f15574a;
        }

        @Override // com.efs.sdk.net.p315a.p316a.AbstractC4245f.AbstractC4249d
        /* renamed from: b */
        public final int mo13369b() {
            return this.f15576c.m1731E();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:1|2|3|(1:5)|(3:56|57|(1:59)(6:60|16|(3:39|40|(1:42)(1:43))|(1:21)|22|(6:24|(1:26)(1:36)|27|(1:29)|30|(2:32|33)(1:35))(2:37|38)))|(1:9)(1:55)|10|11|12|13|14|15|16|(0)|(2:19|21)|22|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0085, code lost:
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0086, code lost:
        r8 = r3;
        r3 = r0;
        r0 = r5;
        r5 = r4;
        r4 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x008c, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x008d, code lost:
        r5 = r4;
        r4 = r3;
        r3 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ac A[Catch: all -> 0x00a8, TryCatch #2 {all -> 0x00a8, blocks: (B:40:0x00a1, B:19:0x00ac, B:21:0x00b2, B:22:0x00bf, B:24:0x00c5, B:26:0x00d5, B:27:0x00e0, B:29:0x00e4, B:30:0x00e8, B:32:0x00fb, B:37:0x010e, B:38:0x0115), top: B:39:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c5 A[Catch: all -> 0x00a8, TryCatch #2 {all -> 0x00a8, blocks: (B:40:0x00a1, B:19:0x00ac, B:21:0x00b2, B:22:0x00bf, B:24:0x00c5, B:26:0x00d5, B:27:0x00e0, B:29:0x00e4, B:30:0x00e8, B:32:0x00fb, B:37:0x010e, B:38:0x0115), top: B:39:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010e A[Catch: all -> 0x00a8, TryCatch #2 {all -> 0x00a8, blocks: (B:40:0x00a1, B:19:0x00ac, B:21:0x00b2, B:22:0x00bf, B:24:0x00c5, B:26:0x00d5, B:27:0x00e0, B:29:0x00e4, B:30:0x00e8, B:32:0x00fb, B:37:0x010e, B:38:0x0115), top: B:39:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p451h.AbstractC7921x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7663e0 intercept(AbstractC7921x.AbstractC7922a abstractC7922a) {
        C4251h c4251h;
        String str;
        boolean z;
        C4251h c4251h2;
        String str2;
        AbstractC7683j mo760b;
        C7924y c7924y;
        InputStream inputStream;
        String str3;
        C7651c0 mo762S = abstractC7922a.mo762S();
        String str4 = null;
        boolean z2 = false;
        try {
            Log.m13490d("NetTrace-Interceptor", "begin intercept");
            if (NetManager.getNetConfigManager() != null) {
                z2 = NetManager.getNetConfigManager().enableTracer();
            }
        } catch (Throwable th) {
            th = th;
            c4251h = null;
            str = null;
            z = false;
        }
        if (!z2) {
            try {
            } catch (Throwable th2) {
                th = th2;
                str = null;
                z = z2;
                c4251h = null;
                th.printStackTrace();
                c4251h2 = c4251h;
                z2 = z;
                str2 = str;
                C7663e0 mo761a = abstractC7922a.mo761a(mo762S);
                if (!z2) {
                }
                if (c4251h2 != null) {
                }
                mo760b = abstractC7922a.mo760b();
                if (mo760b != null) {
                }
            }
            if (!IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Interceptor", "net enable is false~");
                c4251h2 = null;
                str2 = null;
                C7663e0 mo761a2 = abstractC7922a.mo761a(mo762S);
                if (!z2) {
                    try {
                        if (!IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                            return mo761a2;
                        }
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                        return mo761a2;
                    }
                }
                if (c4251h2 != null && c4251h2.m13362a()) {
                    c4251h2.m13361b();
                    AbstractC4245f abstractC4245f = c4251h2.f15598a;
                    c4251h2.f15599b.size();
                    abstractC4245f.mo13368a();
                }
                mo760b = abstractC7922a.mo760b();
                if (mo760b != null) {
                    throw new IllegalStateException("No connection associated with this request; did you use addInterceptor instead of addNetworkInterceptor?");
                }
                this.f15568a.mo13366a(new C4236c(str2, mo762S, mo761a2, mo760b));
                AbstractC7666f0 m1715b = mo761a2.m1715b();
                if (m1715b != null) {
                    c7924y = m1715b.contentType();
                    inputStream = m1715b.byteStream();
                } else {
                    c7924y = null;
                    inputStream = null;
                }
                AbstractC4245f abstractC4245f2 = this.f15568a;
                if (c7924y != null) {
                    str4 = c7924y.toString();
                }
                String m1728H = mo761a2.m1728H("Content-Encoding");
                new C4241c(this.f15568a, str2);
                InputStream mo13365a = abstractC4245f2.mo13365a(str2, str4, m1728H, inputStream);
                return mo13365a != null ? mo761a2.m1721O().m1711b(new C4234a(m1715b, mo13365a)).m1710c() : mo761a2;
            }
        }
        if (mo762S != null) {
            str3 = "intercept request is " + mo762S.toString();
        } else {
            str3 = "intercept request is null~";
        }
        Log.m13490d("NetTrace-Interceptor", str3);
        str2 = this.f15568a.mo13364b();
        Log.m13490d("NetTrace-Interceptor", "intercept request id is ".concat(String.valueOf(str2)));
        C4238a.m13387a().m13386a(str2).f15604c = mo762S.m1777k().toString();
        c4251h2 = new C4251h(this.f15568a, str2);
        this.f15568a.mo13367a(new C4235b(str2, mo762S, c4251h2));
        C7663e0 mo761a22 = abstractC7922a.mo761a(mo762S);
        if (!z2) {
        }
        if (c4251h2 != null) {
            c4251h2.m13361b();
            AbstractC4245f abstractC4245f3 = c4251h2.f15598a;
            c4251h2.f15599b.size();
            abstractC4245f3.mo13368a();
        }
        mo760b = abstractC7922a.mo760b();
        if (mo760b != null) {
        }
    }
}
