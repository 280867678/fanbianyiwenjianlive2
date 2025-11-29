package p477jc.imui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import co.tinode.tinodesdk.C1908R;

/* renamed from: jc.imui.view.RoundImageView */
/* loaded from: classes.dex */
public class RoundImageView extends BaseImageView {
    private int mRadius;

    public RoundImageView(Context context) {
        this(context, null);
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1908R.styleable.jccore_MessageList);
        this.mRadius = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_avatarRadius, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_radius_avatar_default));
        obtainStyledAttributes.recycle();
    }

    public Bitmap getBitmap(int i, int i2) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        paint.setColor(-16777216);
        RectF rectF = new RectF(0.0f, 0.0f, i, i2);
        int i3 = this.mRadius;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        return createBitmap;
    }

    @Override // p477jc.imui.view.BaseImageView
    public Bitmap getBitmap() {
        return getBitmap(getWidth(), getHeight());
    }

    public void setBorderRadius(int i) {
        this.mRadius = i;
        invalidate();
    }
}
