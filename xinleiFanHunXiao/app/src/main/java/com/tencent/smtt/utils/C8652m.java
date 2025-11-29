package com.tencent.smtt.utils;

import android.annotation.TargetApi;
import android.content.Context;
import android.text.TextUtils;
import com.yanzhenjie.permission.Permission;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Properties;

/* renamed from: com.tencent.smtt.utils.m */
/* loaded from: classes12.dex */
public class C8652m {

    /* renamed from: c */
    private static C8652m f4113c;

    /* renamed from: a */
    private Context f4114a;

    /* renamed from: b */
    private File f4115b = null;

    /* renamed from: d */
    private String f4116d = "https://log.tbs.qq.com/ajax?c=pu&v=2&k=";

    /* renamed from: e */
    private String f4117e = "https://log.tbs.qq.com/ajax?c=pu&tk=";

    /* renamed from: f */
    private String f4118f = "https://log.tbs.qq.com/ajax?c=dl&k=";

    /* renamed from: g */
    private String f4119g = "https://cfg.imtt.qq.com/tbs?v=2&mk=";

    /* renamed from: h */
    private String f4120h = "https://log.tbs.qq.com/ajax?c=ul&v=2&k=";

    /* renamed from: i */
    private String f4121i = "https://mqqad.html5.qq.com/adjs";

    /* renamed from: j */
    private String f4122j = "https://log.tbs.qq.com/ajax?c=ucfu&k=";

    /* renamed from: k */
    private String f4123k = "https://tbsrecovery.imtt.qq.com/getconfig";

    @TargetApi(11)
    private C8652m(Context context) {
        this.f4114a = null;
        TbsLog.m516w("TbsCommonConfig", "TbsCommonConfig constructing...");
        this.f4114a = context.getApplicationContext();
        m395h();
    }

    /* renamed from: a */
    public static synchronized C8652m m403a() {
        C8652m mVar;
        synchronized (C8652m.class) {
            mVar = f4113c;
        }
        return mVar;
    }

    /* renamed from: a */
    public static synchronized C8652m m402a(Context context) {
        C8652m mVar;
        synchronized (C8652m.class) {
            if (f4113c == null) {
                f4113c = new C8652m(context);
            }
            mVar = f4113c;
        }
        return mVar;
    }

    /* renamed from: h */
    private synchronized void m395h() {
        Throwable th;
        File i;
        BufferedInputStream bufferedInputStream = null;
        try {
            i = m394i();
        } catch (Throwable th2) {
            th = th2;
        }
        if (i == null) {
            TbsLog.m523e("TbsCommonConfig", "Config file is null, default values will be applied");
            return;
        }
        bufferedInputStream = new BufferedInputStream(new FileInputStream(i));
        try {
            Properties properties = new Properties();
            properties.load(bufferedInputStream);
            String property = properties.getProperty("pv_post_url", "");
            if (!"".equals(property)) {
                this.f4116d = property;
            }
            String property2 = properties.getProperty("tbs_download_stat_post_url", "");
            if (!"".equals(property2)) {
                this.f4118f = property2;
            }
            String property3 = properties.getProperty("tbs_downloader_post_url", "");
            if (!"".equals(property3)) {
                this.f4119g = property3;
            }
            String property4 = properties.getProperty("tbs_log_post_url", "");
            if (!"".equals(property4)) {
                this.f4120h = property4;
            }
            String property5 = properties.getProperty("tips_url", "");
            if (!"".equals(property5)) {
                this.f4121i = property5;
            }
            String property6 = properties.getProperty("tbs_cmd_post_url", "");
            if (!"".equals(property6)) {
                this.f4122j = property6;
            }
            String property7 = properties.getProperty("tbs_emergency_post_url", "");
            if (!"".equals(property7)) {
                this.f4123k = property7;
            }
            String property8 = properties.getProperty("pv_post_url_tk", "");
            if (!"".equals(property8)) {
                this.f4117e = property8;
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
            TbsLog.m523e("TbsCommonConfig", "exceptions occurred1:" + stringWriter.toString());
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
    private File m394i() {
        Throwable th;
        File file;
        File file2 = null;
        try {
            if (this.f4115b == null) {
                String str = this.f4114a.getApplicationContext().getApplicationInfo().packageName;
                if (!TextUtils.isEmpty(str)) {
                    boolean z = true;
                    boolean z2 = this.f4114a.getPackageManager().checkPermission(Permission.READ_EXTERNAL_STORAGE, str) == 0;
                    if (this.f4114a.getPackageManager().checkPermission(Permission.WRITE_EXTERNAL_STORAGE, str) != 0) {
                        z = false;
                    }
                    if (!z2 && !z) {
                        file = new File(FileUtil.m561a(this.f4114a, 8));
                    }
                    TbsLog.m521i("TbsCommonConfig", "no permission,use sdcard default folder");
                    file = new File(FileUtil.m561a(this.f4114a, 5));
                } else {
                    file = new File(FileUtil.m561a(this.f4114a, 8));
                }
                this.f4115b = file;
                if (this.f4115b == null || !this.f4115b.isDirectory()) {
                    return null;
                }
            }
            File file3 = new File(this.f4115b, "tbsnet.conf");
            if (!file3.exists()) {
                TbsLog.m523e("TbsCommonConfig", "Get file(" + file3.getCanonicalPath() + ") failed!");
                return null;
            }
            try {
                TbsLog.m516w("TbsCommonConfig", "pathc:" + file3.getCanonicalPath());
                return file3;
            } catch (Throwable th2) {
                th = th2;
                file2 = file3;
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                TbsLog.m523e("TbsCommonConfig", "exceptions occurred2:" + stringWriter.toString());
                return file2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: b */
    public String m401b() {
        return this.f4116d;
    }

    /* renamed from: c */
    public String m400c() {
        return this.f4118f;
    }

    /* renamed from: d */
    public String m399d() {
        return this.f4119g;
    }

    /* renamed from: e */
    public String m398e() {
        return this.f4120h;
    }

    /* renamed from: f */
    public String m397f() {
        return this.f4117e;
    }

    /* renamed from: g */
    public String m396g() {
        return this.f4123k;
    }
}
