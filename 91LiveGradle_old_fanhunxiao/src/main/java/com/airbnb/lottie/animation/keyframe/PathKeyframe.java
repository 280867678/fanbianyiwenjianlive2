package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PointF;
import android.support.annotation.Nullable;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;

public class PathKeyframe extends Keyframe<PointF> {
    @Nullable
    private Path path;

    public PathKeyframe(LottieComposition lottieComposition, Keyframe<PointF> keyframe) {
        super(lottieComposition, keyframe.startValue, keyframe.endValue, keyframe.interpolator, keyframe.startFrame, keyframe.endFrame);
        T t;
        T t2 = this.endValue;
        boolean z = (t2 == null || (t = this.startValue) == null || !t.equals(((PointF) t2).x, ((PointF) t2).y)) ? false : true;
        T t3 = this.endValue;
        if (t3 != null && !z) {
            this.path = Utils.createPath(this.startValue, t3, keyframe.pathCp1, keyframe.pathCp2);
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Path getPath() {
        return this.path;
    }
}
