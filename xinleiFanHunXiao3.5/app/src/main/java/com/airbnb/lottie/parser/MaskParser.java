package com.airbnb.lottie.parser;

import android.util.JsonReader;
import android.util.Log;
import com.airbnb.lottie.C0817L;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.content.Mask;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class MaskParser {
    private MaskParser() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0088, code lost:
        if (r0.equals("a") != false) goto L_0x008c;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x008e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Mask parse(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        char c;
        jsonReader.beginObject();
        Mask.MaskMode maskMode = null;
        AnimatableShapeValue animatableShapeValue = null;
        AnimatableIntegerValue animatableIntegerValue = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            int hashCode = nextName.hashCode();
            char c2 = 0;
            if (hashCode == 111) {
                if (nextName.equals("o")) {
                    c = 2;
                    if (c != 0) {
                    }
                }
                c = 65535;
                if (c != 0) {
                }
            } else if (hashCode != 3588) {
                if (hashCode == 3357091 && nextName.equals("mode")) {
                    c = 0;
                    if (c != 0) {
                        String nextString = jsonReader.nextString();
                        int hashCode2 = nextString.hashCode();
                        if (hashCode2 != 97) {
                            if (hashCode2 != 105) {
                                if (hashCode2 == 115 && nextString.equals("s")) {
                                    c2 = 1;
                                    if (c2 != 0) {
                                        maskMode = Mask.MaskMode.MaskModeAdd;
                                    } else if (c2 == 1) {
                                        maskMode = Mask.MaskMode.MaskModeSubtract;
                                    } else if (c2 != 2) {
                                        Log.w(C0817L.TAG, "Unknown mask mode " + nextName + ". Defaulting to Add.");
                                        maskMode = Mask.MaskMode.MaskModeAdd;
                                    } else {
                                        lottieComposition.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                        maskMode = Mask.MaskMode.MaskModeIntersect;
                                    }
                                }
                                c2 = 65535;
                                if (c2 != 0) {
                                }
                            } else {
                                if (nextString.equals("i")) {
                                    c2 = 2;
                                    if (c2 != 0) {
                                    }
                                }
                                c2 = 65535;
                                if (c2 != 0) {
                                }
                            }
                        }
                    } else if (c == 1) {
                        animatableShapeValue = AnimatableValueParser.parseShapeData(jsonReader, lottieComposition);
                    } else if (c != 2) {
                        jsonReader.skipValue();
                    } else {
                        animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                    }
                }
                c = 65535;
                if (c != 0) {
                }
            } else {
                if (nextName.equals("pt")) {
                    c = 1;
                    if (c != 0) {
                    }
                }
                c = 65535;
                if (c != 0) {
                }
            }
        }
        jsonReader.endObject();
        return new Mask(maskMode, animatableShapeValue, animatableIntegerValue);
    }
}
