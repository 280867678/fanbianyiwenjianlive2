package com.bytedance.sdk.openadsdk.g;

import android.graphics.Bitmap;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.f.a;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.b.d;
import d.c.b.a.e.p;

/* compiled from: StatsImageListener.java */
/* loaded from: classes.dex */
public class c implements d.i {

    /* renamed from: a  reason: collision with root package name */
    private boolean f3132a;

    /* renamed from: b  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.f.a.d f3133b;

    public c(boolean z) {
        this.f3132a = z;
        if (this.f3132a) {
            this.f3133b = com.bytedance.sdk.openadsdk.f.a.d.b();
        }
    }

    /* renamed from: ًًٌٍٍٍََُُِّّّّْٕٕٕٟٕٕٕٖٛٝٓٞٙٞٔٛٔٞٚٚٞٞٓٞ  reason: not valid java name and contains not printable characters */
    private static String m2111(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 26603));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48392));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 31102));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍٍََُُُُِِّّّْٜٖٖٖٜٟٜٖٕٖٜٓٛ٘ٗٓٓٗ٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m2112(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1643427531);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // d.c.b.a.b.d.i
    public void a() {
    }

    @Override // d.c.b.a.e.p.a
    public void a(p<Bitmap> pVar) {
    }

    public void a(String str) {
        com.bytedance.sdk.openadsdk.f.a.d dVar;
        if (this.f3132a && (dVar = this.f3133b) != null) {
            dVar.c(str);
        }
    }

    @Override // d.c.b.a.b.d.i
    public void b() {
    }

    public void b(String str) {
        com.bytedance.sdk.openadsdk.f.a.d dVar;
        if (this.f3132a && (dVar = this.f3133b) != null) {
            dVar.f(str);
        }
    }

    public void c(String str) {
        com.bytedance.sdk.openadsdk.f.a.d dVar;
        if (this.f3132a && (dVar = this.f3133b) != null) {
            dVar.d(str);
        }
    }

    public void d(String str) {
        com.bytedance.sdk.openadsdk.f.a.d dVar;
        if (this.f3132a && (dVar = this.f3133b) != null) {
            dVar.h(str);
        }
    }

    public void a(int i2) {
        com.bytedance.sdk.openadsdk.f.a.d dVar;
        if (this.f3132a && (dVar = this.f3133b) != null) {
            dVar.a(i2);
        }
    }

    @Override // d.c.b.a.e.p.a
    public void b(p<Bitmap> pVar) {
        com.bytedance.sdk.openadsdk.f.a.d dVar;
        if (this.f3132a && (dVar = this.f3133b) != null) {
            dVar.b(201).g(g.a(201));
            a.a().k(this.f3133b);
        }
    }

    @Override // d.c.b.a.b.d.i
    public void a(d.h hVar, boolean z) {
        if (this.f3132a && this.f3133b != null) {
            if (hVar == null || hVar.a() == null) {
                this.f3133b.b(202).g(g.a(202));
                a.a().k(this.f3133b);
            }
        }
    }
}
