package cn.jiguang.p092ay;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.p091ax.C0993a;
import cn.jiguang.p095ba.C1022g;
import com.zhihu.matisse.internal.loader.AlbumLoader;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.ay.b */
/* loaded from: classes.dex */
public class C0998b {

    /* renamed from: a */
    private Context f5468a;

    /* renamed from: b */
    private int f5469b;

    /* renamed from: c */
    private String f5470c;

    /* renamed from: d */
    private int f5471d;

    /* renamed from: e */
    private int f5472e;

    /* renamed from: f */
    private int f5473f;

    /* renamed from: g */
    private int f5474g;

    /* renamed from: h */
    private int f5475h;

    /* renamed from: i */
    private int f5476i;

    /* renamed from: j */
    private Map<String, Integer> f5477j;

    /* renamed from: k */
    private String f5478k;

    public C0998b() {
    }

    public C0998b(Context context, C0997a aVar, int i, int i2) {
        if (aVar != null) {
            this.f5469b = aVar.f5466k;
            this.f5470c = aVar.f5467l;
        }
        this.f5468a = context;
        m20562a(i, i2);
        this.f5477j = new HashMap();
        this.f5478k = C1022g.m20441a(context);
    }

    /* renamed from: a */
    public int m20563a() {
        return this.f5469b;
    }

    /* renamed from: a */
    public void m20562a(int i, int i2) {
        this.f5471d = i;
        this.f5472e = i2;
        String a = C0993a.m20592a(i, 4);
        if (!TextUtils.isEmpty(a)) {
            try {
                this.f5473f = Integer.parseInt(a);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public void m20561a(C0998b bVar) {
        if (equals(bVar)) {
            this.f5474g += bVar.f5474g;
            this.f5475h += bVar.f5475h;
            this.f5476i += bVar.f5476i;
            for (String str : bVar.f5477j.keySet()) {
                if (this.f5477j.containsKey(str)) {
                    Integer num = this.f5477j.get(str);
                    Integer num2 = bVar.f5477j.get(str);
                    if (!(num == null || num2 == null)) {
                        this.f5477j.put(str, Integer.valueOf(num.intValue() + num2.intValue()));
                    }
                } else {
                    Integer num3 = bVar.f5477j.get(str);
                    if (num3 != null) {
                        this.f5477j.put(str, num3);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m20560a(String str) {
        this.f5476i++;
        Integer num = this.f5477j.get(str);
        if (num == null) {
            this.f5477j.put(str, 0);
        } else {
            this.f5477j.put(str, Integer.valueOf(num.intValue() + 1));
        }
    }

    /* renamed from: a */
    public void m20559a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f5469b = jSONObject.optInt("type");
            this.f5470c = jSONObject.optString("cl");
            this.f5472e = jSONObject.optInt("p_ver");
            this.f5471d = jSONObject.optInt("plugin_id");
            this.f5473f = jSONObject.optInt("l_ver");
            this.f5474g = jSONObject.optInt("cnt_start");
            this.f5475h = jSONObject.optInt("cnt_suc");
            this.f5476i = jSONObject.optInt("cnt_fai");
            this.f5478k = jSONObject.optString("process_name");
            JSONArray optJSONArray = jSONObject.optJSONArray("msg");
            this.f5477j = new HashMap();
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    this.f5477j.put(optJSONObject.optString("error_msg"), Integer.valueOf(optJSONObject.optInt(AlbumLoader.COLUMN_COUNT)));
                }
            }
        }
    }

    /* renamed from: b */
    public boolean m20558b() {
        Context context;
        if (TextUtils.isEmpty(this.f5478k) || (context = this.f5468a) == null) {
            return false;
        }
        return !this.f5478k.equals(context.getPackageName());
    }

    /* renamed from: c */
    public void m20557c() {
        this.f5474g++;
    }

    /* renamed from: d */
    public void m20556d() {
        this.f5475h++;
    }

    /* renamed from: e */
    public String m20555e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cl", this.f5470c);
            jSONObject.put("type", this.f5469b);
            jSONObject.put("p_ver", this.f5472e);
            jSONObject.put("plugin_id", this.f5471d);
            jSONObject.put("l_ver", this.f5473f);
            jSONObject.put("cnt_start", this.f5474g);
            jSONObject.put("cnt_suc", this.f5475h);
            jSONObject.put("cnt_fai", this.f5476i);
            jSONObject.put("process_name", this.f5478k);
            Set<String> keySet = this.f5477j.keySet();
            JSONArray jSONArray = new JSONArray();
            for (String str : keySet) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("error_msg", str);
                jSONObject2.put(AlbumLoader.COLUMN_COUNT, this.f5477j.get(str));
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("msg", jSONArray);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0998b bVar = (C0998b) obj;
        if (m20563a() != bVar.m20563a() || this.f5472e != bVar.f5472e || this.f5471d != bVar.f5471d || this.f5473f != bVar.f5473f) {
            return false;
        }
        String str = this.f5470c;
        if (str == null ? bVar.f5470c != null : !str.equals(bVar.f5470c)) {
            return false;
        }
        String str2 = this.f5478k;
        return str2 != null ? str2.equals(bVar.f5478k) : bVar.f5478k == null;
    }

    /* renamed from: f */
    public String m20554f() {
        return this.f5478k;
    }
}
