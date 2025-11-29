package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.tencent.smtt.sdk.TbsReaderView;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class TbsReaderPredownload {
    public static final int READER_SO_SUCCESS = 2;
    public static final int READER_WAIT_IN_QUEUE = 3;

    /* renamed from: b */
    static final String[] f3544b = {"docx", "pptx", "xlsx", "pdf", "epub", "txt"};

    /* renamed from: i */
    ReaderPreDownloadCallback f3552i;

    /* renamed from: a */
    Handler f3545a = null;

    /* renamed from: c */
    LinkedList<String> f3546c = new LinkedList<>();

    /* renamed from: d */
    boolean f3547d = false;

    /* renamed from: e */
    ReaderWizard f3548e = null;

    /* renamed from: f */
    TbsReaderView.ReaderCallback f3549f = null;

    /* renamed from: g */
    Object f3550g = null;

    /* renamed from: h */
    Context f3551h = null;

    /* renamed from: j */
    String f3553j = "";

    /* loaded from: classes9.dex */
    public interface ReaderPreDownloadCallback {
        public static final int NOTIFY_PLUGIN_FAILED = -1;
        public static final int NOTIFY_PLUGIN_SUCCESS = 0;

        void onEvent(String str, int i, boolean z);
    }

    public TbsReaderPredownload(ReaderPreDownloadCallback readerPreDownloadCallback) {
        this.f3552i = null;
        this.f3552i = readerPreDownloadCallback;
        for (String str : f3544b) {
            this.f3546c.add(str);
        }
        m955a();
    }

    /* renamed from: b */
    private void m951b() {
        m950b(3);
    }

    /* renamed from: a */
    void m955a() {
        this.f3545a = new Handler(Looper.getMainLooper()) { // from class: com.tencent.smtt.sdk.TbsReaderPredownload.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 3 && !TbsReaderPredownload.this.f3546c.isEmpty()) {
                    TbsReaderPredownload tbsReaderPredownload = TbsReaderPredownload.this;
                    if (!tbsReaderPredownload.f3547d) {
                        String removeFirst = tbsReaderPredownload.f3546c.removeFirst();
                        TbsReaderPredownload tbsReaderPredownload2 = TbsReaderPredownload.this;
                        tbsReaderPredownload2.f3553j = removeFirst;
                        if (!tbsReaderPredownload2.m952a(removeFirst)) {
                            TbsReaderPredownload.this.m954a(-1);
                        }
                    }
                }
            }
        };
    }

    /* renamed from: a */
    void m954a(int i) {
        if (this.f3552i != null) {
            this.f3552i.onEvent(this.f3553j, i, this.f3546c.isEmpty());
        }
    }

    /* renamed from: a */
    void m953a(int i, int i2) {
        this.f3545a.sendMessageDelayed(this.f3545a.obtainMessage(i), i2);
    }

    /* renamed from: a */
    boolean m952a(String str) {
        if (this.f3550g == null || this.f3548e == null || !ReaderWizard.isSupportExt(str)) {
            return false;
        }
        return this.f3548e.checkPlugin(this.f3550g, this.f3551h, str, true);
    }

    /* renamed from: b */
    void m950b(int i) {
        this.f3545a.removeMessages(i);
    }

    /* renamed from: c */
    boolean m949c(int i) {
        return this.f3545a.hasMessages(i);
    }

    public boolean init(Context context) {
        if (context == null) {
            return false;
        }
        this.f3551h = context.getApplicationContext();
        boolean a = TbsReaderView.m947a(context.getApplicationContext());
        this.f3549f = new TbsReaderView.ReaderCallback() { // from class: com.tencent.smtt.sdk.TbsReaderPredownload.1
            @Override // com.tencent.smtt.sdk.TbsReaderView.ReaderCallback
            public void onCallBackAction(Integer num, Object obj, Object obj2) {
                int intValue;
                if (num.intValue() == 5012 && 5014 != (intValue = ((Integer) obj).intValue())) {
                    if (5013 == intValue || intValue == 0) {
                        TbsReaderPredownload.this.m954a(0);
                    } else {
                        TbsReaderPredownload.this.m954a(-1);
                    }
                    TbsReaderPredownload tbsReaderPredownload = TbsReaderPredownload.this;
                    tbsReaderPredownload.f3553j = "";
                    tbsReaderPredownload.m953a(3, 100);
                }
            }
        };
        try {
            if (this.f3548e == null) {
                this.f3548e = new ReaderWizard(this.f3549f);
            }
            if (this.f3550g == null) {
                this.f3550g = this.f3548e.getTbsReader();
            }
            return this.f3550g != null ? this.f3548e.initTbsReader(this.f3550g, context.getApplicationContext()) : a;
        } catch (NullPointerException unused) {
            Log.e("TbsReaderPredownload", "Unexpect null object!");
            return false;
        }
    }

    public void pause() {
        this.f3547d = true;
    }

    public void shutdown() {
        this.f3552i = null;
        this.f3547d = false;
        this.f3546c.clear();
        m951b();
        ReaderWizard readerWizard = this.f3548e;
        if (readerWizard != null) {
            readerWizard.destroy(this.f3550g);
            this.f3550g = null;
        }
        this.f3551h = null;
    }

    public void start(String str) {
        this.f3547d = false;
        m950b(3);
        this.f3546c.add(str);
        m953a(3, 100);
    }

    public void startAll() {
        this.f3547d = false;
        if (!false && !m949c(3)) {
            m953a(3, 100);
        }
    }
}
