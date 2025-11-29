package com.amazonaws.mobileconnectors.cognitoidentityprovider.util;

public final class CognitoSecretHash {
    private static final String HMAC_SHA_256 = "HmacSHA256";

    public static java.lang.String getSecretHash(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        if (r2 == 0) goto L_0x004d;
    L_0x0002:
        if (r3 == 0) goto L_0x0045;
    L_0x0004:
        r0 = com.amazonaws.util.StringUtils.isBlank(r4);
        if (r0 == 0) goto L_0x000c;
    L_0x000a:
        r2 = 0;
        return r2;
    L_0x000c:
        r0 = new javax.crypto.spec.SecretKeySpec;
        r1 = com.amazonaws.util.StringUtils.UTF8;
        r4 = r4.getBytes(r1);
        r1 = "HmacSHA256";
        r0.<init>(r4, r1);
        r4 = javax.crypto.Mac.getInstance(r1);	 Catch:{ Exception -> 0x003d }
        r4.init(r0);	 Catch:{ Exception -> 0x003d }
        r0 = com.amazonaws.util.StringUtils.UTF8;	 Catch:{ Exception -> 0x003d }
        r2 = r2.getBytes(r0);	 Catch:{ Exception -> 0x003d }
        r4.update(r2);	 Catch:{ Exception -> 0x003d }
        r2 = com.amazonaws.util.StringUtils.UTF8;	 Catch:{ Exception -> 0x003d }
        r2 = r3.getBytes(r2);	 Catch:{ Exception -> 0x003d }
        r2 = r4.doFinal(r2);	 Catch:{ Exception -> 0x003d }
        r3 = new java.lang.String;	 Catch:{ Exception -> 0x003d }
        r2 = com.amazonaws.util.Base64.encode(r2);	 Catch:{ Exception -> 0x003d }
        r3.<init>(r2);	 Catch:{ Exception -> 0x003d }
        return r3;
    L_0x003d:
        r2 = new com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoInternalErrorException;
        r3 = "errors in HMAC calculation";
        r2.<init>(r3);
        throw r2;
    L_0x0045:
        r2 = new com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
        r3 = "client ID cannot be null";
        r2.<init>(r3);
        throw r2;
    L_0x004d:
        r2 = new com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
        r3 = "user ID cannot be null";
        r2.<init>(r3);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoSecretHash.getSecretHash(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }
}
