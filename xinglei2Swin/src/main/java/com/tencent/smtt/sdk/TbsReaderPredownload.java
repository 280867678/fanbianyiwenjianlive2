package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.smtt.sdk.TbsReaderView.ReaderCallback;
import java.util.LinkedList;

public class TbsReaderPredownload {
    public static final int READER_SO_SUCCESS = 2;
    public static final int READER_WAIT_IN_QUEUE = 3;
    static final String[] b = new String[]{"docx", "pptx", "xlsx", "pdf", "epub", "txt"};
    Handler a = null;
    LinkedList<String> c = new LinkedList();
    boolean d;
    ReaderWizard e;
    ReaderCallback f;
    Object g;
    Context h;
    ReaderPreDownloadCallback i;
    String j;

    public interface ReaderPreDownloadCallback {
        public static final int NOTIFY_PLUGIN_FAILED = -1;
        public static final int NOTIFY_PLUGIN_SUCCESS = 0;

        void onEvent(String str, int i, boolean z);
    }

    public TbsReaderPredownload(ReaderPreDownloadCallback readerPreDownloadCallback) {
        int i = 0;
        this.d = false;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = "";
        this.i = readerPreDownloadCallback;
        String[] strArr = b;
        int length = strArr.length;
        while (i < length) {
            this.c.add(strArr[i]);
            i++;
        }
        a();
    }

    private void b() {
        b(3);
    }

    void a() {
        this.a = new Handler(this, Looper.getMainLooper()) {
            final /* synthetic */ TbsReaderPredownload a;

            public void handleMessage(Message message) {
                if (message.what == 3) {
                    if (!this.a.c.isEmpty()) {
                        TbsReaderPredownload tbsReaderPredownload = this.a;
                        if (!tbsReaderPredownload.d) {
                            String str = (String) tbsReaderPredownload.c.removeFirst();
                            TbsReaderPredownload tbsReaderPredownload2 = this.a;
                            tbsReaderPredownload2.j = str;
                            if (!tbsReaderPredownload2.a(str)) {
                                this.a.a(-1);
                            }
                        }
                    }
                }
            }
        };
    }

    void a(int i) {
        if (this.i != null) {
            this.i.onEvent(this.j, i, this.c.isEmpty());
        }
    }

    void a(int i, int i2) {
        this.a.sendMessageDelayed(this.a.obtainMessage(i), (long) i2);
    }

    boolean a(String str) {
        if (this.g != null) {
            if (this.e != null) {
                return !ReaderWizard.isSupportExt(str) ? false : this.e.checkPlugin(this.g, this.h, str, true);
            }
        }
        return false;
    }

    void b(int i) {
        this.a.removeMessages(i);
    }

    boolean c(int i) {
        return this.a.hasMessages(i);
    }

    public boolean init(android.content.Context r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = 0;
        if (r5 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = r5.getApplicationContext();
        r4.h = r1;
        r1 = r5.getApplicationContext();
        r1 = com.tencent.smtt.sdk.TbsReaderView.a(r1);
        r2 = new com.tencent.smtt.sdk.TbsReaderPredownload$1;
        r2.<init>(r4);
        r4.f = r2;
        r2 = r4.e;	 Catch:{ NullPointerException -> 0x0046 }
        if (r2 != 0) goto L_0x0026;	 Catch:{ NullPointerException -> 0x0046 }
    L_0x001d:
        r2 = new com.tencent.smtt.sdk.ReaderWizard;	 Catch:{ NullPointerException -> 0x0046 }
        r3 = r4.f;	 Catch:{ NullPointerException -> 0x0046 }
        r2.<init>(r3);	 Catch:{ NullPointerException -> 0x0046 }
        r4.e = r2;	 Catch:{ NullPointerException -> 0x0046 }
    L_0x0026:
        r2 = r4.g;	 Catch:{ NullPointerException -> 0x0046 }
        if (r2 != 0) goto L_0x0032;	 Catch:{ NullPointerException -> 0x0046 }
    L_0x002a:
        r2 = r4.e;	 Catch:{ NullPointerException -> 0x0046 }
        r2 = r2.getTbsReader();	 Catch:{ NullPointerException -> 0x0046 }
        r4.g = r2;	 Catch:{ NullPointerException -> 0x0046 }
    L_0x0032:
        r2 = r4.g;	 Catch:{ NullPointerException -> 0x0046 }
        if (r2 == 0) goto L_0x0044;	 Catch:{ NullPointerException -> 0x0046 }
    L_0x0036:
        r1 = r4.e;	 Catch:{ NullPointerException -> 0x0046 }
        r2 = r4.g;	 Catch:{ NullPointerException -> 0x0046 }
        r5 = r5.getApplicationContext();	 Catch:{ NullPointerException -> 0x0046 }
        r5 = r1.initTbsReader(r2, r5);	 Catch:{ NullPointerException -> 0x0046 }
        r0 = r5;
        goto L_0x004d;
    L_0x0044:
        r0 = r1;
        goto L_0x004d;
    L_0x0046:
        r5 = "TbsReaderPredownload";
        r1 = "Unexpect null object!";
        android.util.Log.e(r5, r1);
    L_0x004d:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsReaderPredownload.init(android.content.Context):boolean");
    }

    public void pause() {
        this.d = true;
    }

    public void shutdown() {
        this.i = null;
        this.d = false;
        this.c.clear();
        b();
        ReaderWizard readerWizard = this.e;
        if (readerWizard != null) {
            readerWizard.destroy(this.g);
            this.g = null;
        }
        this.h = null;
    }

    public void start(String str) {
        this.d = false;
        b(3);
        this.c.add(str);
        a(3, 100);
    }

    public void startAll() {
        this.d = false;
        if ((0 | c(3)) == 0) {
            a(3, 100);
        }
    }
}
