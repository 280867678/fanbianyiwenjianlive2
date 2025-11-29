package com.transitionseverywhere;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.core.view.GravityCompat;

@TargetApi(14)
public class SidePropagation extends VisibilityPropagation {
    private static final String TAG = "SlidePropagation";
    private float mPropagationSpeed = 3.0f;
    private int mSide = 80;

    public void setSide(int i) {
        this.mSide = i;
    }

    public void setPropagationSpeed(float f) {
        if (f != 0.0f) {
            this.mPropagationSpeed = f;
            return;
        }
        throw new IllegalArgumentException("propagationSpeed may not be 0");
    }

    public long getStartDelay(ViewGroup viewGroup, Transition transition, TransitionValues transitionValues, TransitionValues transitionValues2) {
        VisibilityPropagation visibilityPropagation = this;
        TransitionValues transitionValues3 = transitionValues;
        if (transitionValues3 == null && transitionValues2 == null) {
            return 0;
        }
        int i;
        int viewX;
        int viewY;
        int[] iArr;
        int round;
        int round2;
        int width;
        int height;
        int centerX;
        int centerY;
        float distance;
        long duration;
        Rect epicenter = transition.getEpicenter();
        if (transitionValues2 != null) {
            if (getViewVisibility(transitionValues3) != 0) {
                transitionValues3 = transitionValues2;
                i = 1;
                viewX = getViewX(transitionValues3);
                viewY = getViewY(transitionValues3);
                iArr = new int[2];
                viewGroup.getLocationOnScreen(iArr);
                round = iArr[0] + Math.round(viewGroup.getTranslationX());
                round2 = iArr[1] + Math.round(viewGroup.getTranslationY());
                width = round + viewGroup.getWidth();
                height = round2 + viewGroup.getHeight();
                if (epicenter == null) {
                    centerX = epicenter.centerX();
                    centerY = epicenter.centerY();
                } else {
                    centerX = (round + width) / 2;
                    centerY = (round2 + height) / 2;
                }
                distance = ((float) distance(viewGroup, viewX, viewY, centerX, centerY, round, round2, width, height)) / ((float) getMaxDistance(viewGroup));
                duration = transition.getDuration();
                if (duration < 0) {
                    duration = 300;
                }
                return (long) Math.round((((float) (duration * ((long) i))) / visibilityPropagation.mPropagationSpeed) * distance);
            }
        }
        i = -1;
        viewX = getViewX(transitionValues3);
        viewY = getViewY(transitionValues3);
        iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        round = iArr[0] + Math.round(viewGroup.getTranslationX());
        round2 = iArr[1] + Math.round(viewGroup.getTranslationY());
        width = round + viewGroup.getWidth();
        height = round2 + viewGroup.getHeight();
        if (epicenter == null) {
            centerX = (round + width) / 2;
            centerY = (round2 + height) / 2;
        } else {
            centerX = epicenter.centerX();
            centerY = epicenter.centerY();
        }
        distance = ((float) distance(viewGroup, viewX, viewY, centerX, centerY, round, round2, width, height)) / ((float) getMaxDistance(viewGroup));
        duration = transition.getDuration();
        if (duration < 0) {
            duration = 300;
        }
        return (long) Math.round((((float) (duration * ((long) i))) / visibilityPropagation.mPropagationSpeed) * distance);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @android.annotation.SuppressLint({"RtlHardcoded"})
    private int distance(android.view.View r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13) {
        /*
        r4 = this;
        r0 = r4.mSide;
        r1 = 5;
        r2 = 3;
        r3 = 8388611; // 0x800003 float:1.1754948E-38 double:4.1445245E-317;
        if (r0 != r3) goto L_0x0013;
    L_0x0009:
        r5 = com.transitionseverywhere.utils.ViewUtils.isRtl(r5);
        if (r5 == 0) goto L_0x0011;
    L_0x000f:
        r0 = 5;
        goto L_0x001f;
    L_0x0011:
        r0 = 3;
        goto L_0x001f;
    L_0x0013:
        r3 = 8388613; // 0x800005 float:1.175495E-38 double:4.1445255E-317;
        if (r0 != r3) goto L_0x001f;
    L_0x0018:
        r5 = com.transitionseverywhere.utils.ViewUtils.isRtl(r5);
        if (r5 == 0) goto L_0x000f;
    L_0x001e:
        goto L_0x0011;
    L_0x001f:
        r5 = 0;
        if (r0 == r2) goto L_0x0045;
    L_0x0022:
        if (r0 == r1) goto L_0x003d;
    L_0x0024:
        r9 = 48;
        if (r0 == r9) goto L_0x0035;
    L_0x0028:
        r9 = 80;
        if (r0 == r9) goto L_0x002d;
    L_0x002c:
        goto L_0x004c;
    L_0x002d:
        r7 = r7 - r11;
        r8 = r8 - r6;
        r5 = java.lang.Math.abs(r8);
        r5 = r5 + r7;
        goto L_0x004c;
    L_0x0035:
        r13 = r13 - r7;
        r8 = r8 - r6;
        r5 = java.lang.Math.abs(r8);
        r5 = r5 + r13;
        goto L_0x004c;
    L_0x003d:
        r6 = r6 - r10;
        r9 = r9 - r7;
        r5 = java.lang.Math.abs(r9);
        r5 = r5 + r6;
        goto L_0x004c;
    L_0x0045:
        r12 = r12 - r6;
        r9 = r9 - r7;
        r5 = java.lang.Math.abs(r9);
        r5 = r5 + r12;
    L_0x004c:
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.SidePropagation.distance(android.view.View, int, int, int, int, int, int, int, int):int");
    }

    @SuppressLint({"RtlHardcoded"})
    private int getMaxDistance(ViewGroup viewGroup) {
        int i = this.mSide;
        if (i == 3 || i == 5 || i == GravityCompat.START || i == GravityCompat.END) {
            return viewGroup.getWidth();
        }
        return viewGroup.getHeight();
    }
}
