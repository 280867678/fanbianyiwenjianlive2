package com.taobao.sophix.p380d;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.taobao.sophix.SophixManager;
import com.taobao.sophix.listener.PatchLoadStatusListener;
import com.taobao.sophix.p374a.C6707b;
import com.taobao.sophix.p375b.C6729b;
import com.taobao.sophix.p379c.AbstractC6732a;
import com.taobao.sophix.p379c.C6734c;
import com.taobao.sophix.p380d.p381a.AbstractC6740c;
import com.taobao.sophix.p380d.p381a.C6738a;
import com.taobao.sophix.p380d.p381a.C6739b;
import com.taobao.sophix.p380d.p382b.C6741a;
import com.taobao.sophix.p380d.p383c.C6742a;
import com.taobao.sophix.p384e.C6745a;
import com.taobao.sophix.p384e.C6747c;
import com.taobao.sophix.p384e.C6748d;
import com.taobao.sophix.p384e.C6749e;
import com.taobao.sophix.p384e.C6752g;
import com.taobao.sophix.p384e.C6755j;
import com.taobao.sophix.p384e.C6758l;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.taobao.sophix.d.a */
/* loaded from: classes.dex */
public class C6735a implements AbstractC6732a {

    /* renamed from: a */
    private String f26449a;

    /* renamed from: b */
    private String f26450b;

    /* renamed from: c */
    private String f26451c;

    /* renamed from: d */
    private String f26452d;

    /* renamed from: e */
    private String f26453e;

    /* renamed from: f */
    private String f26454f;

    /* renamed from: g */
    private String f26455g;

    /* renamed from: h */
    private List<String> f26456h;

    /* renamed from: j */
    private long f26458j;

    /* renamed from: k */
    private String f26459k;

    /* renamed from: i */
    private volatile boolean f26457i = true;

    /* renamed from: l */
    private AtomicBoolean f26460l = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.taobao.sophix.d.a$a */
    /* loaded from: classes.dex */
    public final class C6737a {
        private C6737a() {
        }

        /* renamed from: a */
        public String m4796a() {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                for (String str : C6735a.this.f26456h) {
                    jSONArray.put(str);
                }
                jSONObject.put("tags", jSONArray);
                C6742a.m4785a().m4784a(C6729b.f26429b);
                jSONObject.put("network", C6742a.m4785a().m4779d());
                jSONObject.put(C6817am.f26879P, C6742a.m4785a().m4783b());
                jSONObject.put("stable", C6729b.f26433f ? SdkVersion.MINI_VERSION : "0");
                String str2 = new String(Base64.encode(jSONObject.toString().getBytes(), 2));
                C6749e.m4744b("NetworkManager", "[EnvHeaderBuilder] encode: " + str2, new Object[0]);
                return str2;
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0207 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.io.BufferedInputStream, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.io.ByteArrayOutputStream, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C6741a m4803a(String str, C6734c c6734c) {
        String str2;
        Throwable th;
        ?? r13;
        ?? r12;
        Object obj;
        byte[] bArr;
        String str3 = "x-hotfix-cur-time";
        ?? r8 = 0;
        C6739b c6739b = null;
        int i = 0;
        while (true) {
            try {
                C6739b c6739b2 = new C6739b();
                try {
                    m4808a(c6739b2, str, c6734c);
                    c6739b2.mo4792a();
                    int mo4789b = c6739b2.mo4789b();
                    InputStream inputStream = 200;
                    try {
                        if (mo4789b != 200) {
                            throw new C6707b(mo4789b, "query fail as response code");
                        }
                        try {
                            try {
                                Map<String, List<String>> mo4788c = c6739b2.mo4788c();
                                if (mo4788c != null) {
                                    boolean containsKey = mo4788c.containsKey("x-hotfix-retcode");
                                    inputStream = containsKey;
                                    if (containsKey) {
                                        int i2 = r8 == true ? 1 : 0;
                                        int i3 = r8 == true ? 1 : 0;
                                        int parseInt = Integer.parseInt(mo4788c.get("x-hotfix-retcode").get(i2));
                                        inputStream = parseInt;
                                        if (parseInt != 0) {
                                            String str4 = "query retCode:" + parseInt;
                                            r13 = 21;
                                            r13 = 21;
                                            r13 = 21;
                                            r13 = 21;
                                            r13 = 21;
                                            r13 = 21;
                                            r13 = 21;
                                            char c = 21;
                                            r13 = 21;
                                            int i4 = 22;
                                            r12 = str4;
                                            if (parseInt == 21) {
                                                this.f26457i = r8;
                                            } else if (parseInt != 22) {
                                                switch (parseInt) {
                                                    case -102:
                                                        if (mo4788c.containsKey(str3)) {
                                                            String str5 = mo4788c.get(str3).get(r8);
                                                            if (!TextUtils.isEmpty(str5) && !str5.equals(this.f26459k)) {
                                                                Object[] objArr = new Object[4];
                                                                char c2 = r8 == true ? 1 : 0;
                                                                char c3 = r8 == true ? 1 : 0;
                                                                objArr[c2] = "base date";
                                                                objArr[1] = this.f26459k;
                                                                objArr[2] = "correct date";
                                                                c = 3;
                                                                objArr[3] = str5;
                                                                C6749e.m4742d("NetworkManager", "getPatchRemote", objArr);
                                                                this.f26459k = str5;
                                                            }
                                                        }
                                                        i4 = 16;
                                                        r12 = str4;
                                                        r13 = c;
                                                        break;
                                                    case -101:
                                                        i4 = 15;
                                                        r12 = str4;
                                                        break;
                                                    case -100:
                                                        break;
                                                    default:
                                                        switch (parseInt) {
                                                            case 10:
                                                                break;
                                                            case 11:
                                                                i4 = 17;
                                                                r12 = str4;
                                                                break;
                                                            case 12:
                                                                i4 = 18;
                                                                r12 = "clear patch";
                                                                break;
                                                            default:
                                                                i4 = 31;
                                                                r12 = str4;
                                                                break;
                                                        }
                                                }
                                                throw new C6707b(i4, (String) r12);
                                            } else {
                                                this.f26457i = true;
                                            }
                                            r12 = "no update";
                                            i4 = 6;
                                            throw new C6707b(i4, (String) r12);
                                        }
                                    }
                                }
                                try {
                                    try {
                                        inputStream = c6739b2.mo4787d();
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    try {
                                        r12 = new BufferedInputStream(inputStream);
                                    } catch (IOException e) {
                                        e = e;
                                        throw new C6707b(33, e);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        obj = inputStream;
                                        r12 = 0;
                                        inputStream = obj;
                                        r13 = 0;
                                        C6747c.m4764a((Closeable) inputStream);
                                        C6747c.m4764a((Closeable) r12);
                                        C6747c.m4764a((Closeable) r13);
                                        throw th;
                                    }
                                    try {
                                        r13 = new ByteArrayOutputStream();
                                        try {
                                            bArr = new byte[8192];
                                        } catch (IOException e2) {
                                            e = e2;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            C6747c.m4764a((Closeable) inputStream);
                                            C6747c.m4764a((Closeable) r12);
                                            C6747c.m4764a((Closeable) r13);
                                            throw th;
                                        }
                                    } catch (IOException e3) {
                                        e = e3;
                                        throw new C6707b(33, e);
                                    } catch (Throwable th5) {
                                        th = th5;
                                        inputStream = inputStream;
                                        r12 = r12;
                                        r13 = 0;
                                        C6747c.m4764a((Closeable) inputStream);
                                        C6747c.m4764a((Closeable) r12);
                                        C6747c.m4764a((Closeable) r13);
                                        throw th;
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                } catch (Throwable th6) {
                                    th = th6;
                                    obj = null;
                                }
                                while (true) {
                                    int read = r12.read(bArr);
                                    String str6 = str3;
                                    if (read == -1) {
                                        String str7 = new String(r13.toByteArray());
                                        C6747c.m4764a(inputStream);
                                        C6747c.m4764a((Closeable) r12);
                                        C6747c.m4764a((Closeable) r13);
                                        if (TextUtils.isEmpty(str7)) {
                                            throw new C6707b(34, "no content");
                                        }
                                        if (C6738a.f26466c) {
                                            String m4756a = C6748d.m4756a(str7, this.f26451c);
                                            if (mo4788c == null || !mo4788c.containsKey("x-hotfix-hmac")) {
                                                C6749e.m4742d("NetworkManager", "getPatchRemote", "not found remote hmac");
                                            } else {
                                                String str8 = mo4788c.get("x-hotfix-hmac").get(0);
                                                if (TextUtils.isEmpty(m4756a) || !m4756a.equals(str8)) {
                                                    throw new C6707b(35, "query broken");
                                                }
                                            }
                                        }
                                        C6741a c6741a = new C6741a();
                                        JSONObject jSONObject = new JSONObject(str7);
                                        c6741a.f26471c = jSONObject.optString("file_token");
                                        c6741a.f26469a = jSONObject.optString("file_url");
                                        c6741a.f26470b = jSONObject.getInt("patch_version");
                                        c6741a.f26472d = jSONObject.optString("file_hmac");
                                        if (TextUtils.isEmpty(c6741a.f26471c) || TextUtils.isEmpty(c6741a.f26469a)) {
                                            throw new C6707b(37, "query lack token or url");
                                        }
                                        c6739b2.mo4786e();
                                        return c6741a;
                                    }
                                    try {
                                        r13.write(bArr, 0, read);
                                        str3 = str6;
                                    } catch (IOException e5) {
                                        e = e5;
                                    }
                                    e = e5;
                                    throw new C6707b(33, e);
                                }
                            } catch (C6707b e6) {
                                e = e6;
                                str2 = str3;
                                c6739b = c6739b2;
                                i++;
                                if (i <= 2) {
                                    throw e;
                                }
                                try {
                                    if (e.m4928a() == 6 || e.m4928a() == 18) {
                                        throw e;
                                    }
                                    try {
                                        Thread.sleep(500L);
                                    } catch (InterruptedException unused) {
                                    }
                                    r8 = 0;
                                    C6749e.m4742d("NetworkManager", "getPatchRemote", "retry num", Integer.valueOf(i));
                                    if (c6739b != null) {
                                        c6739b.mo4786e();
                                    }
                                    str3 = str2;
                                } catch (Throwable th7) {
                                    th = th7;
                                    c6739b2 = c6739b;
                                    if (c6739b2 != null) {
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            if (c6739b2 != null) {
                                c6739b2.mo4786e();
                            }
                            throw th;
                        }
                    } catch (C6707b e7) {
                        e = e7;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    str2 = str3;
                    c6739b = c6739b2;
                    try {
                        throw new C6707b(32, th);
                    } catch (C6707b e8) {
                        e = e8;
                        i++;
                        if (i <= 2) {
                        }
                    }
                }
                str3 = str2;
            } catch (Throwable th10) {
                th = th10;
                str2 = str3;
            }
        }
    }

    /* renamed from: a */
    private String m4805a(C6741a c6741a, String str) {
        BufferedInputStream bufferedInputStream;
        FileOutputStream fileOutputStream;
        InputStream mo4787d;
        C6739b c6739b = null;
        r0 = null;
        InputStream inputStream = null;
        c6739b = null;
        try {
            try {
                C6739b c6739b2 = new C6739b();
                try {
                    try {
                        c6739b2.mo4791a(c6741a.f26469a);
                        c6739b2.mo4792a();
                        int mo4789b = c6739b2.mo4789b();
                        if (mo4789b != 200) {
                            throw new C6707b(mo4789b, "download fail as response code");
                        }
                        File file = new File(str, m4804a(c6741a.f26469a, c6741a.f26470b));
                        try {
                            mo4787d = c6739b2.mo4787d();
                            try {
                                bufferedInputStream = new BufferedInputStream(mo4787d);
                                try {
                                    if (file.exists()) {
                                        file.delete();
                                    }
                                    fileOutputStream = new FileOutputStream(file);
                                } catch (IOException e) {
                                    e = e;
                                    fileOutputStream = null;
                                } catch (Throwable th) {
                                    th = th;
                                    fileOutputStream = null;
                                }
                            } catch (IOException e2) {
                                e = e2;
                                bufferedInputStream = null;
                                fileOutputStream = null;
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedInputStream = null;
                                fileOutputStream = null;
                            }
                        } catch (IOException e3) {
                            e = e3;
                            bufferedInputStream = null;
                            fileOutputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedInputStream = null;
                            fileOutputStream = null;
                        }
                        try {
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int read = bufferedInputStream.read(bArr);
                                if (read == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, read);
                            }
                            C6747c.m4764a(mo4787d);
                            C6747c.m4764a(bufferedInputStream);
                            C6747c.m4764a(fileOutputStream);
                            if (C6738a.f26466c) {
                                String m4757a = C6748d.m4757a(file, this.f26451c);
                                String str2 = c6741a.f26472d;
                                if (!TextUtils.isEmpty(str2) && !str2.equals(m4757a)) {
                                    throw new C6707b(10, "download broken");
                                }
                            }
                            String absolutePath = file.getAbsolutePath();
                            c6739b2.mo4786e();
                            return absolutePath;
                        } catch (IOException e4) {
                            e = e4;
                            inputStream = mo4787d;
                            try {
                                throw new C6707b(52, e);
                            } catch (Throwable th4) {
                                th = th4;
                                C6747c.m4764a(inputStream);
                                C6747c.m4764a(bufferedInputStream);
                                C6747c.m4764a(fileOutputStream);
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            inputStream = mo4787d;
                            C6747c.m4764a(inputStream);
                            C6747c.m4764a(bufferedInputStream);
                            C6747c.m4764a(fileOutputStream);
                            throw th;
                        }
                    } catch (IOException e5) {
                        e = e5;
                        c6739b = c6739b2;
                        throw new C6707b(51, e);
                    }
                } catch (Throwable th6) {
                    th = th6;
                    c6739b = c6739b2;
                    if (c6739b != null) {
                        c6739b.mo4786e();
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (IOException e6) {
            e = e6;
        }
    }

    /* renamed from: a */
    private String m4804a(String str, int i) {
        String substring = str.substring(str.lastIndexOf("/") + 1);
        String[] split = substring.split("\\.");
        if (split == null || split.length < 2) {
            return substring + "_" + i + ".patch";
        }
        return split[0] + "_" + i + "." + split[1];
    }

    /* renamed from: a */
    private void m4810a() {
        try {
            String encode = URLEncoder.encode((String) C6729b.f26429b.getClassLoader().loadClass("com.ta.utdid2.device.UTDevice").getDeclaredMethod("getUtdid", Context.class).invoke(null, C6729b.f26429b.getBaseContext()), "UTF-8");
            String str = this.f26454f;
            if (str == null) {
                C6755j.m4720b(C6729b.f26429b, "SP_SOPHIX_DEVICE_ID", encode);
                this.f26454f = encode;
            } else if (encode.equals(str)) {
            } else {
                C6749e.m4741e("NetworkManager", "device id changed! " + encode + " " + this.f26454f, new Object[0]);
            }
        } catch (Throwable th) {
            C6749e.m4750a("NetworkManager", "initDeviceId", th, new Object[0]);
            throw new RuntimeException("fail to include utdid");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4808a(AbstractC6740c abstractC6740c, String str, C6734c c6734c) {
        String str2;
        String str3;
        String m4814b;
        if (!TextUtils.isEmpty(str)) {
            C6749e.m4744b("NetworkManager", "openConnection", "cdn reqUrl", str);
            abstractC6740c.mo4791a(str);
            abstractC6740c.mo4790a("x-hotfix-os", "android");
            abstractC6740c.mo4790a("x-hotfix-sdk-version", SophixManager.VERSION);
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(c6734c.f26442c)) {
            sb.append("/u/");
            sb.append(this.f26450b);
            str2 = File.separator;
            sb.append(str2);
            str3 = this.f26454f;
        } else {
            sb.append("/r/");
            sb.append(this.f26450b);
            str2 = File.separator;
            sb.append(str2);
            sb.append(this.f26454f);
            sb.append(str2);
            str3 = c6734c.f26442c;
        }
        sb.append(str3);
        sb.append(str2);
        sb.append(this.f26449a);
        String str4 = File.separator;
        sb.append(str4);
        sb.append(c6734c.f26443d);
        sb.append(str4);
        String str5 = C6738a.f26465b + C6738a.f26464a + ((CharSequence) sb);
        C6749e.m4744b("NetworkManager", "openConnection", "auth reqUrl", str5);
        abstractC6740c.mo4791a(str5);
        abstractC6740c.mo4790a("x-hotfix-os", "android");
        abstractC6740c.mo4790a("x-hotfix-sdk-version", SophixManager.VERSION);
        abstractC6740c.mo4790a("x-hotfix-info", this.f26453e);
        if (TextUtils.isEmpty(this.f26459k)) {
            this.f26459k = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
        }
        abstractC6740c.mo4790a("x-hotfix-token", C6748d.m4756a(sb.toString() + this.f26459k, this.f26451c));
        if (TextUtils.isEmpty(c6734c.f26442c)) {
            m4814b = "cdate=" + this.f26459k;
        } else {
            m4814b = c6734c.m4814b();
            int i = c6734c.f26448i;
            if (i != -9999) {
                abstractC6740c.mo4790a("x-hotfix-error", String.valueOf(i));
            }
        }
        abstractC6740c.mo4790a("x-hotfix-request-id", c6734c.f26440a);
        abstractC6740c.mo4790a("x-hotfix-ext", m4814b);
        try {
            abstractC6740c.mo4790a("x-hotfix-env", new C6737a().m4796a());
        } catch (Exception e) {
            C6749e.m4744b("NetworkManager", e.getMessage(), e);
        }
    }

    /* renamed from: b */
    private void m4798b() {
        this.f26453e = "osversion=" + Build.VERSION.RELEASE + ",manufacturer=" + Build.MANUFACTURER + ",brand=" + Build.BRAND + ",model=" + Build.MODEL + "," + C6817am.f26980x + "=android";
        this.f26454f = C6755j.m4723a(C6729b.f26429b, "SP_SOPHIX_DEVICE_ID", (String) null);
    }

    /* renamed from: c */
    private void m4797c() {
        try {
            C6729b.f26429b.getClassLoader().loadClass("com.ta.utdid2.device.SophixInvoker").getDeclaredMethod("invokeAlicloudReport", Application.class, String.class).invoke(null, C6729b.f26429b, this.f26450b);
        } catch (Exception e) {
            C6749e.m4750a("NetworkManager", "reportDailyActive fail to invoke ams reporter", e, new Object[0]);
            throw new RuntimeException("may not keep com.alibaba.sdk.android.sender");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d5, code lost:
        r13.f26443d = r12.f26470b;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized String m4802a(String str, C6734c c6734c, PatchLoadStatusListener patchLoadStatusListener) {
        String str2 = null;
        if (!this.f26460l.get()) {
            C6749e.m4742d("NetworkManager", "query fail as not init", new Object[0]);
            return null;
        } else if (TextUtils.isEmpty(this.f26450b)) {
            C6749e.m4742d("NetworkManager", "query fail as appId is empty", new Object[0]);
            return null;
        } else if (C6738a.f26466c && (TextUtils.isEmpty(this.f26451c) || TextUtils.isEmpty(this.f26452d))) {
            C6749e.m4742d("NetworkManager", "query fail as appSecret/rsaSecret is empty", new Object[0]);
            return null;
        } else if (TextUtils.isEmpty(str) && c6734c == null) {
            C6749e.m4742d("NetworkManager", "query fail as param is empty", new Object[0]);
            return null;
        } else {
            m4810a();
            if (TextUtils.isEmpty(this.f26454f)) {
                C6749e.m4742d("NetworkManager", "query fail as can't get device id", new Object[0]);
                return null;
            } else if (this.f26458j != 0 && System.currentTimeMillis() - this.f26458j <= 3000) {
                C6749e.m4742d("NetworkManager", "query fail as two consecutive query should not short than 3s", new Object[0]);
                return null;
            } else {
                this.f26458j = System.currentTimeMillis();
                if (C6738a.f26466c) {
                    m4797c();
                }
                try {
                    C6749e.m4743c("NetworkManager", "query start", new Object[0]);
                    long currentTimeMillis = System.currentTimeMillis();
                    C6741a m4803a = m4803a(str, c6734c);
                    C6749e.m4744b("NetworkManager", "query", "get remote patch", m4803a);
                    int i = c6734c.f26443d;
                    if (i != -1 && m4803a.f26470b <= i) {
                        throw new C6707b(7, "patch version is smaller than current");
                    }
                    String m4805a = m4805a(m4803a, new File(this.f26455g).getParentFile().getAbsolutePath());
                    C6749e.m4744b("NetworkManager", "query", "local server decrypt patch", m4805a);
                    if (!C6745a.m4772a(m4805a, this.f26455g, m4803a.f26471c, this.f26452d) || !new File(this.f26455g).exists()) {
                        throw new C6707b(11, "server decrypt fail");
                    }
                    C6749e.m4743c("NetworkManager", "query", "download success");
                    patchLoadStatusListener.onLoad(0, 9, "download success", m4803a.f26470b);
                    C6755j.m4719b((Context) C6729b.f26429b, "hpatch_clear", false);
                    File file = new File(this.f26455g);
                    c6734c.f26442c = "100";
                    c6734c.f26446g = file.length();
                    c6734c.f26444e = System.currentTimeMillis() - currentTimeMillis;
                    mo4809a(c6734c);
                    if (new File(this.f26455g).exists()) {
                        str2 = this.f26455g;
                    }
                    return str2;
                } catch (C6707b e) {
                    patchLoadStatusListener.onLoad(0, e.m4928a(), e.getMessage(), c6734c.f26443d);
                    if (e.m4928a() == 6) {
                        C6749e.m4743c("NetworkManager", "query", e.getMessage());
                    } else if (e.m4928a() == 18) {
                        C6749e.m4742d("NetworkManager", "query", e.getMessage());
                        C6755j.m4719b((Context) C6729b.f26429b, "hpatch_clear", true);
                    } else {
                        C6749e.m4745b("NetworkManager", "query fail", e, "code", Integer.valueOf(e.m4928a()), "msg", e.getMessage());
                        c6734c.f26442c = "101";
                        c6734c.f26448i = e.m4928a();
                        mo4809a(c6734c);
                    }
                    return null;
                } catch (Throwable th) {
                    patchLoadStatusListener.onLoad(0, 31, th.getMessage(), c6734c.f26443d);
                    c6734c.f26442c = "101";
                    c6734c.f26448i = 31;
                    mo4809a(c6734c);
                    return null;
                }
            }
        }
    }

    @Override // com.taobao.sophix.p379c.AbstractC6732a
    /* renamed from: a */
    public void mo4809a(C6734c c6734c) {
        if (!this.f26460l.get()) {
            return;
        }
        C6749e.m4749a("NetworkManager", "commit", c6734c);
        if (!this.f26457i || !C6752g.m4738a(C6729b.f26429b) || c6734c == null || TextUtils.isEmpty(c6734c.f26442c) || c6734c.f26443d == -1) {
            return;
        }
        if (TextUtils.isEmpty(this.f26454f)) {
            C6749e.m4742d("NetworkManager", "commit", "device id is empty");
            return;
        }
        final C6734c c6734c2 = new C6734c(c6734c);
        C6758l.m4713a(new Runnable() { // from class: com.taobao.sophix.d.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C6739b c6739b = new C6739b();
                    C6735a.this.m4808a(c6739b, (String) null, c6734c2);
                    c6739b.mo4792a();
                    C6749e.m4749a("NetworkManager", "commit success", Integer.valueOf(c6739b.mo4789b()));
                } catch (Throwable th) {
                    C6749e.m4750a("NetworkManager", "commit fail", th, new Object[0]);
                }
            }
        }, "301".equals(c6734c2.f26442c) ? 0L : 3000L);
    }

    /* renamed from: a */
    public synchronized void m4801a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            throw new RuntimeException("app version is null");
        }
        if (!this.f26460l.get()) {
            C6749e.m4743c("NetworkManager", "init", "appVersion", str2);
            this.f26449a = str2;
            File file = new File(str, "download");
            if (!file.exists()) {
                file.mkdirs();
            } else if (C6752g.m4738a(C6729b.f26429b)) {
                C6747c.m4763a(file);
            }
            this.f26455g = new File(file, "sophix-patch.jar").getAbsolutePath();
            ApplicationInfo applicationInfo = C6729b.f26429b.getPackageManager().getApplicationInfo(C6729b.f26429b.getBaseContext().getPackageName(), 128);
            if (TextUtils.isEmpty(this.f26450b)) {
                this.f26450b = String.valueOf(applicationInfo.metaData.get("com.taobao.android.hotfix.IDSECRET"));
            }
            if (TextUtils.isEmpty(this.f26451c)) {
                this.f26451c = String.valueOf(applicationInfo.metaData.get("com.taobao.android.hotfix.APPSECRET"));
            }
            if (TextUtils.isEmpty(this.f26452d)) {
                this.f26452d = String.valueOf(applicationInfo.metaData.get("com.taobao.android.hotfix.RSASECRET"));
            }
            m4798b();
            this.f26460l.set(true);
        }
    }

    /* renamed from: a */
    public void m4800a(String str, String str2, String str3) {
        this.f26450b = str;
        this.f26451c = str2;
        this.f26452d = str3;
    }

    /* renamed from: a */
    public void m4799a(List<String> list) {
        this.f26456h = list;
    }
}
