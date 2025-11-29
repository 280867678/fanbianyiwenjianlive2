package com.tencent.liteav;

import android.graphics.Bitmap;
import com.one.cucumber.utils.C10678bc;
import com.tencent.liteav.audio.C12333b;

/* renamed from: com.tencent.liteav.h */
/* loaded from: classes5.dex */
public class C12751h implements Cloneable {

    /* renamed from: a */
    public int f44281a = 0;

    /* renamed from: b */
    public int f44282b = 0;

    /* renamed from: c */
    public int f44283c = 400;

    /* renamed from: d */
    public int f44284d = 600;

    /* renamed from: e */
    public int f44285e = 300;

    /* renamed from: f */
    public int f44286f = 5;

    /* renamed from: g */
    public boolean f44287g = true;

    /* renamed from: h */
    public int f44288h = 20;

    /* renamed from: i */
    public int f44289i = 1;

    /* renamed from: j */
    public int f44290j = 2;

    /* renamed from: k */
    public int f44291k = 1;

    /* renamed from: l */
    public int f44292l = 1;

    /* renamed from: m */
    public boolean f44293m = true;

    /* renamed from: n */
    public boolean f44294n = true;

    /* renamed from: o */
    public int f44295o = 3;

    /* renamed from: p */
    public int f44296p = 3;

    /* renamed from: q */
    public int f44297q = C12333b.f42030a;

    /* renamed from: r */
    public int f44298r = C12333b.f42031b;

    /* renamed from: s */
    public boolean f44299s = true;

    /* renamed from: t */
    public Bitmap f44300t = null;

    /* renamed from: u */
    public int f44301u = 300;

    /* renamed from: v */
    public int f44302v = 10;

    /* renamed from: w */
    public int f44303w = 1;

    /* renamed from: x */
    public Bitmap f44304x = null;

    /* renamed from: y */
    public int f44305y = 0;

    /* renamed from: z */
    public int f44306z = 0;

    /* renamed from: A */
    public float f44267A = 0.0f;

    /* renamed from: B */
    public float f44268B = 0.0f;

    /* renamed from: C */
    public float f44269C = -1.0f;

    /* renamed from: D */
    public boolean f44270D = true;

    /* renamed from: E */
    public boolean f44271E = false;

    /* renamed from: F */
    public boolean f44272F = false;

    /* renamed from: G */
    public boolean f44273G = true;

    /* renamed from: H */
    public int f44274H = 1;

    /* renamed from: I */
    public boolean f44275I = false;

    /* renamed from: J */
    public boolean f44276J = false;

    /* renamed from: K */
    public int f44277K = 0;

    /* renamed from: L */
    public boolean f44278L = false;

    /* renamed from: M */
    public boolean f44279M = true;

    /* renamed from: N */
    public boolean f44280N = false;

    /* renamed from: a */
    public boolean m28467a() {
        switch (this.f44291k) {
            case 0:
                this.f44281a = 368;
                this.f44282b = 640;
                break;
            case 1:
                this.f44281a = 544;
                this.f44282b = 960;
                break;
            case 2:
                this.f44281a = 720;
                this.f44282b = C10678bc.f36266a;
                break;
            case 3:
                this.f44281a = 640;
                this.f44282b = 368;
                return true;
            case 4:
                this.f44281a = 960;
                this.f44282b = 544;
                return true;
            case 5:
                this.f44281a = C10678bc.f36266a;
                this.f44282b = 720;
                return true;
            case 6:
                this.f44281a = 320;
                this.f44282b = 480;
                break;
            case 7:
                this.f44281a = 192;
                this.f44282b = 320;
                break;
            case 8:
                this.f44281a = 272;
                this.f44282b = 480;
                break;
            case 9:
                this.f44281a = 320;
                this.f44282b = 192;
                return true;
            case 10:
                this.f44281a = 480;
                this.f44282b = 272;
                return true;
            case 11:
                this.f44281a = 240;
                this.f44282b = 320;
                break;
            case 12:
                this.f44281a = 368;
                this.f44282b = 480;
                break;
            case 13:
                this.f44281a = 480;
                this.f44282b = 640;
                break;
            case 14:
                this.f44281a = 320;
                this.f44282b = 240;
                return true;
            case 15:
                this.f44281a = 480;
                this.f44282b = 368;
                return true;
            case 16:
                this.f44281a = 640;
                this.f44282b = 480;
                return true;
            case 17:
                this.f44281a = 480;
                this.f44282b = 480;
                break;
            case 18:
                this.f44281a = 272;
                this.f44282b = 272;
                break;
            case 19:
                this.f44281a = 160;
                this.f44282b = 160;
                break;
            default:
                this.f44281a = 368;
                this.f44282b = 640;
                break;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Object clone() throws CloneNotSupportedException {
        return (C12751h) super.clone();
    }
}
