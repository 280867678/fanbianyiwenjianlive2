package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.pgl.sys.ces.out.ISdkLite;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes.dex */
public class RoundImageView extends ImageView {

    /* renamed from: a  reason: collision with root package name */
    private int f2715a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f2716b = 0;

    public RoundImageView(Context context) {
        super(context);
    }

    private Bitmap a(Bitmap bitmap, int i2) {
        Bitmap bitmap2;
        int i3 = i2 * 2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (height > width) {
            bitmap2 = Bitmap.createBitmap(bitmap, 0, (height - width) / 2, width, width);
        } else {
            bitmap2 = height < width ? Bitmap.createBitmap(bitmap, (width - height) / 2, 0, height, height) : null;
        }
        if (bitmap2 != null) {
            bitmap = bitmap2;
        }
        if (!(bitmap.getWidth() == i3 && bitmap.getHeight() == i3)) {
            bitmap = Bitmap.createScaledBitmap(bitmap, i3, i3, true);
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawCircle(bitmap.getWidth() / 2, bitmap.getHeight() / 2, bitmap.getWidth() / 2, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return createBitmap;
    }

    /* renamed from: ًٌََُُُُُِّٜٟٟٕٕٕٟٖٓٛٚٔٔ٘ٗٓٓٛٗٓٞ٘ٞٚ٘ٛ٘ٚٝ  reason: not valid java name and contains not printable characters */
    private static String m1811(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 32113));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61543));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62530));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٌٌُُُّّْْٜٖٜٕٜٖٜٜٟٕٟٕٝٙٙٝٓٙٚٔٚٗٞٙٔ٘  reason: not valid java name and contains not printable characters */
    private static int m1812(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-155624039);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap bitmap;
        Bitmap bitmap2;
        int i2;
        Bitmap bitmap3;
        Drawable drawable = getDrawable();
        if (drawable != null && getWidth() != 0 && getHeight() != 0) {
            measure(0, 0);
            if (drawable.getClass() != NinePatchDrawable.class && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null) {
                try {
                    bitmap2 = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                } catch (Throwable unused) {
                    bitmap2 = null;
                }
                if (bitmap2 == null) {
                    super.onDraw(canvas);
                    return;
                }
                if (this.f2715a == 0) {
                    this.f2715a = getWidth();
                }
                if (this.f2716b == 0) {
                    this.f2716b = getHeight();
                }
                int i3 = this.f2715a;
                int i4 = this.f2716b;
                if (i3 >= i4) {
                    i3 = i4;
                }
                try {
                    bitmap3 = a(bitmap2, i3 / 2);
                } catch (Throwable unused2) {
                    bitmap3 = null;
                }
                if (bitmap3 == null) {
                    super.onDraw(canvas);
                } else {
                    canvas.drawBitmap(bitmap3, (this.f2715a / 2) - i2, (this.f2716b / 2) - i2, (Paint) null);
                }
            }
        }
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RoundImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
