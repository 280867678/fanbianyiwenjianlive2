package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

import java.lang.reflect.Array;

public class SpecialDanmaku extends BaseDanmaku {
    public long alphaDuration;
    public int beginAlpha;
    public float beginX;
    public float beginY;
    private float[] currStateValues = new float[4];
    public int deltaAlpha;
    public float deltaX;
    public float deltaY;
    public int endAlpha;
    public float endX;
    public float endY;
    public boolean isQuadraticEaseOut = false;
    public LinePath[] linePaths;
    private int mCurrentHeight = 0;
    private int mCurrentWidth = 0;
    private ScaleFactor mScaleFactor;
    private int mScaleFactorChangedFlag;
    public float pivotX;
    public float pivotY;
    public float rotateX;
    public float rotateZ;
    public long translationDuration;
    public long translationStartDelay;

    public class LinePath {
        public long beginTime;
        float delatX;
        float deltaY;
        public long duration;
        public long endTime;
        Point pBegin;
        Point pEnd;

        public void setPoints(Point point, Point point2) {
            this.pBegin = point;
            this.pEnd = point2;
            this.delatX = point2.x - point.x;
            this.deltaY = point2.y - point.y;
        }

        public float getDistance() {
            return this.pEnd.getDistance(this.pBegin);
        }

        public float[] getBeginPoint() {
            r0 = new float[2];
            Point point = this.pBegin;
            r0[0] = point.x;
            r0[1] = point.y;
            return r0;
        }

        public float[] getEndPoint() {
            r0 = new float[2];
            Point point = this.pEnd;
            r0[0] = point.x;
            r0[1] = point.y;
            return r0;
        }
    }

    private class Point {
        float x;
        float y;

        public Point(float f, float f2) {
            this.x = f;
            this.y = f2;
        }

        public float getDistance(Point point) {
            float abs = Math.abs(this.x - point.x);
            point = Math.abs(this.y - point.y);
            return (float) Math.sqrt((double) ((abs * abs) + (point * point)));
        }
    }

    public static class ScaleFactor {
        int flag = 0;
        int height;
        float scaleX;
        float scaleY;
        int width;

        public ScaleFactor(int i, int i2, float f, float f2) {
            update(i, i2, f, f2);
        }

        public void update(int i, int i2, float f, float f2) {
            if (!(Float.compare(this.scaleX, f) == 0 && Float.compare(this.scaleY, f2) == 0)) {
                this.flag++;
            }
            this.width = i;
            this.height = i2;
            this.scaleX = f;
            this.scaleY = f2;
        }

        public boolean isUpdated(int i, int i2, int i3) {
            return (this.flag == i || (this.width == i2 && this.height == i3)) ? false : true;
        }
    }

    private static final float getQuadEaseOutProgress(long j, long j2) {
        float f = ((float) j) / ((float) j2);
        return (-1.0f * f) * (f - 2.0f);
    }

    public int getType() {
        return 7;
    }

    public void measure(IDisplayer iDisplayer, boolean z) {
        super.measure(iDisplayer, z);
        if (!this.mCurrentWidth || !this.mCurrentHeight) {
            this.mCurrentWidth = iDisplayer.getWidth();
            this.mCurrentHeight = iDisplayer.getHeight();
        }
    }

    public void layout(IDisplayer iDisplayer, float f, float f2) {
        getRectAtTime(iDisplayer, this.mTimer.currMillisecond);
    }

    public float[] getRectAtTime(IDisplayer iDisplayer, long j) {
        BaseDanmaku baseDanmaku = this;
        if (!isMeasured()) {
            return null;
        }
        float f;
        int i;
        if (baseDanmaku.mScaleFactor.isUpdated(baseDanmaku.mScaleFactorChangedFlag, baseDanmaku.mCurrentWidth, baseDanmaku.mCurrentHeight)) {
            ScaleFactor scaleFactor = baseDanmaku.mScaleFactor;
            f = scaleFactor.scaleX;
            float f2 = scaleFactor.scaleY;
            setTranslationData(baseDanmaku.beginX * f, baseDanmaku.beginY * f2, baseDanmaku.endX * f, baseDanmaku.endY * f2, baseDanmaku.translationDuration, baseDanmaku.translationStartDelay);
            LinePath[] linePathArr = baseDanmaku.linePaths;
            if (linePathArr != null && linePathArr.length > 0) {
                int length = linePathArr.length;
                float[][] fArr = (float[][]) Array.newInstance(float.class, new int[]{length + 1, 2});
                i = 0;
                while (i < length) {
                    fArr[i] = baseDanmaku.linePaths[i].getBeginPoint();
                    int i2 = i + 1;
                    fArr[i2] = baseDanmaku.linePaths[i].getEndPoint();
                    i = i2;
                }
                for (length = 0; length < fArr.length; length++) {
                    float[] fArr2 = fArr[length];
                    fArr2[0] = fArr2[0] * f;
                    fArr2 = fArr[length];
                    fArr2[1] = fArr2[1] * f2;
                }
                setLinePathData(fArr);
            }
            scaleFactor = baseDanmaku.mScaleFactor;
            baseDanmaku.mScaleFactorChangedFlag = scaleFactor.flag;
            baseDanmaku.mCurrentWidth = scaleFactor.width;
            baseDanmaku.mCurrentHeight = scaleFactor.height;
        }
        long actualTime = j - getActualTime();
        long j2 = baseDanmaku.alphaDuration;
        if (j2 > 0) {
            int i3 = baseDanmaku.deltaAlpha;
            if (i3 != 0) {
                if (actualTime >= j2) {
                    baseDanmaku.alpha = baseDanmaku.endAlpha;
                } else {
                    baseDanmaku.alpha = baseDanmaku.beginAlpha + ((int) (((float) i3) * (((float) actualTime) / ((float) j2))));
                }
            }
        }
        float f3 = baseDanmaku.beginX;
        float f4 = baseDanmaku.beginY;
        long j3 = actualTime - baseDanmaku.translationStartDelay;
        long j4 = baseDanmaku.translationDuration;
        if (j4 > 0 && j3 >= 0 && j3 <= j4) {
            LinePath[] linePathArr2 = baseDanmaku.linePaths;
            float f5;
            float f6;
            if (linePathArr2 != null) {
                LinePath linePath;
                int length2 = linePathArr2.length;
                f = f4;
                f4 = f3;
                i = 0;
                while (i < length2) {
                    linePath = linePathArr2[i];
                    if (j3 >= linePath.beginTime && j3 < linePath.endTime) {
                        break;
                    }
                    Point point = linePath.pEnd;
                    float f7 = point.x;
                    f = point.y;
                    i++;
                    f4 = f7;
                }
                linePath = null;
                if (linePath != null) {
                    f3 = linePath.delatX;
                    float f8 = linePath.deltaY;
                    f5 = ((float) (actualTime - linePath.beginTime)) / ((float) linePath.duration);
                    Point point2 = linePath.pBegin;
                    float f9 = point2.x;
                    f6 = point2.y;
                    if (f3 != 0.0f) {
                        f4 = f9 + (f3 * f5);
                    }
                    if (f8 != 0.0f) {
                        f = f6 + (f8 * f5);
                    }
                }
                f3 = f4;
                f4 = f;
            } else {
                f5 = baseDanmaku.isQuadraticEaseOut ? getQuadEaseOutProgress(j3, j4) : ((float) j3) / ((float) j4);
                f6 = baseDanmaku.deltaX;
                if (f6 != 0.0f) {
                    f3 = baseDanmaku.beginX + (f6 * f5);
                }
                f6 = baseDanmaku.deltaY;
                if (f6 != 0.0f) {
                    f4 = baseDanmaku.beginY + (f6 * f5);
                }
            }
        } else if (j3 > baseDanmaku.translationDuration) {
            f3 = baseDanmaku.endX;
            f4 = baseDanmaku.endY;
        }
        float[] fArr3 = baseDanmaku.currStateValues;
        fArr3[0] = f3;
        fArr3[1] = f4;
        fArr3[2] = f3 + baseDanmaku.paintWidth;
        fArr3[3] = f4 + baseDanmaku.paintHeight;
        setVisibility(isOutside() ^ true);
        return baseDanmaku.currStateValues;
    }

    public float getLeft() {
        return this.currStateValues[0];
    }

    public float getTop() {
        return this.currStateValues[1];
    }

    public float getRight() {
        return this.currStateValues[2];
    }

    public float getBottom() {
        return this.currStateValues[3];
    }

    public void setTranslationData(float f, float f2, float f3, float f4, long j, long j2) {
        this.beginX = f;
        this.beginY = f2;
        this.endX = f3;
        this.endY = f4;
        this.deltaX = f3 - f;
        this.deltaY = f4 - f2;
        this.translationDuration = j;
        this.translationStartDelay = j2;
    }

    public void setAlphaData(int i, int i2, long j) {
        this.beginAlpha = i;
        this.endAlpha = i2;
        this.deltaAlpha = i2 - i;
        this.alphaDuration = j;
        if (i != AlphaValue.MAX) {
            this.alpha = i;
        }
    }

    public void setLinePathData(float[][] fArr) {
        if (fArr != null) {
            int length = fArr.length;
            int i = 0;
            this.beginX = fArr[0][0];
            this.beginY = fArr[0][1];
            length--;
            this.endX = fArr[length][0];
            this.endY = fArr[length][1];
            if (fArr.length > 1) {
                LinePath[] linePathArr;
                LinePath linePath;
                this.linePaths = new LinePath[(fArr.length - 1)];
                length = 0;
                while (true) {
                    linePathArr = this.linePaths;
                    if (length >= linePathArr.length) {
                        break;
                    }
                    linePathArr[length] = new LinePath();
                    length++;
                    this.linePaths[length].setPoints(new Point(fArr[length][0], fArr[length][1]), new Point(fArr[length][0], fArr[length][1]));
                }
                float f = 0.0f;
                for (LinePath linePath2 : linePathArr) {
                    f += linePath2.getDistance();
                }
                fArr = null;
                LinePath[] linePathArr2 = this.linePaths;
                int length2 = linePathArr2.length;
                while (i < length2) {
                    long j;
                    linePath2 = linePathArr2[i];
                    linePath2.duration = (long) ((linePath2.getDistance() / f) * ((float) this.translationDuration));
                    if (fArr == null) {
                        j = 0;
                    } else {
                        j = fArr.endTime;
                    }
                    linePath2.beginTime = j;
                    linePath2.endTime = linePath2.beginTime + linePath2.duration;
                    i++;
                    fArr = linePath2;
                }
            }
        }
    }

    public void setScaleFactor(ScaleFactor scaleFactor) {
        this.mScaleFactor = scaleFactor;
        this.mScaleFactorChangedFlag = scaleFactor.flag;
    }
}
