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

/* access modifiers changed from: package-private */
public class GradientStrokeParser {
    /* JADX WARNING: Removed duplicated region for block: B:100:0x01b8  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01cf  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0216  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x022a  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x0240  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0174  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0183  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x019d  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x01a6  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01af  */
    static GradientStroke parse(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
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
            if (hashCode != 100) {
                if (hashCode != 101) {
                    if (hashCode != 103) {
                        if (hashCode != 111) {
                            if (hashCode != 119) {
                                if (hashCode != 3447) {
                                    if (hashCode != 3454) {
                                        if (hashCode != 3519) {
                                            if (hashCode != 115) {
                                                if (hashCode == 116 && nextName.equals("t")) {
                                                    c = 3;
                                                    switch (c) {
                                                        case 0:
                                                            lineCapType = lineCapType2;
                                                            str = jsonReader.nextString();
                                                            animatableFloatValue2 = animatableFloatValue2;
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
                                                                        if (c2 == 0) {
                                                                            i = jsonReader.nextInt();
                                                                        } else if (c2 != 1) {
                                                                            jsonReader.skipValue();
                                                                        } else {
                                                                            animatableGradientColorValue = AnimatableValueParser.parseGradientColor(jsonReader, lottieComposition, i);
                                                                        }
                                                                    }
                                                                } else if (nextName2.equals("k")) {
                                                                    c2 = 1;
                                                                    if (c2 == 0) {
                                                                    }
                                                                }
                                                                c2 = 65535;
                                                                if (c2 == 0) {
                                                                }
                                                            }
                                                            jsonReader.endObject();
                                                            animatableFloatValue2 = animatableFloatValue2;
                                                            lineJoinType2 = lineJoinType;
                                                            break;
                                                        case 2:
                                                            lineCapType = lineCapType2;
                                                            animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                                                            animatableFloatValue2 = animatableFloatValue2;
                                                            break;
                                                        case 3:
                                                            lineCapType = lineCapType2;
                                                            lineJoinType = lineJoinType2;
                                                            gradientType = jsonReader.nextInt() == 1 ? GradientType.Linear : GradientType.Radial;
                                                            animatableFloatValue2 = animatableFloatValue2;
                                                            lineJoinType2 = lineJoinType;
                                                            break;
                                                        case 4:
                                                            lineCapType = lineCapType2;
                                                            animatablePointValue = AnimatableValueParser.parsePoint(jsonReader, lottieComposition);
                                                            animatableFloatValue2 = animatableFloatValue2;
                                                            break;
                                                        case 5:
                                                            lineCapType = lineCapType2;
                                                            animatablePointValue2 = AnimatableValueParser.parsePoint(jsonReader, lottieComposition);
                                                            animatableFloatValue2 = animatableFloatValue2;
                                                            break;
                                                        case 6:
                                                            lineCapType = lineCapType2;
                                                            animatableFloatValue = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                                            animatableFloatValue2 = animatableFloatValue2;
                                                            break;
                                                        case 7:
                                                            lineCapType = ShapeStroke.LineCapType.values()[jsonReader.nextInt() - 1];
                                                            animatableFloatValue2 = animatableFloatValue2;
                                                            lineJoinType2 = lineJoinType2;
                                                            break;
                                                        case '\b':
                                                            lineCapType = lineCapType2;
                                                            lineJoinType2 = ShapeStroke.LineJoinType.values()[jsonReader.nextInt() - 1];
                                                            animatableFloatValue2 = animatableFloatValue2;
                                                            break;
                                                        case '\t':
                                                            jsonReader.beginArray();
                                                            AnimatableFloatValue animatableFloatValue3 = animatableFloatValue2;
                                                            while (jsonReader.hasNext()) {
                                                                jsonReader.beginObject();
                                                                String str2 = null;
                                                                AnimatableFloatValue animatableFloatValue4 = null;
                                                                while (jsonReader.hasNext()) {
                                                                    String nextName3 = jsonReader.nextName();
                                                                    int hashCode3 = nextName3.hashCode();
                                                                    if (hashCode3 != 110) {
                                                                        if (hashCode3 == 118 && nextName3.equals("v")) {
                                                                            c3 = 1;
                                                                            if (c3 == 0) {
                                                                                str2 = jsonReader.nextString();
                                                                            } else if (c3 != 1) {
                                                                                jsonReader.skipValue();
                                                                            } else {
                                                                                animatableFloatValue4 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                                                            }
                                                                            animatableFloatValue3 = animatableFloatValue3;
                                                                            lineJoinType2 = lineJoinType2;
                                                                            lineCapType2 = lineCapType2;
                                                                        }
                                                                    } else if (nextName3.equals("n")) {
                                                                        c3 = 0;
                                                                        if (c3 == 0) {
                                                                        }
                                                                        animatableFloatValue3 = animatableFloatValue3;
                                                                        lineJoinType2 = lineJoinType2;
                                                                        lineCapType2 = lineCapType2;
                                                                    }
                                                                    c3 = 65535;
                                                                    if (c3 == 0) {
                                                                    }
                                                                    animatableFloatValue3 = animatableFloatValue3;
                                                                    lineJoinType2 = lineJoinType2;
                                                                    lineCapType2 = lineCapType2;
                                                                }
                                                                jsonReader.endObject();
                                                                if (str2.equals("o")) {
                                                                    animatableFloatValue3 = animatableFloatValue4;
                                                                } else {
                                                                    if (str2.equals("d") || str2.equals("g")) {
                                                                        arrayList.add(animatableFloatValue4);
                                                                    }
                                                                    animatableFloatValue3 = animatableFloatValue3;
                                                                }
                                                                lineJoinType2 = lineJoinType2;
                                                                lineCapType2 = lineCapType2;
                                                            }
                                                            lineCapType = lineCapType2;
                                                            lineJoinType = lineJoinType2;
                                                            jsonReader.endArray();
                                                            if (arrayList.size() == 1) {
                                                                arrayList.add(arrayList.get(0));
                                                            }
                                                            animatableFloatValue2 = animatableFloatValue3;
                                                            lineJoinType2 = lineJoinType;
                                                            break;
                                                        default:
                                                            lineCapType = lineCapType2;
                                                            jsonReader.skipValue();
                                                            animatableFloatValue2 = animatableFloatValue2;
                                                            break;
                                                    }
                                                    lineCapType2 = lineCapType;
                                                }
                                            } else if (nextName.equals("s")) {
                                                c = 4;
                                                switch (c) {
                                                }
                                                lineCapType2 = lineCapType;
                                            }
                                        } else if (nextName.equals("nm")) {
                                            c = 0;
                                            switch (c) {
                                            }
                                            lineCapType2 = lineCapType;
                                        }
                                    } else if (nextName.equals("lj")) {
                                        c = '\b';
                                        switch (c) {
                                        }
                                        lineCapType2 = lineCapType;
                                    }
                                } else if (nextName.equals("lc")) {
                                    c = 7;
                                    switch (c) {
                                    }
                                    lineCapType2 = lineCapType;
                                }
                            } else if (nextName.equals("w")) {
                                c = 6;
                                switch (c) {
                                }
                                lineCapType2 = lineCapType;
                            }
                        } else if (nextName.equals("o")) {
                            c = 2;
                            switch (c) {
                            }
                            lineCapType2 = lineCapType;
                        }
                    } else if (nextName.equals("g")) {
                        c = 1;
                        switch (c) {
                        }
                        lineCapType2 = lineCapType;
                    }
                } else if (nextName.equals("e")) {
                    c = 5;
                    switch (c) {
                    }
                    lineCapType2 = lineCapType;
                }
            } else if (nextName.equals("d")) {
                c = '\t';
                switch (c) {
                }
                lineCapType2 = lineCapType;
            }
            c = 65535;
            switch (c) {
            }
            lineCapType2 = lineCapType;
        }
        return new GradientStroke(str, gradientType, animatableGradientColorValue, animatableIntegerValue, animatablePointValue, animatablePointValue2, animatableFloatValue, lineCapType2, lineJoinType2, arrayList, animatableFloatValue2);
    }
}
