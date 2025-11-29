package com.alibaba.fastjson.parser.deserializer;

/* loaded from: classes.dex */
public class JSONPDeserializer implements ObjectDeserializer {
    public static final JSONPDeserializer instance = new JSONPDeserializer();

    /* JADX WARN: Type inference failed for: r1v1, types: [com.alibaba.fastjson.JSONPObject, T] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T deserialze(com.alibaba.fastjson.parser.DefaultJSONParser r4, java.lang.reflect.Type r5, java.lang.Object r6) {
        /*
            r3 = this;
            com.alibaba.fastjson.parser.JSONLexer r5 = r4.getLexer()
            com.alibaba.fastjson.parser.JSONLexerBase r5 = (com.alibaba.fastjson.parser.JSONLexerBase) r5
            com.alibaba.fastjson.parser.SymbolTable r6 = r4.getSymbolTable()
            java.lang.String r6 = r5.scanSymbolUnQuoted(r6)
            r5.nextToken()
            int r0 = r5.token()
            r1 = 25
            if (r0 != r1) goto L_0x0048
            com.alibaba.fastjson.parser.SymbolTable r0 = r4.getSymbolTable()
            java.lang.String r0 = r5.scanSymbolUnQuoted(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r6)
            java.lang.String r6 = "."
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r6)
            r1.append(r0)
            java.lang.String r6 = r1.toString()
            r5.nextToken()
            int r0 = r5.token()
        L_0x0048:
            com.alibaba.fastjson.JSONPObject r1 = new com.alibaba.fastjson.JSONPObject
            r1.<init>(r6)
            r6 = 10
            java.lang.String r2 = "illegal jsonp : "
            if (r0 != r6) goto L_0x0095
            r5.nextToken()
        L_0x0056:
            java.lang.Object r6 = r4.parse()
            r1.addParameter(r6)
            int r6 = r5.token()
            r0 = 16
            if (r6 != r0) goto L_0x0069
            r5.nextToken()
            goto L_0x0056
        L_0x0069:
            r4 = 11
            if (r6 != r4) goto L_0x007c
            r5.nextToken()
            int r4 = r5.token()
            r6 = 24
            if (r4 != r6) goto L_0x007b
            r5.nextToken()
        L_0x007b:
            return r1
        L_0x007c:
            com.alibaba.fastjson.JSONException r4 = new com.alibaba.fastjson.JSONException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r2)
            java.lang.String r5 = r5.info()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r4.<init>(r5)
            throw r4
        L_0x0095:
            com.alibaba.fastjson.JSONException r4 = new com.alibaba.fastjson.JSONException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r2)
            java.lang.String r5 = r5.info()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r4.<init>(r5)
            goto L_0x00af
        L_0x00ae:
            throw r4
        L_0x00af:
            goto L_0x00ae
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.deserializer.JSONPDeserializer.deserialze(com.alibaba.fastjson.parser.DefaultJSONParser, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 0;
    }
}
