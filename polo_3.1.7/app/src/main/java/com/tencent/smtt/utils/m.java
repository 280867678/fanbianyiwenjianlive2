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

/* loaded from: classes2.dex */
public class m {

    /* renamed from: c  reason: collision with root package name */
    public static m f7376c;

    /* renamed from: a  reason: collision with root package name */
    public Context f7377a;

    /* renamed from: b  reason: collision with root package name */
    public File f7378b = null;

    /* renamed from: d  reason: collision with root package name */
    public String f7379d = "https://log.tbs.qq.com/ajax?c=pu&v=2&k=";

    /* renamed from: e  reason: collision with root package name */
    public String f7380e = "https://log.tbs.qq.com/ajax?c=pu&tk=";

    /* renamed from: f  reason: collision with root package name */
    public String f7381f = "https://log.tbs.qq.com/ajax?c=dl&k=";

    /* renamed from: g  reason: collision with root package name */
    public String f7382g = "https://cfg.imtt.qq.com/tbs?v=2&mk=";

    /* renamed from: h  reason: collision with root package name */
    public String f7383h = "https://log.tbs.qq.com/ajax?c=ul&v=2&k=";

    /* renamed from: i  reason: collision with root package name */
    public String f7384i = "https://mqqad.html5.qq.com/adjs";
    public String j = "https://log.tbs.qq.com/ajax?c=ucfu&k=";
    public String k = "https://tbsrecovery.imtt.qq.com/getconfig";

    @TargetApi(11)
    public m(Context context) {
        this.f7377a = null;
        TbsLog.w("TbsCommonConfig", "TbsCommonConfig constructing...");
        this.f7377a = context.getApplicationContext();
        h();
    }

    public static synchronized m a() {
        m mVar;
        synchronized (m.class) {
            mVar = f7376c;
        }
        return mVar;
    }

    public static synchronized m a(Context context) {
        m mVar;
        synchronized (m.class) {
            if (f7376c == null) {
                f7376c = new m(context);
            }
            mVar = f7376c;
        }
        return mVar;
    }

    private synchronized void h() {
        Throwable th;
        File i2;
        BufferedInputStream bufferedInputStream = null;
        try {
            i2 = i();
        } catch (Throwable th2) {
            th = th2;
        }
        if (i2 == null) {
            TbsLog.e("TbsCommonConfig", "Config file is null, default values will be applied");
            return;
        }
        bufferedInputStream = new BufferedInputStream(new FileInputStream(i2));
        try {
            Properties properties = new Properties();
            properties.load(bufferedInputStream);
            String property = properties.getProperty("pv_post_url", "");
            if (!"".equals(property)) {
                this.f7379d = property;
            }
            String property2 = properties.getProperty("tbs_download_stat_post_url", "");
            if (!"".equals(property2)) {
                this.f7381f = property2;
            }
            String property3 = properties.getProperty("tbs_downloader_post_url", "");
            if (!"".equals(property3)) {
                this.f7382g = property3;
            }
            String property4 = properties.getProperty("tbs_log_post_url", "");
            if (!"".equals(property4)) {
                this.f7383h = property4;
            }
            String property5 = properties.getProperty("tips_url", "");
            if (!"".equals(property5)) {
                this.f7384i = property5;
            }
            String property6 = properties.getProperty("tbs_cmd_post_url", "");
            if (!"".equals(property6)) {
                this.j = property6;
            }
            String property7 = properties.getProperty("tbs_emergency_post_url", "");
            if (!"".equals(property7)) {
                this.k = property7;
            }
            String property8 = properties.getProperty("pv_post_url_tk", "");
            if (!"".equals(property8)) {
                this.f7380e = property8;
            }
            try {
                bufferedInputStream.close();
            } catch (IOException e2) {
                e = e2;
                e.printStackTrace();
            }
        } catch (Throwable th3) {
            th = th3;
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            TbsLog.e("TbsCommonConfig", "exceptions occurred1:" + stringWriter.toString());
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (IOException e3) {
                    e = e3;
                    e.printStackTrace();
                }
            }
        }
    }

    private File i() {
        Throwable th;
        File file;
        File file2 = null;
        try {
            if (this.f7378b == null) {
                String str = this.f7377a.getApplicationContext().getApplicationInfo().packageName;
                if (!TextUtils.isEmpty(str)) {
                    boolean z = true;
                    boolean z2 = this.f7377a.getPackageManager().checkPermission("android.permission.READ_EXTERNAL_STORAGE", str) == 0;
                    if (this.f7377a.getPackageManager().checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", str) != 0) {
                        z = false;
                    }
                    if (!z2 && !z) {
                        file = new File(FileUtil.a(this.f7377a, 8));
                    }
                    TbsLog.i("TbsCommonConfig", "no permission,use sdcard default folder");
                    file = new File(FileUtil.a(this.f7377a, 5));
                } else {
                    file = new File(FileUtil.a(this.f7377a, 8));
                }
                this.f7378b = file;
                if (this.f7378b == null || !this.f7378b.isDirectory()) {
                    return null;
                }
            }
            File file3 = new File(this.f7378b, "tbsnet.conf");
            if (!file3.exists()) {
                TbsLog.e("TbsCommonConfig", "Get file(" + file3.getCanonicalPath() + ") failed!");
                return null;
            }
            try {
                TbsLog.w("TbsCommonConfig", "pathc:" + file3.getCanonicalPath());
                return file3;
            } catch (Throwable th2) {
                th = th2;
                file2 = file3;
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                TbsLog.e("TbsCommonConfig", "exceptions occurred2:" + stringWriter.toString());
                return file2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public String b() {
        return this.f7379d;
    }

    public String c() {
        return this.f7381f;
    }

    public String d() {
        return this.f7382g;
    }

    public String e() {
        return this.f7383h;
    }

    public String f() {
        return this.f7380e;
    }

    public String g() {
        return this.k;
    }
}
