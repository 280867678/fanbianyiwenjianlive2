package com.bytedance.sdk.openadsdk.core.widget;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.k;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.support.v4.view.b0;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: TTCustomShadowBackground.java */
/* loaded from: classes.dex */
public class c extends Drawable {
    @k

    /* renamed from: a  reason: collision with root package name */
    private int f2775a;
    @k

    /* renamed from: b  reason: collision with root package name */
    private int f2776b;
    @h0

    /* renamed from: c  reason: collision with root package name */
    private int[] f2777c;
    @h0

    /* renamed from: d  reason: collision with root package name */
    private float[] f2778d;
    @h0

    /* renamed from: e  reason: collision with root package name */
    private LinearGradient f2779e;

    /* renamed from: f  reason: collision with root package name */
    private int f2780f;

    /* renamed from: g  reason: collision with root package name */
    private int f2781g;

    /* renamed from: h  reason: collision with root package name */
    private int f2782h;

    /* renamed from: i  reason: collision with root package name */
    private int f2783i;
    @h0

    /* renamed from: j  reason: collision with root package name */
    private RectF f2784j;
    @h0

    /* renamed from: k  reason: collision with root package name */
    private Paint f2785k;

    /* compiled from: TTCustomShadowBackground.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: c  reason: collision with root package name */
        private int[] f2788c;
        @h0

        /* renamed from: d  reason: collision with root package name */
        private float[] f2789d;

        /* renamed from: e  reason: collision with root package name */
        private LinearGradient f2790e;

        /* renamed from: h  reason: collision with root package name */
        private int f2793h;

        /* renamed from: i  reason: collision with root package name */
        private int f2794i;
        @k

        /* renamed from: a  reason: collision with root package name */
        private int f2786a = z.j(n.a(), m1849("\ue987惚ﯟﾌ\ue980惖ﯩﾑ\ue99e惇ﯡﾑ\ue9cb").intern());
        @k

        /* renamed from: b  reason: collision with root package name */
        private int f2787b = z.j(n.a(), m1849("\ue987惚ﯟﾌ\ue980惖ﯩﾑ\ue98b惇ﯡﾑ\ue9c0").intern());

        /* renamed from: f  reason: collision with root package name */
        private int f2791f = 10;

        /* renamed from: g  reason: collision with root package name */
        private int f2792g = 16;

        public a() {
            this.f2793h = 0;
            this.f2794i = 0;
            this.f2793h = 0;
            this.f2794i = 0;
        }

        /* renamed from: ٌٍُُُُِِّّّْْٖٜٟٖٖٟٖٖٟٕٜٛٝٞٚٚٔٞٔٔٗٚ٘ٚٛٝٔ  reason: not valid java name and contains not printable characters */
        private static String m1849(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59891));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24750));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 64384));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍٍُُِْٟٕٜٖٟٜٜٜٖٕٖٟٞٞٝٙٛٔٛٔٚٗٔٝٗٞٗٚٗٓٛ  reason: not valid java name and contains not printable characters */
        private static int m1850(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1183828611);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public a a(@k int i2) {
            this.f2786a = i2;
            return this;
        }

        public a b(@k int i2) {
            this.f2787b = i2;
            return this;
        }

        public a c(int i2) {
            this.f2791f = i2;
            return this;
        }

        public a d(int i2) {
            this.f2793h = i2;
            return this;
        }

        public a e(int i2) {
            this.f2794i = i2;
            return this;
        }

        public a a(@h0 int[] iArr) {
            this.f2788c = iArr;
            return this;
        }

        public c a() {
            return new c(this.f2786a, this.f2788c, this.f2789d, this.f2787b, this.f2790e, this.f2791f, this.f2792g, this.f2793h, this.f2794i);
        }
    }

    public c(@k int i2, @h0 int[] iArr, @h0 float[] fArr, @k int i3, @h0 LinearGradient linearGradient, int i4, int i5, int i6, int i7) {
        this.f2775a = i2;
        this.f2777c = iArr;
        this.f2778d = fArr;
        this.f2776b = i3;
        this.f2779e = linearGradient;
        this.f2780f = i4;
        this.f2781g = i5;
        this.f2782h = i6;
        this.f2783i = i7;
    }

    private void a() {
        int[] iArr;
        this.f2785k = new Paint();
        boolean z = true;
        this.f2785k.setAntiAlias(true);
        this.f2785k.setShadowLayer(this.f2781g, this.f2782h, this.f2783i, this.f2776b);
        if (this.f2784j == null || (iArr = this.f2777c) == null || iArr.length <= 1) {
            this.f2785k.setColor(this.f2775a);
            return;
        }
        float[] fArr = this.f2778d;
        if (fArr == null || fArr.length <= 0 || fArr.length != iArr.length) {
            z = false;
        }
        Paint paint = this.f2785k;
        LinearGradient linearGradient = this.f2779e;
        if (linearGradient == null) {
            RectF rectF = this.f2784j;
            linearGradient = new LinearGradient(rectF.left, (float) CropImageView.DEFAULT_ASPECT_RATIO, rectF.right, (float) CropImageView.DEFAULT_ASPECT_RATIO, this.f2777c, z ? this.f2778d : null, Shader.TileMode.CLAMP);
        }
        paint.setShader(linearGradient);
    }

    /* renamed from: ًًٌٌٍٍَُّّْْْٟٖٜٟٟٖٜٜٚٙٛٛٔٛٙٗٔٔٔٙٚٙٔٝٗٝٛ  reason: not valid java name and contains not printable characters */
    private static String m1847(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64726));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 20551));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 55311));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌَُِّْٖٖٜٜٖٜٗٙٙٗٙٛٗ٘ٝٔٞٗٚ٘ٞٛ٘ٛٞ٘٘ٔٚٓ  reason: not valid java name and contains not printable characters */
    private static int m1848(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-223774606);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@g0 Canvas canvas) {
        if (this.f2784j == null) {
            Rect bounds = getBounds();
            int i2 = bounds.left;
            int i3 = this.f2781g;
            int i4 = this.f2782h;
            int i5 = this.f2783i;
            this.f2784j = new RectF((i2 + i3) - i4, (bounds.top + i3) - i5, (bounds.right - i3) - i4, (bounds.bottom - i3) - i5);
        }
        if (this.f2785k == null) {
            a();
        }
        RectF rectF = this.f2784j;
        int i6 = this.f2780f;
        canvas.drawRoundRect(rectF, i6, i6, this.f2785k);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        Paint paint = this.f2785k;
        if (paint != null) {
            paint.setAlpha(i2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@h0 ColorFilter colorFilter) {
        Paint paint = this.f2785k;
        if (paint != null) {
            paint.setColorFilter(colorFilter);
        }
    }

    public static void a(View view, a aVar) {
        if (view != null && aVar != null) {
            view.setLayerType(1, null);
            b0.a(view, aVar.a());
        }
    }
}
