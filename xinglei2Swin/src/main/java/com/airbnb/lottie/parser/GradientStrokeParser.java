package com.airbnb.lottie.parser;

class GradientStrokeParser {
    private GradientStrokeParser() {
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static com.airbnb.lottie.model.content.GradientStroke parse(android.util.JsonReader r21, com.airbnb.lottie.LottieComposition r22) throws java.io.IOException {
        /*
        r11 = new java.util.ArrayList;
        r11.<init>();
        r1 = 0;
        r1 = 0;
        r2 = 0;
        r3 = 0;
        r4 = 0;
        r5 = 0;
        r6 = 0;
        r7 = 0;
        r8 = 0;
        r9 = 0;
        r10 = 0;
        r12 = 0;
    L_0x0011:
        r13 = r21.hasNext();
        if (r13 == 0) goto L_0x025b;
    L_0x0017:
        r13 = r21.nextName();
        r14 = r13.hashCode();
        r0 = "o";
        r15 = "g";
        r17 = r12;
        r12 = "d";
        r18 = r10;
        r19 = -1;
        r10 = 100;
        if (r14 == r10) goto L_0x00bd;
    L_0x002f:
        r10 = 101; // 0x65 float:1.42E-43 double:5.0E-322;
        if (r14 == r10) goto L_0x00b3;
    L_0x0033:
        r10 = 103; // 0x67 float:1.44E-43 double:5.1E-322;
        if (r14 == r10) goto L_0x00ab;
    L_0x0037:
        r10 = 111; // 0x6f float:1.56E-43 double:5.5E-322;
        if (r14 == r10) goto L_0x00a3;
    L_0x003b:
        r10 = 119; // 0x77 float:1.67E-43 double:5.9E-322;
        if (r14 == r10) goto L_0x0098;
    L_0x003f:
        r10 = 3447; // 0xd77 float:4.83E-42 double:1.703E-320;
        if (r14 == r10) goto L_0x008e;
    L_0x0043:
        r10 = 3454; // 0xd7e float:4.84E-42 double:1.7065E-320;
        if (r14 == r10) goto L_0x0083;
    L_0x0047:
        r10 = 3487; // 0xd9f float:4.886E-42 double:1.723E-320;
        if (r14 == r10) goto L_0x0078;
    L_0x004b:
        r10 = 3519; // 0xdbf float:4.931E-42 double:1.7386E-320;
        if (r14 == r10) goto L_0x006e;
    L_0x004f:
        r10 = 115; // 0x73 float:1.61E-43 double:5.7E-322;
        if (r14 == r10) goto L_0x0064;
    L_0x0053:
        r10 = 116; // 0x74 float:1.63E-43 double:5.73E-322;
        if (r14 == r10) goto L_0x0059;
    L_0x0057:
        goto L_0x00c6;
    L_0x0059:
        r10 = "t";
        r10 = r13.equals(r10);
        if (r10 == 0) goto L_0x00c6;
    L_0x0061:
        r10 = 3;
        goto L_0x00c7;
    L_0x0064:
        r10 = "s";
        r10 = r13.equals(r10);
        if (r10 == 0) goto L_0x00c6;
    L_0x006c:
        r10 = 4;
        goto L_0x00c7;
    L_0x006e:
        r10 = "nm";
        r10 = r13.equals(r10);
        if (r10 == 0) goto L_0x00c6;
    L_0x0076:
        r10 = 0;
        goto L_0x00c7;
    L_0x0078:
        r10 = "ml";
        r10 = r13.equals(r10);
        if (r10 == 0) goto L_0x00c6;
    L_0x0080:
        r10 = 9;
        goto L_0x00c7;
    L_0x0083:
        r10 = "lj";
        r10 = r13.equals(r10);
        if (r10 == 0) goto L_0x00c6;
    L_0x008b:
        r10 = 8;
        goto L_0x00c7;
    L_0x008e:
        r10 = "lc";
        r10 = r13.equals(r10);
        if (r10 == 0) goto L_0x00c6;
    L_0x0096:
        r10 = 7;
        goto L_0x00c7;
    L_0x0098:
        r10 = "w";
        r10 = r13.equals(r10);
        if (r10 == 0) goto L_0x00c6;
    L_0x00a1:
        r10 = 6;
        goto L_0x00c7;
    L_0x00a3:
        r10 = r13.equals(r0);
        if (r10 == 0) goto L_0x00c6;
    L_0x00a9:
        r10 = 2;
        goto L_0x00c7;
    L_0x00ab:
        r10 = r13.equals(r15);
        if (r10 == 0) goto L_0x00c6;
    L_0x00b1:
        r10 = 1;
        goto L_0x00c7;
    L_0x00b3:
        r10 = "e";
        r10 = r13.equals(r10);
        if (r10 == 0) goto L_0x00c6;
    L_0x00bb:
        r10 = 5;
        goto L_0x00c7;
    L_0x00bd:
        r10 = r13.equals(r12);
        if (r10 == 0) goto L_0x00c6;
    L_0x00c3:
        r10 = 10;
        goto L_0x00c7;
    L_0x00c6:
        r10 = -1;
    L_0x00c7:
        switch(r10) {
            case 0: goto L_0x0247;
            case 1: goto L_0x01e7;
            case 2: goto L_0x01d9;
            case 3: goto L_0x01c2;
            case 4: goto L_0x01b9;
            case 5: goto L_0x01b0;
            case 6: goto L_0x01a7;
            case 7: goto L_0x018d;
            case 8: goto L_0x017e;
            case 9: goto L_0x016d;
            case 10: goto L_0x00d9;
            default: goto L_0x00ca;
        };
    L_0x00ca:
        r12 = r22;
        r20 = r8;
        r16 = r9;
        r8 = r21;
        r21.skipValue();
    L_0x00d5:
        r10 = r18;
        goto L_0x0255;
    L_0x00d9:
        r21.beginArray();
    L_0x00dc:
        r10 = r21.hasNext();
        if (r10 == 0) goto L_0x0155;
    L_0x00e2:
        r21.beginObject();
        r10 = 0;
        r13 = 0;
    L_0x00e7:
        r14 = r21.hasNext();
        if (r14 == 0) goto L_0x0131;
    L_0x00ed:
        r14 = r21.nextName();
        r16 = r9;
        r9 = r14.hashCode();
        r20 = r8;
        r8 = 110; // 0x6e float:1.54E-43 double:5.43E-322;
        if (r9 == r8) goto L_0x010d;
    L_0x00fd:
        r8 = 118; // 0x76 float:1.65E-43 double:5.83E-322;
        if (r9 == r8) goto L_0x0102;
    L_0x0101:
        goto L_0x0117;
    L_0x0102:
        r8 = "v";
        r8 = r14.equals(r8);
        if (r8 == 0) goto L_0x0117;
    L_0x010b:
        r8 = 1;
        goto L_0x0118;
    L_0x010d:
        r8 = "n";
        r8 = r14.equals(r8);
        if (r8 == 0) goto L_0x0117;
    L_0x0115:
        r8 = 0;
        goto L_0x0118;
    L_0x0117:
        r8 = -1;
    L_0x0118:
        if (r8 == 0) goto L_0x0127;
    L_0x011a:
        r9 = 1;
        if (r8 == r9) goto L_0x0121;
    L_0x011d:
        r21.skipValue();
        goto L_0x012c;
    L_0x0121:
        r8 = com.airbnb.lottie.parser.AnimatableValueParser.parseFloat(r21, r22);
        r13 = r8;
        goto L_0x012c;
    L_0x0127:
        r8 = r21.nextString();
        r10 = r8;
    L_0x012c:
        r9 = r16;
        r8 = r20;
        goto L_0x00e7;
    L_0x0131:
        r20 = r8;
        r16 = r9;
        r21.endObject();
        r8 = r10.equals(r0);
        if (r8 == 0) goto L_0x0141;
    L_0x013e:
        r17 = r13;
        goto L_0x0150;
    L_0x0141:
        r8 = r10.equals(r12);
        if (r8 != 0) goto L_0x014d;
    L_0x0147:
        r8 = r10.equals(r15);
        if (r8 == 0) goto L_0x0150;
    L_0x014d:
        r11.add(r13);
    L_0x0150:
        r9 = r16;
        r8 = r20;
        goto L_0x00dc;
    L_0x0155:
        r20 = r8;
        r16 = r9;
        r21.endArray();
        r0 = r11.size();
        r8 = 1;
        if (r0 != r8) goto L_0x01d3;
    L_0x0163:
        r10 = 0;
        r0 = r11.get(r10);
        r11.add(r0);
        goto L_0x01d3;
    L_0x016d:
        r20 = r8;
        r16 = r9;
        r8 = r21.nextDouble();
        r10 = (float) r8;
        r8 = r21;
        r12 = r22;
        r9 = r16;
        goto L_0x0255;
    L_0x017e:
        r20 = r8;
        r8 = 1;
        r0 = com.airbnb.lottie.model.content.ShapeStroke.LineJoinType.values();
        r9 = r21.nextInt();
        r9 = r9 - r8;
        r9 = r0[r9];
        goto L_0x01e1;
    L_0x018d:
        r16 = r9;
        r8 = 1;
        r0 = com.airbnb.lottie.model.content.ShapeStroke.LineCapType.values();
        r9 = r21.nextInt();
        r9 = r9 - r8;
        r8 = r0[r9];
        r12 = r22;
        r20 = r8;
        r9 = r16;
        r10 = r18;
        r8 = r21;
        goto L_0x0255;
    L_0x01a7:
        r20 = r8;
        r16 = r9;
        r7 = com.airbnb.lottie.parser.AnimatableValueParser.parseFloat(r21, r22);
        goto L_0x01e1;
    L_0x01b0:
        r20 = r8;
        r16 = r9;
        r6 = com.airbnb.lottie.parser.AnimatableValueParser.parsePoint(r21, r22);
        goto L_0x01e1;
    L_0x01b9:
        r20 = r8;
        r16 = r9;
        r5 = com.airbnb.lottie.parser.AnimatableValueParser.parsePoint(r21, r22);
        goto L_0x01e1;
    L_0x01c2:
        r20 = r8;
        r16 = r9;
        r8 = 1;
        r0 = r21.nextInt();
        if (r0 != r8) goto L_0x01d0;
    L_0x01cd:
        r0 = com.airbnb.lottie.model.content.GradientType.Linear;
        goto L_0x01d2;
    L_0x01d0:
        r0 = com.airbnb.lottie.model.content.GradientType.Radial;
    L_0x01d2:
        r2 = r0;
    L_0x01d3:
        r8 = r21;
        r12 = r22;
        goto L_0x0243;
    L_0x01d9:
        r20 = r8;
        r16 = r9;
        r4 = com.airbnb.lottie.parser.AnimatableValueParser.parseInteger(r21, r22);
    L_0x01e1:
        r8 = r21;
        r12 = r22;
        goto L_0x00d5;
    L_0x01e7:
        r20 = r8;
        r16 = r9;
        r10 = 0;
        r21.beginObject();
        r0 = -1;
    L_0x01f0:
        r8 = r21.hasNext();
        if (r8 == 0) goto L_0x023c;
    L_0x01f6:
        r8 = r21.nextName();
        r9 = r8.hashCode();
        r12 = 107; // 0x6b float:1.5E-43 double:5.3E-322;
        if (r9 == r12) goto L_0x0211;
    L_0x0202:
        r12 = 112; // 0x70 float:1.57E-43 double:5.53E-322;
        if (r9 == r12) goto L_0x0207;
    L_0x0206:
        goto L_0x021b;
    L_0x0207:
        r9 = "p";
        r8 = r8.equals(r9);
        if (r8 == 0) goto L_0x021b;
    L_0x020f:
        r8 = 0;
        goto L_0x021c;
    L_0x0211:
        r9 = "k";
        r8 = r8.equals(r9);
        if (r8 == 0) goto L_0x021b;
    L_0x0219:
        r8 = 1;
        goto L_0x021c;
    L_0x021b:
        r8 = -1;
    L_0x021c:
        if (r8 == 0) goto L_0x0232;
    L_0x021e:
        r9 = 1;
        if (r8 == r9) goto L_0x0229;
    L_0x0221:
        r21.skipValue();
        r8 = r21;
        r12 = r22;
        goto L_0x01f0;
    L_0x0229:
        r8 = r21;
        r12 = r22;
        r3 = com.airbnb.lottie.parser.AnimatableValueParser.parseGradientColor(r8, r12, r0);
        goto L_0x01f0;
    L_0x0232:
        r9 = 1;
        r8 = r21;
        r12 = r22;
        r0 = r21.nextInt();
        goto L_0x01f0;
    L_0x023c:
        r8 = r21;
        r12 = r22;
        r21.endObject();
    L_0x0243:
        r9 = r16;
        goto L_0x00d5;
    L_0x0247:
        r12 = r22;
        r20 = r8;
        r16 = r9;
        r8 = r21;
        r1 = r21.nextString();
        goto L_0x00d5;
    L_0x0255:
        r12 = r17;
        r8 = r20;
        goto L_0x0011;
    L_0x025b:
        r20 = r8;
        r16 = r9;
        r18 = r10;
        r17 = r12;
        r13 = new com.airbnb.lottie.model.content.GradientStroke;
        r0 = r13;
        r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
        return r13;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.GradientStrokeParser.parse(android.util.JsonReader, com.airbnb.lottie.LottieComposition):com.airbnb.lottie.model.content.GradientStroke");
    }
}
