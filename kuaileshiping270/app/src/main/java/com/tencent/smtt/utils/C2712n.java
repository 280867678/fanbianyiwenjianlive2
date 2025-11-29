package com.tencent.smtt.utils;

import android.annotation.TargetApi;
import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Properties;

/* renamed from: com.tencent.smtt.utils.n */
/* loaded from: classes4.dex */
public class C2712n {

    /* renamed from: c */
    public static C2712n f2109c;

    /* renamed from: a */
    public Context f2110a;

    /* renamed from: b */
    public File f2111b = null;

    /* renamed from: d */
    public String f2112d = "https://log.tbs.qq.com/ajax?c=pu&v=2&k=";

    /* renamed from: e */
    public String f2113e = "https://log.tbs.qq.com/ajax?c=pu&tk=";

    /* renamed from: f */
    public String f2114f = "https://log.tbs.qq.com/ajax?c=dl&k=";

    /* renamed from: g */
    public String f2115g = "https://cfg.imtt.qq.com/tbs?v=2&mk=";

    /* renamed from: h */
    public String f2116h = "https://log.tbs.qq.com/ajax?c=ul&v=2&k=";

    /* renamed from: i */
    public String f2117i = "https://mqqad.html5.qq.com/adjs";

    /* renamed from: j */
    public String f2118j = "https://log.tbs.qq.com/ajax?c=ucfu&k=";

    /* renamed from: k */
    public String f2119k = "";

    /* renamed from: l */
    public String f2120l = "";

    /* renamed from: m */
    public String f2121m = "";

    /* renamed from: n */
    public String f2122n = "https://tbsrecovery.imtt.qq.com/getconfig";

    @TargetApi(11)
    public C2712n(Context context) {
        this.f2110a = null;
        TbsLog.m208w("TbsCommonConfig", "TbsCommonConfig constructing...");
        this.f2110a = context.getApplicationContext();
        m70k();
    }

    /* renamed from: a */
    public static synchronized C2712n m81a() {
        C2712n nVar;
        synchronized (C2712n.class) {
            nVar = f2109c;
        }
        return nVar;
    }

    /* renamed from: a */
    public static synchronized C2712n m80a(Context context) {
        C2712n nVar;
        synchronized (C2712n.class) {
            if (f2109c == null) {
                f2109c = new C2712n(context);
            }
            nVar = f2109c;
        }
        return nVar;
    }

    /* renamed from: k */
    private synchronized void m70k() {
        Throwable th;
        File l;
        BufferedInputStream bufferedInputStream = null;
        try {
            l = m69l();
        } catch (Throwable th2) {
            th = th2;
        }
        if (l == null) {
            TbsLog.m218e("TbsCommonConfig", "Config file is null, default values will be applied");
            return;
        }
        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(l));
        try {
            Properties properties = new Properties();
            properties.load(bufferedInputStream2);
            String property = properties.getProperty("pv_post_url", "");
            if (!"".equals(property)) {
                this.f2112d = property;
            }
            String property2 = properties.getProperty("tbs_download_stat_post_url", "");
            if (!"".equals(property2)) {
                this.f2114f = property2;
            }
            String property3 = properties.getProperty("tbs_downloader_post_url", "");
            TbsLog.m215i("TbsCommonConfig", "KEY_TBS_DOWNLOADER_POST_URL is " + property3);
            if (!"".equals(property3)) {
                this.f2115g = property3;
            }
            String property4 = properties.getProperty("tbs_downloader_response_query", "");
            TbsLog.m215i("TbsCommonConfig", "KEY_TBS_DOWNLOADER_RESPONSE_QUERY is " + property4);
            if (!"".equals(property4)) {
                this.f2119k = property4;
            }
            String property5 = properties.getProperty("tbs_downloader_response_update", "");
            TbsLog.m215i("TbsCommonConfig", "KEY_TBS_DOWNLOADER_RESPONSE_UPDATE is " + property5);
            if (!"".equals(property5)) {
                this.f2120l = property5;
            }
            String property6 = properties.getProperty("tbs_downloader_response_download", "");
            TbsLog.m215i("TbsCommonConfig", "KEY_TBS_DOWNLOADER_RESPONSE_DOWNLOAD is " + property6);
            if (!"".equals(property6)) {
                this.f2121m = property6;
            }
            String property7 = properties.getProperty("tbs_log_post_url", "");
            if (!"".equals(property7)) {
                this.f2116h = property7;
            }
            String property8 = properties.getProperty("tips_url", "");
            if (!"".equals(property8)) {
                this.f2117i = property8;
            }
            String property9 = properties.getProperty("tbs_cmd_post_url", "");
            if (!"".equals(property9)) {
                this.f2118j = property9;
            }
            String property10 = properties.getProperty("tbs_emergency_post_url", "");
            if (!"".equals(property10)) {
                this.f2122n = property10;
            }
            String property11 = properties.getProperty("pv_post_url_tk", "");
            if (!"".equals(property11)) {
                this.f2113e = property11;
            }
            try {
                bufferedInputStream2.close();
            } catch (IOException e) {
                e = e;
                e.printStackTrace();
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream = bufferedInputStream2;
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            TbsLog.m218e("TbsCommonConfig", "exceptions occurred1:" + stringWriter.toString());
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                }
            }
        }
    }

    /* renamed from: l */
    private File m69l() {
        Throwable th;
        File file;
        File file2 = null;
        try {
            if (this.f2111b == null) {
                String str = this.f2110a.getApplicationContext().getApplicationInfo().packageName;
                if (!TextUtils.isEmpty(str)) {
                    boolean z = true;
                    boolean z2 = this.f2110a.getPackageManager().checkPermission("android.permission.READ_EXTERNAL_STORAGE", str) == 0;
                    if (this.f2110a.getPackageManager().checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", str) != 0) {
                        z = false;
                    }
                    if (!z2 && !z) {
                        file = new File(FileUtil.m258a(this.f2110a, 8));
                    }
                    TbsLog.m215i("TbsCommonConfig", "no permission,use sdcard default folder");
                    file = new File(FileUtil.m258a(this.f2110a, 5));
                } else {
                    file = new File(FileUtil.m258a(this.f2110a, 8));
                }
                this.f2111b = file;
                if (this.f2111b == null || !this.f2111b.isDirectory()) {
                    return null;
                }
            }
            TbsLog.m215i("TbsCommonConfig", "mTbsConfigDir is " + this.f2111b.getAbsolutePath());
            File file3 = new File(this.f2111b, "tbsnet.conf");
            if (!file3.exists()) {
                TbsLog.m218e("TbsCommonConfig", "Get file(" + file3.getCanonicalPath() + ") failed!");
                return null;
            }
            try {
                TbsLog.m208w("TbsCommonConfig", "pathc:" + file3.getCanonicalPath());
                return file3;
            } catch (Throwable th2) {
                th = th2;
                file2 = file3;
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                TbsLog.m218e("TbsCommonConfig", "exceptions occurred2:" + stringWriter.toString());
                return file2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: b */
    public String m79b() {
        return this.f2112d;
    }

    /* renamed from: c */
    public String m78c() {
        return this.f2114f;
    }

    /* renamed from: d */
    public String m77d() {
        return this.f2119k;
    }

    /* renamed from: e */
    public String m76e() {
        return this.f2120l;
    }

    /* renamed from: f */
    public String m75f() {
        return this.f2121m;
    }

    /* renamed from: g */
    public String m74g() {
        return this.f2115g;
    }

    /* renamed from: h */
    public String m73h() {
        return this.f2116h;
    }

    /* renamed from: i */
    public String m72i() {
        return this.f2113e;
    }

    /* renamed from: j */
    public String m71j() {
        return this.f2122n;
    }
}
