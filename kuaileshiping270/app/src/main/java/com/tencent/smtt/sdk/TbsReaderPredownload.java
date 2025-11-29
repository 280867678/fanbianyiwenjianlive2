package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.smtt.sdk.TbsReaderView;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class TbsReaderPredownload {
    public static final int READER_SO_SUCCESS = 2;
    public static final int READER_WAIT_IN_QUEUE = 3;

    /* renamed from: b */
    public static final String[] f1513b = {"docx", "pptx", "xlsx", "pdf", "epub", "txt"};

    /* renamed from: i */
    public ReaderPreDownloadCallback f1521i;

    /* renamed from: a */
    public Handler f1514a = null;

    /* renamed from: c */
    public LinkedList<String> f1515c = new LinkedList<>();

    /* renamed from: d */
    public boolean f1516d = false;

    /* renamed from: e */
    public ReaderWizard f1517e = null;

    /* renamed from: f */
    public TbsReaderView.ReaderCallback f1518f = null;

    /* renamed from: g */
    public Object f1519g = null;

    /* renamed from: h */
    public Context f1520h = null;

    /* renamed from: j */
    public String f1522j = "";

    /* loaded from: classes4.dex */
    public interface ReaderPreDownloadCallback {
        public static final int NOTIFY_PLUGIN_FAILED = -1;
        public static final int NOTIFY_PLUGIN_SUCCESS = 0;

        void onEvent(String str, int i, boolean z);
    }

    public TbsReaderPredownload(ReaderPreDownloadCallback readerPreDownloadCallback) {
        this.f1521i = null;
        this.f1521i = readerPreDownloadCallback;
        for (String str : f1513b) {
            this.f1515c.add(str);
        }
        m807a();
    }

    /* renamed from: b */
    private void m803b() {
        m802b(3);
    }

    /* renamed from: a */
    public void m807a() {
        this.f1514a = new Handler(Looper.getMainLooper()) { // from class: com.tencent.smtt.sdk.TbsReaderPredownload.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 3 && !TbsReaderPredownload.this.f1515c.isEmpty()) {
                    TbsReaderPredownload tbsReaderPredownload = TbsReaderPredownload.this;
                    if (!tbsReaderPredownload.f1516d) {
                        String removeFirst = tbsReaderPredownload.f1515c.removeFirst();
                        TbsReaderPredownload tbsReaderPredownload2 = TbsReaderPredownload.this;
                        tbsReaderPredownload2.f1522j = removeFirst;
                        if (!tbsReaderPredownload2.m804a(removeFirst)) {
                            TbsReaderPredownload.this.m806a(-1);
                        }
                    }
                }
            }
        };
    }

    /* renamed from: a */
    public void m806a(int i) {
        if (this.f1521i != null) {
            this.f1521i.onEvent(this.f1522j, i, this.f1515c.isEmpty());
        }
    }

    /* renamed from: a */
    public void m805a(int i, int i2) {
        this.f1514a.sendMessageDelayed(this.f1514a.obtainMessage(i), i2);
    }

    /* renamed from: a */
    public boolean m804a(String str) {
        if (this.f1519g == null || this.f1517e == null || !ReaderWizard.isSupportExt(str)) {
            return false;
        }
        return this.f1517e.checkPlugin(this.f1519g, this.f1520h, str, true);
    }

    /* renamed from: b */
    public void m802b(int i) {
        this.f1514a.removeMessages(i);
    }

    /* renamed from: c */
    public boolean m801c(int i) {
        return this.f1514a.hasMessages(i);
    }

    public boolean init(Context context) {
        if (context == null) {
            return false;
        }
        this.f1520h = context.getApplicationContext();
        boolean a = TbsReaderView.m799a(context.getApplicationContext());
        TbsReaderView.ReaderCallback readerCallback = new TbsReaderView.ReaderCallback() { // from class: com.tencent.smtt.sdk.TbsReaderPredownload.1
            @Override // com.tencent.smtt.sdk.TbsReaderView.ReaderCallback
            public void onCallBackAction(Integer num, Object obj, Object obj2) {
                int intValue;
                if (num.intValue() == 5012 && 5014 != (intValue = ((Integer) obj).intValue())) {
                    if (5013 == intValue || intValue == 0) {
                        TbsReaderPredownload.this.m806a(0);
                    } else {
                        TbsReaderPredownload.this.m806a(-1);
                    }
                    TbsReaderPredownload tbsReaderPredownload = TbsReaderPredownload.this;
                    tbsReaderPredownload.f1522j = "";
                    tbsReaderPredownload.m805a(3, 100);
                }
            }
        };
        this.f1518f = readerCallback;
        try {
            if (this.f1517e == null) {
                this.f1517e = new ReaderWizard(readerCallback);
            }
            if (this.f1519g == null) {
                this.f1519g = this.f1517e.getTbsReader();
            }
            return this.f1519g != null ? this.f1517e.initTbsReader(this.f1519g, context.getApplicationContext()) : a;
        } catch (NullPointerException unused) {
            return false;
        }
    }

    public void pause() {
        this.f1516d = true;
    }

    public void shutdown() {
        this.f1521i = null;
        this.f1516d = false;
        this.f1515c.clear();
        m803b();
        ReaderWizard readerWizard = this.f1517e;
        if (readerWizard != null) {
            readerWizard.destroy(this.f1519g);
            this.f1519g = null;
        }
        this.f1520h = null;
    }

    public void start(String str) {
        this.f1516d = false;
        m802b(3);
        this.f1515c.add(str);
        m805a(3, 100);
    }

    public void startAll() {
        this.f1516d = false;
        if (!false && !m801c(3)) {
            m805a(3, 100);
        }
    }
}
