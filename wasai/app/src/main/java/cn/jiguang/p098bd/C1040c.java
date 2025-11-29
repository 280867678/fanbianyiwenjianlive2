package cn.jiguang.p098bd;

import android.text.TextUtils;
import cn.jiguang.p116f.C1184c;
import cn.jiguang.p116f.C1186d;
import java.io.File;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.bd.c */
/* loaded from: classes.dex */
public class C1040c {

    /* renamed from: a */
    public long f5610a;

    /* renamed from: b */
    public JSONObject f5611b;

    /* renamed from: c */
    private File f5612c;

    /* renamed from: d */
    private JSONObject f5613d;

    /* renamed from: e */
    private boolean f5614e;

    /* renamed from: f */
    private boolean f5615f;

    private C1040c(File file, JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        this.f5612c = file;
        this.f5613d = jSONObject;
        this.f5611b = jSONObject2;
        this.f5610a = file.length();
        this.f5615f = z;
        this.f5614e = z;
    }

    /* renamed from: a */
    public static C1040c m20319a(File file, Set<String> set) {
        JSONObject a = m20320a(file);
        if (a != null) {
            return new C1040c(file, a, C1186d.m19443a(a, set), false);
        }
        C1184c.m19458a(file);
        return null;
    }

    /* renamed from: a */
    public static C1040c m20318a(File file, JSONObject jSONObject) {
        JSONObject a = m20320a(file);
        if (a != null) {
            return new C1040c(file, a, jSONObject, true);
        }
        C1184c.m19458a(file);
        return null;
    }

    /* renamed from: a */
    public static JSONObject m20320a(File file) {
        JSONObject jSONObject;
        JSONArray optJSONArray;
        try {
            String d = C1184c.m19447d(file);
            if (TextUtils.isEmpty(d) || (optJSONArray = (jSONObject = new JSONObject(d)).optJSONArray("content")) == null) {
                return null;
            }
            if (optJSONArray.length() > 0) {
                return jSONObject;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public boolean m20321a(C1040c cVar, File file) {
        boolean z = true;
        if (cVar != null) {
            try {
                if (this.f5610a + cVar.f5610a <= 40960) {
                    JSONArray jSONArray = this.f5613d.getJSONArray("content");
                    JSONArray jSONArray2 = cVar.f5613d.getJSONArray("content");
                    for (int i = 0; i < jSONArray2.length(); i++) {
                        jSONArray.put(jSONArray2.getJSONObject(i));
                    }
                    this.f5610a += cVar.f5610a;
                    this.f5614e = true;
                    C1184c.m19458a(cVar.f5612c);
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, this.f5612c.getName());
        if (this.f5615f) {
            C1186d.m19442a(this.f5613d, this.f5611b);
        }
        if (this.f5612c.equals(file2)) {
            z = false;
        }
        if (this.f5614e || z) {
            C1184c.m19450b(file2, this.f5613d.toString());
        }
        if (z) {
            C1184c.m19458a(this.f5612c);
        }
        return false;
    }
}
