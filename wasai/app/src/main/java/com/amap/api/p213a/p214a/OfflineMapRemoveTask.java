package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;

/* renamed from: com.amap.api.a.a.an */
/* loaded from: classes.dex */
public class OfflineMapRemoveTask {

    /* renamed from: a */
    private Context f8672a;

    public OfflineMapRemoveTask(Context context) {
        this.f8672a = context;
    }

    /* renamed from: a */
    public void m16079a(CityObject agVar) {
        m16077b(agVar);
    }

    /* renamed from: b */
    private boolean m16077b(CityObject agVar) {
        if (agVar == null) {
            return false;
        }
        String pinyin = agVar.getPinyin();
        boolean a = m16078a(pinyin, this.f8672a, "vmap/");
        if (pinyin.equals("quanguogaiyaotu")) {
            pinyin = "quanguo";
        }
        boolean z = true;
        boolean z2 = m16078a(pinyin, this.f8672a, "map/") || a;
        if (!m16076b(Utility.m15965c(agVar.getUrl()), this.f8672a, "map/") && !z2) {
            z = false;
        }
        if (z) {
            agVar.m16170i();
            return z;
        }
        agVar.m16171h();
        return false;
    }

    /* renamed from: a */
    private boolean m16078a(String str, Context context, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String b = C2044en.m15389b(context);
        try {
            File file = new File(b + str2 + str + ".dat");
            if (!file.exists() || Utility.m15970b(file)) {
                try {
                    Utility.m15969b(b + str2);
                    Utility.m15968b(str, context);
                    return true;
                } catch (IOException e) {
                    e.printStackTrace();
                    return false;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return false;
                }
            } else {
                Utility.m15975a("deleteDownload delete some thing wrong!");
                return false;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            return false;
        } catch (Exception e4) {
            e4.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    private boolean m16076b(String str, Context context, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String a = C2044en.m15434a(context);
        try {
            File file = new File(a + str2 + str);
            if (!file.exists() || Utility.m15970b(file)) {
                try {
                    Utility.m15969b(a + str2);
                    Utility.m15968b(str, context);
                    return true;
                } catch (IOException e) {
                    e.printStackTrace();
                    return false;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return false;
                }
            } else {
                Utility.m15975a("deleteDownload delete some thing wrong!");
                return false;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            return false;
        } catch (Exception e4) {
            e4.printStackTrace();
            return false;
        }
    }
}
