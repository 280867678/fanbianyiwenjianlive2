package tencent.p712w6;

import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import tencent.p583s1.outline;
import tencent.p700vp.C5959d;
import tencent.p700vp.SSLIgnoreExoHttpDataSourceFactory;
import tencent.p712w6.AbstractC6127k;

/* renamed from: tencent.w6.u */
/* loaded from: classes.dex */
public interface HttpDataSource extends AbstractC6127k {

    /* compiled from: HttpDataSource.java */
    /* renamed from: tencent.w6.u$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC6135a implements AbstractC6137c {

        /* renamed from: a */
        public final C6141g f23546a = new C6141g();

        @Override // tencent.p712w6.HttpDataSource.AbstractC6137c
        public final AbstractC6137c setDefaultRequestProperties(Map<String, String> map) {
            this.f23546a.m1858a(map);
            return this;
        }

        @Override // tencent.p712w6.HttpDataSource.AbstractC6137c, tencent.p712w6.AbstractC6127k.AbstractC6128a
        public final HttpDataSource createDataSource() {
            SSLIgnoreExoHttpDataSourceFactory eVar = (SSLIgnoreExoHttpDataSourceFactory) this;
            C5959d dVar = new C5959d(eVar.f22761b, eVar.f22763d, eVar.f22764e, eVar.f22765f, this.f23546a);
            TransferListener d0Var = eVar.f22762c;
            if (d0Var != null) {
                dVar.mo223m(d0Var);
            }
            return dVar;
        }
    }

    /* compiled from: HttpDataSource.java */
    /* renamed from: tencent.w6.u$b */
    /* loaded from: classes.dex */
    public static final class C6136b extends C6138d {
        public C6136b(IOException iOException, DataSpec mVar) {
            super("Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted", iOException, mVar, 1);
        }
    }

    /* compiled from: HttpDataSource.java */
    /* renamed from: tencent.w6.u$c */
    /* loaded from: classes.dex */
    public interface AbstractC6137c extends AbstractC6127k.AbstractC6128a {
        @Override // tencent.p712w6.AbstractC6127k.AbstractC6128a
        HttpDataSource createDataSource();

        AbstractC6137c setDefaultRequestProperties(Map<String, String> map);
    }

    /* compiled from: HttpDataSource.java */
    /* renamed from: tencent.w6.u$e */
    /* loaded from: classes.dex */
    public static final class C6139e extends C6138d {
        public final String contentType;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public C6139e(java.lang.String r4, tencent.p712w6.DataSpec r5) {
            /*
                r3 = this;
                java.lang.String r0 = java.lang.String.valueOf(r4)
                int r1 = r0.length()
                java.lang.String r2 = "Invalid content type: "
                if (r1 == 0) goto L11
                java.lang.String r0 = r2.concat(r0)
                goto L16
            L11:
                java.lang.String r0 = new java.lang.String
                r0.<init>(r2)
            L16:
                r1 = 1
                r3.<init>(r0, r5, r1)
                r3.contentType = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p712w6.HttpDataSource.C6139e.<init>(java.lang.String, tencent.w6.m):void");
        }
    }

    /* compiled from: HttpDataSource.java */
    /* renamed from: tencent.w6.u$f */
    /* loaded from: classes.dex */
    public static final class C6140f extends C6138d {
        public final Map<String, List<String>> headerFields;
        public final byte[] responseBody;
        public final int responseCode;
        public final String responseMessage;

        public C6140f(int i, String str, Map<String, List<String>> map, DataSpec mVar, byte[] bArr) {
            super(outline.m3609p(26, "Response code: ", i), mVar, 1);
            this.responseCode = i;
            this.responseMessage = str;
            this.headerFields = map;
            this.responseBody = bArr;
        }
    }

    /* compiled from: HttpDataSource.java */
    /* renamed from: tencent.w6.u$g */
    /* loaded from: classes.dex */
    public static final class C6141g {

        /* renamed from: a */
        public final Map<String, String> f23547a = new HashMap();

        /* renamed from: b */
        public Map<String, String> f23548b;

        /* renamed from: a */
        public synchronized void m1858a(Map<String, String> map) {
            this.f23548b = null;
            this.f23547a.clear();
            this.f23547a.putAll(map);
        }

        /* renamed from: b */
        public synchronized Map<String, String> m1857b() {
            if (this.f23548b == null) {
                this.f23548b = Collections.unmodifiableMap(new HashMap(this.f23547a));
            }
            return this.f23548b;
        }
    }

    /* compiled from: HttpDataSource.java */
    /* renamed from: tencent.w6.u$d */
    /* loaded from: classes.dex */
    public static class C6138d extends IOException {
        public final DataSpec dataSpec;
        public final int type;

        public C6138d(String str, DataSpec mVar, int i) {
            super(str);
            this.dataSpec = mVar;
            this.type = i;
        }

        public C6138d(IOException iOException, DataSpec mVar, int i) {
            super(iOException);
            this.dataSpec = mVar;
            this.type = i;
        }

        public C6138d(String str, IOException iOException, DataSpec mVar, int i) {
            super(str, iOException);
            this.dataSpec = mVar;
            this.type = i;
        }
    }
}
