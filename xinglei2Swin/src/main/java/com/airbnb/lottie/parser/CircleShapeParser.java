package com.airbnb.lottie.parser;

import android.util.JsonReader;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.content.CircleShape;
import java.io.IOException;

class CircleShapeParser {
    private CircleShapeParser() {
    }

    static CircleShape parse(JsonReader jsonReader, LottieComposition lottieComposition, int i) throws IOException {
        String str = null;
        boolean z = i == 3;
        i = 0;
        AnimatablePointValue animatablePointValue = i;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            int i2 = -1;
            int hashCode = nextName.hashCode();
            if (hashCode != 100) {
                if (hashCode != 112) {
                    if (hashCode != 115) {
                        if (hashCode == 3519) {
                            if (nextName.equals("nm")) {
                                i2 = 0;
                            }
                        }
                    } else if (nextName.equals("s")) {
                        i2 = 2;
                    }
                } else if (nextName.equals("p")) {
                    i2 = 1;
                }
            } else if (nextName.equals("d")) {
                i2 = 3;
            }
            if (i2 == 0) {
                str = jsonReader.nextString();
            } else if (i2 == 1) {
                i = AnimatablePathValueParser.parseSplitPath(jsonReader, lottieComposition);
            } else if (i2 == 2) {
                animatablePointValue = AnimatableValueParser.parsePoint(jsonReader, lottieComposition);
            } else if (i2 != 3) {
                jsonReader.skipValue();
            } else {
                z = jsonReader.nextInt() == 3;
            }
        }
        return new CircleShape(str, i, animatablePointValue, z);
    }
}
