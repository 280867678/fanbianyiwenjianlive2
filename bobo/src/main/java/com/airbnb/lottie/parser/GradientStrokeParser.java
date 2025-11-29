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
import com.gg.ssp.video.a.a.g;
import com.gg.ssp.video.a.e;
import com.gg.ssp.video.a.t;
import java.io.IOException;
import java.util.ArrayList;

/* access modifiers changed from: package-private */
public class GradientStrokeParser {
    private GradientStrokeParser() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x018b  */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x01a5  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x01ae  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x01b7  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x01c0  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x01d7  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x01e5  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x021c  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x0230  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x0245  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0118  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x016b  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x017c  */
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
        float f = 0.0f;
        AnimatableFloatValue animatableFloatValue2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            int hashCode = nextName.hashCode();
            AnimatableFloatValue animatableFloatValue3 = animatableFloatValue2;
            if (hashCode != 100) {
                if (hashCode != 101) {
                    if (hashCode != 103) {
                        if (hashCode != 111) {
                            if (hashCode != 119) {
                                if (hashCode != 3447) {
                                    if (hashCode != 3454) {
                                        if (hashCode != 3487) {
                                            if (hashCode != 3519) {
                                                if (hashCode != 115) {
                                                    if (hashCode == 116 && nextName.equals(t.b)) {
                                                        c = 3;
                                                        switch (c) {
                                                            case 0:
                                                                lineCapType = lineCapType2;
                                                                str = jsonReader.nextString();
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
                                                                lineJoinType2 = lineJoinType;
                                                                break;
                                                            case 2:
                                                                lineCapType = lineCapType2;
                                                                animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                                                                break;
                                                            case 3:
                                                                lineCapType = lineCapType2;
                                                                lineJoinType = lineJoinType2;
                                                                gradientType = jsonReader.nextInt() == 1 ? GradientType.Linear : GradientType.Radial;
                                                                lineJoinType2 = lineJoinType;
                                                                break;
                                                            case 4:
                                                                lineCapType = lineCapType2;
                                                                animatablePointValue = AnimatableValueParser.parsePoint(jsonReader, lottieComposition);
                                                                break;
                                                            case 5:
                                                                lineCapType = lineCapType2;
                                                                animatablePointValue2 = AnimatableValueParser.parsePoint(jsonReader, lottieComposition);
                                                                break;
                                                            case 6:
                                                                lineCapType = lineCapType2;
                                                                animatableFloatValue = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                                                break;
                                                            case 7:
                                                                lineCapType = ShapeStroke.LineCapType.values()[jsonReader.nextInt() - 1];
                                                                lineJoinType2 = lineJoinType2;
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
                                                                animatableFloatValue2 = animatableFloatValue3;
                                                                lineCapType2 = lineCapType;
                                                            case '\b':
                                                                lineCapType = lineCapType2;
                                                                lineJoinType2 = ShapeStroke.LineJoinType.values()[jsonReader.nextInt() - 1];
                                                                break;
                                                            case '\t':
                                                                lineCapType = lineCapType2;
                                                                f = (float) jsonReader.nextDouble();
                                                                lineJoinType2 = lineJoinType2;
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
                                                                animatableFloatValue2 = animatableFloatValue3;
                                                                lineCapType2 = lineCapType;
                                                            case '\n':
                                                                jsonReader.beginArray();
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
                                                                                lineJoinType2 = lineJoinType2;
                                                                                lineCapType2 = lineCapType2;
                                                                            }
                                                                        } else if (nextName3.equals("n")) {
                                                                            c3 = 0;
                                                                            if (c3 == 0) {
                                                                            }
                                                                            lineJoinType2 = lineJoinType2;
                                                                            lineCapType2 = lineCapType2;
                                                                        }
                                                                        c3 = 65535;
                                                                        if (c3 == 0) {
                                                                        }
                                                                        lineJoinType2 = lineJoinType2;
                                                                        lineCapType2 = lineCapType2;
                                                                    }
                                                                    jsonReader.endObject();
                                                                    if (str2.equals("o")) {
                                                                        animatableFloatValue3 = animatableFloatValue4;
                                                                    } else if (str2.equals("d") || str2.equals(g.a)) {
                                                                        arrayList.add(animatableFloatValue4);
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
                                                                lineJoinType2 = lineJoinType;
                                                                break;
                                                            default:
                                                                lineCapType = lineCapType2;
                                                                jsonReader.skipValue();
                                                                break;
                                                        }
                                                        f = f;
                                                        animatableFloatValue2 = animatableFloatValue3;
                                                        lineCapType2 = lineCapType;
                                                    }
                                                } else if (nextName.equals("s")) {
                                                    c = 4;
                                                    switch (c) {
                                                    }
                                                    f = f;
                                                    animatableFloatValue2 = animatableFloatValue3;
                                                    lineCapType2 = lineCapType;
                                                }
                                            } else if (nextName.equals("nm")) {
                                                c = 0;
                                                switch (c) {
                                                }
                                                f = f;
                                                animatableFloatValue2 = animatableFloatValue3;
                                                lineCapType2 = lineCapType;
                                            }
                                        } else if (nextName.equals("ml")) {
                                            c = '\t';
                                            switch (c) {
                                            }
                                            f = f;
                                            animatableFloatValue2 = animatableFloatValue3;
                                            lineCapType2 = lineCapType;
                                        }
                                    } else if (nextName.equals("lj")) {
                                        c = '\b';
                                        switch (c) {
                                        }
                                        f = f;
                                        animatableFloatValue2 = animatableFloatValue3;
                                        lineCapType2 = lineCapType;
                                    }
                                } else if (nextName.equals("lc")) {
                                    c = 7;
                                    switch (c) {
                                    }
                                    f = f;
                                    animatableFloatValue2 = animatableFloatValue3;
                                    lineCapType2 = lineCapType;
                                }
                            } else if (nextName.equals("w")) {
                                c = 6;
                                switch (c) {
                                }
                                f = f;
                                animatableFloatValue2 = animatableFloatValue3;
                                lineCapType2 = lineCapType;
                            }
                        } else if (nextName.equals("o")) {
                            c = 2;
                            switch (c) {
                            }
                            f = f;
                            animatableFloatValue2 = animatableFloatValue3;
                            lineCapType2 = lineCapType;
                        }
                    } else if (nextName.equals(g.a)) {
                        c = 1;
                        switch (c) {
                        }
                        f = f;
                        animatableFloatValue2 = animatableFloatValue3;
                        lineCapType2 = lineCapType;
                    }
                } else if (nextName.equals(e.a)) {
                    c = 5;
                    switch (c) {
                    }
                    f = f;
                    animatableFloatValue2 = animatableFloatValue3;
                    lineCapType2 = lineCapType;
                }
            } else if (nextName.equals("d")) {
                c = '\n';
                switch (c) {
                }
                f = f;
                animatableFloatValue2 = animatableFloatValue3;
                lineCapType2 = lineCapType;
            }
            c = 65535;
            switch (c) {
            }
            f = f;
            animatableFloatValue2 = animatableFloatValue3;
            lineCapType2 = lineCapType;
        }
        return new GradientStroke(str, gradientType, animatableGradientColorValue, animatableIntegerValue, animatablePointValue, animatablePointValue2, animatableFloatValue, lineCapType2, lineJoinType2, f, arrayList, animatableFloatValue2);
    }
}
