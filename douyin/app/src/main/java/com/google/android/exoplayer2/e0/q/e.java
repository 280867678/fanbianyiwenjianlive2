package com.google.android.exoplayer2.e0.q;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;
import java.io.EOFException;
import java.io.IOException;

/* compiled from: OggPageHeader.java */
/* loaded from: classes.dex */
final class e {
    public static final int l = 27;
    public static final int m = 255;
    public static final int n = 65025;
    public static final int o = 65307;
    private static final int p = b0.d("OggS");

    /* renamed from: a  reason: collision with root package name */
    public int f4660a;

    /* renamed from: b  reason: collision with root package name */
    public int f4661b;

    /* renamed from: c  reason: collision with root package name */
    public long f4662c;

    /* renamed from: d  reason: collision with root package name */
    public long f4663d;
    public long e;
    public long f;
    public int g;
    public int h;
    public int i;
    public final int[] j = new int[255];
    private final q k = new q(255);

    public void a() {
        this.f4660a = 0;
        this.f4661b = 0;
        this.f4662c = 0L;
        this.f4663d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0;
        this.h = 0;
        this.i = 0;
    }

    public boolean a(f fVar, boolean z) throws IOException, InterruptedException {
        this.k.F();
        a();
        if (!(fVar.a() == -1 || fVar.a() - fVar.b() >= 27) || !fVar.b(this.k.f5683a, 0, 27, true)) {
            if (z) {
                return false;
            }
            throw new EOFException();
        } else if (this.k.z() == p) {
            this.f4660a = this.k.x();
            if (this.f4660a == 0) {
                this.f4661b = this.k.x();
                this.f4662c = this.k.n();
                this.f4663d = this.k.p();
                this.e = this.k.p();
                this.f = this.k.p();
                this.g = this.k.x();
                this.h = this.g + 27;
                this.k.F();
                fVar.a(this.k.f5683a, 0, this.g);
                for (int i = 0; i < this.g; i++) {
                    this.j[i] = this.k.x();
                    this.i += this.j[i];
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
