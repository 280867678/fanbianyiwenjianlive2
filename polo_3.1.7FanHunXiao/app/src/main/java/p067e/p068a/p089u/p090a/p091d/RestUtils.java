package p067e.p068a.p089u.p090a.p091d;

import com.lzy.okgo.model.Progress;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p067e.p068a.Request;
import p067e.p068a.p097w.StringUtils;

/* renamed from: e.a.u.a.d.n */
/* loaded from: classes.dex */
public class RestUtils {

    /* renamed from: a */
    public static final List<String> f12034a = Arrays.asList("acl", "torrent", "logging", "location", "policy", "requestPayment", "versioning", "versions", "versionId", "notification", "uploadId", "uploads", "partNumber", "website", "delete", "lifecycle", "tagging", "cors", "restore", "replication", "accelerate", "inventory", "analytics", "metrics", "response-cache-control", "response-content-disposition", "response-content-encoding", "response-content-language", "response-content-type", "response-expires");

    /* renamed from: a */
    public static <T> String m10588a(String str, String str2, Request<T> fVar, String str3, Collection<String> collection) {
        StringBuilder sb = new StringBuilder();
        sb.append(str + IOUtils.LINE_SEPARATOR_UNIX);
        Map<String, String> headers = fVar.getHeaders();
        TreeMap treeMap = new TreeMap();
        if (headers != null && headers.size() > 0) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null) {
                    String a = StringUtils.m10466a(key);
                    if ("content-type".equals(a) || "content-md5".equals(a) || Progress.DATE.equals(a) || a.startsWith("x-amz-")) {
                        treeMap.put(a, value);
                    }
                }
            }
        }
        if (treeMap.containsKey("x-amz-date")) {
            treeMap.put(Progress.DATE, "");
        }
        if (str3 != null) {
            treeMap.put(Progress.DATE, str3);
        }
        if (!treeMap.containsKey("content-type")) {
            treeMap.put("content-type", "");
        }
        if (!treeMap.containsKey("content-md5")) {
            treeMap.put("content-md5", "");
        }
        for (Map.Entry<String, String> entry2 : fVar.mo10972e().entrySet()) {
            if (entry2.getKey().startsWith("x-amz-")) {
                treeMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        for (Map.Entry entry3 : treeMap.entrySet()) {
            String str4 = (String) entry3.getKey();
            String str5 = (String) entry3.getValue();
            if (str4.startsWith("x-amz-")) {
                sb.append(str4);
                sb.append(':');
                if (str5 != null) {
                    sb.append(str5);
                }
            } else if (str5 != null) {
                sb.append(str5);
            }
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        sb.append(str2);
        String[] strArr = (String[]) fVar.mo10972e().keySet().toArray(new String[fVar.mo10972e().size()]);
        Arrays.sort(strArr);
        char c = '?';
        for (String str6 : strArr) {
            if (f12034a.contains(str6) || (collection != null && collection.contains(str6))) {
                if (sb.length() == 0) {
                    sb.append(c);
                }
                sb.append(str6);
                String str7 = fVar.mo10972e().get(str6);
                if (str7 != null) {
                    sb.append("=");
                    sb.append(str7);
                }
                c = '&';
            }
        }
        return sb.toString();
    }
}
