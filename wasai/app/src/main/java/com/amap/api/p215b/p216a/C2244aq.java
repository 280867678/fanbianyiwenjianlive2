package com.amap.api.p215b.p216a;

/* compiled from: DexDownloadItem.java */
/* renamed from: com.amap.api.b.a.aq */
/* loaded from: classes.dex */
public class C2244aq {

    /* renamed from: a */
    String f11025a;

    /* renamed from: b */
    String f11026b;

    /* renamed from: c */
    String f11027c;

    /* renamed from: d */
    String f11028d;

    /* renamed from: e */
    int f11029e;

    /* renamed from: f */
    int f11030f;

    /* renamed from: g */
    private String f11031g;

    /* renamed from: h */
    private String f11032h;

    /* renamed from: i */
    private boolean f11033i;

    /* renamed from: j */
    private boolean f11034j;

    public C2244aq(String str, String str2, String str3) {
        this(str, str2, str3, false);
    }

    public C2244aq(String str, String str2, String str3, boolean z) {
        this.f11033i = false;
        this.f11034j = false;
        this.f11031g = str;
        this.f11032h = str2;
        this.f11033i = z;
        try {
            String[] split = str.split("/");
            int length = split.length;
            if (length > 1) {
                this.f11025a = split[length - 1];
                String[] split2 = this.f11025a.split("_");
                this.f11026b = split2[0];
                this.f11027c = split2[2];
                this.f11028d = split2[1];
                this.f11029e = Integer.parseInt(split2[3]);
                this.f11030f = Integer.parseInt(split2[4].split("\\.")[0]);
            }
        } catch (Throwable th) {
            C2261ba.m13494a(th, "DexDownloadItem", "DexDownloadItem");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m13587a() {
        return this.f11031g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public String m13585b() {
        return this.f11032h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public String m13584c() {
        return this.f11027c;
    }

    /* renamed from: d */
    public boolean m13583d() {
        return this.f11033i;
    }

    /* renamed from: e */
    public boolean m13582e() {
        return this.f11034j;
    }

    /* renamed from: a */
    public void m13586a(boolean z) {
        this.f11034j = z;
    }
}
