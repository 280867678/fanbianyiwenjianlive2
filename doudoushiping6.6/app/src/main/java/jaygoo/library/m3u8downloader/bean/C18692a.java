package jaygoo.library.m3u8downloader.bean;

import jaygoo.library.m3u8downloader.p476b.C18690d;

/* renamed from: jaygoo.library.m3u8downloader.bean.a */
/* loaded from: classes.dex */
public class C18692a {

    /* renamed from: a */
    private String f59440a;

    /* renamed from: b */
    private String f59441b;

    /* renamed from: c */
    private int f59442c = 3;

    /* renamed from: d */
    private long f59443d;

    /* renamed from: e */
    private float f59444e;

    /* renamed from: f */
    private M3U8 f59445f;

    /* renamed from: g */
    private String f59446g;

    private C18692a() {
    }

    public C18692a(String str) {
        this.f59440a = str;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C18692a)) {
            return false;
        }
        C18692a aVar = (C18692a) obj;
        String str = this.f59440a;
        return str != null && str.equals(aVar.m14833e());
    }

    /* renamed from: a */
    public String m14844a() {
        return this.f59441b;
    }

    /* renamed from: a */
    public void m14840a(String str) {
        this.f59441b = str;
    }

    /* renamed from: b */
    public String m14838b() {
        if (this.f59443d == 0) {
            return "";
        }
        return C18690d.m14866b(this.f59443d) + "/s";
    }

    /* renamed from: c */
    public String m14836c() {
        M3U8 m3u8 = this.f59445f;
        return m3u8 == null ? "" : m3u8.getFormatFileSize();
    }

    /* renamed from: d */
    public float m14834d() {
        return this.f59444e;
    }

    /* renamed from: a */
    public void m14843a(float f) {
        this.f59444e = f;
    }

    /* renamed from: e */
    public String m14833e() {
        return this.f59440a;
    }

    /* renamed from: b */
    public void m14837b(String str) {
        this.f59440a = str;
    }

    /* renamed from: f */
    public int m14832f() {
        return this.f59442c;
    }

    /* renamed from: a */
    public void m14842a(int i) {
        this.f59442c = i;
    }

    /* renamed from: g */
    public long m14831g() {
        return this.f59443d;
    }

    /* renamed from: a */
    public void m14841a(long j) {
        this.f59443d = j;
    }

    /* renamed from: h */
    public M3U8 m14830h() {
        return this.f59445f;
    }

    /* renamed from: a */
    public void m14839a(M3U8 m3u8) {
        this.f59445f = m3u8;
    }

    public String toString() {
        return "M3U8Task{url='" + this.f59440a + "', state=" + this.f59442c + ", speed=" + this.f59443d + ", progress=" + this.f59444e + ", m3U8=" + this.f59445f + '}';
    }

    /* renamed from: i */
    public String m14829i() {
        return this.f59446g;
    }

    /* renamed from: c */
    public void m14835c(String str) {
        this.f59446g = str;
    }
}
