package com.airbnb.lottie.parser;

import android.util.JsonReader;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.content.ShapeStroke.LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke.LineJoinType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class ShapeStrokeParser {
    private ShapeStrokeParser() {
    }

    static ShapeStroke parse(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        List arrayList = new ArrayList();
        String str = null;
        AnimatableFloatValue animatableFloatValue = null;
        AnimatableColorValue animatableColorValue = null;
        AnimatableIntegerValue animatableIntegerValue = null;
        AnimatableFloatValue animatableFloatValue2 = null;
        LineCapType lineCapType = null;
        LineJoinType lineJoinType = null;
        float f = 0.0f;
        while (jsonReader.hasNext()) {
            Object obj;
            AnimatableFloatValue animatableFloatValue3;
            String nextName;
            int hashCode;
            String nextName2 = jsonReader.nextName();
            int hashCode2 = nextName2.hashCode();
            String str2 = "o";
            String str3 = "d";
            if (hashCode2 == 99) {
                if (nextName2.equals("c")) {
                    obj = 1;
                    switch (obj) {
                        case null:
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
                            lineCapType = LineCapType.values()[jsonReader.nextInt() - 1];
                            break;
                        case 5:
                            lineJoinType = LineJoinType.values()[jsonReader.nextInt() - 1];
                            break;
                        case 6:
                            f = (float) jsonReader.nextDouble();
                            break;
                        case 7:
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                jsonReader.beginObject();
                                nextName2 = null;
                                animatableFloatValue3 = null;
                                while (jsonReader.hasNext()) {
                                    nextName = jsonReader.nextName();
                                    hashCode = nextName.hashCode();
                                    if (hashCode != 110) {
                                        if (nextName.equals("n")) {
                                            hashCode = 0;
                                            if (hashCode != 0) {
                                                nextName2 = jsonReader.nextString();
                                            } else if (hashCode != 1) {
                                                animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                            } else {
                                                jsonReader.skipValue();
                                            }
                                        }
                                    } else if (hashCode == 118) {
                                        if (nextName.equals("v")) {
                                            hashCode = 1;
                                            if (hashCode != 0) {
                                                nextName2 = jsonReader.nextString();
                                            } else if (hashCode != 1) {
                                                jsonReader.skipValue();
                                            } else {
                                                animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                            }
                                        }
                                    }
                                    hashCode = -1;
                                    if (hashCode != 0) {
                                        nextName2 = jsonReader.nextString();
                                    } else if (hashCode != 1) {
                                        animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                hashCode = nextName2.hashCode();
                                if (hashCode != 100) {
                                    if (nextName2.equals(str3)) {
                                        hashCode = 1;
                                        if (hashCode == 0) {
                                            if (hashCode == 1) {
                                                if (hashCode != 2) {
                                                }
                                            }
                                            arrayList.add(animatableFloatValue3);
                                        } else {
                                            animatableFloatValue = animatableFloatValue3;
                                        }
                                    }
                                } else if (hashCode != 103) {
                                    if (nextName2.equals("g")) {
                                        hashCode = 2;
                                        if (hashCode == 0) {
                                            animatableFloatValue = animatableFloatValue3;
                                        } else {
                                            if (hashCode == 1) {
                                                if (hashCode != 2) {
                                                }
                                            }
                                            arrayList.add(animatableFloatValue3);
                                        }
                                    }
                                } else if (hashCode == 111) {
                                    if (nextName2.equals(str2)) {
                                        hashCode = 0;
                                        if (hashCode == 0) {
                                            if (hashCode == 1) {
                                                if (hashCode != 2) {
                                                }
                                            }
                                            arrayList.add(animatableFloatValue3);
                                        } else {
                                            animatableFloatValue = animatableFloatValue3;
                                        }
                                    }
                                }
                                hashCode = -1;
                                if (hashCode == 0) {
                                    animatableFloatValue = animatableFloatValue3;
                                } else {
                                    if (hashCode == 1) {
                                        if (hashCode != 2) {
                                        }
                                    }
                                    arrayList.add(animatableFloatValue3);
                                }
                            }
                            jsonReader.endArray();
                            if (arrayList.size() != 1) {
                                arrayList.add(arrayList.get(0));
                                break;
                            }
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            } else if (hashCode2 == 100) {
                if (nextName2.equals(str3)) {
                    obj = 7;
                    switch (obj) {
                        case null:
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
                            lineCapType = LineCapType.values()[jsonReader.nextInt() - 1];
                            break;
                        case 5:
                            lineJoinType = LineJoinType.values()[jsonReader.nextInt() - 1];
                            break;
                        case 6:
                            f = (float) jsonReader.nextDouble();
                            break;
                        case 7:
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                jsonReader.beginObject();
                                nextName2 = null;
                                animatableFloatValue3 = null;
                                while (jsonReader.hasNext()) {
                                    nextName = jsonReader.nextName();
                                    hashCode = nextName.hashCode();
                                    if (hashCode != 110) {
                                        if (hashCode == 118) {
                                            if (nextName.equals("v")) {
                                                hashCode = 1;
                                                if (hashCode != 0) {
                                                    nextName2 = jsonReader.nextString();
                                                } else if (hashCode != 1) {
                                                    jsonReader.skipValue();
                                                } else {
                                                    animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                                }
                                            }
                                        }
                                    } else if (nextName.equals("n")) {
                                        hashCode = 0;
                                        if (hashCode != 0) {
                                            nextName2 = jsonReader.nextString();
                                        } else if (hashCode != 1) {
                                            animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                        } else {
                                            jsonReader.skipValue();
                                        }
                                    }
                                    hashCode = -1;
                                    if (hashCode != 0) {
                                        nextName2 = jsonReader.nextString();
                                    } else if (hashCode != 1) {
                                        jsonReader.skipValue();
                                    } else {
                                        animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                    }
                                }
                                jsonReader.endObject();
                                hashCode = nextName2.hashCode();
                                if (hashCode != 100) {
                                    if (hashCode != 103) {
                                        if (hashCode == 111) {
                                            if (nextName2.equals(str2)) {
                                                hashCode = 0;
                                                if (hashCode == 0) {
                                                    if (hashCode == 1) {
                                                        if (hashCode != 2) {
                                                        }
                                                    }
                                                    arrayList.add(animatableFloatValue3);
                                                } else {
                                                    animatableFloatValue = animatableFloatValue3;
                                                }
                                            }
                                        }
                                    } else if (nextName2.equals("g")) {
                                        hashCode = 2;
                                        if (hashCode == 0) {
                                            animatableFloatValue = animatableFloatValue3;
                                        } else {
                                            if (hashCode == 1) {
                                                if (hashCode != 2) {
                                                }
                                            }
                                            arrayList.add(animatableFloatValue3);
                                        }
                                    }
                                } else if (nextName2.equals(str3)) {
                                    hashCode = 1;
                                    if (hashCode == 0) {
                                        if (hashCode == 1) {
                                            if (hashCode != 2) {
                                            }
                                        }
                                        arrayList.add(animatableFloatValue3);
                                    } else {
                                        animatableFloatValue = animatableFloatValue3;
                                    }
                                }
                                hashCode = -1;
                                if (hashCode == 0) {
                                    animatableFloatValue = animatableFloatValue3;
                                } else {
                                    if (hashCode == 1) {
                                        if (hashCode != 2) {
                                        }
                                    }
                                    arrayList.add(animatableFloatValue3);
                                }
                            }
                            jsonReader.endArray();
                            if (arrayList.size() != 1) {
                                break;
                            }
                            arrayList.add(arrayList.get(0));
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            } else if (hashCode2 == 111) {
                if (nextName2.equals(str2)) {
                    obj = 3;
                    switch (obj) {
                        case null:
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
                            lineCapType = LineCapType.values()[jsonReader.nextInt() - 1];
                            break;
                        case 5:
                            lineJoinType = LineJoinType.values()[jsonReader.nextInt() - 1];
                            break;
                        case 6:
                            f = (float) jsonReader.nextDouble();
                            break;
                        case 7:
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                jsonReader.beginObject();
                                nextName2 = null;
                                animatableFloatValue3 = null;
                                while (jsonReader.hasNext()) {
                                    nextName = jsonReader.nextName();
                                    hashCode = nextName.hashCode();
                                    if (hashCode != 110) {
                                        if (nextName.equals("n")) {
                                            hashCode = 0;
                                            if (hashCode != 0) {
                                                nextName2 = jsonReader.nextString();
                                            } else if (hashCode != 1) {
                                                animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                            } else {
                                                jsonReader.skipValue();
                                            }
                                        }
                                    } else if (hashCode == 118) {
                                        if (nextName.equals("v")) {
                                            hashCode = 1;
                                            if (hashCode != 0) {
                                                nextName2 = jsonReader.nextString();
                                            } else if (hashCode != 1) {
                                                jsonReader.skipValue();
                                            } else {
                                                animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                            }
                                        }
                                    }
                                    hashCode = -1;
                                    if (hashCode != 0) {
                                        nextName2 = jsonReader.nextString();
                                    } else if (hashCode != 1) {
                                        animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                hashCode = nextName2.hashCode();
                                if (hashCode != 100) {
                                    if (nextName2.equals(str3)) {
                                        hashCode = 1;
                                        if (hashCode == 0) {
                                            if (hashCode == 1) {
                                                if (hashCode != 2) {
                                                }
                                            }
                                            arrayList.add(animatableFloatValue3);
                                        } else {
                                            animatableFloatValue = animatableFloatValue3;
                                        }
                                    }
                                } else if (hashCode != 103) {
                                    if (nextName2.equals("g")) {
                                        hashCode = 2;
                                        if (hashCode == 0) {
                                            animatableFloatValue = animatableFloatValue3;
                                        } else {
                                            if (hashCode == 1) {
                                                if (hashCode != 2) {
                                                }
                                            }
                                            arrayList.add(animatableFloatValue3);
                                        }
                                    }
                                } else if (hashCode == 111) {
                                    if (nextName2.equals(str2)) {
                                        hashCode = 0;
                                        if (hashCode == 0) {
                                            if (hashCode == 1) {
                                                if (hashCode != 2) {
                                                }
                                            }
                                            arrayList.add(animatableFloatValue3);
                                        } else {
                                            animatableFloatValue = animatableFloatValue3;
                                        }
                                    }
                                }
                                hashCode = -1;
                                if (hashCode == 0) {
                                    animatableFloatValue = animatableFloatValue3;
                                } else {
                                    if (hashCode == 1) {
                                        if (hashCode != 2) {
                                        }
                                    }
                                    arrayList.add(animatableFloatValue3);
                                }
                            }
                            jsonReader.endArray();
                            if (arrayList.size() != 1) {
                                arrayList.add(arrayList.get(0));
                                break;
                            }
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            } else if (hashCode2 == 119) {
                if (nextName2.equals("w")) {
                    obj = 2;
                    switch (obj) {
                        case null:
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
                            lineCapType = LineCapType.values()[jsonReader.nextInt() - 1];
                            break;
                        case 5:
                            lineJoinType = LineJoinType.values()[jsonReader.nextInt() - 1];
                            break;
                        case 6:
                            f = (float) jsonReader.nextDouble();
                            break;
                        case 7:
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                jsonReader.beginObject();
                                nextName2 = null;
                                animatableFloatValue3 = null;
                                while (jsonReader.hasNext()) {
                                    nextName = jsonReader.nextName();
                                    hashCode = nextName.hashCode();
                                    if (hashCode != 110) {
                                        if (hashCode == 118) {
                                            if (nextName.equals("v")) {
                                                hashCode = 1;
                                                if (hashCode != 0) {
                                                    nextName2 = jsonReader.nextString();
                                                } else if (hashCode != 1) {
                                                    jsonReader.skipValue();
                                                } else {
                                                    animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                                }
                                            }
                                        }
                                    } else if (nextName.equals("n")) {
                                        hashCode = 0;
                                        if (hashCode != 0) {
                                            nextName2 = jsonReader.nextString();
                                        } else if (hashCode != 1) {
                                            animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                        } else {
                                            jsonReader.skipValue();
                                        }
                                    }
                                    hashCode = -1;
                                    if (hashCode != 0) {
                                        nextName2 = jsonReader.nextString();
                                    } else if (hashCode != 1) {
                                        jsonReader.skipValue();
                                    } else {
                                        animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                    }
                                }
                                jsonReader.endObject();
                                hashCode = nextName2.hashCode();
                                if (hashCode != 100) {
                                    if (hashCode != 103) {
                                        if (hashCode == 111) {
                                            if (nextName2.equals(str2)) {
                                                hashCode = 0;
                                                if (hashCode == 0) {
                                                    if (hashCode == 1) {
                                                        if (hashCode != 2) {
                                                        }
                                                    }
                                                    arrayList.add(animatableFloatValue3);
                                                } else {
                                                    animatableFloatValue = animatableFloatValue3;
                                                }
                                            }
                                        }
                                    } else if (nextName2.equals("g")) {
                                        hashCode = 2;
                                        if (hashCode == 0) {
                                            animatableFloatValue = animatableFloatValue3;
                                        } else {
                                            if (hashCode == 1) {
                                                if (hashCode != 2) {
                                                }
                                            }
                                            arrayList.add(animatableFloatValue3);
                                        }
                                    }
                                } else if (nextName2.equals(str3)) {
                                    hashCode = 1;
                                    if (hashCode == 0) {
                                        if (hashCode == 1) {
                                            if (hashCode != 2) {
                                            }
                                        }
                                        arrayList.add(animatableFloatValue3);
                                    } else {
                                        animatableFloatValue = animatableFloatValue3;
                                    }
                                }
                                hashCode = -1;
                                if (hashCode == 0) {
                                    animatableFloatValue = animatableFloatValue3;
                                } else {
                                    if (hashCode == 1) {
                                        if (hashCode != 2) {
                                        }
                                    }
                                    arrayList.add(animatableFloatValue3);
                                }
                            }
                            jsonReader.endArray();
                            if (arrayList.size() != 1) {
                                break;
                            }
                            arrayList.add(arrayList.get(0));
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            } else if (hashCode2 == 3447) {
                if (nextName2.equals("lc")) {
                    obj = 4;
                    switch (obj) {
                        case null:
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
                            lineCapType = LineCapType.values()[jsonReader.nextInt() - 1];
                            break;
                        case 5:
                            lineJoinType = LineJoinType.values()[jsonReader.nextInt() - 1];
                            break;
                        case 6:
                            f = (float) jsonReader.nextDouble();
                            break;
                        case 7:
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                jsonReader.beginObject();
                                nextName2 = null;
                                animatableFloatValue3 = null;
                                while (jsonReader.hasNext()) {
                                    nextName = jsonReader.nextName();
                                    hashCode = nextName.hashCode();
                                    if (hashCode != 110) {
                                        if (nextName.equals("n")) {
                                            hashCode = 0;
                                            if (hashCode != 0) {
                                                nextName2 = jsonReader.nextString();
                                            } else if (hashCode != 1) {
                                                animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                            } else {
                                                jsonReader.skipValue();
                                            }
                                        }
                                    } else if (hashCode == 118) {
                                        if (nextName.equals("v")) {
                                            hashCode = 1;
                                            if (hashCode != 0) {
                                                nextName2 = jsonReader.nextString();
                                            } else if (hashCode != 1) {
                                                jsonReader.skipValue();
                                            } else {
                                                animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                            }
                                        }
                                    }
                                    hashCode = -1;
                                    if (hashCode != 0) {
                                        nextName2 = jsonReader.nextString();
                                    } else if (hashCode != 1) {
                                        animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                hashCode = nextName2.hashCode();
                                if (hashCode != 100) {
                                    if (nextName2.equals(str3)) {
                                        hashCode = 1;
                                        if (hashCode == 0) {
                                            if (hashCode == 1) {
                                                if (hashCode != 2) {
                                                }
                                            }
                                            arrayList.add(animatableFloatValue3);
                                        } else {
                                            animatableFloatValue = animatableFloatValue3;
                                        }
                                    }
                                } else if (hashCode != 103) {
                                    if (nextName2.equals("g")) {
                                        hashCode = 2;
                                        if (hashCode == 0) {
                                            animatableFloatValue = animatableFloatValue3;
                                        } else {
                                            if (hashCode == 1) {
                                                if (hashCode != 2) {
                                                }
                                            }
                                            arrayList.add(animatableFloatValue3);
                                        }
                                    }
                                } else if (hashCode == 111) {
                                    if (nextName2.equals(str2)) {
                                        hashCode = 0;
                                        if (hashCode == 0) {
                                            if (hashCode == 1) {
                                                if (hashCode != 2) {
                                                }
                                            }
                                            arrayList.add(animatableFloatValue3);
                                        } else {
                                            animatableFloatValue = animatableFloatValue3;
                                        }
                                    }
                                }
                                hashCode = -1;
                                if (hashCode == 0) {
                                    animatableFloatValue = animatableFloatValue3;
                                } else {
                                    if (hashCode == 1) {
                                        if (hashCode != 2) {
                                        }
                                    }
                                    arrayList.add(animatableFloatValue3);
                                }
                            }
                            jsonReader.endArray();
                            if (arrayList.size() != 1) {
                                arrayList.add(arrayList.get(0));
                                break;
                            }
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            } else if (hashCode2 == 3454) {
                if (nextName2.equals("lj")) {
                    obj = 5;
                    switch (obj) {
                        case null:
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
                            lineCapType = LineCapType.values()[jsonReader.nextInt() - 1];
                            break;
                        case 5:
                            lineJoinType = LineJoinType.values()[jsonReader.nextInt() - 1];
                            break;
                        case 6:
                            f = (float) jsonReader.nextDouble();
                            break;
                        case 7:
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                jsonReader.beginObject();
                                nextName2 = null;
                                animatableFloatValue3 = null;
                                while (jsonReader.hasNext()) {
                                    nextName = jsonReader.nextName();
                                    hashCode = nextName.hashCode();
                                    if (hashCode != 110) {
                                        if (hashCode == 118) {
                                            if (nextName.equals("v")) {
                                                hashCode = 1;
                                                if (hashCode != 0) {
                                                    nextName2 = jsonReader.nextString();
                                                } else if (hashCode != 1) {
                                                    jsonReader.skipValue();
                                                } else {
                                                    animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                                }
                                            }
                                        }
                                    } else if (nextName.equals("n")) {
                                        hashCode = 0;
                                        if (hashCode != 0) {
                                            nextName2 = jsonReader.nextString();
                                        } else if (hashCode != 1) {
                                            animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                        } else {
                                            jsonReader.skipValue();
                                        }
                                    }
                                    hashCode = -1;
                                    if (hashCode != 0) {
                                        nextName2 = jsonReader.nextString();
                                    } else if (hashCode != 1) {
                                        jsonReader.skipValue();
                                    } else {
                                        animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                    }
                                }
                                jsonReader.endObject();
                                hashCode = nextName2.hashCode();
                                if (hashCode != 100) {
                                    if (hashCode != 103) {
                                        if (hashCode == 111) {
                                            if (nextName2.equals(str2)) {
                                                hashCode = 0;
                                                if (hashCode == 0) {
                                                    if (hashCode == 1) {
                                                        if (hashCode != 2) {
                                                        }
                                                    }
                                                    arrayList.add(animatableFloatValue3);
                                                } else {
                                                    animatableFloatValue = animatableFloatValue3;
                                                }
                                            }
                                        }
                                    } else if (nextName2.equals("g")) {
                                        hashCode = 2;
                                        if (hashCode == 0) {
                                            animatableFloatValue = animatableFloatValue3;
                                        } else {
                                            if (hashCode == 1) {
                                                if (hashCode != 2) {
                                                }
                                            }
                                            arrayList.add(animatableFloatValue3);
                                        }
                                    }
                                } else if (nextName2.equals(str3)) {
                                    hashCode = 1;
                                    if (hashCode == 0) {
                                        if (hashCode == 1) {
                                            if (hashCode != 2) {
                                            }
                                        }
                                        arrayList.add(animatableFloatValue3);
                                    } else {
                                        animatableFloatValue = animatableFloatValue3;
                                    }
                                }
                                hashCode = -1;
                                if (hashCode == 0) {
                                    animatableFloatValue = animatableFloatValue3;
                                } else {
                                    if (hashCode == 1) {
                                        if (hashCode != 2) {
                                        }
                                    }
                                    arrayList.add(animatableFloatValue3);
                                }
                            }
                            jsonReader.endArray();
                            if (arrayList.size() != 1) {
                                break;
                            }
                            arrayList.add(arrayList.get(0));
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            } else if (hashCode2 == 3487) {
                if (nextName2.equals("ml")) {
                    obj = 6;
                    switch (obj) {
                        case null:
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
                            lineCapType = LineCapType.values()[jsonReader.nextInt() - 1];
                            break;
                        case 5:
                            lineJoinType = LineJoinType.values()[jsonReader.nextInt() - 1];
                            break;
                        case 6:
                            f = (float) jsonReader.nextDouble();
                            break;
                        case 7:
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                jsonReader.beginObject();
                                nextName2 = null;
                                animatableFloatValue3 = null;
                                while (jsonReader.hasNext()) {
                                    nextName = jsonReader.nextName();
                                    hashCode = nextName.hashCode();
                                    if (hashCode != 110) {
                                        if (nextName.equals("n")) {
                                            hashCode = 0;
                                            if (hashCode != 0) {
                                                nextName2 = jsonReader.nextString();
                                            } else if (hashCode != 1) {
                                                animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                            } else {
                                                jsonReader.skipValue();
                                            }
                                        }
                                    } else if (hashCode == 118) {
                                        if (nextName.equals("v")) {
                                            hashCode = 1;
                                            if (hashCode != 0) {
                                                nextName2 = jsonReader.nextString();
                                            } else if (hashCode != 1) {
                                                jsonReader.skipValue();
                                            } else {
                                                animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                            }
                                        }
                                    }
                                    hashCode = -1;
                                    if (hashCode != 0) {
                                        nextName2 = jsonReader.nextString();
                                    } else if (hashCode != 1) {
                                        animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                hashCode = nextName2.hashCode();
                                if (hashCode != 100) {
                                    if (nextName2.equals(str3)) {
                                        hashCode = 1;
                                        if (hashCode == 0) {
                                            if (hashCode == 1) {
                                                if (hashCode != 2) {
                                                }
                                            }
                                            arrayList.add(animatableFloatValue3);
                                        } else {
                                            animatableFloatValue = animatableFloatValue3;
                                        }
                                    }
                                } else if (hashCode != 103) {
                                    if (nextName2.equals("g")) {
                                        hashCode = 2;
                                        if (hashCode == 0) {
                                            animatableFloatValue = animatableFloatValue3;
                                        } else {
                                            if (hashCode == 1) {
                                                if (hashCode != 2) {
                                                }
                                            }
                                            arrayList.add(animatableFloatValue3);
                                        }
                                    }
                                } else if (hashCode == 111) {
                                    if (nextName2.equals(str2)) {
                                        hashCode = 0;
                                        if (hashCode == 0) {
                                            if (hashCode == 1) {
                                                if (hashCode != 2) {
                                                }
                                            }
                                            arrayList.add(animatableFloatValue3);
                                        } else {
                                            animatableFloatValue = animatableFloatValue3;
                                        }
                                    }
                                }
                                hashCode = -1;
                                if (hashCode == 0) {
                                    animatableFloatValue = animatableFloatValue3;
                                } else {
                                    if (hashCode == 1) {
                                        if (hashCode != 2) {
                                        }
                                    }
                                    arrayList.add(animatableFloatValue3);
                                }
                            }
                            jsonReader.endArray();
                            if (arrayList.size() != 1) {
                                arrayList.add(arrayList.get(0));
                                break;
                            }
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            } else if (hashCode2 == 3519) {
                if (nextName2.equals("nm")) {
                    obj = null;
                    switch (obj) {
                        case null:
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
                            lineCapType = LineCapType.values()[jsonReader.nextInt() - 1];
                            break;
                        case 5:
                            lineJoinType = LineJoinType.values()[jsonReader.nextInt() - 1];
                            break;
                        case 6:
                            f = (float) jsonReader.nextDouble();
                            break;
                        case 7:
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                jsonReader.beginObject();
                                nextName2 = null;
                                animatableFloatValue3 = null;
                                while (jsonReader.hasNext()) {
                                    nextName = jsonReader.nextName();
                                    hashCode = nextName.hashCode();
                                    if (hashCode != 110) {
                                        if (hashCode == 118) {
                                            if (nextName.equals("v")) {
                                                hashCode = 1;
                                                if (hashCode != 0) {
                                                    nextName2 = jsonReader.nextString();
                                                } else if (hashCode != 1) {
                                                    jsonReader.skipValue();
                                                } else {
                                                    animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                                }
                                            }
                                        }
                                    } else if (nextName.equals("n")) {
                                        hashCode = 0;
                                        if (hashCode != 0) {
                                            nextName2 = jsonReader.nextString();
                                        } else if (hashCode != 1) {
                                            animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                        } else {
                                            jsonReader.skipValue();
                                        }
                                    }
                                    hashCode = -1;
                                    if (hashCode != 0) {
                                        nextName2 = jsonReader.nextString();
                                    } else if (hashCode != 1) {
                                        jsonReader.skipValue();
                                    } else {
                                        animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                    }
                                }
                                jsonReader.endObject();
                                hashCode = nextName2.hashCode();
                                if (hashCode != 100) {
                                    if (hashCode != 103) {
                                        if (hashCode == 111) {
                                            if (nextName2.equals(str2)) {
                                                hashCode = 0;
                                                if (hashCode == 0) {
                                                    if (hashCode == 1) {
                                                        if (hashCode != 2) {
                                                        }
                                                    }
                                                    arrayList.add(animatableFloatValue3);
                                                } else {
                                                    animatableFloatValue = animatableFloatValue3;
                                                }
                                            }
                                        }
                                    } else if (nextName2.equals("g")) {
                                        hashCode = 2;
                                        if (hashCode == 0) {
                                            animatableFloatValue = animatableFloatValue3;
                                        } else {
                                            if (hashCode == 1) {
                                                if (hashCode != 2) {
                                                }
                                            }
                                            arrayList.add(animatableFloatValue3);
                                        }
                                    }
                                } else if (nextName2.equals(str3)) {
                                    hashCode = 1;
                                    if (hashCode == 0) {
                                        if (hashCode == 1) {
                                            if (hashCode != 2) {
                                            }
                                        }
                                        arrayList.add(animatableFloatValue3);
                                    } else {
                                        animatableFloatValue = animatableFloatValue3;
                                    }
                                }
                                hashCode = -1;
                                if (hashCode == 0) {
                                    animatableFloatValue = animatableFloatValue3;
                                } else {
                                    if (hashCode == 1) {
                                        if (hashCode != 2) {
                                        }
                                    }
                                    arrayList.add(animatableFloatValue3);
                                }
                            }
                            jsonReader.endArray();
                            if (arrayList.size() != 1) {
                                break;
                            }
                            arrayList.add(arrayList.get(0));
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
            }
            obj = -1;
            switch (obj) {
                case null:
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
                    lineCapType = LineCapType.values()[jsonReader.nextInt() - 1];
                    break;
                case 5:
                    lineJoinType = LineJoinType.values()[jsonReader.nextInt() - 1];
                    break;
                case 6:
                    f = (float) jsonReader.nextDouble();
                    break;
                case 7:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        nextName2 = null;
                        animatableFloatValue3 = null;
                        while (jsonReader.hasNext()) {
                            nextName = jsonReader.nextName();
                            hashCode = nextName.hashCode();
                            if (hashCode != 110) {
                                if (hashCode == 118) {
                                    if (nextName.equals("v")) {
                                        hashCode = 1;
                                        if (hashCode != 0) {
                                            nextName2 = jsonReader.nextString();
                                        } else if (hashCode != 1) {
                                            jsonReader.skipValue();
                                        } else {
                                            animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                        }
                                    }
                                }
                            } else if (nextName.equals("n")) {
                                hashCode = 0;
                                if (hashCode != 0) {
                                    nextName2 = jsonReader.nextString();
                                } else if (hashCode != 1) {
                                    animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                                } else {
                                    jsonReader.skipValue();
                                }
                            }
                            hashCode = -1;
                            if (hashCode != 0) {
                                nextName2 = jsonReader.nextString();
                            } else if (hashCode != 1) {
                                jsonReader.skipValue();
                            } else {
                                animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                            }
                        }
                        jsonReader.endObject();
                        hashCode = nextName2.hashCode();
                        if (hashCode != 100) {
                            if (hashCode != 103) {
                                if (hashCode == 111) {
                                    if (nextName2.equals(str2)) {
                                        hashCode = 0;
                                        if (hashCode == 0) {
                                            if (hashCode == 1) {
                                                if (hashCode != 2) {
                                                }
                                            }
                                            arrayList.add(animatableFloatValue3);
                                        } else {
                                            animatableFloatValue = animatableFloatValue3;
                                        }
                                    }
                                }
                            } else if (nextName2.equals("g")) {
                                hashCode = 2;
                                if (hashCode == 0) {
                                    animatableFloatValue = animatableFloatValue3;
                                } else {
                                    if (hashCode == 1) {
                                        if (hashCode != 2) {
                                        }
                                    }
                                    arrayList.add(animatableFloatValue3);
                                }
                            }
                        } else if (nextName2.equals(str3)) {
                            hashCode = 1;
                            if (hashCode == 0) {
                                if (hashCode == 1) {
                                    if (hashCode != 2) {
                                    }
                                }
                                arrayList.add(animatableFloatValue3);
                            } else {
                                animatableFloatValue = animatableFloatValue3;
                            }
                        }
                        hashCode = -1;
                        if (hashCode == 0) {
                            animatableFloatValue = animatableFloatValue3;
                        } else {
                            if (hashCode == 1) {
                                if (hashCode != 2) {
                                }
                            }
                            arrayList.add(animatableFloatValue3);
                        }
                    }
                    jsonReader.endArray();
                    if (arrayList.size() != 1) {
                        break;
                    }
                    arrayList.add(arrayList.get(0));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new ShapeStroke(str, animatableFloatValue, arrayList, animatableColorValue, animatableIntegerValue, animatableFloatValue2, lineCapType, lineJoinType, f);
    }
}
