package com.huawei.hms.framework.network.grs.local;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.local.model.C3322a;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.framework.network.grs.local.c */
/* loaded from: classes.dex */
public class C3318c extends AbstractC3316a {
    public C3318c(Context context) {
        if (m8795a("grs_sdk_global_route_config.json", context) == 0) {
            this.f15778d = true;
        }
    }

    @Override // com.huawei.hms.framework.network.grs.local.AbstractC3316a
    /* renamed from: a */
    public int mo8783a(String str) {
        this.f15775a = new C3322a();
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("application");
            String string = jSONObject.getString("name");
            long j = jSONObject.getLong("cacheControl");
            JSONArray jSONArray = jSONObject.getJSONArray("services");
            this.f15775a.m8774a(string);
            this.f15775a.m8775a(j);
            ArrayList arrayList = new ArrayList(16);
            if (!(jSONArray == null || jSONArray.length() == 0)) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add((String) jSONArray.get(i));
                }
                return 0;
            }
            return -1;
        } catch (JSONException e) {
            Logger.m8951w("LocalManagerV1", "parse appbean failed maybe json style is wrong.", e);
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0076 A[Catch: JSONException -> 0x008f, LOOP:1: B:22:0x0070->B:24:0x0076, LOOP_END, TryCatch #0 {JSONException -> 0x008f, blocks: (B:5:0x000a, B:6:0x0015, B:8:0x001b, B:11:0x004a, B:12:0x004f, B:15:0x005a, B:16:0x0061, B:18:0x0068, B:22:0x0070, B:24:0x0076, B:25:0x0082, B:26:0x0089), top: B:33:0x000a }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<com.huawei.hms.framework.network.grs.local.model.C3323b> m8784a(org.json.JSONArray r8, org.json.JSONObject r9) {
        /*
            r7 = this;
            if (r9 == 0) goto L_0x009d
            int r8 = r9.length()
            if (r8 != 0) goto L_0x000a
            goto L_0x009d
        L_0x000a:
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: JSONException -> 0x008f
            r0 = 16
            r8.<init>(r0)     // Catch: JSONException -> 0x008f
            java.util.Iterator r1 = r9.keys()     // Catch: JSONException -> 0x008f
        L_0x0015:
            boolean r2 = r1.hasNext()     // Catch: JSONException -> 0x008f
            if (r2 == 0) goto L_0x008e
            java.lang.Object r2 = r1.next()     // Catch: JSONException -> 0x008f
            java.lang.String r2 = (java.lang.String) r2     // Catch: JSONException -> 0x008f
            com.huawei.hms.framework.network.grs.local.model.b r3 = new com.huawei.hms.framework.network.grs.local.model.b     // Catch: JSONException -> 0x008f
            r3.<init>()     // Catch: JSONException -> 0x008f
            r3.m8769a(r2)     // Catch: JSONException -> 0x008f
            org.json.JSONObject r2 = r9.getJSONObject(r2)     // Catch: JSONException -> 0x008f
            java.lang.String r4 = "name"
            java.lang.String r4 = r2.getString(r4)     // Catch: JSONException -> 0x008f
            r3.m8766b(r4)     // Catch: JSONException -> 0x008f
            java.lang.String r4 = "description"
            java.lang.String r4 = r2.getString(r4)     // Catch: JSONException -> 0x008f
            r3.m8765c(r4)     // Catch: JSONException -> 0x008f
            r4 = 0
            java.lang.String r5 = "countriesOrAreas"
            boolean r5 = r2.has(r5)     // Catch: JSONException -> 0x008f
            if (r5 == 0) goto L_0x004f
            java.lang.String r4 = "countriesOrAreas"
        L_0x004a:
            org.json.JSONArray r4 = r2.getJSONArray(r4)     // Catch: JSONException -> 0x008f
            goto L_0x0061
        L_0x004f:
            java.lang.String r5 = "countries"
            boolean r5 = r2.has(r5)     // Catch: JSONException -> 0x008f
            if (r5 == 0) goto L_0x005a
            java.lang.String r4 = "countries"
            goto L_0x004a
        L_0x005a:
            java.lang.String r2 = "LocalManagerV1"
            java.lang.String r5 = "current country or area group has not config countries or areas."
            com.huawei.hms.framework.common.Logger.m8952w(r2, r5)     // Catch: JSONException -> 0x008f
        L_0x0061:
            java.util.HashSet r2 = new java.util.HashSet     // Catch: JSONException -> 0x008f
            r2.<init>(r0)     // Catch: JSONException -> 0x008f
            if (r4 == 0) goto L_0x0089
            int r5 = r4.length()     // Catch: JSONException -> 0x008f
            if (r5 != 0) goto L_0x006f
            goto L_0x0089
        L_0x006f:
            r5 = 0
        L_0x0070:
            int r6 = r4.length()     // Catch: JSONException -> 0x008f
            if (r5 >= r6) goto L_0x0082
            java.lang.Object r6 = r4.get(r5)     // Catch: JSONException -> 0x008f
            java.lang.String r6 = (java.lang.String) r6     // Catch: JSONException -> 0x008f
            r2.add(r6)     // Catch: JSONException -> 0x008f
            int r5 = r5 + 1
            goto L_0x0070
        L_0x0082:
            r3.m8768a(r2)     // Catch: JSONException -> 0x008f
            r8.add(r3)     // Catch: JSONException -> 0x008f
            goto L_0x0015
        L_0x0089:
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: JSONException -> 0x008f
            r8.<init>()     // Catch: JSONException -> 0x008f
        L_0x008e:
            return r8
        L_0x008f:
            r8 = move-exception
            java.lang.String r9 = "LocalManagerV1"
            java.lang.String r0 = "parse countryGroups failed maybe json style is wrong."
            com.huawei.hms.framework.common.Logger.m8951w(r9, r0, r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            return r8
        L_0x009d:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.framework.network.grs.local.C3318c.m8784a(org.json.JSONArray, org.json.JSONObject):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0092 A[Catch: JSONException -> 0x00ed, LOOP:2: B:19:0x008c->B:21:0x0092, LOOP_END, TryCatch #0 {JSONException -> 0x00ed, blocks: (B:2:0x0000, B:3:0x000f, B:5:0x0016, B:7:0x002c, B:8:0x0044, B:10:0x004a, B:13:0x0061, B:14:0x0066, B:17:0x0071, B:18:0x0078, B:19:0x008c, B:21:0x0092, B:22:0x00a0, B:23:0x00ad, B:25:0x00b6, B:26:0x00bc, B:27:0x00c1, B:29:0x00c9, B:30:0x00d0, B:31:0x00d7, B:33:0x00de, B:34:0x00e5), top: B:39:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00de A[Catch: JSONException -> 0x00ed, TryCatch #0 {JSONException -> 0x00ed, blocks: (B:2:0x0000, B:3:0x000f, B:5:0x0016, B:7:0x002c, B:8:0x0044, B:10:0x004a, B:13:0x0061, B:14:0x0066, B:17:0x0071, B:18:0x0078, B:19:0x008c, B:21:0x0092, B:22:0x00a0, B:23:0x00ad, B:25:0x00b6, B:26:0x00bc, B:27:0x00c1, B:29:0x00c9, B:30:0x00d0, B:31:0x00d7, B:33:0x00de, B:34:0x00e5), top: B:39:0x0000 }] */
    @Override // com.huawei.hms.framework.network.grs.local.AbstractC3316a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo8780b(java.lang.String r13) {
        /*
            r12 = this;
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: JSONException -> 0x00ed
            r0.<init>(r13)     // Catch: JSONException -> 0x00ed
            java.lang.String r13 = "services"
            org.json.JSONObject r13 = r0.getJSONObject(r13)     // Catch: JSONException -> 0x00ed
            java.util.Iterator r0 = r13.keys()     // Catch: JSONException -> 0x00ed
        L_0x000f:
            boolean r1 = r0.hasNext()     // Catch: JSONException -> 0x00ed
            r2 = 0
            if (r1 == 0) goto L_0x00ec
            java.lang.Object r1 = r0.next()     // Catch: JSONException -> 0x00ed
            java.lang.String r1 = (java.lang.String) r1     // Catch: JSONException -> 0x00ed
            com.huawei.hms.framework.network.grs.local.model.c r3 = new com.huawei.hms.framework.network.grs.local.model.c     // Catch: JSONException -> 0x00ed
            r3.<init>()     // Catch: JSONException -> 0x00ed
            r3.m8763a(r1)     // Catch: JSONException -> 0x00ed
            java.util.Set<java.lang.String> r4 = r12.f15779e     // Catch: JSONException -> 0x00ed
            boolean r4 = r4.contains(r1)     // Catch: JSONException -> 0x00ed
            if (r4 != 0) goto L_0x000f
            java.util.Set<java.lang.String> r4 = r12.f15779e     // Catch: JSONException -> 0x00ed
            r4.add(r1)     // Catch: JSONException -> 0x00ed
            org.json.JSONObject r4 = r13.getJSONObject(r1)     // Catch: JSONException -> 0x00ed
            java.lang.String r5 = "routeBy"
            java.lang.String r5 = r4.getString(r5)     // Catch: JSONException -> 0x00ed
            r3.m8757c(r5)     // Catch: JSONException -> 0x00ed
            java.lang.String r5 = "servings"
            org.json.JSONArray r5 = r4.getJSONArray(r5)     // Catch: JSONException -> 0x00ed
        L_0x0044:
            int r6 = r5.length()     // Catch: JSONException -> 0x00ed
            if (r2 >= r6) goto L_0x00ad
            java.lang.Object r6 = r5.get(r2)     // Catch: JSONException -> 0x00ed
            org.json.JSONObject r6 = (org.json.JSONObject) r6     // Catch: JSONException -> 0x00ed
            com.huawei.hms.framework.network.grs.local.model.d r7 = new com.huawei.hms.framework.network.grs.local.model.d     // Catch: JSONException -> 0x00ed
            r7.<init>()     // Catch: JSONException -> 0x00ed
            java.lang.String r8 = "no-country"
            java.lang.String r9 = "countryOrAreaGroup"
            boolean r9 = r6.has(r9)     // Catch: JSONException -> 0x00ed
            if (r9 == 0) goto L_0x0066
            java.lang.String r8 = "countryOrAreaGroup"
        L_0x0061:
            java.lang.String r8 = r6.getString(r8)     // Catch: JSONException -> 0x00ed
            goto L_0x0078
        L_0x0066:
            java.lang.String r9 = "countryGroup"
            boolean r9 = r6.has(r9)     // Catch: JSONException -> 0x00ed
            if (r9 == 0) goto L_0x0071
            java.lang.String r8 = "countryGroup"
            goto L_0x0061
        L_0x0071:
            java.lang.String r9 = "LocalManagerV1"
            java.lang.String r10 = "maybe this service routeBy is unconditional."
            com.huawei.hms.framework.common.Logger.m8954v(r9, r10)     // Catch: JSONException -> 0x00ed
        L_0x0078:
            r7.m8755a(r8)     // Catch: JSONException -> 0x00ed
            java.lang.String r8 = "addresses"
            org.json.JSONObject r6 = r6.getJSONObject(r8)     // Catch: JSONException -> 0x00ed
            java.util.HashMap r8 = new java.util.HashMap     // Catch: JSONException -> 0x00ed
            r9 = 16
            r8.<init>(r9)     // Catch: JSONException -> 0x00ed
            java.util.Iterator r9 = r6.keys()     // Catch: JSONException -> 0x00ed
        L_0x008c:
            boolean r10 = r9.hasNext()     // Catch: JSONException -> 0x00ed
            if (r10 == 0) goto L_0x00a0
            java.lang.Object r10 = r9.next()     // Catch: JSONException -> 0x00ed
            java.lang.String r10 = (java.lang.String) r10     // Catch: JSONException -> 0x00ed
            java.lang.String r11 = r6.getString(r10)     // Catch: JSONException -> 0x00ed
            r8.put(r10, r11)     // Catch: JSONException -> 0x00ed
            goto L_0x008c
        L_0x00a0:
            r7.m8754a(r8)     // Catch: JSONException -> 0x00ed
            java.lang.String r6 = r7.m8756a()     // Catch: JSONException -> 0x00ed
            r3.m8762a(r6, r7)     // Catch: JSONException -> 0x00ed
            int r2 = r2 + 1
            goto L_0x0044
        L_0x00ad:
            java.lang.String r2 = "countryOrAreaGroups"
            boolean r2 = r4.has(r2)     // Catch: JSONException -> 0x00ed
            r5 = 0
            if (r2 == 0) goto L_0x00c1
            java.lang.String r2 = "countryOrAreaGroups"
            org.json.JSONObject r2 = r4.getJSONObject(r2)     // Catch: JSONException -> 0x00ed
        L_0x00bc:
            java.util.List r5 = r12.m8784a(r5, r2)     // Catch: JSONException -> 0x00ed
            goto L_0x00d7
        L_0x00c1:
            java.lang.String r2 = "countryGroups"
            boolean r2 = r4.has(r2)     // Catch: JSONException -> 0x00ed
            if (r2 == 0) goto L_0x00d0
            java.lang.String r2 = "countryGroups"
            org.json.JSONObject r2 = r4.getJSONObject(r2)     // Catch: JSONException -> 0x00ed
            goto L_0x00bc
        L_0x00d0:
            java.lang.String r2 = "LocalManagerV1"
            java.lang.String r4 = "service use default countryOrAreaGroup"
            com.huawei.hms.framework.common.Logger.m8954v(r2, r4)     // Catch: JSONException -> 0x00ed
        L_0x00d7:
            r3.m8761a(r5)     // Catch: JSONException -> 0x00ed
            com.huawei.hms.framework.network.grs.local.model.a r2 = r12.f15775a     // Catch: JSONException -> 0x00ed
            if (r2 != 0) goto L_0x00e5
            com.huawei.hms.framework.network.grs.local.model.a r2 = new com.huawei.hms.framework.network.grs.local.model.a     // Catch: JSONException -> 0x00ed
            r2.<init>()     // Catch: JSONException -> 0x00ed
            r12.f15775a = r2     // Catch: JSONException -> 0x00ed
        L_0x00e5:
            com.huawei.hms.framework.network.grs.local.model.a r2 = r12.f15775a     // Catch: JSONException -> 0x00ed
            r2.m8773a(r1, r3)     // Catch: JSONException -> 0x00ed
            goto L_0x000f
        L_0x00ec:
            return r2
        L_0x00ed:
            r13 = move-exception
            java.lang.String r0 = "LocalManagerV1"
            java.lang.String r1 = "parse 1.0 services failed maybe because of json style.please check!"
            com.huawei.hms.framework.common.Logger.m8951w(r0, r1, r13)
            r13 = -1
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.framework.network.grs.local.C3318c.mo8780b(java.lang.String):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035 A[Catch: JSONException -> 0x00b8, TryCatch #0 {JSONException -> 0x00b8, blocks: (B:3:0x000a, B:6:0x001a, B:7:0x001f, B:10:0x002a, B:13:0x0035, B:15:0x003c, B:16:0x0040, B:18:0x0046, B:21:0x0074, B:22:0x0079, B:25:0x0084, B:26:0x008c, B:28:0x0093, B:32:0x009b, B:34:0x00a1, B:35:0x00ad), top: B:41:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1 A[Catch: JSONException -> 0x00b8, LOOP:1: B:32:0x009b->B:34:0x00a1, LOOP_END, TryCatch #0 {JSONException -> 0x00b8, blocks: (B:3:0x000a, B:6:0x001a, B:7:0x001f, B:10:0x002a, B:13:0x0035, B:15:0x003c, B:16:0x0040, B:18:0x0046, B:21:0x0074, B:22:0x0079, B:25:0x0084, B:26:0x008c, B:28:0x0093, B:32:0x009b, B:34:0x00a1, B:35:0x00ad), top: B:41:0x000a }] */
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
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: JSONException -> 0x00b8
            r2.<init>(r11)     // Catch: JSONException -> 0x00b8
            java.lang.String r11 = "countryOrAreaGroups"
            boolean r11 = r2.has(r11)     // Catch: JSONException -> 0x00b8
            r3 = 0
            if (r11 == 0) goto L_0x001f
            java.lang.String r11 = "countryOrAreaGroups"
        L_0x001a:
            org.json.JSONObject r11 = r2.getJSONObject(r11)     // Catch: JSONException -> 0x00b8
            goto L_0x0032
        L_0x001f:
            java.lang.String r11 = "countryGroups"
            boolean r11 = r2.has(r11)     // Catch: JSONException -> 0x00b8
            if (r11 == 0) goto L_0x002a
            java.lang.String r11 = "countryGroups"
            goto L_0x001a
        L_0x002a:
            java.lang.String r11 = "LocalManagerV1"
            java.lang.String r2 = "maybe local config json is wrong because the default countryOrAreaGroups isn't config."
            com.huawei.hms.framework.common.Logger.m8959e(r11, r2)     // Catch: JSONException -> 0x00b8
            r11 = r3
        L_0x0032:
            if (r11 != 0) goto L_0x0035
            return r0
        L_0x0035:
            int r2 = r11.length()     // Catch: JSONException -> 0x00b8
            r4 = 0
            if (r2 == 0) goto L_0x00b7
            java.util.Iterator r2 = r11.keys()     // Catch: JSONException -> 0x00b8
        L_0x0040:
            boolean r5 = r2.hasNext()     // Catch: JSONException -> 0x00b8
            if (r5 == 0) goto L_0x00b7
            java.lang.Object r5 = r2.next()     // Catch: JSONException -> 0x00b8
            java.lang.String r5 = (java.lang.String) r5     // Catch: JSONException -> 0x00b8
            com.huawei.hms.framework.network.grs.local.model.b r6 = new com.huawei.hms.framework.network.grs.local.model.b     // Catch: JSONException -> 0x00b8
            r6.<init>()     // Catch: JSONException -> 0x00b8
            r6.m8769a(r5)     // Catch: JSONException -> 0x00b8
            org.json.JSONObject r5 = r11.getJSONObject(r5)     // Catch: JSONException -> 0x00b8
            java.lang.String r7 = "name"
            java.lang.String r7 = r5.getString(r7)     // Catch: JSONException -> 0x00b8
            r6.m8766b(r7)     // Catch: JSONException -> 0x00b8
            java.lang.String r7 = "description"
            java.lang.String r7 = r5.getString(r7)     // Catch: JSONException -> 0x00b8
            r6.m8765c(r7)     // Catch: JSONException -> 0x00b8
            java.lang.String r7 = "countriesOrAreas"
            boolean r7 = r5.has(r7)     // Catch: JSONException -> 0x00b8
            if (r7 == 0) goto L_0x0079
            java.lang.String r7 = "countriesOrAreas"
        L_0x0074:
            org.json.JSONArray r5 = r5.getJSONArray(r7)     // Catch: JSONException -> 0x00b8
            goto L_0x008c
        L_0x0079:
            java.lang.String r7 = "countries"
            boolean r7 = r5.has(r7)     // Catch: JSONException -> 0x00b8
            if (r7 == 0) goto L_0x0084
            java.lang.String r7 = "countries"
            goto L_0x0074
        L_0x0084:
            java.lang.String r5 = "LocalManagerV1"
            java.lang.String r7 = "current country or area group has not config countries or areas."
            com.huawei.hms.framework.common.Logger.m8952w(r5, r7)     // Catch: JSONException -> 0x00b8
            r5 = r3
        L_0x008c:
            java.util.HashSet r7 = new java.util.HashSet     // Catch: JSONException -> 0x00b8
            r7.<init>(r1)     // Catch: JSONException -> 0x00b8
            if (r5 == 0) goto L_0x00b6
            int r8 = r5.length()     // Catch: JSONException -> 0x00b8
            if (r8 != 0) goto L_0x009a
            goto L_0x00b6
        L_0x009a:
            r8 = 0
        L_0x009b:
            int r9 = r5.length()     // Catch: JSONException -> 0x00b8
            if (r8 >= r9) goto L_0x00ad
            java.lang.Object r9 = r5.get(r8)     // Catch: JSONException -> 0x00b8
            java.lang.String r9 = (java.lang.String) r9     // Catch: JSONException -> 0x00b8
            r7.add(r9)     // Catch: JSONException -> 0x00b8
            int r8 = r8 + 1
            goto L_0x009b
        L_0x00ad:
            r6.m8768a(r7)     // Catch: JSONException -> 0x00b8
            java.util.List<com.huawei.hms.framework.network.grs.local.model.b> r5 = r10.f15776b     // Catch: JSONException -> 0x00b8
            r5.add(r6)     // Catch: JSONException -> 0x00b8
            goto L_0x0040
        L_0x00b6:
            return r0
        L_0x00b7:
            return r4
        L_0x00b8:
            r11 = move-exception
            java.lang.String r1 = "LocalManagerV1"
            java.lang.String r2 = "parse countrygroup failed maybe json style is wrong."
            com.huawei.hms.framework.common.Logger.m8951w(r1, r2, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.framework.network.grs.local.C3318c.mo8779c(java.lang.String):int");
    }
}
