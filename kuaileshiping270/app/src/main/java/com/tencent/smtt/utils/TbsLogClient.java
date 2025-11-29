package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Environment;
import android.os.Looper;
import android.os.Process;
import android.widget.TextView;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes4.dex */
public class TbsLogClient {

    /* renamed from: a */
    public static TbsLogClient f1964a = null;

    /* renamed from: c */
    public static File f1965c = null;

    /* renamed from: d */
    public static String f1966d = null;

    /* renamed from: e */
    public static byte[] f1967e = null;

    /* renamed from: i */
    public static boolean f1968i = true;

    /* renamed from: b */
    public TextView f1969b;

    /* renamed from: f */
    public SimpleDateFormat f1970f;

    /* renamed from: g */
    public Context f1971g;

    /* renamed from: h */
    public StringBuffer f1972h = new StringBuffer();

    /* renamed from: com.tencent.smtt.utils.TbsLogClient$a */
    /* loaded from: classes4.dex */
    public class RunnableC2672a implements Runnable {

        /* renamed from: a */
        public String f1973a;

        public RunnableC2672a(String str) {
            this.f1973a = null;
            this.f1973a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextView textView = TbsLogClient.this.f1969b;
            if (textView != null) {
                textView.append(this.f1973a + "\n");
            }
        }
    }

    public TbsLogClient(Context context) {
        this.f1970f = null;
        this.f1971g = null;
        try {
            this.f1971g = context.getApplicationContext();
            this.f1970f = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss.SSS", Locale.US);
        } catch (Exception unused) {
            this.f1970f = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss.SSS");
        }
    }

    /* renamed from: a */
    private void m205a() {
        String a;
        try {
            if (f1965c == null) {
                if (!Environment.getExternalStorageState().equals("mounted") || (a = FileUtil.m258a(this.f1971g, 6)) == null) {
                    f1965c = null;
                } else {
                    f1965c = new File(a, "tbslog.txt");
                    f1966d = LogFileUtils.createKey();
                    f1967e = LogFileUtils.createHeaderText(f1965c.getName(), f1966d);
                }
            }
        } catch (NullPointerException e) {
            e.printStackTrace();
        } catch (SecurityException e2) {
            e2.printStackTrace();
        }
    }

    public static void setWriteLogJIT(boolean z) {
        f1968i = z;
    }

    /* renamed from: d */
    public void m204d(String str, String str2) {
    }

    /* renamed from: e */
    public void m203e(String str, String str2) {
    }

    /* renamed from: i */
    public void m202i(String str, String str2) {
    }

    public void setLogView(TextView textView) {
        this.f1969b = textView;
    }

    public void showLog(String str) {
        TextView textView = this.f1969b;
        if (textView != null) {
            textView.post(new RunnableC2672a(str));
        }
    }

    /* renamed from: v */
    public void m201v(String str, String str2) {
    }

    /* renamed from: w */
    public void m200w(String str, String str2) {
    }

    public void writeLog(String str) {
        try {
            String format = this.f1970f.format(Long.valueOf(System.currentTimeMillis()));
            StringBuffer stringBuffer = this.f1972h;
            stringBuffer.append(format);
            stringBuffer.append(" pid=");
            stringBuffer.append(Process.myPid());
            stringBuffer.append(" tid=");
            stringBuffer.append(Process.myTid());
            stringBuffer.append(str);
            stringBuffer.append("\n");
            if (Thread.currentThread() != Looper.getMainLooper().getThread() || f1968i) {
                writeLogToDisk();
            }
            if (this.f1972h.length() > 524288) {
                this.f1972h.delete(0, this.f1972h.length());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void writeLogToDisk() {
        try {
            m205a();
            if (f1965c != null) {
                LogFileUtils.writeDataToStorage(f1965c, f1966d, f1967e, this.f1972h.toString(), true);
                this.f1972h.delete(0, this.f1972h.length());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
