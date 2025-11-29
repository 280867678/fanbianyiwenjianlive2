package e.a.a.d.b.s;

import com.yalantis.ucrop.view.CropImageView;
import e.a.a.d.b.d;
import e.a.a.d.b.g;
import e.a.a.d.b.h;
import e.a.a.d.b.i;
import e.a.a.d.b.n;
import e.a.a.d.b.p;
import e.a.a.d.b.q;
import e.a.a.d.b.r;

/* compiled from: DanmakuFactory.java */
/* loaded from: classes.dex */
public class e {
    public static final float BILI_PLAYER_HEIGHT = 438.0f;
    public static final float BILI_PLAYER_WIDTH = 682.0f;
    public static final long COMMON_DANMAKU_DURATION = 3800;
    public static final int DANMAKU_MEDIUM_TEXTSIZE = 25;
    public static final long MAX_DANMAKU_DURATION_HIGH_DENSITY = 9000;
    public static final long MIN_DANMAKU_DURATION = 4000;
    public static final float OLD_BILI_PLAYER_HEIGHT = 385.0f;
    public static final float OLD_BILI_PLAYER_WIDTH = 539.0f;

    /* renamed from: a  reason: collision with root package name */
    public int f11290a = 0;

    /* renamed from: b  reason: collision with root package name */
    public int f11291b = 0;

    /* renamed from: c  reason: collision with root package name */
    private r.c f11292c = null;

    /* renamed from: d  reason: collision with root package name */
    private float f11293d = 1.0f;

    /* renamed from: e  reason: collision with root package name */
    public long f11294e = COMMON_DANMAKU_DURATION;

    /* renamed from: f  reason: collision with root package name */
    public long f11295f = MIN_DANMAKU_DURATION;

    /* renamed from: g  reason: collision with root package name */
    public g f11296g;

    /* renamed from: h  reason: collision with root package name */
    public g f11297h;

    /* renamed from: i  reason: collision with root package name */
    public g f11298i;

    /* renamed from: j  reason: collision with root package name */
    public n f11299j;

    /* renamed from: k  reason: collision with root package name */
    private d f11300k;

    protected e() {
    }

    private synchronized void b(int i2, int i3, float f2, float f3) {
        if (this.f11292c != null) {
            this.f11292c.a(i2, i3, f2, f3);
        }
    }

    public static e c() {
        return new e();
    }

    public void a() {
        this.f11299j = null;
        this.f11291b = 0;
        this.f11290a = 0;
        this.f11296g = null;
        this.f11297h = null;
        this.f11298i = null;
        this.f11295f = MIN_DANMAKU_DURATION;
    }

    public void b() {
        g gVar = this.f11296g;
        long j2 = 0;
        long j3 = gVar == null ? 0L : gVar.f11224c;
        g gVar2 = this.f11297h;
        long j4 = gVar2 == null ? 0L : gVar2.f11224c;
        g gVar3 = this.f11298i;
        if (gVar3 != null) {
            j2 = gVar3.f11224c;
        }
        this.f11295f = Math.max(j3, j4);
        this.f11295f = Math.max(this.f11295f, j2);
        this.f11295f = Math.max((long) COMMON_DANMAKU_DURATION, this.f11295f);
        this.f11295f = Math.max(this.f11294e, this.f11295f);
    }

    public void a(d dVar) {
        this.f11300k = dVar;
        this.f11299j = dVar.c();
        a(1, dVar);
    }

    public d a(int i2) {
        return a(i2, this.f11300k);
    }

    public d a(int i2, d dVar) {
        if (dVar == null) {
            return null;
        }
        this.f11300k = dVar;
        this.f11299j = dVar.c();
        return a(i2, this.f11299j.getWidth(), this.f11299j.getHeight(), this.f11293d, dVar.l);
    }

    public d a(int i2, n nVar, float f2, float f3) {
        if (nVar == null) {
            return null;
        }
        this.f11299j = nVar;
        return a(i2, nVar.getWidth(), nVar.getHeight(), f2, f3);
    }

    public d a(int i2, int i3, int i4, float f2, float f3) {
        return a(i2, i3, i4, f2, f3);
    }

    public d a(int i2, float f2, float f3, float f4, float f5) {
        float f6;
        int i3 = this.f11290a;
        int i4 = this.f11291b;
        boolean a2 = a(f2, f3, f4);
        g gVar = this.f11296g;
        if (gVar == null) {
            this.f11296g = new g(this.f11294e);
            this.f11296g.a(f5);
        } else if (a2) {
            gVar.a(this.f11294e);
        }
        if (this.f11297h == null) {
            this.f11297h = new g(COMMON_DANMAKU_DURATION);
        }
        float f7 = 1.0f;
        if (!a2 || f2 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            f6 = 1.0f;
        } else {
            b();
            if (i3 <= 0 || i4 <= 0) {
                f6 = 1.0f;
            } else {
                f7 = f2 / i3;
                f6 = f3 / i4;
            }
            int i5 = (int) f2;
            int i6 = (int) f3;
            a(i5, i6, f7, f6);
            if (f3 > CropImageView.DEFAULT_ASPECT_RATIO) {
                b(i5, i6, f7, f6);
            }
        }
        if (i2 == 1) {
            return new q(this.f11296g);
        }
        if (i2 == 4) {
            return new h(this.f11297h);
        }
        if (i2 == 5) {
            return new i(this.f11297h);
        }
        if (i2 == 6) {
            return new p(this.f11296g);
        }
        if (i2 != 7) {
            return null;
        }
        r rVar = new r();
        a((int) f2, (int) f3, f7, f6);
        rVar.a(this.f11292c);
        return rVar;
    }

    private void a(int i2, int i3, float f2, float f3) {
        if (this.f11292c == null) {
            this.f11292c = new r.c(i2, i3, f2, f3);
        }
        this.f11292c.a(i2, i3, f2, f3);
    }

    public boolean a(float f2, float f3, float f4) {
        int i2 = (int) f2;
        if (this.f11290a == i2 && this.f11291b == ((int) f3) && this.f11293d == f4) {
            return false;
        }
        this.f11294e = ((f2 * f4) / 682.0f) * 3800.0f;
        this.f11294e = Math.min((long) MAX_DANMAKU_DURATION_HIGH_DENSITY, this.f11294e);
        this.f11294e = Math.max((long) MIN_DANMAKU_DURATION, this.f11294e);
        this.f11290a = i2;
        this.f11291b = (int) f3;
        this.f11293d = f4;
        return true;
    }

    public void a(float f2) {
        g gVar = this.f11296g;
        if (gVar != null && this.f11297h != null) {
            gVar.a(f2);
            b();
        }
    }

    public void a(d dVar, float f2, float f3, float f4, float f5, long j2, long j3, float f6, float f7) {
        if (dVar.k() == 7) {
            ((r) dVar).a(f2 * f6, f3 * f7, f4 * f6, f5 * f7, j2, j3);
            a(dVar);
        }
    }

    public static void a(d dVar, float[][] fArr, float f2, float f3) {
        if (dVar.k() == 7 && fArr.length != 0 && fArr[0].length == 2) {
            for (int i2 = 0; i2 < fArr.length; i2++) {
                float[] fArr2 = fArr[i2];
                fArr2[0] = fArr2[0] * f2;
                float[] fArr3 = fArr[i2];
                fArr3[1] = fArr3[1] * f3;
            }
            ((r) dVar).a(fArr);
        }
    }

    public void a(d dVar, int i2, int i3, long j2) {
        if (dVar.k() == 7) {
            ((r) dVar).a(i2, i3, j2);
            a(dVar);
        }
    }

    private void a(d dVar) {
        g gVar;
        g gVar2 = this.f11298i;
        if (gVar2 == null || ((gVar = dVar.r) != null && gVar.f11224c > gVar2.f11224c)) {
            this.f11298i = dVar.r;
            b();
        }
    }
}
