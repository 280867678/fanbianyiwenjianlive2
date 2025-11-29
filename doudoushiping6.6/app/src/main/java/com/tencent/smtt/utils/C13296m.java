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
public class C13296m {

    /* renamed from: c */
    private static C13296m f46568c;

    /* renamed from: a */
    private Context f46569a;

    /* renamed from: b */
    private File f46570b = null;

    /* renamed from: d */
    private String f46571d = "https://log.tbs.qq.com/ajax?c=pu&v=2&k=";

    /* renamed from: e */
    private String f46572e = "https://log.tbs.qq.com/ajax?c=pu&tk=";

    /* renamed from: f */
    private String f46573f = "https://log.tbs.qq.com/ajax?c=dl&k=";

    /* renamed from: g */
    private String f46574g = "https://cfg.imtt.qq.com/tbs?v=2&mk=";

    /* renamed from: h */
    private String f46575h = "https://log.tbs.qq.com/ajax?c=ul&v=2&k=";

    /* renamed from: i */
    private String f46576i = "https://mqqad.html5.qq.com/adjs";

    /* renamed from: j */
    private String f46577j = "https://log.tbs.qq.com/ajax?c=ucfu&k=";

    /* renamed from: k */
    private String f46578k = "https://tbsrecovery.imtt.qq.com/getconfig";

    @TargetApi(11)
    private C13296m(Context context) {
        this.f46569a = null;
        TbsLog.m26590w("TbsCommonConfig", "TbsCommonConfig constructing...");
        this.f46569a = context.getApplicationContext();
        m26469h();
    }

    /* renamed from: a */
    public static synchronized C13296m m26477a() {
        C13296m mVar;
        synchronized (C13296m.class) {
            mVar = f46568c;
        }
        return mVar;
    }

    /* renamed from: a */
    public static synchronized C13296m m26476a(Context context) {
        C13296m mVar;
        synchronized (C13296m.class) {
            if (f46568c == null) {
                f46568c = new C13296m(context);
            }
            mVar = f46568c;
        }
        return mVar;
    }

    /* renamed from: h */
    private synchronized void m26469h() {
        Throwable th;
        File i;
        BufferedInputStream bufferedInputStream = null;
        try {
            i = m26468i();
        } catch (Throwable th2) {
            th = th2;
        }
        if (i == null) {
            TbsLog.m26597e("TbsCommonConfig", "Config file is null, default values will be applied");
            return;
        }
        bufferedInputStream = new BufferedInputStream(new FileInputStream(i));
        try {
            Properties properties = new Properties();
            properties.load(bufferedInputStream);
            String property = properties.getProperty("pv_post_url", "");
            if (!"".equals(property)) {
                this.f46571d = property;
            }
            String property2 = properties.getProperty("tbs_download_stat_post_url", "");
            if (!"".equals(property2)) {
                this.f46573f = property2;
            }
            String property3 = properties.getProperty("tbs_downloader_post_url", "");
            if (!"".equals(property3)) {
                this.f46574g = property3;
            }
            String property4 = properties.getProperty("tbs_log_post_url", "");
            if (!"".equals(property4)) {
                this.f46575h = property4;
            }
            String property5 = properties.getProperty("tips_url", "");
            if (!"".equals(property5)) {
                this.f46576i = property5;
            }
            String property6 = properties.getProperty("tbs_cmd_post_url", "");
            if (!"".equals(property6)) {
                this.f46577j = property6;
            }
            String property7 = properties.getProperty("tbs_emergency_post_url", "");
            if (!"".equals(property7)) {
                this.f46578k = property7;
            }
            String property8 = properties.getProperty("pv_post_url_tk", "");
            if (!"".equals(property8)) {
                this.f46572e = property8;
            }
        } catch (Throwable th3) {
            th = th3;
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            TbsLog.m26597e("TbsCommonConfig", "exceptions occurred1:" + stringWriter.toString());
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (IOException e) {
                    e = e;
                    e.printStackTrace();
                }
            }
        }
        try {
            bufferedInputStream.close();
        } catch (IOException e2) {
            e = e2;
            e.printStackTrace();
        }
    }

    /* renamed from: i */
    private File m26468i() {
        Throwable th;
        File file;
        File file2 = null;
        try {
            if (this.f46570b == null) {
                String str = this.f46569a.getApplicationContext().getApplicationInfo().packageName;
                if (!TextUtils.isEmpty(str)) {
                    boolean z = true;
                    boolean z2 = this.f46569a.getPackageManager().checkPermission("android.permission.READ_EXTERNAL_STORAGE", str) == 0;
                    if (this.f46569a.getPackageManager().checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", str) != 0) {
                        z = false;
                    }
                    if (!z2 && !z) {
                        file = new File(FileUtil.m26635a(this.f46569a, 8));
                    }
                    TbsLog.m26595i("TbsCommonConfig", "no permission,use sdcard default folder");
                    file = new File(FileUtil.m26635a(this.f46569a, 5));
                } else {
                    file = new File(FileUtil.m26635a(this.f46569a, 8));
                }
                this.f46570b = file;
                if (this.f46570b == null || !this.f46570b.isDirectory()) {
                    return null;
                }
            }
            File file3 = new File(this.f46570b, "tbsnet.conf");
            if (!file3.exists()) {
                TbsLog.m26597e("TbsCommonConfig", "Get file(" + file3.getCanonicalPath() + ") failed!");
                return null;
            }
            try {
                TbsLog.m26590w("TbsCommonConfig", "pathc:" + file3.getCanonicalPath());
                return file3;
            } catch (Throwable th2) {
                th = th2;
                file2 = file3;
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                TbsLog.m26597e("TbsCommonConfig", "exceptions occurred2:" + stringWriter.toString());
                return file2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: b */
    public String m26475b() {
        return this.f46571d;
    }

    /* renamed from: c */
    public String m26474c() {
        return this.f46573f;
    }

    /* renamed from: d */
    public String m26473d() {
        return this.f46574g;
    }

    /* renamed from: e */
    public String m26472e() {
        return this.f46575h;
    }

    /* renamed from: f */
    public String m26471f() {
        return this.f46572e;
    }

    /* renamed from: g */
    public String m26470g() {
        return this.f46578k;
    }
}
