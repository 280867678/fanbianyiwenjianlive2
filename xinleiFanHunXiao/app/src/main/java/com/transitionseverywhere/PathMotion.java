package com.transitionseverywhere;

import android.content.Context;
import android.graphics.Path;
import android.util.AttributeSet;

/* loaded from: classes12.dex */
public abstract class PathMotion {
    public static final PathMotion STRAIGHT_PATH_MOTION = new PathMotion() { // from class: com.transitionseverywhere.PathMotion.1
        @Override // com.transitionseverywhere.PathMotion
        public Path getPath(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    };

    public abstract Path getPath(float f, float f2, float f3, float f4);

    public PathMotion() {
    }

    public PathMotion(Context context, AttributeSet attributeSet) {
    }
}
