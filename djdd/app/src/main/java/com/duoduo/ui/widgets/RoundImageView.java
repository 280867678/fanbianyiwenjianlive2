package com.duoduo.ui.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.ImageView;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes.dex */
public class RoundImageView extends ImageView {
    public static final int TYPE_CIRCLE = 0;
    public static final int TYPE_ROUND = 1;
    private static final int m = 10;
    private static final String n = "state_instance";
    private static final String o = "state_type";
    private static final String p = "state_border_radius";

    /* renamed from: a  reason: collision with root package name */
    private int f4579a;

    /* renamed from: b  reason: collision with root package name */
    private int f4580b;

    /* renamed from: c  reason: collision with root package name */
    private Paint f4581c;

    /* renamed from: d  reason: collision with root package name */
    private int f4582d;

    /* renamed from: e  reason: collision with root package name */
    private int f4583e;

    /* renamed from: f  reason: collision with root package name */
    private Paint f4584f;

    /* renamed from: g  reason: collision with root package name */
    private int f4585g;

    /* renamed from: h  reason: collision with root package name */
    private int f4586h;

    /* renamed from: i  reason: collision with root package name */
    private Matrix f4587i;

    /* renamed from: j  reason: collision with root package name */
    private BitmapShader f4588j;

    /* renamed from: k  reason: collision with root package name */
    private int f4589k;
    private RectF l;

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4587i = new Matrix();
        this.f4581c = new Paint();
        this.f4581c.setAntiAlias(true);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RoundImageView);
        this.f4580b = obtainStyledAttributes.getDimensionPixelSize(1, (int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics()));
        this.f4579a = obtainStyledAttributes.getInt(3, 0);
        this.f4585g = obtainStyledAttributes.getDimensionPixelSize(2, a(1));
        this.f4586h = obtainStyledAttributes.getColor(0, -2132943395);
        obtainStyledAttributes.recycle();
        this.f4584f = new Paint();
        this.f4584f.setAntiAlias(true);
        this.f4584f.setColor(this.f4586h);
    }

    private void a() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            Bitmap a2 = a(drawable);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f4588j = new BitmapShader(a2, tileMode, tileMode);
            int i2 = this.f4579a;
            float f2 = 1.0f;
            if (i2 == 0) {
                f2 = (this.f4589k * 1.0f) / Math.min(a2.getWidth(), a2.getHeight());
            } else if (i2 == 1 && !(a2.getWidth() == getWidth() && a2.getHeight() == getHeight())) {
                f2 = Math.max((getWidth() * 1.0f) / a2.getWidth(), (getHeight() * 1.0f) / a2.getHeight());
            }
            this.f4587i.setScale(f2, f2);
            this.f4588j.setLocalMatrix(this.f4587i);
            this.f4581c.setShader(this.f4588j);
        }
    }

    /* renamed from: ًٌٌٌٌٍٍٍََُُِِّّْٜٟٟٜٖٖٖٕٟٓٓٗ٘ٗٔٙٓٓٔ٘ٔٓٝ  reason: not valid java name and contains not printable characters */
    private static String m3657(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22094));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 44124));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 6726));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌٌٍُُُُُِْٜٟٟٖٖٖٖٟٜٞٛٚٔٝٗٚٗ٘ٞٚٚٞٓٝٝ  reason: not valid java name and contains not printable characters */
    private static int m3658(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1082314640);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (getDrawable() != null) {
            a();
            if (this.f4579a == 1) {
                RectF rectF = this.l;
                int i2 = this.f4580b;
                canvas.drawRoundRect(rectF, i2, i2, this.f4581c);
                return;
            }
            int i3 = this.f4583e;
            canvas.drawCircle(i3, i3, i3, this.f4584f);
            int i4 = this.f4583e;
            canvas.drawCircle(i4, i4, this.f4582d, this.f4581c);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f4579a == 0) {
            this.f4589k = Math.min(getMeasuredWidth(), getMeasuredHeight());
            int i4 = this.f4589k;
            this.f4582d = (i4 / 2) - this.f4585g;
            this.f4583e = i4 / 2;
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            super.onRestoreInstanceState(bundle.getParcelable(m3657("嘽갨ᨧﾋ嘫갃ᨯﾑ嘽갨ᨧﾑ嘭갹").intern()));
            this.f4579a = bundle.getInt(m3657("嘽갨ᨧﾋ嘫갃ᨲﾆ嘾갹").intern());
            this.f4580b = bundle.getInt(m3657("嘽갨ᨧﾋ嘫갃ᨤﾐ嘼갸ᨣﾍ嘑갮ᨧﾛ嘧갩ᨵ").intern());
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(m3657("嘽갨ᨧﾋ嘫갃ᨯﾑ嘽갨ᨧﾑ嘭갹").intern(), super.onSaveInstanceState());
        bundle.putInt(m3657("嘽갨ᨧﾋ嘫갃ᨲﾆ嘾갹").intern(), this.f4579a);
        bundle.putInt(m3657("嘽갨ᨧﾋ嘫갃ᨤﾐ嘼갸ᨣﾍ嘑갮ᨧﾛ嘧갩ᨵ").intern(), this.f4580b);
        return bundle;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (this.f4579a == 1) {
            this.l = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, i2, i3);
        }
    }

    public void setBorderRadius(int i2) {
        int a2 = a(i2);
        if (this.f4580b != a2) {
            this.f4580b = a2;
            invalidate();
        }
    }

    public void setType(int i2) {
        if (this.f4579a != i2) {
            this.f4579a = i2;
            int i3 = this.f4579a;
            if (!(i3 == 1 || i3 == 0)) {
                this.f4579a = 0;
            }
            requestLayout();
        }
    }

    public void setmBorderWidthAndColor(int i2, int i3) {
        this.f4585g = a(i2);
        this.f4586h = i3;
        this.f4584f.setColor(this.f4586h);
        invalidate();
    }

    private Bitmap a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return createBitmap;
    }

    public RoundImageView(Context context) {
        this(context, null);
    }

    public int a(int i2) {
        return (int) TypedValue.applyDimension(1, i2, getResources().getDisplayMetrics());
    }
}
