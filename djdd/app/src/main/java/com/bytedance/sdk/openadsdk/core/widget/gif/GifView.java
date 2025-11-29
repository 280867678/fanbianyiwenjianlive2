package com.bytedance.sdk.openadsdk.core.widget.gif;

import a.b.a.h0;
import a.b.a.l0;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Movie;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.utils.k;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.y;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* loaded from: classes.dex */
public class GifView extends ImageView {

    /* renamed from: a  reason: collision with root package name */
    private Movie f2821a;

    /* renamed from: b  reason: collision with root package name */
    private long f2822b;

    /* renamed from: c  reason: collision with root package name */
    private int f2823c;

    /* renamed from: d  reason: collision with root package name */
    private AnimatedImageDrawable f2824d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f2825e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f2826f;

    /* renamed from: g  reason: collision with root package name */
    private float f2827g;

    /* renamed from: h  reason: collision with root package name */
    private float f2828h;

    /* renamed from: i  reason: collision with root package name */
    private float f2829i;

    /* renamed from: j  reason: collision with root package name */
    private int f2830j;

    /* renamed from: k  reason: collision with root package name */
    private int f2831k;
    private volatile boolean l;
    private boolean m;

    public GifView(Context context) {
        super(context);
        this.f2825e = Build.VERSION.SDK_INT >= 28;
        this.f2826f = false;
        this.m = true;
        a();
    }

    @TargetApi(28)
    private AnimatedImageDrawable b(byte[] bArr) {
        ImageDecoder.Source source = null;
        if (bArr == null) {
            return null;
        }
        if (this.f2826f) {
            try {
                source = (ImageDecoder.Source) ImageDecoder.class.getMethod(m1865("걿\uddef鎪ﾞ걨\uddf8鎜ﾐ걩\uddef鎬ﾚ").intern(), Resources.class, InputStream.class).invoke(null, getResources(), new ByteArrayInputStream(bArr));
            } catch (Throwable th) {
                s.c(m1865("걛\uddf4鎩ﾩ걵\uddf8鎸").intern(), m1865("걛\uddf4鎩ﾩ걵\uddf8鎸\uffdf걽\uddf3鎫ﾍ걳\uddf4鎫\uffdf걌\uddbd鏯ￅ갼\uddc8鎼ﾚ갼\uddcf鎪ﾙ거\uddf8鎬ﾋ걵\uddf2鎡\uffdf걺\uddfc鎦ﾓ갼\udda7鏯").intern(), th);
            }
        }
        if (source == null) {
            source = c(bArr);
        }
        return a(source);
    }

    @l0(api = 28)
    private ImageDecoder.Source c(byte[] bArr) {
        Throwable th;
        FileOutputStream fileOutputStream;
        try {
            File a2 = a(getContext(), b.b() ? m1865("걛\uddd4鎉ﾠ걝\uddd9鎐ﾼ걝\uddde鎇ﾺ갳").intern() : m1865("갳\uddda鎆ﾹ걃\uddde鎎ﾼ걔\uddd8鏠").intern(), m1865("걈\uddc9鎐ﾸ걕\udddb鎐ﾹ걕\uddd1鎊").intern());
            fileOutputStream = new FileOutputStream(a2);
            try {
                fileOutputStream.write(bArr, 0, bArr.length);
                ImageDecoder.Source createSource = ImageDecoder.createSource(a2);
                try {
                    fileOutputStream.close();
                } catch (Throwable unused) {
                }
                return createSource;
            } catch (Throwable th2) {
                th = th2;
                try {
                    s.c(m1865("걛\uddf4鎩ﾩ걵\uddf8鎸").intern(), m1865("걛\uddf4鎩ﾩ걵\uddf8鎸\uffdf갼\uddfa鎪ﾋ걏\uddf2鎺ﾍ걿\uddf8鎍ﾆ걚\uddf4鎣ﾚ갼\uddfb鎮ﾖ거\uddbd鏵\uffdf").intern(), th);
                    return null;
                } finally {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused2) {
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    /* renamed from: ًًٌٌٌٌٍٍََِِِّّّٖٖٖٜٖٖٟٟٜٟٛٞٛٚٝٙٞٚٗٛٙٗٛٓ  reason: not valid java name and contains not printable characters */
    private static String m1865(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 44060));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 56733));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 37839));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٍٍَِِِّّّْْٖٕٟٟٖٖٖٟٟٟٙٓ٘ٞٗٔٝ٘ٞٓٛٞ٘ٝٞٛٗٞ  reason: not valid java name and contains not printable characters */
    private static int m1866(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1848443126);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void a() {
        if (!this.f2825e) {
            setLayerType(1, null);
            return;
        }
        this.f2826f = y.a();
        s.b(m1865("걛\uddf4鎩ﾩ걵\uddf8鎸").intern(), m1865("걽\uddf3鎫ﾍ걳\uddf4鎫\uffdf걬\uddbd쀂ꏻ◿䢜法ﾚ걤\uddf8鎢ﾏ걨\uddbd鎽ﾚ걯\udde8鎣ﾋ갦\uddbd").intern() + this.f2826f);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f2821a == null || this.f2825e) {
            super.onDraw(canvas);
            return;
        }
        try {
            if (!this.l) {
                c();
                a(canvas);
                b();
            } else {
                a(canvas);
            }
        } catch (Throwable th) {
            s.c(m1865("걛\uddf4鎩ﾩ걵\uddf8鎸").intern(), m1865("걳\uddf3鎋ﾍ걽\uddea鏢\uffc1걈\uddf5鎽ﾐ걫\uddfc鎭ﾓ걹\uddb0鏱").intern(), th);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (this.f2821a != null && !this.f2825e) {
            this.f2827g = (getWidth() - this.f2830j) / 2.0f;
            this.f2828h = (getHeight() - this.f2831k) / 2.0f;
        }
        this.m = getVisibility() == 0;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i2, int i3) {
        Movie movie;
        int size;
        int size2;
        super.onMeasure(i2, i3);
        if (!this.f2825e && (movie = this.f2821a) != null) {
            int width = movie.width();
            int height = this.f2821a.height();
            this.f2829i = 1.0f / Math.max((View.MeasureSpec.getMode(i2) == 0 || width <= (size2 = View.MeasureSpec.getSize(i2))) ? 1.0f : width / size2, (View.MeasureSpec.getMode(i3) == 0 || height <= (size = View.MeasureSpec.getSize(i3))) ? 1.0f : height / size);
            float f2 = this.f2829i;
            this.f2830j = (int) (width * f2);
            this.f2831k = (int) (height * f2);
            setMeasuredDimension(this.f2830j, this.f2831k);
        }
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onScreenStateChanged(int i2) {
        super.onScreenStateChanged(i2);
        if (this.f2821a != null) {
            boolean z = true;
            if (i2 != 1) {
                z = false;
            }
            this.m = z;
            b();
        }
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    protected void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (this.f2821a != null) {
            this.m = i2 == 0;
            b();
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        if (this.f2821a != null) {
            this.m = i2 == 0;
            b();
        }
    }

    public void a(byte[] bArr, boolean z) {
        this.l = z;
        if (bArr == null) {
            return;
        }
        if (!this.f2825e) {
            this.f2821a = a(bArr);
        } else {
            this.f2824d = b(bArr);
        }
    }

    public GifView(Context context, @h0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2825e = Build.VERSION.SDK_INT >= 28;
        this.f2826f = false;
        this.m = true;
        a();
    }

    private void b() {
        if (this.f2821a != null && !this.f2825e && this.m) {
            if (Build.VERSION.SDK_INT >= 16) {
                postInvalidateOnAnimation();
            } else {
                invalidate();
            }
        }
    }

    private Movie a(byte[] bArr) {
        try {
            return Movie.decodeByteArray(bArr, 0, bArr.length);
        } catch (Throwable th) {
            s.a(m1865("걛\uddf4鎩ﾩ걵\uddf8鎸").intern(), m1865("걿\uddef鎪ﾞ걨\uddf8鎂ﾐ걪\uddf4鎪ﾨ걵\udde9鎧ﾽ걥\udde9鎪ﾾ걮\uddef鎮ﾆ걞\udde4鎜ﾞ걺\uddf8鎣ﾆ갼\uddf8鎽ﾍ걳\uddef鏾").intern(), th);
            return null;
        }
    }

    private void c() {
        if (this.f2821a != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (this.f2822b == 0) {
                this.f2822b = uptimeMillis;
            }
            int duration = this.f2821a.duration();
            if (duration == 0) {
                duration = 1000;
            }
            this.f2823c = (int) ((uptimeMillis - this.f2822b) % duration);
        }
    }

    public GifView(Context context, @h0 AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2825e = Build.VERSION.SDK_INT >= 28;
        this.f2826f = false;
        this.m = true;
        a();
    }

    @l0(api = 28)
    private AnimatedImageDrawable a(ImageDecoder.Source source) {
        try {
            Drawable decodeDrawable = ImageDecoder.decodeDrawable(source);
            setImageDrawable(decodeDrawable);
            if (!(decodeDrawable instanceof AnimatedImageDrawable)) {
                return null;
            }
            AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) decodeDrawable;
            if (!this.l) {
                animatedImageDrawable.start();
            }
            return animatedImageDrawable;
        } catch (Throwable th) {
            s.a(m1865("걛\uddf4鎩ﾩ걵\uddf8鎸").intern(), m1865("걻\uddf8鎻ﾾ걲\uddf4鎢ﾞ걨\uddf8鎫ﾶ걱\uddfc鎨ﾚ걘\uddef鎮ﾈ걽\uddff鎣ﾚ갼\uddf8鎽ﾍ걳\uddef").intern(), th);
            return null;
        }
    }

    @l0(api = 21)
    public GifView(Context context, @h0 AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f2825e = Build.VERSION.SDK_INT >= 28;
        this.f2826f = false;
        this.m = true;
        a();
    }

    private File a(Context context, String str, String str2) {
        if (context == null) {
            return null;
        }
        return k.a(context, b.b(), str, str2);
    }

    private void a(Canvas canvas) {
        Movie movie = this.f2821a;
        if (movie != null) {
            movie.setTime(this.f2823c);
            float f2 = this.f2829i;
            canvas.scale(f2, f2);
            Movie movie2 = this.f2821a;
            float f3 = this.f2827g;
            float f4 = this.f2829i;
            movie2.draw(canvas, f3 / f4, this.f2828h / f4);
            canvas.restore();
        }
    }
}
