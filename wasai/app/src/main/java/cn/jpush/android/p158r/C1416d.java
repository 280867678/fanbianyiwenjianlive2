package cn.jpush.android.p158r;

import android.text.TextUtils;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.C1320a;
import java.io.File;
import java.io.Serializable;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.r.d */
/* loaded from: classes.dex */
public class C1416d implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a */
    public String f6911a;

    /* renamed from: b */
    public String f6912b;

    /* renamed from: c */
    public String f6913c;

    /* renamed from: d */
    public String f6914d;

    /* renamed from: e */
    public String f6915e;

    /* renamed from: f */
    public int f6916f = 0;

    /* renamed from: g */
    public int f6917g = 0;

    /* renamed from: h */
    public int f6918h = 0;

    /* renamed from: i */
    public int f6919i = 0;

    /* renamed from: j */
    public boolean f6920j = true;

    /* renamed from: k */
    public boolean f6921k = false;

    /* renamed from: l */
    public boolean f6922l = false;

    /* renamed from: m */
    public long f6923m = System.currentTimeMillis();

    /* renamed from: cn.jpush.android.r.d$a */
    /* loaded from: classes.dex */
    public static class C1417a {

        /* renamed from: a */
        private final C1416d f6924a = new C1416d();

        /* renamed from: a */
        public C1417a m18150a(int i) {
            this.f6924a.f6918h = i;
            return this;
        }

        /* renamed from: a */
        public C1417a m18149a(String str) {
            this.f6924a.f6911a = str;
            return this;
        }

        /* renamed from: a */
        public C1417a m18148a(boolean z) {
            this.f6924a.f6920j = z;
            return this;
        }

        /* renamed from: a */
        public C1416d m18151a() {
            return this.f6924a;
        }

        /* renamed from: b */
        public C1417a m18147b(String str) {
            this.f6924a.f6912b = str;
            return this;
        }

        /* renamed from: b */
        public C1417a m18146b(boolean z) {
            this.f6924a.f6922l = z;
            return this;
        }

        /* renamed from: c */
        public C1417a m18145c(String str) {
            this.f6924a.f6913c = str;
            return this;
        }

        /* renamed from: d */
        public C1417a m18144d(String str) {
            this.f6924a.f6914d = str;
            return this;
        }

        /* renamed from: e */
        public C1417a m18143e(String str) {
            this.f6924a.f6915e = str;
            return this;
        }
    }

    /* renamed from: a */
    public static C1416d m18156a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            C1416d dVar = new C1416d();
            dVar.f6911a = jSONObject.optString("messageId");
            dVar.f6912b = jSONObject.optString("downloadUrl");
            dVar.f6914d = jSONObject.optString("appIcon");
            dVar.f6913c = jSONObject.optString("appName");
            dVar.f6915e = jSONObject.optString("appPkgName");
            dVar.f6916f = jSONObject.optInt("currentLength");
            dVar.f6917g = jSONObject.optInt("totalLength");
            dVar.f6918h = jSONObject.optInt("status");
            dVar.f6919i = jSONObject.optInt("percent");
            dVar.f6920j = jSONObject.optBoolean("canSwipeCancel");
            dVar.f6921k = jSONObject.optBoolean("isSupportRange");
            dVar.f6922l = jSONObject.optBoolean("isUseRange");
            dVar.f6923m = jSONObject.optLong("addTime");
            return dVar;
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadEntry", "parse download json error, " + th.getMessage());
            return null;
        }
    }

    /* renamed from: d */
    public static C1417a m18153d() {
        return new C1417a();
    }

    /* renamed from: a */
    public String m18157a() {
        try {
            if (TextUtils.isEmpty(this.f6912b)) {
                return UUID.randomUUID().toString();
            }
            String d = C1320a.m18645d(this.f6912b);
            if (TextUtils.isEmpty(d)) {
                d = UUID.randomUUID().toString();
            }
            Logger.m18387ww("InAppDownloadEntry", "download url: " + this.f6912b);
            return d + this.f6912b.substring(this.f6912b.lastIndexOf("."));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    public String m18155b() {
        String a = C1414c.m18163a();
        try {
            if (!TextUtils.isEmpty(a)) {
                File file = new File(a);
                if (!file.exists()) {
                    file.mkdirs();
                }
            }
        } catch (Throwable unused) {
            a = "";
        }
        String a2 = m18157a();
        if (TextUtils.isEmpty(a) || TextUtils.isEmpty(a2)) {
            C1374c.m18377a(this.f6911a, 1291, JPushConstants.mApplicationContext);
            return "";
        }
        return a + File.separator + a2;
    }

    /* renamed from: c */
    public void m18154c() {
        this.f6916f = 0;
        this.f6919i = 0;
    }

    /* renamed from: e */
    public String m18152e() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("messageId", this.f6911a);
            jSONObject.put("downloadUrl", this.f6912b);
            jSONObject.put("appName", this.f6913c);
            jSONObject.put("appIcon", this.f6914d);
            jSONObject.put("appPkgName", this.f6915e);
            jSONObject.put("currentLength", this.f6916f);
            jSONObject.put("totalLength", this.f6917g);
            jSONObject.put("status", this.f6918h);
            jSONObject.put("percent", this.f6919i);
            jSONObject.put("canSwipeCancel", this.f6920j);
            jSONObject.put("isSupportRange", this.f6921k);
            jSONObject.put("isUseRange", this.f6922l);
            jSONObject.put("addTime", this.f6923m);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public boolean equals(Object obj) {
        return obj.hashCode() == hashCode();
    }

    public int hashCode() {
        return this.f6912b.hashCode();
    }

    public String toString() {
        int i = this.f6916f;
        if (this.f6918h == 7) {
            i = this.f6917g;
        }
        return i + " / " + this.f6917g;
    }
}
