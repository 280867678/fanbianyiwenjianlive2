package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Environment;
import android.os.Looper;
import android.os.Process;
import android.widget.TextView;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Locale;

public class TbsLogClient {

    /* renamed from: a */
    static TbsLogClient f2731a = null;

    /* renamed from: c */
    static File f2732c = null;

    /* renamed from: d */
    static String f2733d = null;

    /* renamed from: e */
    static byte[] f2734e = null;

    /* renamed from: i */
    private static boolean f2735i = true;

    /* renamed from: b */
    TextView f2736b;

    /* renamed from: f */
    private SimpleDateFormat f2737f = null;

    /* renamed from: g */
    private Context f2738g = null;

    /* renamed from: h */
    private StringBuffer f2739h = new StringBuffer();

    /* access modifiers changed from: private */
    /* renamed from: com.tencent.smtt.utils.TbsLogClient$a */
    public class RunnableC4724a implements Runnable {

        /* renamed from: a */
        String f2740a = null;

        RunnableC4724a(String str) {
            this.f2740a = str;
        }

        public void run() {
            TextView textView = TbsLogClient.this.f2736b;
            if (textView != null) {
                textView.append(this.f2740a + "\n");
            }
        }
    }

    public TbsLogClient(Context context) {
        try {
            this.f2738g = context.getApplicationContext();
            this.f2737f = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss.SSS", Locale.US);
        } catch (Exception unused) {
            this.f2737f = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss.SSS");
        }
    }

    /* renamed from: a */
    private void m2982a() {
        String a;
        try {
            if (f2732c != null) {
                return;
            }
            if (!Environment.getExternalStorageState().equals("mounted") || (a = FileUtil.m2935a(this.f2738g, 6)) == null) {
                f2732c = null;
                return;
            }
            f2732c = new File(a, "tbslog.txt");
            f2733d = LogFileUtils.createKey();
            f2734e = LogFileUtils.createHeaderText(f2732c.getName(), f2733d);
        } catch (SecurityException e) {
            e.printStackTrace();
        } catch (NullPointerException e2) {
            e2.printStackTrace();
        }
    }

    public static void setWriteLogJIT(boolean z) {
        f2735i = z;
    }

    /* renamed from: d */
    public void mo52585d(String str, String str2) {
    }

    /* renamed from: e */
    public void mo52586e(String str, String str2) {
    }

    /* renamed from: i */
    public void mo52587i(String str, String str2) {
    }

    public void setLogView(TextView textView) {
        this.f2736b = textView;
    }

    public void showLog(String str) {
        TextView textView = this.f2736b;
        if (textView != null) {
            textView.post(new RunnableC4724a(str));
        }
    }

    /* renamed from: v */
    public void mo52590v(String str, String str2) {
    }

    /* renamed from: w */
    public void mo52591w(String str, String str2) {
    }

    public void writeLog(String str) {
        try {
            String format = this.f2737f.format(Long.valueOf(System.currentTimeMillis()));
            StringBuffer stringBuffer = this.f2739h;
            stringBuffer.append(format);
            stringBuffer.append(" pid=");
            stringBuffer.append(Process.myPid());
            stringBuffer.append(" tid=");
            stringBuffer.append(Process.myTid());
            stringBuffer.append(str);
            stringBuffer.append("\n");
            if (Thread.currentThread() != Looper.getMainLooper().getThread() || f2735i) {
                writeLogToDisk();
            }
            if (this.f2739h.length() > 524288) {
                this.f2739h.delete(0, this.f2739h.length());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void writeLogToDisk() {
        try {
            m2982a();
            if (f2732c != null) {
                LogFileUtils.writeDataToStorage(f2732c, f2733d, f2734e, this.f2739h.toString(), true);
                this.f2739h.delete(0, this.f2739h.length());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
