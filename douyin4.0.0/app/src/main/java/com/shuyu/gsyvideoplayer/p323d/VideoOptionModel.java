package com.shuyu.gsyvideoplayer.p323d;

/* renamed from: com.shuyu.gsyvideoplayer.d.c */
/* loaded from: classes2.dex */
public class VideoOptionModel {

    /* renamed from: a */
    public static final int f33724a = 0;

    /* renamed from: b */
    public static final int f33725b = 1;

    /* renamed from: c */
    int f33726c;

    /* renamed from: d */
    int f33727d;

    /* renamed from: e */
    int f33728e;

    /* renamed from: f */
    String f33729f;

    /* renamed from: g */
    String f33730g;

    public VideoOptionModel(int i, String str, int i2) {
        this.f33726c = 0;
        this.f33727d = i;
        this.f33729f = str;
        this.f33728e = i2;
        this.f33726c = 0;
    }

    public VideoOptionModel(int i, String str, String str2) {
        this.f33726c = 0;
        this.f33727d = i;
        this.f33729f = str;
        this.f33730g = str2;
        this.f33726c = 1;
    }

    /* renamed from: a */
    public int m5562a() {
        return this.f33726c;
    }

    /* renamed from: a */
    public void m5561a(int i) {
        this.f33726c = i;
    }

    /* renamed from: b */
    public int m5559b() {
        return this.f33727d;
    }

    /* renamed from: b */
    public void m5558b(int i) {
        this.f33727d = i;
    }

    /* renamed from: c */
    public int m5556c() {
        return this.f33728e;
    }

    /* renamed from: c */
    public void m5555c(int i) {
        this.f33728e = i;
        this.f33726c = 0;
    }

    /* renamed from: d */
    public String m5554d() {
        return this.f33729f;
    }

    /* renamed from: a */
    public void m5560a(String str) {
        this.f33729f = str;
    }

    /* renamed from: e */
    public String m5553e() {
        return this.f33730g;
    }

    /* renamed from: b */
    public void m5557b(String str) {
        this.f33730g = str;
        this.f33726c = 1;
    }
}
