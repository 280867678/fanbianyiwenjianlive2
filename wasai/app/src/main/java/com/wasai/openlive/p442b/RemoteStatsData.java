package com.wasai.openlive.p442b;

import java.util.Locale;

/* renamed from: com.wasai.openlive.b.b */
/* loaded from: classes2.dex */
public class RemoteStatsData extends StatsData {

    /* renamed from: a */
    private int f23612a;

    /* renamed from: b */
    private int f23613b;

    /* renamed from: c */
    private int f23614c;

    /* renamed from: d */
    private int f23615d;

    /* renamed from: e */
    private String f23616e;

    public String toString() {
        return String.format(Locale.getDefault(), "Remote(%d)\n\n%dx%d %dfps\nQuality tx/rx: %s/%s\nVideo delay: %d ms\nAudio net delay/jitter: %dms/%dms\nAudio loss/quality: %d%%/%s", Long.valueOf(m3286j()), Integer.valueOf(m3284k()), Integer.valueOf(m3283l()), Integer.valueOf(m3282m()), m3280o(), m3281n(), Integer.valueOf(m3301a()), Integer.valueOf(m3298b()), Integer.valueOf(m3296c()), Integer.valueOf(m3294d()), m3292e());
    }

    /* renamed from: a */
    public int m3301a() {
        return this.f23612a;
    }

    /* renamed from: a */
    public void m3300a(int i) {
        this.f23612a = i;
    }

    /* renamed from: b */
    public int m3298b() {
        return this.f23613b;
    }

    /* renamed from: b */
    public void m3297b(int i) {
        this.f23613b = i;
    }

    /* renamed from: c */
    public int m3296c() {
        return this.f23614c;
    }

    /* renamed from: c */
    public void m3295c(int i) {
        this.f23614c = i;
    }

    /* renamed from: d */
    public int m3294d() {
        return this.f23615d;
    }

    /* renamed from: d */
    public void m3293d(int i) {
        this.f23615d = i;
    }

    /* renamed from: e */
    public String m3292e() {
        return this.f23616e;
    }

    /* renamed from: a */
    public void m3299a(String str) {
        this.f23616e = str;
    }
}
