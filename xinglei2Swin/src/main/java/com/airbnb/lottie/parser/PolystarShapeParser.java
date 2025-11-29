package com.airbnb.lottie.parser;

import android.util.JsonReader;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.PolystarShape.Type;
import java.io.IOException;

class PolystarShapeParser {
    private PolystarShapeParser() {
    }

    static PolystarShape parse(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        String str = null;
        Type type = str;
        AnimatableFloatValue animatableFloatValue = type;
        AnimatableValue animatableValue = animatableFloatValue;
        AnimatableFloatValue animatableFloatValue2 = animatableValue;
        AnimatableFloatValue animatableFloatValue3 = animatableFloatValue2;
        AnimatableFloatValue animatableFloatValue4 = animatableFloatValue3;
        AnimatableFloatValue animatableFloatValue5 = animatableFloatValue4;
        AnimatableFloatValue animatableFloatValue6 = animatableFloatValue5;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            Object obj = -1;
            int hashCode = nextName.hashCode();
            if (hashCode != 112) {
                if (hashCode != 114) {
                    if (hashCode != 3519) {
                        if (hashCode != 3588) {
                            if (hashCode != 3686) {
                                if (hashCode != 3369) {
                                    if (hashCode != 3370) {
                                        if (hashCode != 3555) {
                                            if (hashCode == 3556) {
                                                if (nextName.equals("os")) {
                                                    obj = 6;
                                                }
                                            }
                                        } else if (nextName.equals("or")) {
                                            obj = 5;
                                        }
                                    } else if (nextName.equals("is")) {
                                        obj = 8;
                                    }
                                } else if (nextName.equals("ir")) {
                                    obj = 7;
                                }
                            } else if (nextName.equals("sy")) {
                                obj = 1;
                            }
                        } else if (nextName.equals("pt")) {
                            obj = 2;
                        }
                    } else if (nextName.equals("nm")) {
                        obj = null;
                    }
                } else if (nextName.equals("r")) {
                    obj = 4;
                }
            } else if (nextName.equals("p")) {
                obj = 3;
            }
            switch (obj) {
                case null:
                    str = jsonReader.nextString();
                    break;
                case 1:
                    type = Type.forValue(jsonReader.nextInt());
                    break;
                case 2:
                    animatableFloatValue = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                    break;
                case 3:
                    animatableValue = AnimatablePathValueParser.parseSplitPath(jsonReader, lottieComposition);
                    break;
                case 4:
                    animatableFloatValue2 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                    break;
                case 5:
                    animatableFloatValue4 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                    break;
                case 6:
                    animatableFloatValue6 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                    break;
                case 7:
                    animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                    break;
                case 8:
                    animatableFloatValue5 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new PolystarShape(str, type, animatableFloatValue, animatableValue, animatableFloatValue2, animatableFloatValue3, animatableFloatValue4, animatableFloatValue5, animatableFloatValue6);
    }
}
