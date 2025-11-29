package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Environment;
import android.os.Looper;
import android.os.Process;
import android.widget.TextView;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes2.dex */
public class TbsLogClient {

    /* renamed from: a  reason: collision with root package name */
    public static TbsLogClient f7255a = null;

    /* renamed from: c  reason: collision with root package name */
    public static File f7256c = null;

    /* renamed from: d  reason: collision with root package name */
    public static String f7257d = null;

    /* renamed from: e  reason: collision with root package name */
    public static byte[] f7258e = null;

    /* renamed from: i  reason: collision with root package name */
    public static boolean f7259i = true;

    /* renamed from: b  reason: collision with root package name */
    public TextView f7260b;

    /* renamed from: f  reason: collision with root package name */
    public SimpleDateFormat f7261f;

    /* renamed from: g  reason: collision with root package name */
    public Context f7262g;

    /* renamed from: h  reason: collision with root package name */
    public StringBuffer f7263h = new StringBuffer();

    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public String f7264a;

        public a(String str) {
            this.f7264a = null;
            this.f7264a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextView textView = TbsLogClient.this.f7260b;
            if (textView != null) {
                textView.append(this.f7264a + IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
    }

    public TbsLogClient(Context context) {
        this.f7261f = null;
        this.f7262g = null;
        try {
            this.f7262g = context.getApplicationContext();
            this.f7261f = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss.SSS", Locale.US);
        } catch (Exception unused) {
            this.f7261f = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss.SSS");
        }
    }

    private void a() {
        String a2;
        try {
            if (f7256c == null) {
                if (!Environment.getExternalStorageState().equals("mounted") || (a2 = FileUtil.a(this.f7262g, 6)) == null) {
                    f7256c = null;
                } else {
                    f7256c = new File(a2, "tbslog.txt");
                    f7257d = LogFileUtils.createKey();
                    f7258e = LogFileUtils.createHeaderText(f7256c.getName(), f7257d);
                }
            }
        } catch (NullPointerException e2) {
            e2.printStackTrace();
        } catch (SecurityException e3) {
            e3.printStackTrace();
        }
    }

    public static void setWriteLogJIT(boolean z) {
        f7259i = z;
    }

    public void d(String str, String str2) {
    }

    public void e(String str, String str2) {
    }

    public void i(String str, String str2) {
    }

    public void setLogView(TextView textView) {
        this.f7260b = textView;
    }

    public void showLog(String str) {
        TextView textView = this.f7260b;
        if (textView != null) {
            textView.post(new a(str));
        }
    }

    public void v(String str, String str2) {
    }

    public void w(String str, String str2) {
    }

    public void writeLog(String str) {
        try {
            String format = this.f7261f.format(Long.valueOf(System.currentTimeMillis()));
            StringBuffer stringBuffer = this.f7263h;
            stringBuffer.append(format);
            stringBuffer.append(" pid=");
            stringBuffer.append(Process.myPid());
            stringBuffer.append(" tid=");
            stringBuffer.append(Process.myTid());
            stringBuffer.append(str);
            stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
            if (Thread.currentThread() != Looper.getMainLooper().getThread() || f7259i) {
                writeLogToDisk();
            }
            if (this.f7263h.length() > 524288) {
                this.f7263h.delete(0, this.f7263h.length());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void writeLogToDisk() {
        try {
            a();
            if (f7256c != null) {
                LogFileUtils.writeDataToStorage(f7256c, f7257d, f7258e, this.f7263h.toString(), true);
                this.f7263h.delete(0, this.f7263h.length());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
