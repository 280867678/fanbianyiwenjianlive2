package com.airbnb.lottie.parser;

import android.graphics.Path;
import android.util.JsonReader;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.content.GradientFill;
import com.airbnb.lottie.model.content.GradientType;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class GradientFillParser {
    private GradientFillParser() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:75:0x007b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x008f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00dd A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static GradientFill parse(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        char c;
        char c2;
        String str = null;
        GradientType gradientType = null;
        Path.FillType fillType = null;
        AnimatableGradientColorValue animatableGradientColorValue = null;
        AnimatableIntegerValue animatableIntegerValue = null;
        AnimatablePointValue animatablePointValue = null;
        AnimatablePointValue animatablePointValue2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            int hashCode = nextName.hashCode();
            if (hashCode == 101) {
                if (nextName.equals("e")) {
                    c = 5;
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else if (hashCode == 103) {
                if (nextName.equals("g")) {
                    c = 1;
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else if (hashCode == 111) {
                if (nextName.equals("o")) {
                    c = 2;
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            } else if (hashCode != 3519) {
                switch (hashCode) {
                    case 114:
                        if (nextName.equals("r")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case 115:
                        if (nextName.equals("s")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case 116:
                        if (nextName.equals("t")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                switch (c) {
                    case 0:
                        str = jsonReader.nextString();
                        break;
                    case 1:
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
                        animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                        break;
                    case 3:
                        gradientType = jsonReader.nextInt() == 1 ? GradientType.Linear : GradientType.Radial;
                        break;
                    case 4:
                        animatablePointValue = AnimatableValueParser.parsePoint(jsonReader, lottieComposition);
                        break;
                    case 5:
                        animatablePointValue2 = AnimatableValueParser.parsePoint(jsonReader, lottieComposition);
                        break;
                    case 6:
                        fillType = jsonReader.nextInt() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            } else {
                if (nextName.equals("nm")) {
                    c = 0;
                    switch (c) {
                    }
                }
                c = 65535;
                switch (c) {
                }
            }
        }
        return new GradientFill(str, gradientType, fillType, animatableGradientColorValue, animatableIntegerValue, animatablePointValue, animatablePointValue2, null, null);
    }
}
