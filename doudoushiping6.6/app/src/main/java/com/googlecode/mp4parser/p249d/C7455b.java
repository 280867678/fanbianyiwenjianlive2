package com.googlecode.mp4parser.p249d;

/* renamed from: com.googlecode.mp4parser.d.b */
/* loaded from: classes4.dex */
public class C7455b {

    /* renamed from: a */
    private char[] f24916a;

    /* renamed from: b */
    private int f24917b;

    public C7455b(int i) {
        this.f24916a = new char[i];
    }

    /* renamed from: a */
    public void m45192a(String str) {
        char[] charArray = str.toCharArray();
        int length = this.f24916a.length - this.f24917b;
        if (charArray.length < length) {
            length = charArray.length;
        }
        System.arraycopy(charArray, 0, this.f24916a, this.f24917b, length);
        this.f24917b += length;
    }

    public String toString() {
        return new String(this.f24916a, 0, this.f24917b);
    }

    /* renamed from: a */
    public void m45194a() {
        this.f24917b = 0;
    }

    /* renamed from: a */
    public void m45193a(char c) {
        int i = this.f24917b;
        char[] cArr = this.f24916a;
        if (i < cArr.length - 1) {
            cArr[i] = c;
            this.f24917b = i + 1;
        }
    }

    /* renamed from: b */
    public int m45191b() {
        return this.f24917b;
    }
}
