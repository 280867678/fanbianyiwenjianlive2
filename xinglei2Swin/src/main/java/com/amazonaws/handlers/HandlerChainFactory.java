package com.amazonaws.handlers;

import java.util.List;

public class HandlerChainFactory {
    public List<RequestHandler2> newRequestHandlerChain(String str) {
        return createRequestHandlerChain(str, RequestHandler.class);
    }

    public List<RequestHandler2> newRequestHandler2Chain(String str) {
        return createRequestHandlerChain(str, RequestHandler2.class);
    }

    private java.util.List<com.amazonaws.handlers.RequestHandler2> createRequestHandlerChain(java.lang.String r6, java.lang.Class<?> r7) {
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
        r5 = this;
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = 0;
        r2 = r5.getClass();	 Catch:{ Exception -> 0x0099 }
        r6 = r2.getResourceAsStream(r6);	 Catch:{ Exception -> 0x0099 }
        if (r6 != 0) goto L_0x0011;	 Catch:{ Exception -> 0x0099 }
    L_0x0010:
        return r0;	 Catch:{ Exception -> 0x0099 }
    L_0x0011:
        r2 = new java.io.BufferedReader;	 Catch:{ Exception -> 0x0099 }
        r3 = new java.io.InputStreamReader;	 Catch:{ Exception -> 0x0099 }
        r4 = com.amazonaws.util.StringUtils.UTF8;	 Catch:{ Exception -> 0x0099 }
        r3.<init>(r6, r4);	 Catch:{ Exception -> 0x0099 }
        r2.<init>(r3);	 Catch:{ Exception -> 0x0099 }
    L_0x001d:
        r6 = r2.readLine();	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        if (r6 != 0) goto L_0x0027;
    L_0x0023:
        r2.close();	 Catch:{ IOException -> 0x0026 }
    L_0x0026:
        return r0;
    L_0x0027:
        r6 = r6.trim();	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r1 = "";	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r1 = r1.equals(r6);	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        if (r1 == 0) goto L_0x0034;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
    L_0x0033:
        goto L_0x001d;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
    L_0x0034:
        r1 = 2;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r1 = new java.lang.Class[r1];	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r3 = 0;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r1[r3] = r7;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r3 = 1;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r4 = r5.getClass();	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r1[r3] = r4;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r1 = com.amazonaws.util.ClassLoaderHelper.loadClass(r6, r1);	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r1 = r1.newInstance();	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r3 = r7.isInstance(r1);	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        if (r3 == 0) goto L_0x006d;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
    L_0x004f:
        r6 = com.amazonaws.handlers.RequestHandler2.class;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        if (r7 != r6) goto L_0x0059;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
    L_0x0053:
        r1 = (com.amazonaws.handlers.RequestHandler2) r1;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r0.add(r1);	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        goto L_0x001d;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
    L_0x0059:
        r6 = com.amazonaws.handlers.RequestHandler.class;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        if (r7 != r6) goto L_0x0067;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
    L_0x005d:
        r1 = (com.amazonaws.handlers.RequestHandler) r1;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r6 = com.amazonaws.handlers.RequestHandler2.adapt(r1);	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r0.add(r6);	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        goto L_0x001d;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
    L_0x0067:
        r6 = new java.lang.IllegalStateException;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r6.<init>();	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        throw r6;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
    L_0x006d:
        r0 = new com.amazonaws.AmazonClientException;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r1 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r1.<init>();	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r3 = "Unable to instantiate request handler chain for client.  Listed request handler ('";	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r1.append(r3);	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r1.append(r6);	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r6 = "') does not implement the ";	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r1.append(r6);	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r1.append(r7);	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r6 = " API.";	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r1.append(r6);	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r6 = r1.toString();	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        r0.<init>(r6);	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
        throw r0;	 Catch:{ Exception -> 0x0093, all -> 0x0091 }
    L_0x0091:
        r6 = move-exception;
        goto L_0x00b5;
    L_0x0093:
        r6 = move-exception;
        r1 = r2;
        goto L_0x009a;
    L_0x0096:
        r6 = move-exception;
        r2 = r1;
        goto L_0x00b5;
    L_0x0099:
        r6 = move-exception;
    L_0x009a:
        r7 = new com.amazonaws.AmazonClientException;	 Catch:{ all -> 0x0096 }
        r0 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0096 }
        r0.<init>();	 Catch:{ all -> 0x0096 }
        r2 = "Unable to instantiate request handler chain for client: ";	 Catch:{ all -> 0x0096 }
        r0.append(r2);	 Catch:{ all -> 0x0096 }
        r2 = r6.getMessage();	 Catch:{ all -> 0x0096 }
        r0.append(r2);	 Catch:{ all -> 0x0096 }
        r0 = r0.toString();	 Catch:{ all -> 0x0096 }
        r7.<init>(r0, r6);	 Catch:{ all -> 0x0096 }
        throw r7;	 Catch:{ all -> 0x0096 }
    L_0x00b5:
        if (r2 == 0) goto L_0x00ba;
    L_0x00b7:
        r2.close();	 Catch:{ IOException -> 0x00ba }
    L_0x00ba:
        goto L_0x00bc;
    L_0x00bb:
        throw r6;
    L_0x00bc:
        goto L_0x00bb;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.handlers.HandlerChainFactory.createRequestHandlerChain(java.lang.String, java.lang.Class):java.util.List<com.amazonaws.handlers.RequestHandler2>");
    }
}
