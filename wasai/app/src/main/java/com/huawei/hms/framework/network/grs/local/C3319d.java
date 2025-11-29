package com.huawei.hms.framework.network.grs.local;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.local.model.C3322a;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.framework.network.grs.local.d */
/* loaded from: classes.dex */
public class C3319d extends AbstractC3316a {
    public C3319d(Context context) {
        if (m8795a("grs_app_global_route_config.json", context) == 0) {
            this.f15778d = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008f A[LOOP:2: B:22:0x0089->B:24:0x008f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d7  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m8782a(org.json.JSONArray r14) {
        /*
            r13 = this;
            if (r14 == 0) goto L_0x00e7
            int r0 = r14.length()
            if (r0 != 0) goto L_0x000a
            goto L_0x00e7
        L_0x000a:
            r0 = 0
            r1 = 0
        L_0x000c:
            int r2 = r14.length()
            if (r1 >= r2) goto L_0x00e7
            org.json.JSONObject r2 = r14.getJSONObject(r1)
            com.huawei.hms.framework.network.grs.local.model.c r3 = new com.huawei.hms.framework.network.grs.local.model.c
            r3.<init>()
            java.lang.String r4 = "name"
            java.lang.String r4 = r2.getString(r4)
            r3.m8763a(r4)
            java.util.Set<java.lang.String> r5 = r13.f15779e
            boolean r5 = r5.contains(r4)
            if (r5 != 0) goto L_0x00e3
            java.util.Set<java.lang.String> r5 = r13.f15779e
            r5.add(r4)
            java.lang.String r5 = "routeBy"
            java.lang.String r5 = r2.getString(r5)
            r3.m8757c(r5)
            java.lang.String r5 = "servings"
            org.json.JSONArray r5 = r2.getJSONArray(r5)
            r6 = 0
        L_0x0041:
            int r7 = r5.length()
            if (r6 >= r7) goto L_0x00aa
            java.lang.Object r7 = r5.get(r6)
            org.json.JSONObject r7 = (org.json.JSONObject) r7
            com.huawei.hms.framework.network.grs.local.model.d r8 = new com.huawei.hms.framework.network.grs.local.model.d
            r8.<init>()
            java.lang.String r9 = "no-country"
            java.lang.String r10 = "countryOrAreaGroup"
            boolean r10 = r7.has(r10)
            if (r10 == 0) goto L_0x0063
            java.lang.String r9 = "countryOrAreaGroup"
        L_0x005e:
            java.lang.String r9 = r7.getString(r9)
            goto L_0x0075
        L_0x0063:
            java.lang.String r10 = "countryGroup"
            boolean r10 = r7.has(r10)
            if (r10 == 0) goto L_0x006e
            java.lang.String r9 = "countryGroup"
            goto L_0x005e
        L_0x006e:
            java.lang.String r10 = "LocalManagerV2"
            java.lang.String r11 = "maybe this service routeBy is unconditional."
            com.huawei.hms.framework.common.Logger.m8954v(r10, r11)
        L_0x0075:
            r8.m8755a(r9)
            java.lang.String r9 = "addresses"
            org.json.JSONObject r7 = r7.getJSONObject(r9)
            java.util.HashMap r9 = new java.util.HashMap
            r10 = 16
            r9.<init>(r10)
            java.util.Iterator r10 = r7.keys()
        L_0x0089:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x009d
            java.lang.Object r11 = r10.next()
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r12 = r7.getString(r11)
            r9.put(r11, r12)
            goto L_0x0089
        L_0x009d:
            r8.m8754a(r9)
            java.lang.String r7 = r8.m8756a()
            r3.m8762a(r7, r8)
            int r6 = r6 + 1
            goto L_0x0041
        L_0x00aa:
            java.lang.String r5 = "countryOrAreaGroups"
            boolean r5 = r2.has(r5)
            r6 = 0
            if (r5 == 0) goto L_0x00be
            java.lang.String r5 = "countryOrAreaGroups"
        L_0x00b5:
            org.json.JSONArray r2 = r2.getJSONArray(r5)
            java.util.List r6 = r13.m8781a(r2, r6)
            goto L_0x00d0
        L_0x00be:
            java.lang.String r5 = "countryGroups"
            boolean r5 = r2.has(r5)
            if (r5 == 0) goto L_0x00c9
            java.lang.String r5 = "countryGroups"
            goto L_0x00b5
        L_0x00c9:
            java.lang.String r2 = "LocalManagerV2"
            java.lang.String r5 = "service use default countryOrAreaGroup"
            com.huawei.hms.framework.common.Logger.m8956i(r2, r5)
        L_0x00d0:
            r3.m8761a(r6)
            com.huawei.hms.framework.network.grs.local.model.a r2 = r13.f15775a
            if (r2 != 0) goto L_0x00de
            com.huawei.hms.framework.network.grs.local.model.a r2 = new com.huawei.hms.framework.network.grs.local.model.a
            r2.<init>()
            r13.f15775a = r2
        L_0x00de:
            com.huawei.hms.framework.network.grs.local.model.a r2 = r13.f15775a
            r2.m8773a(r4, r3)
        L_0x00e3:
            int r1 = r1 + 1
            goto L_0x000c
        L_0x00e7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.framework.network.grs.local.C3319d.m8782a(org.json.JSONArray):void");
    }

    @Override // com.huawei.hms.framework.network.grs.local.AbstractC3316a
    /* renamed from: a */
    public int mo8783a(String str) {
        this.f15775a = new C3322a();
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONArray("applications").getJSONObject(0);
            this.f15775a.m8774a(jSONObject.getString("name"));
            JSONArray jSONArray = jSONObject.getJSONArray("services");
            ArrayList arrayList = new ArrayList(16);
            if (!(jSONArray == null || jSONArray.length() == 0)) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add((String) jSONArray.get(i));
                }
                if (jSONObject.has("customservices")) {
                    m8782a(jSONObject.getJSONArray("customservices"));
                }
                return 0;
            }
            return -1;
        } catch (JSONException e) {
            Logger.m8951w("LocalManagerV2", "parse appbean failed maybe json style is wrong.", e);
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074 A[Catch: JSONException -> 0x0090, LOOP:1: B:22:0x006e->B:24:0x0074, LOOP_END, TryCatch #0 {JSONException -> 0x0090, blocks: (B:5:0x000a, B:6:0x0013, B:8:0x0019, B:11:0x0048, B:12:0x004d, B:15:0x0058, B:16:0x005f, B:18:0x0066, B:22:0x006e, B:24:0x0074, B:25:0x0080, B:26:0x0089), top: B:34:0x000a }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<com.huawei.hms.framework.network.grs.local.model.C3323b> m8781a(org.json.JSONArray r9, org.json.JSONObject r10) {
        /*
            r8 = this;
            if (r9 == 0) goto L_0x009e
            int r10 = r9.length()
            if (r10 != 0) goto L_0x000a
            goto L_0x009e
        L_0x000a:
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: JSONException -> 0x0090
            r0 = 16
            r10.<init>(r0)     // Catch: JSONException -> 0x0090
            r1 = 0
            r2 = 0
        L_0x0013:
            int r3 = r9.length()     // Catch: JSONException -> 0x0090
            if (r2 >= r3) goto L_0x008f
            org.json.JSONObject r3 = r9.getJSONObject(r2)     // Catch: JSONException -> 0x0090
            com.huawei.hms.framework.network.grs.local.model.b r4 = new com.huawei.hms.framework.network.grs.local.model.b     // Catch: JSONException -> 0x0090
            r4.<init>()     // Catch: JSONException -> 0x0090
            java.lang.String r5 = "id"
            java.lang.String r5 = r3.getString(r5)     // Catch: JSONException -> 0x0090
            r4.m8769a(r5)     // Catch: JSONException -> 0x0090
            java.lang.String r5 = "name"
            java.lang.String r5 = r3.getString(r5)     // Catch: JSONException -> 0x0090
            r4.m8766b(r5)     // Catch: JSONException -> 0x0090
            java.lang.String r5 = "description"
            java.lang.String r5 = r3.getString(r5)     // Catch: JSONException -> 0x0090
            r4.m8765c(r5)     // Catch: JSONException -> 0x0090
            r5 = 0
            java.lang.String r6 = "countriesOrAreas"
            boolean r6 = r3.has(r6)     // Catch: JSONException -> 0x0090
            if (r6 == 0) goto L_0x004d
            java.lang.String r5 = "countriesOrAreas"
        L_0x0048:
            org.json.JSONArray r5 = r3.getJSONArray(r5)     // Catch: JSONException -> 0x0090
            goto L_0x005f
        L_0x004d:
            java.lang.String r6 = "countries"
            boolean r6 = r3.has(r6)     // Catch: JSONException -> 0x0090
            if (r6 == 0) goto L_0x0058
            java.lang.String r5 = "countries"
            goto L_0x0048
        L_0x0058:
            java.lang.String r3 = "LocalManagerV2"
            java.lang.String r6 = "current country or area group has not config countries or areas."
            com.huawei.hms.framework.common.Logger.m8952w(r3, r6)     // Catch: JSONException -> 0x0090
        L_0x005f:
            java.util.HashSet r3 = new java.util.HashSet     // Catch: JSONException -> 0x0090
            r3.<init>(r0)     // Catch: JSONException -> 0x0090
            if (r5 == 0) goto L_0x0089
            int r6 = r5.length()     // Catch: JSONException -> 0x0090
            if (r6 != 0) goto L_0x006d
            goto L_0x0089
        L_0x006d:
            r6 = 0
        L_0x006e:
            int r7 = r5.length()     // Catch: JSONException -> 0x0090
            if (r6 >= r7) goto L_0x0080
            java.lang.Object r7 = r5.get(r6)     // Catch: JSONException -> 0x0090
            java.lang.String r7 = (java.lang.String) r7     // Catch: JSONException -> 0x0090
            r3.add(r7)     // Catch: JSONException -> 0x0090
            int r6 = r6 + 1
            goto L_0x006e
        L_0x0080:
            r4.m8768a(r3)     // Catch: JSONException -> 0x0090
            r10.add(r4)     // Catch: JSONException -> 0x0090
            int r2 = r2 + 1
            goto L_0x0013
        L_0x0089:
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: JSONException -> 0x0090
            r9.<init>()     // Catch: JSONException -> 0x0090
            return r9
        L_0x008f:
            return r10
        L_0x0090:
            r9 = move-exception
            java.lang.String r10 = "LocalManagerV2"
            java.lang.String r0 = "parse countrygroup failed maybe json style is wrong."
            com.huawei.hms.framework.common.Logger.m8951w(r10, r0, r9)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            return r9
        L_0x009e:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.framework.network.grs.local.C3319d.m8781a(org.json.JSONArray, org.json.JSONObject):java.util.List");
    }

    @Override // com.huawei.hms.framework.network.grs.local.AbstractC3316a
    /* renamed from: b */
    public int mo8780b(String str) {
        try {
            m8782a(new JSONObject(str).getJSONArray("services"));
            return 0;
        } catch (JSONException e) {
            Logger.m8951w("LocalManagerV2", "parse 2.0 services failed maybe because of json style.please check!", e);
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035 A[Catch: JSONException -> 0x00b7, TryCatch #0 {JSONException -> 0x00b7, blocks: (B:3:0x000a, B:6:0x001a, B:7:0x001f, B:10:0x002a, B:13:0x0035, B:16:0x003d, B:18:0x0043, B:21:0x0071, B:22:0x0076, B:25:0x0081, B:26:0x0089, B:28:0x0090, B:32:0x0098, B:34:0x009e, B:35:0x00aa), top: B:42:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e A[Catch: JSONException -> 0x00b7, LOOP:1: B:32:0x0098->B:34:0x009e, LOOP_END, TryCatch #0 {JSONException -> 0x00b7, blocks: (B:3:0x000a, B:6:0x001a, B:7:0x001f, B:10:0x002a, B:13:0x0035, B:16:0x003d, B:18:0x0043, B:21:0x0071, B:22:0x0076, B:25:0x0081, B:26:0x0089, B:28:0x0090, B:32:0x0098, B:34:0x009e, B:35:0x00aa), top: B:42:0x000a }] */
    @Override // com.huawei.hms.framework.network.grs.local.AbstractC3316a
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo8779c(java.lang.String r11) {
        /*
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 16
            r0.<init>(r1)
            r10.f15776b = r0
            r0 = -1
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: JSONException -> 0x00b7
            r2.<init>(r11)     // Catch: JSONException -> 0x00b7
            java.lang.String r11 = "countryOrAreaGroups"
            boolean r11 = r2.has(r11)     // Catch: JSONException -> 0x00b7
            r3 = 0
            if (r11 == 0) goto L_0x001f
            java.lang.String r11 = "countryOrAreaGroups"
        L_0x001a:
            org.json.JSONArray r11 = r2.getJSONArray(r11)     // Catch: JSONException -> 0x00b7
            goto L_0x0032
        L_0x001f:
            java.lang.String r11 = "countryGroups"
            boolean r11 = r2.has(r11)     // Catch: JSONException -> 0x00b7
            if (r11 == 0) goto L_0x002a
            java.lang.String r11 = "countryGroups"
            goto L_0x001a
        L_0x002a:
            java.lang.String r11 = "LocalManagerV2"
            java.lang.String r2 = "maybe local config json is wrong because the default countryOrAreaGroups isn't config."
            com.huawei.hms.framework.common.Logger.m8959e(r11, r2)     // Catch: JSONException -> 0x00b7
            r11 = r3
        L_0x0032:
            if (r11 != 0) goto L_0x0035
            return r0
        L_0x0035:
            int r2 = r11.length()     // Catch: JSONException -> 0x00b7
            r4 = 0
            if (r2 == 0) goto L_0x00b6
            r2 = 0
        L_0x003d:
            int r5 = r11.length()     // Catch: JSONException -> 0x00b7
            if (r2 >= r5) goto L_0x00b6
            org.json.JSONObject r5 = r11.getJSONObject(r2)     // Catch: JSONException -> 0x00b7
            com.huawei.hms.framework.network.grs.local.model.b r6 = new com.huawei.hms.framework.network.grs.local.model.b     // Catch: JSONException -> 0x00b7
            r6.<init>()     // Catch: JSONException -> 0x00b7
            java.lang.String r7 = "id"
            java.lang.String r7 = r5.getString(r7)     // Catch: JSONException -> 0x00b7
            r6.m8769a(r7)     // Catch: JSONException -> 0x00b7
            java.lang.String r7 = "name"
            java.lang.String r7 = r5.getString(r7)     // Catch: JSONException -> 0x00b7
            r6.m8766b(r7)     // Catch: JSONException -> 0x00b7
            java.lang.String r7 = "description"
            java.lang.String r7 = r5.getString(r7)     // Catch: JSONException -> 0x00b7
            r6.m8765c(r7)     // Catch: JSONException -> 0x00b7
            java.lang.String r7 = "countriesOrAreas"
            boolean r7 = r5.has(r7)     // Catch: JSONException -> 0x00b7
            if (r7 == 0) goto L_0x0076
            java.lang.String r7 = "countriesOrAreas"
        L_0x0071:
            org.json.JSONArray r5 = r5.getJSONArray(r7)     // Catch: JSONException -> 0x00b7
            goto L_0x0089
        L_0x0076:
            java.lang.String r7 = "countries"
            boolean r7 = r5.has(r7)     // Catch: JSONException -> 0x00b7
            if (r7 == 0) goto L_0x0081
            java.lang.String r7 = "countries"
            goto L_0x0071
        L_0x0081:
            java.lang.String r5 = "LocalManagerV2"
            java.lang.String r7 = "current country or area group has not config countries or areas."
            com.huawei.hms.framework.common.Logger.m8952w(r5, r7)     // Catch: JSONException -> 0x00b7
            r5 = r3
        L_0x0089:
            java.util.HashSet r7 = new java.util.HashSet     // Catch: JSONException -> 0x00b7
            r7.<init>(r1)     // Catch: JSONException -> 0x00b7
            if (r5 == 0) goto L_0x00b5
            int r8 = r5.length()     // Catch: JSONException -> 0x00b7
            if (r8 != 0) goto L_0x0097
            goto L_0x00b5
        L_0x0097:
            r8 = 0
        L_0x0098:
            int r9 = r5.length()     // Catch: JSONException -> 0x00b7
            if (r8 >= r9) goto L_0x00aa
            java.lang.Object r9 = r5.get(r8)     // Catch: JSONException -> 0x00b7
            java.lang.String r9 = (java.lang.String) r9     // Catch: JSONException -> 0x00b7
            r7.add(r9)     // Catch: JSONException -> 0x00b7
            int r8 = r8 + 1
            goto L_0x0098
        L_0x00aa:
            r6.m8768a(r7)     // Catch: JSONException -> 0x00b7
            java.util.List<com.huawei.hms.framework.network.grs.local.model.b> r5 = r10.f15776b     // Catch: JSONException -> 0x00b7
            r5.add(r6)     // Catch: JSONException -> 0x00b7
            int r2 = r2 + 1
            goto L_0x003d
        L_0x00b5:
            return r0
        L_0x00b6:
            return r4
        L_0x00b7:
            r11 = move-exception
            java.lang.String r1 = "LocalManagerV2"
            java.lang.String r2 = "parse countrygroup failed maybe json style is wrong."
            com.huawei.hms.framework.common.Logger.m8951w(r1, r2, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.framework.network.grs.local.C3319d.mo8779c(java.lang.String):int");
    }
}
