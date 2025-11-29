package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.ImageView;
import android.widget.RelativeLayout.LayoutParams;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.waterdrop.WaterDropView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.ProgressDrawable;

public class WaterDropHeader extends InternalAbstract implements RefreshHeader {
    protected static final float MAX_PROGRESS_ANGLE = 0.8f;
    protected ImageView mImageView;
    protected MaterialProgressDrawable mProgress;
    protected ProgressDrawable mProgressDrawable;
    protected RefreshState mState;
    protected WaterDropView mWaterDropView;

    /* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.WaterDropHeader$2 */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState = new int[RefreshState.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState = r0;
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.None;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullDownToRefresh;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullDownCanceled;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.ReleaseToRefresh;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.Refreshing;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.RefreshFinish;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r2 = 6;	 Catch:{ NoSuchFieldError -> 0x004b }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.WaterDropHeader.2.<clinit>():void");
        }
    }

    public WaterDropHeader(Context context) {
        this(context, null);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public WaterDropHeader(android.content.Context r6, android.util.AttributeSet r7) {
        /*
        r5 = this;
        r0 = 0;
        r5.<init>(r6, r7, r0);
        r7 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle.values;
        r1 = r7.length;
        r2 = 0;
    L_0x0008:
        if (r2 >= r1) goto L_0x0016;
    L_0x000a:
        r3 = r7[r2];
        r4 = r3.scale;
        if (r4 == 0) goto L_0x0013;
    L_0x0010:
        r5.mSpinnerStyle = r3;
        goto L_0x0016;
    L_0x0013:
        r2 = r2 + 1;
        goto L_0x0008;
    L_0x0016:
        r7 = new com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.waterdrop.WaterDropView;
        r7.<init>(r6);
        r5.mWaterDropView = r7;
        r7 = r5.mWaterDropView;
        r7.updateCompleteState(r0);
        r7 = r5.mWaterDropView;
        r1 = -1;
        r5.addView(r7, r1, r1);
        r7 = new com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.ProgressDrawable;
        r7.<init>();
        r5.mProgressDrawable = r7;
        r7 = r5.mProgressDrawable;
        r7.setCallback(r5);
        r1 = 1101004800; // 0x41a00000 float:20.0 double:5.439686476E-315;
        r2 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil.dp2px(r1);
        r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil.dp2px(r1);
        r7.setBounds(r0, r0, r2, r1);
        r7 = new android.widget.ImageView;
        r7.<init>(r6);
        r5.mImageView = r7;
        r6 = new com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;
        r7 = r5.mImageView;
        r6.<init>(r7);
        r5.mProgress = r6;
        r6 = r5.mProgress;
        r7 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        r6.setAlpha(r7);
        r6 = r5.mProgress;
        r7 = 6;
        r7 = new int[r7];
        r7 = {-1, -16737844, -48060, -10053376, -5609780, -30720};
        r6.setColorSchemeColors(r7);
        r6 = r5.mImageView;
        r7 = r5.mProgress;
        r6.setImageDrawable(r7);
        r6 = r5.mImageView;
        r7 = 1106247680; // 0x41f00000 float:30.0 double:5.465589745E-315;
        r0 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil.dp2px(r7);
        r7 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil.dp2px(r7);
        r5.addView(r6, r0, r7);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.WaterDropHeader.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        View view = this.mImageView;
        View view2 = this.mWaterDropView;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        view.measure(MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824), MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824));
        view2.measure(MeasureSpec.makeMeasureSpec(MeasureSpec.getSize(i), Integer.MIN_VALUE), i2);
        super.setMeasuredDimension(View.resolveSize(Math.max(view.getMeasuredWidth(), view2.getMeasuredWidth()), i), View.resolveSize(Math.max(view.getMeasuredHeight(), view2.getMeasuredHeight()), i2));
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        z = this.mImageView;
        i = this.mWaterDropView;
        i2 = getMeasuredWidth();
        i3 = i.getMeasuredWidth();
        i2 /= 2;
        int i5 = i3 / 2;
        int i6 = i2 - i5;
        i.layout(i6, 0, i6 + i3, i.getMeasuredHeight() + 0);
        i4 = z.getMeasuredWidth();
        i6 = z.getMeasuredHeight();
        int i7 = i4 / 2;
        i2 -= i7;
        i5 -= i7;
        i3 = (i3 - i4) / 2;
        if (i5 + i6 > i.getBottom() - i3) {
            i5 = (i.getBottom() - i3) - i6;
        }
        z.layout(i2, i5, i4 + i2, i6 + i5);
    }

    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        View view = this.mWaterDropView;
        Drawable drawable = this.mProgressDrawable;
        if (this.mState == RefreshState.Refreshing) {
            canvas.save();
            canvas.translate((((float) getWidth()) / 2.0f) - (((float) drawable.getBounds().width()) / 2.0f), ((float) (this.mWaterDropView.getMaxCircleRadius() + view.getPaddingTop())) - (((float) drawable.getBounds().height()) / 2.0f));
            drawable.draw(canvas);
            canvas.restore();
        }
    }

    public void invalidateDrawable(@NonNull Drawable drawable) {
        invalidate();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onMoving(boolean r5, float r6, int r7, int r8, int r9) {
        /*
        r4 = this;
        if (r5 != 0) goto L_0x000c;
    L_0x0002:
        r6 = r4.mState;
        r0 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.Refreshing;
        if (r6 == r0) goto L_0x001a;
    L_0x0008:
        r0 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.RefreshReleased;
        if (r6 == r0) goto L_0x001a;
    L_0x000c:
        r6 = r4.mWaterDropView;
        r0 = 0;
        r0 = java.lang.Math.max(r7, r0);
        r9 = r9 + r8;
        r6.updateCompleteState(r0, r9);
        r6.postInvalidate();
    L_0x001a:
        if (r5 == 0) goto L_0x0099;
    L_0x001c:
        r5 = (float) r7;
        r6 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r5 = r5 * r6;
        r9 = (float) r8;
        r5 = r5 / r9;
        r5 = java.lang.Math.abs(r5);
        r5 = java.lang.Math.min(r6, r5);
        r0 = (double) r5;
        r2 = 4600877379321698714; // 0x3fd999999999999a float:-1.5881868E-23 double:0.4;
        java.lang.Double.isNaN(r0);
        r0 = r0 - r2;
        r2 = 0;
        r0 = java.lang.Math.max(r0, r2);
        r5 = (float) r0;
        r0 = 1084227584; // 0x40a00000 float:5.0 double:5.356796015E-315;
        r5 = r5 * r0;
        r0 = 1077936128; // 0x40400000 float:3.0 double:5.325712093E-315;
        r5 = r5 / r0;
        r7 = java.lang.Math.abs(r7);
        r7 = r7 - r8;
        r7 = (float) r7;
        r8 = 1073741824; // 0x40000000 float:2.0 double:5.304989477E-315;
        r0 = r9 * r8;
        r7 = java.lang.Math.min(r7, r0);
        r7 = r7 / r9;
        r9 = 0;
        r7 = java.lang.Math.max(r9, r7);
        r0 = 1082130432; // 0x40800000 float:4.0 double:5.34643471E-315;
        r7 = r7 / r0;
        r0 = (double) r7;
        r2 = 4611686018427387904; // 0x4000000000000000 float:0.0 double:2.0;
        r2 = java.lang.Math.pow(r0, r2);
        java.lang.Double.isNaN(r0);
        r0 = r0 - r2;
        r7 = (float) r0;
        r7 = r7 * r8;
        r0 = 1061997773; // 0x3f4ccccd float:0.8 double:5.246966156E-315;
        r1 = r5 * r0;
        r2 = -1098907648; // 0xffffffffbe800000 float:-0.25 double:NaN;
        r3 = 1053609165; // 0x3ecccccd float:0.4 double:5.205520926E-315;
        r3 = r3 * r5;
        r3 = r3 + r2;
        r7 = r7 * r8;
        r3 = r3 + r7;
        r7 = 1056964608; // 0x3f000000 float:0.5 double:5.222099017E-315;
        r3 = r3 * r7;
        r7 = r4.mProgress;
        r8 = 1;
        r7.showArrow(r8);
        r7 = r4.mProgress;
        r8 = java.lang.Math.min(r0, r1);
        r7.setStartEndTrim(r9, r8);
        r7 = r4.mProgress;
        r5 = java.lang.Math.min(r6, r5);
        r7.setArrowScale(r5);
        r5 = r4.mProgress;
        r5.setProgressRotation(r3);
    L_0x0099:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.WaterDropHeader.onMoving(boolean, float, int, int, int):void");
    }

    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        refreshLayout = this.mWaterDropView;
        refreshState = this.mImageView;
        this.mState = refreshState2;
        switch (AnonymousClass2.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[refreshState2.ordinal()]) {
            case 1:
                refreshLayout.setVisibility(0);
                refreshState.setVisibility(0);
                return;
            case 2:
                refreshLayout.setVisibility(0);
                refreshState.setVisibility(0);
                return;
            case 3:
            case 5:
                return;
            case 4:
                refreshLayout.setVisibility(0);
                refreshState.setVisibility(0);
                return;
            case 6:
                refreshLayout.setVisibility(8);
                refreshState.setVisibility(8);
                return;
            default:
                return;
        }
    }

    public void onReleased(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        refreshLayout = this.mImageView;
        i = this.mWaterDropView;
        this.mProgressDrawable.start();
        refreshLayout.setVisibility(8);
        this.mWaterDropView.createAnimator().start();
        i.animate().setDuration(150).alpha(0).setListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                i.setVisibility(8);
                i.setAlpha(1.0f);
            }
        });
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        this.mProgressDrawable.stop();
        return null;
    }

    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.mWaterDropView.setIndicatorColor(iArr[0]);
        }
    }
}
