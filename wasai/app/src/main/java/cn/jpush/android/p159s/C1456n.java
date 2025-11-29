package cn.jpush.android.p159s;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p141ad.C1324c;
import cn.jpush.android.p141ad.C1333i;
import cn.jpush.android.p163v.C1509d;
import cn.jpush.android.p165x.C1522a;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.s.n */
/* loaded from: classes.dex */
public class C1456n {
    /* renamed from: a */
    public static ArrayList<String> m17901a(ArrayList<String> arrayList, Context context, String str, String str2) {
        String str3;
        ArrayList<String> arrayList2 = new ArrayList<>();
        Logger.m18390v("InAppTemplateHelper", "action:loadH5TemplateImageResources - urlPrefix:" + str);
        boolean z = false;
        try {
            boolean z2 = true;
            if (!C1320a.m18649c(str) || context == null || arrayList.size() <= 0 || TextUtils.isEmpty(str2)) {
                z = true;
            } else {
                Iterator<String> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String next = it2.next();
                    if (TextUtils.isEmpty(next) || next.startsWith(JPushConstants.HTTP_PRE) || next.startsWith(JPushConstants.HTTPS_PRE)) {
                        str3 = next;
                    } else {
                        str3 = str + next;
                    }
                    byte[] a = C1522a.m17629a(str3, 3, (int) NTLMConstants.FLAG_UNIDENTIFIED_4);
                    if (a != null) {
                        Logger.m18398d("InAppTemplateHelper", "download image resource success, path: " + next);
                        if (next.startsWith(JPushConstants.HTTP_PRE) || next.startsWith(JPushConstants.HTTPS_PRE)) {
                            next = C1324c.m18608b(next);
                        }
                        String str4 = C1324c.m18617a(context, "h5_tpl_imgs", 0) + next;
                        boolean a2 = C1324c.m18611a(str4, a);
                        if (a2) {
                            arrayList2.add(str4);
                            Logger.m18398d("InAppTemplateHelper", "download image resource cache to local success, path: " + str4);
                        }
                        Logger.m18390v("InAppTemplateHelper", "Succeed to load image - " + str4 + ", cache local status: " + a2);
                    } else {
                        Logger.m18388w("InAppTemplateHelper", "download image resource failed, path: " + str3);
                        z2 = false;
                    }
                }
                Logger.m18392i("InAppTemplateHelper", "template image resource download completed. local image list: " + arrayList2.toString());
                z = z2;
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppTemplateHelper", "load h5 template image resource failed, " + th.getMessage());
        }
        if (z) {
            return arrayList2;
        }
        return null;
    }

    /* renamed from: a */
    public static LinkedHashMap<String, C1509d> m17903a(Context context) {
        Throwable th;
        LinkedHashMap<String, C1509d> linkedHashMap = new LinkedHashMap<>();
        if (context == null) {
            Logger.m18388w("InAppTemplateHelper", "unexcepted , context is null");
            return linkedHashMap;
        }
        FileInputStream fileInputStream = null;
        try {
            File a = C1324c.m18618a(context, "tpl.cfg.cache");
            if (a != null && a.exists()) {
                FileInputStream fileInputStream2 = new FileInputStream(a);
                try {
                    JSONObject jSONObject = new JSONObject(new String(C1333i.m18577a((InputStream) fileInputStream2)));
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        C1509d a2 = C1509d.m17686a(jSONObject.getJSONObject(keys.next()));
                        if (a2 != null) {
                            linkedHashMap.put(a2.f7262a, a2);
                        }
                    }
                    fileInputStream = fileInputStream2;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    try {
                        Logger.m18388w("InAppTemplateHelper", "load objects error:" + th.getMessage());
                        return linkedHashMap;
                    } finally {
                        C1333i.m18578a((Closeable) fileInputStream);
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static LinkedHashMap<String, C1509d> m17900a(LinkedHashMap<String, C1509d> linkedHashMap) {
        LinkedHashMap<String, C1509d> linkedHashMap2 = new LinkedHashMap<>();
        try {
            ArrayList<Map.Entry> arrayList = new ArrayList(linkedHashMap.entrySet());
            Collections.sort(arrayList, new Comparator<Map.Entry<String, C1509d>>() { // from class: cn.jpush.android.s.n.1
                /* renamed from: a */
                public int compare(Map.Entry<String, C1509d> entry, Map.Entry<String, C1509d> entry2) {
                    if (entry2.getValue().f7264c > entry.getValue().f7264c) {
                        return 1;
                    }
                    return entry2.getValue().f7264c < entry.getValue().f7264c ? -1 : 0;
                }
            });
            for (Map.Entry entry : arrayList) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppTemplateHelper", "sort template file map filed. error: " + th.getMessage());
        }
        return linkedHashMap2;
    }

    /* renamed from: a */
    public static void m17902a(Context context, LinkedHashMap<String, C1509d> linkedHashMap) {
        try {
            File a = C1324c.m18618a(context, "tpl.cfg.cache");
            if (a != null) {
                JSONObject jSONObject = new JSONObject();
                if (linkedHashMap.size() > 20) {
                    linkedHashMap = m17900a(linkedHashMap);
                }
                int i = 0;
                for (Map.Entry<String, C1509d> entry : linkedHashMap.entrySet()) {
                    C1509d value = entry.getValue();
                    if (i < 20) {
                        jSONObject.put(entry.getKey(), value.m17688a());
                    } else {
                        String str = value.f7263b;
                        File file = new File(str);
                        if (file.exists() && file.isFile()) {
                            file.delete();
                            Logger.m18398d("InAppTemplateHelper", "exceed max template cache count, delete old template file: " + str + ", maxCacheCount: 20");
                        }
                    }
                    i++;
                }
                Logger.m18398d("InAppTemplateHelper", "[saveTemplateConfig] template config info: " + jSONObject.toString() + ", templateSize: " + linkedHashMap.values().size());
                C1324c.m18612a(a.getAbsolutePath(), jSONObject.toString());
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppTemplateHelper", "save template config to file failed. error: " + th.getMessage());
        }
    }
}
