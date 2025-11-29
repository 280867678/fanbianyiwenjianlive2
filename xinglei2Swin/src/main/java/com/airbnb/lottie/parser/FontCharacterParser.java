package com.airbnb.lottie.parser;

class FontCharacterParser {
    private FontCharacterParser() {
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static com.airbnb.lottie.model.FontCharacter parse(android.util.JsonReader r16, com.airbnb.lottie.LottieComposition r17) throws java.io.IOException {
        /*
        r1 = new java.util.ArrayList;
        r1.<init>();
        r16.beginObject();
        r0 = 0;
        r2 = 0;
        r4 = 0;
        r9 = r0;
        r10 = r9;
        r5 = r2;
        r7 = r5;
        r2 = 0;
    L_0x0011:
        r0 = r16.hasNext();
        if (r0 == 0) goto L_0x00cd;
    L_0x0017:
        r0 = r16.nextName();
        r11 = r0.hashCode();
        r12 = 5;
        r13 = 4;
        r14 = 3;
        r15 = 2;
        r3 = 1;
        switch(r11) {
            case -1866931350: goto L_0x005b;
            case 119: goto L_0x0050;
            case 3173: goto L_0x0046;
            case 3076010: goto L_0x003c;
            case 3530753: goto L_0x0032;
            case 109780401: goto L_0x0028;
            default: goto L_0x0027;
        };
    L_0x0027:
        goto L_0x0065;
    L_0x0028:
        r11 = "style";
        r0 = r0.equals(r11);
        if (r0 == 0) goto L_0x0065;
    L_0x0030:
        r0 = 3;
        goto L_0x0066;
    L_0x0032:
        r11 = "size";
        r0 = r0.equals(r11);
        if (r0 == 0) goto L_0x0065;
    L_0x003a:
        r0 = 1;
        goto L_0x0066;
    L_0x003c:
        r11 = "data";
        r0 = r0.equals(r11);
        if (r0 == 0) goto L_0x0065;
    L_0x0044:
        r0 = 5;
        goto L_0x0066;
    L_0x0046:
        r11 = "ch";
        r0 = r0.equals(r11);
        if (r0 == 0) goto L_0x0065;
    L_0x004e:
        r0 = 0;
        goto L_0x0066;
    L_0x0050:
        r11 = "w";
        r0 = r0.equals(r11);
        if (r0 == 0) goto L_0x0065;
    L_0x0059:
        r0 = 2;
        goto L_0x0066;
    L_0x005b:
        r11 = "fFamily";
        r0 = r0.equals(r11);
        if (r0 == 0) goto L_0x0065;
    L_0x0063:
        r0 = 4;
        goto L_0x0066;
    L_0x0065:
        r0 = -1;
    L_0x0066:
        if (r0 == 0) goto L_0x00c3;
    L_0x0068:
        if (r0 == r3) goto L_0x00bd;
    L_0x006a:
        if (r0 == r15) goto L_0x00b7;
    L_0x006c:
        if (r0 == r14) goto L_0x00b1;
    L_0x006e:
        if (r0 == r13) goto L_0x00ab;
    L_0x0070:
        if (r0 == r12) goto L_0x0076;
    L_0x0072:
        r16.skipValue();
        goto L_0x0011;
    L_0x0076:
        r16.beginObject();
    L_0x0079:
        r0 = r16.hasNext();
        if (r0 == 0) goto L_0x00a6;
    L_0x007f:
        r0 = r16.nextName();
        r3 = "shapes";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x00a2;
    L_0x008b:
        r16.beginArray();
    L_0x008e:
        r0 = r16.hasNext();
        if (r0 == 0) goto L_0x009e;
    L_0x0094:
        r0 = com.airbnb.lottie.parser.ContentModelParser.parse(r16, r17);
        r0 = (com.airbnb.lottie.model.content.ShapeGroup) r0;
        r1.add(r0);
        goto L_0x008e;
    L_0x009e:
        r16.endArray();
        goto L_0x0079;
    L_0x00a2:
        r16.skipValue();
        goto L_0x0079;
    L_0x00a6:
        r16.endObject();
        goto L_0x0011;
    L_0x00ab:
        r10 = r16.nextString();
        goto L_0x0011;
    L_0x00b1:
        r9 = r16.nextString();
        goto L_0x0011;
    L_0x00b7:
        r7 = r16.nextDouble();
        goto L_0x0011;
    L_0x00bd:
        r5 = r16.nextDouble();
        goto L_0x0011;
    L_0x00c3:
        r0 = r16.nextString();
        r2 = r0.charAt(r4);
        goto L_0x0011;
    L_0x00cd:
        r16.endObject();
        r11 = new com.airbnb.lottie.model.FontCharacter;
        r0 = r11;
        r3 = r5;
        r5 = r7;
        r7 = r9;
        r8 = r10;
        r0.<init>(r1, r2, r3, r5, r7, r8);
        return r11;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.FontCharacterParser.parse(android.util.JsonReader, com.airbnb.lottie.LottieComposition):com.airbnb.lottie.model.FontCharacter");
    }
}
