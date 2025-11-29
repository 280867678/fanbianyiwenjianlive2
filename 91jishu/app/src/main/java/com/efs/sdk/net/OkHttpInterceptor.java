package com.efs.sdk.net;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.net.p310a.C4165a;
import com.efs.sdk.net.p310a.p311a.AbstractC4172f;
import com.efs.sdk.net.p310a.p311a.C4166a;
import com.efs.sdk.net.p310a.p311a.C4168c;
import com.efs.sdk.net.p310a.p311a.C4170e;
import com.efs.sdk.net.p310a.p311a.C4177g;
import com.efs.sdk.net.p310a.p311a.C4178h;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.zip.InflaterOutputStream;
import p446h.AbstractC7313d0;
import p446h.AbstractC7323f0;
import p446h.AbstractC7522j;
import p446h.AbstractC7557x;
import p446h.C7308c0;
import p446h.C7320e0;
import p446h.C7560y;
import p460i.AbstractC7587g;
import p460i.AbstractC7588h;
import p460i.C7597p;

/* loaded from: classes.dex */
public class OkHttpInterceptor implements AbstractC7557x {

    /* renamed from: a */
    private final AbstractC4172f f15395a = C4177g.m12452c();

    /* renamed from: com.efs.sdk.net.OkHttpInterceptor$a */
    /* loaded from: classes.dex */
    static class C4161a extends AbstractC7323f0 {

        /* renamed from: a */
        private final AbstractC7323f0 f15396a;

        /* renamed from: b */
        private final AbstractC7588h f15397b;

        public C4161a(AbstractC7323f0 abstractC7323f0, InputStream inputStream) {
            this.f15396a = abstractC7323f0;
            this.f15397b = C7597p.m568d(C7597p.m561k(inputStream));
        }

        @Override // p446h.AbstractC7323f0
        public final long contentLength() {
            return this.f15396a.contentLength();
        }

        @Override // p446h.AbstractC7323f0
        public final C7560y contentType() {
            return this.f15396a.contentType();
        }

        @Override // p446h.AbstractC7323f0
        public final AbstractC7588h source() {
            return this.f15397b;
        }
    }

    /* renamed from: com.efs.sdk.net.OkHttpInterceptor$b */
    /* loaded from: classes.dex */
    static class C4162b implements AbstractC4172f.AbstractC4173a {

        /* renamed from: a */
        private final String f15398a;

        /* renamed from: b */
        private final C7308c0 f15399b;

        /* renamed from: c */
        private C4178h f15400c;

        public C4162b(String str, C7308c0 c7308c0, C4178h c4178h) {
            this.f15398a = str;
            this.f15399b = c7308c0;
            this.f15400c = c4178h;
        }

        @Override // com.efs.sdk.net.p310a.p311a.AbstractC4172f.AbstractC4174b
        /* renamed from: a */
        public final String mo12460a() {
            return this.f15398a;
        }

        @Override // com.efs.sdk.net.p310a.p311a.AbstractC4172f.AbstractC4173a
        /* renamed from: b */
        public final String mo12463b() {
            return this.f15399b.m1663k().toString();
        }

        @Override // com.efs.sdk.net.p310a.p311a.AbstractC4172f.AbstractC4173a
        /* renamed from: c */
        public final String mo12462c() {
            return this.f15399b.m1666h();
        }

        @Override // com.efs.sdk.net.p310a.p311a.AbstractC4172f.AbstractC4173a
        /* renamed from: d */
        public final byte[] mo12461d() {
            AbstractC7313d0 m1673a = this.f15399b.m1673a();
            if (m1673a == null) {
                return null;
            }
            C4178h c4178h = this.f15400c;
            String m1670d = this.f15399b.m1670d("Content-Encoding");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C4166a c4166a = new C4166a(Constants.CP_GZIP.equals(m1670d) ? C4170e.m12466a(byteArrayOutputStream) : "deflate".equals(m1670d) ? new InflaterOutputStream(byteArrayOutputStream) : byteArrayOutputStream);
            c4178h.f15427c = c4166a;
            c4178h.f15426b = byteArrayOutputStream;
            AbstractC7587g m569c = C7597p.m569c(C7597p.m565g(c4166a));
            try {
                m1673a.mo283h(m569c);
                m569c.close();
                C4178h c4178h2 = this.f15400c;
                c4178h2.m12450b();
                return c4178h2.f15426b.toByteArray();
            } catch (Throwable th) {
                m569c.close();
                throw th;
            }
        }
    }

    /* renamed from: com.efs.sdk.net.OkHttpInterceptor$c */
    /* loaded from: classes.dex */
    static class C4163c implements AbstractC4172f.AbstractC4175c {

        /* renamed from: a */
        private final String f15401a;

        /* renamed from: b */
        private final C7308c0 f15402b;

        /* renamed from: c */
        private final C7320e0 f15403c;

        /* renamed from: d */
        private final AbstractC7522j f15404d;

        public C4163c(String str, C7308c0 c7308c0, C7320e0 c7320e0, AbstractC7522j abstractC7522j) {
            this.f15401a = str;
            this.f15402b = c7308c0;
            this.f15403c = c7320e0;
            this.f15404d = abstractC7522j;
        }

        @Override // com.efs.sdk.net.p310a.p311a.AbstractC4172f.AbstractC4176d
        /* renamed from: a */
        public final String mo12459a() {
            return this.f15401a;
        }

        @Override // com.efs.sdk.net.p310a.p311a.AbstractC4172f.AbstractC4176d
        /* renamed from: b */
        public final int mo12458b() {
            return this.f15403c.m1620C();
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
    @Override // p446h.AbstractC7557x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7320e0 intercept(AbstractC7557x.AbstractC7558a abstractC7558a) {
        C4178h c4178h;
        String str;
        boolean z;
        C4178h c4178h2;
        String str2;
        AbstractC7522j mo712b;
        C7560y c7560y;
        InputStream inputStream;
        String str3;
        C7308c0 mo714S = abstractC7558a.mo714S();
        String str4 = null;
        boolean z2 = false;
        try {
            Log.m12579d("NetTrace-Interceptor", "begin intercept");
            if (NetManager.getNetConfigManager() != null) {
                z2 = NetManager.getNetConfigManager().enableTracer();
            }
        } catch (Throwable th) {
            th = th;
            c4178h = null;
            str = null;
            z = false;
        }
        if (!z2) {
            try {
            } catch (Throwable th2) {
                th = th2;
                str = null;
                z = z2;
                c4178h = null;
                th.printStackTrace();
                c4178h2 = c4178h;
                z2 = z;
                str2 = str;
                C7320e0 mo713a = abstractC7558a.mo713a(mo714S);
                if (!z2) {
                }
                if (c4178h2 != null) {
                }
                mo712b = abstractC7558a.mo712b();
                if (mo712b != null) {
                }
            }
            if (!IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Interceptor", "net enable is false~");
                c4178h2 = null;
                str2 = null;
                C7320e0 mo713a2 = abstractC7558a.mo713a(mo714S);
                if (!z2) {
                    try {
                        if (!IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                            return mo713a2;
                        }
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                        return mo713a2;
                    }
                }
                if (c4178h2 != null && c4178h2.m12451a()) {
                    c4178h2.m12450b();
                    AbstractC4172f abstractC4172f = c4178h2.f15425a;
                    c4178h2.f15426b.size();
                    abstractC4172f.mo12457a();
                }
                mo712b = abstractC7558a.mo712b();
                if (mo712b != null) {
                    throw new IllegalStateException("No connection associated with this request; did you use addInterceptor instead of addNetworkInterceptor?");
                }
                this.f15395a.mo12455a(new C4163c(str2, mo714S, mo713a2, mo712b));
                AbstractC7323f0 m1604b = mo713a2.m1604b();
                if (m1604b != null) {
                    c7560y = m1604b.contentType();
                    inputStream = m1604b.byteStream();
                } else {
                    c7560y = null;
                    inputStream = null;
                }
                AbstractC4172f abstractC4172f2 = this.f15395a;
                if (c7560y != null) {
                    str4 = c7560y.toString();
                }
                String m1617F = mo713a2.m1617F("Content-Encoding");
                new C4168c(this.f15395a, str2);
                InputStream mo12454a = abstractC4172f2.mo12454a(str2, str4, m1617F, inputStream);
                return mo12454a != null ? mo713a2.m1610M().m1600b(new C4161a(m1604b, mo12454a)).m1599c() : mo713a2;
            }
        }
        if (mo714S != null) {
            str3 = "intercept request is " + mo714S.toString();
        } else {
            str3 = "intercept request is null~";
        }
        Log.m12579d("NetTrace-Interceptor", str3);
        str2 = this.f15395a.mo12453b();
        Log.m12579d("NetTrace-Interceptor", "intercept request id is ".concat(String.valueOf(str2)));
        C4165a.m12476a().m12475a(str2).f15431c = mo714S.m1663k().toString();
        c4178h2 = new C4178h(this.f15395a, str2);
        this.f15395a.mo12456a(new C4162b(str2, mo714S, c4178h2));
        C7320e0 mo713a22 = abstractC7558a.mo713a(mo714S);
        if (!z2) {
        }
        if (c4178h2 != null) {
            c4178h2.m12450b();
            AbstractC4172f abstractC4172f3 = c4178h2.f15425a;
            c4178h2.f15426b.size();
            abstractC4172f3.mo12457a();
        }
        mo712b = abstractC7558a.mo712b();
        if (mo712b != null) {
        }
    }
}
