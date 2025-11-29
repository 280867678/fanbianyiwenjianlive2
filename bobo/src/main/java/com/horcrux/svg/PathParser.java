package com.horcrux.svg;

import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;

class PathParser {
    static ArrayList<PathElement> elements;
    private static int i;
    private static int l;
    private static Path mPath;
    private static boolean mPenDown;
    private static float mPenDownX;
    private static float mPenDownY;
    private static float mPenX;
    private static float mPenY;
    private static float mPivotX;
    private static float mPivotY;
    static float mScale;
    private static String s;

    private static boolean is_cmd(char c) {
        switch (c) {
            case 'A':
            case 'C':
            case 'H':
            case 'L':
            case 'M':
            case 'Q':
            case 'S':
            case 'T':
            case 'V':
            case 'Z':
            case 'a':
            case 'c':
            case 'h':
            case 'l':
            case 'm':
            case 'q':
            case 's':
            case 't':
            case 'v':
            case 'z':
                return true;
            default:
                return false;
        }
    }

    private static boolean is_number_start(char c) {
        return (c >= '0' && c <= '9') || c == '.' || c == '-' || c == '+';
    }

    PathParser() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0118  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0139  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x013e  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x016a  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x017e  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x018a  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0196  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x01a0  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x01bc  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0092 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x002c A[SYNTHETIC] */
    static Path parse(String str) {
        elements = new ArrayList<>();
        mPath = new Path();
        l = str.length();
        s = str;
        i = 0;
        mPenX = 0.0f;
        mPenY = 0.0f;
        mPivotX = 0.0f;
        mPivotY = 0.0f;
        mPenDownX = 0.0f;
        mPenDownY = 0.0f;
        mPenDown = false;
        char c = ' ';
        while (i < l) {
            skip_spaces();
            if (i >= l) {
                return mPath;
            }
            boolean z = true;
            boolean z2 = c != ' ';
            char charAt = s.charAt(i);
            if (z2 || charAt == 'M' || charAt == 'm') {
                if (is_cmd(charAt)) {
                    i++;
                    c = charAt;
                } else if (!is_number_start(charAt) || !z2) {
                    throw new Error("UnexpectedData");
                } else if (c == 'Z' || c == 'z') {
                    throw new Error("UnexpectedData");
                } else if (c == 'M' || c == 'm') {
                    c = is_absolute(c) ? 'L' : 'l';
                    boolean is_absolute = is_absolute(c);
                    switch (c) {
                        case 'A':
                            arcTo(parse_list_number(), parse_list_number(), parse_list_number(), parse_flag(), parse_flag(), parse_list_number(), parse_list_number());
                            break;
                        case 'C':
                            curveTo(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                            break;
                        case 'H':
                            lineTo(parse_list_number(), mPenY);
                            break;
                        case 'L':
                            lineTo(parse_list_number(), parse_list_number());
                            break;
                        case 'M':
                            moveTo(parse_list_number(), parse_list_number());
                            break;
                        case 'Q':
                            quadraticBezierCurveTo(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                            break;
                        case 'S':
                            smoothCurveTo(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                            break;
                        case 'T':
                            smoothQuadraticBezierCurveTo(parse_list_number(), parse_list_number());
                            break;
                        case 'V':
                            lineTo(mPenX, parse_list_number());
                            break;
                        case 'Z':
                        case 'z':
                            close();
                            break;
                        case 'a':
                            arc(parse_list_number(), parse_list_number(), parse_list_number(), parse_flag(), parse_flag(), parse_list_number(), parse_list_number());
                            break;
                        case 'c':
                            curve(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                            break;
                        case 'h':
                            line(parse_list_number(), 0.0f);
                            break;
                        case 'l':
                            line(parse_list_number(), parse_list_number());
                            break;
                        case 'm':
                            move(parse_list_number(), parse_list_number());
                            break;
                        case 'q':
                            quadraticBezierCurve(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                            break;
                        case 's':
                            smoothCurve(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                            break;
                        case 't':
                            smoothQuadraticBezierCurve(parse_list_number(), parse_list_number());
                            break;
                        case 'v':
                            line(0.0f, parse_list_number());
                            break;
                        default:
                            throw new Error("UnexpectedData");
                    }
                    if (z) {
                        c = is_absolute ? 'M' : 'm';
                    }
                }
                z = false;
                boolean is_absolute2 = is_absolute(c);
                switch (c) {
                    case 'A':
                        break;
                    case 'C':
                        break;
                    case 'H':
                        break;
                    case 'L':
                        break;
                    case 'M':
                        break;
                    case 'Q':
                        break;
                    case 'S':
                        break;
                    case 'T':
                        break;
                    case 'V':
                        break;
                    case 'Z':
                    case 'z':
                        break;
                    case 'a':
                        break;
                    case 'c':
                        break;
                    case 'h':
                        break;
                    case 'l':
                        break;
                    case 'm':
                        break;
                    case 'q':
                        break;
                    case 's':
                        break;
                    case 't':
                        break;
                    case 'v':
                        break;
                }
                if (z) {
                }
            } else {
                throw new Error("UnexpectedData");
            }
        }
        return mPath;
    }

    private static void move(float f, float f2) {
        moveTo(f + mPenX, f2 + mPenY);
    }

    private static void moveTo(float f, float f2) {
        mPenX = f;
        mPivotX = f;
        mPenDownX = f;
        mPenY = f2;
        mPivotY = f2;
        mPenDownY = f2;
        Path path = mPath;
        float f3 = mScale;
        path.moveTo(f * f3, f3 * f2);
        elements.add(new PathElement(ElementType.kCGPathElementMoveToPoint, new Point[]{new Point((double) f, (double) f2)}));
    }

    private static void line(float f, float f2) {
        lineTo(f + mPenX, f2 + mPenY);
    }

    private static void lineTo(float f, float f2) {
        setPenDown();
        mPenX = f;
        mPivotX = f;
        mPenY = f2;
        mPivotY = f2;
        Path path = mPath;
        float f3 = mScale;
        path.lineTo(f * f3, f3 * f2);
        elements.add(new PathElement(ElementType.kCGPathElementAddLineToPoint, new Point[]{new Point((double) f, (double) f2)}));
    }

    private static void curve(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = mPenX;
        float f8 = mPenY;
        curveTo(f + f7, f2 + f8, f3 + f7, f4 + f8, f5 + f7, f6 + f8);
    }

    private static void curveTo(float f, float f2, float f3, float f4, float f5, float f6) {
        mPivotX = f3;
        mPivotY = f4;
        cubicTo(f, f2, f3, f4, f5, f6);
    }

    private static void cubicTo(float f, float f2, float f3, float f4, float f5, float f6) {
        setPenDown();
        mPenX = f5;
        mPenY = f6;
        Path path = mPath;
        float f7 = mScale;
        path.cubicTo(f * f7, f2 * f7, f3 * f7, f4 * f7, f5 * f7, f6 * f7);
        elements.add(new PathElement(ElementType.kCGPathElementAddCurveToPoint, new Point[]{new Point((double) f, (double) f2), new Point((double) f3, (double) f4), new Point((double) f5, (double) f6)}));
    }

    private static void smoothCurve(float f, float f2, float f3, float f4) {
        float f5 = mPenX;
        float f6 = mPenY;
        smoothCurveTo(f + f5, f2 + f6, f3 + f5, f4 + f6);
    }

    private static void smoothCurveTo(float f, float f2, float f3, float f4) {
        mPivotX = f;
        mPivotY = f2;
        cubicTo((mPenX * 2.0f) - mPivotX, (mPenY * 2.0f) - mPivotY, f, f2, f3, f4);
    }

    private static void quadraticBezierCurve(float f, float f2, float f3, float f4) {
        float f5 = mPenX;
        float f6 = mPenY;
        quadraticBezierCurveTo(f + f5, f2 + f6, f3 + f5, f4 + f6);
    }

    private static void quadraticBezierCurveTo(float f, float f2, float f3, float f4) {
        mPivotX = f;
        mPivotY = f2;
        float f5 = f * 2.0f;
        float f6 = f2 * 2.0f;
        float f7 = (mPenX + f5) / 3.0f;
        float f8 = (mPenY + f6) / 3.0f;
        cubicTo(f7, f8, (f3 + f5) / 3.0f, (f4 + f6) / 3.0f, f3, f4);
    }

    private static void smoothQuadraticBezierCurve(float f, float f2) {
        smoothQuadraticBezierCurveTo(f + mPenX, f2 + mPenY);
    }

    private static void smoothQuadraticBezierCurveTo(float f, float f2) {
        quadraticBezierCurveTo((mPenX * 2.0f) - mPivotX, (mPenY * 2.0f) - mPivotY, f, f2);
    }

    private static void arc(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        arcTo(f, f2, f3, z, z2, f4 + mPenX, f5 + mPenY);
    }

    private static void arcTo(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        float f6;
        float f7;
        float f8;
        float f9 = mPenX;
        float f10 = mPenY;
        float abs = Math.abs(f2 == 0.0f ? f == 0.0f ? f5 - f10 : f : f2);
        float abs2 = Math.abs(f == 0.0f ? f4 - f9 : f);
        if (abs2 == 0.0f || abs == 0.0f || (f4 == f9 && f5 == f10)) {
            lineTo(f4, f5);
            return;
        }
        float radians = (float) Math.toRadians((double) f3);
        double d = (double) radians;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        float f11 = f4 - f9;
        float f12 = f5 - f10;
        float f13 = ((cos * f11) / 2.0f) + ((sin * f12) / 2.0f);
        float f14 = -sin;
        float f15 = ((f14 * f11) / 2.0f) + ((cos * f12) / 2.0f);
        float f16 = abs2 * abs2;
        float f17 = f16 * abs * abs;
        float f18 = abs * abs * f13 * f13;
        float f19 = f16 * f15 * f15;
        float f20 = (f17 - f19) - f18;
        if (f20 < 0.0f) {
            f6 = f14;
            float sqrt = (float) Math.sqrt((double) (1.0f - (f20 / f17)));
            abs2 *= sqrt;
            abs *= sqrt;
            f7 = f12 / 2.0f;
            f8 = f11 / 2.0f;
        } else {
            f6 = f14;
            float sqrt2 = (float) Math.sqrt((double) (f20 / (f19 + f18)));
            if (z == z2) {
                sqrt2 = -sqrt2;
            }
            float f21 = (((-sqrt2) * f15) * abs2) / abs;
            float f22 = ((sqrt2 * f13) * abs) / abs2;
            f8 = ((cos * f21) - (sin * f22)) + (f11 / 2.0f);
            f7 = (f12 / 2.0f) + (f21 * sin) + (f22 * cos);
        }
        float f23 = cos / abs2;
        float f24 = sin / abs2;
        float f25 = f6 / abs;
        float f26 = cos / abs;
        float f27 = -f8;
        float f28 = -f7;
        float atan2 = (float) Math.atan2((double) ((f25 * f27) + (f26 * f28)), (double) ((f27 * f23) + (f28 * f24)));
        float f29 = f11 - f8;
        float f30 = f12 - f7;
        float atan22 = (float) Math.atan2((double) ((f25 * f29) + (f26 * f30)), (double) ((f23 * f29) + (f24 * f30)));
        float f31 = f8 + f9;
        float f32 = f7 + f10;
        float f33 = f11 + f9;
        float f34 = f12 + f10;
        setPenDown();
        mPivotX = f33;
        mPenX = f33;
        mPivotY = f34;
        mPenY = f34;
        if (abs2 == abs && radians == 0.0f) {
            float degrees = (float) Math.toDegrees((double) atan2);
            float abs3 = Math.abs((degrees - ((float) Math.toDegrees((double) atan22))) % 360.0f);
            if (!z ? abs3 > 180.0f : abs3 < 180.0f) {
                abs3 = 360.0f - abs3;
            }
            if (!z2) {
                abs3 = -abs3;
            }
            float f35 = mScale;
            mPath.arcTo(new RectF((f31 - abs2) * f35, (f32 - abs2) * f35, (f31 + abs2) * f35, (f32 + abs2) * f35), degrees, abs3);
            elements.add(new PathElement(ElementType.kCGPathElementAddCurveToPoint, new Point[]{new Point((double) f33, (double) f34)}));
            return;
        }
        arcToBezier(f31, f32, abs2, abs, atan2, atan22, z2, radians);
    }

    private static void close() {
        if (mPenDown) {
            mPenX = mPenDownX;
            mPenY = mPenDownY;
            mPenDown = false;
            mPath.close();
            elements.add(new PathElement(ElementType.kCGPathElementCloseSubpath, new Point[]{new Point((double) mPenX, (double) mPenY)}));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0072 A[LOOP:0: B:10:0x0070->B:11:0x0072, LOOP_END] */
    private static void arcToBezier(float f, float f2, float f3, float f4, float f5, float f6, boolean z, float f7) {
        int ceil;
        int i2;
        double d;
        double d2 = (double) f7;
        float cos = (float) Math.cos(d2);
        float sin = (float) Math.sin(d2);
        float f8 = cos * f3;
        float f9 = (-sin) * f4;
        float f10 = sin * f3;
        float f11 = cos * f4;
        float f12 = f6 - f5;
        if (f12 >= 0.0f || !z) {
            if (f12 > 0.0f && !z) {
                double d3 = (double) f12;
                Double.isNaN(d3);
                d = d3 - 6.283185307179586d;
            }
            double d4 = (double) f12;
            Double.isNaN(d4);
            ceil = (int) Math.ceil(Math.abs(round(d4 / 1.5707963267948966d)));
            float f13 = f12 / ((float) ceil);
            float tan = (float) (Math.tan((double) (f13 / 4.0f)) * 1.3333333333333333d);
            double d5 = (double) f5;
            float cos2 = (float) Math.cos(d5);
            float sin2 = (float) Math.sin(d5);
            float f14 = f5;
            i2 = 0;
            while (i2 < ceil) {
                float f15 = cos2 - (tan * sin2);
                float f16 = sin2 + (cos2 * tan);
                float f17 = f14 + f13;
                double d6 = (double) f17;
                float cos3 = (float) Math.cos(d6);
                float sin3 = (float) Math.sin(d6);
                float f18 = (tan * sin3) + cos3;
                float f19 = sin3 - (tan * cos3);
                float f20 = f + (f8 * f15) + (f9 * f16);
                float f21 = f2 + (f15 * f10) + (f16 * f11);
                float f22 = f + (f8 * f18) + (f9 * f19);
                float f23 = f2 + (f18 * f10) + (f19 * f11);
                float f24 = f + (f8 * cos3) + (f9 * sin3);
                float f25 = f2 + (f10 * cos3) + (f11 * sin3);
                Path path = mPath;
                float f26 = mScale;
                path.cubicTo(f20 * f26, f21 * f26, f22 * f26, f23 * f26, f24 * f26, f25 * f26);
                elements.add(new PathElement(ElementType.kCGPathElementAddCurveToPoint, new Point[]{new Point((double) f20, (double) f21), new Point((double) f22, (double) f23), new Point((double) f24, (double) f25)}));
                i2++;
                f11 = f11;
                f14 = f17;
                f13 = f13;
                f10 = f10;
                f8 = f8;
                f9 = f9;
                ceil = ceil;
                cos2 = cos3;
                sin2 = sin3;
            }
        }
        double d7 = (double) f12;
        Double.isNaN(d7);
        d = d7 + 6.283185307179586d;
        f12 = (float) d;
        double d42 = (double) f12;
        Double.isNaN(d42);
        ceil = (int) Math.ceil(Math.abs(round(d42 / 1.5707963267948966d)));
        float f132 = f12 / ((float) ceil);
        float tan2 = (float) (Math.tan((double) (f132 / 4.0f)) * 1.3333333333333333d);
        double d52 = (double) f5;
        float cos22 = (float) Math.cos(d52);
        float sin22 = (float) Math.sin(d52);
        float f142 = f5;
        i2 = 0;
        while (i2 < ceil) {
        }
    }

    private static void setPenDown() {
        if (!mPenDown) {
            mPenDownX = mPenX;
            mPenDownY = mPenY;
            mPenDown = true;
        }
    }

    private static double round(double d) {
        double pow = Math.pow(10.0d, 4.0d);
        double round = (double) Math.round(d * pow);
        Double.isNaN(round);
        return round / pow;
    }

    private static void skip_spaces() {
        while (true) {
            int i2 = i;
            if (i2 < l && Character.isWhitespace(s.charAt(i2))) {
                i++;
            } else {
                return;
            }
        }
    }

    private static boolean is_absolute(char c) {
        return Character.isUpperCase(c);
    }

    private static boolean parse_flag() {
        skip_spaces();
        char charAt = s.charAt(i);
        if (charAt == '0' || charAt == '1') {
            i++;
            int i2 = i;
            if (i2 < l && s.charAt(i2) == ',') {
                i++;
            }
            skip_spaces();
            if (charAt == '1') {
                return true;
            }
            return false;
        }
        throw new Error("UnexpectedData");
    }

    private static float parse_list_number() {
        if (i != l) {
            float parse_number = parse_number();
            skip_spaces();
            parse_list_separator();
            return parse_number;
        }
        throw new Error("UnexpectedEnd");
    }

    private static float parse_number() {
        char charAt;
        skip_spaces();
        int i2 = i;
        if (i2 != l) {
            char charAt2 = s.charAt(i2);
            if (charAt2 == '-' || charAt2 == '+') {
                i++;
                charAt2 = s.charAt(i);
            }
            if (charAt2 >= '0' && charAt2 <= '9') {
                skip_digits();
                int i3 = i;
                if (i3 < l) {
                    charAt2 = s.charAt(i3);
                }
            } else if (charAt2 != '.') {
                throw new Error("InvalidNumber");
            }
            if (charAt2 == '.') {
                i++;
                skip_digits();
                int i4 = i;
                if (i4 < l) {
                    charAt2 = s.charAt(i4);
                }
            }
            if (charAt2 == 'e' || charAt2 == 'E') {
                int i5 = i;
                if (!(i5 + 1 >= l || (charAt = s.charAt(i5 + 1)) == 'm' || charAt == 'x')) {
                    i++;
                    char charAt3 = s.charAt(i);
                    if (charAt3 == '+' || charAt3 == '-') {
                        i++;
                        skip_digits();
                    } else if (charAt3 < '0' || charAt3 > '9') {
                        throw new Error("InvalidNumber");
                    } else {
                        skip_digits();
                    }
                }
            }
            float parseFloat = Float.parseFloat(s.substring(i2, i));
            if (!Float.isInfinite(parseFloat) && !Float.isNaN(parseFloat)) {
                return parseFloat;
            }
            throw new Error("InvalidNumber");
        }
        throw new Error("InvalidNumber");
    }

    private static void parse_list_separator() {
        int i2 = i;
        if (i2 < l && s.charAt(i2) == ',') {
            i++;
        }
    }

    private static void skip_digits() {
        while (true) {
            int i2 = i;
            if (i2 < l && Character.isDigit(s.charAt(i2))) {
                i++;
            } else {
                return;
            }
        }
    }
}
