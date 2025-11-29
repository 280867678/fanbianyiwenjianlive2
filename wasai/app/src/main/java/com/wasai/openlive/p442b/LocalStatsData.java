package com.wasai.openlive.p442b;

import java.util.Locale;

/* renamed from: com.wasai.openlive.b.a */
/* loaded from: classes2.dex */
public class LocalStatsData extends StatsData {

    /* renamed from: a */
    private int f23603a;

    /* renamed from: b */
    private int f23604b;

    /* renamed from: c */
    private int f23605c;

    /* renamed from: d */
    private int f23606d;

    /* renamed from: e */
    private int f23607e;

    /* renamed from: f */
    private double f23608f;

    /* renamed from: g */
    private double f23609g;

    /* renamed from: h */
    private int f23610h;

    /* renamed from: i */
    private int f23611i;

    public String toString() {
        return String.format(Locale.getDefault(), "Local(%d)\n\n%dx%d %dfps\nLastMile delay: %d ms\nVideo tx/rx (kbps): %d/%d\nAudio tx/rx (kbps): %d/%d\nCPU: app/total %.1f%%/%.1f%%\nQuality tx/rx: %s/%s\nLoss tx/rx: %d%%/%d%%", Long.valueOf(m3286j()), Integer.valueOf(m3284k()), Integer.valueOf(m3283l()), Integer.valueOf(m3282m()), Integer.valueOf(m3319a()), Integer.valueOf(m3316b()), Integer.valueOf(m3313c()), Integer.valueOf(m3311d()), Integer.valueOf(m3309e()), Double.valueOf(m3307f()), Double.valueOf(m3305g()), m3280o(), m3281n(), Integer.valueOf(m3303h()), Integer.valueOf(m3302i()));
    }

    /* renamed from: a */
    public int m3319a() {
        return this.f23603a;
    }

    /* renamed from: a */
    public void m3317a(int i) {
        this.f23603a = i;
    }

    /* renamed from: b */
    public int m3316b() {
        return this.f23604b;
    }

    /* renamed from: b */
    public void m3314b(int i) {
        this.f23604b = i;
    }

    /* renamed from: c */
    public int m3313c() {
        return this.f23605c;
    }

    /* renamed from: c */
    public void m3312c(int i) {
        this.f23605c = i;
    }

    /* renamed from: d */
    public int m3311d() {
        return this.f23606d;
    }

    /* renamed from: d */
    public void m3310d(int i) {
        this.f23606d = i;
    }

    /* renamed from: e */
    public int m3309e() {
        return this.f23607e;
    }

    /* renamed from: e */
    public void m3308e(int i) {
        this.f23607e = i;
    }

    /* renamed from: f */
    public double m3307f() {
        return this.f23608f;
    }

    /* renamed from: a */
    public void m3318a(double d) {
        this.f23608f = d;
    }

    /* renamed from: g */
    public double m3305g() {
        return this.f23609g;
    }

    /* renamed from: b */
    public void m3315b(double d) {
        this.f23609g = d;
    }

    /* renamed from: h */
    public int m3303h() {
        return this.f23610h;
    }

    /* renamed from: f */
    public void m3306f(int i) {
        this.f23610h = i;
    }

    /* renamed from: i */
    public int m3302i() {
        return this.f23611i;
    }

    /* renamed from: g */
    public void m3304g(int i) {
        this.f23611i = i;
    }
}
