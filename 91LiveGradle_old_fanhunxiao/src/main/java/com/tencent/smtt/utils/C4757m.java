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

/* renamed from: com.tencent.smtt.utils.m */
public class C4757m {

    /* renamed from: c */
    private static C4757m f2861c;

    /* renamed from: a */
    private Context f2862a = null;

    /* renamed from: b */
    private File f2863b = null;

    /* renamed from: d */
    private String f2864d = "https://log.tbs.qq.com/ajax?c=pu&v=2&k=";

    /* renamed from: e */
    private String f2865e = "https://log.tbs.qq.com/ajax?c=pu&tk=";

    /* renamed from: f */
    private String f2866f = "https://log.tbs.qq.com/ajax?c=dl&k=";

    /* renamed from: g */
    private String f2867g = "https://cfg.imtt.qq.com/tbs?v=2&mk=";

    /* renamed from: h */
    private String f2868h = "https://log.tbs.qq.com/ajax?c=ul&v=2&k=";

    /* renamed from: i */
    private String f2869i = "https://mqqad.html5.qq.com/adjs";

    /* renamed from: j */
    private String f2870j = "https://log.tbs.qq.com/ajax?c=ucfu&k=";

    /* renamed from: k */
    private String f2871k = "https://tbsrecovery.imtt.qq.com/getconfig";

    @TargetApi(11)
    private C4757m(Context context) {
        TbsLog.m2980w("TbsCommonConfig", "TbsCommonConfig constructing...");
        this.f2862a = context.getApplicationContext();
        m3106h();
    }

    /* renamed from: a */
    public static synchronized C4757m m3104a() {
        C4757m mVar;
        synchronized (C4757m.class) {
            mVar = f2861c;
        }
        return mVar;
    }

    /* renamed from: a */
    public static synchronized C4757m m3105a(Context context) {
        C4757m mVar;
        synchronized (C4757m.class) {
            if (f2861c == null) {
                f2861c = new C4757m(context);
            }
            mVar = f2861c;
        }
        return mVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x0107 A[SYNTHETIC, Splitter:B:45:0x0107] */
    /* renamed from: h */
    private synchronized void m3106h() {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        try {
            File i = m3107i();
            if (i == null) {
                TbsLog.m2973e("TbsCommonConfig", "Config file is null, default values will be applied");
                return;
            }
            bufferedInputStream = new BufferedInputStream(new FileInputStream(i));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                String property = properties.getProperty("pv_post_url", "");
                if (!"".equals(property)) {
                    this.f2864d = property;
                }
                String property2 = properties.getProperty("tbs_download_stat_post_url", "");
                if (!"".equals(property2)) {
                    this.f2866f = property2;
                }
                String property3 = properties.getProperty("tbs_downloader_post_url", "");
                if (!"".equals(property3)) {
                    this.f2867g = property3;
                }
                String property4 = properties.getProperty("tbs_log_post_url", "");
                if (!"".equals(property4)) {
                    this.f2868h = property4;
                }
                String property5 = properties.getProperty("tips_url", "");
                if (!"".equals(property5)) {
                    this.f2869i = property5;
                }
                String property6 = properties.getProperty("tbs_cmd_post_url", "");
                if (!"".equals(property6)) {
                    this.f2870j = property6;
                }
                String property7 = properties.getProperty("tbs_emergency_post_url", "");
                if (!"".equals(property7)) {
                    this.f2871k = property7;
                }
                String property8 = properties.getProperty("pv_post_url_tk", "");
                if (!"".equals(property8)) {
                    this.f2865e = property8;
                }
                try {
                    bufferedInputStream.close();
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    StringWriter stringWriter = new StringWriter();
                    th.printStackTrace(new PrintWriter(stringWriter));
                    TbsLog.m2973e("TbsCommonConfig", "exceptions occurred1:" + stringWriter.toString());
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e2) {
                            e = e2;
                        }
                    }
                } catch (Throwable th3) {
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            bufferedInputStream = null;
            th = th4;
            StringWriter stringWriter2 = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter2));
            TbsLog.m2973e("TbsCommonConfig", "exceptions occurred1:" + stringWriter2.toString());
            if (bufferedInputStream != null) {
            }
        }
        e.printStackTrace();
    }

    /* renamed from: i */
    private File m3107i() {
        Throwable th;
        File file;
        File file2 = null;
        try {
            if (this.f2863b == null) {
                String str = this.f2862a.getApplicationContext().getApplicationInfo().packageName;
                if (!TextUtils.isEmpty(str)) {
                    boolean z = true;
                    boolean z2 = this.f2862a.getPackageManager().checkPermission("android.permission.READ_EXTERNAL_STORAGE", str) == 0;
                    if (this.f2862a.getPackageManager().checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", str) != 0) {
                        z = false;
                    }
                    if (!z2) {
                        if (!z) {
                            file = new File(FileUtil.m2935a(this.f2862a, 8));
                        }
                    }
                    TbsLog.m2975i("TbsCommonConfig", "no permission,use sdcard default folder");
                    file = new File(FileUtil.m2935a(this.f2862a, 5));
                } else {
                    file = new File(FileUtil.m2935a(this.f2862a, 8));
                }
                this.f2863b = file;
                if (this.f2863b == null || !this.f2863b.isDirectory()) {
                    return null;
                }
            }
            File file3 = new File(this.f2863b, "tbsnet.conf");
            if (!file3.exists()) {
                TbsLog.m2973e("TbsCommonConfig", "Get file(" + file3.getCanonicalPath() + ") failed!");
                return null;
            }
            try {
                TbsLog.m2980w("TbsCommonConfig", "pathc:" + file3.getCanonicalPath());
                return file3;
            } catch (Throwable th2) {
                th = th2;
                file2 = file3;
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                TbsLog.m2973e("TbsCommonConfig", "exceptions occurred2:" + stringWriter.toString());
                return file2;
            }
        } catch (Throwable th3) {
            th = th3;
            StringWriter stringWriter2 = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter2));
            TbsLog.m2973e("TbsCommonConfig", "exceptions occurred2:" + stringWriter2.toString());
            return file2;
        }
    }

    /* renamed from: b */
    public String mo52638b() {
        return this.f2864d;
    }

    /* renamed from: c */
    public String mo52639c() {
        return this.f2866f;
    }

    /* renamed from: d */
    public String mo52640d() {
        return this.f2867g;
    }

    /* renamed from: e */
    public String mo52641e() {
        return this.f2868h;
    }

    /* renamed from: f */
    public String mo52642f() {
        return this.f2865e;
    }

    /* renamed from: g */
    public String mo52643g() {
        return this.f2871k;
    }
}
