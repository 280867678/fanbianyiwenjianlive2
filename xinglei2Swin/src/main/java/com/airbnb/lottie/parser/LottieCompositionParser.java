package com.airbnb.lottie.parser;

import android.util.JsonReader;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.model.layer.Layer.LayerType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.seamless.xhtml.XHTMLElement;

public class LottieCompositionParser {
    private LottieCompositionParser() {
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.airbnb.lottie.LottieComposition parse(android.util.JsonReader r26) throws java.io.IOException {
        /*
        r0 = r26;
        r1 = com.airbnb.lottie.utils.Utils.dpScale();
        r8 = new androidx.collection.LongSparseArray;
        r8.<init>();
        r7 = new java.util.ArrayList;
        r7.<init>();
        r9 = new java.util.HashMap;
        r9.<init>();
        r10 = new java.util.HashMap;
        r10.<init>();
        r12 = new java.util.HashMap;
        r12.<init>();
        r11 = new androidx.collection.SparseArrayCompat;
        r11.<init>();
        r13 = new com.airbnb.lottie.LottieComposition;
        r13.<init>();
        r26.beginObject();
        r2 = 0;
        r2 = 0;
        r4 = 0;
        r5 = 0;
        r6 = 0;
        r14 = 0;
    L_0x0032:
        r15 = r26.hasNext();
        if (r15 == 0) goto L_0x0133;
    L_0x0038:
        r15 = r26.nextName();
        r16 = -1;
        r17 = r15.hashCode();
        r18 = 2;
        r19 = 1;
        switch(r17) {
            case -1408207997: goto L_0x00a9;
            case -1109732030: goto L_0x009f;
            case 104: goto L_0x0095;
            case 118: goto L_0x008a;
            case 119: goto L_0x007f;
            case 3276: goto L_0x0075;
            case 3367: goto L_0x006b;
            case 3553: goto L_0x0061;
            case 94623709: goto L_0x0056;
            case 97615364: goto L_0x004b;
            default: goto L_0x0049;
        };
    L_0x0049:
        goto L_0x00b3;
    L_0x004b:
        r3 = "fonts";
        r3 = r15.equals(r3);
        if (r3 == 0) goto L_0x00b3;
    L_0x0053:
        r3 = 8;
        goto L_0x00b4;
    L_0x0056:
        r3 = "chars";
        r3 = r15.equals(r3);
        if (r3 == 0) goto L_0x00b3;
    L_0x005e:
        r3 = 9;
        goto L_0x00b4;
    L_0x0061:
        r3 = "op";
        r3 = r15.equals(r3);
        if (r3 == 0) goto L_0x00b3;
    L_0x0069:
        r3 = 3;
        goto L_0x00b4;
    L_0x006b:
        r3 = "ip";
        r3 = r15.equals(r3);
        if (r3 == 0) goto L_0x00b3;
    L_0x0073:
        r3 = 2;
        goto L_0x00b4;
    L_0x0075:
        r3 = "fr";
        r3 = r15.equals(r3);
        if (r3 == 0) goto L_0x00b3;
    L_0x007d:
        r3 = 4;
        goto L_0x00b4;
    L_0x007f:
        r3 = "w";
        r3 = r15.equals(r3);
        if (r3 == 0) goto L_0x00b3;
    L_0x0088:
        r3 = 0;
        goto L_0x00b4;
    L_0x008a:
        r3 = "v";
        r3 = r15.equals(r3);
        if (r3 == 0) goto L_0x00b3;
    L_0x0093:
        r3 = 5;
        goto L_0x00b4;
    L_0x0095:
        r3 = "h";
        r3 = r15.equals(r3);
        if (r3 == 0) goto L_0x00b3;
    L_0x009d:
        r3 = 1;
        goto L_0x00b4;
    L_0x009f:
        r3 = "layers";
        r3 = r15.equals(r3);
        if (r3 == 0) goto L_0x00b3;
    L_0x00a7:
        r3 = 6;
        goto L_0x00b4;
    L_0x00a9:
        r3 = "assets";
        r3 = r15.equals(r3);
        if (r3 == 0) goto L_0x00b3;
    L_0x00b1:
        r3 = 7;
        goto L_0x00b4;
    L_0x00b3:
        r3 = -1;
    L_0x00b4:
        switch(r3) {
            case 0: goto L_0x0127;
            case 1: goto L_0x011e;
            case 2: goto L_0x0115;
            case 3: goto L_0x0107;
            case 4: goto L_0x00fe;
            case 5: goto L_0x00cf;
            case 6: goto L_0x00cb;
            case 7: goto L_0x00c7;
            case 8: goto L_0x00c3;
            case 9: goto L_0x00bf;
            default: goto L_0x00b7;
        };
    L_0x00b7:
        r16 = r11;
        r15 = r12;
        r26.skipValue();
        goto L_0x012e;
    L_0x00bf:
        parseChars(r0, r13, r11);
        goto L_0x0103;
    L_0x00c3:
        parseFonts(r0, r12);
        goto L_0x0103;
    L_0x00c7:
        parseAssets(r0, r13, r9, r10);
        goto L_0x0103;
    L_0x00cb:
        parseLayers(r0, r13, r7, r8);
        goto L_0x0103;
    L_0x00cf:
        r3 = r26.nextString();
        r15 = "\\.";
        r3 = r3.split(r15);
        r15 = 0;
        r16 = r3[r15];
        r20 = java.lang.Integer.parseInt(r16);
        r15 = r3[r19];
        r21 = java.lang.Integer.parseInt(r15);
        r3 = r3[r18];
        r22 = java.lang.Integer.parseInt(r3);
        r23 = 4;
        r24 = 4;
        r25 = 0;
        r3 = com.airbnb.lottie.utils.Utils.isAtLeastVersion(r20, r21, r22, r23, r24, r25);
        if (r3 != 0) goto L_0x0103;
    L_0x00f8:
        r3 = "Lottie only supports bodymovin >= 4.4.0";
        r13.addWarning(r3);
        goto L_0x0103;
    L_0x00fe:
        r14 = r26.nextDouble();
        r14 = (float) r14;
    L_0x0103:
        r16 = r11;
        r15 = r12;
        goto L_0x012e;
    L_0x0107:
        r16 = r11;
        r15 = r12;
        r11 = r26.nextDouble();
        r3 = (float) r11;
        r6 = 1008981770; // 0x3c23d70a float:0.01 double:4.9850323E-315;
        r6 = r3 - r6;
        goto L_0x012e;
    L_0x0115:
        r16 = r11;
        r15 = r12;
        r11 = r26.nextDouble();
        r5 = (float) r11;
        goto L_0x012e;
    L_0x011e:
        r16 = r11;
        r15 = r12;
        r3 = r26.nextInt();
        r4 = r3;
        goto L_0x012e;
    L_0x0127:
        r16 = r11;
        r15 = r12;
        r2 = r26.nextInt();
    L_0x012e:
        r12 = r15;
        r11 = r16;
        goto L_0x0032;
    L_0x0133:
        r16 = r11;
        r15 = r12;
        r26.endObject();
        r0 = (float) r2;
        r0 = r0 * r1;
        r0 = (int) r0;
        r2 = (float) r4;
        r2 = r2 * r1;
        r1 = (int) r2;
        r3 = new android.graphics.Rect;
        r2 = 0;
        r3.<init>(r2, r2, r0, r1);
        r2 = r13;
        r4 = r5;
        r5 = r6;
        r6 = r14;
        r2.init(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
        return r13;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.LottieCompositionParser.parse(android.util.JsonReader):com.airbnb.lottie.LottieComposition");
    }

    private static void parseLayers(JsonReader jsonReader, LottieComposition lottieComposition, List<Layer> list, LongSparseArray<Layer> longSparseArray) throws IOException {
        jsonReader.beginArray();
        int i = 0;
        while (jsonReader.hasNext()) {
            Layer parse = LayerParser.parse(jsonReader, lottieComposition);
            if (parse.getLayerType() == LayerType.Image) {
                i++;
            }
            list.add(parse);
            longSparseArray.put(parse.getId(), parse);
            if (i > 4) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("You have ");
                stringBuilder.append(i);
                stringBuilder.append(" images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                L.warn(stringBuilder.toString());
            }
        }
        jsonReader.endArray();
    }

    private static void parseAssets(JsonReader jsonReader, LottieComposition lottieComposition, Map<String, List<Layer>> map, Map<String, LottieImageAsset> map2) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            List arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.beginObject();
            String str = null;
            String str2 = str;
            String str3 = str2;
            int i = 0;
            int i2 = 0;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                int i3 = -1;
                int hashCode = nextName.hashCode();
                if (hashCode != -1109732030) {
                    if (hashCode != 104) {
                        if (hashCode != 112) {
                            if (hashCode != 117) {
                                if (hashCode != 119) {
                                    if (hashCode == 3355) {
                                        if (nextName.equals("id")) {
                                            i3 = 0;
                                        }
                                    }
                                } else if (nextName.equals("w")) {
                                    i3 = 2;
                                }
                            } else if (nextName.equals("u")) {
                                i3 = 5;
                            }
                        } else if (nextName.equals("p")) {
                            i3 = 4;
                        }
                    } else if (nextName.equals(XHTMLElement.XPATH_PREFIX)) {
                        i3 = 3;
                    }
                } else if (nextName.equals("layers")) {
                    i3 = 1;
                }
                if (i3 == 0) {
                    str = jsonReader.nextString();
                } else if (i3 == 1) {
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        Layer parse = LayerParser.parse(jsonReader, lottieComposition);
                        longSparseArray.put(parse.getId(), parse);
                        arrayList.add(parse);
                    }
                    jsonReader.endArray();
                } else if (i3 == 2) {
                    i = jsonReader.nextInt();
                } else if (i3 == 3) {
                    i2 = jsonReader.nextInt();
                } else if (i3 == 4) {
                    str2 = jsonReader.nextString();
                } else if (i3 != 5) {
                    jsonReader.skipValue();
                } else {
                    str3 = jsonReader.nextString();
                }
            }
            jsonReader.endObject();
            if (str2 != null) {
                LottieImageAsset lottieImageAsset = new LottieImageAsset(i, i2, str, str2, str3);
                map2.put(lottieImageAsset.getId(), lottieImageAsset);
                Map<String, List<Layer>> map3 = map;
            } else {
                Map<String, LottieImageAsset> map4 = map2;
                map.put(str, arrayList);
            }
        }
        jsonReader.endArray();
    }

    private static void parseFonts(JsonReader jsonReader, Map<String, Font> map) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            Object obj = -1;
            if (nextName.hashCode() == 3322014) {
                if (nextName.equals("list")) {
                    obj = null;
                }
            }
            if (obj != null) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    Font parse = FontParser.parse(jsonReader);
                    map.put(parse.getName(), parse);
                }
                jsonReader.endArray();
            }
        }
        jsonReader.endObject();
    }

    private static void parseChars(JsonReader jsonReader, LottieComposition lottieComposition, SparseArrayCompat<FontCharacter> sparseArrayCompat) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            FontCharacter parse = FontCharacterParser.parse(jsonReader, lottieComposition);
            sparseArrayCompat.put(parse.hashCode(), parse);
        }
        jsonReader.endArray();
    }
}
