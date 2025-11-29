package tencent.p216g6;

import android.net.Uri;
import java.util.HashMap;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.ImmutableMap;
import tencent.p583s1.outline;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.g6.a0 */
/* loaded from: classes.dex */
public final class SessionDescription {

    /* renamed from: a */
    public final ImmutableMap<String, String> f9648a;

    /* renamed from: b */
    public final ImmutableList<MediaDescription> f9649b;

    /* renamed from: c */
    public final String f9650c;

    /* renamed from: d */
    public final String f9651d;

    /* renamed from: e */
    public final String f9652e;

    /* renamed from: f */
    public final int f9653f;

    /* renamed from: g */
    public final Uri f9654g;

    /* renamed from: h */
    public final String f9655h;

    /* renamed from: i */
    public final String f9656i;

    /* renamed from: j */
    public final String f9657j;

    /* renamed from: k */
    public final String f9658k;

    /* renamed from: l */
    public final String f9659l;

    /* compiled from: SessionDescription.java */
    /* renamed from: tencent.g6.a0$b */
    /* loaded from: classes.dex */
    public static final class C2101b {

        /* renamed from: a */
        public final HashMap<String, String> f9660a = new HashMap<>();

        /* renamed from: b */
        public final ImmutableList.C1320a<MediaDescription> f9661b = new ImmutableList.C1320a<>();

        /* renamed from: c */
        public int f9662c = -1;

        /* renamed from: d */
        public String f9663d;

        /* renamed from: e */
        public String f9664e;

        /* renamed from: f */
        public String f9665f;

        /* renamed from: g */
        public Uri f9666g;

        /* renamed from: h */
        public String f9667h;

        /* renamed from: i */
        public String f9668i;

        /* renamed from: j */
        public String f9669j;

        /* renamed from: k */
        public String f9670k;

        /* renamed from: l */
        public String f9671l;

        /* renamed from: a */
        public SessionDescription m8482a() {
            if (this.f9663d != null && this.f9664e != null && this.f9665f != null) {
                return new SessionDescription(this, null);
            }
            throw new IllegalStateException("One of more mandatory SDP fields are not set.");
        }
    }

    public SessionDescription(C2101b bVar, C2100a aVar) {
        this.f9648a = ImmutableMap.m9411a(bVar.f9660a);
        this.f9649b = bVar.f9661b.m9420c();
        String str = bVar.f9663d;
        int i = C6958m0.f26345a;
        this.f9650c = str;
        this.f9651d = bVar.f9664e;
        this.f9652e = bVar.f9665f;
        this.f9654g = bVar.f9666g;
        this.f9655h = bVar.f9667h;
        this.f9653f = bVar.f9662c;
        this.f9656i = bVar.f9668i;
        this.f9657j = bVar.f9670k;
        this.f9658k = bVar.f9671l;
        this.f9659l = bVar.f9669j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SessionDescription.class != obj.getClass()) {
            return false;
        }
        SessionDescription a0Var = (SessionDescription) obj;
        return this.f9653f == a0Var.f9653f && this.f9648a.equals(a0Var.f9648a) && this.f9649b.equals(a0Var.f9649b) && this.f9651d.equals(a0Var.f9651d) && this.f9650c.equals(a0Var.f9650c) && this.f9652e.equals(a0Var.f9652e) && C6958m0.m628a(this.f9659l, a0Var.f9659l) && C6958m0.m628a(this.f9654g, a0Var.f9654g) && C6958m0.m628a(this.f9657j, a0Var.f9657j) && C6958m0.m628a(this.f9658k, a0Var.f9658k) && C6958m0.m628a(this.f9655h, a0Var.f9655h) && C6958m0.m628a(this.f9656i, a0Var.f9656i);
    }

    public int hashCode() {
        int S = (outline.m3647S(this.f9652e, outline.m3647S(this.f9650c, outline.m3647S(this.f9651d, (this.f9649b.hashCode() + ((this.f9648a.hashCode() + 217) * 31)) * 31, 31), 31), 31) + this.f9653f) * 31;
        String str = this.f9659l;
        int i = 0;
        int hashCode = (S + (str == null ? 0 : str.hashCode())) * 31;
        Uri uri = this.f9654g;
        int hashCode2 = (hashCode + (uri == null ? 0 : uri.hashCode())) * 31;
        String str2 = this.f9657j;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f9658k;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f9655h;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f9656i;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode5 + i;
    }
}
