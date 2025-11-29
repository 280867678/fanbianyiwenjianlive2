package tencent.p081bu;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.C2805v;
import tencent.p332jt.FormBody;
import tencent.p332jt.HttpUrl;
import tencent.p332jt.MediaType;
import tencent.p332jt.MultipartBody;
import tencent.p332jt.Request;
import tencent.p583s1.outline;
import tencent.p704vt.BufferedSink;

/* renamed from: tencent.bu.y */
/* loaded from: classes.dex */
public final class RequestBuilder {

    /* renamed from: l */
    public static final char[] f6354l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: m */
    public static final Pattern f6355m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* renamed from: a */
    public final String f6356a;

    /* renamed from: b */
    public final HttpUrl f6357b;
    @Nullable

    /* renamed from: c */
    public String f6358c;
    @Nullable

    /* renamed from: d */
    public HttpUrl.C2807a f6359d;

    /* renamed from: e */
    public final Request.C2780a f6360e = new Request.C2780a();

    /* renamed from: f */
    public final C2805v.C2806a f6361f;
    @Nullable

    /* renamed from: g */
    public MediaType f6362g;

    /* renamed from: h */
    public final boolean f6363h;
    @Nullable

    /* renamed from: i */
    public MultipartBody.C2809a f6364i;
    @Nullable

    /* renamed from: j */
    public FormBody.C2804a f6365j;
    @Nullable

    /* renamed from: k */
    public AbstractC2790h0 f6366k;

    /* compiled from: RequestBuilder.java */
    /* renamed from: tencent.bu.y$a */
    /* loaded from: classes.dex */
    public static class C1220a extends AbstractC2790h0 {

        /* renamed from: a */
        public final AbstractC2790h0 f6367a;

        /* renamed from: b */
        public final MediaType f6368b;

        public C1220a(AbstractC2790h0 h0Var, MediaType yVar) {
            this.f6367a = h0Var;
            this.f6368b = yVar;
        }

        @Override // tencent.p332jt.AbstractC2790h0
        /* renamed from: a */
        public long mo7567a() {
            return this.f6367a.mo7567a();
        }

        @Override // tencent.p332jt.AbstractC2790h0
        /* renamed from: b */
        public MediaType mo7566b() {
            return this.f6368b;
        }

        @Override // tencent.p332jt.AbstractC2790h0
        /* renamed from: e */
        public void mo7565e(BufferedSink gVar) {
            this.f6367a.mo7565e(gVar);
        }
    }

    public RequestBuilder(String str, HttpUrl wVar, @Nullable String str2, @Nullable C2805v vVar, @Nullable MediaType yVar, boolean z, boolean z2, boolean z3) {
        this.f6356a = str;
        this.f6357b = wVar;
        this.f6358c = str2;
        this.f6362g = yVar;
        this.f6363h = z;
        if (vVar != null) {
            this.f6361f = vVar.m7603e();
        } else {
            this.f6361f = new C2805v.C2806a();
        }
        if (z2) {
            this.f6365j = new FormBody.C2804a();
        } else if (z3) {
            MultipartBody.C2809a aVar = new MultipartBody.C2809a();
            this.f6364i = aVar;
            MediaType yVar2 = MultipartBody.f12313f;
            Objects.requireNonNull(aVar);
            Objects.requireNonNull(yVar2, "type == null");
            if (yVar2.f12310b.equals("multipart")) {
                aVar.f12322b = yVar2;
                return;
            }
            throw new IllegalArgumentException("multipart != " + yVar2);
        }
    }

    /* renamed from: a */
    public void m9569a(String str, String str2, boolean z) {
        if (z) {
            this.f6365j.m7610a(str, str2);
            return;
        }
        FormBody.C2804a aVar = this.f6365j;
        Objects.requireNonNull(aVar);
        Objects.requireNonNull(str, "name == null");
        aVar.f12281a.add(HttpUrl.m7591c(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, null));
        aVar.f12282b.add(HttpUrl.m7591c(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, null));
    }

    /* renamed from: b */
    public void m9568b(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                this.f6362g = MediaType.m7569b(str2);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(outline.m3662D("Malformed content type: ", str2), e);
            }
        } else {
            this.f6361f.m7598a(str, str2);
        }
    }

    /* renamed from: c */
    public void m9567c(String str, @Nullable String str2, boolean z) {
        String str3 = this.f6358c;
        String str4 = null;
        if (str3 != null) {
            HttpUrl.C2807a m = this.f6357b.m7581m(str3);
            this.f6359d = m;
            if (m != null) {
                this.f6358c = null;
            } else {
                StringBuilder T = outline.m3646T("Malformed URL. Base: ");
                T.append(this.f6357b);
                T.append(", Relative: ");
                T.append(this.f6358c);
                throw new IllegalArgumentException(T.toString());
            }
        }
        if (z) {
            HttpUrl.C2807a aVar = this.f6359d;
            Objects.requireNonNull(aVar);
            Objects.requireNonNull(str, "encodedName == null");
            if (aVar.f12305g == null) {
                aVar.f12305g = new ArrayList();
            }
            aVar.f12305g.add(HttpUrl.m7592b(str, " \"'<>#&=", true, false, true, true));
            List<String> list = aVar.f12305g;
            if (str2 != null) {
                str4 = HttpUrl.m7592b(str2, " \"'<>#&=", true, false, true, true);
            }
            list.add(str4);
            return;
        }
        HttpUrl.C2807a aVar2 = this.f6359d;
        Objects.requireNonNull(aVar2);
        Objects.requireNonNull(str, "name == null");
        if (aVar2.f12305g == null) {
            aVar2.f12305g = new ArrayList();
        }
        aVar2.f12305g.add(HttpUrl.m7592b(str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true));
        List<String> list2 = aVar2.f12305g;
        if (str2 != null) {
            str4 = HttpUrl.m7592b(str2, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true);
        }
        list2.add(str4);
    }
}
