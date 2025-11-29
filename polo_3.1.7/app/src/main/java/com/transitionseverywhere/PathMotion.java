package com.transitionseverywhere;

import android.graphics.Path;

/* loaded from: classes2.dex */
public abstract class PathMotion {

    /* renamed from: a  reason: collision with root package name */
    public static final PathMotion f7426a = new a();

    /* loaded from: classes2.dex */
    public static class a extends PathMotion {
        @Override // com.transitionseverywhere.PathMotion
        public Path a(float f2, float f3, float f4, float f5) {
            Path path = new Path();
            path.moveTo(f2, f3);
            path.lineTo(f4, f5);
            return path;
        }
    }

    public abstract Path a(float f2, float f3, float f4, float f5);
}
