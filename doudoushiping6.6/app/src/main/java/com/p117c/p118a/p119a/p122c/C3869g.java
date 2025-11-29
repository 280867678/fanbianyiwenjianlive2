package com.p117c.p118a.p119a.p122c;

import com.one.cucumber.entity.event.WatchPreEvent;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.c.g */
/* loaded from: classes2.dex */
public class C3869g {

    /* renamed from: a */
    private byte f11358a;

    /* renamed from: b */
    private byte f11359b;

    /* renamed from: c */
    private byte f11360c;

    /* renamed from: d */
    private byte f11361d;

    /* renamed from: e */
    private byte f11362e;

    /* renamed from: f */
    private byte f11363f;

    /* renamed from: g */
    private boolean f11364g;

    /* renamed from: h */
    private int f11365h;

    public C3869g() {
    }

    public C3869g(ByteBuffer byteBuffer) {
        long b = C3928g.m57280b(byteBuffer);
        this.f11358a = (byte) (((-268435456) & b) >> 28);
        this.f11359b = (byte) ((201326592 & b) >> 26);
        this.f11360c = (byte) ((50331648 & b) >> 24);
        this.f11361d = (byte) ((12582912 & b) >> 22);
        this.f11362e = (byte) ((3145728 & b) >> 20);
        this.f11363f = (byte) ((917504 & b) >> 17);
        this.f11364g = ((65536 & b) >> 16) > 0;
        this.f11365h = (int) (b & 65535);
    }

    /* renamed from: a */
    public void m57594a(ByteBuffer byteBuffer) {
        C3930i.m57260b(byteBuffer, (this.f11358a << 28) | 0 | (this.f11359b << 26) | (this.f11360c << 24) | (this.f11361d << 22) | (this.f11362e << WatchPreEvent.NO_CHIOCE) | (this.f11363f << 17) | ((this.f11364g ? 1 : 0) << 16) | this.f11365h);
    }

    /* renamed from: a */
    public int m57596a() {
        return this.f11358a;
    }

    /* renamed from: a */
    public void m57595a(int i) {
        this.f11358a = (byte) i;
    }

    /* renamed from: b */
    public int m57592b() {
        return this.f11360c;
    }

    /* renamed from: b */
    public void m57591b(int i) {
        this.f11360c = (byte) i;
    }

    /* renamed from: c */
    public int m57590c() {
        return this.f11361d;
    }

    /* renamed from: c */
    public void m57589c(int i) {
        this.f11361d = (byte) i;
    }

    /* renamed from: d */
    public int m57588d() {
        return this.f11362e;
    }

    /* renamed from: d */
    public void m57587d(int i) {
        this.f11362e = (byte) i;
    }

    /* renamed from: e */
    public int m57586e() {
        return this.f11363f;
    }

    /* renamed from: e */
    public void m57585e(int i) {
        this.f11363f = (byte) i;
    }

    /* renamed from: f */
    public boolean m57584f() {
        return this.f11364g;
    }

    /* renamed from: a */
    public void m57593a(boolean z) {
        this.f11364g = z;
    }

    /* renamed from: g */
    public int m57582g() {
        return this.f11365h;
    }

    /* renamed from: f */
    public void m57583f(int i) {
        this.f11365h = i;
    }

    public String toString() {
        return "SampleFlags{reserved=" + ((int) this.f11358a) + ", isLeading=" + ((int) this.f11359b) + ", depOn=" + ((int) this.f11360c) + ", isDepOn=" + ((int) this.f11361d) + ", hasRedundancy=" + ((int) this.f11362e) + ", padValue=" + ((int) this.f11363f) + ", isDiffSample=" + this.f11364g + ", degradPrio=" + this.f11365h + '}';
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C3869g gVar = (C3869g) obj;
        return this.f11359b == gVar.f11359b && this.f11358a == gVar.f11358a && this.f11365h == gVar.f11365h && this.f11360c == gVar.f11360c && this.f11362e == gVar.f11362e && this.f11361d == gVar.f11361d && this.f11364g == gVar.f11364g && this.f11363f == gVar.f11363f;
    }

    public int hashCode() {
        return (((((((((((((this.f11358a * 31) + this.f11359b) * 31) + this.f11360c) * 31) + this.f11361d) * 31) + this.f11362e) * 31) + this.f11363f) * 31) + (this.f11364g ? 1 : 0)) * 31) + this.f11365h;
    }
}
