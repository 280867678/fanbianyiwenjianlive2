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
import java.io.Writer;
import java.util.Properties;

public class m {
    private static m c;
    private Context a = null;
    private File b = null;
    private String d = "https://log.tbs.qq.com/ajax?c=pu&v=2&k=";
    private String e = "https://log.tbs.qq.com/ajax?c=pu&tk=";
    private String f = "https://log.tbs.qq.com/ajax?c=dl&k=";
    private String g = "https://cfg.imtt.qq.com/tbs?v=2&mk=";
    private String h = "https://log.tbs.qq.com/ajax?c=ul&v=2&k=";
    private String i = "https://mqqad.html5.qq.com/adjs";
    private String j = "https://log.tbs.qq.com/ajax?c=ucfu&k=";
    private String k = "https://tbsrecovery.imtt.qq.com/getconfig";

    @TargetApi(11)
    private m(Context context) {
        TbsLog.w("TbsCommonConfig", "TbsCommonConfig constructing...");
        this.a = context.getApplicationContext();
        h();
    }

    public static synchronized m a() {
        m mVar;
        synchronized (m.class) {
            mVar = c;
        }
        return mVar;
    }

    public static synchronized m a(Context context) {
        m mVar;
        synchronized (m.class) {
            if (c == null) {
                c = new m(context);
            }
            mVar = c;
        }
        return mVar;
    }

    private synchronized void h() {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        Writer stringWriter;
        StringBuilder stringBuilder;
        IOException e;
        try {
            File i = i();
            if (i == null) {
                TbsLog.e("TbsCommonConfig", "Config file is null, default values will be applied");
                return;
            }
            bufferedInputStream = new BufferedInputStream(new FileInputStream(i));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                String property = properties.getProperty("pv_post_url", "");
                if (!"".equals(property)) {
                    this.d = property;
                }
                property = properties.getProperty("tbs_download_stat_post_url", "");
                if (!"".equals(property)) {
                    this.f = property;
                }
                property = properties.getProperty("tbs_downloader_post_url", "");
                if (!"".equals(property)) {
                    this.g = property;
                }
                property = properties.getProperty("tbs_log_post_url", "");
                if (!"".equals(property)) {
                    this.h = property;
                }
                property = properties.getProperty("tips_url", "");
                if (!"".equals(property)) {
                    this.i = property;
                }
                property = properties.getProperty("tbs_cmd_post_url", "");
                if (!"".equals(property)) {
                    this.j = property;
                }
                property = properties.getProperty("tbs_emergency_post_url", "");
                if (!"".equals(property)) {
                    this.k = property;
                }
                String property2 = properties.getProperty("pv_post_url_tk", "");
                if (!"".equals(property2)) {
                    this.e = property2;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    stringWriter = new StringWriter();
                    th.printStackTrace(new PrintWriter(stringWriter));
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("exceptions occurred1:");
                    stringBuilder.append(stringWriter.toString());
                    TbsLog.e("TbsCommonConfig", stringBuilder.toString());
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e2) {
                            e = e2;
                            e.printStackTrace();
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
                }
            }
            try {
                bufferedInputStream.close();
            } catch (IOException e4) {
                e = e4;
                e.printStackTrace();
            }
        } catch (Throwable th4) {
            Throwable th5 = th4;
            bufferedInputStream = null;
            th = th5;
            stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            stringBuilder = new StringBuilder();
            stringBuilder.append("exceptions occurred1:");
            stringBuilder.append(stringWriter.toString());
            TbsLog.e("TbsCommonConfig", stringBuilder.toString());
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
            }
        }
    }

    private File i() {
        Throwable th;
        Writer stringWriter;
        StringBuilder stringBuilder;
        String str = "TbsCommonConfig";
        File file = null;
        try {
            File file2;
            if (this.b == null) {
                String str2 = this.a.getApplicationContext().getApplicationInfo().packageName;
                if (TextUtils.isEmpty(str2)) {
                    file2 = new File(FileUtil.a(this.a, 8));
                } else {
                    Object obj = 1;
                    Object obj2 = this.a.getPackageManager().checkPermission(Permission.READ_EXTERNAL_STORAGE, str2) == 0 ? 1 : null;
                    if (this.a.getPackageManager().checkPermission(Permission.WRITE_EXTERNAL_STORAGE, str2) != 0) {
                        obj = null;
                    }
                    if (obj2 == null) {
                        if (obj == null) {
                            file2 = new File(FileUtil.a(this.a, 8));
                        }
                    }
                    TbsLog.i(str, "no permission,use sdcard default folder");
                    file2 = new File(FileUtil.a(this.a, 5));
                }
                this.b = file2;
                if (this.b == null || !this.b.isDirectory()) {
                    return null;
                }
            }
            file2 = new File(this.b, "tbsnet.conf");
            if (file2.exists()) {
                try {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("pathc:");
                    stringBuilder2.append(file2.getCanonicalPath());
                    TbsLog.w(str, stringBuilder2.toString());
                    file = file2;
                } catch (Throwable th2) {
                    File file3 = file2;
                    th = th2;
                    file = file3;
                    stringWriter = new StringWriter();
                    th.printStackTrace(new PrintWriter(stringWriter));
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("exceptions occurred2:");
                    stringBuilder.append(stringWriter.toString());
                    TbsLog.e(str, stringBuilder.toString());
                    return file;
                }
                return file;
            }
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Get file(");
            stringBuilder3.append(file2.getCanonicalPath());
            stringBuilder3.append(") failed!");
            TbsLog.e(str, stringBuilder3.toString());
            return null;
        } catch (Throwable th3) {
            th = th3;
            stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            stringBuilder = new StringBuilder();
            stringBuilder.append("exceptions occurred2:");
            stringBuilder.append(stringWriter.toString());
            TbsLog.e(str, stringBuilder.toString());
            return file;
        }
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.f;
    }

    public String d() {
        return this.g;
    }

    public String e() {
        return this.h;
    }

    public String f() {
        return this.e;
    }

    public String g() {
        return this.k;
    }
}
