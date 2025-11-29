package tencent.p216g6;

import java.util.HashMap;
import tencent.p092c9.ImmutableMap;
import tencent.p583s1.outline;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.g6.i */
/* loaded from: classes.dex */
public final class MediaDescription {

    /* renamed from: a */
    public final String f9695a;

    /* renamed from: b */
    public final int f9696b;

    /* renamed from: c */
    public final String f9697c;

    /* renamed from: d */
    public final int f9698d;

    /* renamed from: e */
    public final int f9699e;

    /* renamed from: f */
    public final String f9700f;

    /* renamed from: g */
    public final String f9701g;

    /* renamed from: h */
    public final String f9702h;

    /* renamed from: i */
    public final ImmutableMap<String, String> f9703i;

    /* renamed from: j */
    public final C2111c f9704j;

    /* compiled from: MediaDescription.java */
    /* renamed from: tencent.g6.i$b */
    /* loaded from: classes.dex */
    public static final class C2110b {

        /* renamed from: a */
        public final String f9705a;

        /* renamed from: b */
        public final int f9706b;

        /* renamed from: c */
        public final String f9707c;

        /* renamed from: d */
        public final int f9708d;

        /* renamed from: e */
        public final HashMap<String, String> f9709e = new HashMap<>();

        /* renamed from: f */
        public int f9710f = -1;

        /* renamed from: g */
        public String f9711g;

        /* renamed from: h */
        public String f9712h;

        /* renamed from: i */
        public String f9713i;

        public C2110b(String str, int i, String str2, int i2) {
            this.f9705a = str;
            this.f9706b = i;
            this.f9707c = str2;
            this.f9708d = i2;
        }

        /* renamed from: a */
        public MediaDescription m8479a() {
            try {
                C5817h0.m2426r(this.f9709e.containsKey("rtpmap"));
                int i = C6958m0.f26345a;
                return new MediaDescription(this, ImmutableMap.m9411a(this.f9709e), C2111c.m8478a(this.f9709e.get("rtpmap")), null);
            } catch (ParserException e) {
                throw new IllegalStateException(e);
            }
        }
    }

    /* compiled from: MediaDescription.java */
    /* renamed from: tencent.g6.i$c */
    /* loaded from: classes.dex */
    public static final class C2111c {

        /* renamed from: a */
        public final int f9714a;

        /* renamed from: b */
        public final String f9715b;

        /* renamed from: c */
        public final int f9716c;

        /* renamed from: d */
        public final int f9717d;

        public C2111c(int i, String str, int i2, int i3) {
            this.f9714a = i;
            this.f9715b = str;
            this.f9716c = i2;
            this.f9717d = i3;
        }

        /* renamed from: a */
        public static C2111c m8478a(String str) {
            int i = C6958m0.f26345a;
            int i2 = -1;
            String[] split = str.split(" ", -1);
            C5817h0.m2460f(split.length == 2);
            int b = RtspMessageUtil.m8443b(split[0]);
            String[] R = C6958m0.m635R(split[1], "/");
            C5817h0.m2460f(R.length >= 2);
            int b2 = RtspMessageUtil.m8443b(R[1]);
            if (R.length == 3) {
                i2 = RtspMessageUtil.m8443b(R[2]);
            }
            return new C2111c(b, R[0], b2, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2111c.class != obj.getClass()) {
                return false;
            }
            C2111c cVar = (C2111c) obj;
            return this.f9714a == cVar.f9714a && this.f9715b.equals(cVar.f9715b) && this.f9716c == cVar.f9716c && this.f9717d == cVar.f9717d;
        }

        public int hashCode() {
            return ((outline.m3647S(this.f9715b, (this.f9714a + 217) * 31, 31) + this.f9716c) * 31) + this.f9717d;
        }
    }

    public MediaDescription(C2110b bVar, ImmutableMap tVar, C2111c cVar, C2109a aVar) {
        this.f9695a = bVar.f9705a;
        this.f9696b = bVar.f9706b;
        this.f9697c = bVar.f9707c;
        this.f9698d = bVar.f9708d;
        this.f9700f = bVar.f9711g;
        this.f9701g = bVar.f9712h;
        this.f9699e = bVar.f9710f;
        this.f9702h = bVar.f9713i;
        this.f9703i = tVar;
        this.f9704j = cVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MediaDescription.class != obj.getClass()) {
            return false;
        }
        MediaDescription iVar = (MediaDescription) obj;
        return this.f9695a.equals(iVar.f9695a) && this.f9696b == iVar.f9696b && this.f9697c.equals(iVar.f9697c) && this.f9698d == iVar.f9698d && this.f9699e == iVar.f9699e && this.f9703i.equals(iVar.f9703i) && this.f9704j.equals(iVar.f9704j) && C6958m0.m628a(this.f9700f, iVar.f9700f) && C6958m0.m628a(this.f9701g, iVar.f9701g) && C6958m0.m628a(this.f9702h, iVar.f9702h);
    }

    public int hashCode() {
        String str = this.f9697c;
        int hashCode = (this.f9704j.hashCode() + ((this.f9703i.hashCode() + ((((outline.m3647S(str, (outline.m3647S(this.f9695a, 217, 31) + this.f9696b) * 31, 31) + this.f9698d) * 31) + this.f9699e) * 31)) * 31)) * 31;
        String str2 = this.f9700f;
        int i = 0;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f9701g;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f9702h;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return hashCode3 + i;
    }
}
