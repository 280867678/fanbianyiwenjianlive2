package com.slzhibo.library.utils.live.vod.widget;

import android.view.View;
import java.lang.ref.WeakReference;

public final class MeasureHelper {
    private int mCurrentAspectRatio = 0;
    private int mMeasuredHeight;
    private int mMeasuredWidth;
    private int mVideoHeight;
    private int mVideoRotationDegree;
    private int mVideoSarDen;
    private int mVideoSarNum;
    private int mVideoWidth;
    private WeakReference<View> mWeakView;

    public MeasureHelper(View view) {
        this.mWeakView = new WeakReference(view);
    }

    public View getView() {
        WeakReference weakReference = this.mWeakView;
        if (weakReference == null) {
            return null;
        }
        return (View) weakReference.get();
    }

    public void setVideoSize(int i, int i2) {
        this.mVideoWidth = i;
        this.mVideoHeight = i2;
    }

    public void setVideoSampleAspectRatio(int i, int i2) {
        this.mVideoSarNum = i;
        this.mVideoSarDen = i2;
    }

    public void setVideoRotation(int i) {
        this.mVideoRotationDegree = i;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void doMeasure(int r11, int r12) {
        /*
        r10 = this;
        r0 = r10.mVideoRotationDegree;
        r1 = 270; // 0x10e float:3.78E-43 double:1.334E-321;
        r2 = 90;
        if (r0 == r2) goto L_0x000a;
    L_0x0008:
        if (r0 != r1) goto L_0x000d;
    L_0x000a:
        r9 = r12;
        r12 = r11;
        r11 = r9;
    L_0x000d:
        r0 = r10.mVideoWidth;
        r0 = android.view.View.getDefaultSize(r0, r11);
        r3 = r10.mVideoHeight;
        r3 = android.view.View.getDefaultSize(r3, r12);
        r4 = r10.mCurrentAspectRatio;
        r5 = 3;
        if (r4 != r5) goto L_0x0020;
    L_0x001e:
        goto L_0x0117;
    L_0x0020:
        r4 = r10.mVideoWidth;
        if (r4 <= 0) goto L_0x0115;
    L_0x0024:
        r4 = r10.mVideoHeight;
        if (r4 <= 0) goto L_0x0115;
    L_0x0028:
        r0 = android.view.View.MeasureSpec.getMode(r11);
        r11 = android.view.View.MeasureSpec.getSize(r11);
        r3 = android.view.View.MeasureSpec.getMode(r12);
        r12 = android.view.View.MeasureSpec.getSize(r12);
        r4 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        if (r0 != r4) goto L_0x00bc;
    L_0x003c:
        if (r3 != r4) goto L_0x00bc;
    L_0x003e:
        r0 = (float) r11;
        r3 = (float) r12;
        r4 = r0 / r3;
        r5 = r10.mCurrentAspectRatio;
        r6 = 5;
        r7 = 4;
        if (r5 == r7) goto L_0x0070;
    L_0x0048:
        if (r5 == r6) goto L_0x005f;
    L_0x004a:
        r1 = r10.mVideoWidth;
        r1 = (float) r1;
        r2 = r10.mVideoHeight;
        r2 = (float) r2;
        r1 = r1 / r2;
        r2 = r10.mVideoSarNum;
        if (r2 <= 0) goto L_0x0080;
    L_0x0055:
        r5 = r10.mVideoSarDen;
        if (r5 <= 0) goto L_0x0080;
    L_0x0059:
        r2 = (float) r2;
        r1 = r1 * r2;
        r2 = (float) r5;
        r1 = r1 / r2;
        goto L_0x0080;
    L_0x005f:
        r5 = 1068149419; // 0x3faaaaab float:1.3333334 double:5.277359326E-315;
        r8 = r10.mVideoRotationDegree;
        if (r8 == r2) goto L_0x006d;
    L_0x0066:
        if (r8 != r1) goto L_0x0069;
    L_0x0068:
        goto L_0x006d;
    L_0x0069:
        r1 = 1068149419; // 0x3faaaaab float:1.3333334 double:5.277359326E-315;
        goto L_0x0080;
    L_0x006d:
        r1 = 1061158912; // 0x3f400000 float:0.75 double:5.24282163E-315;
        goto L_0x0080;
    L_0x0070:
        r5 = 1071877689; // 0x3fe38e39 float:1.7777778 double:5.295779427E-315;
        r8 = r10.mVideoRotationDegree;
        if (r8 == r2) goto L_0x007e;
    L_0x0077:
        if (r8 != r1) goto L_0x007a;
    L_0x0079:
        goto L_0x007e;
    L_0x007a:
        r1 = 1071877689; // 0x3fe38e39 float:1.7777778 double:5.295779427E-315;
        goto L_0x0080;
    L_0x007e:
        r1 = 1058013184; // 0x3f100000 float:0.5625 double:5.22727967E-315;
    L_0x0080:
        r2 = 1;
        r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1));
        if (r4 <= 0) goto L_0x0087;
    L_0x0085:
        r4 = 1;
        goto L_0x0088;
    L_0x0087:
        r4 = 0;
    L_0x0088:
        r5 = r10.mCurrentAspectRatio;
        if (r5 == 0) goto L_0x00b1;
    L_0x008c:
        if (r5 == r2) goto L_0x00ae;
    L_0x008e:
        if (r5 == r7) goto L_0x00b1;
    L_0x0090:
        if (r5 == r6) goto L_0x00b1;
    L_0x0092:
        if (r4 == 0) goto L_0x009f;
    L_0x0094:
        r12 = r10.mVideoWidth;
        r11 = java.lang.Math.min(r12, r11);
        r12 = (float) r11;
        r12 = r12 / r1;
        r12 = (int) r12;
        goto L_0x0117;
    L_0x009f:
        r11 = r10.mVideoHeight;
        r11 = java.lang.Math.min(r11, r12);
        r12 = (float) r11;
        r12 = r12 * r1;
        r12 = (int) r12;
        r9 = r12;
        r12 = r11;
        r11 = r9;
        goto L_0x0117;
    L_0x00ae:
        if (r4 == 0) goto L_0x00b3;
    L_0x00b0:
        goto L_0x00b7;
    L_0x00b1:
        if (r4 == 0) goto L_0x00b7;
    L_0x00b3:
        r0 = r0 / r1;
        r12 = (int) r0;
        goto L_0x0117;
    L_0x00b7:
        r3 = r3 * r1;
        r11 = (int) r3;
        goto L_0x0117;
    L_0x00bc:
        r1 = 1073741824; // 0x40000000 float:2.0 double:5.304989477E-315;
        if (r0 != r1) goto L_0x00dc;
    L_0x00c0:
        if (r3 != r1) goto L_0x00dc;
    L_0x00c2:
        r0 = r10.mVideoWidth;
        r1 = r0 * r12;
        r2 = r10.mVideoHeight;
        r3 = r11 * r2;
        if (r1 >= r3) goto L_0x00d1;
    L_0x00cc:
        r0 = r0 * r12;
        r11 = r0 / r2;
        goto L_0x0117;
    L_0x00d1:
        r1 = r0 * r12;
        r3 = r11 * r2;
        if (r1 <= r3) goto L_0x0117;
    L_0x00d7:
        r2 = r2 * r11;
        r12 = r2 / r0;
        goto L_0x0117;
    L_0x00dc:
        if (r0 != r1) goto L_0x00ec;
    L_0x00de:
        r0 = r10.mVideoHeight;
        r0 = r0 * r11;
        r1 = r10.mVideoWidth;
        r0 = r0 / r1;
        if (r3 != r4) goto L_0x00ea;
    L_0x00e7:
        if (r0 <= r12) goto L_0x00ea;
    L_0x00e9:
        goto L_0x0117;
    L_0x00ea:
        r12 = r0;
        goto L_0x0117;
    L_0x00ec:
        if (r3 != r1) goto L_0x00fc;
    L_0x00ee:
        r1 = r10.mVideoWidth;
        r1 = r1 * r12;
        r2 = r10.mVideoHeight;
        r1 = r1 / r2;
        if (r0 != r4) goto L_0x00fa;
    L_0x00f7:
        if (r1 <= r11) goto L_0x00fa;
    L_0x00f9:
        goto L_0x0117;
    L_0x00fa:
        r11 = r1;
        goto L_0x0117;
    L_0x00fc:
        r1 = r10.mVideoWidth;
        r2 = r10.mVideoHeight;
        if (r3 != r4) goto L_0x0108;
    L_0x0102:
        if (r2 <= r12) goto L_0x0108;
    L_0x0104:
        r1 = r1 * r12;
        r1 = r1 / r2;
        goto L_0x0109;
    L_0x0108:
        r12 = r2;
    L_0x0109:
        if (r0 != r4) goto L_0x00fa;
    L_0x010b:
        if (r1 <= r11) goto L_0x00fa;
    L_0x010d:
        r12 = r10.mVideoHeight;
        r12 = r12 * r11;
        r0 = r10.mVideoWidth;
        r12 = r12 / r0;
        goto L_0x0117;
    L_0x0115:
        r11 = r0;
        r12 = r3;
    L_0x0117:
        r10.mMeasuredWidth = r11;
        r10.mMeasuredHeight = r12;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.live.vod.widget.MeasureHelper.doMeasure(int, int):void");
    }

    public int getMeasuredWidth() {
        return this.mMeasuredWidth;
    }

    public int getMeasuredHeight() {
        return this.mMeasuredHeight;
    }

    public void setAspectRatio(int i) {
        this.mCurrentAspectRatio = i;
    }
}
