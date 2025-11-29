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
/* loaded from: classes2.dex */
public class GradientStrokeParser {
    /* JADX WARN: Removed duplicated region for block: B:100:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x022a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0216 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static GradientStroke parse(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        char c;
        ShapeStroke.LineCapType lineCapType;
        ShapeStroke.LineJoinType lineJoinType;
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
        ShapeStroke.LineCapType lineCapType2 = null;
        ShapeStroke.LineJoinType lineJoinType2 = null;
        AnimatableFloatValue animatableFloatValue2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            int hashCode = nextName.hashCode();
            AnimatableFloatValue animatableFloatValue3 = animatableFloatValue2;
            if (hashCode == 100) {
                if (nextName.equals("d")) {
                    c = '\t';
                    switch (c) {
                    }
                    lineCapType2 = lineCapType;
                }
                c = 65535;
                switch (c) {
                }
                lineCapType2 = lineCapType;
            } else if (hashCode == 101) {
                if (nextName.equals("e")) {
                    c = 5;
                    switch (c) {
                    }
                    lineCapType2 = lineCapType;
                }
                c = 65535;
                switch (c) {
                }
                lineCapType2 = lineCapType;
            } else if (hashCode == 103) {
                if (nextName.equals("g")) {
                    c = 1;
                    switch (c) {
                    }
                    lineCapType2 = lineCapType;
                }
                c = 65535;
                switch (c) {
                }
                lineCapType2 = lineCapType;
            } else if (hashCode == 111) {
                if (nextName.equals("o")) {
                    c = 2;
                    switch (c) {
                    }
                    lineCapType2 = lineCapType;
                }
                c = 65535;
                switch (c) {
                }
                lineCapType2 = lineCapType;
            } else if (hashCode == 119) {
                if (nextName.equals("w")) {
                    c = 6;
                    switch (c) {
                    }
                    lineCapType2 = lineCapType;
                }
                c = 65535;
                switch (c) {
                }
                lineCapType2 = lineCapType;
            } else if (hashCode == 3447) {
                if (nextName.equals("lc")) {
                    c = 7;
                    switch (c) {
                    }
                    lineCapType2 = lineCapType;
                }
                c = 65535;
                switch (c) {
                }
                lineCapType2 = lineCapType;
            } else if (hashCode == 3454) {
                if (nextName.equals("lj")) {
                    c = '\b';
                    switch (c) {
                    }
                    lineCapType2 = lineCapType;
                }
                c = 65535;
                switch (c) {
                }
                lineCapType2 = lineCapType;
            } else if (hashCode == 3519) {
                if (nextName.equals("nm")) {
                    c = 0;
                    switch (c) {
                    }
                    lineCapType2 = lineCapType;
                }
                c = 65535;
                switch (c) {
                }
                lineCapType2 = lineCapType;
            } else if (hashCode != 115) {
                if (hashCode == 116 && nextName.equals("t")) {
                    c = 3;
                    switch (c) {
                        case 0:
                            lineCapType = lineCapType2;
                            str = jsonReader.nextString();
                            animatableFloatValue2 = animatableFloatValue3;
                            break;
                        case 1:
                            lineCapType = lineCapType2;
                            lineJoinType = lineJoinType2;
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
                            animatableFloatValue2 = animatableFloatValue3;
                            lineJoinType2 = lineJoinType;
                            break;
                        case 2:
                            lineCapType = lineCapType2;
                            animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                            animatableFloatValue2 = animatableFloatValue3;
                            break;
                        case 3:
                            lineCapType = lineCapType2;
                            lineJoinType = lineJoinType2;
                            gradientType = jsonReader.nextInt() == 1 ? GradientType.Linear : GradientType.Radial;
                            animatableFloatValue2 = animatableFloatValue3;
                            lineJoinType2 = lineJoinType;
                            break;
                        case 4:
                            lineCapType = lineCapType2;
                            animatablePointValue = AnimatableValueParser.parsePoint(jsonReader, lottieComposition);
                            animatableFloatValue2 = animatableFloatValue3;
                            break;
                        case 5:
                            lineCapType = lineCapType2;
                            animatablePointValue2 = AnimatableValueParser.parsePoint(jsonReader, lottieComposition);
                            animatableFloatValue2 = animatableFloatValue3;
                            break;
                        case 6:
                            lineCapType = lineCapType2;
                            animatableFloatValue = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                            animatableFloatValue2 = animatableFloatValue3;
                            break;
                        case 7:
                            lineJoinType2 = lineJoinType2;
                            lineCapType = ShapeStroke.LineCapType.values()[jsonReader.nextInt() - 1];
                            animatableFloatValue2 = animatableFloatValue3;
                            break;
                        case '\b':
                            lineCapType = lineCapType2;
                            lineJoinType2 = ShapeStroke.LineJoinType.values()[jsonReader.nextInt() - 1];
                            animatableFloatValue2 = animatableFloatValue3;
                            break;
                        case '\t':
                            jsonReader.beginArray();
                            AnimatableFloatValue animatableFloatValue4 = animatableFloatValue3;
                            while (jsonReader.hasNext()) {
                                jsonReader.beginObject();
                                String str2 = null;
                                AnimatableFloatValue animatableFloatValue5 = null;
                                while (jsonReader.hasNext()) {
                                    animatableFloatValue4 = animatableFloatValue4;
                                    String nextName3 = jsonReader.nextName();
                                    lineJoinType2 = lineJoinType2;
                                    int hashCode3 = nextName3.hashCode();
                                    lineCapType2 = lineCapType2;
                                    if (hashCode3 != 110) {
                                        if (hashCode3 == 118 && nextName3.equals("v")) {
                                            c3 = 1;
                                            if (c3 != 0) {
                                                str2 = jsonReader.nextString();
                                            } else if (c3 != 1) {
                                                jsonReader.skipValue();
                                            } else {
                                                animatableFloatValue5 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                            }
                                        }
                                        c3 = 65535;
                                        if (c3 != 0) {
                                        }
                                    } else {
                                        if (nextName3.equals("n")) {
                                            c3 = 0;
                                            if (c3 != 0) {
                                            }
                                        }
                                        c3 = 65535;
                                        if (c3 != 0) {
                                        }
                                    }
                                }
                                lineCapType2 = lineCapType2;
                                lineJoinType2 = lineJoinType2;
                                animatableFloatValue4 = animatableFloatValue4;
                                jsonReader.endObject();
                                if (str2.equals("o")) {
                                    animatableFloatValue4 = animatableFloatValue5;
                                } else if (str2.equals("d") || str2.equals("g")) {
                                    arrayList.add(animatableFloatValue5);
                                }
                            }
                            lineCapType = lineCapType2;
                            lineJoinType = lineJoinType2;
                            animatableFloatValue2 = animatableFloatValue4;
                            jsonReader.endArray();
                            if (arrayList.size() == 1) {
                                arrayList.add(arrayList.get(0));
                            }
                            lineJoinType2 = lineJoinType;
                            break;
                        default:
                            lineCapType = lineCapType2;
                            jsonReader.skipValue();
                            animatableFloatValue2 = animatableFloatValue3;
                            break;
                    }
                    lineCapType2 = lineCapType;
                }
                c = 65535;
                switch (c) {
                }
                lineCapType2 = lineCapType;
            } else {
                if (nextName.equals("s")) {
                    c = 4;
                    switch (c) {
                    }
                    lineCapType2 = lineCapType;
                }
                c = 65535;
                switch (c) {
                }
                lineCapType2 = lineCapType;
            }
        }
        return new GradientStroke(str, gradientType, animatableGradientColorValue, animatableIntegerValue, animatablePointValue, animatablePointValue2, animatableFloatValue, lineCapType2, lineJoinType2, arrayList, animatableFloatValue2);
    }
}
