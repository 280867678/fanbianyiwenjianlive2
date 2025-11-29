package com.duoduo.ui.widgets;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes.dex */
public class BackgroundAnimationImageView extends ImageView {

    /* renamed from: a  reason: collision with root package name */
    private final int f4403a = 500;

    /* renamed from: b  reason: collision with root package name */
    private final int f4404b = 0;

    /* renamed from: c  reason: collision with root package name */
    private final int f4405c = 1;

    /* renamed from: d  reason: collision with root package name */
    private LayerDrawable f4406d;

    /* renamed from: e  reason: collision with root package name */
    private ObjectAnimator f4407e;

    /* renamed from: f  reason: collision with root package name */
    private Bitmap f4408f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        /* renamed from: ًٌٌٍََُُّّْْٜٕٟٖٖٟٕٓٔٝٝٓٓٝٙٓٛٝٛٙٓ٘ٝٓٙٗٛٓ  reason: not valid java name and contains not printable characters */
        private static String m3531(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 34867));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24495));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 25825));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍٍََُُُُُِّٟٟٟٖٕٝ٘ٚٓٛٔٙٔ٘ٚٝٛٚٚٞٝٙٗ٘  reason: not valid java name and contains not printable characters */
        private static int m3532(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 163277865;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BackgroundAnimationImageView.this.f4406d.getDrawable(1).setAlpha((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f));
            BackgroundAnimationImageView backgroundAnimationImageView = BackgroundAnimationImageView.this;
            backgroundAnimationImageView.setImageDrawable(backgroundAnimationImageView.f4406d);
        }
    }

    public BackgroundAnimationImageView(Context context) {
        super(context);
    }

    private void b() {
        Drawable drawable = getDrawable();
        this.f4406d = new LayerDrawable(new Drawable[]{drawable, drawable});
    }

    private void c() {
        this.f4407e = ObjectAnimator.ofFloat(this, m3530("ⅵ詡ܐﾝⅾ試").intern(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        this.f4407e.setDuration(500L);
        this.f4407e.setInterpolator(new AccelerateInterpolator());
        this.f4407e.addUpdateListener(new a());
    }

    /* renamed from: ًًًٍٍٍََّّّّْٜٟٕٖٕٟٖٖٖٜٖٕٔٝٛٓٙٞ٘ٗٝٛٚٝٞٛٛ  reason: not valid java name and contains not printable characters */
    private static int m3529(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 140627094;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍٍَُِّّْْْٟٕٟٕٕٜٖٕٖٞٙ٘ٝٗٓٝٛٛٞٗٚٓٞٙٙٔٚ  reason: not valid java name and contains not printable characters */
    private static String m3530(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 8475));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 35348));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 1917));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        Drawable[] drawableArr = new Drawable[2];
        if (this.f4408f != null) {
            drawableArr[0] = new BitmapDrawable(getResources(), this.f4408f);
            drawableArr[1] = new BitmapDrawable(getResources(), bitmap);
        } else {
            drawableArr[0] = getDrawable();
            drawableArr[1] = new BitmapDrawable(getResources(), bitmap);
        }
        this.f4406d = new LayerDrawable(drawableArr);
        a();
        this.f4408f = bitmap;
    }

    private void a() {
        this.f4407e.start();
    }

    public BackgroundAnimationImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
        c();
    }
}
