package com.duoduo.ui.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;
import skin.support.widget.SkinCompatButton;

/* loaded from: classes.dex */
public class SkinIconButton extends SkinCompatButton {
    public SkinIconButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    /* renamed from: ًٌٍٍٍٍِِِِِِِِِّّْْْْْٟٜٖٖٖٕ٘ٓٙٛٔٚٝٞٛٚٞٗ  reason: not valid java name and contains not printable characters */
    private static int m3671(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-716992549);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌَََََُُِِِّْْْٟٖٟٟٞ٘ٔٗٓٔٗٚ٘ٓٚٔٔٞٗٚٝ  reason: not valid java name and contains not printable characters */
    private static String m3672(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 7691));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 28446));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 3720));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDraw(Canvas canvas) {
        Drawable drawable;
        Drawable[] compoundDrawables = getCompoundDrawables();
        if (!(compoundDrawables == null || (drawable = compoundDrawables[0]) == null)) {
            canvas.translate((getWidth() - ((getPaint().measureText(getText().toString()) + drawable.getIntrinsicWidth()) + getCompoundDrawablePadding())) / 2.0f, CropImageView.DEFAULT_ASPECT_RATIO);
        }
        SkinIconButton.super.onDraw(canvas);
    }

    public SkinIconButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SkinIconButton(Context context) {
        super(context);
    }
}
