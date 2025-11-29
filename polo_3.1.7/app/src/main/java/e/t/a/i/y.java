package e.t.a.i;

import android.text.TextUtils;
import com.slzhibo.library.http.RequestParams;
import java.util.Map;
import java.util.TreeMap;
import okhttp3.Request;

/* compiled from: SignRequestUtils.java */
/* loaded from: classes2.dex */
public class y {
    public static String a(Request request, TreeMap<String, Object> treeMap, String str) {
        TreeMap treeMap2 = new TreeMap(e.f13860b);
        treeMap2.putAll(treeMap);
        treeMap2.put("timeStampStr", request.header("timeStampStr"));
        treeMap2.put("randomStr", request.header("randomStr"));
        treeMap2.put("deviceId", request.header("deviceId"));
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : treeMap2.entrySet()) {
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            if (!TextUtils.equals(RequestParams.PAGE_SIZE, str2) && !TextUtils.equals(RequestParams.PAGE_NUMBER, str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        return q.b(g.a().f13868a + "_" + sb.toString().toUpperCase());
    }

    public static String b() {
        return String.valueOf(System.currentTimeMillis() / 1000);
    }

    public static String a() {
        return b0.a(16);
    }
}
