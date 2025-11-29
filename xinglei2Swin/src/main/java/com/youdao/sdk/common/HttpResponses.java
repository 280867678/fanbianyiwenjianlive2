package com.youdao.sdk.common;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

public final class HttpResponses {
    private HttpResponses() {
    }

    public static Bitmap asBitmap(DownloadResponse downloadResponse) {
        if (downloadResponse == null) {
            return null;
        }
        downloadResponse = downloadResponse.getByteArray();
        return BitmapFactory.decodeByteArray(downloadResponse, 0, downloadResponse.length);
    }

    public static org.json.JSONObject asJsonObject(com.youdao.sdk.common.DownloadResponse r2) {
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
        r0 = 0;
        if (r2 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r2 = asResponseString(r2);	 Catch:{ Exception -> 0x0013 }
        r1 = new org.json.JSONTokener;	 Catch:{ Exception -> 0x0013 }
        r1.<init>(r2);	 Catch:{ Exception -> 0x0013 }
        r2 = new org.json.JSONObject;	 Catch:{ Exception -> 0x0013 }
        r2.<init>(r1);	 Catch:{ Exception -> 0x0013 }
        return r2;
    L_0x0013:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.common.HttpResponses.asJsonObject(com.youdao.sdk.common.DownloadResponse):org.json.JSONObject");
    }

    public static java.lang.String asResponseString(com.youdao.sdk.common.DownloadResponse r3) {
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
        r0 = 0;
        if (r3 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = new java.lang.String;	 Catch:{ Exception -> 0x0010 }
        r3 = r3.getByteArray();	 Catch:{ Exception -> 0x0010 }
        r2 = "UTF-8";	 Catch:{ Exception -> 0x0010 }
        r1.<init>(r3, r2);	 Catch:{ Exception -> 0x0010 }
        return r1;
    L_0x0010:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.common.HttpResponses.asResponseString(com.youdao.sdk.common.DownloadResponse):java.lang.String");
    }
}
