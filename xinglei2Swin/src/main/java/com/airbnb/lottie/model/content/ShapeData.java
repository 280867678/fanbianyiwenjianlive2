package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import androidx.annotation.FloatRange;
import com.airbnb.lottie.L;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.utils.MiscUtils;
import java.util.ArrayList;
import java.util.List;

public class ShapeData {
    private boolean closed;
    private final List<CubicCurveData> curves = new ArrayList();
    private PointF initialPoint;

    public ShapeData(PointF pointF, boolean z, List<CubicCurveData> list) {
        this.initialPoint = pointF;
        this.closed = z;
        this.curves.addAll(list);
    }

    private void setInitialPoint(float f, float f2) {
        if (this.initialPoint == null) {
            this.initialPoint = new PointF();
        }
        this.initialPoint.set(f, f2);
    }

    public PointF getInitialPoint() {
        return this.initialPoint;
    }

    public boolean isClosed() {
        return this.closed;
    }

    public List<CubicCurveData> getCurves() {
        return this.curves;
    }

    public void interpolateBetween(ShapeData shapeData, ShapeData shapeData2, @FloatRange(from = 0.0d, to = 1.0d) float f) {
        boolean z;
        int min;
        int i;
        PointF initialPoint;
        PointF initialPoint2;
        if (this.initialPoint == null) {
            this.initialPoint = new PointF();
        }
        if (!shapeData.isClosed()) {
            if (!shapeData2.isClosed()) {
                z = false;
                this.closed = z;
                if (shapeData.getCurves().size() != shapeData2.getCurves().size()) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Curves must have the same number of control points. Shape 1: ");
                    stringBuilder.append(shapeData.getCurves().size());
                    stringBuilder.append("\tShape 2: ");
                    stringBuilder.append(shapeData2.getCurves().size());
                    L.warn(stringBuilder.toString());
                }
                if (this.curves.isEmpty()) {
                    min = Math.min(shapeData.getCurves().size(), shapeData2.getCurves().size());
                    for (i = 0; i < min; i++) {
                        this.curves.add(new CubicCurveData());
                    }
                }
                initialPoint = shapeData.getInitialPoint();
                initialPoint2 = shapeData2.getInitialPoint();
                setInitialPoint(MiscUtils.lerp(initialPoint.x, initialPoint2.x, f), MiscUtils.lerp(initialPoint.y, initialPoint2.y, f));
                for (min = this.curves.size() - 1; min >= 0; min--) {
                    CubicCurveData cubicCurveData = (CubicCurveData) shapeData.getCurves().get(min);
                    CubicCurveData cubicCurveData2 = (CubicCurveData) shapeData2.getCurves().get(min);
                    PointF controlPoint1 = cubicCurveData.getControlPoint1();
                    PointF controlPoint2 = cubicCurveData.getControlPoint2();
                    initialPoint2 = cubicCurveData.getVertex();
                    PointF controlPoint12 = cubicCurveData2.getControlPoint1();
                    PointF controlPoint22 = cubicCurveData2.getControlPoint2();
                    PointF vertex = cubicCurveData2.getVertex();
                    ((CubicCurveData) this.curves.get(min)).setControlPoint1(MiscUtils.lerp(controlPoint1.x, controlPoint12.x, f), MiscUtils.lerp(controlPoint1.y, controlPoint12.y, f));
                    ((CubicCurveData) this.curves.get(min)).setControlPoint2(MiscUtils.lerp(controlPoint2.x, controlPoint22.x, f), MiscUtils.lerp(controlPoint2.y, controlPoint22.y, f));
                    ((CubicCurveData) this.curves.get(min)).setVertex(MiscUtils.lerp(initialPoint2.x, vertex.x, f), MiscUtils.lerp(initialPoint2.y, vertex.y, f));
                }
            }
        }
        z = true;
        this.closed = z;
        if (shapeData.getCurves().size() != shapeData2.getCurves().size()) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Curves must have the same number of control points. Shape 1: ");
            stringBuilder2.append(shapeData.getCurves().size());
            stringBuilder2.append("\tShape 2: ");
            stringBuilder2.append(shapeData2.getCurves().size());
            L.warn(stringBuilder2.toString());
        }
        if (this.curves.isEmpty()) {
            min = Math.min(shapeData.getCurves().size(), shapeData2.getCurves().size());
            for (i = 0; i < min; i++) {
                this.curves.add(new CubicCurveData());
            }
        }
        initialPoint = shapeData.getInitialPoint();
        initialPoint2 = shapeData2.getInitialPoint();
        setInitialPoint(MiscUtils.lerp(initialPoint.x, initialPoint2.x, f), MiscUtils.lerp(initialPoint.y, initialPoint2.y, f));
        for (min = this.curves.size() - 1; min >= 0; min--) {
            CubicCurveData cubicCurveData3 = (CubicCurveData) shapeData.getCurves().get(min);
            CubicCurveData cubicCurveData22 = (CubicCurveData) shapeData2.getCurves().get(min);
            PointF controlPoint13 = cubicCurveData3.getControlPoint1();
            PointF controlPoint23 = cubicCurveData3.getControlPoint2();
            initialPoint2 = cubicCurveData3.getVertex();
            PointF controlPoint122 = cubicCurveData22.getControlPoint1();
            PointF controlPoint222 = cubicCurveData22.getControlPoint2();
            PointF vertex2 = cubicCurveData22.getVertex();
            ((CubicCurveData) this.curves.get(min)).setControlPoint1(MiscUtils.lerp(controlPoint13.x, controlPoint122.x, f), MiscUtils.lerp(controlPoint13.y, controlPoint122.y, f));
            ((CubicCurveData) this.curves.get(min)).setControlPoint2(MiscUtils.lerp(controlPoint23.x, controlPoint222.x, f), MiscUtils.lerp(controlPoint23.y, controlPoint222.y, f));
            ((CubicCurveData) this.curves.get(min)).setVertex(MiscUtils.lerp(initialPoint2.x, vertex2.x, f), MiscUtils.lerp(initialPoint2.y, vertex2.y, f));
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShapeData{numCurves=");
        stringBuilder.append(this.curves.size());
        stringBuilder.append("closed=");
        stringBuilder.append(this.closed);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
