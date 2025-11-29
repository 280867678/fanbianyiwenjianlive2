package com.airbnb.lottie.parser;

import android.util.JsonReader;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.content.ShapePath;
import java.io.IOException;

class ShapePathParser {
    private ShapePathParser() {
    }

    static ShapePath parse(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        String str = null;
        AnimatableShapeValue animatableShapeValue = null;
        int i = 0;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            int i2 = -1;
            int hashCode = nextName.hashCode();
            if (hashCode != 3432) {
                if (hashCode != 3519) {
                    if (hashCode == 104415) {
                        if (nextName.equals("ind")) {
                            i2 = 1;
                        }
                    }
                } else if (nextName.equals("nm")) {
                    i2 = 0;
                }
            } else if (nextName.equals("ks")) {
                i2 = 2;
            }
            if (i2 == 0) {
                str = jsonReader.nextString();
            } else if (i2 == 1) {
                i = jsonReader.nextInt();
            } else if (i2 != 2) {
                jsonReader.skipValue();
            } else {
                animatableShapeValue = AnimatableValueParser.parseShapeData(jsonReader, lottieComposition);
            }
        }
        return new ShapePath(str, i, animatableShapeValue);
    }
}
