package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.tencent.smtt.sdk.TbsReaderView;
import java.util.LinkedList;

public class TbsReaderPredownload {
    public static final int READER_SO_SUCCESS = 2;
    public static final int READER_WAIT_IN_QUEUE = 3;

    /* renamed from: b */
    static final String[] f2294b = {"docx", "pptx", "xlsx", "pdf", "epub", "txt"};

    /* renamed from: a */
    Handler f2295a = null;

    /* renamed from: c */
    LinkedList<String> f2296c = new LinkedList<>();

    /* renamed from: d */
    boolean f2297d;

    /* renamed from: e */
    ReaderWizard f2298e;

    /* renamed from: f */
    TbsReaderView.ReaderCallback f2299f;

    /* renamed from: g */
    Object f2300g;

    /* renamed from: h */
    Context f2301h;

    /* renamed from: i */
    ReaderPreDownloadCallback f2302i;

    /* renamed from: j */
    String f2303j;

    public interface ReaderPreDownloadCallback {
        public static final int NOTIFY_PLUGIN_FAILED = -1;
        public static final int NOTIFY_PLUGIN_SUCCESS = 0;

        void onEvent(String str, int i, boolean z);
    }

    public TbsReaderPredownload(ReaderPreDownloadCallback readerPreDownloadCallback) {
        this.f2297d = false;
        this.f2298e = null;
        this.f2299f = null;
        this.f2300g = null;
        this.f2301h = null;
        this.f2302i = null;
        this.f2303j = "";
        this.f2302i = readerPreDownloadCallback;
        for (String str : f2294b) {
            this.f2296c.add(str);
        }
        mo51860a();
    }

    /* renamed from: b */
    private void m2409b() {
        mo51864b(3);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo51860a() {
        this.f2295a = new Handler(Looper.getMainLooper()) {
            /* class com.tencent.smtt.sdk.TbsReaderPredownload.HandlerC46262 */

            public void handleMessage(Message message) {
                if (message.what == 3 && !TbsReaderPredownload.this.f2296c.isEmpty()) {
                    TbsReaderPredownload tbsReaderPredownload = TbsReaderPredownload.this;
                    if (!tbsReaderPredownload.f2297d) {
                        String removeFirst = tbsReaderPredownload.f2296c.removeFirst();
                        TbsReaderPredownload tbsReaderPredownload2 = TbsReaderPredownload.this;
                        tbsReaderPredownload2.f2303j = removeFirst;
                        if (!tbsReaderPredownload2.mo51863a(removeFirst)) {
                            TbsReaderPredownload.this.mo51861a(-1);
                        }
                    }
                }
            }
        };
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo51861a(int i) {
        if (this.f2302i != null) {
            this.f2302i.onEvent(this.f2303j, i, this.f2296c.isEmpty());
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo51862a(int i, int i2) {
        this.f2295a.sendMessageDelayed(this.f2295a.obtainMessage(i), (long) i2);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo51863a(String str) {
        if (this.f2300g == null || this.f2298e == null || !ReaderWizard.isSupportExt(str)) {
            return false;
        }
        return this.f2298e.checkPlugin(this.f2300g, this.f2301h, str, true);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo51864b(int i) {
        this.f2295a.removeMessages(i);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean mo51865c(int i) {
        return this.f2295a.hasMessages(i);
    }

    public boolean init(Context context) {
        if (context == null) {
            return false;
        }
        this.f2301h = context.getApplicationContext();
        boolean a = TbsReaderView.m2416a(context.getApplicationContext());
        this.f2299f = new TbsReaderView.ReaderCallback() {
            /* class com.tencent.smtt.sdk.TbsReaderPredownload.C46251 */

            @Override // com.tencent.smtt.sdk.TbsReaderView.ReaderCallback
            public void onCallBackAction(Integer num, Object obj, Object obj2) {
                int intValue;
                if (num.intValue() == 5012 && 5014 != (intValue = ((Integer) obj).intValue())) {
                    if (5013 == intValue || intValue == 0) {
                        TbsReaderPredownload.this.mo51861a(0);
                    } else {
                        TbsReaderPredownload.this.mo51861a(-1);
                    }
                    TbsReaderPredownload tbsReaderPredownload = TbsReaderPredownload.this;
                    tbsReaderPredownload.f2303j = "";
                    tbsReaderPredownload.mo51862a(3, 100);
                }
            }
        };
        try {
            if (this.f2298e == null) {
                this.f2298e = new ReaderWizard(this.f2299f);
            }
            if (this.f2300g == null) {
                this.f2300g = this.f2298e.getTbsReader();
            }
            return this.f2300g != null ? this.f2298e.initTbsReader(this.f2300g, context.getApplicationContext()) : a;
        } catch (NullPointerException unused) {
            Log.e("TbsReaderPredownload", "Unexpect null object!");
            return false;
        }
    }

    public void pause() {
        this.f2297d = true;
    }

    public void shutdown() {
        this.f2302i = null;
        this.f2297d = false;
        this.f2296c.clear();
        m2409b();
        ReaderWizard readerWizard = this.f2298e;
        if (readerWizard != null) {
            readerWizard.destroy(this.f2300g);
            this.f2300g = null;
        }
        this.f2301h = null;
    }

    public void start(String str) {
        this.f2297d = false;
        mo51864b(3);
        this.f2296c.add(str);
        mo51862a(3, 100);
    }

    public void startAll() {
        this.f2297d = false;
        if (!false && !mo51865c(3)) {
            mo51862a(3, 100);
        }
    }
}
