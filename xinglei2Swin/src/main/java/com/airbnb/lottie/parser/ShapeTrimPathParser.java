package com.airbnb.lottie.parser;

import android.util.JsonReader;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.content.ShapeTrimPath.Type;
import java.io.IOException;
import org.fourthline.cling.support.messagebox.parser.MessageElement;

class ShapeTrimPathParser {
    private ShapeTrimPathParser() {
    }

    static ShapeTrimPath parse(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        String str = null;
        Type type = str;
        AnimatableFloatValue animatableFloatValue = type;
        AnimatableFloatValue animatableFloatValue2 = animatableFloatValue;
        AnimatableFloatValue animatableFloatValue3 = animatableFloatValue2;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            int i = -1;
            int hashCode = nextName.hashCode();
            if (hashCode != 101) {
                if (hashCode != 109) {
                    if (hashCode != 111) {
                        if (hashCode != 115) {
                            if (hashCode == 3519) {
                                if (nextName.equals("nm")) {
                                    i = 3;
                                }
                            }
                        } else if (nextName.equals("s")) {
                            i = 0;
                        }
                    } else if (nextName.equals("o")) {
                        i = 2;
                    }
                } else if (nextName.equals(MessageElement.XPATH_PREFIX)) {
                    i = 4;
                }
            } else if (nextName.equals("e")) {
                i = 1;
            }
            if (i == 0) {
                animatableFloatValue = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
            } else if (i == 1) {
                animatableFloatValue2 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
            } else if (i == 2) {
                animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
            } else if (i == 3) {
                str = jsonReader.nextString();
            } else if (i != 4) {
                jsonReader.skipValue();
            } else {
                type = Type.forId(jsonReader.nextInt());
            }
        }
        return new ShapeTrimPath(str, type, animatableFloatValue, animatableFloatValue2, animatableFloatValue3);
    }
}
