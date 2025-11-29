package com.p232b;

import android.os.Bundle;
import com.amap.api.fence.DistrictItem;
import com.amap.api.fence.GeoFence;
import com.amap.api.fence.PoiItem;
import com.amap.api.location.DPoint;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.b.bc */
/* loaded from: classes.dex */
public final class GeoFenceSearchResultParser {

    /* renamed from: a */
    private static long f12552a;

    /* renamed from: a */
    public static int m12414a(String str, List<GeoFence> list, Bundle bundle) {
        JSONArray optJSONArray;
        try {
            JSONObject jSONObject = new JSONObject(str);
            char c = 0;
            int optInt = jSONObject.optInt("status", 0);
            int optInt2 = jSONObject.optInt("infocode", 0);
            if (optInt == 1 && (optJSONArray = jSONObject.optJSONArray("pois")) != null) {
                int i = 0;
                while (i < optJSONArray.length()) {
                    GeoFence geoFence = new GeoFence();
                    PoiItem poiItem = new PoiItem();
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i);
                    poiItem.setPoiId(jSONObject2.optString("id"));
                    poiItem.setPoiName(jSONObject2.optString("name"));
                    poiItem.setPoiType(jSONObject2.optString("type"));
                    poiItem.setTypeCode(jSONObject2.optString("typecode"));
                    poiItem.setAddress(jSONObject2.optString("address"));
                    String optString = jSONObject2.optString("location");
                    if (optString != null) {
                        String[] split = optString.split(",");
                        poiItem.setLongitude(Double.parseDouble(split[c]));
                        poiItem.setLatitude(Double.parseDouble(split[1]));
                        List<List<DPoint>> arrayList = new ArrayList<>();
                        ArrayList arrayList2 = new ArrayList();
                        optInt2 = optInt2;
                        DPoint dPoint = new DPoint(poiItem.getLatitude(), poiItem.getLongitude());
                        arrayList2.add(dPoint);
                        arrayList.add(arrayList2);
                        geoFence.setPointList(arrayList);
                        geoFence.setCenter(dPoint);
                    } else {
                        optInt2 = optInt2;
                    }
                    poiItem.setTel(jSONObject2.optString("tel"));
                    poiItem.setProvince(jSONObject2.optString("pname"));
                    poiItem.setCity(jSONObject2.optString("cityname"));
                    poiItem.setAdname(jSONObject2.optString("adname"));
                    geoFence.setPoiItem(poiItem);
                    StringBuilder sb = new StringBuilder();
                    sb.append(m12415a());
                    geoFence.setFenceId(sb.toString());
                    if (bundle != null) {
                        geoFence.setCustomId(bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID));
                        geoFence.setPendingIntentAction(bundle.getString("pendingIntentAction"));
                        geoFence.setType(2);
                        geoFence.setRadius(bundle.getFloat("fenceRadius"));
                        geoFence.setExpiration(bundle.getLong("expiration"));
                        geoFence.setActivatesAction(bundle.getInt("activatesAction", 1));
                    }
                    if (list != null) {
                        list.add(geoFence);
                    }
                    i++;
                    c = 0;
                }
            }
            return optInt2;
        } catch (Throwable unused) {
            return 5;
        }
    }

    /* renamed from: a */
    public static synchronized long m12415a() {
        long j;
        synchronized (GeoFenceSearchResultParser.class) {
            long b = C2613cu.m11989b();
            if (b > f12552a) {
                f12552a = b;
            } else {
                f12552a++;
            }
            j = f12552a;
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ec A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.List<com.amap.api.location.DPoint> m12413a(java.util.List<com.amap.api.location.DPoint> r29, float r30) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.GeoFenceSearchResultParser.m12413a(java.util.List, float):java.util.List");
    }

    /* renamed from: b */
    public static int m12412b(String str, List<GeoFence> list, Bundle bundle) {
        return m12414a(str, list, bundle);
    }

    /* renamed from: c */
    public final int m12411c(String str, List<GeoFence> list, Bundle bundle) {
        String str2;
        int i;
        JSONArray optJSONArray;
        String str3;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("status", 0);
            int optInt2 = jSONObject.optInt("infocode", 0);
            float f = 0.0f;
            long j = 0;
            String str4 = null;
            if (bundle != null) {
                str4 = bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID);
                str2 = bundle.getString("pendingIntentAction");
                f = bundle.getFloat("fenceRadius");
                j = bundle.getLong("expiration");
                i = bundle.getInt("activatesAction", 1);
            } else {
                str2 = null;
                i = 0;
            }
            if (optInt == 1 && (optJSONArray = jSONObject.optJSONArray("districts")) != null) {
                int i2 = 0;
                while (i2 < optJSONArray.length()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    GeoFence geoFence = new GeoFence();
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i2);
                    String optString = jSONObject2.optString("citycode");
                    String optString2 = jSONObject2.optString("adcode");
                    String optString3 = jSONObject2.optString("name");
                    String string = jSONObject2.getString("center");
                    DPoint dPoint = new DPoint();
                    if (string != null) {
                        String[] split = string.split(",");
                        str3 = optString;
                        dPoint.setLatitude(Double.parseDouble(split[1]));
                        dPoint.setLongitude(Double.parseDouble(split[0]));
                        geoFence.setCenter(dPoint);
                    } else {
                        str3 = optString;
                    }
                    geoFence.setCustomId(str4);
                    geoFence.setPendingIntentAction(str2);
                    geoFence.setType(3);
                    geoFence.setRadius(f);
                    geoFence.setExpiration(j);
                    geoFence.setActivatesAction(i);
                    StringBuilder sb = new StringBuilder();
                    sb.append(m12415a());
                    geoFence.setFenceId(sb.toString());
                    String optString4 = jSONObject2.optString("polyline");
                    if (optString4 != null) {
                        String[] split2 = optString4.split("\\|");
                        int length = split2.length;
                        i = i;
                        float f2 = Float.MAX_VALUE;
                        int i3 = 0;
                        float f3 = Float.MIN_VALUE;
                        while (i3 < length) {
                            String str5 = split2[i3];
                            DistrictItem districtItem = new DistrictItem();
                            List<DPoint> arrayList3 = new ArrayList<>();
                            districtItem.setCitycode(str3);
                            districtItem.setAdcode(optString2);
                            districtItem.setDistrictName(optString3);
                            String[] split3 = str5.split(";");
                            int i4 = 0;
                            while (i4 < split3.length) {
                                String[] split4 = split3[i4].split(",");
                                if (split4.length > 1) {
                                    String str6 = split4[1];
                                    String str7 = split4[0];
                                    j = j;
                                    double parseDouble = Double.parseDouble(str6);
                                    geoFence = geoFence;
                                    length = length;
                                    arrayList3.add(new DPoint(parseDouble, Double.parseDouble(str7)));
                                } else {
                                    j = j;
                                    geoFence = geoFence;
                                    length = length;
                                }
                                i4++;
                                split3 = split3;
                                optString2 = optString2;
                            }
                            if (arrayList3.size() > 100.0f) {
                                try {
                                    arrayList3 = m12413a(arrayList3, 100.0f);
                                    continue;
                                } catch (Throwable unused) {
                                    return 5;
                                }
                            } else {
                                continue;
                            }
                            arrayList2.add(arrayList3);
                            districtItem.setPolyline(arrayList3);
                            arrayList.add(districtItem);
                            f3 = Math.max(f3, GeoFenceManager.m12608b(dPoint, arrayList3));
                            f2 = Math.min(f2, GeoFenceManager.m12617a(dPoint, arrayList3));
                            i3++;
                            geoFence = geoFence;
                            optString3 = optString3;
                            f = f;
                            split2 = split2;
                            str2 = str2;
                            str4 = str4;
                            str3 = str3;
                            optString2 = optString2;
                            j = j;
                            length = length;
                        }
                        f = f;
                        str2 = str2;
                        str4 = str4;
                        j = j;
                        geoFence.setMaxDis2Center(f3);
                        geoFence.setMinDis2Center(f2);
                        geoFence.setDistrictItemList(arrayList);
                        geoFence.setPointList(arrayList2);
                        if (list != null) {
                            list.add(geoFence);
                        }
                    } else {
                        i = i;
                        f = f;
                        str2 = str2;
                        str4 = str4;
                        j = j;
                    }
                    i2++;
                    optJSONArray = optJSONArray;
                    optInt2 = optInt2;
                }
            }
            return optInt2;
        } catch (Throwable unused2) {
        }
    }
}
