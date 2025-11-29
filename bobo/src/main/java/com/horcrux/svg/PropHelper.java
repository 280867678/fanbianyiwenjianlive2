package com.horcrux.svg;

import com.facebook.react.bridge.ReadableArray;
import com.horcrux.svg.SVGLength;
import com.navigationhybrid.navigator.Navigator;

/* access modifiers changed from: package-private */
public class PropHelper {
    private static final int inputMatrixDataSize = 6;

    PropHelper() {
    }

    static int toMatrixData(ReadableArray readableArray, float[] fArr, float f) {
        int size = readableArray.size();
        if (size != 6) {
            return size;
        }
        fArr[0] = (float) readableArray.getDouble(0);
        fArr[1] = (float) readableArray.getDouble(2);
        fArr[2] = ((float) readableArray.getDouble(4)) * f;
        fArr[3] = (float) readableArray.getDouble(1);
        fArr[4] = (float) readableArray.getDouble(3);
        fArr[5] = ((float) readableArray.getDouble(5)) * f;
        return 6;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00a8 A[PHI: r8 
      PHI: (r8v3 int) = (r8v1 int), (r8v4 int) binds: [B:46:0x00a4, B:47:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00bf  */
    static double fromRelative(String str, double d, double d2, double d3) {
        double doubleValue;
        char c;
        String trim = str.trim();
        int length = trim.length();
        int i = length - 1;
        if (length == 0 || trim.equals(Navigator.MODE_NORMAL)) {
            return 0.0d;
        }
        if (trim.codePointAt(i) == 37) {
            return (Double.valueOf(trim.substring(0, i)).doubleValue() / 100.0d) * d;
        }
        int i2 = length - 2;
        if (i2 > 0) {
            String substring = trim.substring(i2);
            int hashCode = substring.hashCode();
            if (hashCode != 3178) {
                if (hashCode != 3240) {
                    if (hashCode != 3365) {
                        if (hashCode != 3488) {
                            if (hashCode != 3571) {
                                if (hashCode != 3588) {
                                    if (hashCode == 3592 && substring.equals("px")) {
                                        c = 0;
                                        switch (c) {
                                            case 0:
                                                d3 = 1.0d;
                                                break;
                                            case 1:
                                                break;
                                            case 2:
                                                d3 = 1.25d;
                                                break;
                                            case 3:
                                                d3 = 15.0d;
                                                break;
                                            case 4:
                                                d3 = 3.543307d;
                                                break;
                                            case 5:
                                                d3 = 35.43307d;
                                                break;
                                            case 6:
                                                d3 = 90.0d;
                                                break;
                                            default:
                                                i2 = length;
                                                d3 = 1.0d;
                                                break;
                                        }
                                        doubleValue = Double.valueOf(trim.substring(0, i2)).doubleValue() * d3;
                                    }
                                } else if (substring.equals("pt")) {
                                    c = 2;
                                    switch (c) {
                                    }
                                    doubleValue = Double.valueOf(trim.substring(0, i2)).doubleValue() * d3;
                                }
                            } else if (substring.equals("pc")) {
                                c = 3;
                                switch (c) {
                                }
                                doubleValue = Double.valueOf(trim.substring(0, i2)).doubleValue() * d3;
                            }
                        } else if (substring.equals("mm")) {
                            c = 4;
                            switch (c) {
                            }
                            doubleValue = Double.valueOf(trim.substring(0, i2)).doubleValue() * d3;
                        }
                    } else if (substring.equals("in")) {
                        c = 6;
                        switch (c) {
                        }
                        doubleValue = Double.valueOf(trim.substring(0, i2)).doubleValue() * d3;
                    }
                } else if (substring.equals("em")) {
                    c = 1;
                    switch (c) {
                    }
                    doubleValue = Double.valueOf(trim.substring(0, i2)).doubleValue() * d3;
                }
            } else if (substring.equals("cm")) {
                c = 5;
                switch (c) {
                }
                doubleValue = Double.valueOf(trim.substring(0, i2)).doubleValue() * d3;
            }
            c = 65535;
            switch (c) {
            }
            doubleValue = Double.valueOf(trim.substring(0, i2)).doubleValue() * d3;
        } else {
            doubleValue = Double.valueOf(trim).doubleValue();
        }
        return doubleValue * d2;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    static double fromRelative(SVGLength sVGLength, double d, double d2, double d3, double d4) {
        double d5;
        if (sVGLength == null) {
            return d2;
        }
        SVGLength.UnitType unitType = sVGLength.unit;
        double d6 = sVGLength.value;
        switch (unitType) {
            case NUMBER:
            case PX:
                d4 = 1.0d;
                d6 *= d4;
                d5 = d6 * d3;
                break;
            case PERCENTAGE:
                d5 = (d6 / 100.0d) * d;
                break;
            case EMS:
                d6 *= d4;
                d5 = d6 * d3;
                break;
            case EXS:
                d4 /= 2.0d;
                d6 *= d4;
                d5 = d6 * d3;
                break;
            case CM:
                d4 = 35.43307d;
                d6 *= d4;
                d5 = d6 * d3;
                break;
            case MM:
                d4 = 3.543307d;
                d6 *= d4;
                d5 = d6 * d3;
                break;
            case IN:
                d4 = 90.0d;
                d6 *= d4;
                d5 = d6 * d3;
                break;
            case PT:
                d4 = 1.25d;
                d6 *= d4;
                d5 = d6 * d3;
                break;
            case PC:
                d4 = 15.0d;
                d6 *= d4;
                d5 = d6 * d3;
                break;
            default:
                d5 = d6 * d3;
                break;
        }
        return d5 + d2;
    }
}
