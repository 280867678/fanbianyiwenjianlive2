package tencent.p332jt;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import tencent.p363kt.C3002e;
import tencent.p704vt.BufferedSink;
import tencent.p704vt.C5969f;

/* renamed from: tencent.jt.t */
/* loaded from: classes.dex */
public final class FormBody extends AbstractC2790h0 {

    /* renamed from: c */
    public static final MediaType f12278c = MediaType.m7569b("application/x-www-form-urlencoded");

    /* renamed from: a */
    public final List<String> f12279a;

    /* renamed from: b */
    public final List<String> f12280b;

    /* compiled from: FormBody.java */
    /* renamed from: tencent.jt.t$a */
    /* loaded from: classes.dex */
    public static final class C2804a {

        /* renamed from: a */
        public final List<String> f12281a = new ArrayList();

        /* renamed from: b */
        public final List<String> f12282b = new ArrayList();

        /* renamed from: a */
        public C2804a m7610a(String str, String str2) {
            Objects.requireNonNull(str, "name == null");
            Objects.requireNonNull(str2, "value == null");
            this.f12281a.add(HttpUrl.m7591c(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, null));
            this.f12282b.add(HttpUrl.m7591c(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, null));
            return this;
        }
    }

    public FormBody(List<String> list, List<String> list2) {
        this.f12279a = C3002e.m7294n(list);
        this.f12280b = C3002e.m7294n(list2);
    }

    @Override // tencent.p332jt.AbstractC2790h0
    /* renamed from: a */
    public long mo7567a() {
        return m7611f(null, true);
    }

    @Override // tencent.p332jt.AbstractC2790h0
    /* renamed from: b */
    public MediaType mo7566b() {
        return f12278c;
    }

    @Override // tencent.p332jt.AbstractC2790h0
    /* renamed from: e */
    public void mo7565e(BufferedSink gVar) {
        m7611f(gVar, false);
    }

    /* renamed from: f */
    public final long m7611f(@Nullable BufferedSink gVar, boolean z) {
        C5969f fVar;
        if (z) {
            fVar = new C5969f();
        } else {
            fVar = gVar.mo2075c();
        }
        int size = this.f12279a.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                fVar.m2112y0(38);
            }
            fVar.m2133E0(this.f12279a.get(i));
            fVar.m2112y0(61);
            fVar.m2133E0(this.f12280b.get(i));
        }
        if (!z) {
            return 0L;
        }
        long j = fVar.f22791b;
        fVar.m2129b();
        return j;
    }
}
