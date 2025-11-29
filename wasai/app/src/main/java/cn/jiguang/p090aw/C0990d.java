package cn.jiguang.p090aw;

import android.text.TextUtils;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p089av.C0984c;
import java.util.ArrayList;
import java.util.List;

/* renamed from: cn.jiguang.aw.d */
/* loaded from: classes.dex */
public class C0990d {
    /* renamed from: a */
    public static List<C0984c> m20607a(String str, String str2, String str3, int i) {
        List<C0984c> list;
        C0984c cVar = new C0984c();
        cVar.f5419a = str2;
        cVar.f5420b = str3;
        if (str == null || TextUtils.isEmpty(str)) {
            list = null;
        } else {
            list = C0989c.m20619a(str);
            C0972a.m20678b("JWakePackageHelper", "cache cmd wakeTargets:" + list);
        }
        if (list != null && !list.isEmpty()) {
            int size = list.size() - 1;
            while (true) {
                if (size >= 0) {
                    if (list.get(size).f5419a.equals(str2) && list.get(size).f5420b.equals(str3)) {
                        list.remove(size);
                        break;
                    }
                    size--;
                } else {
                    break;
                }
            }
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        if (i == 1) {
            list.add(cVar);
        }
        return list;
    }
}
