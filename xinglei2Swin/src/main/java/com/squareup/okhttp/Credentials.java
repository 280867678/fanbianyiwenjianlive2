package com.squareup.okhttp;

public final class Credentials {
    private Credentials() {
    }

    public static java.lang.String basic(java.lang.String r1, java.lang.String r2) {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = new java.lang.StringBuilder;	 Catch:{ UnsupportedEncodingException -> 0x0034 }
        r0.<init>();	 Catch:{ UnsupportedEncodingException -> 0x0034 }
        r0.append(r1);	 Catch:{ UnsupportedEncodingException -> 0x0034 }
        r1 = ":";	 Catch:{ UnsupportedEncodingException -> 0x0034 }
        r0.append(r1);	 Catch:{ UnsupportedEncodingException -> 0x0034 }
        r0.append(r2);	 Catch:{ UnsupportedEncodingException -> 0x0034 }
        r1 = r0.toString();	 Catch:{ UnsupportedEncodingException -> 0x0034 }
        r2 = "ISO-8859-1";	 Catch:{ UnsupportedEncodingException -> 0x0034 }
        r1 = r1.getBytes(r2);	 Catch:{ UnsupportedEncodingException -> 0x0034 }
        r1 = okio.ByteString.of(r1);	 Catch:{ UnsupportedEncodingException -> 0x0034 }
        r1 = r1.base64();	 Catch:{ UnsupportedEncodingException -> 0x0034 }
        r2 = new java.lang.StringBuilder;	 Catch:{ UnsupportedEncodingException -> 0x0034 }
        r2.<init>();	 Catch:{ UnsupportedEncodingException -> 0x0034 }
        r0 = "Basic ";	 Catch:{ UnsupportedEncodingException -> 0x0034 }
        r2.append(r0);	 Catch:{ UnsupportedEncodingException -> 0x0034 }
        r2.append(r1);	 Catch:{ UnsupportedEncodingException -> 0x0034 }
        r1 = r2.toString();	 Catch:{ UnsupportedEncodingException -> 0x0034 }
        return r1;
    L_0x0034:
        r1 = new java.lang.AssertionError;
        r1.<init>();
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.Credentials.basic(java.lang.String, java.lang.String):java.lang.String");
    }
}
