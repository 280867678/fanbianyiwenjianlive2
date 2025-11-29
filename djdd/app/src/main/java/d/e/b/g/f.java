package d.e.b.g;

import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.duoduo.util.w0.d;
import com.duoduo.util.w0.k;
import d.e.b.f.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ConfigMgr.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: c  reason: collision with root package name */
    private static final String f7951c = "ConfigMgr";

    /* renamed from: d  reason: collision with root package name */
    private static final f f7952d = new f();

    /* renamed from: e  reason: collision with root package name */
    private static final String f7953e = "sp_local_config_str_v2";

    /* renamed from: f  reason: collision with root package name */
    private static final String f7954f = "local_config_v2";

    /* renamed from: a  reason: collision with root package name */
    private HashMap<String, c> f7955a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private HashMap<String, String> f7956b = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConfigMgr.java */
    /* loaded from: classes.dex */
    public class a implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f7957a;

        a(com.duoduo.util.w0.f fVar) {
            this.f7957a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(f.f7951c, "网络榜单获取成功：" + this.f7957a.g());
            f.this.a(jSONObject, true);
            if ("Vivo".equals(com.duoduo.util.b.UMENG_CHANNEL)) {
                i.b.a.c.e().c(new z());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConfigMgr.java */
    /* loaded from: classes.dex */
    public class b implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f7959a;

        b(com.duoduo.util.w0.f fVar) {
            this.f7959a = fVar;
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            com.duoduo.util.v0.a.b(f.f7951c, "榜单获取失败：" + this.f7959a.g());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConfigMgr.java */
    /* loaded from: classes.dex */
    public interface c {
        void a(String str);
    }

    private f() {
        a(com.duoduo.util.s0.c.f(f0.b(f7953e)));
    }

    public static f b() {
        return f7952d;
    }

    public void a() {
        com.duoduo.util.w0.f g2 = d.e.b.c.g();
        k.b().a(g2, new a(g2), new b(g2));
    }

    public String b(String str, String str2, String str3) {
        if (this.f7956b.containsKey(str)) {
            try {
                JSONObject jSONObject = new JSONObject(this.f7956b.get(str));
                if (jSONObject.has(str2)) {
                    return jSONObject.getString(str2);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return str3;
    }

    public void a(String str, c cVar) {
        this.f7955a.put(str, cVar);
    }

    public String a(String str, String str2) {
        return this.f7956b.containsKey(str) ? this.f7956b.get(str) : str2;
    }

    public int a(String str, String str2, int i2) {
        if (this.f7956b.containsKey(str)) {
            try {
                JSONObject jSONObject = new JSONObject(this.f7956b.get(str));
                if (jSONObject.has(str2)) {
                    return jSONObject.getInt(str2);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return i2;
    }

    public List<String> b(String str, String str2, List<String> list) {
        if (this.f7956b.containsKey(str)) {
            try {
                JSONObject jSONObject = new JSONObject(this.f7956b.get(str));
                if (jSONObject.has(str2)) {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = jSONObject.getJSONArray(str2);
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        arrayList.add(jSONArray.optString(i2));
                    }
                    return arrayList;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return list;
    }

    public double a(String str, String str2, double d2) {
        if (this.f7956b.containsKey(str)) {
            try {
                return new JSONObject(this.f7956b.get(str)).optDouble(str2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return d2;
    }

    private String b(String str, String str2) {
        if (k0.e(str)) {
            return str2;
        }
        if (k0.e(str2)) {
            return str;
        }
        HashSet hashSet = new HashSet();
        hashSet.addAll(Arrays.asList(str.split("\\|")));
        String[] split = str2.split("\\|");
        StringBuilder sb = new StringBuilder(str);
        for (String str3 : split) {
            if (!k0.e(str3) && !hashSet.contains(str3)) {
                sb.append("|");
                sb.append(str3);
            }
        }
        return sb.toString();
    }

    public List<Integer> a(String str, String str2, List<Integer> list) {
        if (this.f7956b.containsKey(str)) {
            try {
                JSONObject jSONObject = new JSONObject(this.f7956b.get(str));
                if (jSONObject.has(str2)) {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = jSONObject.getJSONArray(str2);
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        arrayList.add(Integer.valueOf(jSONArray.optInt(i2)));
                    }
                    return arrayList;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return list;
    }

    public String a(String str, String str2, String str3) {
        if (this.f7956b.containsKey(str)) {
            try {
                JSONObject jSONObject = new JSONObject(this.f7956b.get(str));
                if (jSONObject.has(str2)) {
                    return b(jSONObject.getString(str2), str3);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return str3;
    }

    private void a(String str) {
        if (!k0.e(str)) {
            try {
                a(new JSONObject(str));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private void a(JSONObject jSONObject) {
        a(jSONObject, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject, boolean z) {
        HashSet<String> hashSet = new HashSet();
        try {
            if (jSONObject.getInt("RetCode") == 200) {
                if (z) {
                    String jSONObject2 = jSONObject.toString();
                    if (!k0.e(jSONObject2) && jSONObject2.length() > 20) {
                        f0.b(f7953e, com.duoduo.util.s0.c.h(jSONObject2));
                    }
                }
                JSONObject jSONObject3 = new JSONObject(jSONObject.optString("ConfigList"));
                Iterator<String> keys = jSONObject3.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    this.f7956b.put(next, jSONObject3.getString(next));
                    if (z && this.f7955a.containsKey(next)) {
                        hashSet.add(next);
                    }
                }
            }
            String f2 = com.duoduo.util.s0.c.f(f0.a(f7954f, (String) null));
            if (z || f2 == null) {
                f2 = jSONObject.optString("Extra");
                f0.b(f7954f, com.duoduo.util.s0.c.h(f2));
            }
            if (!k0.e(f2)) {
                JSONObject jSONObject4 = new JSONObject(f2);
                Iterator<String> keys2 = jSONObject4.keys();
                while (keys2.hasNext()) {
                    String next2 = keys2.next();
                    String optString = jSONObject4.optString(next2);
                    if (this.f7956b.containsKey(next2)) {
                        JSONObject jSONObject5 = new JSONObject(this.f7956b.get(next2));
                        JSONObject jSONObject6 = new JSONObject(optString);
                        Iterator<String> keys3 = jSONObject6.keys();
                        while (keys3.hasNext()) {
                            String next3 = keys3.next();
                            jSONObject5.put(next3, jSONObject6.opt(next3));
                        }
                        this.f7956b.put(next2, jSONObject5.toString());
                    } else {
                        this.f7956b.put(next2, optString);
                    }
                    if (z && this.f7955a.containsKey(next2)) {
                        hashSet.add(next2);
                    }
                }
            }
            if (!hashSet.isEmpty()) {
                for (String str : hashSet) {
                    c cVar = this.f7955a.get(str);
                    if (cVar != null && !k0.e(this.f7956b.get(str))) {
                        cVar.a(this.f7956b.get(str));
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
