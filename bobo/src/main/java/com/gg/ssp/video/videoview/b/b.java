package com.gg.ssp.video.videoview.b;

/* compiled from: DecoderPlan */
public class b {
    private int a;
    private String b;
    private String c;

    public b(int i, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public int a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public String toString() {
        return "id = " + this.a + ", classPath = " + this.b + ", desc = " + this.c;
    }
}
