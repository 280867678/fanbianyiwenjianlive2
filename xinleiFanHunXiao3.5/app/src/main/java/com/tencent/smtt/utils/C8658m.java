package com.tencent.smtt.utils;

import android.annotation.TargetApi;
import android.content.Context;
import android.text.TextUtils;
import com.yanzhenjie.permission.runtime.Permission;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Properties;

/* renamed from: com.tencent.smtt.utils.m */
/* loaded from: classes9.dex */
public class C8658m {

    /* renamed from: c */
    private static C8658m f4111c;

    /* renamed from: a */
    private Context f4112a;

    /* renamed from: b */
    private File f4113b = null;

    /* renamed from: d */
    private String f4114d = "https://log.tbs.qq.com/ajax?c=pu&v=2&k=";

    /* renamed from: e */
    private String f4115e = "https://log.tbs.qq.com/ajax?c=pu&tk=";

    /* renamed from: f */
    private String f4116f = "https://log.tbs.qq.com/ajax?c=dl&k=";

    /* renamed from: g */
    private String f4117g = "https://cfg.imtt.qq.com/tbs?v=2&mk=";

    /* renamed from: h */
    private String f4118h = "https://log.tbs.qq.com/ajax?c=ul&v=2&k=";

    /* renamed from: i */
    private String f4119i = "https://mqqad.html5.qq.com/adjs";

    /* renamed from: j */
    private String f4120j = "https://log.tbs.qq.com/ajax?c=ucfu&k=";

    /* renamed from: k */
    private String f4121k = "https://tbsrecovery.imtt.qq.com/getconfig";

    @TargetApi(11)
    private C8658m(Context context) {
        this.f4112a = null;
        TbsLog.m389w("TbsCommonConfig", "TbsCommonConfig constructing...");
        this.f4112a = context.getApplicationContext();
        m268h();
    }

    /* renamed from: a */
    public static synchronized C8658m m276a() {
        C8658m mVar;
        synchronized (C8658m.class) {
            mVar = f4111c;
        }
        return mVar;
    }

    /* renamed from: a */
    public static synchronized C8658m m275a(Context context) {
        C8658m mVar;
        synchronized (C8658m.class) {
            if (f4111c == null) {
                f4111c = new C8658m(context);
            }
            mVar = f4111c;
        }
        return mVar;
    }

    /* renamed from: h */
    private synchronized void m268h() {
        Throwable th;
        File i;
        BufferedInputStream bufferedInputStream = null;
        try {
            i = m267i();
        } catch (Throwable th2) {
            th = th2;
        }
        if (i == null) {
            TbsLog.m396e("TbsCommonConfig", "Config file is null, default values will be applied");
            return;
        }
        bufferedInputStream = new BufferedInputStream(new FileInputStream(i));
        try {
            Properties properties = new Properties();
            properties.load(bufferedInputStream);
            String property = properties.getProperty("pv_post_url", "");
            if (!"".equals(property)) {
                this.f4114d = property;
            }
            String property2 = properties.getProperty("tbs_download_stat_post_url", "");
            if (!"".equals(property2)) {
                this.f4116f = property2;
            }
            String property3 = properties.getProperty("tbs_downloader_post_url", "");
            if (!"".equals(property3)) {
                this.f4117g = property3;
            }
            String property4 = properties.getProperty("tbs_log_post_url", "");
            if (!"".equals(property4)) {
                this.f4118h = property4;
            }
            String property5 = properties.getProperty("tips_url", "");
            if (!"".equals(property5)) {
                this.f4119i = property5;
            }
            String property6 = properties.getProperty("tbs_cmd_post_url", "");
            if (!"".equals(property6)) {
                this.f4120j = property6;
            }
            String property7 = properties.getProperty("tbs_emergency_post_url", "");
            if (!"".equals(property7)) {
                this.f4121k = property7;
            }
            String property8 = properties.getProperty("pv_post_url_tk", "");
            if (!"".equals(property8)) {
                this.f4115e = property8;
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
            TbsLog.m396e("TbsCommonConfig", "exceptions occurred1:" + stringWriter.toString());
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

    /* renamed from: i */
    private File m267i() {
        Throwable th;
        File file;
        File file2 = null;
        try {
            if (this.f4113b == null) {
                String str = this.f4112a.getApplicationContext().getApplicationInfo().packageName;
                if (!TextUtils.isEmpty(str)) {
                    boolean z = true;
                    boolean z2 = this.f4112a.getPackageManager().checkPermission(Permission.READ_EXTERNAL_STORAGE, str) == 0;
                    if (this.f4112a.getPackageManager().checkPermission(Permission.WRITE_EXTERNAL_STORAGE, str) != 0) {
                        z = false;
                    }
                    if (!z2 && !z) {
                        file = new File(FileUtil.m434a(this.f4112a, 8));
                    }
                    TbsLog.m394i("TbsCommonConfig", "no permission,use sdcard default folder");
                    file = new File(FileUtil.m434a(this.f4112a, 5));
                } else {
                    file = new File(FileUtil.m434a(this.f4112a, 8));
                }
                this.f4113b = file;
                if (this.f4113b == null || !this.f4113b.isDirectory()) {
                    return null;
                }
            }
            File file3 = new File(this.f4113b, "tbsnet.conf");
            if (!file3.exists()) {
                TbsLog.m396e("TbsCommonConfig", "Get file(" + file3.getCanonicalPath() + ") failed!");
                return null;
            }
            try {
                TbsLog.m389w("TbsCommonConfig", "pathc:" + file3.getCanonicalPath());
                return file3;
            } catch (Throwable th2) {
                th = th2;
                file2 = file3;
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                TbsLog.m396e("TbsCommonConfig", "exceptions occurred2:" + stringWriter.toString());
                return file2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: b */
    public String m274b() {
        return this.f4114d;
    }

    /* renamed from: c */
    public String m273c() {
        return this.f4116f;
    }

    /* renamed from: d */
    public String m272d() {
        return this.f4117g;
    }

    /* renamed from: e */
    public String m271e() {
        return this.f4118h;
    }

    /* renamed from: f */
    public String m270f() {
        return this.f4115e;
    }

    /* renamed from: g */
    public String m269g() {
        return this.f4121k;
    }
}
