package cn.jiguang.p131u;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p090aw.C0987b;
import cn.jiguang.p090aw.C0991e;
import cn.jiguang.p116f.C1187e;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.AbstractC1225a;
import cn.jiguang.p125o.C1229b;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p135y.C1284c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.u.f */
/* loaded from: classes.dex */
public class C1268f extends AbstractC1225a {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: b */
    private static volatile C1268f f6384b;

    /* renamed from: a */
    private Context f6385a;

    /* renamed from: c */
    private JSONObject f6386c;

    private C1268f() {
    }

    /* renamed from: a */
    public static C1268f m18971a() {
        if (f6384b == null) {
            synchronized (C1268f.class) {
                if (f6384b == null) {
                    f6384b = new C1268f();
                }
            }
        }
        return f6384b;
    }

    /* renamed from: a */
    public static void m18970a(Context context, ArrayList<String> arrayList) {
        if (context == null || arrayList == null) {
            C0972a.m20678b("JDeviceIdsMap", "save DeviceIds fail, context or deviceIds is null");
            return;
        }
        try {
            String q = C1229b.m19152q(context);
            ArrayList arrayList2 = new ArrayList();
            if (!TextUtils.isEmpty(q)) {
                C0972a.m20678b("JDeviceIdsMap", "old share process deviceIds is " + q);
                for (String str : q.split(",")) {
                    arrayList2.add(str);
                }
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(arrayList2);
            linkedHashSet.addAll(arrayList);
            StringBuilder sb = new StringBuilder();
            Iterator it2 = linkedHashSet.iterator();
            while (true) {
                sb.append((String) it2.next());
                if (!it2.hasNext()) {
                    C0972a.m20678b("JDeviceIdsMap", "new share process deviceIds is " + sb.toString());
                    C1229b.m19206A(context, sb.toString());
                    return;
                }
                sb.append(',');
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private boolean m18969a(String str) {
        String p = C1229b.m19154p(this.f6385a);
        if (!TextUtils.isEmpty(p)) {
            return !p.equals(str);
        }
        C0972a.m20678b("JDeviceIdsMap", "dIds cache is empty");
        return true;
    }

    /* renamed from: e */
    private void m18968e() {
        try {
            Object opt = this.f6386c.opt("deviceids");
            if (opt != null) {
                C1229b.m19134z(this.f6385a, opt.toString());
                C0972a.m20678b("JDeviceIdsMap", "dids refresh cache success, dIds: " + opt);
            }
        } catch (Throwable th) {
            C0972a.m20675e("JDeviceIdsMap", "ids encrypted failed, err: " + th.getMessage());
        }
    }

    /* renamed from: e */
    public static void m18967e(Context context, String str) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        if (context == null || TextUtils.isEmpty(str)) {
            C0972a.m20678b("JDeviceIdsMap", "save DeviceId fail, context or deviceId is null");
            return;
        }
        JSONObject jSONObject = null;
        if (C1284c.m18887a(context) && !C1284c.m18885b(context)) {
            C0972a.m20678b("JDeviceIdsMap", "start save deviceId into sd by mediaStore");
            try {
                String a = C1187e.m19437a(context, "jdevice_id_map");
                boolean z = true;
                if (!TextUtils.isEmpty(a)) {
                    String h = C1232d.m19086h(a);
                    C0972a.m20678b("JDeviceIdsMap", "old deviceIds is " + h + " from sd");
                    if (!h.contains(str)) {
                        jSONArray2 = new JSONArray(h);
                    } else {
                        jSONArray2 = null;
                        z = false;
                        if (z && jSONArray2 != null) {
                            C0972a.m20678b("JDeviceIdsMap", "save deviceId " + str + " into sd, new deviceIds is " + jSONArray2.toString());
                            C1187e.m19436a(context, "jdevice_id_map", C1232d.m19089g(jSONArray2.toString()));
                        }
                    }
                } else {
                    jSONArray2 = new JSONArray();
                }
                jSONArray2.put(str);
                if (z) {
                    C0972a.m20678b("JDeviceIdsMap", "save deviceId " + str + " into sd, new deviceIds is " + jSONArray2.toString());
                    C1187e.m19436a(context, "jdevice_id_map", C1232d.m19089g(jSONArray2.toString()));
                }
            } catch (Throwable th) {
                C0972a.m20675e("JDeviceIdsMap", "save deviceId info sd error :" + th);
            }
        }
        if (C1199a.m19304a().m19303a(1400)) {
            try {
                String c = C1284c.m18884c(context);
                C0972a.m20678b("JDeviceIdsMap", "start save deviceId into cb,label is " + c);
                if (TextUtils.isEmpty(c) || (!c.contains("jg_m_data") && !c.contains("ssp_state") && !c.contains("jg_device_id_map"))) {
                    jSONArray = null;
                } else {
                    jSONObject = new JSONObject(c);
                    jSONArray = jSONObject.optJSONArray("jg_device_id_map");
                    C0972a.m20678b("JDeviceIdsMap", "last deviceIds is " + jSONArray.toString());
                }
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                if (jSONArray == null) {
                    jSONArray = new JSONArray();
                }
                if (!jSONArray.toString().contains(str)) {
                    jSONArray.put(str);
                }
                jSONObject.put("jg_device_id_map", jSONArray);
                if (jSONObject != null) {
                    C0972a.m20678b("JDeviceIdsMap", "save deviceId " + str + " into cb, new clipLabel is " + jSONObject.toString());
                    C1284c.m18886a(context, jSONObject.toString());
                }
            } catch (Throwable th2) {
                C0972a.m20675e("JDeviceIdsMap", "save deviceId into cb error, e:" + th2);
            }
        }
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected String mo18965a(Context context) {
        this.f6385a = context;
        return "JDeviceIdsMap";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    public void mo18962c(Context context, String str) {
        String[] split;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String g = C1232d.m19090g(context);
        String q = C1229b.m19152q(context);
        if (!TextUtils.isEmpty(q)) {
            try {
                C0972a.m20675e("JDeviceIdsMap", "collect share process dIds " + q);
                ArrayList arrayList = new ArrayList();
                for (String str2 : q.split(",")) {
                    if (!TextUtils.isEmpty(str2) && !TextUtils.equals(str2, g)) {
                        arrayList.add(str2);
                    }
                }
                if (arrayList.size() > 0) {
                    linkedHashSet.addAll(arrayList);
                }
            } catch (Throwable unused) {
            }
        }
        if (C1284c.m18887a(context) && !C1284c.m18885b(context)) {
            String a = C1187e.m19437a(context, "jdevice_id_map");
            if (!TextUtils.isEmpty(a)) {
                String h = C1232d.m19086h(a);
                C0972a.m20675e("JDeviceIdsMap", "collect sd dIds " + h);
                try {
                    JSONArray jSONArray = new JSONArray(h);
                    int length = jSONArray.length();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < length; i++) {
                        String optString = jSONArray.optString(i);
                        if (!TextUtils.isEmpty(optString) && !TextUtils.equals(optString, g)) {
                            arrayList2.add(optString);
                        }
                    }
                    if (arrayList2.size() > 0) {
                        linkedHashSet.addAll(arrayList2);
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        if (C0987b.m20629b(context).f5414u) {
            C0972a.m20675e("JDeviceIdsMap", "collect waked dIds");
            try {
                JSONArray b = C0991e.m20599b(context);
                if (b != null && b.length() > 0) {
                    C0972a.m20678b("JDeviceIdsMap", "waked dIds is " + b.toString());
                    int length2 = b.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        JSONObject optJSONObject = b.optJSONObject(i2);
                        if (optJSONObject != null) {
                            String optString2 = optJSONObject.optString("di");
                            if (!TextUtils.isEmpty(optString2) && !TextUtils.equals(optString2, g)) {
                                linkedHashSet.add(optString2);
                            }
                        }
                    }
                }
            } catch (Throwable unused3) {
            }
            C0991e.m20597c(context);
        }
        if (C1199a.m19304a().m19303a(1400)) {
            C0972a.m20675e("JDeviceIdsMap", "collect cb dIds");
            String c = C1284c.m18884c(context);
            if (!TextUtils.isEmpty(c)) {
                C0972a.m20678b("JDeviceIdsMap", "cb dIds is " + c);
                try {
                    JSONArray optJSONArray = new JSONObject(c).optJSONArray("jg_device_id_map");
                    if (optJSONArray != null && optJSONArray.length() > 0) {
                        int length3 = optJSONArray.length();
                        for (int i3 = 0; i3 < length3; i3++) {
                            String optString3 = optJSONArray.optString(i3);
                            if (!TextUtils.isEmpty(optString3) && !TextUtils.equals(optString3, g)) {
                                linkedHashSet.add(optString3);
                            }
                        }
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        try {
            if (linkedHashSet.size() > 0) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator it2 = linkedHashSet.iterator();
                do {
                    jSONArray2.put((String) it2.next());
                } while (it2.hasNext());
                jSONArray2.put(g);
                if (!m18969a(jSONArray2.toString())) {
                    C0972a.m20678b("JDeviceIdsMap", "dids not changed, need not report");
                    return;
                }
                if (this.f6386c == null) {
                    this.f6386c = new JSONObject();
                }
                this.f6386c.put("deviceids", jSONArray2);
                C0972a.m20678b("JDeviceIdsMap", "collect success:" + this.f6386c + ", origin dIds : " + jSONArray2.toString());
                super.mo18962c(context, str);
            }
        } catch (Throwable th) {
            C0972a.m20675e("JDeviceIdsMap", "collect dIds fail, error is " + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    public void mo18961d(Context context, String str) {
        JSONObject jSONObject = this.f6386c;
        if (jSONObject == null) {
            C0972a.m20675e("JDeviceIdsMap", "there are no data to report");
            return;
        }
        C1232d.m19122a(context, jSONObject, "device_id_map");
        C1232d.m19127a(context, (Object) this.f6386c);
        super.mo18961d(context, str);
        m18968e();
        C0972a.m20678b("JDeviceIdsMap", str + "report success, reportData: " + this.f6386c);
        this.f6386c = null;
    }
}
