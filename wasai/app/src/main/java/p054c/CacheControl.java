package p054c;

import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.zhihu.matisse.filter.Filter;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import p054c.p055a.p058c.HttpHeaders;

/* renamed from: c.d */
/* loaded from: classes.dex */
public final class CacheControl {

    /* renamed from: a */
    public static final CacheControl f4865a = new C0880a().m21119a().m21116c();

    /* renamed from: b */
    public static final CacheControl f4866b = new C0880a().m21117b().m21118a(Filter.MAX, TimeUnit.SECONDS).m21116c();
    @Nullable

    /* renamed from: c */
    String f4867c;

    /* renamed from: d */
    private final boolean f4868d;

    /* renamed from: e */
    private final boolean f4869e;

    /* renamed from: f */
    private final int f4870f;

    /* renamed from: g */
    private final int f4871g;

    /* renamed from: h */
    private final boolean f4872h;

    /* renamed from: i */
    private final boolean f4873i;

    /* renamed from: j */
    private final boolean f4874j;

    /* renamed from: k */
    private final int f4875k;

    /* renamed from: l */
    private final int f4876l;

    /* renamed from: m */
    private final boolean f4877m;

    /* renamed from: n */
    private final boolean f4878n;

    /* renamed from: o */
    private final boolean f4879o;

    private CacheControl(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, @Nullable String str) {
        this.f4868d = z;
        this.f4869e = z2;
        this.f4870f = i;
        this.f4871g = i2;
        this.f4872h = z3;
        this.f4873i = z4;
        this.f4874j = z5;
        this.f4875k = i3;
        this.f4876l = i4;
        this.f4877m = z6;
        this.f4878n = z7;
        this.f4879o = z8;
        this.f4867c = str;
    }

    CacheControl(C0880a aVar) {
        this.f4868d = aVar.f4880a;
        this.f4869e = aVar.f4881b;
        this.f4870f = aVar.f4882c;
        this.f4871g = -1;
        this.f4872h = false;
        this.f4873i = false;
        this.f4874j = false;
        this.f4875k = aVar.f4883d;
        this.f4876l = aVar.f4884e;
        this.f4877m = aVar.f4885f;
        this.f4878n = aVar.f4886g;
        this.f4879o = aVar.f4887h;
    }

    /* renamed from: a */
    public boolean m21130a() {
        return this.f4868d;
    }

    /* renamed from: b */
    public boolean m21128b() {
        return this.f4869e;
    }

    /* renamed from: c */
    public int m21127c() {
        return this.f4870f;
    }

    /* renamed from: d */
    public boolean m21126d() {
        return this.f4872h;
    }

    /* renamed from: e */
    public boolean m21125e() {
        return this.f4873i;
    }

    /* renamed from: f */
    public boolean m21124f() {
        return this.f4874j;
    }

    /* renamed from: g */
    public int m21123g() {
        return this.f4875k;
    }

    /* renamed from: h */
    public int m21122h() {
        return this.f4876l;
    }

    /* renamed from: i */
    public boolean m21121i() {
        return this.f4877m;
    }

    /* renamed from: a */
    public static CacheControl m21129a(Headers sVar) {
        String str;
        Headers sVar2 = sVar;
        int a = sVar.m21048a();
        int i = 0;
        boolean z = true;
        String str2 = null;
        boolean z2 = false;
        boolean z3 = false;
        int i2 = -1;
        int i3 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int i4 = -1;
        int i5 = -1;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (i < a) {
            String a2 = sVar2.m21047a(i);
            String b = sVar2.m21042b(i);
            if (a2.equalsIgnoreCase(COSRequestHeaderKey.CACHE_CONTROL)) {
                if (str2 != null) {
                    z = false;
                } else {
                    str2 = b;
                }
            } else if (a2.equalsIgnoreCase("Pragma")) {
                z = false;
            } else {
                i++;
                sVar2 = sVar;
            }
            int i6 = 0;
            while (i6 < b.length()) {
                int a3 = HttpHeaders.m21447a(b, i6, "=,;");
                String trim = b.substring(i6, a3).trim();
                if (a3 == b.length() || b.charAt(a3) == ',' || b.charAt(a3) == ';') {
                    i6 = a3 + 1;
                    str = null;
                } else {
                    int a4 = HttpHeaders.m21448a(b, a3 + 1);
                    if (a4 >= b.length() || b.charAt(a4) != '\"') {
                        i6 = HttpHeaders.m21447a(b, a4, ",;");
                        str = b.substring(a4, i6).trim();
                    } else {
                        int i7 = a4 + 1;
                        int a5 = HttpHeaders.m21447a(b, i7, "\"");
                        str = b.substring(i7, a5);
                        i6 = a5 + 1;
                    }
                }
                if ("no-cache".equalsIgnoreCase(trim)) {
                    z2 = true;
                } else if ("no-store".equalsIgnoreCase(trim)) {
                    z3 = true;
                } else if ("max-age".equalsIgnoreCase(trim)) {
                    i2 = HttpHeaders.m21445b(str, -1);
                } else if ("s-maxage".equalsIgnoreCase(trim)) {
                    i3 = HttpHeaders.m21445b(str, -1);
                } else if ("private".equalsIgnoreCase(trim)) {
                    z4 = true;
                } else if ("public".equalsIgnoreCase(trim)) {
                    z5 = true;
                } else if ("must-revalidate".equalsIgnoreCase(trim)) {
                    z6 = true;
                } else if ("max-stale".equalsIgnoreCase(trim)) {
                    i4 = HttpHeaders.m21445b(str, Filter.MAX);
                } else if ("min-fresh".equalsIgnoreCase(trim)) {
                    i5 = HttpHeaders.m21445b(str, -1);
                } else if ("only-if-cached".equalsIgnoreCase(trim)) {
                    z7 = true;
                } else if ("no-transform".equalsIgnoreCase(trim)) {
                    z8 = true;
                } else if ("immutable".equalsIgnoreCase(trim)) {
                    z9 = true;
                }
            }
            i++;
            sVar2 = sVar;
        }
        return new CacheControl(z2, z3, i2, i3, z4, z5, z6, i4, i5, z7, z8, z9, !z ? null : str2);
    }

    public String toString() {
        String str = this.f4867c;
        if (str != null) {
            return str;
        }
        String j = m21120j();
        this.f4867c = j;
        return j;
    }

    /* renamed from: j */
    private String m21120j() {
        StringBuilder sb = new StringBuilder();
        if (this.f4868d) {
            sb.append("no-cache, ");
        }
        if (this.f4869e) {
            sb.append("no-store, ");
        }
        if (this.f4870f != -1) {
            sb.append("max-age=");
            sb.append(this.f4870f);
            sb.append(", ");
        }
        if (this.f4871g != -1) {
            sb.append("s-maxage=");
            sb.append(this.f4871g);
            sb.append(", ");
        }
        if (this.f4872h) {
            sb.append("private, ");
        }
        if (this.f4873i) {
            sb.append("public, ");
        }
        if (this.f4874j) {
            sb.append("must-revalidate, ");
        }
        if (this.f4875k != -1) {
            sb.append("max-stale=");
            sb.append(this.f4875k);
            sb.append(", ");
        }
        if (this.f4876l != -1) {
            sb.append("min-fresh=");
            sb.append(this.f4876l);
            sb.append(", ");
        }
        if (this.f4877m) {
            sb.append("only-if-cached, ");
        }
        if (this.f4878n) {
            sb.append("no-transform, ");
        }
        if (this.f4879o) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }

    /* compiled from: CacheControl.java */
    /* renamed from: c.d$a */
    /* loaded from: classes.dex */
    public static final class C0880a {

        /* renamed from: a */
        boolean f4880a;

        /* renamed from: b */
        boolean f4881b;

        /* renamed from: c */
        int f4882c = -1;

        /* renamed from: d */
        int f4883d = -1;

        /* renamed from: e */
        int f4884e = -1;

        /* renamed from: f */
        boolean f4885f;

        /* renamed from: g */
        boolean f4886g;

        /* renamed from: h */
        boolean f4887h;

        /* renamed from: a */
        public C0880a m21119a() {
            this.f4880a = true;
            return this;
        }

        /* renamed from: a */
        public C0880a m21118a(int i, TimeUnit timeUnit) {
            if (i >= 0) {
                long seconds = timeUnit.toSeconds(i);
                this.f4883d = seconds > 2147483647L ? Filter.MAX : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxStale < 0: " + i);
        }

        /* renamed from: b */
        public C0880a m21117b() {
            this.f4885f = true;
            return this;
        }

        /* renamed from: c */
        public CacheControl m21116c() {
            return new CacheControl(this);
        }
    }
}
