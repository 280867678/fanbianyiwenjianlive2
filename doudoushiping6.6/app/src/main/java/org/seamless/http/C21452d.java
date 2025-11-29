package org.seamless.http;

import com.alipay.sdk.p086g.C2773a;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: org.seamless.http.d */
/* loaded from: classes.dex */
public class C21452d {

    /* renamed from: a */
    protected final Map<String, List<String>> f66280a;

    /* renamed from: a */
    public static C21452d m1471a(Map<String, List<String>> map) {
        C21452d dVar = new C21452d();
        dVar.f66280a.putAll(map);
        return dVar;
    }

    public C21452d() {
        this.f66280a = new LinkedHashMap();
    }

    public C21452d(Map<String, String[]> map) {
        this.f66280a = new LinkedHashMap();
        for (Map.Entry<String, String[]> entry : map.entrySet()) {
            this.f66280a.put(entry.getKey(), Arrays.asList(entry.getValue() != null ? entry.getValue() : new String[0]));
        }
    }

    public C21452d(URL url) {
        this(url.getQuery());
    }

    public C21452d(String str) {
        String[] split;
        String decode;
        this.f66280a = new LinkedHashMap();
        if (str != null) {
            for (String str2 : str.split(C2773a.f5664b)) {
                int indexOf = str2.indexOf(61);
                if (indexOf == -1) {
                    decode = null;
                } else {
                    try {
                        str2 = URLDecoder.decode(str2.substring(0, indexOf), "UTF-8");
                        decode = URLDecoder.decode(str2.substring(indexOf + 1, str2.length()), "UTF-8");
                    } catch (UnsupportedEncodingException unused) {
                        throw new IllegalStateException("Query string is not UTF-8");
                    }
                }
                List<String> list = this.f66280a.get(str2);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f66280a.put(str2, list);
                }
                list.add(decode);
            }
        }
    }

    /* renamed from: a */
    public String m1473a(String str) {
        List<String> list = this.f66280a.get(str);
        return (list == null || list.size() == 0) ? "" : list.get(0);
    }

    /* renamed from: b */
    public String[] m1469b(String str) {
        List<String> list = this.f66280a.get(str);
        if (list == null) {
            return null;
        }
        return (String[]) list.toArray(new String[list.size()]);
    }

    /* renamed from: c */
    public List<String> m1467c(String str) {
        if (this.f66280a.containsKey(str)) {
            return Collections.unmodifiableList(this.f66280a.get(str));
        }
        return null;
    }

    /* renamed from: a */
    public Enumeration<String> m1474a() {
        return Collections.enumeration(this.f66280a.keySet());
    }

    /* renamed from: b */
    public Map<String, String[]> m1470b() {
        TreeMap treeMap = new TreeMap();
        for (Map.Entry<String, List<String>> entry : this.f66280a.entrySet()) {
            List<String> value = entry.getValue();
            treeMap.put(entry.getKey(), value == null ? null : (String[]) value.toArray(new String[value.size()]));
        }
        return treeMap;
    }

    /* renamed from: c */
    public Map<String, List<String>> m1468c() {
        return Collections.unmodifiableMap(this.f66280a);
    }

    /* renamed from: d */
    public boolean m1466d() {
        return this.f66280a.size() == 0;
    }

    /* renamed from: a */
    public C21452d m1472a(String str, String... strArr) {
        HashMap hashMap = new HashMap(m1468c());
        List list = (List) hashMap.get(str);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(str, list);
        }
        list.addAll(Arrays.asList(strArr));
        return m1471a(hashMap);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, List<String>> entry : this.f66280a.entrySet()) {
            for (String str : entry.getValue()) {
                if (!(str == null || str.length() == 0)) {
                    if (sb.length() > 0) {
                        sb.append(C2773a.f5664b);
                    }
                    sb.append(entry.getKey());
                    sb.append("=");
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }
}
