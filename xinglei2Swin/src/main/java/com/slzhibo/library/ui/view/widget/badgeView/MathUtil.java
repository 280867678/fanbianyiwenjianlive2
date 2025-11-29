package com.slzhibo.library.ui.view.widget.badgeView;

import android.graphics.PointF;
import java.util.List;

public class MathUtil {
    public static final double CIRCLE_RADIAN = 6.283185307179586d;

    public static double radianToAngle(double d) {
        return (d / 6.283185307179586d) * 360.0d;
    }

    public static double getTanRadian(double d, int i) {
        if (d < 0.0d) {
            d += 1.5707963267948966d;
        }
        double d2 = (double) (i - 1);
        Double.isNaN(d2);
        return d + (d2 * 1.5707963267948966d);
    }

    public static int getQuadrant(PointF pointF, PointF pointF2) {
        float f = pointF.x;
        float f2 = pointF2.x;
        if (f > f2) {
            pointF = pointF.y;
            pointF2 = pointF2.y;
            if (pointF > pointF2) {
                return 4;
            }
            if (pointF < pointF2) {
                return 1;
            }
        } else if (f < f2) {
            pointF = pointF.y;
            pointF2 = pointF2.y;
            if (pointF > pointF2) {
                return 3;
            }
            if (pointF < pointF2) {
                return 2;
            }
        }
        return -1;
    }

    public static float getPointDistance(PointF pointF, PointF pointF2) {
        return (float) Math.sqrt(Math.pow((double) (pointF.x - pointF2.x), 2.0d) + Math.pow((double) (pointF.y - pointF2.y), 2.0d));
    }

    public static void getInnertangentPoints(PointF pointF, float f, Double d, List<PointF> list) {
        if (d != null) {
            double atan = (double) ((float) Math.atan(d.doubleValue()));
            double cos = Math.cos(atan);
            f = (double) f;
            Double.isNaN(f);
            float f2 = (float) (cos * f);
            atan = Math.sin(atan);
            Double.isNaN(f);
            d = (float) (atan * f);
            f = f2;
        } else {
            d = null;
        }
        list.add(new PointF(pointF.x + f, pointF.y + d));
        list.add(new PointF(pointF.x - f, pointF.y - d));
    }
}
