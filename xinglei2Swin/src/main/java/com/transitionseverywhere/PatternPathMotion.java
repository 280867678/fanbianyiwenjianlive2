package com.transitionseverywhere;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;

public class PatternPathMotion extends PathMotion {
    private Path mOriginalPatternPath;
    private final Path mPatternPath = new Path();
    private final Matrix mTempMatrix = new Matrix();

    public PatternPathMotion() {
        this.mPatternPath.lineTo(1.0f, 0.0f);
        this.mOriginalPatternPath = this.mPatternPath;
    }

    public PatternPathMotion(Context context, AttributeSet attributeSet) {
        context = context.obtainStyledAttributes(attributeSet, R.styleable.PatternPathMotion);
        try {
            attributeSet = context.getString(R.styleable.PatternPathMotion_patternPathData);
            if (attributeSet != null) {
                setPatternPath(PathParser.createPathFromPathData(attributeSet));
                return;
            }
            throw new RuntimeException("pathData must be supplied for patternPathMotion");
        } finally {
            context.recycle();
        }
    }

    public PatternPathMotion(Path path) {
        setPatternPath(path);
    }

    public Path getPatternPath() {
        return this.mOriginalPatternPath;
    }

    public void setPatternPath(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float[] fArr = new float[2];
        pathMeasure.getPosTan(pathMeasure.getLength(), fArr, null);
        float f = fArr[0];
        float f2 = fArr[1];
        pathMeasure.getPosTan(0.0f, fArr, null);
        float f3 = fArr[0];
        float f4 = fArr[1];
        if (f3 == f) {
            if (f4 == f2) {
                throw new IllegalArgumentException("pattern must not end at the starting point");
            }
        }
        this.mTempMatrix.setTranslate(-f3, -f4);
        double d = (double) (f - f3);
        double d2 = (double) (f2 - f4);
        float hypot = 1.0f / ((float) Math.hypot(d, d2));
        this.mTempMatrix.postScale(hypot, hypot);
        this.mTempMatrix.postRotate((float) Math.toDegrees(-Math.atan2(d2, d)));
        path.transform(this.mTempMatrix, this.mPatternPath);
        this.mOriginalPatternPath = path;
    }

    public Path getPath(float f, float f2, float f3, float f4) {
        double d = (double) (f3 - f);
        f3 = (double) (f4 - f2);
        float hypot = (float) Math.hypot(d, f3);
        f3 = Math.atan2(f3, d);
        this.mTempMatrix.setScale(hypot, hypot);
        this.mTempMatrix.postRotate((float) Math.toDegrees(f3));
        this.mTempMatrix.postTranslate(f, f2);
        f = new Path();
        this.mPatternPath.transform(this.mTempMatrix, f);
        return f;
    }
}
