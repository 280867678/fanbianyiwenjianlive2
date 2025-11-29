package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.BitSet;

class TypeAdapters$2 extends TypeAdapter<BitSet> {
    TypeAdapters$2() {
    }

    public java.util.BitSet read(com.google.gson.stream.JsonReader r8) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = new java.util.BitSet;
        r0.<init>();
        r8.beginArray();
        r1 = r8.peek();
        r2 = 0;
        r3 = 0;
    L_0x000e:
        r4 = com.google.gson.stream.JsonToken.END_ARRAY;
        if (r1 == r4) goto L_0x0075;
    L_0x0012:
        r4 = com.google.gson.internal.bind.TypeAdapters.AnonymousClass36.$SwitchMap$com$google$gson$stream$JsonToken;
        r5 = r1.ordinal();
        r4 = r4[r5];
        r5 = 1;
        if (r4 == r5) goto L_0x0063;
    L_0x001d:
        r6 = 2;
        if (r4 == r6) goto L_0x005e;
    L_0x0020:
        r6 = 3;
        if (r4 != r6) goto L_0x0047;
    L_0x0023:
        r1 = r8.nextString();
        r1 = java.lang.Integer.parseInt(r1);	 Catch:{ NumberFormatException -> 0x0030 }
        if (r1 == 0) goto L_0x002e;
    L_0x002d:
        goto L_0x0069;
    L_0x002e:
        r5 = 0;
        goto L_0x0069;
    L_0x0030:
        r8 = new com.google.gson.JsonSyntaxException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r2 = "Error: Expecting: bitset number value (1, 0), Found: ";
        r0.append(r2);
        r0.append(r1);
        r0 = r0.toString();
        r8.<init>(r0);
        throw r8;
    L_0x0047:
        r8 = new com.google.gson.JsonSyntaxException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r2 = "Invalid bitset value type: ";
        r0.append(r2);
        r0.append(r1);
        r0 = r0.toString();
        r8.<init>(r0);
        throw r8;
    L_0x005e:
        r5 = r8.nextBoolean();
        goto L_0x0069;
    L_0x0063:
        r1 = r8.nextInt();
        if (r1 == 0) goto L_0x002e;
    L_0x0069:
        if (r5 == 0) goto L_0x006e;
    L_0x006b:
        r0.set(r3);
    L_0x006e:
        r3 = r3 + 1;
        r1 = r8.peek();
        goto L_0x000e;
    L_0x0075:
        r8.endArray();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.TypeAdapters$2.read(com.google.gson.stream.JsonReader):java.util.BitSet");
    }

    public void write(JsonWriter jsonWriter, BitSet bitSet) throws IOException {
        jsonWriter.beginArray();
        int length = bitSet.length();
        for (int i = 0; i < length; i++) {
            jsonWriter.value((long) bitSet.get(i));
        }
        jsonWriter.endArray();
    }
}
