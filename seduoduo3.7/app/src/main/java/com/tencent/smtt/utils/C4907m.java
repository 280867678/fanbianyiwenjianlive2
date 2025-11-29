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
/* loaded from: classes2.dex */
public class C4907m {

    /* renamed from: c */
    public static C4907m f33878c;

    /* renamed from: a */
    public Context f33879a;

    /* renamed from: b */
    public File f33880b = null;

    /* renamed from: d */
    public String f33881d = "https://log.tbs.qq.com/ajax?c=pu&v=2&k=";

    /* renamed from: e */
    public String f33882e = "https://log.tbs.qq.com/ajax?c=pu&tk=";

    /* renamed from: f */
    public String f33883f = "https://log.tbs.qq.com/ajax?c=dl&k=";

    /* renamed from: g */
    public String f33884g = "https://cfg.imtt.qq.com/tbs?v=2&mk=";

    /* renamed from: h */
    public String f33885h = "https://log.tbs.qq.com/ajax?c=ul&v=2&k=";

    /* renamed from: i */
    public String f33886i = "https://mqqad.html5.qq.com/adjs";

    /* renamed from: j */
    public String f33887j = "https://log.tbs.qq.com/ajax?c=ucfu&k=";

    @TargetApi(11)
    public C4907m(Context context) {
        this.f33879a = null;
        TbsLog.m7608w("TbsCommonConfig", "TbsCommonConfig constructing...");
        this.f33879a = context.getApplicationContext();
        m7490g();
    }

    /* renamed from: a */
    public static synchronized C4907m m7497a() {
        C4907m mVar;
        synchronized (C4907m.class) {
            mVar = f33878c;
        }
        return mVar;
    }

    /* renamed from: a */
    public static synchronized C4907m m7496a(Context context) {
        C4907m mVar;
        synchronized (C4907m.class) {
            if (f33878c == null) {
                f33878c = new C4907m(context);
            }
            mVar = f33878c;
        }
        return mVar;
    }

    /* renamed from: g */
    private synchronized void m7490g() {
        Throwable th;
        File h;
        BufferedInputStream bufferedInputStream = null;
        try {
            h = m7489h();
        } catch (Throwable th2) {
            th = th2;
        }
        if (h == null) {
            TbsLog.m7614e("TbsCommonConfig", "Config file is null, default values will be applied");
            return;
        }
        bufferedInputStream = new BufferedInputStream(new FileInputStream(h));
        try {
            Properties properties = new Properties();
            properties.load(bufferedInputStream);
            String property = properties.getProperty("pv_post_url", "");
            if (!"".equals(property)) {
                this.f33881d = property;
            }
            String property2 = properties.getProperty("tbs_download_stat_post_url", "");
            if (!"".equals(property2)) {
                this.f33883f = property2;
            }
            String property3 = properties.getProperty("tbs_downloader_post_url", "");
            if (!"".equals(property3)) {
                this.f33884g = property3;
            }
            String property4 = properties.getProperty("tbs_log_post_url", "");
            if (!"".equals(property4)) {
                this.f33885h = property4;
            }
            String property5 = properties.getProperty("tips_url", "");
            if (!"".equals(property5)) {
                this.f33886i = property5;
            }
            String property6 = properties.getProperty("tbs_cmd_post_url", "");
            if (!"".equals(property6)) {
                this.f33887j = property6;
            }
            String property7 = properties.getProperty("pv_post_url_tk", "");
            if (!"".equals(property7)) {
                this.f33882e = property7;
            }
            try {
                bufferedInputStream.close();
            } catch (IOException e) {
                e = e;
                e.printStackTrace();
            }
        } catch (Throwable th3) {
            th = th3;
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            TbsLog.m7614e("TbsCommonConfig", "exceptions occurred1:" + stringWriter.toString());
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

    /* renamed from: h */
    private File m7489h() {
        Throwable th;
        File file;
        File file2 = null;
        try {
            if (this.f33880b == null) {
                String str = this.f33879a.getApplicationContext().getApplicationInfo().packageName;
                if (!TextUtils.isEmpty(str)) {
                    boolean z = true;
                    boolean z2 = this.f33879a.getPackageManager().checkPermission("android.permission.READ_EXTERNAL_STORAGE", str) == 0;
                    if (this.f33879a.getPackageManager().checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", str) != 0) {
                        z = false;
                    }
                    if (!z2 && !z) {
                        file = new File(FileUtil.m7652a(this.f33879a, 8));
                    }
                    TbsLog.m7612i("TbsCommonConfig", "no permission,use sdcard default folder");
                    file = new File(FileUtil.m7652a(this.f33879a, 5));
                } else {
                    file = new File(FileUtil.m7652a(this.f33879a, 8));
                }
                this.f33880b = file;
                if (this.f33880b == null || !this.f33880b.isDirectory()) {
                    return null;
                }
            }
            File file3 = new File(this.f33880b, "tbsnet.conf");
            if (!file3.exists()) {
                TbsLog.m7614e("TbsCommonConfig", "Get file(" + file3.getCanonicalPath() + ") failed!");
                return null;
            }
            try {
                TbsLog.m7608w("TbsCommonConfig", "pathc:" + file3.getCanonicalPath());
                return file3;
            } catch (Throwable th2) {
                th = th2;
                file2 = file3;
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                TbsLog.m7614e("TbsCommonConfig", "exceptions occurred2:" + stringWriter.toString());
                return file2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: b */
    public String m7495b() {
        return this.f33881d;
    }

    /* renamed from: c */
    public String m7494c() {
        return this.f33883f;
    }

    /* renamed from: d */
    public String m7493d() {
        return this.f33884g;
    }

    /* renamed from: e */
    public String m7492e() {
        return this.f33885h;
    }

    /* renamed from: f */
    public String m7491f() {
        return this.f33882e;
    }
}
