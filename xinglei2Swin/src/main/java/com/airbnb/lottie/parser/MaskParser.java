package com.airbnb.lottie.parser;

import android.util.JsonReader;
import android.util.Log;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.content.Mask.MaskMode;
import java.io.IOException;

class MaskParser {
    private MaskParser() {
    }

    static Mask parse(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        jsonReader.beginObject();
        MaskMode maskMode = null;
        AnimatableShapeValue animatableShapeValue = null;
        AnimatableIntegerValue animatableIntegerValue = animatableShapeValue;
        while (jsonReader.hasNext()) {
            Object obj;
            String nextString;
            StringBuilder stringBuilder;
            String nextName = jsonReader.nextName();
            int hashCode = nextName.hashCode();
            Object obj2 = null;
            if (hashCode != 111) {
                if (hashCode != 3588) {
                    if (hashCode == 3357091) {
                        if (nextName.equals("mode")) {
                            obj = null;
                            if (obj == null) {
                                nextString = jsonReader.nextString();
                                hashCode = nextString.hashCode();
                                if (hashCode == 97) {
                                    if (hashCode == 105) {
                                        if (hashCode == 115) {
                                            if (nextString.equals("s")) {
                                                obj2 = 1;
                                                if (obj2 == null) {
                                                    maskMode = MaskMode.MaskModeAdd;
                                                } else if (obj2 == 1) {
                                                    maskMode = MaskMode.MaskModeSubtract;
                                                } else if (obj2 == 2) {
                                                    stringBuilder = new StringBuilder();
                                                    stringBuilder.append("Unknown mask mode ");
                                                    stringBuilder.append(nextName);
                                                    stringBuilder.append(". Defaulting to Add.");
                                                    Log.w(L.TAG, stringBuilder.toString());
                                                    maskMode = MaskMode.MaskModeAdd;
                                                } else {
                                                    lottieComposition.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                                    maskMode = MaskMode.MaskModeIntersect;
                                                }
                                            }
                                        }
                                    } else if (nextString.equals("i")) {
                                        obj2 = 2;
                                        if (obj2 == null) {
                                            maskMode = MaskMode.MaskModeAdd;
                                        } else if (obj2 == 1) {
                                            maskMode = MaskMode.MaskModeSubtract;
                                        } else if (obj2 == 2) {
                                            lottieComposition.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                            maskMode = MaskMode.MaskModeIntersect;
                                        } else {
                                            stringBuilder = new StringBuilder();
                                            stringBuilder.append("Unknown mask mode ");
                                            stringBuilder.append(nextName);
                                            stringBuilder.append(". Defaulting to Add.");
                                            Log.w(L.TAG, stringBuilder.toString());
                                            maskMode = MaskMode.MaskModeAdd;
                                        }
                                    }
                                } else if (nextString.equals("a")) {
                                    if (obj2 == null) {
                                        maskMode = MaskMode.MaskModeAdd;
                                    } else if (obj2 == 1) {
                                        maskMode = MaskMode.MaskModeSubtract;
                                    } else if (obj2 == 2) {
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append("Unknown mask mode ");
                                        stringBuilder.append(nextName);
                                        stringBuilder.append(". Defaulting to Add.");
                                        Log.w(L.TAG, stringBuilder.toString());
                                        maskMode = MaskMode.MaskModeAdd;
                                    } else {
                                        lottieComposition.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                        maskMode = MaskMode.MaskModeIntersect;
                                    }
                                }
                                obj2 = -1;
                                if (obj2 == null) {
                                    maskMode = MaskMode.MaskModeAdd;
                                } else if (obj2 == 1) {
                                    maskMode = MaskMode.MaskModeSubtract;
                                } else if (obj2 == 2) {
                                    lottieComposition.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                    maskMode = MaskMode.MaskModeIntersect;
                                } else {
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append("Unknown mask mode ");
                                    stringBuilder.append(nextName);
                                    stringBuilder.append(". Defaulting to Add.");
                                    Log.w(L.TAG, stringBuilder.toString());
                                    maskMode = MaskMode.MaskModeAdd;
                                }
                            } else if (obj == 1) {
                                animatableShapeValue = AnimatableValueParser.parseShapeData(jsonReader, lottieComposition);
                            } else if (obj == 2) {
                                jsonReader.skipValue();
                            } else {
                                animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                            }
                        }
                    }
                } else if (nextName.equals("pt")) {
                    obj = 1;
                    if (obj == null) {
                        nextString = jsonReader.nextString();
                        hashCode = nextString.hashCode();
                        if (hashCode == 97) {
                            if (nextString.equals("a")) {
                                if (obj2 == null) {
                                    maskMode = MaskMode.MaskModeAdd;
                                } else if (obj2 == 1) {
                                    maskMode = MaskMode.MaskModeSubtract;
                                } else if (obj2 == 2) {
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append("Unknown mask mode ");
                                    stringBuilder.append(nextName);
                                    stringBuilder.append(". Defaulting to Add.");
                                    Log.w(L.TAG, stringBuilder.toString());
                                    maskMode = MaskMode.MaskModeAdd;
                                } else {
                                    lottieComposition.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                    maskMode = MaskMode.MaskModeIntersect;
                                }
                            }
                        } else if (hashCode == 105) {
                            if (nextString.equals("i")) {
                                obj2 = 2;
                                if (obj2 == null) {
                                    maskMode = MaskMode.MaskModeAdd;
                                } else if (obj2 == 1) {
                                    maskMode = MaskMode.MaskModeSubtract;
                                } else if (obj2 == 2) {
                                    lottieComposition.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                    maskMode = MaskMode.MaskModeIntersect;
                                } else {
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append("Unknown mask mode ");
                                    stringBuilder.append(nextName);
                                    stringBuilder.append(". Defaulting to Add.");
                                    Log.w(L.TAG, stringBuilder.toString());
                                    maskMode = MaskMode.MaskModeAdd;
                                }
                            }
                        } else if (hashCode == 115) {
                            if (nextString.equals("s")) {
                                obj2 = 1;
                                if (obj2 == null) {
                                    maskMode = MaskMode.MaskModeAdd;
                                } else if (obj2 == 1) {
                                    maskMode = MaskMode.MaskModeSubtract;
                                } else if (obj2 == 2) {
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append("Unknown mask mode ");
                                    stringBuilder.append(nextName);
                                    stringBuilder.append(". Defaulting to Add.");
                                    Log.w(L.TAG, stringBuilder.toString());
                                    maskMode = MaskMode.MaskModeAdd;
                                } else {
                                    lottieComposition.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                    maskMode = MaskMode.MaskModeIntersect;
                                }
                            }
                        }
                        obj2 = -1;
                        if (obj2 == null) {
                            maskMode = MaskMode.MaskModeAdd;
                        } else if (obj2 == 1) {
                            maskMode = MaskMode.MaskModeSubtract;
                        } else if (obj2 == 2) {
                            lottieComposition.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            maskMode = MaskMode.MaskModeIntersect;
                        } else {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Unknown mask mode ");
                            stringBuilder.append(nextName);
                            stringBuilder.append(". Defaulting to Add.");
                            Log.w(L.TAG, stringBuilder.toString());
                            maskMode = MaskMode.MaskModeAdd;
                        }
                    } else if (obj == 1) {
                        animatableShapeValue = AnimatableValueParser.parseShapeData(jsonReader, lottieComposition);
                    } else if (obj == 2) {
                        animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                    } else {
                        jsonReader.skipValue();
                    }
                }
            } else if (nextName.equals("o")) {
                obj = 2;
                if (obj == null) {
                    nextString = jsonReader.nextString();
                    hashCode = nextString.hashCode();
                    if (hashCode == 97) {
                        if (hashCode == 105) {
                            if (hashCode == 115) {
                                if (nextString.equals("s")) {
                                    obj2 = 1;
                                    if (obj2 == null) {
                                        maskMode = MaskMode.MaskModeAdd;
                                    } else if (obj2 == 1) {
                                        maskMode = MaskMode.MaskModeSubtract;
                                    } else if (obj2 == 2) {
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append("Unknown mask mode ");
                                        stringBuilder.append(nextName);
                                        stringBuilder.append(". Defaulting to Add.");
                                        Log.w(L.TAG, stringBuilder.toString());
                                        maskMode = MaskMode.MaskModeAdd;
                                    } else {
                                        lottieComposition.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                        maskMode = MaskMode.MaskModeIntersect;
                                    }
                                }
                            }
                        } else if (nextString.equals("i")) {
                            obj2 = 2;
                            if (obj2 == null) {
                                maskMode = MaskMode.MaskModeAdd;
                            } else if (obj2 == 1) {
                                maskMode = MaskMode.MaskModeSubtract;
                            } else if (obj2 == 2) {
                                lottieComposition.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                maskMode = MaskMode.MaskModeIntersect;
                            } else {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("Unknown mask mode ");
                                stringBuilder.append(nextName);
                                stringBuilder.append(". Defaulting to Add.");
                                Log.w(L.TAG, stringBuilder.toString());
                                maskMode = MaskMode.MaskModeAdd;
                            }
                        }
                    } else if (nextString.equals("a")) {
                        if (obj2 == null) {
                            maskMode = MaskMode.MaskModeAdd;
                        } else if (obj2 == 1) {
                            maskMode = MaskMode.MaskModeSubtract;
                        } else if (obj2 == 2) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Unknown mask mode ");
                            stringBuilder.append(nextName);
                            stringBuilder.append(". Defaulting to Add.");
                            Log.w(L.TAG, stringBuilder.toString());
                            maskMode = MaskMode.MaskModeAdd;
                        } else {
                            lottieComposition.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            maskMode = MaskMode.MaskModeIntersect;
                        }
                    }
                    obj2 = -1;
                    if (obj2 == null) {
                        maskMode = MaskMode.MaskModeAdd;
                    } else if (obj2 == 1) {
                        maskMode = MaskMode.MaskModeSubtract;
                    } else if (obj2 == 2) {
                        lottieComposition.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                        maskMode = MaskMode.MaskModeIntersect;
                    } else {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Unknown mask mode ");
                        stringBuilder.append(nextName);
                        stringBuilder.append(". Defaulting to Add.");
                        Log.w(L.TAG, stringBuilder.toString());
                        maskMode = MaskMode.MaskModeAdd;
                    }
                } else if (obj == 1) {
                    animatableShapeValue = AnimatableValueParser.parseShapeData(jsonReader, lottieComposition);
                } else if (obj == 2) {
                    jsonReader.skipValue();
                } else {
                    animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                }
            }
            obj = -1;
            if (obj == null) {
                nextString = jsonReader.nextString();
                hashCode = nextString.hashCode();
                if (hashCode == 97) {
                    if (nextString.equals("a")) {
                        if (obj2 == null) {
                            maskMode = MaskMode.MaskModeAdd;
                        } else if (obj2 == 1) {
                            maskMode = MaskMode.MaskModeSubtract;
                        } else if (obj2 == 2) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Unknown mask mode ");
                            stringBuilder.append(nextName);
                            stringBuilder.append(". Defaulting to Add.");
                            Log.w(L.TAG, stringBuilder.toString());
                            maskMode = MaskMode.MaskModeAdd;
                        } else {
                            lottieComposition.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            maskMode = MaskMode.MaskModeIntersect;
                        }
                    }
                } else if (hashCode == 105) {
                    if (nextString.equals("i")) {
                        obj2 = 2;
                        if (obj2 == null) {
                            maskMode = MaskMode.MaskModeAdd;
                        } else if (obj2 == 1) {
                            maskMode = MaskMode.MaskModeSubtract;
                        } else if (obj2 == 2) {
                            lottieComposition.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            maskMode = MaskMode.MaskModeIntersect;
                        } else {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Unknown mask mode ");
                            stringBuilder.append(nextName);
                            stringBuilder.append(". Defaulting to Add.");
                            Log.w(L.TAG, stringBuilder.toString());
                            maskMode = MaskMode.MaskModeAdd;
                        }
                    }
                } else if (hashCode == 115) {
                    if (nextString.equals("s")) {
                        obj2 = 1;
                        if (obj2 == null) {
                            maskMode = MaskMode.MaskModeAdd;
                        } else if (obj2 == 1) {
                            maskMode = MaskMode.MaskModeSubtract;
                        } else if (obj2 == 2) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Unknown mask mode ");
                            stringBuilder.append(nextName);
                            stringBuilder.append(". Defaulting to Add.");
                            Log.w(L.TAG, stringBuilder.toString());
                            maskMode = MaskMode.MaskModeAdd;
                        } else {
                            lottieComposition.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            maskMode = MaskMode.MaskModeIntersect;
                        }
                    }
                }
                obj2 = -1;
                if (obj2 == null) {
                    maskMode = MaskMode.MaskModeAdd;
                } else if (obj2 == 1) {
                    maskMode = MaskMode.MaskModeSubtract;
                } else if (obj2 == 2) {
                    lottieComposition.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                    maskMode = MaskMode.MaskModeIntersect;
                } else {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Unknown mask mode ");
                    stringBuilder.append(nextName);
                    stringBuilder.append(". Defaulting to Add.");
                    Log.w(L.TAG, stringBuilder.toString());
                    maskMode = MaskMode.MaskModeAdd;
                }
            } else if (obj == 1) {
                animatableShapeValue = AnimatableValueParser.parseShapeData(jsonReader, lottieComposition);
            } else if (obj == 2) {
                animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return new Mask(maskMode, animatableShapeValue, animatableIntegerValue);
    }
}
