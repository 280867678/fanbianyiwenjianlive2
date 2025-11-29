package com.p232b;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.amap.api.location.AMapLocationClientOption;
import com.autonavi.aps.amapapi.model.AMapLocationServer;
import com.tencent.open.SocialConstants;
import org.json.JSONObject;

/* renamed from: com.b.cj */
/* loaded from: classes.dex */
public final class Parser {

    /* renamed from: a */
    private StringBuilder f12840a = new StringBuilder();

    /* renamed from: b */
    private AMapLocationClientOption f12841b = new AMapLocationClientOption();

    /* renamed from: a */
    private void m12164a(AMapLocationServer aMapLocationServer, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        StringBuilder sb;
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            sb2.append(" ");
        }
        if (!TextUtils.isEmpty(str2) && (this.f12841b.getGeoLanguage() != AMapLocationClientOption.GeoLanguage.EN ? !str.contains("市") || !str.equals(str2) : !str2.equals(str))) {
            sb2.append(str2);
            sb2.append(" ");
        }
        if (!TextUtils.isEmpty(str3)) {
            sb2.append(str3);
            sb2.append(" ");
        }
        if (!TextUtils.isEmpty(str4)) {
            sb2.append(str4);
            sb2.append(" ");
        }
        if (!TextUtils.isEmpty(str5)) {
            sb2.append(str5);
            sb2.append(" ");
        }
        if (!TextUtils.isEmpty(str6)) {
            if (TextUtils.isEmpty(str7) || this.f12841b.getGeoLanguage() == AMapLocationClientOption.GeoLanguage.EN) {
                sb2.append("Near " + str6);
                sb = new StringBuilder("Near ");
                sb.append(str6);
            } else {
                sb2.append("靠近");
                sb2.append(str6);
                sb2.append(" ");
                sb = new StringBuilder("在");
                sb.append(str6);
                sb.append("附近");
            }
            aMapLocationServer.setDescription(sb.toString());
        }
        Bundle bundle = new Bundle();
        bundle.putString("citycode", aMapLocationServer.getCityCode());
        bundle.putString(SocialConstants.PARAM_APP_DESC, sb2.toString());
        bundle.putString("adcode", aMapLocationServer.getAdCode());
        aMapLocationServer.setExtras(bundle);
        aMapLocationServer.m12635g(sb2.toString());
        String adCode = aMapLocationServer.getAdCode();
        aMapLocationServer.setAddress((adCode == null || adCode.trim().length() <= 0 || this.f12841b.getGeoLanguage() == AMapLocationClientOption.GeoLanguage.EN) ? sb2.toString() : sb2.toString().replace(" ", ""));
    }

    /* renamed from: b */
    private static String m12160b(String str) {
        return "[]".equals(str) ? "" : str;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:79:0x021d in {1, 5, 11, 12, 16, 19, 20, 21, 24, 25, 26, 29, 30, 34, 35, 39, 40, 44, 45, 48, 51, 52, 55, 57, 60, 64, 66, 69, 72, 76, 78, 81, 83, 86, 87, 90, 91, 95, 96} preds:[]
        	at jadx.core.dex.visitors.blocks.BlockProcessor.calcImmediateDominators(BlockProcessor.java:279)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:231)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:50)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public final com.autonavi.aps.amapapi.model.AMapLocationServer m12163a(com.autonavi.aps.amapapi.model.AMapLocationServer r21, byte[] r22) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.Parser.m12163a(com.autonavi.aps.amapapi.model.AMapLocationServer, byte[]):com.autonavi.aps.amapapi.model.AMapLocationServer");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0075, code lost:
        if (r3.length() <= 0) goto L_0x007c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0077, code lost:
        r10.setCity(r3);
        r2 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0083 A[Catch: Throwable -> 0x010b, TryCatch #0 {Throwable -> 0x010b, blocks: (B:3:0x0001, B:5:0x004e, B:7:0x0056, B:9:0x005e, B:12:0x0067, B:14:0x0071, B:16:0x0077, B:18:0x007d, B:20:0x0083, B:22:0x0089, B:24:0x00d3, B:26:0x00e7, B:28:0x00f3, B:29:0x0104), top: B:32:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d3 A[Catch: Throwable -> 0x010b, TryCatch #0 {Throwable -> 0x010b, blocks: (B:3:0x0001, B:5:0x004e, B:7:0x0056, B:9:0x005e, B:12:0x0067, B:14:0x0071, B:16:0x0077, B:18:0x007d, B:20:0x0083, B:22:0x0089, B:24:0x00d3, B:26:0x00e7, B:28:0x00f3, B:29:0x0104), top: B:32:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f3 A[Catch: Throwable -> 0x010b, TryCatch #0 {Throwable -> 0x010b, blocks: (B:3:0x0001, B:5:0x004e, B:7:0x0056, B:9:0x005e, B:12:0x0067, B:14:0x0071, B:16:0x0077, B:18:0x007d, B:20:0x0083, B:22:0x0089, B:24:0x00d3, B:26:0x00e7, B:28:0x00f3, B:29:0x0104), top: B:32:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.autonavi.aps.amapapi.model.AMapLocationServer m12162a(java.lang.String r13) {
        /*
            r12 = this;
            r0 = 0
            com.autonavi.aps.amapapi.model.AMapLocationServer r10 = new com.autonavi.aps.amapapi.model.AMapLocationServer     // Catch: Throwable -> 0x010b
            java.lang.String r1 = ""
            r10.<init>(r1)     // Catch: Throwable -> 0x010b
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: Throwable -> 0x010b
            r1.<init>(r13)     // Catch: Throwable -> 0x010b
            java.lang.String r13 = "regeocode"
            org.json.JSONObject r13 = r1.optJSONObject(r13)     // Catch: Throwable -> 0x010b
            java.lang.String r1 = "addressComponent"
            org.json.JSONObject r1 = r13.optJSONObject(r1)     // Catch: Throwable -> 0x010b
            java.lang.String r2 = "country"
            java.lang.String r2 = r1.optString(r2)     // Catch: Throwable -> 0x010b
            java.lang.String r2 = m12160b(r2)     // Catch: Throwable -> 0x010b
            r10.setCountry(r2)     // Catch: Throwable -> 0x010b
            java.lang.String r2 = "province"
            java.lang.String r2 = r1.optString(r2)     // Catch: Throwable -> 0x010b
            java.lang.String r3 = m12160b(r2)     // Catch: Throwable -> 0x010b
            r10.setProvince(r3)     // Catch: Throwable -> 0x010b
            java.lang.String r2 = "citycode"
            java.lang.String r2 = r1.optString(r2)     // Catch: Throwable -> 0x010b
            java.lang.String r2 = m12160b(r2)     // Catch: Throwable -> 0x010b
            r10.setCityCode(r2)     // Catch: Throwable -> 0x010b
            java.lang.String r4 = "city"
            java.lang.String r4 = r1.optString(r4)     // Catch: Throwable -> 0x010b
            java.lang.String r5 = "010"
            boolean r5 = r2.endsWith(r5)     // Catch: Throwable -> 0x010b
            if (r5 != 0) goto L_0x006f
            java.lang.String r5 = "021"
            boolean r5 = r2.endsWith(r5)     // Catch: Throwable -> 0x010b
            if (r5 != 0) goto L_0x006f
            java.lang.String r5 = "022"
            boolean r5 = r2.endsWith(r5)     // Catch: Throwable -> 0x010b
            if (r5 != 0) goto L_0x006f
            java.lang.String r5 = "023"
            boolean r2 = r2.endsWith(r5)     // Catch: Throwable -> 0x010b
            if (r2 == 0) goto L_0x0067
            goto L_0x006f
        L_0x0067:
            java.lang.String r2 = m12160b(r4)     // Catch: Throwable -> 0x010b
            r10.setCity(r2)     // Catch: Throwable -> 0x010b
            goto L_0x007d
        L_0x006f:
            if (r3 == 0) goto L_0x007c
            int r2 = r3.length()     // Catch: Throwable -> 0x010b
            if (r2 <= 0) goto L_0x007c
            r10.setCity(r3)     // Catch: Throwable -> 0x010b
            r2 = r3
            goto L_0x007d
        L_0x007c:
            r2 = r4
        L_0x007d:
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch: Throwable -> 0x010b
            if (r4 == 0) goto L_0x0088
            r10.setCity(r3)     // Catch: Throwable -> 0x010b
            r4 = r3
            goto L_0x0089
        L_0x0088:
            r4 = r2
        L_0x0089:
            java.lang.String r2 = "district"
            java.lang.String r2 = r1.optString(r2)     // Catch: Throwable -> 0x010b
            java.lang.String r5 = m12160b(r2)     // Catch: Throwable -> 0x010b
            r10.setDistrict(r5)     // Catch: Throwable -> 0x010b
            java.lang.String r2 = "adcode"
            java.lang.String r2 = r1.optString(r2)     // Catch: Throwable -> 0x010b
            java.lang.String r9 = m12160b(r2)     // Catch: Throwable -> 0x010b
            r10.setAdCode(r9)     // Catch: Throwable -> 0x010b
            java.lang.String r2 = "streetNumber"
            org.json.JSONObject r1 = r1.optJSONObject(r2)     // Catch: Throwable -> 0x010b
            java.lang.String r2 = "street"
            java.lang.String r2 = r1.optString(r2)     // Catch: Throwable -> 0x010b
            java.lang.String r6 = m12160b(r2)     // Catch: Throwable -> 0x010b
            r10.setStreet(r6)     // Catch: Throwable -> 0x010b
            r10.setRoad(r6)     // Catch: Throwable -> 0x010b
            java.lang.String r2 = "number"
            java.lang.String r1 = r1.optString(r2)     // Catch: Throwable -> 0x010b
            java.lang.String r7 = m12160b(r1)     // Catch: Throwable -> 0x010b
            r10.setNumber(r7)     // Catch: Throwable -> 0x010b
            java.lang.String r1 = "pois"
            org.json.JSONArray r1 = r13.optJSONArray(r1)     // Catch: Throwable -> 0x010b
            int r2 = r1.length()     // Catch: Throwable -> 0x010b
            r8 = 0
            if (r2 <= 0) goto L_0x00e6
            org.json.JSONObject r1 = r1.getJSONObject(r8)     // Catch: Throwable -> 0x010b
            java.lang.String r2 = "name"
            java.lang.String r1 = r1.optString(r2)     // Catch: Throwable -> 0x010b
            java.lang.String r1 = m12160b(r1)     // Catch: Throwable -> 0x010b
            r10.setPoiName(r1)     // Catch: Throwable -> 0x010b
            r11 = r1
            goto L_0x00e7
        L_0x00e6:
            r11 = r0
        L_0x00e7:
            java.lang.String r1 = "aois"
            org.json.JSONArray r13 = r13.optJSONArray(r1)     // Catch: Throwable -> 0x010b
            int r1 = r13.length()     // Catch: Throwable -> 0x010b
            if (r1 <= 0) goto L_0x0104
            org.json.JSONObject r13 = r13.getJSONObject(r8)     // Catch: Throwable -> 0x010b
            java.lang.String r1 = "name"
            java.lang.String r13 = r13.optString(r1)     // Catch: Throwable -> 0x010b
            java.lang.String r13 = m12160b(r13)     // Catch: Throwable -> 0x010b
            r10.setAoiName(r13)     // Catch: Throwable -> 0x010b
        L_0x0104:
            r1 = r12
            r2 = r10
            r8 = r11
            r1.m12164a(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: Throwable -> 0x010b
            return r10
        L_0x010b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.Parser.m12162a(java.lang.String):com.autonavi.aps.amapapi.model.AMapLocationServer");
    }

    /* renamed from: a */
    public final AMapLocationServer m12161a(String str, Context context, C2548at atVar) {
        AMapLocationServer aMapLocationServer = new AMapLocationServer("");
        aMapLocationServer.setErrorCode(7);
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append("#SHA1AndPackage#");
            stringBuffer.append(C2627dd.m11853e(context));
            String str2 = atVar.f12515b.get("gsid").get(0);
            if (!TextUtils.isEmpty(str2)) {
                stringBuffer.append("#gsid#");
                stringBuffer.append(str2);
            }
            String str3 = atVar.f12516c;
            if (!TextUtils.isEmpty(str3)) {
                stringBuffer.append("#csid#" + str3);
            }
        } catch (Throwable unused) {
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status") || !jSONObject.has("info")) {
                StringBuilder sb = this.f12840a;
                sb.append("json is error:");
                sb.append(str);
                sb.append(stringBuffer);
                sb.append("#0702");
            }
            String string = jSONObject.getString("status");
            String string2 = jSONObject.getString("info");
            String string3 = jSONObject.getString("infocode");
            if ("0".equals(string)) {
                StringBuilder sb2 = this.f12840a;
                sb2.append("auth fail:");
                sb2.append(string2);
                sb2.append(stringBuffer);
                sb2.append("#0701");
                ReportUtil.m12039a(atVar.f12517d, string3, string2);
            }
        } catch (Throwable th) {
            StringBuilder sb3 = this.f12840a;
            sb3.append("json exception error:");
            sb3.append(th.getMessage());
            sb3.append(stringBuffer);
            sb3.append("#0703");
            C2607cm.m12093a(th, "parser", "paseAuthFailurJson");
        }
        aMapLocationServer.setLocationDetail(this.f12840a.toString());
        if (this.f12840a.length() > 0) {
            StringBuilder sb4 = this.f12840a;
            sb4.delete(0, sb4.length());
        }
        return aMapLocationServer;
    }

    /* renamed from: a */
    public final void m12165a(AMapLocationClientOption aMapLocationClientOption) {
        if (aMapLocationClientOption == null) {
            this.f12841b = new AMapLocationClientOption();
        } else {
            this.f12841b = aMapLocationClientOption;
        }
    }
}
