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

    /* renamed from: a */
    public static TbsLogClient f11386a = null;

    /* renamed from: c */
    public static File f11387c = null;

    /* renamed from: d */
    public static String f11388d = null;

    /* renamed from: e */
    public static byte[] f11389e = null;

    /* renamed from: i */
    public static boolean f11390i = true;

    /* renamed from: b */
    public TextView f11391b;

    /* renamed from: f */
    public SimpleDateFormat f11392f;

    /* renamed from: g */
    public Context f11393g;

    /* renamed from: h */
    public StringBuffer f11394h = new StringBuffer();

    /* renamed from: com.tencent.smtt.utils.TbsLogClient$a */
    /* loaded from: classes2.dex */
    public class RunnableC3787a implements Runnable {

        /* renamed from: a */
        public String f11395a;

        public RunnableC3787a(String str) {
            this.f11395a = null;
            this.f11395a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextView textView = TbsLogClient.this.f11391b;
            if (textView != null) {
                textView.append(this.f11395a + IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
    }

    public TbsLogClient(Context context) {
        this.f11392f = null;
        this.f11393g = null;
        try {
            this.f11393g = context.getApplicationContext();
            this.f11392f = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss.SSS", Locale.US);
        } catch (Exception unused) {
            this.f11392f = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss.SSS");
        }
    }

    /* renamed from: a */
    private void m11327a() {
        String a;
        try {
            if (f11387c == null) {
                if (!Environment.getExternalStorageState().equals("mounted") || (a = FileUtil.m11374a(this.f11393g, 6)) == null) {
                    f11387c = null;
                } else {
                    f11387c = new File(a, "tbslog.txt");
                    f11388d = LogFileUtils.createKey();
                    f11389e = LogFileUtils.createHeaderText(f11387c.getName(), f11388d);
                }
            }
        } catch (NullPointerException e) {
            e.printStackTrace();
        } catch (SecurityException e2) {
            e2.printStackTrace();
        }
    }

    public static void setWriteLogJIT(boolean z) {
        f11390i = z;
    }

    /* renamed from: d */
    public void m11326d(String str, String str2) {
    }

    /* renamed from: e */
    public void m11325e(String str, String str2) {
    }

    /* renamed from: i */
    public void m11324i(String str, String str2) {
    }

    public void setLogView(TextView textView) {
        this.f11391b = textView;
    }

    public void showLog(String str) {
        TextView textView = this.f11391b;
        if (textView != null) {
            textView.post(new RunnableC3787a(str));
        }
    }

    /* renamed from: v */
    public void m11323v(String str, String str2) {
    }

    /* renamed from: w */
    public void m11322w(String str, String str2) {
    }

    public void writeLog(String str) {
        try {
            String format = this.f11392f.format(Long.valueOf(System.currentTimeMillis()));
            StringBuffer stringBuffer = this.f11394h;
            stringBuffer.append(format);
            stringBuffer.append(" pid=");
            stringBuffer.append(Process.myPid());
            stringBuffer.append(" tid=");
            stringBuffer.append(Process.myTid());
            stringBuffer.append(str);
            stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
            if (Thread.currentThread() != Looper.getMainLooper().getThread() || f11390i) {
                writeLogToDisk();
            }
            if (this.f11394h.length() > 524288) {
                this.f11394h.delete(0, this.f11394h.length());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void writeLogToDisk() {
        try {
            m11327a();
            if (f11387c != null) {
                LogFileUtils.writeDataToStorage(f11387c, f11388d, f11389e, this.f11394h.toString(), true);
                this.f11394h.delete(0, this.f11394h.length());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
