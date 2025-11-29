package d.l.c;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.service.g0;
import d.l.a.a.a.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class l6 {
    private static HashMap<String, ArrayList<s6>> a(Context context, List<s6> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        HashMap<String, ArrayList<s6>> hashMap = new HashMap<>();
        for (s6 s6Var : list) {
            a(context, s6Var);
            ArrayList<s6> arrayList = hashMap.get(s6Var.c());
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                hashMap.put(s6Var.c(), arrayList);
            }
            arrayList.add(s6Var);
        }
        return hashMap;
    }

    private static void a(Context context, n6 n6Var, HashMap<String, ArrayList<s6>> hashMap) {
        for (Map.Entry<String, ArrayList<s6>> entry : hashMap.entrySet()) {
            try {
                ArrayList<s6> value = entry.getValue();
                if (!(value == null || value.size() == 0)) {
                    c.m5604a("TinyData is uploaded immediately item size:" + value.size());
                    n6Var.a(value, value.get(0).e(), entry.getKey());
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void a(Context context, n6 n6Var, List<s6> list) {
        HashMap<String, ArrayList<s6>> a2 = a(context, list);
        if (a2 == null || a2.size() == 0) {
            c.m5604a("TinyData TinyDataCacheUploader.uploadTinyData itemsUploading == null || itemsUploading.size() == 0  ts:" + System.currentTimeMillis());
            return;
        }
        a(context, n6Var, a2);
    }

    private static void a(Context context, s6 s6Var) {
        if (s6Var.f10835f) {
            s6Var.a("push_sdk_channel");
        }
        if (TextUtils.isEmpty(s6Var.d())) {
            s6Var.f(g0.a());
        }
        s6Var.b(System.currentTimeMillis());
        if (TextUtils.isEmpty(s6Var.e())) {
            s6Var.e(context.getPackageName());
        }
        if (TextUtils.isEmpty(s6Var.c())) {
            s6Var.e(s6Var.e());
        }
    }
}
