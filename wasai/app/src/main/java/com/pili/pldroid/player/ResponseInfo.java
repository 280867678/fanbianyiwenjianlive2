package com.pili.pldroid.player;

/* renamed from: com.pili.pldroid.player.a */
/* loaded from: classes.dex */
public class ResponseInfo {

    /* renamed from: e */
    private int f17287e;

    /* renamed from: f */
    private int f17288f;

    /* renamed from: g */
    private int f17289g;

    /* renamed from: h */
    private int f17290h;

    /* renamed from: i */
    private int f17291i;

    /* renamed from: k */
    private long f17293k;

    /* renamed from: l */
    private long f17294l;

    /* renamed from: m */
    private long f17295m;

    /* renamed from: n */
    private String f17296n;

    /* renamed from: a */
    private String f17283a = "";

    /* renamed from: b */
    private String f17284b = "";

    /* renamed from: c */
    private String f17285c = "GET";

    /* renamed from: d */
    private String f17286d = "";

    /* renamed from: j */
    private int f17292j = 200;

    /* renamed from: o */
    private int f17297o = 0;

    /* renamed from: p */
    private int f17298p = 0;

    /* renamed from: q */
    private int f17299q = 0;

    /* renamed from: r */
    private int f17300r = 0;

    /* renamed from: s */
    private int f17301s = 0;

    /* renamed from: t */
    private int f17302t = 0;

    /* renamed from: u */
    private int f17303u = 0;

    /* renamed from: v */
    private int f17304v = 0;

    /* renamed from: a */
    public void m6793a(String str) {
        this.f17283a = str;
    }

    /* renamed from: b */
    public void m6789b(String str) {
        this.f17284b = str;
    }

    /* renamed from: c */
    public void m6785c(String str) {
        this.f17286d = str;
    }

    /* renamed from: a */
    public void m6795a(int i) {
        this.f17287e = i;
    }

    /* renamed from: b */
    public void m6791b(int i) {
        this.f17288f = i;
    }

    /* renamed from: c */
    public void m6787c(int i) {
        this.f17289g = i;
    }

    /* renamed from: d */
    public void m6783d(int i) {
        this.f17290h = i;
    }

    /* renamed from: e */
    public void m6780e(int i) {
        this.f17291i = i;
    }

    /* renamed from: f */
    public void m6778f(int i) {
        this.f17292j = i;
    }

    /* renamed from: a */
    public long m6796a() {
        return this.f17293k;
    }

    /* renamed from: a */
    public void m6794a(long j) {
        this.f17293k = j;
    }

    /* renamed from: b */
    public void m6790b(long j) {
        this.f17294l = j;
    }

    /* renamed from: c */
    public void m6786c(long j) {
        this.f17295m = j;
    }

    /* renamed from: d */
    public void m6782d(String str) {
        this.f17296n = str;
    }

    /* renamed from: b */
    public int m6792b() {
        return this.f17297o;
    }

    /* renamed from: g */
    public void m6776g(int i) {
        this.f17297o = i;
    }

    /* renamed from: c */
    public int m6788c() {
        return this.f17298p;
    }

    /* renamed from: h */
    public void m6774h(int i) {
        this.f17298p = i;
    }

    /* renamed from: d */
    public int m6784d() {
        return this.f17299q;
    }

    /* renamed from: i */
    public void m6772i(int i) {
        this.f17299q = i;
    }

    /* renamed from: e */
    public int m6781e() {
        return this.f17300r;
    }

    /* renamed from: j */
    public void m6771j(int i) {
        this.f17300r = i;
    }

    /* renamed from: f */
    public int m6779f() {
        return this.f17301s;
    }

    /* renamed from: k */
    public void m6770k(int i) {
        this.f17301s = i;
    }

    /* renamed from: g */
    public int m6777g() {
        return this.f17302t;
    }

    /* renamed from: l */
    public void m6769l(int i) {
        this.f17302t = i;
    }

    /* renamed from: h */
    public int m6775h() {
        return this.f17303u;
    }

    /* renamed from: m */
    public void m6768m(int i) {
        this.f17303u = i;
    }

    /* renamed from: i */
    public int m6773i() {
        return this.f17304v;
    }

    /* renamed from: n */
    public void m6767n(int i) {
        this.f17304v = i;
    }

    public String toString() {
        return "{\"url\":\"" + this.f17283a + "\", \"query\":\"" + this.f17284b + "\", \"method\":\"" + this.f17285c + "\", \"ip\":\"" + this.f17286d + "\", \"responseTime\":" + this.f17287e + ", \"dnsTime\":" + this.f17288f + ", \"connectTime\":" + this.f17289g + ", \"firstPacketTime\":" + this.f17290h + ", \"sslTime\":" + this.f17291i + ", \"responseCode\":" + this.f17292j + ", \"sendBytes\":" + this.f17294l + ", \"receiveBytes\":" + this.f17295m + ", \"contentType\":\"" + this.f17296n + "\"}";
    }
}
