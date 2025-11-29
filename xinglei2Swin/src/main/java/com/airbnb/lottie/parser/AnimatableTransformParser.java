package com.airbnb.lottie.parser;

import android.util.JsonReader;
import android.util.JsonToken;
import android.util.Log;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePathValue;
import com.airbnb.lottie.model.animatable.AnimatableScaleValue;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.value.ScaleXY;
import java.io.IOException;

public class AnimatableTransformParser {
    private AnimatableTransformParser() {
    }

    public static AnimatableTransform parse(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        Object obj = jsonReader.peek() == JsonToken.BEGIN_OBJECT ? 1 : null;
        if (obj != null) {
            jsonReader.beginObject();
        }
        AnimatablePathValue animatablePathValue = null;
        AnimatableScaleValue animatableScaleValue = null;
        AnimatableIntegerValue animatableIntegerValue = animatableScaleValue;
        AnimatableValue animatableValue = animatableIntegerValue;
        AnimatableFloatValue animatableFloatValue = animatableValue;
        AnimatableFloatValue animatableFloatValue2 = animatableFloatValue;
        AnimatableFloatValue animatableFloatValue3 = animatableFloatValue2;
        while (jsonReader.hasNext()) {
            Object obj2;
            String nextName = jsonReader.nextName();
            int hashCode = nextName.hashCode();
            if (hashCode != 97) {
                if (hashCode != 3242) {
                    if (hashCode != 3656) {
                        if (hashCode != 3676) {
                            if (hashCode != 111) {
                                if (hashCode != 112) {
                                    if (hashCode != 114) {
                                        if (hashCode == 115) {
                                            if (nextName.equals("s")) {
                                                obj2 = 2;
                                                switch (obj2) {
                                                    case null:
                                                        jsonReader.beginObject();
                                                        while (jsonReader.hasNext()) {
                                                            if (jsonReader.nextName().equals("k")) {
                                                                animatablePathValue = AnimatablePathValueParser.parse(jsonReader, lottieComposition);
                                                            } else {
                                                                jsonReader.skipValue();
                                                            }
                                                        }
                                                        jsonReader.endObject();
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                    case 1:
                                                        animatableValue = AnimatablePathValueParser.parseSplitPath(jsonReader, lottieComposition);
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                    case 2:
                                                        animatableScaleValue = AnimatableValueParser.parseScale(jsonReader, lottieComposition);
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                    case 3:
                                                        lottieComposition.addWarning("Lottie doesn't support 3D layers.");
                                                        break;
                                                    case 4:
                                                        break;
                                                    case 5:
                                                        animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                    case 6:
                                                        animatableFloatValue2 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                    case 7:
                                                        animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                    default:
                                                        jsonReader.skipValue();
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                }
                                                animatableFloatValue = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                                            }
                                        }
                                    } else if (nextName.equals("r")) {
                                        obj2 = 4;
                                        switch (obj2) {
                                            case null:
                                                jsonReader.beginObject();
                                                while (jsonReader.hasNext()) {
                                                    if (jsonReader.nextName().equals("k")) {
                                                        jsonReader.skipValue();
                                                    } else {
                                                        animatablePathValue = AnimatablePathValueParser.parse(jsonReader, lottieComposition);
                                                    }
                                                }
                                                jsonReader.endObject();
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                            case 1:
                                                animatableValue = AnimatablePathValueParser.parseSplitPath(jsonReader, lottieComposition);
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                            case 2:
                                                animatableScaleValue = AnimatableValueParser.parseScale(jsonReader, lottieComposition);
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                            case 3:
                                                lottieComposition.addWarning("Lottie doesn't support 3D layers.");
                                                break;
                                            case 4:
                                                break;
                                            case 5:
                                                animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                            case 6:
                                                animatableFloatValue2 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                            case 7:
                                                animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                            default:
                                                jsonReader.skipValue();
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                                continue;
                                        }
                                        animatableFloatValue = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                                    }
                                } else if (nextName.equals("p")) {
                                    obj2 = 1;
                                    switch (obj2) {
                                        case null:
                                            jsonReader.beginObject();
                                            while (jsonReader.hasNext()) {
                                                if (jsonReader.nextName().equals("k")) {
                                                    animatablePathValue = AnimatablePathValueParser.parse(jsonReader, lottieComposition);
                                                } else {
                                                    jsonReader.skipValue();
                                                }
                                            }
                                            jsonReader.endObject();
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        case 1:
                                            animatableValue = AnimatablePathValueParser.parseSplitPath(jsonReader, lottieComposition);
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        case 2:
                                            animatableScaleValue = AnimatableValueParser.parseScale(jsonReader, lottieComposition);
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        case 3:
                                            lottieComposition.addWarning("Lottie doesn't support 3D layers.");
                                            break;
                                        case 4:
                                            break;
                                        case 5:
                                            animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        case 6:
                                            animatableFloatValue2 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        case 7:
                                            animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        default:
                                            jsonReader.skipValue();
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                    }
                                    animatableFloatValue = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                                }
                            } else if (nextName.equals("o")) {
                                obj2 = 5;
                                switch (obj2) {
                                    case null:
                                        jsonReader.beginObject();
                                        while (jsonReader.hasNext()) {
                                            if (jsonReader.nextName().equals("k")) {
                                                jsonReader.skipValue();
                                            } else {
                                                animatablePathValue = AnimatablePathValueParser.parse(jsonReader, lottieComposition);
                                            }
                                        }
                                        jsonReader.endObject();
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 1:
                                        animatableValue = AnimatablePathValueParser.parseSplitPath(jsonReader, lottieComposition);
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 2:
                                        animatableScaleValue = AnimatableValueParser.parseScale(jsonReader, lottieComposition);
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        lottieComposition.addWarning("Lottie doesn't support 3D layers.");
                                        break;
                                    case 4:
                                        break;
                                    case 5:
                                        animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 6:
                                        animatableFloatValue2 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        jsonReader.skipValue();
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                }
                                animatableFloatValue = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                            }
                        } else if (nextName.equals("so")) {
                            obj2 = 6;
                            switch (obj2) {
                                case null:
                                    jsonReader.beginObject();
                                    while (jsonReader.hasNext()) {
                                        if (jsonReader.nextName().equals("k")) {
                                            animatablePathValue = AnimatablePathValueParser.parse(jsonReader, lottieComposition);
                                        } else {
                                            jsonReader.skipValue();
                                        }
                                    }
                                    jsonReader.endObject();
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                case 1:
                                    animatableValue = AnimatablePathValueParser.parseSplitPath(jsonReader, lottieComposition);
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                case 2:
                                    animatableScaleValue = AnimatableValueParser.parseScale(jsonReader, lottieComposition);
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                case 3:
                                    lottieComposition.addWarning("Lottie doesn't support 3D layers.");
                                    break;
                                case 4:
                                    break;
                                case 5:
                                    animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                case 6:
                                    animatableFloatValue2 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                case 7:
                                    animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                default:
                                    jsonReader.skipValue();
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                            }
                            animatableFloatValue = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                        }
                    } else if (nextName.equals("rz")) {
                        obj2 = 3;
                        switch (obj2) {
                            case null:
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    if (jsonReader.nextName().equals("k")) {
                                        jsonReader.skipValue();
                                    } else {
                                        animatablePathValue = AnimatablePathValueParser.parse(jsonReader, lottieComposition);
                                    }
                                }
                                jsonReader.endObject();
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                            case 1:
                                animatableValue = AnimatablePathValueParser.parseSplitPath(jsonReader, lottieComposition);
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                            case 2:
                                animatableScaleValue = AnimatableValueParser.parseScale(jsonReader, lottieComposition);
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                            case 3:
                                lottieComposition.addWarning("Lottie doesn't support 3D layers.");
                                break;
                            case 4:
                                break;
                            case 5:
                                animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                            case 6:
                                animatableFloatValue2 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                            case 7:
                                animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                            default:
                                jsonReader.skipValue();
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                        }
                        animatableFloatValue = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                    }
                } else if (nextName.equals("eo")) {
                    obj2 = 7;
                    switch (obj2) {
                        case null:
                            jsonReader.beginObject();
                            while (jsonReader.hasNext()) {
                                if (jsonReader.nextName().equals("k")) {
                                    animatablePathValue = AnimatablePathValueParser.parse(jsonReader, lottieComposition);
                                } else {
                                    jsonReader.skipValue();
                                }
                            }
                            jsonReader.endObject();
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                        case 1:
                            animatableValue = AnimatablePathValueParser.parseSplitPath(jsonReader, lottieComposition);
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                        case 2:
                            animatableScaleValue = AnimatableValueParser.parseScale(jsonReader, lottieComposition);
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                        case 3:
                            lottieComposition.addWarning("Lottie doesn't support 3D layers.");
                            break;
                        case 4:
                            break;
                        case 5:
                            animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                        case 6:
                            animatableFloatValue2 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                        case 7:
                            animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                        default:
                            jsonReader.skipValue();
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                    }
                    animatableFloatValue = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                }
            } else if (nextName.equals("a")) {
                obj2 = null;
                switch (obj2) {
                    case null:
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            if (jsonReader.nextName().equals("k")) {
                                jsonReader.skipValue();
                            } else {
                                animatablePathValue = AnimatablePathValueParser.parse(jsonReader, lottieComposition);
                            }
                        }
                        jsonReader.endObject();
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                    case 1:
                        animatableValue = AnimatablePathValueParser.parseSplitPath(jsonReader, lottieComposition);
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                    case 2:
                        animatableScaleValue = AnimatableValueParser.parseScale(jsonReader, lottieComposition);
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                    case 3:
                        lottieComposition.addWarning("Lottie doesn't support 3D layers.");
                        break;
                    case 4:
                        break;
                    case 5:
                        animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                    case 6:
                        animatableFloatValue2 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                    case 7:
                        animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                    default:
                        jsonReader.skipValue();
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                }
                animatableFloatValue = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
            }
            obj2 = -1;
            switch (obj2) {
                case null:
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("k")) {
                            animatablePathValue = AnimatablePathValueParser.parse(jsonReader, lottieComposition);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                case 1:
                    animatableValue = AnimatablePathValueParser.parseSplitPath(jsonReader, lottieComposition);
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                case 2:
                    animatableScaleValue = AnimatableValueParser.parseScale(jsonReader, lottieComposition);
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                case 3:
                    lottieComposition.addWarning("Lottie doesn't support 3D layers.");
                    break;
                case 4:
                    break;
                case 5:
                    animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                case 6:
                    animatableFloatValue2 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                case 7:
                    animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                default:
                    jsonReader.skipValue();
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
                    continue;
            }
            animatableFloatValue = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
        }
        if (obj != null) {
            jsonReader.endObject();
        }
        if (animatablePathValue == null) {
            Log.w(L.TAG, "Layer has no transform property. You may be using an unsupported layer type such as a camera.");
            animatablePathValue = new AnimatablePathValue();
        }
        AnimatablePathValue animatablePathValue2 = animatablePathValue;
        if (animatableScaleValue == null) {
            animatableScaleValue = new AnimatableScaleValue(new ScaleXY(1.0f, 1.0f));
        }
        AnimatableScaleValue animatableScaleValue2 = animatableScaleValue;
        if (animatableIntegerValue == null) {
            animatableIntegerValue = new AnimatableIntegerValue();
        }
        return new AnimatableTransform(animatablePathValue2, animatableValue, animatableScaleValue2, animatableFloatValue, animatableIntegerValue, animatableFloatValue2, animatableFloatValue3);
    }
}
