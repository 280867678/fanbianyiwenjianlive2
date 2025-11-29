package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Environment;
import android.os.Looper;
import android.os.Process;
import android.widget.TextView;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes3.dex */
public class TbsLogClient {

    /* renamed from: a */
    static TbsLogClient f46438a = null;

    /* renamed from: c */
    static File f46439c = null;

    /* renamed from: d */
    static String f46440d = null;

    /* renamed from: e */
    static byte[] f46441e = null;

    /* renamed from: i */
    private static boolean f46442i = true;

    /* renamed from: b */
    TextView f46443b;

    /* renamed from: f */
    private SimpleDateFormat f46444f;

    /* renamed from: g */
    private Context f46445g;

    /* renamed from: h */
    private StringBuffer f46446h = new StringBuffer();

    /* renamed from: com.tencent.smtt.utils.TbsLogClient$a */
    /* loaded from: classes3.dex */
    private class RunnableC13263a implements Runnable {

        /* renamed from: a */
        String f46447a;

        RunnableC13263a(String str) {
            this.f46447a = null;
            this.f46447a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TbsLogClient.this.f46443b != null) {
                TextView textView = TbsLogClient.this.f46443b;
                textView.append(this.f46447a + "\n");
            }
        }
    }

    public TbsLogClient(Context context) {
        this.f46444f = null;
        this.f46445g = null;
        try {
            this.f46445g = context.getApplicationContext();
            this.f46444f = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss.SSS", Locale.US);
        } catch (Exception unused) {
            this.f46444f = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss.SSS");
        }
    }

    /* renamed from: a */
    private void m26588a() {
        String a;
        try {
            if (f46439c == null) {
                if (!Environment.getExternalStorageState().equals("mounted") || (a = FileUtil.m26635a(this.f46445g, 6)) == null) {
                    f46439c = null;
                } else {
                    f46439c = new File(a, "tbslog.txt");
                    f46440d = LogFileUtils.createKey();
                    f46441e = LogFileUtils.createHeaderText(f46439c.getName(), f46440d);
                }
            }
        } catch (NullPointerException e) {
            e.printStackTrace();
        } catch (SecurityException e2) {
            e2.printStackTrace();
        }
    }

    public static void setWriteLogJIT(boolean z) {
        f46442i = z;
    }

    /* renamed from: d */
    public void m26587d(String str, String str2) {
    }

    /* renamed from: e */
    public void m26586e(String str, String str2) {
    }

    /* renamed from: i */
    public void m26585i(String str, String str2) {
    }

    public void setLogView(TextView textView) {
        this.f46443b = textView;
    }

    public void showLog(String str) {
        TextView textView = this.f46443b;
        if (textView != null) {
            textView.post(new RunnableC13263a(str));
        }
    }

    /* renamed from: v */
    public void m26584v(String str, String str2) {
    }

    /* renamed from: w */
    public void m26583w(String str, String str2) {
    }

    public void writeLog(String str) {
        try {
            String format = this.f46444f.format(Long.valueOf(System.currentTimeMillis()));
            StringBuffer stringBuffer = this.f46446h;
            stringBuffer.append(format);
            stringBuffer.append(" pid=");
            stringBuffer.append(Process.myPid());
            stringBuffer.append(" tid=");
            stringBuffer.append(Process.myTid());
            stringBuffer.append(str);
            stringBuffer.append("\n");
            if (Thread.currentThread() != Looper.getMainLooper().getThread() || f46442i) {
                writeLogToDisk();
            }
            if (this.f46446h.length() > 524288) {
                this.f46446h.delete(0, this.f46446h.length());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void writeLogToDisk() {
        try {
            m26588a();
            if (f46439c != null) {
                LogFileUtils.writeDataToStorage(f46439c, f46440d, f46441e, this.f46446h.toString(), true);
                this.f46446h.delete(0, this.f46446h.length());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
