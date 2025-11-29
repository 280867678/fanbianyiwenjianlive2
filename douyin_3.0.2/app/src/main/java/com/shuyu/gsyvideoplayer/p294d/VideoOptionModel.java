package com.shuyu.gsyvideoplayer.p294d;

/* renamed from: com.shuyu.gsyvideoplayer.d.c */
/* loaded from: classes2.dex */
public class VideoOptionModel {

    /* renamed from: a */
    public static final int f30091a = 0;

    /* renamed from: b */
    public static final int f30092b = 1;

    /* renamed from: c */
    int f30093c;

    /* renamed from: d */
    int f30094d;

    /* renamed from: e */
    int f30095e;

    /* renamed from: f */
    String f30096f;

    /* renamed from: g */
    String f30097g;

    public VideoOptionModel(int i, String str, int i2) {
        this.f30093c = 0;
        this.f30094d = i;
        this.f30096f = str;
        this.f30095e = i2;
        this.f30093c = 0;
    }

    public VideoOptionModel(int i, String str, String str2) {
        this.f30093c = 0;
        this.f30094d = i;
        this.f30096f = str;
        this.f30097g = str2;
        this.f30093c = 1;
    }

    /* renamed from: a */
    public int m5641a() {
        return this.f30093c;
    }

    /* renamed from: a */
    public void m5640a(int i) {
        this.f30093c = i;
    }

    /* renamed from: b */
    public int m5638b() {
        return this.f30094d;
    }

    /* renamed from: b */
    public void m5637b(int i) {
        this.f30094d = i;
    }

    /* renamed from: c */
    public int m5635c() {
        return this.f30095e;
    }

    /* renamed from: c */
    public void m5634c(int i) {
        this.f30095e = i;
        this.f30093c = 0;
    }

    /* renamed from: d */
    public String m5633d() {
        return this.f30096f;
    }

    /* renamed from: a */
    public void m5639a(String str) {
        this.f30096f = str;
    }

    /* renamed from: e */
    public String m5632e() {
        return this.f30097g;
    }

    /* renamed from: b */
    public void m5636b(String str) {
        this.f30097g = str;
        this.f30093c = 1;
    }
}
