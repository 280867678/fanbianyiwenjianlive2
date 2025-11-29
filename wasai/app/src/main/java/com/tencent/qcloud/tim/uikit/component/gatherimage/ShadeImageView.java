package com.tencent.qcloud.tim.uikit.component.gatherimage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.widget.ImageView;
import com.tencent.qcloud.tim.uikit.utils.ScreenUtil;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes.dex */
public class ShadeImageView extends ImageView {
    private static SparseArray<Bitmap> sRoundBitmapArray = new SparseArray<>();
    private Bitmap mRoundBitmap;
    private Paint mShadePaint = new Paint();
    private int radius = ScreenUtil.getPxByDp(5.0f);

    public ShadeImageView(Context context) {
        super(context);
    }

    public ShadeImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet);
    }

    public ShadeImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet);
    }

    private void init(AttributeSet attributeSet) {
        setLayerType(2, null);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mShadePaint.setColor(-65536);
        this.mShadePaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.mRoundBitmap = sRoundBitmapArray.get(getMeasuredWidth() + this.radius);
        if (this.mRoundBitmap == null) {
            this.mRoundBitmap = getRoundBitmap();
            sRoundBitmapArray.put(getMeasuredWidth() + this.radius, this.mRoundBitmap);
        }
        canvas.drawBitmap(this.mRoundBitmap, 0.0f, 0.0f, this.mShadePaint);
    }

    private Bitmap getRoundBitmap() {
        Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int parseColor = Color.parseColor("#cfd3d8");
        RectF rectF = new RectF(new Rect(0, 0, getMeasuredWidth(), getMeasuredHeight()));
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(parseColor);
        int i = this.radius;
        canvas.drawRoundRect(rectF, i, i, paint);
        return createBitmap;
    }

    public int getRadius() {
        return this.radius;
    }

    public void setRadius(int i) {
        this.radius = i;
    }
}
