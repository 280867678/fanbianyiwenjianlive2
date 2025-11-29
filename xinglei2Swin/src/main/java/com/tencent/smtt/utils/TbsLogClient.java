package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Environment;
import android.os.Looper;
import android.os.Process;
import android.widget.TextView;
import com.seven.movie.common.utils.IOUtils;
import java.io.File;
import java.text.SimpleDateFormat;

public class TbsLogClient {
    static TbsLogClient a = null;
    static File c = null;
    static String d = null;
    static byte[] e = null;
    private static boolean i = true;
    TextView b;
    private SimpleDateFormat f = null;
    private Context g = null;
    private StringBuffer h = new StringBuffer();

    private class a implements Runnable {
        String a = null;
        final /* synthetic */ TbsLogClient b;

        a(TbsLogClient tbsLogClient, String str) {
            this.b = tbsLogClient;
            this.a = str;
        }

        public void run() {
            TextView textView = this.b.b;
            if (textView != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.a);
                stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
                textView.append(stringBuilder.toString());
            }
        }
    }

    public TbsLogClient(android.content.Context r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = "yyyy-MM-dd_HH:mm:ss.SSS";
        r2.<init>();
        r1 = 0;
        r2.f = r1;
        r2.g = r1;
        r1 = new java.lang.StringBuffer;
        r1.<init>();
        r2.h = r1;
        r3 = r3.getApplicationContext();	 Catch:{ Exception -> 0x0021 }
        r2.g = r3;	 Catch:{ Exception -> 0x0021 }
        r3 = new java.text.SimpleDateFormat;	 Catch:{ Exception -> 0x0021 }
        r1 = java.util.Locale.US;	 Catch:{ Exception -> 0x0021 }
        r3.<init>(r0, r1);	 Catch:{ Exception -> 0x0021 }
        r2.f = r3;	 Catch:{ Exception -> 0x0021 }
        goto L_0x0028;
    L_0x0021:
        r3 = new java.text.SimpleDateFormat;
        r3.<init>(r0);
        r2.f = r3;
    L_0x0028:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.TbsLogClient.<init>(android.content.Context):void");
    }

    private void a() {
        try {
            if (c == null) {
                if (Environment.getExternalStorageState().equals("mounted")) {
                    String a = FileUtil.a(this.g, 6);
                    if (a != null) {
                        c = new File(a, "tbslog.txt");
                        d = LogFileUtils.createKey();
                        e = LogFileUtils.createHeaderText(c.getName(), d);
                        return;
                    }
                }
                c = null;
            }
        } catch (SecurityException e) {
            e.printStackTrace();
        } catch (NullPointerException e2) {
            e2.printStackTrace();
        }
    }

    public static void setWriteLogJIT(boolean z) {
        i = z;
    }

    public void d(String str, String str2) {
    }

    public void e(String str, String str2) {
    }

    public void i(String str, String str2) {
    }

    public void setLogView(TextView textView) {
        this.b = textView;
    }

    public void showLog(String str) {
        TextView textView = this.b;
        if (textView != null) {
            textView.post(new a(this, str));
        }
    }

    public void v(String str, String str2) {
    }

    public void w(String str, String str2) {
    }

    public void writeLog(String str) {
        try {
            String format = this.f.format(Long.valueOf(System.currentTimeMillis()));
            StringBuffer stringBuffer = this.h;
            stringBuffer.append(format);
            stringBuffer.append(" pid=");
            stringBuffer.append(Process.myPid());
            stringBuffer.append(" tid=");
            stringBuffer.append(Process.myTid());
            stringBuffer.append(str);
            stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
            if (Thread.currentThread() != Looper.getMainLooper().getThread() || i) {
                writeLogToDisk();
            }
            if (this.h.length() > 524288) {
                this.h.delete(0, this.h.length());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void writeLogToDisk() {
        try {
            a();
            if (c != null) {
                LogFileUtils.writeDataToStorage(c, d, e, this.h.toString(), true);
                this.h.delete(0, this.h.length());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
