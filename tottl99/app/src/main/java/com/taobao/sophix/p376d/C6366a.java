package com.taobao.sophix.p376d;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.taobao.sophix.SophixManager;
import com.taobao.sophix.listener.PatchLoadStatusListener;
import com.taobao.sophix.p370a.C6338b;
import com.taobao.sophix.p371b.C6360b;
import com.taobao.sophix.p375c.AbstractC6363a;
import com.taobao.sophix.p375c.C6365c;
import com.taobao.sophix.p376d.p377a.AbstractC6371c;
import com.taobao.sophix.p376d.p377a.C6369a;
import com.taobao.sophix.p376d.p377a.C6370b;
import com.taobao.sophix.p376d.p378b.C6372a;
import com.taobao.sophix.p376d.p379c.C6373a;
import com.taobao.sophix.p380e.C6376a;
import com.taobao.sophix.p380e.C6378c;
import com.taobao.sophix.p380e.C6379d;
import com.taobao.sophix.p380e.C6380e;
import com.taobao.sophix.p380e.C6383g;
import com.taobao.sophix.p380e.C6386j;
import com.taobao.sophix.p380e.C6389l;
import com.umeng.analytics.pro.C6448am;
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
public class C6366a implements AbstractC6363a {

    /* renamed from: a */
    private String f23534a;

    /* renamed from: b */
    private String f23535b;

    /* renamed from: c */
    private String f23536c;

    /* renamed from: d */
    private String f23537d;

    /* renamed from: e */
    private String f23538e;

    /* renamed from: f */
    private String f23539f;

    /* renamed from: g */
    private String f23540g;

    /* renamed from: h */
    private List<String> f23541h;

    /* renamed from: j */
    private long f23543j;

    /* renamed from: k */
    private String f23544k;

    /* renamed from: i */
    private volatile boolean f23542i = true;

    /* renamed from: l */
    private AtomicBoolean f23545l = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.taobao.sophix.d.a$a */
    /* loaded from: classes.dex */
    public final class C6368a {
        private C6368a() {
        }

        /* renamed from: a */
        public String mo23339a() {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                for (String str : C6366a.this.f23541h) {
                    jSONArray.put(str);
                }
                jSONObject.put("tags", jSONArray);
                C6373a.m27448a().mo23348a(C6360b.f23514b);
                jSONObject.put("network", C6373a.m27448a().mo23351d());
                jSONObject.put(C6448am.f23960P, C6373a.m27448a().mo23349b());
                jSONObject.put("stable", C6360b.f23518f ? SdkVersion.MINI_VERSION : "0");
                String str2 = new String(Base64.encode(jSONObject.toString().getBytes(), 2));
                C6380e.m27488b("NetworkManager", "[EnvHeaderBuilder] encode: " + str2, new Object[0]);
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
    private C6372a m27416a(String str, C6365c c6365c) {
        String str2;
        Throwable th;
        ?? r13;
        ?? r12;
        Object obj;
        byte[] bArr;
        String str3 = "x-hotfix-cur-time";
        ?? r8 = 0;
        C6370b c6370b = null;
        int i = 0;
        while (true) {
            try {
                C6370b c6370b2 = new C6370b();
                try {
                    m27421a(c6370b2, str, c6365c);
                    c6370b2.mo23340a();
                    int mo23343b = c6370b2.mo23343b();
                    InputStream inputStream = 200;
                    try {
                        if (mo23343b != 200) {
                            throw new C6338b(mo23343b, "query fail as response code");
                        }
                        try {
                            try {
                                Map<String, List<String>> mo23344c = c6370b2.mo23344c();
                                if (mo23344c != null) {
                                    boolean containsKey = mo23344c.containsKey("x-hotfix-retcode");
                                    inputStream = containsKey;
                                    if (containsKey) {
                                        int i2 = r8 == true ? 1 : 0;
                                        int i3 = r8 == true ? 1 : 0;
                                        int parseInt = Integer.parseInt(mo23344c.get("x-hotfix-retcode").get(i2));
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
                                                this.f23542i = r8;
                                            } else if (parseInt != 22) {
                                                switch (parseInt) {
                                                    case -102:
                                                        if (mo23344c.containsKey(str3)) {
                                                            String str5 = mo23344c.get(str3).get(r8);
                                                            if (!TextUtils.isEmpty(str5) && !str5.equals(this.f23544k)) {
                                                                Object[] objArr = new Object[4];
                                                                char c2 = r8 == true ? 1 : 0;
                                                                char c3 = r8 == true ? 1 : 0;
                                                                objArr[c2] = "base date";
                                                                objArr[1] = this.f23544k;
                                                                objArr[2] = "correct date";
                                                                c = 3;
                                                                objArr[3] = str5;
                                                                C6380e.m27491d("NetworkManager", "getPatchRemote", objArr);
                                                                this.f23544k = str5;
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
                                                throw new C6338b(i4, (String) r12);
                                            } else {
                                                this.f23542i = true;
                                            }
                                            r12 = "no update";
                                            i4 = 6;
                                            throw new C6338b(i4, (String) r12);
                                        }
                                    }
                                }
                                try {
                                    try {
                                        inputStream = c6370b2.mo23345d();
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    try {
                                        r12 = new BufferedInputStream(inputStream);
                                    } catch (IOException e) {
                                        e = e;
                                        throw new C6338b(33, e);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        obj = inputStream;
                                        r12 = 0;
                                        inputStream = obj;
                                        r13 = 0;
                                        C6378c.m27470a((Closeable) inputStream);
                                        C6378c.m27470a((Closeable) r12);
                                        C6378c.m27470a((Closeable) r13);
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
                                            C6378c.m27470a((Closeable) inputStream);
                                            C6378c.m27470a((Closeable) r12);
                                            C6378c.m27470a((Closeable) r13);
                                            throw th;
                                        }
                                    } catch (IOException e3) {
                                        e = e3;
                                        throw new C6338b(33, e);
                                    } catch (Throwable th5) {
                                        th = th5;
                                        inputStream = inputStream;
                                        r12 = r12;
                                        r13 = 0;
                                        C6378c.m27470a((Closeable) inputStream);
                                        C6378c.m27470a((Closeable) r12);
                                        C6378c.m27470a((Closeable) r13);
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
                                        C6378c.m27470a(inputStream);
                                        C6378c.m27470a((Closeable) r12);
                                        C6378c.m27470a((Closeable) r13);
                                        if (TextUtils.isEmpty(str7)) {
                                            throw new C6338b(34, "no content");
                                        }
                                        if (C6369a.f23551c) {
                                            String m27477a = C6379d.m27477a(str7, this.f23536c);
                                            if (mo23344c == null || !mo23344c.containsKey("x-hotfix-hmac")) {
                                                C6380e.m27491d("NetworkManager", "getPatchRemote", "not found remote hmac");
                                            } else {
                                                String str8 = mo23344c.get("x-hotfix-hmac").get(0);
                                                if (TextUtils.isEmpty(m27477a) || !m27477a.equals(str8)) {
                                                    throw new C6338b(35, "query broken");
                                                }
                                            }
                                        }
                                        C6372a c6372a = new C6372a();
                                        JSONObject jSONObject = new JSONObject(str7);
                                        c6372a.f23556c = jSONObject.optString("file_token");
                                        c6372a.f23554a = jSONObject.optString("file_url");
                                        c6372a.f23555b = jSONObject.getInt("patch_version");
                                        c6372a.f23557d = jSONObject.optString("file_hmac");
                                        if (TextUtils.isEmpty(c6372a.f23556c) || TextUtils.isEmpty(c6372a.f23554a)) {
                                            throw new C6338b(37, "query lack token or url");
                                        }
                                        c6370b2.mo23346e();
                                        return c6372a;
                                    }
                                    try {
                                        r13.write(bArr, 0, read);
                                        str3 = str6;
                                    } catch (IOException e5) {
                                        e = e5;
                                    }
                                    e = e5;
                                    throw new C6338b(33, e);
                                }
                            } catch (C6338b e6) {
                                e = e6;
                                str2 = str3;
                                c6370b = c6370b2;
                                i++;
                                if (i <= 2) {
                                    throw e;
                                }
                                try {
                                    if (e.mo23275a() == 6 || e.mo23275a() == 18) {
                                        throw e;
                                    }
                                    try {
                                        Thread.sleep(500L);
                                    } catch (InterruptedException unused) {
                                    }
                                    r8 = 0;
                                    C6380e.m27491d("NetworkManager", "getPatchRemote", "retry num", Integer.valueOf(i));
                                    if (c6370b != null) {
                                        c6370b.mo23346e();
                                    }
                                    str3 = str2;
                                } catch (Throwable th7) {
                                    th = th7;
                                    c6370b2 = c6370b;
                                    if (c6370b2 != null) {
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            if (c6370b2 != null) {
                                c6370b2.mo23346e();
                            }
                            throw th;
                        }
                    } catch (C6338b e7) {
                        e = e7;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    str2 = str3;
                    c6370b = c6370b2;
                    try {
                        throw new C6338b(32, th);
                    } catch (C6338b e8) {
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
    private String m27417a(C6372a c6372a, String str) {
        BufferedInputStream bufferedInputStream;
        FileOutputStream fileOutputStream;
        InputStream mo23345d;
        C6370b c6370b = null;
        r0 = null;
        InputStream inputStream = null;
        c6370b = null;
        try {
            try {
                C6370b c6370b2 = new C6370b();
                try {
                    try {
                        c6370b2.mo23341a(c6372a.f23554a);
                        c6370b2.mo23340a();
                        int mo23343b = c6370b2.mo23343b();
                        if (mo23343b != 200) {
                            throw new C6338b(mo23343b, "download fail as response code");
                        }
                        File file = new File(str, m27418a(c6372a.f23554a, c6372a.f23555b));
                        try {
                            mo23345d = c6370b2.mo23345d();
                            try {
                                bufferedInputStream = new BufferedInputStream(mo23345d);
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
                            C6378c.m27470a(mo23345d);
                            C6378c.m27470a(bufferedInputStream);
                            C6378c.m27470a(fileOutputStream);
                            if (C6369a.f23551c) {
                                String m27476a = C6379d.m27476a(file, this.f23536c);
                                String str2 = c6372a.f23557d;
                                if (!TextUtils.isEmpty(str2) && !str2.equals(m27476a)) {
                                    throw new C6338b(10, "download broken");
                                }
                            }
                            String absolutePath = file.getAbsolutePath();
                            c6370b2.mo23346e();
                            return absolutePath;
                        } catch (IOException e4) {
                            e = e4;
                            inputStream = mo23345d;
                            try {
                                throw new C6338b(52, e);
                            } catch (Throwable th4) {
                                th = th4;
                                C6378c.m27470a(inputStream);
                                C6378c.m27470a(bufferedInputStream);
                                C6378c.m27470a(fileOutputStream);
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            inputStream = mo23345d;
                            C6378c.m27470a(inputStream);
                            C6378c.m27470a(bufferedInputStream);
                            C6378c.m27470a(fileOutputStream);
                            throw th;
                        }
                    } catch (IOException e5) {
                        e = e5;
                        c6370b = c6370b2;
                        throw new C6338b(51, e);
                    }
                } catch (Throwable th6) {
                    th = th6;
                    c6370b = c6370b2;
                    if (c6370b != null) {
                        c6370b.mo23346e();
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
    private String m27418a(String str, int i) {
        String substring = str.substring(str.lastIndexOf("/") + 1);
        String[] split = substring.split("\\.");
        if (split == null || split.length < 2) {
            return substring + "_" + i + ".patch";
        }
        return split[0] + "_" + i + "." + split[1];
    }

    /* renamed from: a */
    private void m27420a() {
        try {
            String encode = URLEncoder.encode((String) C6360b.f23514b.getClassLoader().loadClass("com.ta.utdid2.device.UTDevice").getDeclaredMethod("getUtdid", Context.class).invoke(null, C6360b.f23514b.getBaseContext()), "UTF-8");
            String str = this.f23539f;
            if (str == null) {
                C6386j.m27513b(C6360b.f23514b, "SP_SOPHIX_DEVICE_ID", encode);
                this.f23539f = encode;
            } else if (encode.equals(str)) {
            } else {
                C6380e.m27492e("NetworkManager", "device id changed! " + encode + " " + this.f23539f, new Object[0]);
            }
        } catch (Throwable th) {
            C6380e.m27480a("NetworkManager", "initDeviceId", th, new Object[0]);
            throw new RuntimeException("fail to include utdid");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m27421a(AbstractC6371c abstractC6371c, String str, C6365c c6365c) {
        String str2;
        String str3;
        String mo23332b;
        if (!TextUtils.isEmpty(str)) {
            C6380e.m27488b("NetworkManager", "openConnection", "cdn reqUrl", str);
            abstractC6371c.mo23341a(str);
            abstractC6371c.mo23342a("x-hotfix-os", "android");
            abstractC6371c.mo23342a("x-hotfix-sdk-version", SophixManager.VERSION);
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(c6365c.f23527c)) {
            sb.append("/u/");
            sb.append(this.f23535b);
            str2 = File.separator;
            sb.append(str2);
            str3 = this.f23539f;
        } else {
            sb.append("/r/");
            sb.append(this.f23535b);
            str2 = File.separator;
            sb.append(str2);
            sb.append(this.f23539f);
            sb.append(str2);
            str3 = c6365c.f23527c;
        }
        sb.append(str3);
        sb.append(str2);
        sb.append(this.f23534a);
        String str4 = File.separator;
        sb.append(str4);
        sb.append(c6365c.f23528d);
        sb.append(str4);
        String str5 = C6369a.f23550b + C6369a.f23549a + ((CharSequence) sb);
        C6380e.m27488b("NetworkManager", "openConnection", "auth reqUrl", str5);
        abstractC6371c.mo23341a(str5);
        abstractC6371c.mo23342a("x-hotfix-os", "android");
        abstractC6371c.mo23342a("x-hotfix-sdk-version", SophixManager.VERSION);
        abstractC6371c.mo23342a("x-hotfix-info", this.f23538e);
        if (TextUtils.isEmpty(this.f23544k)) {
            this.f23544k = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
        }
        abstractC6371c.mo23342a("x-hotfix-token", C6379d.m27477a(sb.toString() + this.f23544k, this.f23536c));
        if (TextUtils.isEmpty(c6365c.f23527c)) {
            mo23332b = "cdate=" + this.f23544k;
        } else {
            mo23332b = c6365c.mo23332b();
            int i = c6365c.f23533i;
            if (i != -9999) {
                abstractC6371c.mo23342a("x-hotfix-error", String.valueOf(i));
            }
        }
        abstractC6371c.mo23342a("x-hotfix-request-id", c6365c.f23525a);
        abstractC6371c.mo23342a("x-hotfix-ext", mo23332b);
        try {
            abstractC6371c.mo23342a("x-hotfix-env", new C6368a().mo23339a());
        } catch (Exception e) {
            C6380e.m27488b("NetworkManager", e.getMessage(), e);
        }
    }

    /* renamed from: b */
    private void m27423b() {
        this.f23538e = "osversion=" + Build.VERSION.RELEASE + ",manufacturer=" + Build.MANUFACTURER + ",brand=" + Build.BRAND + ",model=" + Build.MODEL + "," + C6448am.f24061x + "=android";
        this.f23539f = C6386j.m27508a(C6360b.f23514b, "SP_SOPHIX_DEVICE_ID", (String) null);
    }

    /* renamed from: c */
    private void m27424c() {
        try {
            C6360b.f23514b.getClassLoader().loadClass("com.ta.utdid2.device.SophixInvoker").getDeclaredMethod("invokeAlicloudReport", Application.class, String.class).invoke(null, C6360b.f23514b, this.f23535b);
        } catch (Exception e) {
            C6380e.m27480a("NetworkManager", "reportDailyActive fail to invoke ams reporter", e, new Object[0]);
            throw new RuntimeException("may not keep com.alibaba.sdk.android.sender");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d5, code lost:
        r13.f23528d = r12.f23555b;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized String mo23334a(String str, C6365c c6365c, PatchLoadStatusListener patchLoadStatusListener) {
        String str2 = null;
        if (!this.f23545l.get()) {
            C6380e.m27491d("NetworkManager", "query fail as not init", new Object[0]);
            return null;
        } else if (TextUtils.isEmpty(this.f23535b)) {
            C6380e.m27491d("NetworkManager", "query fail as appId is empty", new Object[0]);
            return null;
        } else if (C6369a.f23551c && (TextUtils.isEmpty(this.f23536c) || TextUtils.isEmpty(this.f23537d))) {
            C6380e.m27491d("NetworkManager", "query fail as appSecret/rsaSecret is empty", new Object[0]);
            return null;
        } else if (TextUtils.isEmpty(str) && c6365c == null) {
            C6380e.m27491d("NetworkManager", "query fail as param is empty", new Object[0]);
            return null;
        } else {
            m27420a();
            if (TextUtils.isEmpty(this.f23539f)) {
                C6380e.m27491d("NetworkManager", "query fail as can't get device id", new Object[0]);
                return null;
            } else if (this.f23543j != 0 && System.currentTimeMillis() - this.f23543j <= 3000) {
                C6380e.m27491d("NetworkManager", "query fail as two consecutive query should not short than 3s", new Object[0]);
                return null;
            } else {
                this.f23543j = System.currentTimeMillis();
                if (C6369a.f23551c) {
                    m27424c();
                }
                try {
                    C6380e.m27490c("NetworkManager", "query start", new Object[0]);
                    long currentTimeMillis = System.currentTimeMillis();
                    C6372a m27416a = m27416a(str, c6365c);
                    C6380e.m27488b("NetworkManager", "query", "get remote patch", m27416a);
                    int i = c6365c.f23528d;
                    if (i != -1 && m27416a.f23555b <= i) {
                        throw new C6338b(7, "patch version is smaller than current");
                    }
                    String m27417a = m27417a(m27416a, new File(this.f23540g).getParentFile().getAbsolutePath());
                    C6380e.m27488b("NetworkManager", "query", "local server decrypt patch", m27417a);
                    if (!C6376a.m27461a(m27417a, this.f23540g, m27416a.f23556c, this.f23537d) || !new File(this.f23540g).exists()) {
                        throw new C6338b(11, "server decrypt fail");
                    }
                    C6380e.m27490c("NetworkManager", "query", "download success");
                    patchLoadStatusListener.onLoad(0, 9, "download success", m27416a.f23555b);
                    C6386j.m27514b((Context) C6360b.f23514b, "hpatch_clear", false);
                    File file = new File(this.f23540g);
                    c6365c.f23527c = "100";
                    c6365c.f23531g = file.length();
                    c6365c.f23529e = System.currentTimeMillis() - currentTimeMillis;
                    mo23330a(c6365c);
                    if (new File(this.f23540g).exists()) {
                        str2 = this.f23540g;
                    }
                    return str2;
                } catch (C6338b e) {
                    patchLoadStatusListener.onLoad(0, e.mo23275a(), e.getMessage(), c6365c.f23528d);
                    if (e.mo23275a() == 6) {
                        C6380e.m27490c("NetworkManager", "query", e.getMessage());
                    } else if (e.mo23275a() == 18) {
                        C6380e.m27491d("NetworkManager", "query", e.getMessage());
                        C6386j.m27514b((Context) C6360b.f23514b, "hpatch_clear", true);
                    } else {
                        C6380e.m27487b("NetworkManager", "query fail", e, "code", Integer.valueOf(e.mo23275a()), "msg", e.getMessage());
                        c6365c.f23527c = "101";
                        c6365c.f23533i = e.mo23275a();
                        mo23330a(c6365c);
                    }
                    return null;
                } catch (Throwable th) {
                    patchLoadStatusListener.onLoad(0, 31, th.getMessage(), c6365c.f23528d);
                    c6365c.f23527c = "101";
                    c6365c.f23533i = 31;
                    mo23330a(c6365c);
                    return null;
                }
            }
        }
    }

    @Override // com.taobao.sophix.p375c.AbstractC6363a
    /* renamed from: a */
    public void mo23330a(C6365c c6365c) {
        if (!this.f23545l.get()) {
            return;
        }
        C6380e.m27481a("NetworkManager", "commit", c6365c);
        if (!this.f23542i || !C6383g.m27495a(C6360b.f23514b) || c6365c == null || TextUtils.isEmpty(c6365c.f23527c) || c6365c.f23528d == -1) {
            return;
        }
        if (TextUtils.isEmpty(this.f23539f)) {
            C6380e.m27491d("NetworkManager", "commit", "device id is empty");
            return;
        }
        final C6365c c6365c2 = new C6365c(c6365c);
        C6389l.m27520a(new Runnable() { // from class: com.taobao.sophix.d.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C6370b c6370b = new C6370b();
                    C6366a.this.m27421a(c6370b, (String) null, c6365c2);
                    c6370b.mo23340a();
                    C6380e.m27481a("NetworkManager", "commit success", Integer.valueOf(c6370b.mo23343b()));
                } catch (Throwable th) {
                    C6380e.m27480a("NetworkManager", "commit fail", th, new Object[0]);
                }
            }
        }, "301".equals(c6365c2.f23527c) ? 0L : 3000L);
    }

    /* renamed from: a */
    public synchronized void mo23335a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            throw new RuntimeException("app version is null");
        }
        if (!this.f23545l.get()) {
            C6380e.m27490c("NetworkManager", "init", "appVersion", str2);
            this.f23534a = str2;
            File file = new File(str, "download");
            if (!file.exists()) {
                file.mkdirs();
            } else if (C6383g.m27495a(C6360b.f23514b)) {
                C6378c.m27471a(file);
            }
            this.f23540g = new File(file, "sophix-patch.jar").getAbsolutePath();
            ApplicationInfo applicationInfo = C6360b.f23514b.getPackageManager().getApplicationInfo(C6360b.f23514b.getBaseContext().getPackageName(), 128);
            if (TextUtils.isEmpty(this.f23535b)) {
                this.f23535b = String.valueOf(applicationInfo.metaData.get("com.taobao.android.hotfix.IDSECRET"));
            }
            if (TextUtils.isEmpty(this.f23536c)) {
                this.f23536c = String.valueOf(applicationInfo.metaData.get("com.taobao.android.hotfix.APPSECRET"));
            }
            if (TextUtils.isEmpty(this.f23537d)) {
                this.f23537d = String.valueOf(applicationInfo.metaData.get("com.taobao.android.hotfix.RSASECRET"));
            }
            m27423b();
            this.f23545l.set(true);
        }
    }

    /* renamed from: a */
    public void mo23336a(String str, String str2, String str3) {
        this.f23535b = str;
        this.f23536c = str2;
        this.f23537d = str3;
    }

    /* renamed from: a */
    public void mo23337a(List<String> list) {
        this.f23541h = list;
    }
}
