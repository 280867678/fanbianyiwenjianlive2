package com.youdao.sdk.app;

import android.text.TextUtils;
import android.util.Log;
import com.seven.movie.commonservice.api.ApiConstant;
import com.slzhibo.library.utils.DateUtils;
import com.youdao.sdk.app.other.e;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class Stats {
    private static com.youdao.sdk.app.other.a AGENT = null;
    private static final SimpleDateFormat DATETIME_FORMAT = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT, Locale.US);
    private static final String TAG = "Stats";
    private static e statistics;

    static class a {
        private Map<String, Object> a;

        a() {
            this.a = new HashMap();
            this.a = new HashMap();
        }

        private a a(String str, Object obj) {
            if (obj instanceof String) {
                if (!TextUtils.isEmpty((String) obj)) {
                    this.a.put(str, obj);
                }
            } else if (obj != null) {
                this.a.put(str, obj);
            }
            return this;
        }

        a a(String str, String str2) {
            return a(str, (Object) str2);
        }

        public Map<String, Object> a() {
            return this.a;
        }
    }

    static void init(android.content.Context r2) {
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
        r0 = statistics;	 Catch:{ Exception -> 0x0046 }
        if (r0 != 0) goto L_0x000d;	 Catch:{ Exception -> 0x0046 }
    L_0x0004:
        r0 = new com.youdao.sdk.app.other.e;	 Catch:{ Exception -> 0x0046 }
        r1 = "statistics";	 Catch:{ Exception -> 0x0046 }
        r0.<init>(r2, r1);	 Catch:{ Exception -> 0x0046 }
        statistics = r0;	 Catch:{ Exception -> 0x0046 }
    L_0x000d:
        r0 = AGENT;	 Catch:{ Exception -> 0x0046 }
        if (r0 != 0) goto L_0x001c;	 Catch:{ Exception -> 0x0046 }
    L_0x0011:
        r0 = new com.youdao.sdk.app.other.a;	 Catch:{ Exception -> 0x0046 }
        r1 = r2.getApplicationContext();	 Catch:{ Exception -> 0x0046 }
        r0.<init>(r1);	 Catch:{ Exception -> 0x0046 }
        AGENT = r0;	 Catch:{ Exception -> 0x0046 }
    L_0x001c:
        r0 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0046 }
        r0.<init>();	 Catch:{ Exception -> 0x0046 }
        r1 = "init";	 Catch:{ Exception -> 0x0046 }
        r0.append(r1);	 Catch:{ Exception -> 0x0046 }
        r1 = new com.youdao.sdk.app.other.a;	 Catch:{ Exception -> 0x0046 }
        r1.<init>(r2);	 Catch:{ Exception -> 0x0046 }
        r1 = r1.a();	 Catch:{ Exception -> 0x0046 }
        r0.append(r1);	 Catch:{ Exception -> 0x0046 }
        r1 = "stats";	 Catch:{ Exception -> 0x0046 }
        r0.append(r1);	 Catch:{ Exception -> 0x0046 }
        r0 = r0.toString();	 Catch:{ Exception -> 0x0046 }
        r2 = com.youdao.sdk.app.Utils.isFirstTime(r0, r2);	 Catch:{ Exception -> 0x0046 }
        if (r2 == 0) goto L_0x0046;	 Catch:{ Exception -> 0x0046 }
    L_0x0041:
        r2 = statistics;	 Catch:{ Exception -> 0x0046 }
        r2.a();	 Catch:{ Exception -> 0x0046 }
    L_0x0046:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.app.Stats.init(android.content.Context):void");
    }

    public static void doOtherStatistics(String str, String str2, String str3, Language language, Language language2) {
        if (str2 != null) {
            if (language == null || language2 == null) {
                if (Utils.hasChineseCharacter(str2) != null) {
                    language = Language.CHINESE;
                    language2 = Language.ENGLISH;
                } else {
                    language2 = Language.CHINESE;
                    language = Language.ENGLISH;
                }
            }
            str = str.split("querysdk_");
            doStatistics(new a().a("action", str.length == 2 ? str[1] : "").a("query", str2).a("msg", str3).a(ApiConstant.FROM, language.getCode()).a("to", language2.getCode()).a());
        }
    }

    private static java.lang.String buildLogString(java.util.Map<java.lang.String, ?> r3) {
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
        r0 = new org.json.JSONObject;
        r0.<init>();
        r3 = r3.entrySet();	 Catch:{ Exception -> 0x0070 }
        r3 = r3.iterator();	 Catch:{ Exception -> 0x0070 }
    L_0x000d:
        r1 = r3.hasNext();	 Catch:{ Exception -> 0x0070 }
        if (r1 == 0) goto L_0x0033;	 Catch:{ Exception -> 0x0070 }
    L_0x0013:
        r1 = r3.next();	 Catch:{ Exception -> 0x0070 }
        r1 = (java.util.Map.Entry) r1;	 Catch:{ Exception -> 0x0070 }
        r2 = r1.getKey();	 Catch:{ Exception -> 0x0070 }
        if (r2 == 0) goto L_0x000d;	 Catch:{ Exception -> 0x0070 }
    L_0x001f:
        r2 = r1.getValue();	 Catch:{ Exception -> 0x0070 }
        if (r2 == 0) goto L_0x000d;	 Catch:{ Exception -> 0x0070 }
    L_0x0025:
        r2 = r1.getKey();	 Catch:{ Exception -> 0x0070 }
        r2 = (java.lang.String) r2;	 Catch:{ Exception -> 0x0070 }
        r1 = r1.getValue();	 Catch:{ Exception -> 0x0070 }
        r0.put(r2, r1);	 Catch:{ Exception -> 0x0070 }
        goto L_0x000d;	 Catch:{ Exception -> 0x0070 }
    L_0x0033:
        r3 = AGENT;	 Catch:{ Exception -> 0x0070 }
        r3 = r3.c();	 Catch:{ Exception -> 0x0070 }
        r3 = android.text.TextUtils.isEmpty(r3);	 Catch:{ Exception -> 0x0070 }
        if (r3 != 0) goto L_0x004a;	 Catch:{ Exception -> 0x0070 }
    L_0x003f:
        r3 = "ssid";	 Catch:{ Exception -> 0x0070 }
        r1 = AGENT;	 Catch:{ Exception -> 0x0070 }
        r1 = r1.c();	 Catch:{ Exception -> 0x0070 }
        r0.put(r3, r1);	 Catch:{ Exception -> 0x0070 }
    L_0x004a:
        r3 = AGENT;	 Catch:{ Exception -> 0x0070 }
        r3 = r3.d();	 Catch:{ Exception -> 0x0070 }
        r1 = android.text.TextUtils.isEmpty(r3);	 Catch:{ Exception -> 0x0070 }
        if (r1 != 0) goto L_0x005b;	 Catch:{ Exception -> 0x0070 }
    L_0x0056:
        r1 = "network";	 Catch:{ Exception -> 0x0070 }
        r0.put(r1, r3);	 Catch:{ Exception -> 0x0070 }
    L_0x005b:
        r3 = DATETIME_FORMAT;	 Catch:{ Exception -> 0x0070 }
        r1 = new java.util.Date;	 Catch:{ Exception -> 0x0070 }
        r1.<init>();	 Catch:{ Exception -> 0x0070 }
        r3 = r3.format(r1);	 Catch:{ Exception -> 0x0070 }
        r1 = "date";	 Catch:{ Exception -> 0x0070 }
        r0.put(r1, r3);	 Catch:{ Exception -> 0x0070 }
        r3 = r0.toString();	 Catch:{ Exception -> 0x0070 }
        return r3;
    L_0x0070:
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.app.Stats.buildLogString(java.util.Map):java.lang.String");
    }

    private static void doStatistics(Map<String, ? extends Object> map) {
        if (statistics != null) {
            String buildLogString = buildLogString(map);
            if (buildLogString != null) {
                statistics.a(buildLogString);
                Log.i(TAG, String.format("doStatistics ----> %s", new Object[]{buildLogString}));
            }
        }
    }

    static void checkAndUpload() {
        e eVar = statistics;
        if (eVar != null) {
            eVar.b();
        }
    }
}
