package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.graphics.Path;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

@TargetApi(14)
public class PathParser {
    static final String LOGTAG = "PathParser";

    private static class ExtractFloatResult {
        int mEndPosition;
        boolean mEndWithNegSign;

        private ExtractFloatResult() {
        }
    }

    public static class PathDataNode {
        private float[] mParams;
        private char mType;

        private PathDataNode(char c, float[] fArr) {
            this.mType = c;
            this.mParams = fArr;
        }

        private PathDataNode(PathDataNode pathDataNode) {
            this.mType = pathDataNode.mType;
            pathDataNode = pathDataNode.mParams;
            this.mParams = Arrays.copyOf(pathDataNode, pathDataNode.length);
        }

        public static void nodesToPath(PathDataNode[] pathDataNodeArr, Path path) {
            float[] fArr = new float[4];
            char c = 'm';
            for (int i = 0; i < pathDataNodeArr.length; i++) {
                addCommand(path, fArr, c, pathDataNodeArr[i].mType, pathDataNodeArr[i].mParams);
                c = pathDataNodeArr[i].mType;
            }
        }

        public void interpolatePathDataNode(PathDataNode pathDataNode, PathDataNode pathDataNode2, float f) {
            int i = 0;
            while (true) {
                float[] fArr = pathDataNode.mParams;
                if (i < fArr.length) {
                    this.mParams[i] = (fArr[i] * (1.0f - f)) + (pathDataNode2.mParams[i] * f);
                    i++;
                } else {
                    return;
                }
            }
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void addCommand(android.graphics.Path r19, float[] r20, char r21, char r22, float[] r23) {
            /*
            r10 = r19;
            r11 = r23;
            r12 = 0;
            r0 = r20[r12];
            r13 = 1;
            r1 = r20[r13];
            r14 = 2;
            r2 = r20[r14];
            r15 = 3;
            r3 = r20[r15];
            switch(r22) {
                case 65: goto L_0x0025;
                case 67: goto L_0x0021;
                case 72: goto L_0x001e;
                case 76: goto L_0x0013;
                case 77: goto L_0x0013;
                case 81: goto L_0x001a;
                case 83: goto L_0x001a;
                case 84: goto L_0x0013;
                case 86: goto L_0x001e;
                case 90: goto L_0x0016;
                case 97: goto L_0x0025;
                case 99: goto L_0x0021;
                case 104: goto L_0x001e;
                case 108: goto L_0x0013;
                case 109: goto L_0x0013;
                case 113: goto L_0x001a;
                case 115: goto L_0x001a;
                case 116: goto L_0x0013;
                case 118: goto L_0x001e;
                case 122: goto L_0x0016;
                default: goto L_0x0013;
            };
        L_0x0013:
            r16 = 2;
            goto L_0x0028;
        L_0x0016:
            r19.close();
            return;
        L_0x001a:
            r4 = 4;
            r16 = 4;
            goto L_0x0028;
        L_0x001e:
            r16 = 1;
            goto L_0x0028;
        L_0x0021:
            r4 = 6;
            r16 = 6;
            goto L_0x0028;
        L_0x0025:
            r4 = 7;
            r16 = 7;
        L_0x0028:
            r8 = r0;
            r7 = r1;
            r9 = 0;
            r0 = r21;
        L_0x002d:
            r1 = r11.length;
            if (r9 >= r1) goto L_0x02c5;
        L_0x0030:
            r1 = 81;
            r4 = 67;
            r5 = 116; // 0x74 float:1.63E-43 double:5.73E-322;
            r6 = 115; // 0x73 float:1.61E-43 double:5.7E-322;
            r15 = 113; // 0x71 float:1.58E-43 double:5.6E-322;
            r14 = 99;
            r17 = 1073741824; // 0x40000000 float:2.0 double:5.304989477E-315;
            r13 = 0;
            switch(r22) {
                case 65: goto L_0x027a;
                case 67: goto L_0x024f;
                case 72: goto L_0x0241;
                case 76: goto L_0x022e;
                case 77: goto L_0x021b;
                case 81: goto L_0x01fa;
                case 83: goto L_0x01c2;
                case 84: goto L_0x019a;
                case 86: goto L_0x0187;
                case 90: goto L_0x017b;
                case 97: goto L_0x012f;
                case 99: goto L_0x0100;
                case 104: goto L_0x00f5;
                case 108: goto L_0x00e3;
                case 109: goto L_0x00d2;
                case 113: goto L_0x00b3;
                case 115: goto L_0x007d;
                case 116: goto L_0x0053;
                case 118: goto L_0x0048;
                case 122: goto L_0x017b;
                default: goto L_0x0042;
            };
        L_0x0042:
            r12 = r7;
            r7 = r8;
            r18 = r9;
            goto L_0x02b9;
        L_0x0048:
            r0 = r9 + 0;
            r1 = r11[r0];
            r10.rLineTo(r13, r1);
            r0 = r11[r0];
            goto L_0x00f3;
        L_0x0053:
            if (r0 == r15) goto L_0x0060;
        L_0x0055:
            if (r0 == r5) goto L_0x0060;
        L_0x0057:
            if (r0 == r1) goto L_0x0060;
        L_0x0059:
            r1 = 84;
            if (r0 != r1) goto L_0x005e;
        L_0x005d:
            goto L_0x0060;
        L_0x005e:
            r0 = 0;
            goto L_0x0064;
        L_0x0060:
            r13 = r8 - r2;
            r0 = r7 - r3;
        L_0x0064:
            r1 = r9 + 0;
            r2 = r11[r1];
            r3 = r9 + 1;
            r4 = r11[r3];
            r10.rQuadTo(r13, r0, r2, r4);
            r13 = r13 + r8;
            r0 = r0 + r7;
            r1 = r11[r1];
            r8 = r8 + r1;
            r1 = r11[r3];
            r7 = r7 + r1;
            r3 = r0;
            r18 = r9;
            r2 = r13;
            goto L_0x02bb;
        L_0x007d:
            if (r0 == r14) goto L_0x008b;
        L_0x007f:
            if (r0 == r6) goto L_0x008b;
        L_0x0081:
            if (r0 == r4) goto L_0x008b;
        L_0x0083:
            r1 = 83;
            if (r0 != r1) goto L_0x0088;
        L_0x0087:
            goto L_0x008b;
        L_0x0088:
            r1 = 0;
            r2 = 0;
            goto L_0x0091;
        L_0x008b:
            r0 = r8 - r2;
            r1 = r7 - r3;
            r2 = r1;
            r1 = r0;
        L_0x0091:
            r13 = r9 + 0;
            r3 = r11[r13];
            r14 = r9 + 1;
            r4 = r11[r14];
            r15 = r9 + 2;
            r5 = r11[r15];
            r17 = r9 + 3;
            r6 = r11[r17];
            r0 = r19;
            r0.rCubicTo(r1, r2, r3, r4, r5, r6);
            r0 = r11[r13];
            r0 = r0 + r8;
            r1 = r11[r14];
            r1 = r1 + r7;
            r2 = r11[r15];
            r8 = r8 + r2;
            r2 = r11[r17];
            goto L_0x0128;
        L_0x00b3:
            r0 = r9 + 0;
            r1 = r11[r0];
            r2 = r9 + 1;
            r3 = r11[r2];
            r4 = r9 + 2;
            r5 = r11[r4];
            r6 = r9 + 3;
            r13 = r11[r6];
            r10.rQuadTo(r1, r3, r5, r13);
            r0 = r11[r0];
            r0 = r0 + r8;
            r1 = r11[r2];
            r1 = r1 + r7;
            r2 = r11[r4];
            r8 = r8 + r2;
            r2 = r11[r6];
            goto L_0x0128;
        L_0x00d2:
            r0 = r9 + 0;
            r1 = r11[r0];
            r4 = r9 + 1;
            r5 = r11[r4];
            r10.rMoveTo(r1, r5);
            r0 = r11[r0];
            r8 = r8 + r0;
            r0 = r11[r4];
            goto L_0x00f3;
        L_0x00e3:
            r0 = r9 + 0;
            r1 = r11[r0];
            r4 = r9 + 1;
            r5 = r11[r4];
            r10.rLineTo(r1, r5);
            r0 = r11[r0];
            r8 = r8 + r0;
            r0 = r11[r4];
        L_0x00f3:
            r7 = r7 + r0;
            goto L_0x012b;
        L_0x00f5:
            r0 = r9 + 0;
            r1 = r11[r0];
            r10.rLineTo(r1, r13);
            r0 = r11[r0];
            r8 = r8 + r0;
            goto L_0x012b;
        L_0x0100:
            r0 = r9 + 0;
            r1 = r11[r0];
            r0 = r9 + 1;
            r2 = r11[r0];
            r13 = r9 + 2;
            r3 = r11[r13];
            r14 = r9 + 3;
            r4 = r11[r14];
            r15 = r9 + 4;
            r5 = r11[r15];
            r17 = r9 + 5;
            r6 = r11[r17];
            r0 = r19;
            r0.rCubicTo(r1, r2, r3, r4, r5, r6);
            r0 = r11[r13];
            r0 = r0 + r8;
            r1 = r11[r14];
            r1 = r1 + r7;
            r2 = r11[r15];
            r8 = r8 + r2;
            r2 = r11[r17];
        L_0x0128:
            r7 = r7 + r2;
            r2 = r0;
            r3 = r1;
        L_0x012b:
            r18 = r9;
            goto L_0x02bb;
        L_0x012f:
            r14 = r9 + 5;
            r0 = r11[r14];
            r3 = r0 + r8;
            r15 = r9 + 6;
            r0 = r11[r15];
            r4 = r0 + r7;
            r0 = r9 + 0;
            r5 = r11[r0];
            r0 = r9 + 1;
            r6 = r11[r0];
            r0 = r9 + 2;
            r17 = r11[r0];
            r0 = r9 + 3;
            r0 = r11[r0];
            r0 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1));
            if (r0 == 0) goto L_0x0152;
        L_0x014f:
            r18 = 1;
            goto L_0x0154;
        L_0x0152:
            r18 = 0;
        L_0x0154:
            r0 = r9 + 4;
            r0 = r11[r0];
            r0 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1));
            if (r0 == 0) goto L_0x015e;
        L_0x015c:
            r13 = 1;
            goto L_0x015f;
        L_0x015e:
            r13 = 0;
        L_0x015f:
            r0 = r19;
            r1 = r8;
            r2 = r7;
            r12 = r7;
            r7 = r17;
            r10 = r8;
            r8 = r18;
            r18 = r9;
            r9 = r13;
            drawArc(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
            r0 = r11[r14];
            r8 = r10 + r0;
            r0 = r11[r15];
            r7 = r12 + r0;
            r10 = r19;
            goto L_0x02b6;
        L_0x017b:
            r12 = r7;
            r10 = r8;
            r18 = r9;
            r19.close();
            r7 = r10;
            r10 = r19;
            goto L_0x02b9;
        L_0x0187:
            r10 = r8;
            r18 = r9;
            r9 = r18 + 0;
            r0 = r11[r9];
            r7 = r10;
            r10 = r19;
            r10.lineTo(r7, r0);
            r0 = r11[r9];
            r8 = r7;
        L_0x0197:
            r7 = r0;
            goto L_0x02bb;
        L_0x019a:
            r12 = r7;
            r7 = r8;
            r18 = r9;
            if (r0 == r15) goto L_0x01a8;
        L_0x01a0:
            if (r0 == r5) goto L_0x01a8;
        L_0x01a2:
            if (r0 == r1) goto L_0x01a8;
        L_0x01a4:
            r1 = 84;
            if (r0 != r1) goto L_0x01b0;
        L_0x01a8:
            r8 = r7 * r17;
            r8 = r8 - r2;
            r7 = r12 * r17;
            r7 = r7 - r3;
            r12 = r7;
            r7 = r8;
        L_0x01b0:
            r9 = r18 + 0;
            r0 = r11[r9];
            r1 = r18 + 1;
            r2 = r11[r1];
            r10.quadTo(r7, r12, r0, r2);
            r8 = r11[r9];
            r0 = r11[r1];
            r2 = r7;
            r3 = r12;
            goto L_0x0197;
        L_0x01c2:
            r12 = r7;
            r7 = r8;
            r18 = r9;
            if (r0 == r14) goto L_0x01d4;
        L_0x01c8:
            if (r0 == r6) goto L_0x01d4;
        L_0x01ca:
            if (r0 == r4) goto L_0x01d4;
        L_0x01cc:
            r1 = 83;
            if (r0 != r1) goto L_0x01d1;
        L_0x01d0:
            goto L_0x01d4;
        L_0x01d1:
            r1 = r7;
            r2 = r12;
            goto L_0x01dc;
        L_0x01d4:
            r8 = r7 * r17;
            r8 = r8 - r2;
            r7 = r12 * r17;
            r7 = r7 - r3;
            r2 = r7;
            r1 = r8;
        L_0x01dc:
            r9 = r18 + 0;
            r3 = r11[r9];
            r7 = r18 + 1;
            r4 = r11[r7];
            r8 = r18 + 2;
            r5 = r11[r8];
            r12 = r18 + 3;
            r6 = r11[r12];
            r0 = r19;
            r0.cubicTo(r1, r2, r3, r4, r5, r6);
            r0 = r11[r9];
            r1 = r11[r7];
            r8 = r11[r8];
            r7 = r11[r12];
            goto L_0x0217;
        L_0x01fa:
            r18 = r9;
            r9 = r18 + 0;
            r0 = r11[r9];
            r1 = r18 + 1;
            r2 = r11[r1];
            r3 = r18 + 2;
            r4 = r11[r3];
            r5 = r18 + 3;
            r6 = r11[r5];
            r10.quadTo(r0, r2, r4, r6);
            r0 = r11[r9];
            r1 = r11[r1];
            r8 = r11[r3];
            r7 = r11[r5];
        L_0x0217:
            r2 = r0;
            r3 = r1;
            goto L_0x02bb;
        L_0x021b:
            r18 = r9;
            r9 = r18 + 0;
            r0 = r11[r9];
            r1 = r18 + 1;
            r4 = r11[r1];
            r10.moveTo(r0, r4);
            r8 = r11[r9];
            r7 = r11[r1];
            goto L_0x02bb;
        L_0x022e:
            r18 = r9;
            r9 = r18 + 0;
            r0 = r11[r9];
            r1 = r18 + 1;
            r4 = r11[r1];
            r10.lineTo(r0, r4);
            r8 = r11[r9];
            r7 = r11[r1];
            goto L_0x02bb;
        L_0x0241:
            r12 = r7;
            r18 = r9;
            r9 = r18 + 0;
            r0 = r11[r9];
            r10.lineTo(r0, r12);
            r8 = r11[r9];
            goto L_0x02bb;
        L_0x024f:
            r18 = r9;
            r9 = r18 + 0;
            r1 = r11[r9];
            r9 = r18 + 1;
            r2 = r11[r9];
            r9 = r18 + 2;
            r3 = r11[r9];
            r7 = r18 + 3;
            r4 = r11[r7];
            r8 = r18 + 4;
            r5 = r11[r8];
            r12 = r18 + 5;
            r6 = r11[r12];
            r0 = r19;
            r0.cubicTo(r1, r2, r3, r4, r5, r6);
            r8 = r11[r8];
            r0 = r11[r12];
            r1 = r11[r9];
            r2 = r11[r7];
            r7 = r0;
            r3 = r2;
            r2 = r1;
            goto L_0x02bb;
        L_0x027a:
            r12 = r7;
            r7 = r8;
            r18 = r9;
            r14 = r18 + 5;
            r3 = r11[r14];
            r15 = r18 + 6;
            r4 = r11[r15];
            r9 = r18 + 0;
            r5 = r11[r9];
            r9 = r18 + 1;
            r6 = r11[r9];
            r9 = r18 + 2;
            r8 = r11[r9];
            r9 = r18 + 3;
            r0 = r11[r9];
            r0 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1));
            if (r0 == 0) goto L_0x029c;
        L_0x029a:
            r9 = 1;
            goto L_0x029d;
        L_0x029c:
            r9 = 0;
        L_0x029d:
            r0 = r18 + 4;
            r0 = r11[r0];
            r0 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1));
            if (r0 == 0) goto L_0x02a7;
        L_0x02a5:
            r13 = 1;
            goto L_0x02a8;
        L_0x02a7:
            r13 = 0;
        L_0x02a8:
            r0 = r19;
            r1 = r7;
            r2 = r12;
            r7 = r8;
            r8 = r9;
            r9 = r13;
            drawArc(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
            r8 = r11[r14];
            r7 = r11[r15];
        L_0x02b6:
            r3 = r7;
            r2 = r8;
            goto L_0x02bb;
        L_0x02b9:
            r8 = r7;
            r7 = r12;
        L_0x02bb:
            r9 = r18 + r16;
            r0 = r22;
            r12 = 0;
            r13 = 1;
            r14 = 2;
            r15 = 3;
            goto L_0x002d;
        L_0x02c5:
            r12 = r7;
            r7 = r8;
            r0 = 0;
            r20[r0] = r7;
            r0 = 1;
            r20[r0] = r12;
            r0 = 2;
            r20[r0] = r2;
            r0 = 3;
            r20[r0] = r3;
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.PathParser.PathDataNode.addCommand(android.graphics.Path, float[], char, char, float[]):void");
        }

        private static void drawArc(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, boolean z2) {
            float f8 = f;
            float f9 = f3;
            float f10 = f5;
            float f11 = f6;
            boolean z3 = z2;
            double toRadians = Math.toRadians((double) f7);
            double cos = Math.cos(toRadians);
            double sin = Math.sin(toRadians);
            double d = (double) f8;
            Double.isNaN(d);
            double d2 = d * cos;
            double d3 = d;
            d = (double) f2;
            Double.isNaN(d);
            d2 += d * sin;
            double d4 = (double) f10;
            Double.isNaN(d4);
            d2 /= d4;
            double d5 = (double) (-f8);
            Double.isNaN(d5);
            d5 *= sin;
            Double.isNaN(d);
            d5 += d * cos;
            double d6 = d;
            d = (double) f11;
            Double.isNaN(d);
            d5 /= d;
            double d7 = (double) f9;
            Double.isNaN(d7);
            d7 *= cos;
            double d8 = d5;
            d5 = (double) f4;
            Double.isNaN(d5);
            d7 += d5 * sin;
            Double.isNaN(d4);
            d7 /= d4;
            double d9 = d4;
            d4 = (double) (-f9);
            Double.isNaN(d4);
            d4 *= sin;
            Double.isNaN(d5);
            d4 += d5 * cos;
            Double.isNaN(d);
            d4 /= d;
            d5 = d2 - d7;
            double d10 = d8 - d4;
            double d11 = (d2 + d7) / 2.0d;
            double d12 = (d8 + d4) / 2.0d;
            double d13 = sin;
            sin = (d5 * d5) + (d10 * d10);
            if (sin == 0.0d) {
                Log.w(PathParser.LOGTAG, " Points are coincident");
                return;
            }
            double d14 = (1.0d / sin) - 0.25d;
            if (d14 < 0.0d) {
                String str = PathParser.LOGTAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Points are too far apart ");
                stringBuilder.append(sin);
                Log.w(str, stringBuilder.toString());
                f8 = (float) (Math.sqrt(sin) / 1.99999d);
                drawArc(path, f, f2, f3, f4, f10 * f8, f6 * f8, f7, z, z2);
                return;
            }
            sin = Math.sqrt(d14);
            d5 *= sin;
            sin *= d10;
            boolean z4 = z2;
            if (z == z4) {
                d11 -= sin;
                d12 += d5;
            } else {
                d11 += sin;
                d12 -= d5;
            }
            d8 = Math.atan2(d8 - d12, d2 - d11);
            double atan2 = Math.atan2(d4 - d12, d7 - d11) - d8;
            if (z4 != (atan2 >= 0.0d)) {
                atan2 = atan2 > 0.0d ? atan2 - 6.283185307179586d : atan2 + 6.283185307179586d;
            }
            Double.isNaN(d9);
            d11 *= d9;
            Double.isNaN(d);
            d12 *= d;
            arcToBezier(path, (d11 * cos) - (d12 * d13), (d11 * d13) + (d12 * cos), d9, d, d3, d6, toRadians, d8, atan2);
        }

        private static void arcToBezier(Path path, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
            double d10 = d3;
            int abs = Math.abs((int) Math.ceil((d9 * 4.0d) / 3.141592653589793d));
            double cos = Math.cos(d7);
            double sin = Math.sin(d7);
            double cos2 = Math.cos(d8);
            double sin2 = Math.sin(d8);
            double d11 = -d10;
            double d12 = d11 * cos;
            double d13 = d4 * sin;
            double d14 = (d12 * sin2) - (d13 * cos2);
            d11 *= sin;
            double d15 = d4 * cos;
            sin2 = (sin2 * d11) + (cos2 * d15);
            cos2 = (double) abs;
            Double.isNaN(cos2);
            cos2 = d9 / cos2;
            double d16 = d5;
            double d17 = d6;
            double d18 = sin2;
            double d19 = d14;
            int i = 0;
            d14 = d8;
            while (i < abs) {
                double d20 = d14 + cos2;
                double sin3 = Math.sin(d20);
                double cos3 = Math.cos(d20);
                double d21 = (d + ((d10 * cos) * cos3)) - (d13 * sin3);
                d10 = (d2 + ((d10 * sin) * cos3)) + (d15 * sin3);
                double d22 = (d12 * sin3) - (d13 * cos3);
                sin3 = (sin3 * d11) + (cos3 * d15);
                d14 = d20 - d14;
                cos3 = Math.tan(d14 / 2.0d);
                d14 = (Math.sin(d14) * (Math.sqrt(((cos3 * 3.0d) * cos3) + 4.0d) - 1.0d)) / 3.0d;
                int i2 = abs;
                double d23 = cos;
                double d24 = d16 + (d19 * d14);
                d7 = sin;
                d4 = cos2;
                d5 = i2;
                d16 = d11;
                path.cubicTo((float) d24, (float) (d17 + (d18 * d14)), (float) (d21 - (d14 * d22)), (float) (d10 - (d14 * sin3)), (float) d21, (float) d10);
                i++;
                cos2 = d4;
                abs = d5;
                sin = d7;
                d17 = d10;
                d11 = d16;
                d14 = d20;
                d18 = sin3;
                d19 = d22;
                cos = d23;
                d10 = d3;
                d16 = d21;
                d21 = 4.0d;
            }
        }
    }

    public static Path createPathFromPathData(String str) {
        Path path = new Path();
        str = createNodesFromPathData(str);
        if (str == null) {
            return null;
        }
        PathDataNode.nodesToPath(str, path);
        return path;
    }

    public static PathDataNode[] createNodesFromPathData(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 1;
        int i2 = 0;
        while (i < str.length()) {
            i = nextStart(str, i);
            String trim = str.substring(i2, i).trim();
            if (trim.length() > 0) {
                addNode(arrayList, trim.charAt(0), getFloats(trim));
            }
            i2 = i;
            i++;
        }
        if (i - i2 == 1 && i2 < str.length()) {
            addNode(arrayList, str.charAt(i2), new float[0]);
        }
        return (PathDataNode[]) arrayList.toArray(new PathDataNode[arrayList.size()]);
    }

    public static PathDataNode[] deepCopyNodes(PathDataNode[] pathDataNodeArr) {
        if (pathDataNodeArr == null) {
            return null;
        }
        PathDataNode[] pathDataNodeArr2 = new PathDataNode[pathDataNodeArr.length];
        for (int i = 0; i < pathDataNodeArr.length; i++) {
            pathDataNodeArr2[i] = new PathDataNode(pathDataNodeArr[i]);
        }
        return pathDataNodeArr2;
    }

    public static boolean canMorph(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2) {
        if (pathDataNodeArr != null) {
            if (pathDataNodeArr2 != null) {
                if (pathDataNodeArr.length != pathDataNodeArr2.length) {
                    return false;
                }
                int i = 0;
                while (i < pathDataNodeArr.length) {
                    if (pathDataNodeArr[i].mType == pathDataNodeArr2[i].mType) {
                        if (pathDataNodeArr[i].mParams.length == pathDataNodeArr2[i].mParams.length) {
                            i++;
                        }
                    }
                    return false;
                }
                return 1;
            }
        }
        return false;
    }

    public static void updateNodes(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2) {
        for (int i = 0; i < pathDataNodeArr2.length; i++) {
            pathDataNodeArr[i].mType = pathDataNodeArr2[i].mType;
            for (int i2 = 0; i2 < pathDataNodeArr2[i].mParams.length; i2++) {
                pathDataNodeArr[i].mParams[i2] = pathDataNodeArr2[i].mParams[i2];
            }
        }
    }

    private static int nextStart(String str, int i) {
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if ((charAt - 65) * (charAt - 90) <= 0) {
                break;
            } else if ((charAt - 97) * (charAt - 122) <= 0) {
                break;
            } else {
                i++;
            }
        }
        return i;
    }

    private static void addNode(ArrayList<PathDataNode> arrayList, char c, float[] fArr) {
        arrayList.add(new PathDataNode(c, fArr));
    }

    private static float[] getFloats(String str) {
        int i = 0;
        int i2 = 1;
        if (((str.charAt(0) == 'z' ? 1 : 0) | (str.charAt(0) == Matrix.MATRIX_TYPE_ZERO ? 1 : 0)) != 0) {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            ExtractFloatResult extractFloatResult = new ExtractFloatResult();
            int length = str.length();
            while (i2 < length) {
                extract(str, i2, extractFloatResult);
                int i3 = extractFloatResult.mEndPosition;
                if (i2 < i3) {
                    int i4 = i + 1;
                    fArr[i] = Float.parseFloat(str.substring(i2, i3));
                    i = i4;
                }
                i2 = extractFloatResult.mEndWithNegSign ? i3 : i3 + 1;
            }
            return Arrays.copyOf(fArr, i);
        } catch (NumberFormatException e) {
            String str2 = LOGTAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("error in parsing \"");
            stringBuilder.append(str);
            stringBuilder.append("\"");
            Log.e(str2, stringBuilder.toString());
            throw e;
        }
    }

    private static void extract(String str, int i, ExtractFloatResult extractFloatResult) {
        extractFloatResult.mEndWithNegSign = false;
        int i2 = i;
        Object obj = null;
        while (i2 < str.length()) {
            char charAt = str.charAt(i2);
            if (!(charAt == ' ' || charAt == ',')) {
                if (charAt == '-') {
                    if (i2 != i) {
                        extractFloatResult.mEndWithNegSign = true;
                    }
                }
                if (obj != null) {
                    break;
                }
                i2++;
            }
            obj = 1;
            if (obj != null) {
                break;
            }
            i2++;
        }
        extractFloatResult.mEndPosition = i2;
    }
}
