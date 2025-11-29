package com.vivo.push.p421d;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.vivo.push.p423f.ConfigItem;
import com.vivo.push.p424g.C4596ad;
import com.vivo.push.p424g.C4598s;
import com.vivo.push.p424g.CryptographicTool;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.vivo.push.d.b */
/* loaded from: classes2.dex */
public final class AppConfigSettings extends ICacheSettings<ConfigItem> {
    @Override // com.vivo.push.p421d.ICacheSettings
    /* renamed from: a */
    protected final String mo5296a() {
        return "com.vivo.pushservice.back_up";
    }

    public AppConfigSettings(Context context) {
        super(context);
    }

    @Override // com.vivo.push.p421d.ICacheSettings
    /* renamed from: a */
    public final List<ConfigItem> mo5295a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.trim().split("@#")) {
                String trim = str2.trim();
                String[] split = trim.trim().split(",");
                if (split.length >= 2) {
                    try {
                        arrayList.add(new ConfigItem(split[0], trim.substring(split[0].length() + 1)));
                    } catch (Exception e) {
                        C4598s.m5122d("AppConfigSettings", "str2Clients E: ".concat(String.valueOf(e)));
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.vivo.push.p421d.ICacheSettings
    /* renamed from: b */
    final String mo5294b(String str) throws Exception {
        return new String(CryptographicTool.m5169a(CryptographicTool.m5168a(m5299e()), CryptographicTool.m5168a(m5298f()), Base64.decode(str, 2)), "utf-8");
    }

    /* renamed from: c */
    public final ConfigItem m5307c(String str) {
        synchronized (f19140a) {
            for (T t : this.f19141b) {
                if (!TextUtils.isEmpty(t.m5237a()) && t.m5237a().equals(str)) {
                    return t;
                }
            }
            return null;
        }
    }

    /* renamed from: b */
    public final int m5308b() {
        ConfigItem c = m5307c("push_mode");
        if (c == null || TextUtils.isEmpty(c.m5236b())) {
            return -1;
        }
        try {
            return Integer.parseInt(c.m5236b());
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: a */
    public static boolean m5309a(int i) {
        if (i != -1) {
            return (i & 1) != 0;
        }
        return C4596ad.m5209b("persist.sys.log.ctrl", "no").equals("yes");
    }
}
