package com.kuaishou.weapon.p0;

import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.Consts;
import com.kuaishou.weapon.p0.C0120;
import com.umeng.analytics.pro.am;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʼ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0089 {
    /* renamed from: ʻ  reason: contains not printable characters */
    public static C0120 m1539(JSONObject jSONObject) {
        try {
            C0120 c0120 = new C0120();
            c0120.m1639(jSONObject.optInt("wk"));
            c0120.m1636(jSONObject.optString("wan"));
            c0120.m1640(jSONObject.optString("wm"));
            c0120.m1642(jSONObject.optInt("wo"));
            c0120.m1645(jSONObject.optInt("wpr"));
            c0120.m1643(jSONObject.optString(C0224.f712));
            c0120.m1648(jSONObject.optInt("ws", 1));
            c0120.m1634(jSONObject.optInt("wh", 0));
            c0120.m1651(jSONObject.optInt("wt"));
            c0120.m1646(jSONObject.optString("wu"));
            c0120.m1649(jSONObject.optString("wv"));
            JSONArray jSONArray = jSONObject.getJSONArray("wa");
            ArrayList arrayList = null;
            for (int i = 0; i < jSONArray.length(); i++) {
                C0120.C0121 c0121 = new C0120.C0121();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                c0121.m1660(jSONObject2.optInt(C0171.f413));
                c0121.m1663(jSONObject2.optInt(am.aI));
                c0121.m1661(jSONObject2.getString(C0171.f410));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c0121);
            }
            c0120.m1637(arrayList);
            C0120.C0122 c0122 = new C0120.C0122();
            JSONObject jSONObject3 = jSONObject.getJSONObject("we");
            c0122.m1666(jSONObject3.optInt("duration"));
            c0122.m1668(jSONObject3.optInt("network"));
            c0120.m1635(c0122);
            return c0120;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static C0169 m1540(JSONObject jSONObject) {
        C0120 m1539 = m1539(jSONObject);
        if (m1539 == null) {
            return null;
        }
        int m1647 = m1539.m1647();
        String m1658 = m1539.m1658();
        String m1657 = m1539.m1657();
        boolean z = true;
        boolean z2 = m1539.m1652() == 1;
        boolean z3 = m1539.m1655() == 1;
        int m1654 = m1539.m1654();
        String m1650 = m1539.m1650();
        String m1653 = m1539.m1653();
        String m1638 = m1539.m1638();
        PackageInfo packageInfo = new PackageInfo();
        try {
            packageInfo.packageName = m1653;
            packageInfo.versionName = m1658;
            ApplicationInfo applicationInfo = new ApplicationInfo();
            if (!TextUtils.isEmpty(m1653) && !TextUtils.isEmpty(m1638) && m1638.startsWith(Consts.DOT)) {
                applicationInfo.name = m1653 + m1638;
                applicationInfo.className = m1653 + m1638;
            }
            applicationInfo.theme = m1539.m1656();
            packageInfo.applicationInfo = applicationInfo;
            List<C0120.C0121> m1633 = m1539.m1633();
            if (m1633 != null && m1633.size() > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < m1633.size(); i++) {
                    ActivityInfo activityInfo = new ActivityInfo();
                    activityInfo.name = m1633.get(i).m1659();
                    activityInfo.theme = m1633.get(i).m1664();
                    activityInfo.labelRes = m1633.get(i).m1662();
                    if (!TextUtils.isEmpty(activityInfo.name)) {
                        arrayList.add(activityInfo);
                    }
                }
                if (arrayList.size() > 0) {
                    packageInfo.activities = (ActivityInfo[]) arrayList.toArray(new ActivityInfo[arrayList.size()]);
                }
            }
        } catch (Throwable unused) {
        }
        C0169 c0169 = new C0169(packageInfo, m1647, m1653, m1658, m1657, m1650);
        c0169.f395 = z2;
        c0169.f397 = m1654;
        int i2 = -1;
        int m1665 = m1539.m1641() != null ? m1539.m1641().m1665() : 0;
        if (m1539.m1641() != null) {
            i2 = m1539.m1641().m1667();
        }
        c0169.f393 = m1665;
        c0169.f394 = i2;
        c0169.f392 = System.currentTimeMillis();
        if (Build.VERSION.SDK_INT <= 29 || !z3) {
            z = z3;
        } else if (m1539.m1644() != 1) {
            z = false;
        }
        c0169.f398 = z;
        return c0169;
    }
}
