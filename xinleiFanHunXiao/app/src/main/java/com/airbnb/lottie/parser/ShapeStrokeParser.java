package com.airbnb.lottie.parser;

import android.util.JsonReader;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.content.ShapeStroke;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ShapeStrokeParser {
    private ShapeStrokeParser() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x016f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x017b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ShapeStroke parse(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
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
        float f = 0.0f;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            int hashCode = nextName.hashCode();
            if (hashCode == 99) {
                if (nextName.equals("c")) {
                    c = 1;
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else if (hashCode == 100) {
                if (nextName.equals("d")) {
                    c = 7;
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else if (hashCode == 111) {
                if (nextName.equals("o")) {
                    c = 3;
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else if (hashCode == 119) {
                if (nextName.equals("w")) {
                    c = 2;
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else if (hashCode == 3447) {
                if (nextName.equals("lc")) {
                    c = 4;
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else if (hashCode == 3454) {
                if (nextName.equals("lj")) {
                    c = 5;
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else if (hashCode != 3487) {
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
                            f = (float) jsonReader.nextDouble();
                            break;
                        case 7:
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
                                            if (c3 != 0) {
                                                str2 = jsonReader.nextString();
                                            } else if (c3 != 1) {
                                                jsonReader.skipValue();
                                            } else {
                                                animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                            }
                                        }
                                        c3 = 65535;
                                        if (c3 != 0) {
                                        }
                                    } else {
                                        if (nextName2.equals("n")) {
                                            c3 = 0;
                                            if (c3 != 0) {
                                            }
                                        }
                                        c3 = 65535;
                                        if (c3 != 0) {
                                        }
                                    }
                                }
                                jsonReader.endObject();
                                int hashCode3 = str2.hashCode();
                                if (hashCode3 == 100) {
                                    if (str2.equals("d")) {
                                        c2 = 1;
                                        if (c2 == 0) {
                                        }
                                    }
                                    c2 = 65535;
                                    if (c2 == 0) {
                                    }
                                } else if (hashCode3 != 103) {
                                    if (hashCode3 == 111 && str2.equals("o")) {
                                        c2 = 0;
                                        if (c2 == 0) {
                                            if (!(c2 == 1 || c2 == 2)) {
                                            }
                                            arrayList.add(animatableFloatValue3);
                                        } else {
                                            animatableFloatValue = animatableFloatValue3;
                                        }
                                    }
                                    c2 = 65535;
                                    if (c2 == 0) {
                                    }
                                } else {
                                    if (str2.equals("g")) {
                                        c2 = 2;
                                        if (c2 == 0) {
                                        }
                                    }
                                    c2 = 65535;
                                    if (c2 == 0) {
                                    }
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
                c = 65535;
                switch (c) {
                }
            } else {
                if (nextName.equals("ml")) {
                    c = 6;
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            }
        }
        return new ShapeStroke(str, animatableFloatValue, arrayList, animatableColorValue, animatableIntegerValue, animatableFloatValue2, lineCapType, lineJoinType, f);
    }
}
