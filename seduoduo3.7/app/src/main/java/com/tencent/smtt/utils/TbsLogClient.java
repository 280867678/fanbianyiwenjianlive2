package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Environment;
import android.os.Looper;
import android.os.Process;
import android.widget.TextView;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes2.dex */
public class TbsLogClient {

    /* renamed from: a */
    public static TbsLogClient f33748a = null;

    /* renamed from: c */
    public static File f33749c = null;

    /* renamed from: d */
    public static String f33750d = null;

    /* renamed from: e */
    public static byte[] f33751e = null;

    /* renamed from: i */
    public static boolean f33752i = true;

    /* renamed from: b */
    public TextView f33753b;

    /* renamed from: f */
    public SimpleDateFormat f33754f;

    /* renamed from: g */
    public Context f33755g;

    /* renamed from: h */
    public StringBuffer f33756h = new StringBuffer();

    /* renamed from: com.tencent.smtt.utils.TbsLogClient$a */
    /* loaded from: classes2.dex */
    private class RunnableC4874a implements Runnable {

        /* renamed from: a */
        public String f33757a;

        public RunnableC4874a(String str) {
            this.f33757a = null;
            this.f33757a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextView textView = TbsLogClient.this.f33753b;
            if (textView != null) {
                textView.append(this.f33757a + "\n");
            }
        }
    }

    public TbsLogClient(Context context) {
        this.f33754f = null;
        this.f33755g = null;
        try {
            this.f33755g = context.getApplicationContext();
            this.f33754f = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss.SSS", Locale.US);
        } catch (Exception unused) {
            this.f33754f = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss.SSS");
        }
    }

    /* renamed from: a */
    private void m7606a() {
        String a;
        try {
            if (f33749c == null) {
                if (!Environment.getExternalStorageState().equals("mounted") || (a = FileUtil.m7652a(this.f33755g, 6)) == null) {
                    f33749c = null;
                } else {
                    f33749c = new File(a, "tbslog.txt");
                    f33750d = LogFileUtils.createKey();
                    f33751e = LogFileUtils.createHeaderText(f33749c.getName(), f33750d);
                }
            }
        } catch (NullPointerException e) {
            e.printStackTrace();
        } catch (SecurityException e2) {
            e2.printStackTrace();
        }
    }

    public static void setWriteLogJIT(boolean z) {
        f33752i = z;
    }

    /* renamed from: d */
    public void m7605d(String str, String str2) {
    }

    /* renamed from: e */
    public void m7604e(String str, String str2) {
    }

    /* renamed from: i */
    public void m7603i(String str, String str2) {
    }

    public void setLogView(TextView textView) {
        this.f33753b = textView;
    }

    public void showLog(String str) {
        TextView textView = this.f33753b;
        if (textView != null) {
            textView.post(new RunnableC4874a(str));
        }
    }

    /* renamed from: v */
    public void m7602v(String str, String str2) {
    }

    /* renamed from: w */
    public void m7601w(String str, String str2) {
    }

    public void writeLog(String str) {
        try {
            String format = this.f33754f.format(Long.valueOf(System.currentTimeMillis()));
            StringBuffer stringBuffer = this.f33756h;
            stringBuffer.append(format);
            stringBuffer.append(" pid=");
            stringBuffer.append(Process.myPid());
            stringBuffer.append(" tid=");
            stringBuffer.append(Process.myTid());
            stringBuffer.append(str);
            stringBuffer.append("\n");
            if (Thread.currentThread() != Looper.getMainLooper().getThread() || f33752i) {
                writeLogToDisk();
            }
            if (this.f33756h.length() > 524288) {
                this.f33756h.delete(0, this.f33756h.length());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void writeLogToDisk() {
        try {
            m7606a();
            if (f33749c != null) {
                LogFileUtils.writeDataToStorage(f33749c, f33750d, f33751e, this.f33756h.toString(), true);
                this.f33756h.delete(0, this.f33756h.length());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
