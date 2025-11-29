package com.umeng.socialize.p421e.p425d;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.alipay.sdk.p086g.C2773a;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Set;

/* renamed from: com.umeng.socialize.e.d.c */
/* loaded from: classes5.dex */
public class C16325c {

    /* renamed from: a */
    private static final String f50975a = "UTF-8";

    /* renamed from: b */
    private LinkedHashMap<String, Object> f50976b = new LinkedHashMap<>();

    /* renamed from: c */
    private String f50977c;

    public C16325c(String str) {
        this.f50977c = str;
    }

    /* renamed from: a */
    public Object m23212a(String str) {
        return this.f50976b.get(str);
    }

    /* renamed from: a */
    public String m23213a() {
        return this.f50977c;
    }

    @Deprecated
    /* renamed from: a */
    public void m23211a(String str, int i) {
        this.f50976b.put(str, String.valueOf(i));
    }

    @Deprecated
    /* renamed from: a */
    public void m23210a(String str, long j) {
        this.f50976b.put(str, String.valueOf(j));
    }

    /* renamed from: a */
    public void m23209a(String str, Bitmap bitmap) {
        this.f50976b.put(str, bitmap);
    }

    @Deprecated
    /* renamed from: a */
    public void m23208a(String str, Object obj) {
        this.f50976b.put(str, obj.toString());
    }

    @Deprecated
    /* renamed from: a */
    public void m23207a(String str, String str2) {
        this.f50976b.put(str, str2);
    }

    /* renamed from: a */
    public void m23206a(LinkedHashMap<String, Object> linkedHashMap) {
        this.f50976b = linkedHashMap;
    }

    /* renamed from: b */
    public LinkedHashMap<String, Object> m23205b() {
        return this.f50976b;
    }

    /* renamed from: b */
    public void m23204b(String str) {
        if (this.f50976b.containsKey(str)) {
            this.f50976b.remove(str);
            LinkedHashMap<String, Object> linkedHashMap = this.f50976b;
            linkedHashMap.remove(linkedHashMap.get(str));
        }
    }

    /* renamed from: b */
    public void m23203b(String str, int i) {
        this.f50976b.put(str, String.valueOf(i));
    }

    /* renamed from: b */
    public void m23202b(String str, long j) {
        this.f50976b.put(str, String.valueOf(j));
    }

    /* renamed from: b */
    public void m23201b(String str, Object obj) {
        this.f50976b.put(str, obj.toString());
    }

    /* renamed from: b */
    public void m23200b(String str, String str2) {
        this.f50976b.put(str, str2);
    }

    /* renamed from: c */
    public Set<String> m23199c() {
        return this.f50976b.keySet();
    }

    /* renamed from: c */
    public boolean m23198c(String str) {
        return this.f50976b.containsKey(str);
    }

    /* renamed from: d */
    public int m23197d() {
        return this.f50976b.size();
    }

    /* renamed from: d */
    public boolean m23196d(String str) {
        return this.f50976b.containsValue(str);
    }

    /* renamed from: e */
    public String m23195e() {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str : this.f50976b.keySet()) {
            if (z) {
                z = false;
            } else {
                sb.append(C2773a.f5664b);
            }
            Object obj = this.f50976b.get(str);
            if (obj instanceof String) {
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        sb.append(URLEncoder.encode(str, "UTF-8") + "=" + URLEncoder.encode(str2, "UTF-8"));
                    } catch (UnsupportedEncodingException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m23194f() {
        /*
            r3 = this;
            java.util.LinkedHashMap<java.lang.String, java.lang.Object> r0 = r3.f50976b
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto L12
            r0 = 0
            return r0
        L12:
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.LinkedHashMap<java.lang.String, java.lang.Object> r2 = r3.f50976b
            java.lang.Object r1 = r2.get(r1)
            boolean r2 = r1 instanceof java.io.ByteArrayOutputStream
            if (r2 != 0) goto L26
            boolean r1 = r1 instanceof android.graphics.Bitmap
            if (r1 == 0) goto La
        L26:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.socialize.p421e.p425d.C16325c.m23194f():boolean");
    }
}
