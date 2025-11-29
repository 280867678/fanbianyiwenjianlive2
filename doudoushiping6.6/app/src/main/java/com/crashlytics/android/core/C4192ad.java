package com.crashlytics.android.core;

import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.crashlytics.android.core.ad */
/* loaded from: classes2.dex */
class C4192ad {

    /* renamed from: a */
    private static final Charset f12278a = Charset.forName("UTF-8");

    /* renamed from: b */
    private static final String f12279b = "user";

    /* renamed from: c */
    private static final String f12280c = "keys";

    /* renamed from: d */
    private static final String f12281d = ".meta";

    /* renamed from: e */
    private static final String f12282e = "userId";

    /* renamed from: f */
    private static final String f12283f = "userName";

    /* renamed from: g */
    private static final String f12284g = "userEmail";

    /* renamed from: h */
    private final File f12285h;

    public C4192ad(File file) {
        this.f12285h = file;
    }

    /* renamed from: a */
    public void m56585a(String str, C4220ax axVar) {
        Throwable th;
        Exception e;
        String a;
        BufferedWriter bufferedWriter;
        File c = m56580c(str);
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                a = m56587a(axVar);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(c), f12278a));
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedWriter.write(a);
            bufferedWriter.flush();
            CommonUtils.m17908a((Closeable) bufferedWriter, "Failed to close user metadata file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            C17558d.m18063i().mo17992e(C4287m.f12538a, "Error serializing user metadata.", e);
            CommonUtils.m17908a((Closeable) bufferedWriter2, "Failed to close user metadata file.");
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter2 = bufferedWriter;
            CommonUtils.m17908a((Closeable) bufferedWriter2, "Failed to close user metadata file.");
            throw th;
        }
    }

    /* renamed from: a */
    public C4220ax m56586a(String str) {
        Throwable th;
        Exception e;
        FileInputStream fileInputStream;
        File c = m56580c(str);
        if (!c.exists()) {
            return C4220ax.f12345a;
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(c);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            C4220ax e3 = m56578e(CommonUtils.m17905a((InputStream) fileInputStream));
            CommonUtils.m17908a((Closeable) fileInputStream, "Failed to close user metadata file.");
            return e3;
        } catch (Exception e4) {
            e = e4;
            fileInputStream2 = fileInputStream;
            C17558d.m18063i().mo17992e(C4287m.f12538a, "Error deserializing user metadata.", e);
            CommonUtils.m17908a((Closeable) fileInputStream2, "Failed to close user metadata file.");
            return C4220ax.f12345a;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            CommonUtils.m17908a((Closeable) fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
    }

    /* renamed from: a */
    public void m56584a(String str, Map<String, String> map) {
        Throwable th;
        Exception e;
        String a;
        BufferedWriter bufferedWriter;
        File d = m56579d(str);
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                a = m56583a(map);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(d), f12278a));
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedWriter.write(a);
            bufferedWriter.flush();
            CommonUtils.m17908a((Closeable) bufferedWriter, "Failed to close key/value metadata file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            C17558d.m18063i().mo17992e(C4287m.f12538a, "Error serializing key/value metadata.", e);
            CommonUtils.m17908a((Closeable) bufferedWriter2, "Failed to close key/value metadata file.");
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter2 = bufferedWriter;
            CommonUtils.m17908a((Closeable) bufferedWriter2, "Failed to close key/value metadata file.");
            throw th;
        }
    }

    /* renamed from: b */
    public Map<String, String> m56581b(String str) {
        Throwable th;
        Exception e;
        FileInputStream fileInputStream;
        File d = m56579d(str);
        if (!d.exists()) {
            return Collections.emptyMap();
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(d);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            Map<String, String> f = m56577f(CommonUtils.m17905a((InputStream) fileInputStream));
            CommonUtils.m17908a((Closeable) fileInputStream, "Failed to close user metadata file.");
            return f;
        } catch (Exception e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            C17558d.m18063i().mo17992e(C4287m.f12538a, "Error deserializing user metadata.", e);
            CommonUtils.m17908a((Closeable) fileInputStream2, "Failed to close user metadata file.");
            return Collections.emptyMap();
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            CommonUtils.m17908a((Closeable) fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
    }

    /* renamed from: c */
    public File m56580c(String str) {
        File file = this.f12285h;
        return new File(file, str + f12279b + f12281d);
    }

    /* renamed from: d */
    public File m56579d(String str) {
        File file = this.f12285h;
        return new File(file, str + f12280c + f12281d);
    }

    /* renamed from: e */
    private static C4220ax m56578e(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        return new C4220ax(m56582a(jSONObject, "userId"), m56582a(jSONObject, "userName"), m56582a(jSONObject, f12284g));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.crashlytics.android.core.ad$1] */
    /* renamed from: a */
    private static String m56587a(final C4220ax axVar) throws JSONException {
        return new JSONObject() { // from class: com.crashlytics.android.core.ad.1
            {
                put("userId", C4220ax.this.f12346b);
                put("userName", C4220ax.this.f12347c);
                put(C4192ad.f12284g, C4220ax.this.f12348d);
            }
        }.toString();
    }

    /* renamed from: f */
    private static Map<String, String> m56577f(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            hashMap.put(next, m56582a(jSONObject, next));
        }
        return hashMap;
    }

    /* renamed from: a */
    private static String m56583a(Map<String, String> map) throws JSONException {
        return new JSONObject(map).toString();
    }

    /* renamed from: a */
    private static String m56582a(JSONObject jSONObject, String str) {
        if (!jSONObject.isNull(str)) {
            return jSONObject.optString(str, null);
        }
        return null;
    }
}
