package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Environment;
import android.os.Looper;
import android.os.Process;
import android.widget.TextView;
import com.seven.movie.common.utils.IOUtils;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes9.dex */
public class TbsLogClient {

    /* renamed from: a */
    static TbsLogClient f3981a = null;

    /* renamed from: c */
    static File f3982c = null;

    /* renamed from: d */
    static String f3983d = null;

    /* renamed from: e */
    static byte[] f3984e = null;

    /* renamed from: i */
    private static boolean f3985i = true;

    /* renamed from: b */
    TextView f3986b;

    /* renamed from: f */
    private SimpleDateFormat f3987f;

    /* renamed from: g */
    private Context f3988g;

    /* renamed from: h */
    private StringBuffer f3989h = new StringBuffer();

    /* renamed from: com.tencent.smtt.utils.TbsLogClient$a */
    /* loaded from: classes9.dex */
    private class RunnableC8625a implements Runnable {

        /* renamed from: a */
        String f3990a;

        RunnableC8625a(String str) {
            this.f3990a = null;
            this.f3990a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextView textView = TbsLogClient.this.f3986b;
            if (textView != null) {
                textView.append(this.f3990a + IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
    }

    public TbsLogClient(Context context) {
        this.f3987f = null;
        this.f3988g = null;
        try {
            this.f3988g = context.getApplicationContext();
            this.f3987f = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss.SSS", Locale.US);
        } catch (Exception unused) {
            this.f3987f = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss.SSS");
        }
    }

    /* renamed from: a */
    private void m387a() {
        String a;
        try {
            if (f3982c == null) {
                if (!Environment.getExternalStorageState().equals("mounted") || (a = FileUtil.m434a(this.f3988g, 6)) == null) {
                    f3982c = null;
                } else {
                    f3982c = new File(a, "tbslog.txt");
                    f3983d = LogFileUtils.createKey();
                    f3984e = LogFileUtils.createHeaderText(f3982c.getName(), f3983d);
                }
            }
        } catch (NullPointerException e) {
            e.printStackTrace();
        } catch (SecurityException e2) {
            e2.printStackTrace();
        }
    }

    public static void setWriteLogJIT(boolean z) {
        f3985i = z;
    }

    /* renamed from: d */
    public void m386d(String str, String str2) {
    }

    /* renamed from: e */
    public void m385e(String str, String str2) {
    }

    /* renamed from: i */
    public void m384i(String str, String str2) {
    }

    public void setLogView(TextView textView) {
        this.f3986b = textView;
    }

    public void showLog(String str) {
        TextView textView = this.f3986b;
        if (textView != null) {
            textView.post(new RunnableC8625a(str));
        }
    }

    /* renamed from: v */
    public void m383v(String str, String str2) {
    }

    /* renamed from: w */
    public void m382w(String str, String str2) {
    }

    public void writeLog(String str) {
        try {
            String format = this.f3987f.format(Long.valueOf(System.currentTimeMillis()));
            StringBuffer stringBuffer = this.f3989h;
            stringBuffer.append(format);
            stringBuffer.append(" pid=");
            stringBuffer.append(Process.myPid());
            stringBuffer.append(" tid=");
            stringBuffer.append(Process.myTid());
            stringBuffer.append(str);
            stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
            if (Thread.currentThread() != Looper.getMainLooper().getThread() || f3985i) {
                writeLogToDisk();
            }
            if (this.f3989h.length() > 524288) {
                this.f3989h.delete(0, this.f3989h.length());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void writeLogToDisk() {
        try {
            m387a();
            if (f3982c != null) {
                LogFileUtils.writeDataToStorage(f3982c, f3983d, f3984e, this.f3989h.toString(), true);
                this.f3989h.delete(0, this.f3989h.length());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
