package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;

public class PathKeyframe extends Keyframe<PointF> {
    @Nullable
    private Path path;

    public PathKeyframe(LottieComposition lottieComposition, Keyframe<PointF> keyframe) {
        Object obj;
        super(lottieComposition, keyframe.startValue, keyframe.endValue, keyframe.interpolator, keyframe.startFrame, keyframe.endFrame);
        lottieComposition = this.endValue;
        if (lottieComposition != null) {
            obj = this.startValue;
            if (!(obj == null || ((PointF) obj).equals(((PointF) lottieComposition).x, ((PointF) lottieComposition).y) == null)) {
                lottieComposition = true;
                obj = this.endValue;
                if (obj != null && r8 == null) {
                    this.path = Utils.createPath((PointF) this.startValue, (PointF) obj, keyframe.pathCp1, keyframe.pathCp2);
                    return;
                }
            }
        }
        lottieComposition = null;
        obj = this.endValue;
        if (obj != null) {
        }
    }

    @Nullable
    Path getPath() {
        return this.path;
    }
}
