package com.huawei.updatesdk.p353a.p363b.p368d.p369a;

import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.updatesdk.p353a.p354a.p359c.AbstractC3502f;
import com.huawei.updatesdk.p353a.p354a.p359c.AbstractC3503g;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.huawei.updatesdk.a.b.d.a.c */
/* loaded from: classes.dex */
public class C3517c {

    /* renamed from: a */
    private static String f16463a;

    /* renamed from: b */
    private String f16464b;

    /* renamed from: c */
    private String f16465c = "1.1";

    /* renamed from: a */
    private String m7643a(Field field) throws IllegalAccessException, IllegalArgumentException {
        Object obj = field.get(this);
        if (obj != null && (obj instanceof AbstractC3515b)) {
            return ((AbstractC3515b) obj).m7657a();
        }
        if (obj != null) {
            return String.valueOf(obj);
        }
        return null;
    }

    /* renamed from: a */
    public static void m7644a(String str) {
        f16463a = str;
    }

    /* renamed from: a */
    public String m7645a() {
        return this.f16464b;
    }

    /* renamed from: b */
    public String m7642b() throws IllegalAccessException, IllegalArgumentException, ArrayIndexOutOfBoundsException {
        mo7587c();
        Map<String, Field> e = m7638e();
        String[] strArr = new String[e.size()];
        e.keySet().toArray(strArr);
        Arrays.sort(strArr);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        do {
            String a = m7643a(e.get(strArr[i]));
            if (a != null) {
                String a2 = AbstractC3503g.m7697a(a);
                sb.append(strArr[i]);
                sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                sb.append(a2);
                sb.append(ContainerUtils.FIELD_DELIMITER);
            }
            i++;
        } while (i < strArr.length);
        int length = sb.length();
        if (length > 0) {
            int i2 = length - 1;
            if (sb.charAt(i2) == '&') {
                sb.deleteCharAt(i2);
            }
        }
        return sb.toString();
    }

    /* renamed from: b */
    public void m7641b(String str) {
        this.f16464b = str;
    }

    /* renamed from: c */
    protected void mo7587c() {
    }

    /* renamed from: c */
    public void m7640c(String str) {
        this.f16465c = str;
    }

    /* renamed from: d */
    public String m7639d() {
        return f16463a + "clientApi";
    }

    /* renamed from: e */
    protected Map<String, Field> m7638e() {
        Field[] a;
        HashMap hashMap = new HashMap();
        for (Field field : AbstractC3502f.m7700a(getClass())) {
            field.setAccessible(true);
            String name = field.getName();
            if (name.endsWith("_")) {
                hashMap.put(name.substring(0, name.length() - 1), field);
            }
        }
        return hashMap;
    }
}
