package com.amazonaws.mobile.config;

import android.content.Context;
import com.seven.movie.hotfix.tk.shareutil.ShareConstants;
import java.util.Scanner;
import org.json.JSONObject;

public class AWSConfiguration {
    private static final String DEFAULT = "Default";
    private static final String DEFAULT_IDENTIFIER = "awsconfiguration";
    private String configName;
    private JSONObject mJSONObject;

    public AWSConfiguration(JSONObject jSONObject) {
        this(jSONObject, DEFAULT);
    }

    public AWSConfiguration(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            this.configName = str;
            this.mJSONObject = jSONObject;
            return;
        }
        throw new IllegalArgumentException("JSONObject cannot be null.");
    }

    public AWSConfiguration(Context context) {
        this(context, getConfigResourceId(context));
    }

    private static int getConfigResourceId(Context context) {
        try {
            return context.getResources().getIdentifier(DEFAULT_IDENTIFIER, ShareConstants.DEXMODE_RAW, context.getPackageName());
        } catch (Context context2) {
            throw new RuntimeException("Failed to read awsconfiguration.json please check that it is correctly formed.", context2);
        }
    }

    public AWSConfiguration(Context context, int i) {
        this(context, i, DEFAULT);
    }

    public AWSConfiguration(Context context, int i, String str) {
        this.configName = str;
        readInputJson(context, i);
    }

    private void readInputJson(Context context, int i) {
        try {
            i = new Scanner(context.getResources().openRawResource(i));
            context = new StringBuilder();
            while (i.hasNextLine()) {
                context.append(i.nextLine());
            }
            i.close();
            this.mJSONObject = new JSONObject(context.toString());
        } catch (Context context2) {
            throw new RuntimeException("Failed to read awsconfiguration.json please check that it is correctly formed.", context2);
        }
    }

    public org.json.JSONObject optJsonObject(java.lang.String r2) {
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
        r1 = this;
        r0 = r1.mJSONObject;	 Catch:{ JSONException -> 0x001e }
        r2 = r0.getJSONObject(r2);	 Catch:{ JSONException -> 0x001e }
        r0 = r1.configName;	 Catch:{ JSONException -> 0x001e }
        r0 = r2.has(r0);	 Catch:{ JSONException -> 0x001e }
        if (r0 == 0) goto L_0x0014;	 Catch:{ JSONException -> 0x001e }
    L_0x000e:
        r0 = r1.configName;	 Catch:{ JSONException -> 0x001e }
        r2 = r2.getJSONObject(r0);	 Catch:{ JSONException -> 0x001e }
    L_0x0014:
        r0 = new org.json.JSONObject;	 Catch:{ JSONException -> 0x001e }
        r2 = r2.toString();	 Catch:{ JSONException -> 0x001e }
        r0.<init>(r2);	 Catch:{ JSONException -> 0x001e }
        return r0;
    L_0x001e:
        r2 = 0;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobile.config.AWSConfiguration.optJsonObject(java.lang.String):org.json.JSONObject");
    }

    public java.lang.String getUserAgent() {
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
        r2 = this;
        r0 = r2.mJSONObject;	 Catch:{ JSONException -> 0x0009 }
        r1 = "UserAgent";	 Catch:{ JSONException -> 0x0009 }
        r0 = r0.getString(r1);	 Catch:{ JSONException -> 0x0009 }
        return r0;
    L_0x0009:
        r0 = "";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobile.config.AWSConfiguration.getUserAgent():java.lang.String");
    }

    public void setConfiguration(String str) {
        this.configName = str;
    }

    public String getConfiguration() {
        return this.configName;
    }

    public String toString() {
        return this.mJSONObject.toString();
    }
}
