package com.transitionseverywhere;

import android.graphics.Path;

/* loaded from: classes2.dex */
public abstract class PathMotion {

    /* renamed from: a */
    public static final PathMotion f11580a = new C3858a();

    /* renamed from: com.transitionseverywhere.PathMotion$a */
    /* loaded from: classes2.dex */
    public static class C3858a extends PathMotion {
        @Override // com.transitionseverywhere.PathMotion
        /* renamed from: a */
        public Path mo11161a(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    }

    /* renamed from: a */
    public abstract Path mo11161a(float f, float f2, float f3, float f4);
}
