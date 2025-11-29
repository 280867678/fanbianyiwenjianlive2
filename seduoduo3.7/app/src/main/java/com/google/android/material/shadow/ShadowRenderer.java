package com.google.android.material.shadow;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;
import com.tencent.smtt.sdk.WebView;

/* loaded from: classes.dex */
public class ShadowRenderer {

    /* renamed from: a */
    public static final int[] f23347a = new int[3];

    /* renamed from: b */
    public static final float[] f23348b = {0.0f, 0.5f, 1.0f};

    /* renamed from: c */
    public static final int[] f23349c = new int[4];

    /* renamed from: d */
    public static final float[] f23350d = {0.0f, 0.0f, 0.5f, 1.0f};
    @NonNull

    /* renamed from: e */
    public final Paint f23351e;
    @NonNull

    /* renamed from: f */
    public final Paint f23352f;
    @NonNull

    /* renamed from: g */
    public final Paint f23353g;

    /* renamed from: h */
    public int f23354h;

    /* renamed from: i */
    public int f23355i;

    /* renamed from: j */
    public int f23356j;

    /* renamed from: k */
    public final Path f23357k;

    /* renamed from: l */
    public Paint f23358l;

    public ShadowRenderer() {
        this(WebView.NIGHT_MODE_COLOR);
    }

    /* renamed from: a */
    public void m20221a(int i) {
        this.f23354h = ColorUtils.m40046c(i, 68);
        this.f23355i = ColorUtils.m40046c(i, 20);
        this.f23356j = ColorUtils.m40046c(i, 0);
        this.f23351e.setColor(this.f23354h);
    }

    public ShadowRenderer(int i) {
        this.f23357k = new Path();
        this.f23358l = new Paint();
        this.f23351e = new Paint();
        m20221a(i);
        this.f23358l.setColor(0);
        this.f23352f = new Paint(4);
        this.f23352f.setStyle(Paint.Style.FILL);
        this.f23353g = new Paint(this.f23352f);
    }

    /* renamed from: a */
    public void m20220a(@NonNull Canvas canvas, @Nullable Matrix matrix, @NonNull RectF rectF, int i) {
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int[] iArr = f23347a;
        iArr[0] = this.f23356j;
        iArr[1] = this.f23355i;
        iArr[2] = this.f23354h;
        Paint paint = this.f23353g;
        float f = rectF.left;
        paint.setShader(new LinearGradient(f, rectF.top, f, rectF.bottom, iArr, f23348b, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f23353g);
        canvas.restore();
    }

    /* renamed from: a */
    public void m20219a(@NonNull Canvas canvas, @Nullable Matrix matrix, @NonNull RectF rectF, int i, float f, float f2) {
        boolean z = f2 < 0.0f;
        Path path = this.f23357k;
        if (z) {
            int[] iArr = f23349c;
            iArr[0] = 0;
            iArr[1] = this.f23356j;
            iArr[2] = this.f23355i;
            iArr[3] = this.f23354h;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i;
            rectF.inset(f3, f3);
            int[] iArr2 = f23349c;
            iArr2[0] = 0;
            iArr2[1] = this.f23354h;
            iArr2[2] = this.f23355i;
            iArr2[3] = this.f23356j;
        }
        float width = rectF.width() / 2.0f;
        if (width > 0.0f) {
            float f4 = 1.0f - (i / width);
            float[] fArr = f23350d;
            fArr[1] = f4;
            fArr[2] = ((1.0f - f4) / 2.0f) + f4;
            this.f23352f.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), width, f23349c, f23350d, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix);
            canvas.scale(1.0f, rectF.height() / rectF.width());
            if (!z) {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
                canvas.drawPath(path, this.f23358l);
            }
            canvas.drawArc(rectF, f, f2, true, this.f23352f);
            canvas.restore();
        }
    }

    @NonNull
    /* renamed from: a */
    public Paint m20222a() {
        return this.f23351e;
    }
}
