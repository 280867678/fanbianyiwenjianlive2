package com.slzhibo.library.ui.view.widget.badgeView;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.PointF;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.util.Random;

public class BadgeAnimator extends ValueAnimator {
    private BitmapFragment[][] mFragments;
    private WeakReference<QBadgeView> mWeakBadge;

    private class BitmapFragment {
        int color;
        int maxSize;
        Paint paint = new Paint();
        Random random;
        float size;
        float x;
        float y;

        public BitmapFragment() {
            this.paint.setAntiAlias(true);
            this.paint.setStyle(Style.FILL);
            this.random = new Random();
        }

        public void updata(float f, Canvas canvas) {
            this.paint.setColor(this.color);
            this.x += (((float) this.random.nextInt(this.maxSize)) * 0.1f) * (this.random.nextFloat() - 0.5f);
            this.y += (((float) this.random.nextInt(this.maxSize)) * 0.1f) * (this.random.nextFloat() - 0.5f);
            float f2 = this.x;
            float f3 = this.y;
            float f4 = this.size;
            canvas.drawCircle(f2, f3, f4 - (f * f4), this.paint);
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public BadgeAnimator(android.graphics.Bitmap r3, android.graphics.PointF r4, com.slzhibo.library.ui.view.widget.badgeView.QBadgeView r5) {
        /*
        r2 = this;
        r2.<init>();
        r0 = new java.lang.ref.WeakReference;
        r0.<init>(r5);
        r2.mWeakBadge = r0;
        r5 = 2;
        r5 = new float[r5];
        r5 = {0, 1065353216};
        r2.setFloatValues(r5);
        r0 = 500; // 0x1f4 float:7.0E-43 double:2.47E-321;
        r2.setDuration(r0);
        r3 = r2.getFragments(r3, r4);
        r2.mFragments = r3;
        r3 = new com.slzhibo.library.ui.view.widget.badgeView.BadgeAnimator$1;
        r3.<init>();
        r2.addUpdateListener(r3);
        r3 = new com.slzhibo.library.ui.view.widget.badgeView.BadgeAnimator$2;
        r3.<init>();
        r2.addListener(r3);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.badgeView.BadgeAnimator.<init>(android.graphics.Bitmap, android.graphics.PointF, com.slzhibo.library.ui.view.widget.badgeView.QBadgeView):void");
    }

    public void draw(Canvas canvas) {
        for (int i = 0; i < this.mFragments.length; i++) {
            int i2 = 0;
            while (true) {
                BitmapFragment[][] bitmapFragmentArr = this.mFragments;
                if (i2 >= bitmapFragmentArr[i].length) {
                    break;
                }
                bitmapFragmentArr[i][i2].updata(Float.parseFloat(getAnimatedValue().toString()), canvas);
                i2++;
            }
        }
    }

    private BitmapFragment[][] getFragments(Bitmap bitmap, PointF pointF) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float min = ((float) Math.min(width, height)) / 6.0f;
        float width2 = pointF.x - (((float) bitmap.getWidth()) / 2.0f);
        pointF = pointF.y - (((float) bitmap.getHeight()) / 2.0f);
        BitmapFragment[][] bitmapFragmentArr = (BitmapFragment[][]) Array.newInstance(BitmapFragment.class, new int[]{(int) (((float) height) / min), (int) (((float) width) / min)});
        for (int i = 0; i < bitmapFragmentArr.length; i++) {
            for (int i2 = 0; i2 < bitmapFragmentArr[i].length; i2++) {
                BitmapFragment bitmapFragment = new BitmapFragment();
                float f = ((float) i2) * min;
                float f2 = ((float) i) * min;
                bitmapFragment.color = bitmap.getPixel((int) f, (int) f2);
                bitmapFragment.x = f + width2;
                bitmapFragment.y = f2 + pointF;
                bitmapFragment.size = min;
                bitmapFragment.maxSize = Math.max(width, height);
                bitmapFragmentArr[i][i2] = bitmapFragment;
            }
        }
        bitmap.recycle();
        return bitmapFragmentArr;
    }
}
