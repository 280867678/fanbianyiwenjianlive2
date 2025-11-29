package com.transitionseverywhere;

import android.content.Context;
import android.graphics.Path;
import android.util.AttributeSet;

/* loaded from: classes2.dex */
public abstract class PathMotion {

    /* renamed from: a */
    public static final PathMotion f30875a = new PathMotion() { // from class: com.transitionseverywhere.PathMotion.1
        @Override // com.transitionseverywhere.PathMotion
        /* renamed from: a */
        public Path mo4804a(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    };

    /* renamed from: a */
    public abstract Path mo4804a(float f, float f2, float f3, float f4);

    public PathMotion() {
    }

    public PathMotion(Context context, AttributeSet attributeSet) {
    }
}
