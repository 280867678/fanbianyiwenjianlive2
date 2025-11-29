package com.google.android.exoplayer2.extractor.p185b;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.EOFException;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.b.e */
/* loaded from: classes.dex */
final class OggPageHeader {

    /* renamed from: a */
    public static final int f15922a = 27;

    /* renamed from: b */
    public static final int f15923b = 255;

    /* renamed from: c */
    public static final int f15924c = 65025;

    /* renamed from: d */
    public static final int f15925d = 65307;

    /* renamed from: o */
    private static final int f15926o = C2855ab.m22906h("OggS");

    /* renamed from: e */
    public int f15927e;

    /* renamed from: f */
    public int f15928f;

    /* renamed from: g */
    public long f15929g;

    /* renamed from: h */
    public long f15930h;

    /* renamed from: i */
    public long f15931i;

    /* renamed from: j */
    public long f15932j;

    /* renamed from: k */
    public int f15933k;

    /* renamed from: l */
    public int f15934l;

    /* renamed from: m */
    public int f15935m;

    /* renamed from: n */
    public final int[] f15936n = new int[255];

    /* renamed from: p */
    private final ParsableByteArray f15937p = new ParsableByteArray(255);

    /* renamed from: a */
    public void m25788a() {
        this.f15927e = 0;
        this.f15928f = 0;
        this.f15929g = 0L;
        this.f15930h = 0L;
        this.f15931i = 0L;
        this.f15932j = 0L;
        this.f15933k = 0;
        this.f15934l = 0;
        this.f15935m = 0;
    }

    /* renamed from: a */
    public boolean m25787a(ExtractorInput fVar, boolean z) throws IOException, InterruptedException {
        this.f15937p.m22785a();
        m25788a();
        if (!(fVar.mo25710d() == -1 || fVar.mo25710d() - fVar.mo25718b() >= 27) || !fVar.mo25714b(this.f15937p.f20508a, 0, 27, true)) {
            if (z) {
                return false;
            }
            throw new EOFException();
        } else if (this.f15937p.m22758q() == f15926o) {
            this.f15927e = this.f15937p.m22767h();
            if (this.f15927e == 0) {
                this.f15928f = this.f15937p.m22767h();
                this.f15929g = this.f15937p.m22753v();
                this.f15930h = this.f15937p.m22757r();
                this.f15931i = this.f15937p.m22757r();
                this.f15932j = this.f15937p.m22757r();
                this.f15933k = this.f15937p.m22767h();
                this.f15934l = this.f15933k + 27;
                this.f15937p.m22785a();
                fVar.mo25711c(this.f15937p.f20508a, 0, this.f15933k);
                for (int i = 0; i < this.f15933k; i++) {
                    this.f15936n[i] = this.f15937p.m22767h();
                    this.f15935m += this.f15936n[i];
                }
                return true;
            } else if (z) {
                return false;
            } else {
                throw new ParserException("unsupported bit stream revision");
            }
        } else if (z) {
            return false;
        } else {
            throw new ParserException("expected OggS capture pattern at begin of page");
        }
    }
}
