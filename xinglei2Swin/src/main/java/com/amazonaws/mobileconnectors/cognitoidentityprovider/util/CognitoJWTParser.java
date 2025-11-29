package com.amazonaws.mobileconnectors.cognitoidentityprovider.util;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;

public class CognitoJWTParser {
    private static final int HEADER = 0;
    private static final int JWT_PARTS = 3;
    private static final int PAYLOAD = 1;
    private static final int SIGNATURE = 2;

    public static org.json.JSONObject getHeader(java.lang.String r2) {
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
        validateJWT(r2);	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r0 = "\\.";	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r2 = r2.split(r0);	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r0 = 0;	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r2 = r2[r0];	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r0 = 8;	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r2 = android.util.Base64.decode(r2, r0);	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r0 = new java.lang.String;	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r1 = "UTF-8";	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r0.<init>(r2, r1);	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r2 = new org.json.JSONObject;	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r2.<init>(r0);	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        return r2;
    L_0x001f:
        r2 = new com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
        r0 = "error in parsing JSON";
        r2.<init>(r0);
        throw r2;
    L_0x0027:
        r2 = move-exception;
        r0 = new com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
        r2 = r2.getMessage();
        r0.<init>(r2);
        throw r0;
    L_0x0032:
        r2 = move-exception;
        r0 = new com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
        r2 = r2.getMessage();
        r0.<init>(r2);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoJWTParser.getHeader(java.lang.String):org.json.JSONObject");
    }

    public static org.json.JSONObject getPayload(java.lang.String r2) {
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
        validateJWT(r2);	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r0 = "\\.";	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r2 = r2.split(r0);	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r0 = 1;	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r2 = r2[r0];	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r0 = 8;	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r2 = android.util.Base64.decode(r2, r0);	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r0 = new java.lang.String;	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r1 = "UTF-8";	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r0.<init>(r2, r1);	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r2 = new org.json.JSONObject;	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        r2.<init>(r0);	 Catch:{ UnsupportedEncodingException -> 0x0032, JSONException -> 0x0027, Exception -> 0x001f }
        return r2;
    L_0x001f:
        r2 = new com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
        r0 = "error in parsing JSON";
        r2.<init>(r0);
        throw r2;
    L_0x0027:
        r2 = move-exception;
        r0 = new com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
        r2 = r2.getMessage();
        r0.<init>(r2);
        throw r0;
    L_0x0032:
        r2 = move-exception;
        r0 = new com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
        r2 = r2.getMessage();
        r0.<init>(r2);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoJWTParser.getPayload(java.lang.String):org.json.JSONObject");
    }

    public static java.lang.String getSignature(java.lang.String r2) {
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
        validateJWT(r2);	 Catch:{ Exception -> 0x001a }
        r0 = "\\.";	 Catch:{ Exception -> 0x001a }
        r2 = r2.split(r0);	 Catch:{ Exception -> 0x001a }
        r0 = 2;	 Catch:{ Exception -> 0x001a }
        r2 = r2[r0];	 Catch:{ Exception -> 0x001a }
        r0 = 8;	 Catch:{ Exception -> 0x001a }
        r2 = android.util.Base64.decode(r2, r0);	 Catch:{ Exception -> 0x001a }
        r0 = new java.lang.String;	 Catch:{ Exception -> 0x001a }
        r1 = "UTF-8";	 Catch:{ Exception -> 0x001a }
        r0.<init>(r2, r1);	 Catch:{ Exception -> 0x001a }
        return r0;
    L_0x001a:
        r2 = new com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
        r0 = "error in parsing JSON";
        r2.<init>(r0);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoJWTParser.getSignature(java.lang.String):java.lang.String");
    }

    public static java.lang.String getClaim(java.lang.String r0, java.lang.String r1) {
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
        r0 = getPayload(r0);	 Catch:{ Exception -> 0x0011 }
        r0 = r0.get(r1);	 Catch:{ Exception -> 0x0011 }
        if (r0 == 0) goto L_0x000f;	 Catch:{ Exception -> 0x0011 }
    L_0x000a:
        r0 = r0.toString();	 Catch:{ Exception -> 0x0011 }
        return r0;
    L_0x000f:
        r0 = 0;
        return r0;
    L_0x0011:
        r0 = new com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
        r1 = "invalid token";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoJWTParser.getClaim(java.lang.String, java.lang.String):java.lang.String");
    }

    public static void validateJWT(String str) {
        if (str.split("\\.").length != 3) {
            throw new CognitoParameterInvalidException("not a JSON Web Token");
        }
    }
}
