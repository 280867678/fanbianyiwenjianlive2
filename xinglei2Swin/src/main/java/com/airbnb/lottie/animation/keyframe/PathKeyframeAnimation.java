package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

public class PathKeyframeAnimation extends KeyframeAnimation<PointF> {
    private PathMeasure pathMeasure;
    private PathKeyframe pathMeasureKeyframe;
    private final PointF point = new PointF();
    private final float[] pos = new float[2];

    public PathKeyframeAnimation(List<? extends Keyframe<PointF>> list) {
        super(list);
    }

    public PointF getValue(Keyframe<PointF> keyframe, float f) {
        Keyframe keyframe2 = (PathKeyframe) keyframe;
        Path path = keyframe2.getPath();
        if (path == null) {
            return (PointF) keyframe.startValue;
        }
        LottieValueCallback lottieValueCallback = this.valueCallback;
        if (lottieValueCallback != null) {
            PointF pointF = (PointF) lottieValueCallback.getValueInternal(keyframe2.startFrame, keyframe2.endFrame.floatValue(), keyframe2.startValue, keyframe2.endValue, getLinearCurrentKeyframeProgress(), f, getProgress());
            if (pointF != null) {
                return pointF;
            }
        }
        if (this.pathMeasureKeyframe != keyframe2) {
            this.pathMeasure = new PathMeasure(path, false);
            this.pathMeasureKeyframe = keyframe2;
        }
        keyframe = this.pathMeasure;
        keyframe.getPosTan(f * keyframe.getLength(), this.pos, null);
        keyframe = this.point;
        f = this.pos;
        keyframe.set(f[0], f[1]);
        return this.point;
    }
}
