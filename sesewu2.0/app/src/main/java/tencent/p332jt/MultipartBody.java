package tencent.p332jt;

import com.umeng.commonsdk.proguard.TType;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import javax.annotation.Nullable;
import tencent.p363kt.C3002e;
import tencent.p704vt.BufferedSink;
import tencent.p704vt.ByteString;
import tencent.p704vt.C5969f;

/* renamed from: tencent.jt.z */
/* loaded from: classes.dex */
public final class MultipartBody extends AbstractC2790h0 {

    /* renamed from: e */
    public static final MediaType f12312e = MediaType.m7569b("multipart/mixed");

    /* renamed from: f */
    public static final MediaType f12313f = MediaType.m7569b("multipart/form-data");

    /* renamed from: g */
    public static final byte[] f12314g = {58, 32};

    /* renamed from: h */
    public static final byte[] f12315h = {TType.f4283k, 10};

    /* renamed from: i */
    public static final byte[] f12316i = {45, 45};

    /* renamed from: a */
    public final ByteString f12317a;

    /* renamed from: b */
    public final MediaType f12318b;

    /* renamed from: c */
    public final List<C2810b> f12319c;

    /* renamed from: d */
    public long f12320d = -1;

    /* compiled from: MultipartBody.java */
    /* renamed from: tencent.jt.z$a */
    /* loaded from: classes.dex */
    public static final class C2809a {

        /* renamed from: a */
        public final ByteString f12321a;

        /* renamed from: b */
        public MediaType f12322b = MultipartBody.f12312e;

        /* renamed from: c */
        public final List<C2810b> f12323c = new ArrayList();

        public C2809a() {
            String uuid = UUID.randomUUID().toString();
            this.f12321a = ByteString.m2106i(uuid);
        }
    }

    /* compiled from: MultipartBody.java */
    /* renamed from: tencent.jt.z$b */
    /* loaded from: classes.dex */
    public static final class C2810b {
        @Nullable

        /* renamed from: a */
        public final C2805v f12324a;

        /* renamed from: b */
        public final AbstractC2790h0 f12325b;

        public C2810b(@Nullable C2805v vVar, AbstractC2790h0 h0Var) {
            this.f12324a = vVar;
            this.f12325b = h0Var;
        }

        /* renamed from: a */
        public static C2810b m7562a(@Nullable C2805v vVar, AbstractC2790h0 h0Var) {
            Objects.requireNonNull(h0Var, "body == null");
            if (vVar != null && vVar.m7605c("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            } else if (vVar == null || vVar.m7605c("Content-Length") == null) {
                return new C2810b(vVar, h0Var);
            } else {
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
        }
    }

    static {
        MediaType.m7569b("multipart/alternative");
        MediaType.m7569b("multipart/digest");
        MediaType.m7569b("multipart/parallel");
    }

    public MultipartBody(ByteString iVar, MediaType yVar, List<C2810b> list) {
        this.f12317a = iVar;
        this.f12318b = MediaType.m7569b(yVar + "; boundary=" + iVar.mo2047s());
        this.f12319c = C3002e.m7294n(list);
    }

    /* renamed from: f */
    public static void m7564f(StringBuilder sb, String str) {
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == '\n') {
                sb.append("%0A");
            } else if (charAt == '\r') {
                sb.append("%0D");
            } else if (charAt != '\"') {
                sb.append(charAt);
            } else {
                sb.append("%22");
            }
        }
        sb.append('\"');
    }

    @Override // tencent.p332jt.AbstractC2790h0
    /* renamed from: a */
    public long mo7567a() {
        long j = this.f12320d;
        if (j != -1) {
            return j;
        }
        long g = m7563g(null, true);
        this.f12320d = g;
        return g;
    }

    @Override // tencent.p332jt.AbstractC2790h0
    /* renamed from: b */
    public MediaType mo7566b() {
        return this.f12318b;
    }

    @Override // tencent.p332jt.AbstractC2790h0
    /* renamed from: e */
    public void mo7565e(BufferedSink gVar) {
        m7563g(gVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public final long m7563g(@Nullable BufferedSink gVar, boolean z) {
        C5969f fVar;
        if (z) {
            gVar = new C5969f();
            fVar = gVar;
        } else {
            fVar = 0;
        }
        int size = this.f12319c.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            C2810b bVar = this.f12319c.get(i);
            C2805v vVar = bVar.f12324a;
            AbstractC2790h0 h0Var = bVar.f12325b;
            gVar.write(f12316i);
            gVar.mo2090G(this.f12317a);
            gVar.write(f12315h);
            if (vVar != null) {
                int g = vVar.m7601g();
                for (int i2 = 0; i2 < g; i2++) {
                    gVar.mo2088b0(vVar.m7604d(i2)).write(f12314g).mo2088b0(vVar.m7600h(i2)).write(f12315h);
                }
            }
            MediaType b = h0Var.mo7566b();
            if (b != null) {
                gVar.mo2088b0("Content-Type: ").mo2088b0(b.f12309a).write(f12315h);
            }
            long a = h0Var.mo7567a();
            if (a != -1) {
                gVar.mo2088b0("Content-Length: ").mo2087c0(a).write(f12315h);
            } else if (z) {
                fVar.m2129b();
                return -1L;
            }
            byte[] bArr = f12315h;
            gVar.write(bArr);
            if (z) {
                j += a;
            } else {
                h0Var.mo7565e(gVar);
            }
            gVar.write(bArr);
        }
        byte[] bArr2 = f12316i;
        gVar.write(bArr2);
        gVar.mo2090G(this.f12317a);
        gVar.write(bArr2);
        gVar.write(f12315h);
        if (!z) {
            return j;
        }
        long j2 = j + fVar.f22791b;
        fVar.m2129b();
        return j2;
    }
}
