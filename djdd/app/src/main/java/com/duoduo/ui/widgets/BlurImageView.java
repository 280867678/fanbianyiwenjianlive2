package com.duoduo.ui.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.duoduo.util.u0.a;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;

/* loaded from: classes.dex */
public class BlurImageView extends ImageView {

    /* renamed from: b  reason: collision with root package name */
    private static final int f4410b = 8;

    /* renamed from: a  reason: collision with root package name */
    private int f4411a;

    public BlurImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.BlurImageView);
        this.f4411a = obtainStyledAttributes.getInt(0, 8);
        obtainStyledAttributes.recycle();
    }

    private Bitmap a(Bitmap bitmap) {
        return a(bitmap, getMeasuredWidth(), getMeasuredHeight(), this.f4411a);
    }

    /* renamed from: ًًٌٌٍٍٍٍٍَُّْْْْٕٕٕٛٞٞٝٝٗ٘ٗٞ٘ٚٓٝٔٗٞٛٗٔٚٙ  reason: not valid java name and contains not printable characters */
    private static int m3533(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1988599696;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍِِِِّّّْْْْْٕٖٜٕٜٜٜٓٝٞٔٝٝٓٙٓٙٗٔٞ٘ٙٙ  reason: not valid java name and contains not printable characters */
    private static String m3534(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 39336));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61925));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 22274));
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
        Bitmap a2 = a(bitmap);
        if (a2 != null) {
            bitmap = a2;
        }
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i2) {
        super.setImageResource(i2);
    }

    public static Bitmap a(Bitmap bitmap, int i2, int i3, float f2) {
        int i4 = (int) (i2 / 24.0f);
        int i5 = (int) (i3 / 24.0f);
        if (i4 == 0 || i5 == 0) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(i4, i5, Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(0, 0, i4, i5), paint);
        return a.a(createBitmap, f2);
    }

    public BlurImageView(Context context) {
        super(context);
    }
}
