package com.efs.sdk.net;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.net.p311a.C4143a;
import com.efs.sdk.net.p311a.p312a.AbstractC4150f;
import com.efs.sdk.net.p311a.p312a.C4144a;
import com.efs.sdk.net.p311a.p312a.C4146c;
import com.efs.sdk.net.p311a.p312a.C4148e;
import com.efs.sdk.net.p311a.p312a.C4155g;
import com.efs.sdk.net.p311a.p312a.C4156h;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.zip.InflaterOutputStream;
import p448h.AbstractC7286d0;
import p448h.AbstractC7296f0;
import p448h.AbstractC7495j;
import p448h.AbstractC7530x;
import p448h.C7281c0;
import p448h.C7293e0;
import p448h.C7533y;
import p462i.AbstractC7560g;
import p462i.AbstractC7561h;
import p462i.C7570p;

/* loaded from: classes.dex */
public class OkHttpInterceptor implements AbstractC7530x {

    /* renamed from: a */
    private final AbstractC4150f f15383a = C4155g.m17989c();

    /* renamed from: com.efs.sdk.net.OkHttpInterceptor$a */
    /* loaded from: classes.dex */
    static class C4139a extends AbstractC7296f0 {

        /* renamed from: a */
        private final AbstractC7296f0 f15384a;

        /* renamed from: b */
        private final AbstractC7561h f15385b;

        public C4139a(AbstractC7296f0 abstractC7296f0, InputStream inputStream) {
            this.f15384a = abstractC7296f0;
            this.f15385b = C7570p.m32194d(C7570p.m32201k(inputStream));
        }

        @Override // p448h.AbstractC7296f0
        public final long contentLength() {
            return this.f15384a.contentLength();
        }

        @Override // p448h.AbstractC7296f0
        public final C7533y contentType() {
            return this.f15384a.contentType();
        }

        @Override // p448h.AbstractC7296f0
        public final AbstractC7561h source() {
            return this.f15385b;
        }
    }

    /* renamed from: com.efs.sdk.net.OkHttpInterceptor$b */
    /* loaded from: classes.dex */
    static class C4140b implements AbstractC4150f.AbstractC4151a {

        /* renamed from: a */
        private final String f15386a;

        /* renamed from: b */
        private final C7281c0 f15387b;

        /* renamed from: c */
        private C4156h f15388c;

        public C4140b(String str, C7281c0 c7281c0, C4156h c4156h) {
            this.f15386a = str;
            this.f15387b = c7281c0;
            this.f15388c = c4156h;
        }

        @Override // com.efs.sdk.net.p311a.p312a.AbstractC4150f.AbstractC4152b
        /* renamed from: a */
        public final String mo14626a() {
            return this.f15386a;
        }

        @Override // com.efs.sdk.net.p311a.p312a.AbstractC4150f.AbstractC4151a
        /* renamed from: b */
        public final String mo14627b() {
            return this.f15387b.mo25193k().toString();
        }

        @Override // com.efs.sdk.net.p311a.p312a.AbstractC4150f.AbstractC4151a
        /* renamed from: c */
        public final String mo14628c() {
            return this.f15387b.mo25190h();
        }

        @Override // com.efs.sdk.net.p311a.p312a.AbstractC4150f.AbstractC4151a
        /* renamed from: d */
        public final byte[] mo14629d() {
            AbstractC7286d0 mo25183a = this.f15387b.mo25183a();
            if (mo25183a == null) {
                return null;
            }
            C4156h c4156h = this.f15388c;
            String mo25186d = this.f15387b.mo25186d("Content-Encoding");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C4144a c4144a = new C4144a(Constants.CP_GZIP.equals(mo25186d) ? C4148e.m17975a(byteArrayOutputStream) : "deflate".equals(mo25186d) ? new InflaterOutputStream(byteArrayOutputStream) : byteArrayOutputStream);
            c4156h.f15415c = c4144a;
            c4156h.f15414b = byteArrayOutputStream;
            AbstractC7560g m32193c = C7570p.m32193c(C7570p.m32197g(c4144a));
            try {
                mo25183a.mo25224h(m32193c);
                m32193c.close();
                C4156h c4156h2 = this.f15388c;
                c4156h2.mo14666b();
                return c4156h2.f15414b.toByteArray();
            } catch (Throwable th) {
                m32193c.close();
                throw th;
            }
        }
    }

    /* renamed from: com.efs.sdk.net.OkHttpInterceptor$c */
    /* loaded from: classes.dex */
    static class C4141c implements AbstractC4150f.AbstractC4153c {

        /* renamed from: a */
        private final String f15389a;

        /* renamed from: b */
        private final C7281c0 f15390b;

        /* renamed from: c */
        private final C7293e0 f15391c;

        /* renamed from: d */
        private final AbstractC7495j f15392d;

        public C4141c(String str, C7281c0 c7281c0, C7293e0 c7293e0, AbstractC7495j abstractC7495j) {
            this.f15389a = str;
            this.f15390b = c7281c0;
            this.f15391c = c7293e0;
            this.f15392d = abstractC7495j;
        }

        @Override // com.efs.sdk.net.p311a.p312a.AbstractC4150f.AbstractC4154d
        /* renamed from: a */
        public final String mo14630a() {
            return this.f15389a;
        }

        @Override // com.efs.sdk.net.p311a.p312a.AbstractC4150f.AbstractC4154d
        /* renamed from: b */
        public final int mo14631b() {
            return this.f15391c.mo25238C();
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
    @Override // p448h.AbstractC7530x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7293e0 intercept(AbstractC7530x.AbstractC7531a abstractC7531a) {
        C4156h c4156h;
        String str;
        boolean z;
        C4156h c4156h2;
        String str2;
        AbstractC7495j mo25530b;
        C7533y c7533y;
        InputStream inputStream;
        String str3;
        C7281c0 mo25528S = abstractC7531a.mo25528S();
        String str4 = null;
        boolean z2 = false;
        try {
            Log.m17856d("NetTrace-Interceptor", "begin intercept");
            if (NetManager.getNetConfigManager() != null) {
                z2 = NetManager.getNetConfigManager().enableTracer();
            }
        } catch (Throwable th) {
            th = th;
            c4156h = null;
            str = null;
            z = false;
        }
        if (!z2) {
            try {
            } catch (Throwable th2) {
                th = th2;
                str = null;
                z = z2;
                c4156h = null;
                th.printStackTrace();
                c4156h2 = c4156h;
                z2 = z;
                str2 = str;
                C7293e0 mo25529a = abstractC7531a.mo25529a(mo25528S);
                if (!z2) {
                }
                if (c4156h2 != null) {
                }
                mo25530b = abstractC7531a.mo25530b();
                if (mo25530b != null) {
                }
            }
            if (!IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Interceptor", "net enable is false~");
                c4156h2 = null;
                str2 = null;
                C7293e0 mo25529a2 = abstractC7531a.mo25529a(mo25528S);
                if (!z2) {
                    try {
                        if (!IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                            return mo25529a2;
                        }
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                        return mo25529a2;
                    }
                }
                if (c4156h2 != null && c4156h2.mo14665a()) {
                    c4156h2.mo14666b();
                    AbstractC4150f abstractC4150f = c4156h2.f15413a;
                    c4156h2.f15414b.size();
                    abstractC4150f.mo14661a();
                }
                mo25530b = abstractC7531a.mo25530b();
                if (mo25530b != null) {
                    throw new IllegalStateException("No connection associated with this request; did you use addInterceptor instead of addNetworkInterceptor?");
                }
                this.f15383a.mo14663a(new C4141c(str2, mo25528S, mo25529a2, mo25530b));
                AbstractC7296f0 mo25253b = mo25529a2.mo25253b();
                if (mo25253b != null) {
                    c7533y = mo25253b.contentType();
                    inputStream = mo25253b.byteStream();
                } else {
                    c7533y = null;
                    inputStream = null;
                }
                AbstractC4150f abstractC4150f2 = this.f15383a;
                if (c7533y != null) {
                    str4 = c7533y.toString();
                }
                String mo25241F = mo25529a2.mo25241F("Content-Encoding");
                new C4146c(this.f15383a, str2);
                InputStream mo14660a = abstractC4150f2.mo14660a(str2, str4, mo25241F, inputStream);
                return mo14660a != null ? mo25529a2.mo25247M().mo25259b(new C4139a(mo25253b, mo14660a)).mo25260c() : mo25529a2;
            }
        }
        if (mo25528S != null) {
            str3 = "intercept request is " + mo25528S.toString();
        } else {
            str3 = "intercept request is null~";
        }
        Log.m17856d("NetTrace-Interceptor", str3);
        str2 = this.f15383a.mo14664b();
        Log.m17856d("NetTrace-Interceptor", "intercept request id is ".concat(String.valueOf(str2)));
        C4143a.m17965a().mo14651a(str2).f15419c = mo25528S.mo25193k().toString();
        c4156h2 = new C4156h(this.f15383a, str2);
        this.f15383a.mo14662a(new C4140b(str2, mo25528S, c4156h2));
        C7293e0 mo25529a22 = abstractC7531a.mo25529a(mo25528S);
        if (!z2) {
        }
        if (c4156h2 != null) {
            c4156h2.mo14666b();
            AbstractC4150f abstractC4150f3 = c4156h2.f15413a;
            c4156h2.f15414b.size();
            abstractC4150f3.mo14661a();
        }
        mo25530b = abstractC7531a.mo25530b();
        if (mo25530b != null) {
        }
    }
}
