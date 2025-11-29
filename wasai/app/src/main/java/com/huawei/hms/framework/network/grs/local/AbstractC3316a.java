package com.huawei.hms.framework.network.grs.local;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.local.model.C3322a;
import com.huawei.hms.framework.network.grs.local.model.C3323b;
import com.huawei.hms.framework.network.grs.local.model.C3324c;
import com.huawei.hms.framework.network.grs.local.model.C3325d;
import com.huawei.hms.framework.network.grs.p326c.C3310c;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* renamed from: com.huawei.hms.framework.network.grs.local.a */
/* loaded from: classes.dex */
public abstract class AbstractC3316a {

    /* renamed from: a */
    protected C3322a f15775a;

    /* renamed from: b */
    protected List<C3323b> f15776b;

    /* renamed from: c */
    protected Map<String, String> f15777c = new ConcurrentHashMap(16);

    /* renamed from: d */
    protected boolean f15778d = false;

    /* renamed from: e */
    protected Set<String> f15779e = new HashSet(16);

    /* renamed from: a */
    private Map<String, String> m8794a(List<C3323b> list, GrsBaseInfo grsBaseInfo) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(16);
        concurrentHashMap.put("no_route_country", "no-country");
        for (C3323b bVar : list) {
            if (bVar.m8767b().contains(grsBaseInfo.getIssueCountry())) {
                concurrentHashMap.put(grsBaseInfo.getIssueCountry(), bVar.m8770a());
            }
            if (bVar.m8767b().contains(grsBaseInfo.getRegCountry())) {
                concurrentHashMap.put(grsBaseInfo.getRegCountry(), bVar.m8770a());
            }
            if (bVar.m8767b().contains(grsBaseInfo.getSerCountry())) {
                concurrentHashMap.put(grsBaseInfo.getSerCountry(), bVar.m8770a());
            }
        }
        return concurrentHashMap;
    }

    /* renamed from: d */
    private int m8792d(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        int c = mo8779c(str);
        if (c != 0) {
            return c;
        }
        int a = mo8783a(str);
        return a != 0 ? a : mo8780b(str);
    }

    /* renamed from: e */
    private int m8791e(String str) {
        int c;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        List<C3323b> list = this.f15776b;
        return ((list == null || list.isEmpty()) && (c = mo8779c(str)) != 0) ? c : mo8780b(str);
    }

    /* renamed from: a */
    public abstract int mo8783a(String str);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m8795a(String str, Context context) {
        int i;
        if (m8792d(C3310c.m8806a(str, context)) == 0) {
            Logger.m8956i("AbstractLocalManager", "load APP_CONFIG_FILE success.");
            i = 0;
        } else {
            i = -1;
        }
        try {
            String[] list = context.getAssets().list("");
            if (list == null || list.length <= 0) {
                return i;
            }
            int i2 = i;
            for (String str2 : list) {
                try {
                    if (Pattern.matches("^grs_sdk_global_route_config_[a-zA-Z]+\\.json$", str2) && m8791e(C3310c.m8806a(str2, context)) == 0) {
                        Logger.m8956i("AbstractLocalManager", "load SDK_CONFIG_FILE sucess.");
                        i2 = 0;
                    }
                } catch (IOException unused) {
                    i = i2;
                    Logger.m8952w("AbstractLocalManager", "list assets files fail,please check if according to our standard config json files.");
                    return i;
                }
            }
            return i2;
        } catch (IOException unused2) {
        }
    }

    /* renamed from: a */
    public C3322a m8799a() {
        return this.f15775a;
    }

    /* renamed from: a */
    public String m8796a(GrsBaseInfo grsBaseInfo, String str, String str2) {
        Map<String, String> a = m8797a(grsBaseInfo, str);
        if (a != null) {
            return a.get(str2);
        }
        Logger.m8950w("AbstractLocalManager", "addresses not found by routeby in local config{%s}", str);
        return null;
    }

    /* renamed from: a */
    public Map<String, String> m8797a(GrsBaseInfo grsBaseInfo, String str) {
        if (!this.f15778d) {
            return null;
        }
        C3324c b = this.f15775a.m8771b(str);
        if (b == null) {
            Logger.m8950w("AbstractLocalManager", "service not found in local config{%s}", str);
            return null;
        }
        String a = C3320e.m8778a(b.m8760b(), grsBaseInfo);
        if (a == null) {
            Logger.m8950w("AbstractLocalManager", "country not found by routeby in local config{%s}", b.m8760b());
            return null;
        }
        List<C3323b> c = b.m8758c();
        C3325d b2 = b.m8759b(((c == null || c.size() == 0) ? this.f15777c : m8794a(c, grsBaseInfo)).get(a));
        if (b2 == null) {
            return null;
        }
        return b2.m8753b();
    }

    /* renamed from: a */
    public boolean m8798a(GrsBaseInfo grsBaseInfo) {
        List<C3323b> list = this.f15776b;
        if (list == null || list.isEmpty()) {
            return false;
        }
        this.f15777c.put("no_route_country", "no-country");
        for (C3323b bVar : this.f15776b) {
            if (bVar.m8767b().contains(grsBaseInfo.getIssueCountry())) {
                this.f15777c.put(grsBaseInfo.getIssueCountry(), bVar.m8770a());
            }
            if (bVar.m8767b().contains(grsBaseInfo.getRegCountry())) {
                this.f15777c.put(grsBaseInfo.getRegCountry(), bVar.m8770a());
            }
            if (bVar.m8767b().contains(grsBaseInfo.getSerCountry())) {
                this.f15777c.put(grsBaseInfo.getSerCountry(), bVar.m8770a());
            }
        }
        return true;
    }

    /* renamed from: b */
    public abstract int mo8780b(String str);

    /* renamed from: b */
    public boolean m8793b() {
        return this.f15778d;
    }

    /* renamed from: c */
    public abstract int mo8779c(String str);
}
