package com.horcrux.svg;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.view.View;
import com.horcrux.svg.TextProperties;
import java.util.ArrayList;

class TextLayoutAlgorithm {
    TextLayoutAlgorithm() {
    }

    /* access modifiers changed from: package-private */
    public class CharacterInformation {
        boolean addressable = true;
        double advance;
        boolean anchoredChunk = false;
        char character;
        TextView element;
        boolean firstCharacterInResolvedDescendant = false;
        boolean hidden = false;
        int index;
        boolean middle = false;
        boolean resolved = false;
        double rotate = 0.0d;
        boolean rotateSpecified = false;
        double x = 0.0d;
        boolean xSpecified = false;
        double y = 0.0d;
        boolean ySpecified = false;

        CharacterInformation(int i, char c) {
            this.index = i;
            this.character = c;
        }
    }

    class LayoutInput {
        boolean horizontal;
        TextView text;

        LayoutInput() {
        }
    }

    private void getSubTreeTypographicCharacterPositions(ArrayList<TextPathView> arrayList, ArrayList<TextView> arrayList2, StringBuilder sb, View view, TextPathView textPathView) {
        int i = 0;
        if (view instanceof TSpanView) {
            TSpanView tSpanView = (TSpanView) view;
            String str = tSpanView.mContent;
            if (str == null) {
                while (i < tSpanView.getChildCount()) {
                    getSubTreeTypographicCharacterPositions(arrayList, arrayList2, sb, tSpanView.getChildAt(i), textPathView);
                    i++;
                }
                return;
            }
            while (i < str.length()) {
                arrayList2.add(tSpanView);
                arrayList.add(textPathView);
                i++;
            }
            sb.append(str);
            return;
        }
        if (view instanceof TextPathView) {
            textPathView = (TextPathView) view;
        }
        while (i < textPathView.getChildCount()) {
            getSubTreeTypographicCharacterPositions(arrayList, arrayList2, sb, textPathView.getChildAt(i), textPathView);
            i++;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v2, resolved type: com.horcrux.svg.TextPathView */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.graphics.Canvas, android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x02c6, code lost:
        if (r9 > (r13 / 2.0d)) goto L_0x02c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x01a0, code lost:
        if (r18 == Double.POSITIVE_INFINITY) goto L_0x01a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x01a7, code lost:
        if (r4 == (r10 - 1)) goto L_0x01a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x01a9, code lost:
        r12 = com.horcrux.svg.TextProperties.TextAnchor.start;
        r13 = com.horcrux.svg.TextProperties.Direction.ltr;
        r14 = r10 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x01af, code lost:
        if (r4 != r14) goto L_0x01b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x01b1, code lost:
        r16 = r0;
        r18 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x01b5, code lost:
        r2 = r11[r8].x;
        r12 = com.horcrux.svg.TextLayoutAlgorithm.AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[r12.ordinal()];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x01c2, code lost:
        if (r12 == 1) goto L_0x01d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x01c5, code lost:
        if (r12 == 2) goto L_0x01d0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x01c8, code lost:
        if (r12 == 3) goto L_0x01cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x01cd, code lost:
        if (r13 != com.horcrux.svg.TextProperties.Direction.ltr) goto L_0x01dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01d0, code lost:
        r12 = com.horcrux.svg.TextProperties.Direction.ltr;
        r2 = r2 - ((r18 + r16) / 2.0d);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01da, code lost:
        if (r13 != com.horcrux.svg.TextProperties.Direction.ltr) goto L_0x01df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01dc, code lost:
        r2 = r2 - r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01df, code lost:
        r2 = r2 - r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01e1, code lost:
        if (r4 != r14) goto L_0x01e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01e3, code lost:
        r12 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01e5, code lost:
        r12 = r4 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01e7, code lost:
        if (r8 > r12) goto L_0x01f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x01e9, code lost:
        r11[r8].x += r2;
        r8 = r8 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01f3, code lost:
        r8 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01f4, code lost:
        r20 = r16;
        r16 = r0;
     */
    /* JADX WARNING: Unknown variable types count: 1 */
    public CharacterInformation[] layoutText(LayoutInput layoutInput) {
        int i;
        int i2;
        ArrayList<TextPathView> arrayList;
        PathMeasure pathMeasure;
        Object obj;
        Path path;
        double d;
        TextView textView = layoutInput.text;
        StringBuilder sb = new StringBuilder();
        ArrayList<TextView> arrayList2 = new ArrayList<>();
        ArrayList<TextPathView> arrayList3 = new ArrayList<>();
        getSubTreeTypographicCharacterPositions(arrayList3, arrayList2, sb, textView, null);
        char[] charArray = sb.toString().toCharArray();
        int length = charArray.length;
        final CharacterInformation[] characterInformationArr = new CharacterInformation[length];
        for (int i3 = 0; i3 < length; i3++) {
            characterInformationArr[i3] = new CharacterInformation(i3, charArray[i3]);
        }
        if (length == 0) {
            return characterInformationArr;
        }
        PointF[] pointFArr = new PointF[length];
        for (int i4 = 0; i4 < length; i4++) {
            pointFArr[i4] = new PointF(0.0f, 0.0f);
        }
        int i5 = 0;
        while (true) {
            boolean z = true;
            if (i5 >= length) {
                break;
            }
            characterInformationArr[i5].addressable = true;
            characterInformationArr[i5].middle = false;
            CharacterInformation characterInformation = characterInformationArr[i5];
            if (i5 != 0) {
                z = false;
            }
            characterInformation.anchoredChunk = z;
            if (characterInformationArr[i5].addressable && !characterInformationArr[i5].middle) {
                pointFArr[i5].set(0.0f, 0.0f);
            } else if (i5 > 0) {
                pointFArr[i5].set(pointFArr[i5 - 1]);
            }
            i5++;
        }
        String[] strArr = new String[length];
        String[] strArr2 = new String[length];
        new Object(characterInformationArr, strArr, strArr2, new String[length], new String[length]) {
            /* class com.horcrux.svg.TextLayoutAlgorithm.AnonymousClass1CharacterPositioningResolver */
            private int global = 0;
            private boolean horizontal = true;
            private boolean in_text_path = false;
            private String[] resolve_dx;
            private String[] resolve_dy;
            private String[] resolve_x;
            private String[] resolve_y;
            private CharacterInformation[] result;

            {
                this.result = r3;
                this.resolve_x = r4;
                this.resolve_y = r5;
                this.resolve_dx = r6;
                this.resolve_dy = r7;
            }

            private void resolveCharacterPositioning(TextView textView) {
                int i;
                int i2;
                if (textView.getClass() == TextView.class || textView.getClass() == TSpanView.class) {
                    int i3 = this.global;
                    String[] strArr = new String[0];
                    String[] strArr2 = new String[0];
                    String[] strArr3 = new String[0];
                    String[] strArr4 = new String[0];
                    double[] dArr = new double[0];
                    if (!this.in_text_path) {
                        i = Math.max(strArr.length, strArr2.length);
                    } else if (this.horizontal) {
                        i = strArr.length;
                    } else {
                        i = strArr2.length;
                    }
                    String str = ((TSpanView) textView).mContent;
                    if (str == null) {
                        i2 = 0;
                    } else {
                        i2 = str.length();
                    }
                    int i4 = 0;
                    for (int i5 = 0; i5 < i2; i5++) {
                        int i6 = i3 + i5;
                        if (this.result[i6].addressable) {
                            this.result[i6].anchoredChunk = i4 < i;
                            if (i4 < strArr.length) {
                                this.resolve_x[i6] = strArr[i4];
                            }
                            if (this.in_text_path && !this.horizontal) {
                                this.resolve_x[i3] = "";
                            }
                            if (i4 < strArr2.length) {
                                this.resolve_y[i6] = strArr2[i4];
                            }
                            if (this.in_text_path && this.horizontal) {
                                this.resolve_y[i3] = "";
                            }
                            if (i4 < strArr3.length) {
                                this.resolve_dx[i6] = strArr3[i4];
                            }
                            if (i4 < strArr4.length) {
                                this.resolve_dy[i6] = strArr4[i4];
                            }
                            if (i4 < dArr.length) {
                                this.result[i6].rotate = dArr[i4];
                            } else if (dArr.length != 0) {
                                CharacterInformation[] characterInformationArr = this.result;
                                characterInformationArr[i6].rotate = characterInformationArr[i6 - 1].rotate;
                            }
                        }
                        i4++;
                    }
                } else if (textView.getClass() == TextPathView.class) {
                    this.result[this.global].anchoredChunk = true;
                    this.in_text_path = true;
                    for (int i7 = 0; i7 < textView.getChildCount(); i7++) {
                        resolveCharacterPositioning((TextView) textView.getChildAt(i7));
                    }
                    if (textView instanceof TextPathView) {
                        this.in_text_path = false;
                    }
                }
            }
        };
        PointF pointF = new PointF(0.0f, 0.0f);
        for (int i6 = 0; i6 < length; i6++) {
            if (strArr[i6].equals("")) {
                strArr[i6] = "0";
            }
            if (strArr2[i6].equals("")) {
                strArr2[i6] = "0";
            }
            pointF.x += Float.parseFloat(strArr[i6]);
            pointF.y += Float.parseFloat(strArr2[i6]);
            characterInformationArr[i6].x = (double) (pointFArr[i6].x + pointF.x);
            characterInformationArr[i6].y = (double) (pointFArr[i6].y + pointF.y);
        }
        new Object() {
            /* class com.horcrux.svg.TextLayoutAlgorithm.AnonymousClass1TextLengthResolver */
            int global;

            /* access modifiers changed from: private */
            /* access modifiers changed from: public */
            private void resolveTextLength(TextView textView) {
                int i;
                int i2;
                int i3;
                int i4;
                Class<?> cls = textView.getClass();
                boolean z = textView.mTextLength != null;
                if (cls == TSpanView.class && z) {
                    TSpanView tSpanView = (TSpanView) textView;
                    String str = tSpanView.mContent;
                    int i5 = this.global;
                    if (str == null) {
                        i = 0;
                    } else {
                        i = str.length();
                    }
                    int i6 = i + i5;
                    double d = Double.NEGATIVE_INFINITY;
                    int i7 = i5;
                    double d2 = Double.POSITIVE_INFINITY;
                    while (i7 <= i6) {
                        if (!characterInformationArr[i5].addressable) {
                            i3 = i6;
                            i4 = i5;
                        } else {
                            char c = characterInformationArr[i5].character;
                            if (c != '\n' && c != '\r') {
                                double d3 = characterInformationArr[i7].x;
                                double d4 = characterInformationArr[i7].advance + d3;
                                i3 = i6;
                                i4 = i5;
                                double min = Math.min(d2, Math.min(d3, d4));
                                d = Math.max(d, Math.max(d3, d4));
                                d2 = min;
                            } else {
                                return;
                            }
                        }
                        i7++;
                        i5 = i4;
                        i6 = i3;
                    }
                    if (d2 != Double.POSITIVE_INFINITY) {
                        double d5 = textView.mTextLength.value - (d - d2);
                        int i8 = 0;
                        int i9 = 0;
                        for (int i10 = 0; i10 < textView.getChildCount(); i10++) {
                            if (((TextPathView) textView.getChildAt(i10)).mTextLength == null) {
                                String str2 = tSpanView.mContent;
                                if (str2 == null) {
                                    i2 = 0;
                                } else {
                                    i2 = str2.length();
                                }
                                i8 += i2;
                            } else {
                                characterInformationArr[i8].firstCharacterInResolvedDescendant = true;
                                i9++;
                            }
                        }
                        double d6 = (double) (i8 + (i9 - 1));
                        Double.isNaN(d6);
                        double d7 = d5 / d6;
                        double d8 = 0.0d;
                        for (int i11 = i5; i11 <= i6; i11++) {
                            characterInformationArr[i11].x += d8;
                            if (!characterInformationArr[i11].middle && (!characterInformationArr[i11].resolved || characterInformationArr[i11].firstCharacterInResolvedDescendant)) {
                                d8 += d7;
                            }
                        }
                    }
                }
            }
        }.resolveTextLength(textView);
        pointF.set(0.0f, 0.0f);
        int i7 = 1;
        while (i7 < length) {
            if (strArr[i7] != null) {
                pointF.x = (float) (Double.parseDouble(strArr[i7]) - characterInformationArr[i7].x);
            }
            if (strArr2[i7] != null) {
                pointF.y = (float) (Double.parseDouble(strArr2[i7]) - characterInformationArr[i7].y);
            }
            CharacterInformation characterInformation2 = characterInformationArr[i7];
            double d2 = characterInformation2.x;
            double d3 = (double) pointF.x;
            Double.isNaN(d3);
            characterInformation2.x = d2 + d3;
            CharacterInformation characterInformation3 = characterInformationArr[i7];
            double d4 = characterInformation3.y;
            double d5 = (double) pointF.y;
            Double.isNaN(d5);
            characterInformation3.y = d4 + d5;
            if (characterInformationArr[i7].middle && characterInformationArr[i7].anchoredChunk) {
                characterInformationArr[i7].anchoredChunk = false;
            }
            i7++;
            if (i7 < length) {
                characterInformationArr[i7].anchoredChunk = true;
            }
        }
        int i8 = 0;
        double d6 = Double.POSITIVE_INFINITY;
        int i9 = 0;
        double d7 = Double.NEGATIVE_INFINITY;
        double d8 = Double.POSITIVE_INFINITY;
        double d9 = Double.NEGATIVE_INFINITY;
        while (i8 < length) {
            if (characterInformationArr[i8].addressable) {
                if (characterInformationArr[i8].anchoredChunk) {
                    d8 = d6;
                    d6 = Double.POSITIVE_INFINITY;
                    d = Double.NEGATIVE_INFINITY;
                } else {
                    d = d7;
                    d7 = d9;
                }
                double d10 = characterInformationArr[i8].x;
                double d11 = characterInformationArr[i8].advance + d10;
                d6 = Math.min(d6, Math.min(d10, d11));
                double max = Math.max(d, Math.max(d10, d11));
                if (i8 <= 0 || !characterInformationArr[i8].anchoredChunk) {
                }
            }
            i8++;
        }
        PointF pointF2 = new PointF(0.0f, 0.0f);
        PathMeasure pathMeasure2 = new PathMeasure();
        ?? r3 = 0;
        Path path2 = null;
        int i10 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i10 < length) {
            TextPathView textPathView = arrayList3.get(i10);
            if (textPathView == 0 || !characterInformationArr[i10].addressable) {
                i = i9;
                arrayList = arrayList3;
                i2 = length;
                pathMeasure = pathMeasure2;
            } else {
                Path textPath = textPathView.getTextPath(r3, r3);
                if (!characterInformationArr[i10].middle) {
                    textPathView.getSide();
                    TextProperties.TextPathSide textPathSide = TextProperties.TextPathSide.right;
                    pathMeasure2.setPath(textPath, false);
                    double length2 = (double) pathMeasure2.getLength();
                    double d12 = textPathView.getStartOffset().value;
                    path = textPath;
                    double d13 = characterInformationArr[i10].advance;
                    arrayList = arrayList3;
                    i2 = length;
                    double d14 = characterInformationArr[i10].x;
                    i = i9;
                    double d15 = characterInformationArr[i10].y;
                    double d16 = characterInformationArr[i10].rotate;
                    double d17 = d14 + (d13 / 2.0d) + d12;
                    if (!pathMeasure2.isClosed() && (d17 < 0.0d || d17 > length2)) {
                        characterInformationArr[i10].hidden = true;
                    }
                    if (pathMeasure2.isClosed()) {
                        TextProperties.TextAnchor textAnchor = TextProperties.TextAnchor.start;
                        TextProperties.Direction direction = TextProperties.Direction.ltr;
                        double d18 = characterInformationArr[i].x;
                        int i11 = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[textAnchor.ordinal()];
                        if (i11 != 1) {
                            if (i11 == 2) {
                                Double.isNaN(length2);
                                if (d17 >= (-length2) / 2.0d) {
                                    Double.isNaN(length2);
                                }
                                characterInformationArr[i10].hidden = true;
                            } else if (i11 == 3) {
                                if (direction == TextProperties.Direction.ltr) {
                                    Double.isNaN(length2);
                                    if (d17 < (-length2) || d17 > 0.0d) {
                                        characterInformationArr[i10].hidden = true;
                                    }
                                } else if (d17 < 0.0d || d17 > length2) {
                                    characterInformationArr[i10].hidden = true;
                                }
                            }
                        } else if (direction != TextProperties.Direction.ltr) {
                            Double.isNaN(length2);
                            if (d17 < (-length2) || d17 > 0.0d) {
                                characterInformationArr[i10].hidden = true;
                            }
                        } else if (d17 < 0.0d || d17 > length2) {
                            characterInformationArr[i10].hidden = true;
                        }
                    }
                    Double.isNaN(length2);
                    double d19 = d17 % length2;
                    if (!characterInformationArr[i10].hidden) {
                        float[] fArr = new float[2];
                        pathMeasure = pathMeasure2;
                        pathMeasure.getPosTan((float) d19, new float[2], fArr);
                        double atan2 = Math.atan2((double) fArr[1], (double) fArr[0]) * 57.29577951308232d;
                        double d20 = 90.0d + atan2;
                        double[] dArr = {Math.cos(d20), Math.sin(d20)};
                        characterInformationArr[i10].rotate += atan2;
                    } else {
                        pathMeasure = pathMeasure2;
                    }
                } else {
                    path = textPath;
                    i = i9;
                    arrayList = arrayList3;
                    i2 = length;
                    pathMeasure = pathMeasure2;
                    int i12 = i10 - 1;
                    characterInformationArr[i10].x = characterInformationArr[i12].x;
                    characterInformationArr[i10].y = characterInformationArr[i12].y;
                    characterInformationArr[i10].rotate = characterInformationArr[i12].rotate;
                }
                path2 = path;
                z2 = true;
            }
            if (textPathView != 0 || !characterInformationArr[i10].addressable) {
                obj = null;
            } else {
                if (z2) {
                    pathMeasure.setPath(path2, false);
                    float[] fArr2 = new float[2];
                    obj = null;
                    pathMeasure.getPosTan(pathMeasure.getLength(), fArr2, null);
                    pointF2.set(fArr2[0], fArr2[1]);
                    z2 = false;
                    z3 = true;
                } else {
                    obj = null;
                }
                if (z3) {
                    if (characterInformationArr[i10].anchoredChunk) {
                        z3 = false;
                    } else {
                        CharacterInformation characterInformation4 = characterInformationArr[i10];
                        double d21 = characterInformation4.x;
                        double d22 = (double) pointF2.x;
                        Double.isNaN(d22);
                        characterInformation4.x = d21 + d22;
                        CharacterInformation characterInformation5 = characterInformationArr[i10];
                        double d23 = characterInformation5.y;
                        double d24 = (double) pointF2.y;
                        Double.isNaN(d24);
                        characterInformation5.y = d23 + d24;
                    }
                }
            }
            i10++;
            pathMeasure2 = pathMeasure;
            r3 = obj;
            arrayList3 = arrayList;
            length = i2;
            i9 = i;
        }
        return characterInformationArr;
    }

    /* renamed from: com.horcrux.svg.TextLayoutAlgorithm$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor = new int[TextProperties.TextAnchor.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|8) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        static {
            $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[TextProperties.TextAnchor.start.ordinal()] = 1;
            $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[TextProperties.TextAnchor.middle.ordinal()] = 2;
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[TextProperties.TextAnchor.end.ordinal()] = 3;
            } catch (NoSuchFieldError unused) {
            }
        }
    }
}
