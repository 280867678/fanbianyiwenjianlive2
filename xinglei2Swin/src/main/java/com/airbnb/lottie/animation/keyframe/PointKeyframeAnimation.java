package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

public class PointKeyframeAnimation extends KeyframeAnimation<PointF> {
    private final PointF point = new PointF();

    public PointKeyframeAnimation(List<Keyframe<PointF>> list) {
        super(list);
    }

    public PointF getValue(Keyframe<PointF> keyframe, float f) {
        Object obj = keyframe.startValue;
        if (obj != null) {
            Object obj2 = keyframe.endValue;
            if (obj2 != null) {
                PointF pointF = (PointF) obj;
                PointF pointF2 = (PointF) obj2;
                LottieValueCallback lottieValueCallback = this.valueCallback;
                if (lottieValueCallback != null) {
                    PointF pointF3 = (PointF) lottieValueCallback.getValueInternal(keyframe.startFrame, keyframe.endFrame.floatValue(), pointF, pointF2, f, getLinearCurrentKeyframeProgress(), getProgress());
                    if (pointF3 != null) {
                        return pointF3;
                    }
                }
                keyframe = this.point;
                float f2 = pointF.x;
                f2 += (pointF2.x - f2) * f;
                float f3 = pointF.y;
                keyframe.set(f2, f3 + (f * (pointF2.y - f3)));
                return this.point;
            }
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
