package com.airbnb.lottie.value;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import com.airbnb.lottie.utils.MiscUtils;

public class LottieRelativePointValueCallback extends LottieValueCallback<PointF> {
    private final PointF point = new PointF();

    public LottieRelativePointValueCallback(@NonNull PointF pointF) {
        super(pointF);
    }

    public final PointF getValue(LottieFrameInfo<PointF> lottieFrameInfo) {
        this.point.set(MiscUtils.lerp(((PointF) lottieFrameInfo.getStartValue()).x, ((PointF) lottieFrameInfo.getEndValue()).x, lottieFrameInfo.getInterpolatedKeyframeProgress()), MiscUtils.lerp(((PointF) lottieFrameInfo.getStartValue()).y, ((PointF) lottieFrameInfo.getEndValue()).y, lottieFrameInfo.getInterpolatedKeyframeProgress()));
        lottieFrameInfo = getOffset(lottieFrameInfo);
        this.point.offset(lottieFrameInfo.x, lottieFrameInfo.y);
        return this.point;
    }

    public PointF getOffset(LottieFrameInfo<PointF> lottieFrameInfo) {
        lottieFrameInfo = this.value;
        if (lottieFrameInfo != null) {
            return (PointF) lottieFrameInfo;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }
}
