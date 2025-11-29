package com.taobao.sophix.p375d;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.taobao.sophix.SophixManager;
import com.taobao.sophix.listener.PatchLoadStatusListener;
import com.taobao.sophix.p369a.C6365b;
import com.taobao.sophix.p370b.C6387b;
import com.taobao.sophix.p374c.AbstractC6390a;
import com.taobao.sophix.p374c.C6392c;
import com.taobao.sophix.p375d.p376a.AbstractC6398c;
import com.taobao.sophix.p375d.p376a.C6396a;
import com.taobao.sophix.p375d.p376a.C6397b;
import com.taobao.sophix.p375d.p377b.C6399a;
import com.taobao.sophix.p375d.p378c.C6400a;
import com.taobao.sophix.p379e.C6403a;
import com.taobao.sophix.p379e.C6405c;
import com.taobao.sophix.p379e.C6406d;
import com.taobao.sophix.p379e.C6407e;
import com.taobao.sophix.p379e.C6410g;
import com.taobao.sophix.p379e.C6413j;
import com.taobao.sophix.p379e.C6416l;
import com.umeng.analytics.pro.C6475am;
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
public class C6393a implements AbstractC6390a {

    /* renamed from: a */
    private String f25691a;

    /* renamed from: b */
    private String f25692b;

    /* renamed from: c */
    private String f25693c;

    /* renamed from: d */
    private String f25694d;

    /* renamed from: e */
    private String f25695e;

    /* renamed from: f */
    private String f25696f;

    /* renamed from: g */
    private String f25697g;

    /* renamed from: h */
    private List<String> f25698h;

    /* renamed from: j */
    private long f25700j;

    /* renamed from: k */
    private String f25701k;

    /* renamed from: i */
    private volatile boolean f25699i = true;

    /* renamed from: l */
    private AtomicBoolean f25702l = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.taobao.sophix.d.a$a */
    /* loaded from: classes.dex */
    public final class C6395a {
        private C6395a() {
        }

        /* renamed from: a */
        public String m4667a() {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                for (String str : C6393a.this.f25698h) {
                    jSONArray.put(str);
                }
                jSONObject.put("tags", jSONArray);
                C6400a.m4656a().m4655a(C6387b.f25671b);
                jSONObject.put("network", C6400a.m4656a().m4650d());
                jSONObject.put(C6475am.f26121P, C6400a.m4656a().m4654b());
                jSONObject.put("stable", C6387b.f25675f ? SdkVersion.MINI_VERSION : "0");
                String str2 = new String(Base64.encode(jSONObject.toString().getBytes(), 2));
                C6407e.m4615b("NetworkManager", "[EnvHeaderBuilder] encode: " + str2, new Object[0]);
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
    private C6399a m4674a(String str, C6392c c6392c) {
        String str2;
        Throwable th;
        ?? r13;
        ?? r12;
        Object obj;
        byte[] bArr;
        String str3 = "x-hotfix-cur-time";
        ?? r8 = 0;
        C6397b c6397b = null;
        int i = 0;
        while (true) {
            try {
                C6397b c6397b2 = new C6397b();
                try {
                    m4679a(c6397b2, str, c6392c);
                    c6397b2.mo4663a();
                    int mo4660b = c6397b2.mo4660b();
                    InputStream inputStream = 200;
                    try {
                        if (mo4660b != 200) {
                            throw new C6365b(mo4660b, "query fail as response code");
                        }
                        try {
                            try {
                                Map<String, List<String>> mo4659c = c6397b2.mo4659c();
                                if (mo4659c != null) {
                                    boolean containsKey = mo4659c.containsKey("x-hotfix-retcode");
                                    inputStream = containsKey;
                                    if (containsKey) {
                                        int i2 = r8 == true ? 1 : 0;
                                        int i3 = r8 == true ? 1 : 0;
                                        int parseInt = Integer.parseInt(mo4659c.get("x-hotfix-retcode").get(i2));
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
                                                this.f25699i = r8;
                                            } else if (parseInt != 22) {
                                                switch (parseInt) {
                                                    case -102:
                                                        if (mo4659c.containsKey(str3)) {
                                                            String str5 = mo4659c.get(str3).get(r8);
                                                            if (!TextUtils.isEmpty(str5) && !str5.equals(this.f25701k)) {
                                                                Object[] objArr = new Object[4];
                                                                char c2 = r8 == true ? 1 : 0;
                                                                char c3 = r8 == true ? 1 : 0;
                                                                objArr[c2] = "base date";
                                                                objArr[1] = this.f25701k;
                                                                objArr[2] = "correct date";
                                                                c = 3;
                                                                objArr[3] = str5;
                                                                C6407e.m4613d("NetworkManager", "getPatchRemote", objArr);
                                                                this.f25701k = str5;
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
                                                throw new C6365b(i4, (String) r12);
                                            } else {
                                                this.f25699i = true;
                                            }
                                            r12 = "no update";
                                            i4 = 6;
                                            throw new C6365b(i4, (String) r12);
                                        }
                                    }
                                }
                                try {
                                    try {
                                        inputStream = c6397b2.mo4658d();
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    try {
                                        r12 = new BufferedInputStream(inputStream);
                                    } catch (IOException e) {
                                        e = e;
                                        throw new C6365b(33, e);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        obj = inputStream;
                                        r12 = 0;
                                        inputStream = obj;
                                        r13 = 0;
                                        C6405c.m4635a((Closeable) inputStream);
                                        C6405c.m4635a((Closeable) r12);
                                        C6405c.m4635a((Closeable) r13);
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
                                            C6405c.m4635a((Closeable) inputStream);
                                            C6405c.m4635a((Closeable) r12);
                                            C6405c.m4635a((Closeable) r13);
                                            throw th;
                                        }
                                    } catch (IOException e3) {
                                        e = e3;
                                        throw new C6365b(33, e);
                                    } catch (Throwable th5) {
                                        th = th5;
                                        inputStream = inputStream;
                                        r12 = r12;
                                        r13 = 0;
                                        C6405c.m4635a((Closeable) inputStream);
                                        C6405c.m4635a((Closeable) r12);
                                        C6405c.m4635a((Closeable) r13);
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
                                        C6405c.m4635a(inputStream);
                                        C6405c.m4635a((Closeable) r12);
                                        C6405c.m4635a((Closeable) r13);
                                        if (TextUtils.isEmpty(str7)) {
                                            throw new C6365b(34, "no content");
                                        }
                                        if (C6396a.f25708c) {
                                            String m4627a = C6406d.m4627a(str7, this.f25693c);
                                            if (mo4659c == null || !mo4659c.containsKey("x-hotfix-hmac")) {
                                                C6407e.m4613d("NetworkManager", "getPatchRemote", "not found remote hmac");
                                            } else {
                                                String str8 = mo4659c.get("x-hotfix-hmac").get(0);
                                                if (TextUtils.isEmpty(m4627a) || !m4627a.equals(str8)) {
                                                    throw new C6365b(35, "query broken");
                                                }
                                            }
                                        }
                                        C6399a c6399a = new C6399a();
                                        JSONObject jSONObject = new JSONObject(str7);
                                        c6399a.f25713c = jSONObject.optString("file_token");
                                        c6399a.f25711a = jSONObject.optString("file_url");
                                        c6399a.f25712b = jSONObject.getInt("patch_version");
                                        c6399a.f25714d = jSONObject.optString("file_hmac");
                                        if (TextUtils.isEmpty(c6399a.f25713c) || TextUtils.isEmpty(c6399a.f25711a)) {
                                            throw new C6365b(37, "query lack token or url");
                                        }
                                        c6397b2.mo4657e();
                                        return c6399a;
                                    }
                                    try {
                                        r13.write(bArr, 0, read);
                                        str3 = str6;
                                    } catch (IOException e5) {
                                        e = e5;
                                    }
                                    e = e5;
                                    throw new C6365b(33, e);
                                }
                            } catch (C6365b e6) {
                                e = e6;
                                str2 = str3;
                                c6397b = c6397b2;
                                i++;
                                if (i <= 2) {
                                    throw e;
                                }
                                try {
                                    if (e.m4799a() == 6 || e.m4799a() == 18) {
                                        throw e;
                                    }
                                    try {
                                        Thread.sleep(500L);
                                    } catch (InterruptedException unused) {
                                    }
                                    r8 = 0;
                                    C6407e.m4613d("NetworkManager", "getPatchRemote", "retry num", Integer.valueOf(i));
                                    if (c6397b != null) {
                                        c6397b.mo4657e();
                                    }
                                    str3 = str2;
                                } catch (Throwable th7) {
                                    th = th7;
                                    c6397b2 = c6397b;
                                    if (c6397b2 != null) {
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            if (c6397b2 != null) {
                                c6397b2.mo4657e();
                            }
                            throw th;
                        }
                    } catch (C6365b e7) {
                        e = e7;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    str2 = str3;
                    c6397b = c6397b2;
                    try {
                        throw new C6365b(32, th);
                    } catch (C6365b e8) {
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
    private String m4676a(C6399a c6399a, String str) {
        BufferedInputStream bufferedInputStream;
        FileOutputStream fileOutputStream;
        InputStream mo4658d;
        C6397b c6397b = null;
        r0 = null;
        InputStream inputStream = null;
        c6397b = null;
        try {
            try {
                C6397b c6397b2 = new C6397b();
                try {
                    try {
                        c6397b2.mo4662a(c6399a.f25711a);
                        c6397b2.mo4663a();
                        int mo4660b = c6397b2.mo4660b();
                        if (mo4660b != 200) {
                            throw new C6365b(mo4660b, "download fail as response code");
                        }
                        File file = new File(str, m4675a(c6399a.f25711a, c6399a.f25712b));
                        try {
                            mo4658d = c6397b2.mo4658d();
                            try {
                                bufferedInputStream = new BufferedInputStream(mo4658d);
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
                            C6405c.m4635a(mo4658d);
                            C6405c.m4635a(bufferedInputStream);
                            C6405c.m4635a(fileOutputStream);
                            if (C6396a.f25708c) {
                                String m4628a = C6406d.m4628a(file, this.f25693c);
                                String str2 = c6399a.f25714d;
                                if (!TextUtils.isEmpty(str2) && !str2.equals(m4628a)) {
                                    throw new C6365b(10, "download broken");
                                }
                            }
                            String absolutePath = file.getAbsolutePath();
                            c6397b2.mo4657e();
                            return absolutePath;
                        } catch (IOException e4) {
                            e = e4;
                            inputStream = mo4658d;
                            try {
                                throw new C6365b(52, e);
                            } catch (Throwable th4) {
                                th = th4;
                                C6405c.m4635a(inputStream);
                                C6405c.m4635a(bufferedInputStream);
                                C6405c.m4635a(fileOutputStream);
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            inputStream = mo4658d;
                            C6405c.m4635a(inputStream);
                            C6405c.m4635a(bufferedInputStream);
                            C6405c.m4635a(fileOutputStream);
                            throw th;
                        }
                    } catch (IOException e5) {
                        e = e5;
                        c6397b = c6397b2;
                        throw new C6365b(51, e);
                    }
                } catch (Throwable th6) {
                    th = th6;
                    c6397b = c6397b2;
                    if (c6397b != null) {
                        c6397b.mo4657e();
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
    private String m4675a(String str, int i) {
        String substring = str.substring(str.lastIndexOf("/") + 1);
        String[] split = substring.split("\\.");
        if (split == null || split.length < 2) {
            return substring + "_" + i + ".patch";
        }
        return split[0] + "_" + i + "." + split[1];
    }

    /* renamed from: a */
    private void m4681a() {
        try {
            String encode = URLEncoder.encode((String) C6387b.f25671b.getClassLoader().loadClass("com.ta.utdid2.device.UTDevice").getDeclaredMethod("getUtdid", Context.class).invoke(null, C6387b.f25671b.getBaseContext()), "UTF-8");
            String str = this.f25696f;
            if (str == null) {
                C6413j.m4591b(C6387b.f25671b, "SP_SOPHIX_DEVICE_ID", encode);
                this.f25696f = encode;
            } else if (encode.equals(str)) {
            } else {
                C6407e.m4612e("NetworkManager", "device id changed! " + encode + " " + this.f25696f, new Object[0]);
            }
        } catch (Throwable th) {
            C6407e.m4621a("NetworkManager", "initDeviceId", th, new Object[0]);
            throw new RuntimeException("fail to include utdid");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4679a(AbstractC6398c abstractC6398c, String str, C6392c c6392c) {
        String str2;
        String str3;
        String m4685b;
        if (!TextUtils.isEmpty(str)) {
            C6407e.m4615b("NetworkManager", "openConnection", "cdn reqUrl", str);
            abstractC6398c.mo4662a(str);
            abstractC6398c.mo4661a("x-hotfix-os", "android");
            abstractC6398c.mo4661a("x-hotfix-sdk-version", SophixManager.VERSION);
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(c6392c.f25684c)) {
            sb.append("/u/");
            sb.append(this.f25692b);
            str2 = File.separator;
            sb.append(str2);
            str3 = this.f25696f;
        } else {
            sb.append("/r/");
            sb.append(this.f25692b);
            str2 = File.separator;
            sb.append(str2);
            sb.append(this.f25696f);
            sb.append(str2);
            str3 = c6392c.f25684c;
        }
        sb.append(str3);
        sb.append(str2);
        sb.append(this.f25691a);
        String str4 = File.separator;
        sb.append(str4);
        sb.append(c6392c.f25685d);
        sb.append(str4);
        String str5 = C6396a.f25707b + C6396a.f25706a + ((CharSequence) sb);
        C6407e.m4615b("NetworkManager", "openConnection", "auth reqUrl", str5);
        abstractC6398c.mo4662a(str5);
        abstractC6398c.mo4661a("x-hotfix-os", "android");
        abstractC6398c.mo4661a("x-hotfix-sdk-version", SophixManager.VERSION);
        abstractC6398c.mo4661a("x-hotfix-info", this.f25695e);
        if (TextUtils.isEmpty(this.f25701k)) {
            this.f25701k = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
        }
        abstractC6398c.mo4661a("x-hotfix-token", C6406d.m4627a(sb.toString() + this.f25701k, this.f25693c));
        if (TextUtils.isEmpty(c6392c.f25684c)) {
            m4685b = "cdate=" + this.f25701k;
        } else {
            m4685b = c6392c.m4685b();
            int i = c6392c.f25690i;
            if (i != -9999) {
                abstractC6398c.mo4661a("x-hotfix-error", String.valueOf(i));
            }
        }
        abstractC6398c.mo4661a("x-hotfix-request-id", c6392c.f25682a);
        abstractC6398c.mo4661a("x-hotfix-ext", m4685b);
        try {
            abstractC6398c.mo4661a("x-hotfix-env", new C6395a().m4667a());
        } catch (Exception e) {
            C6407e.m4615b("NetworkManager", e.getMessage(), e);
        }
    }

    /* renamed from: b */
    private void m4669b() {
        this.f25695e = "osversion=" + Build.VERSION.RELEASE + ",manufacturer=" + Build.MANUFACTURER + ",brand=" + Build.BRAND + ",model=" + Build.MODEL + "," + C6475am.f26222x + "=android";
        this.f25696f = C6413j.m4594a(C6387b.f25671b, "SP_SOPHIX_DEVICE_ID", (String) null);
    }

    /* renamed from: c */
    private void m4668c() {
        try {
            C6387b.f25671b.getClassLoader().loadClass("com.ta.utdid2.device.SophixInvoker").getDeclaredMethod("invokeAlicloudReport", Application.class, String.class).invoke(null, C6387b.f25671b, this.f25692b);
        } catch (Exception e) {
            C6407e.m4621a("NetworkManager", "reportDailyActive fail to invoke ams reporter", e, new Object[0]);
            throw new RuntimeException("may not keep com.alibaba.sdk.android.sender");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d5, code lost:
        r13.f25685d = r12.f25712b;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized String m4673a(String str, C6392c c6392c, PatchLoadStatusListener patchLoadStatusListener) {
        String str2 = null;
        if (!this.f25702l.get()) {
            C6407e.m4613d("NetworkManager", "query fail as not init", new Object[0]);
            return null;
        } else if (TextUtils.isEmpty(this.f25692b)) {
            C6407e.m4613d("NetworkManager", "query fail as appId is empty", new Object[0]);
            return null;
        } else if (C6396a.f25708c && (TextUtils.isEmpty(this.f25693c) || TextUtils.isEmpty(this.f25694d))) {
            C6407e.m4613d("NetworkManager", "query fail as appSecret/rsaSecret is empty", new Object[0]);
            return null;
        } else if (TextUtils.isEmpty(str) && c6392c == null) {
            C6407e.m4613d("NetworkManager", "query fail as param is empty", new Object[0]);
            return null;
        } else {
            m4681a();
            if (TextUtils.isEmpty(this.f25696f)) {
                C6407e.m4613d("NetworkManager", "query fail as can't get device id", new Object[0]);
                return null;
            } else if (this.f25700j != 0 && System.currentTimeMillis() - this.f25700j <= 3000) {
                C6407e.m4613d("NetworkManager", "query fail as two consecutive query should not short than 3s", new Object[0]);
                return null;
            } else {
                this.f25700j = System.currentTimeMillis();
                if (C6396a.f25708c) {
                    m4668c();
                }
                try {
                    C6407e.m4614c("NetworkManager", "query start", new Object[0]);
                    long currentTimeMillis = System.currentTimeMillis();
                    C6399a m4674a = m4674a(str, c6392c);
                    C6407e.m4615b("NetworkManager", "query", "get remote patch", m4674a);
                    int i = c6392c.f25685d;
                    if (i != -1 && m4674a.f25712b <= i) {
                        throw new C6365b(7, "patch version is smaller than current");
                    }
                    String m4676a = m4676a(m4674a, new File(this.f25697g).getParentFile().getAbsolutePath());
                    C6407e.m4615b("NetworkManager", "query", "local server decrypt patch", m4676a);
                    if (!C6403a.m4643a(m4676a, this.f25697g, m4674a.f25713c, this.f25694d) || !new File(this.f25697g).exists()) {
                        throw new C6365b(11, "server decrypt fail");
                    }
                    C6407e.m4614c("NetworkManager", "query", "download success");
                    patchLoadStatusListener.onLoad(0, 9, "download success", m4674a.f25712b);
                    C6413j.m4590b((Context) C6387b.f25671b, "hpatch_clear", false);
                    File file = new File(this.f25697g);
                    c6392c.f25684c = "100";
                    c6392c.f25688g = file.length();
                    c6392c.f25686e = System.currentTimeMillis() - currentTimeMillis;
                    mo4680a(c6392c);
                    if (new File(this.f25697g).exists()) {
                        str2 = this.f25697g;
                    }
                    return str2;
                } catch (C6365b e) {
                    patchLoadStatusListener.onLoad(0, e.m4799a(), e.getMessage(), c6392c.f25685d);
                    if (e.m4799a() == 6) {
                        C6407e.m4614c("NetworkManager", "query", e.getMessage());
                    } else if (e.m4799a() == 18) {
                        C6407e.m4613d("NetworkManager", "query", e.getMessage());
                        C6413j.m4590b((Context) C6387b.f25671b, "hpatch_clear", true);
                    } else {
                        C6407e.m4616b("NetworkManager", "query fail", e, "code", Integer.valueOf(e.m4799a()), "msg", e.getMessage());
                        c6392c.f25684c = "101";
                        c6392c.f25690i = e.m4799a();
                        mo4680a(c6392c);
                    }
                    return null;
                } catch (Throwable th) {
                    patchLoadStatusListener.onLoad(0, 31, th.getMessage(), c6392c.f25685d);
                    c6392c.f25684c = "101";
                    c6392c.f25690i = 31;
                    mo4680a(c6392c);
                    return null;
                }
            }
        }
    }

    @Override // com.taobao.sophix.p374c.AbstractC6390a
    /* renamed from: a */
    public void mo4680a(C6392c c6392c) {
        if (!this.f25702l.get()) {
            return;
        }
        C6407e.m4620a("NetworkManager", "commit", c6392c);
        if (!this.f25699i || !C6410g.m4609a(C6387b.f25671b) || c6392c == null || TextUtils.isEmpty(c6392c.f25684c) || c6392c.f25685d == -1) {
            return;
        }
        if (TextUtils.isEmpty(this.f25696f)) {
            C6407e.m4613d("NetworkManager", "commit", "device id is empty");
            return;
        }
        final C6392c c6392c2 = new C6392c(c6392c);
        C6416l.m4584a(new Runnable() { // from class: com.taobao.sophix.d.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C6397b c6397b = new C6397b();
                    C6393a.this.m4679a(c6397b, (String) null, c6392c2);
                    c6397b.mo4663a();
                    C6407e.m4620a("NetworkManager", "commit success", Integer.valueOf(c6397b.mo4660b()));
                } catch (Throwable th) {
                    C6407e.m4621a("NetworkManager", "commit fail", th, new Object[0]);
                }
            }
        }, "301".equals(c6392c2.f25684c) ? 0L : 3000L);
    }

    /* renamed from: a */
    public synchronized void m4672a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            throw new RuntimeException("app version is null");
        }
        if (!this.f25702l.get()) {
            C6407e.m4614c("NetworkManager", "init", "appVersion", str2);
            this.f25691a = str2;
            File file = new File(str, "download");
            if (!file.exists()) {
                file.mkdirs();
            } else if (C6410g.m4609a(C6387b.f25671b)) {
                C6405c.m4634a(file);
            }
            this.f25697g = new File(file, "sophix-patch.jar").getAbsolutePath();
            ApplicationInfo applicationInfo = C6387b.f25671b.getPackageManager().getApplicationInfo(C6387b.f25671b.getBaseContext().getPackageName(), 128);
            if (TextUtils.isEmpty(this.f25692b)) {
                this.f25692b = String.valueOf(applicationInfo.metaData.get("com.taobao.android.hotfix.IDSECRET"));
            }
            if (TextUtils.isEmpty(this.f25693c)) {
                this.f25693c = String.valueOf(applicationInfo.metaData.get("com.taobao.android.hotfix.APPSECRET"));
            }
            if (TextUtils.isEmpty(this.f25694d)) {
                this.f25694d = String.valueOf(applicationInfo.metaData.get("com.taobao.android.hotfix.RSASECRET"));
            }
            m4669b();
            this.f25702l.set(true);
        }
    }

    /* renamed from: a */
    public void m4671a(String str, String str2, String str3) {
        this.f25692b = str;
        this.f25693c = str2;
        this.f25694d = str3;
    }

    /* renamed from: a */
    public void m4670a(List<String> list) {
        this.f25698h = list;
    }
}
