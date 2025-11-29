package com.airbnb.lottie.parser;

import android.util.JsonReader;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.content.GradientStroke;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class GradientStrokeParser {
    private GradientStrokeParser() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0232 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x021e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static GradientStroke parse(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        char c;
        char c2;
        char c3;
        ArrayList arrayList = new ArrayList();
        String str = null;
        GradientType gradientType = null;
        AnimatableGradientColorValue animatableGradientColorValue = null;
        AnimatableIntegerValue animatableIntegerValue = null;
        AnimatablePointValue animatablePointValue = null;
        AnimatablePointValue animatablePointValue2 = null;
        AnimatableFloatValue animatableFloatValue = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        float f = 0.0f;
        AnimatableFloatValue animatableFloatValue2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            int hashCode = nextName.hashCode();
            animatableFloatValue2 = animatableFloatValue2;
            if (hashCode == 100) {
                if (nextName.equals("d")) {
                    c = '\n';
                    switch (c) {
                    }
                    f = f;
                }
                c = 65535;
                switch (c) {
                }
                f = f;
            } else if (hashCode == 101) {
                if (nextName.equals("e")) {
                    c = 5;
                    switch (c) {
                    }
                    f = f;
                }
                c = 65535;
                switch (c) {
                }
                f = f;
            } else if (hashCode == 103) {
                if (nextName.equals("g")) {
                    c = 1;
                    switch (c) {
                    }
                    f = f;
                }
                c = 65535;
                switch (c) {
                }
                f = f;
            } else if (hashCode == 111) {
                if (nextName.equals("o")) {
                    c = 2;
                    switch (c) {
                    }
                    f = f;
                }
                c = 65535;
                switch (c) {
                }
                f = f;
            } else if (hashCode == 119) {
                if (nextName.equals("w")) {
                    c = 6;
                    switch (c) {
                    }
                    f = f;
                }
                c = 65535;
                switch (c) {
                }
                f = f;
            } else if (hashCode == 3447) {
                if (nextName.equals("lc")) {
                    c = 7;
                    switch (c) {
                    }
                    f = f;
                }
                c = 65535;
                switch (c) {
                }
                f = f;
            } else if (hashCode == 3454) {
                if (nextName.equals("lj")) {
                    c = '\b';
                    switch (c) {
                    }
                    f = f;
                }
                c = 65535;
                switch (c) {
                }
                f = f;
            } else if (hashCode == 3487) {
                if (nextName.equals("ml")) {
                    c = '\t';
                    switch (c) {
                    }
                    f = f;
                }
                c = 65535;
                switch (c) {
                }
                f = f;
            } else if (hashCode == 3519) {
                if (nextName.equals("nm")) {
                    c = 0;
                    switch (c) {
                    }
                    f = f;
                }
                c = 65535;
                switch (c) {
                }
                f = f;
            } else if (hashCode != 115) {
                if (hashCode == 116 && nextName.equals("t")) {
                    c = 3;
                    switch (c) {
                        case 0:
                            lineCapType = lineCapType;
                            str = jsonReader.nextString();
                            break;
                        case 1:
                            lineCapType = lineCapType;
                            lineJoinType = lineJoinType;
                            jsonReader.beginObject();
                            int i = -1;
                            while (jsonReader.hasNext()) {
                                String nextName2 = jsonReader.nextName();
                                int hashCode2 = nextName2.hashCode();
                                if (hashCode2 != 107) {
                                    if (hashCode2 == 112 && nextName2.equals("p")) {
                                        c2 = 0;
                                        if (c2 != 0) {
                                            i = jsonReader.nextInt();
                                        } else if (c2 != 1) {
                                            jsonReader.skipValue();
                                        } else {
                                            animatableGradientColorValue = AnimatableValueParser.parseGradientColor(jsonReader, lottieComposition, i);
                                        }
                                    }
                                    c2 = 65535;
                                    if (c2 != 0) {
                                    }
                                } else {
                                    if (nextName2.equals("k")) {
                                        c2 = 1;
                                        if (c2 != 0) {
                                        }
                                    }
                                    c2 = 65535;
                                    if (c2 != 0) {
                                    }
                                }
                            }
                            jsonReader.endObject();
                            break;
                        case 2:
                            lineCapType = lineCapType;
                            animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                            break;
                        case 3:
                            lineCapType = lineCapType;
                            lineJoinType = lineJoinType;
                            gradientType = jsonReader.nextInt() == 1 ? GradientType.Linear : GradientType.Radial;
                            break;
                        case 4:
                            lineCapType = lineCapType;
                            animatablePointValue = AnimatableValueParser.parsePoint(jsonReader, lottieComposition);
                            break;
                        case 5:
                            lineCapType = lineCapType;
                            animatablePointValue2 = AnimatableValueParser.parsePoint(jsonReader, lottieComposition);
                            break;
                        case 6:
                            lineCapType = lineCapType;
                            animatableFloatValue = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                            break;
                        case 7:
                            lineCapType = ShapeStroke.LineCapType.values()[jsonReader.nextInt() - 1];
                            lineJoinType = lineJoinType;
                            f = f;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                        case '\b':
                            lineCapType = lineCapType;
                            lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.nextInt() - 1];
                            break;
                        case '\t':
                            lineCapType = lineCapType;
                            f = (float) jsonReader.nextDouble();
                            lineJoinType = lineJoinType;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                        case '\n':
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                jsonReader.beginObject();
                                String str2 = null;
                                AnimatableFloatValue animatableFloatValue3 = null;
                                while (jsonReader.hasNext()) {
                                    String nextName3 = jsonReader.nextName();
                                    int hashCode3 = nextName3.hashCode();
                                    if (hashCode3 != 110) {
                                        if (hashCode3 == 118 && nextName3.equals("v")) {
                                            c3 = 1;
                                            if (c3 != 0) {
                                                str2 = jsonReader.nextString();
                                            } else if (c3 != 1) {
                                                jsonReader.skipValue();
                                            } else {
                                                animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                            }
                                            lineJoinType = lineJoinType;
                                            lineCapType = lineCapType;
                                        }
                                        c3 = 65535;
                                        if (c3 != 0) {
                                        }
                                        lineJoinType = lineJoinType;
                                        lineCapType = lineCapType;
                                    } else {
                                        if (nextName3.equals("n")) {
                                            c3 = 0;
                                            if (c3 != 0) {
                                            }
                                            lineJoinType = lineJoinType;
                                            lineCapType = lineCapType;
                                        }
                                        c3 = 65535;
                                        if (c3 != 0) {
                                        }
                                        lineJoinType = lineJoinType;
                                        lineCapType = lineCapType;
                                    }
                                }
                                jsonReader.endObject();
                                if (str2.equals("o")) {
                                    animatableFloatValue2 = animatableFloatValue3;
                                } else if (str2.equals("d") || str2.equals("g")) {
                                    arrayList.add(animatableFloatValue3);
                                }
                                lineJoinType = lineJoinType;
                                lineCapType = lineCapType;
                            }
                            lineCapType = lineCapType;
                            lineJoinType = lineJoinType;
                            jsonReader.endArray();
                            if (arrayList.size() == 1) {
                                arrayList.add(arrayList.get(0));
                            }
                            break;
                        default:
                            lineCapType = lineCapType;
                            jsonReader.skipValue();
                            break;
                    }
                    f = f;
                }
                c = 65535;
                switch (c) {
                }
                f = f;
            } else {
                if (nextName.equals("s")) {
                    c = 4;
                    switch (c) {
                    }
                    f = f;
                }
                c = 65535;
                switch (c) {
                }
                f = f;
            }
        }
        return new GradientStroke(str, gradientType, animatableGradientColorValue, animatableIntegerValue, animatablePointValue, animatablePointValue2, animatableFloatValue, lineCapType, lineJoinType, f, arrayList, animatableFloatValue2);
    }
}
