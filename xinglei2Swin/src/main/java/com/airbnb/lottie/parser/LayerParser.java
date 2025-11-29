package com.airbnb.lottie.parser;

import android.graphics.Rect;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.model.layer.Layer.LayerType;
import com.airbnb.lottie.model.layer.Layer.MatteType;
import java.util.Collections;
import java.util.List;

public class LayerParser {
    private LayerParser() {
    }

    public static Layer parse(LottieComposition lottieComposition) {
        LottieComposition lottieComposition2 = lottieComposition;
        Rect bounds = lottieComposition.getBounds();
        List emptyList = Collections.emptyList();
        LayerType layerType = LayerType.PreComp;
        List emptyList2 = Collections.emptyList();
        AnimatableTransform animatableTransform = r4;
        AnimatableTransform animatableTransform2 = new AnimatableTransform();
        return new Layer(emptyList, lottieComposition2, "__container", -1, layerType, -1, null, emptyList2, animatableTransform, 0, 0, 0, 0.0f, 0.0f, bounds.width(), bounds.height(), null, null, Collections.emptyList(), MatteType.None, null);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.airbnb.lottie.model.layer.Layer parse(android.util.JsonReader r38, com.airbnb.lottie.LottieComposition r39) throws java.io.IOException {
        /*
        r7 = r39;
        r0 = com.airbnb.lottie.model.layer.Layer.MatteType.None;
        r10 = new java.util.ArrayList;
        r10.<init>();
        r8 = new java.util.ArrayList;
        r8.<init>();
        r38.beginObject();
        r1 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r9 = java.lang.Float.valueOf(r1);
        r2 = 0;
        r11 = 0;
        r12 = java.lang.Float.valueOf(r11);
        r3 = 0;
        r4 = "UNSET";
        r5 = 0;
        r13 = -1;
        r28 = r0;
        r16 = r2;
        r17 = r16;
        r29 = r17;
        r30 = r29;
        r31 = r30;
        r32 = r31;
        r18 = r5;
        r25 = r13;
        r0 = 0;
        r1 = 0;
        r15 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r20 = 0;
        r21 = 0;
        r22 = 0;
        r23 = 0;
        r24 = 0;
        r27 = 0;
        r14 = r32;
        r13 = r4;
    L_0x0049:
        r2 = r38.hasNext();
        if (r2 == 0) goto L_0x032d;
    L_0x004f:
        r2 = r38.nextName();
        r4 = r2.hashCode();
        r5 = "nm";
        r6 = 1;
        r33 = -1;
        switch(r4) {
            case -995424086: goto L_0x014d;
            case -903568142: goto L_0x0142;
            case 104: goto L_0x0137;
            case 116: goto L_0x012c;
            case 119: goto L_0x0120;
            case 3177: goto L_0x0115;
            case 3233: goto L_0x010a;
            case 3367: goto L_0x00ff;
            case 3432: goto L_0x00f4;
            case 3519: goto L_0x00eb;
            case 3553: goto L_0x00df;
            case 3664: goto L_0x00d4;
            case 3669: goto L_0x00c9;
            case 3679: goto L_0x00bd;
            case 3681: goto L_0x00b1;
            case 3684: goto L_0x00a6;
            case 3705: goto L_0x009a;
            case 3712: goto L_0x008e;
            case 3717: goto L_0x0083;
            case 104415: goto L_0x0078;
            case 108390670: goto L_0x006d;
            case 1441620890: goto L_0x0061;
            default: goto L_0x005f;
        };
    L_0x005f:
        goto L_0x0157;
    L_0x0061:
        r4 = "masksProperties";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x0069:
        r2 = 10;
        goto L_0x0158;
    L_0x006d:
        r4 = "refId";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x0075:
        r2 = 2;
        goto L_0x0158;
    L_0x0078:
        r4 = "ind";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x0080:
        r2 = 1;
        goto L_0x0158;
    L_0x0083:
        r4 = "ty";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x008b:
        r2 = 3;
        goto L_0x0158;
    L_0x008e:
        r4 = "tt";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x0096:
        r2 = 9;
        goto L_0x0158;
    L_0x009a:
        r4 = "tm";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x00a2:
        r2 = 20;
        goto L_0x0158;
    L_0x00a6:
        r4 = "sw";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x00ae:
        r2 = 5;
        goto L_0x0158;
    L_0x00b1:
        r4 = "st";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x00b9:
        r2 = 15;
        goto L_0x0158;
    L_0x00bd:
        r4 = "sr";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x00c5:
        r2 = 14;
        goto L_0x0158;
    L_0x00c9:
        r4 = "sh";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x00d1:
        r2 = 6;
        goto L_0x0158;
    L_0x00d4:
        r4 = "sc";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x00dc:
        r2 = 7;
        goto L_0x0158;
    L_0x00df:
        r4 = "op";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x00e7:
        r2 = 19;
        goto L_0x0158;
    L_0x00eb:
        r2 = r2.equals(r5);
        if (r2 == 0) goto L_0x0157;
    L_0x00f1:
        r2 = 0;
        goto L_0x0158;
    L_0x00f4:
        r4 = "ks";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x00fc:
        r2 = 8;
        goto L_0x0158;
    L_0x00ff:
        r4 = "ip";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x0107:
        r2 = 18;
        goto L_0x0158;
    L_0x010a:
        r4 = "ef";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x0112:
        r2 = 13;
        goto L_0x0158;
    L_0x0115:
        r4 = "cl";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x011d:
        r2 = 21;
        goto L_0x0158;
    L_0x0120:
        r4 = "w";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x0129:
        r2 = 16;
        goto L_0x0158;
    L_0x012c:
        r4 = "t";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x0134:
        r2 = 12;
        goto L_0x0158;
    L_0x0137:
        r4 = "h";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x013f:
        r2 = 17;
        goto L_0x0158;
    L_0x0142:
        r4 = "shapes";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x014a:
        r2 = 11;
        goto L_0x0158;
    L_0x014d:
        r4 = "parent";
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0157;
    L_0x0155:
        r2 = 4;
        goto L_0x0158;
    L_0x0157:
        r2 = -1;
    L_0x0158:
        switch(r2) {
            case 0: goto L_0x0323;
            case 1: goto L_0x0319;
            case 2: goto L_0x0312;
            case 3: goto L_0x02fa;
            case 4: goto L_0x02f0;
            case 5: goto L_0x02df;
            case 6: goto L_0x02ce;
            case 7: goto L_0x02c3;
            case 8: goto L_0x02bb;
            case 9: goto L_0x02ad;
            case 10: goto L_0x0295;
            case 11: goto L_0x027b;
            case 12: goto L_0x021b;
            case 13: goto L_0x01bd;
            case 14: goto L_0x01b4;
            case 15: goto L_0x01a9;
            case 16: goto L_0x0197;
            case 17: goto L_0x0185;
            case 18: goto L_0x017c;
            case 19: goto L_0x0173;
            case 20: goto L_0x016b;
            case 21: goto L_0x0162;
            default: goto L_0x015b;
        };
    L_0x015b:
        r2 = r38;
        r38.skipValue();
        goto L_0x0329;
    L_0x0162:
        r2 = r38.nextString();
        r14 = r2;
        r2 = r38;
        goto L_0x0329;
    L_0x016b:
        r2 = r38;
        r32 = com.airbnb.lottie.parser.AnimatableValueParser.parseFloat(r2, r7, r3);
        goto L_0x0329;
    L_0x0173:
        r2 = r38;
        r4 = r38.nextDouble();
        r1 = (float) r4;
        goto L_0x0329;
    L_0x017c:
        r2 = r38;
        r4 = r38.nextDouble();
        r0 = (float) r4;
        goto L_0x0329;
    L_0x0185:
        r2 = r38;
        r4 = r38.nextInt();
        r4 = (float) r4;
        r5 = com.airbnb.lottie.utils.Utils.dpScale();
        r4 = r4 * r5;
        r4 = (int) r4;
        r24 = r4;
        goto L_0x0329;
    L_0x0197:
        r2 = r38;
        r4 = r38.nextInt();
        r4 = (float) r4;
        r5 = com.airbnb.lottie.utils.Utils.dpScale();
        r4 = r4 * r5;
        r4 = (int) r4;
        r23 = r4;
        goto L_0x0329;
    L_0x01a9:
        r2 = r38;
        r4 = r38.nextDouble();
        r4 = (float) r4;
        r27 = r4;
        goto L_0x0329;
    L_0x01b4:
        r2 = r38;
        r4 = r38.nextDouble();
        r15 = (float) r4;
        goto L_0x0329;
    L_0x01bd:
        r2 = r38;
        r38.beginArray();
        r4 = new java.util.ArrayList;
        r4.<init>();
    L_0x01c7:
        r6 = r38.hasNext();
        if (r6 == 0) goto L_0x0202;
    L_0x01cd:
        r38.beginObject();
    L_0x01d0:
        r6 = r38.hasNext();
        if (r6 == 0) goto L_0x01fc;
    L_0x01d6:
        r6 = r38.nextName();
        r3 = r6.hashCode();
        r11 = 3519; // 0xdbf float:4.931E-42 double:1.7386E-320;
        if (r3 == r11) goto L_0x01e3;
    L_0x01e2:
        goto L_0x01eb;
    L_0x01e3:
        r3 = r6.equals(r5);
        if (r3 == 0) goto L_0x01eb;
    L_0x01e9:
        r3 = 0;
        goto L_0x01ec;
    L_0x01eb:
        r3 = -1;
    L_0x01ec:
        if (r3 == 0) goto L_0x01f2;
    L_0x01ee:
        r38.skipValue();
        goto L_0x01f9;
    L_0x01f2:
        r3 = r38.nextString();
        r4.add(r3);
    L_0x01f9:
        r3 = 0;
        r11 = 0;
        goto L_0x01d0;
    L_0x01fc:
        r38.endObject();
        r3 = 0;
        r11 = 0;
        goto L_0x01c7;
    L_0x0202:
        r38.endArray();
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r5 = "Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ";
        r3.append(r5);
        r3.append(r4);
        r3 = r3.toString();
        r7.addWarning(r3);
        goto L_0x0329;
    L_0x021b:
        r2 = r38;
        r38.beginObject();
    L_0x0220:
        r3 = r38.hasNext();
        if (r3 == 0) goto L_0x0276;
    L_0x0226:
        r3 = r38.nextName();
        r4 = r3.hashCode();
        r5 = 97;
        if (r4 == r5) goto L_0x0241;
    L_0x0232:
        r5 = 100;
        if (r4 == r5) goto L_0x0237;
    L_0x0236:
        goto L_0x024b;
    L_0x0237:
        r4 = "d";
        r3 = r3.equals(r4);
        if (r3 == 0) goto L_0x024b;
    L_0x023f:
        r3 = 0;
        goto L_0x024c;
    L_0x0241:
        r4 = "a";
        r3 = r3.equals(r4);
        if (r3 == 0) goto L_0x024b;
    L_0x0249:
        r3 = 1;
        goto L_0x024c;
    L_0x024b:
        r3 = -1;
    L_0x024c:
        if (r3 == 0) goto L_0x0271;
    L_0x024e:
        if (r3 == r6) goto L_0x0254;
    L_0x0250:
        r38.skipValue();
        goto L_0x0220;
    L_0x0254:
        r38.beginArray();
        r3 = r38.hasNext();
        if (r3 == 0) goto L_0x0263;
    L_0x025d:
        r3 = com.airbnb.lottie.parser.AnimatableTextPropertiesParser.parse(r38, r39);
        r31 = r3;
    L_0x0263:
        r3 = r38.hasNext();
        if (r3 == 0) goto L_0x026d;
    L_0x0269:
        r38.skipValue();
        goto L_0x0263;
    L_0x026d:
        r38.endArray();
        goto L_0x0220;
    L_0x0271:
        r30 = com.airbnb.lottie.parser.AnimatableValueParser.parseDocumentData(r38, r39);
        goto L_0x0220;
    L_0x0276:
        r38.endObject();
        goto L_0x0329;
    L_0x027b:
        r2 = r38;
        r38.beginArray();
    L_0x0280:
        r3 = r38.hasNext();
        if (r3 == 0) goto L_0x0290;
    L_0x0286:
        r3 = com.airbnb.lottie.parser.ContentModelParser.parse(r38, r39);
        if (r3 == 0) goto L_0x0280;
    L_0x028c:
        r8.add(r3);
        goto L_0x0280;
    L_0x0290:
        r38.endArray();
        goto L_0x0329;
    L_0x0295:
        r2 = r38;
        r38.beginArray();
    L_0x029a:
        r3 = r38.hasNext();
        if (r3 == 0) goto L_0x02a8;
    L_0x02a0:
        r3 = com.airbnb.lottie.parser.MaskParser.parse(r38, r39);
        r10.add(r3);
        goto L_0x029a;
    L_0x02a8:
        r38.endArray();
        goto L_0x0329;
    L_0x02ad:
        r2 = r38;
        r3 = com.airbnb.lottie.model.layer.Layer.MatteType.values();
        r4 = r38.nextInt();
        r28 = r3[r4];
        goto L_0x0329;
    L_0x02bb:
        r2 = r38;
        r29 = com.airbnb.lottie.parser.AnimatableTransformParser.parse(r38, r39);
        goto L_0x0329;
    L_0x02c3:
        r2 = r38;
        r3 = r38.nextString();
        r22 = android.graphics.Color.parseColor(r3);
        goto L_0x0329;
    L_0x02ce:
        r2 = r38;
        r3 = r38.nextInt();
        r3 = (float) r3;
        r4 = com.airbnb.lottie.utils.Utils.dpScale();
        r3 = r3 * r4;
        r3 = (int) r3;
        r21 = r3;
        goto L_0x0329;
    L_0x02df:
        r2 = r38;
        r3 = r38.nextInt();
        r3 = (float) r3;
        r4 = com.airbnb.lottie.utils.Utils.dpScale();
        r3 = r3 * r4;
        r3 = (int) r3;
        r20 = r3;
        goto L_0x0329;
    L_0x02f0:
        r2 = r38;
        r3 = r38.nextInt();
        r3 = (long) r3;
        r25 = r3;
        goto L_0x0329;
    L_0x02fa:
        r2 = r38;
        r3 = r38.nextInt();
        r4 = com.airbnb.lottie.model.layer.Layer.LayerType.Unknown;
        r4 = r4.ordinal();
        if (r3 >= r4) goto L_0x030f;
    L_0x0308:
        r4 = com.airbnb.lottie.model.layer.Layer.LayerType.values();
        r16 = r4[r3];
        goto L_0x0329;
    L_0x030f:
        r16 = com.airbnb.lottie.model.layer.Layer.LayerType.Unknown;
        goto L_0x0329;
    L_0x0312:
        r2 = r38;
        r17 = r38.nextString();
        goto L_0x0329;
    L_0x0319:
        r2 = r38;
        r3 = r38.nextInt();
        r3 = (long) r3;
        r18 = r3;
        goto L_0x0329;
    L_0x0323:
        r2 = r38;
        r13 = r38.nextString();
    L_0x0329:
        r3 = 0;
        r11 = 0;
        goto L_0x0049;
    L_0x032d:
        r2 = r38;
        r38.endObject();
        r11 = r0 / r15;
        r33 = r1 / r15;
        r6 = new java.util.ArrayList;
        r6.<init>();
        r0 = 0;
        r1 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1));
        if (r1 <= 0) goto L_0x0360;
    L_0x0340:
        r5 = new com.airbnb.lottie.value.Keyframe;
        r4 = 0;
        r34 = 0;
        r36 = java.lang.Float.valueOf(r11);
        r0 = r5;
        r1 = r39;
        r2 = r12;
        r3 = r12;
        r37 = r5;
        r5 = r34;
        r34 = r15;
        r15 = r6;
        r6 = r36;
        r0.<init>(r1, r2, r3, r4, r5, r6);
        r0 = r37;
        r15.add(r0);
        goto L_0x0363;
    L_0x0360:
        r34 = r15;
        r15 = r6;
    L_0x0363:
        r0 = 0;
        r0 = (r33 > r0 ? 1 : (r33 == r0 ? 0 : -1));
        if (r0 <= 0) goto L_0x0369;
    L_0x0368:
        goto L_0x036f;
    L_0x0369:
        r0 = r39.getEndFrame();
        r33 = r0;
    L_0x036f:
        r6 = new com.airbnb.lottie.value.Keyframe;
        r4 = 0;
        r35 = java.lang.Float.valueOf(r33);
        r0 = r6;
        r1 = r39;
        r2 = r9;
        r3 = r9;
        r5 = r11;
        r9 = r6;
        r6 = r35;
        r0.<init>(r1, r2, r3, r4, r5, r6);
        r15.add(r9);
        r9 = new com.airbnb.lottie.value.Keyframe;
        r0 = 2139095039; // 0x7f7fffff float:3.4028235E38 double:1.056853372E-314;
        r6 = java.lang.Float.valueOf(r0);
        r0 = r9;
        r2 = r12;
        r3 = r12;
        r5 = r33;
        r0.<init>(r1, r2, r3, r4, r5, r6);
        r15.add(r9);
        r0 = ".ai";
        r0 = r13.endsWith(r0);
        if (r0 != 0) goto L_0x03a9;
    L_0x03a1:
        r0 = "ai";
        r0 = r0.equals(r14);
        if (r0 == 0) goto L_0x03ae;
    L_0x03a9:
        r0 = "Convert your Illustrator layers to shape layers.";
        r7.addWarning(r0);
    L_0x03ae:
        r33 = new com.airbnb.lottie.model.layer.Layer;
        r0 = r33;
        r1 = r8;
        r2 = r39;
        r3 = r13;
        r4 = r18;
        r6 = r16;
        r7 = r25;
        r9 = r17;
        r11 = r29;
        r12 = r20;
        r13 = r21;
        r14 = r22;
        r21 = r15;
        r15 = r34;
        r16 = r27;
        r17 = r23;
        r18 = r24;
        r19 = r30;
        r20 = r31;
        r22 = r28;
        r23 = r32;
        r0.<init>(r1, r2, r3, r4, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23);
        return r33;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.LayerParser.parse(android.util.JsonReader, com.airbnb.lottie.LottieComposition):com.airbnb.lottie.model.layer.Layer");
    }
}
