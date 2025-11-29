package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class TTRatingBar extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private int f2736a = 5;

    /* renamed from: b  reason: collision with root package name */
    private int f2737b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f2738c = 0;

    /* renamed from: d  reason: collision with root package name */
    private float f2739d;

    /* renamed from: e  reason: collision with root package name */
    private float f2740e;

    /* renamed from: f  reason: collision with root package name */
    private float f2741f;

    /* renamed from: g  reason: collision with root package name */
    private Drawable f2742g;

    /* renamed from: h  reason: collision with root package name */
    private Drawable f2743h;

    /* renamed from: i  reason: collision with root package name */
    private Drawable f2744i;

    public TTRatingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(0);
        String intern = m1828("렎㼤栕ﾌ렎㼱核ﾠ렟㼽栺ﾋ렃㼏栨ﾘ").intern();
        this.f2742g = z.c(context, intern);
        this.f2743h = z.c(context, m1828("렎㼤栕ﾌ렎㼱核ﾠ렜㼥栦ﾓ력㼲栭").intern());
        this.f2744i = z.c(context, intern);
        this.f2739d = ag.c(context, 15.0f);
        this.f2740e = ag.c(context, 15.0f);
        this.f2741f = ag.c(context, 5.0f);
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams(Math.round(this.f2739d), Math.round(this.f2740e)));
        imageView.setPadding(0, 0, Math.round(this.f2741f), 0);
        return imageView;
    }

    /* renamed from: ًٍُِِّّّْْْْٟٟٕٟٟٕٖٟٙٗٞ٘٘٘ٗٗٞٔٞٓٔٛٙٗٛٞٔٗ  reason: not valid java name and contains not printable characters */
    private static int m1827(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 109821259;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٍٍٍَََُُُْْْٜٜٜٖٖٟٟٕٟٚٔ٘٘ٔٛٞ٘ٓٚٞ٘ٞٓٞٞ٘  reason: not valid java name and contains not printable characters */
    private static String m1828(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 47226));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 16208));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 26698));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a() {
        removeAllViews();
        for (int i2 = 0; i2 < getStarFillNum(); i2++) {
            ImageView starImageView = getStarImageView();
            starImageView.setImageDrawable(getStarFillDrawable());
            addView(starImageView);
        }
        for (int i3 = 0; i3 < getStarHalfNum(); i3++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setImageDrawable(getStarHalfDrawable());
            addView(starImageView2);
        }
        for (int i4 = 0; i4 < getStarEmptyNum(); i4++) {
            ImageView starImageView3 = getStarImageView();
            starImageView3.setImageDrawable(getStarEmptyDrawable());
            addView(starImageView3);
        }
    }

    public Drawable getStarEmptyDrawable() {
        return this.f2742g;
    }

    public int getStarEmptyNum() {
        return this.f2738c;
    }

    public Drawable getStarFillDrawable() {
        return this.f2743h;
    }

    public int getStarFillNum() {
        return this.f2736a;
    }

    public Drawable getStarHalfDrawable() {
        return this.f2744i;
    }

    public int getStarHalfNum() {
        return this.f2737b;
    }

    public float getStarImageHeight() {
        return this.f2740e;
    }

    public float getStarImagePadding() {
        return this.f2741f;
    }

    public float getStarImageWidth() {
        return this.f2739d;
    }

    public void setStarEmptyDrawable(Drawable drawable) {
        this.f2742g = drawable;
    }

    public void setStarEmptyNum(int i2) {
        this.f2738c = i2;
    }

    public void setStarFillDrawable(Drawable drawable) {
        this.f2743h = drawable;
    }

    public void setStarFillNum(int i2) {
        this.f2736a = i2;
    }

    public void setStarHalfDrawable(Drawable drawable) {
        this.f2744i = drawable;
    }

    public void setStarHalfNum(int i2) {
        this.f2737b = i2;
    }

    public void setStarImageHeight(float f2) {
        this.f2740e = f2;
    }

    public void setStarImagePadding(float f2) {
        this.f2741f = f2;
    }

    public void setStarImageWidth(float f2) {
        this.f2739d = f2;
    }
}
