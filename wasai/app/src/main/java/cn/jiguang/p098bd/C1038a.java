package cn.jiguang.p098bd;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.analytics.page.PushSA;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p116f.C1182b;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import com.tencent.cos.xml.BuildConfig;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.bd.a */
/* loaded from: classes.dex */
public class C1038a {

    /* renamed from: c */
    private static volatile C1038a f5605c;

    /* renamed from: d */
    private static final Object f5606d = new Object();

    /* renamed from: a */
    private long f5607a;

    /* renamed from: b */
    private Map<String, Set<String>> f5608b = new HashMap();

    private C1038a() {
    }

    /* renamed from: a */
    public static C1038a m20333a() {
        if (f5605c == null) {
            synchronized (f5606d) {
                if (f5605c == null) {
                    f5605c = new C1038a();
                }
            }
        }
        return f5605c;
    }

    /* renamed from: a */
    private void m20328a(JSONObject jSONObject) {
        if (!(jSONObject == null || jSONObject.length() == 0)) {
            try {
                HashMap hashMap = new HashMap();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    JSONArray optJSONArray = jSONObject.optJSONArray(next);
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    if (optJSONArray != null) {
                        for (int i = 0; i < optJSONArray.length(); i++) {
                            linkedHashSet.add(optJSONArray.getString(i));
                        }
                    }
                    hashMap.put(next, linkedHashSet);
                }
                if (!hashMap.isEmpty()) {
                    this.f5608b = hashMap;
                }
            } catch (JSONException unused) {
            }
        }
    }

    /* renamed from: a */
    public C1038a m20332a(Context context) {
        try {
            long longValue = ((Long) C1193b.m19325a(context, C1192a.m19329x())).longValue();
            if (this.f5607a == 0 || this.f5607a != longValue) {
                this.f5607a = longValue;
                String str = (String) C1193b.m19325a(context, C1192a.m19331v());
                if (!TextUtils.isEmpty(str)) {
                    m20328a(new JSONObject(str));
                }
            }
        } catch (Throwable unused) {
        }
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public String m20330a(String str) {
        if (TextUtils.isEmpty(str)) {
            return BuildConfig.FLAVOR;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -1245458676:
                if (str.equals(PushSA.REPORT_ACTIVE_LAUNCH)) {
                    c = 7;
                    break;
                }
                break;
            case -1177318867:
                if (str.equals("account")) {
                    c = '\f';
                    break;
                }
                break;
            case -1091230153:
                if (str.equals("android_awake_target2")) {
                    c = 2;
                    break;
                }
                break;
            case -1051289244:
                if (str.equals("active_user")) {
                    c = '\t';
                    break;
                }
                break;
            case -1039745817:
                if (str.equals(BuildConfig.FLAVOR)) {
                    c = 14;
                    break;
                }
                break;
            case -820729752:
                if (str.equals(PushSA.REPORT_ACTIVE_TERMINATE)) {
                    c = '\b';
                    break;
                }
                break;
            case -693746763:
                if (str.equals("android_awake")) {
                    c = 1;
                    break;
                }
                break;
            case -295020531:
                if (str.equals("android_notification_state")) {
                    c = '\r';
                    break;
                }
                break;
            case -31313123:
                if (str.equals("android_awake2")) {
                    c = 0;
                    break;
                }
                break;
            case 96275:
                if (str.equals("aa3")) {
                    c = 5;
                    break;
                }
                break;
            case 2986591:
                if (str.equals("aat3")) {
                    c = 6;
                    break;
                }
                break;
            case 93223301:
                if (str.equals("awake")) {
                    c = 4;
                    break;
                }
                break;
            case 907150721:
                if (str.equals("detach_account")) {
                    c = 11;
                    break;
                }
                break;
            case 1350272347:
                if (str.equals("android_awake_target")) {
                    c = 3;
                    break;
                }
                break;
            case 1973539834:
                if (str.equals("identify_account")) {
                    c = '\n';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return "awake";
            case 7:
            case '\b':
            case '\t':
                return "active_user";
            case '\n':
            case 11:
            case '\f':
                return "account";
            case '\r':
                return "android_notification_state";
            case 14:
                break;
            default:
                if (this.f5608b.containsKey(str)) {
                    return str;
                }
                break;
        }
        return BuildConfig.FLAVOR;
    }

    /* renamed from: a */
    public String m20329a(Set<String> set) {
        if (set == null) {
            return BuildConfig.FLAVOR;
        }
        try {
            if (set.isEmpty()) {
                return BuildConfig.FLAVOR;
            }
            String str = null;
            for (String str2 : set) {
                String a = m20330a(str2);
                if (str == null) {
                    str = a;
                } else if (!str.equals(a)) {
                    C1037c.m20337g("AddressGroupManager", "Report JSONArray belong more than one space, using normal-space");
                    return BuildConfig.FLAVOR;
                }
            }
            return str;
        } catch (Throwable unused) {
            return BuildConfig.FLAVOR;
        }
    }

    /* renamed from: a */
    public void m20331a(Context context, JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray("sis_ips");
        long j = JConstants.HOUR;
        try {
            long j2 = jSONObject.getLong("ttl");
            if (j2 >= 0) {
                j = j2;
            }
        } catch (JSONException unused) {
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("ips");
        C1192a[] aVarArr = new C1192a[4];
        aVarArr[0] = C1192a.m19330w().m19365a((C1192a<String>) optJSONArray.toString());
        aVarArr[1] = C1192a.m19328y().m19365a((C1192a<Long>) Long.valueOf(j * 1000));
        aVarArr[2] = C1192a.m19329x().m19365a((C1192a<Long>) Long.valueOf(System.currentTimeMillis()));
        aVarArr[3] = C1192a.m19331v().m19365a((C1192a<String>) (optJSONObject != null ? optJSONObject.toString() : ""));
        C1193b.m19321a(context, aVarArr);
        m20328a(optJSONObject);
    }

    /* renamed from: b */
    public C1038a m20327b(Context context) {
        boolean z;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            m20332a(context);
            long longValue = ((Long) C1193b.m19325a(context, C1192a.m19328y())).longValue();
            if (longValue < 0) {
                longValue = JConstants.HOUR;
            } else if (longValue < JConstants.MIN) {
                longValue = 60000;
            }
            if (longValue > 604800000) {
                longValue = 604800000;
            }
            SimpleDateFormat a = C1182b.m19465a("yyyy-MM-dd HH:mm:ss");
            C1037c.m20344c("AddressGroupManager", "lastUpdateTime=" + a.format(new Date(this.f5607a)) + " now=" + a.format(new Date(currentTimeMillis)) + " expire=" + (longValue / 1000));
            if (this.f5607a == 0 || this.f5607a + longValue < currentTimeMillis) {
                C1037c.m20344c("AddressGroupManager", "cache invalid, fetch new urls");
                if (this.f5608b != null && !this.f5608b.isEmpty()) {
                    z = false;
                    C1047e.m20293a(context, z);
                }
                z = true;
                C1047e.m20293a(context, z);
            }
        } catch (Throwable th) {
            C1037c.m20337g("AddressGroupManager", "refresh e" + th);
        }
        return this;
    }

    /* renamed from: b */
    public Set<String> m20326b(Set<String> set) {
        if (set != null && !set.isEmpty()) {
            Set<String> set2 = null;
            for (String str : set) {
                Set<String> set3 = this.f5608b.get(m20330a(str));
                if (set3 != null && !set3.isEmpty()) {
                    if (set2 == null) {
                        set2 = set3;
                    } else {
                        set2.retainAll(set3);
                    }
                    if (set2.isEmpty()) {
                    }
                }
            }
            return set2;
        }
        return this.f5608b.get(BuildConfig.FLAVOR);
    }
}
