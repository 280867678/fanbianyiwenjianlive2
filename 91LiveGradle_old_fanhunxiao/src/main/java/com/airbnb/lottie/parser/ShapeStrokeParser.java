package com.airbnb.lottie.parser;

import android.util.JsonReader;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.content.ShapeStroke;
import java.io.IOException;
import java.util.ArrayList;

/* access modifiers changed from: package-private */
public class ShapeStrokeParser {
    /* JADX WARNING: Removed duplicated region for block: B:38:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0118  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x013d  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x015d  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0163  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0169  */
    static ShapeStroke parse(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        char c;
        char c2;
        char c3;
        ArrayList arrayList = new ArrayList();
        String str = null;
        AnimatableFloatValue animatableFloatValue = null;
        AnimatableColorValue animatableColorValue = null;
        AnimatableIntegerValue animatableIntegerValue = null;
        AnimatableFloatValue animatableFloatValue2 = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            int hashCode = nextName.hashCode();
            if (hashCode != 99) {
                if (hashCode != 100) {
                    if (hashCode != 111) {
                        if (hashCode != 119) {
                            if (hashCode != 3447) {
                                if (hashCode != 3454) {
                                    if (hashCode == 3519 && nextName.equals("nm")) {
                                        c = 0;
                                        switch (c) {
                                            case 0:
                                                str = jsonReader.nextString();
                                                break;
                                            case 1:
                                                animatableColorValue = AnimatableValueParser.parseColor(jsonReader, lottieComposition);
                                                break;
                                            case 2:
                                                animatableFloatValue2 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                                break;
                                            case 3:
                                                animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                                                break;
                                            case 4:
                                                lineCapType = ShapeStroke.LineCapType.values()[jsonReader.nextInt() - 1];
                                                break;
                                            case 5:
                                                lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.nextInt() - 1];
                                                break;
                                            case 6:
                                                jsonReader.beginArray();
                                                while (jsonReader.hasNext()) {
                                                    jsonReader.beginObject();
                                                    String str2 = null;
                                                    AnimatableFloatValue animatableFloatValue3 = null;
                                                    while (jsonReader.hasNext()) {
                                                        String nextName2 = jsonReader.nextName();
                                                        int hashCode2 = nextName2.hashCode();
                                                        if (hashCode2 != 110) {
                                                            if (hashCode2 == 118 && nextName2.equals("v")) {
                                                                c3 = 1;
                                                                if (c3 == 0) {
                                                                    str2 = jsonReader.nextString();
                                                                } else if (c3 != 1) {
                                                                    jsonReader.skipValue();
                                                                } else {
                                                                    animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                                                }
                                                            }
                                                        } else if (nextName2.equals("n")) {
                                                            c3 = 0;
                                                            if (c3 == 0) {
                                                            }
                                                        }
                                                        c3 = 65535;
                                                        if (c3 == 0) {
                                                        }
                                                    }
                                                    jsonReader.endObject();
                                                    int hashCode3 = str2.hashCode();
                                                    if (hashCode3 != 100) {
                                                        if (hashCode3 != 103) {
                                                            if (hashCode3 == 111 && str2.equals("o")) {
                                                                c2 = 0;
                                                                if (c2 != 0) {
                                                                    animatableFloatValue = animatableFloatValue3;
                                                                } else if (c2 == 1 || c2 == 2) {
                                                                    arrayList.add(animatableFloatValue3);
                                                                }
                                                            }
                                                        } else if (str2.equals("g")) {
                                                            c2 = 2;
                                                            if (c2 != 0) {
                                                            }
                                                        }
                                                    } else if (str2.equals("d")) {
                                                        c2 = 1;
                                                        if (c2 != 0) {
                                                        }
                                                    }
                                                    c2 = 65535;
                                                    if (c2 != 0) {
                                                    }
                                                }
                                                jsonReader.endArray();
                                                if (arrayList.size() != 1) {
                                                    break;
                                                } else {
                                                    arrayList.add(arrayList.get(0));
                                                    break;
                                                }
                                            default:
                                                jsonReader.skipValue();
                                                break;
                                        }
                                    }
                                } else if (nextName.equals("lj")) {
                                    c = 5;
                                    switch (c) {
                                    }
                                }
                            } else if (nextName.equals("lc")) {
                                c = 4;
                                switch (c) {
                                }
                            }
                        } else if (nextName.equals("w")) {
                            c = 2;
                            switch (c) {
                            }
                        }
                    } else if (nextName.equals("o")) {
                        c = 3;
                        switch (c) {
                        }
                    }
                } else if (nextName.equals("d")) {
                    c = 6;
                    switch (c) {
                    }
                }
            } else if (nextName.equals("c")) {
                c = 1;
                switch (c) {
                }
            }
            c = 65535;
            switch (c) {
            }
        }
        return new ShapeStroke(str, animatableFloatValue, arrayList, animatableColorValue, animatableIntegerValue, animatableFloatValue2, lineCapType, lineJoinType);
    }
}
