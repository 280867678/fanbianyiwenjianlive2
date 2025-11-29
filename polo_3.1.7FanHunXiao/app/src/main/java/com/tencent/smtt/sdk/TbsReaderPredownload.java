package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.tencent.smtt.sdk.TbsReaderView;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class TbsReaderPredownload {
    public static final int READER_SO_SUCCESS = 2;
    public static final int READER_WAIT_IN_QUEUE = 3;

    /* renamed from: b */
    public static final String[] f10949b = {"docx", "pptx", "xlsx", "pdf", "epub", "txt"};

    /* renamed from: i */
    public ReaderPreDownloadCallback f10957i;

    /* renamed from: a */
    public Handler f10950a = null;

    /* renamed from: c */
    public LinkedList<String> f10951c = new LinkedList<>();

    /* renamed from: d */
    public boolean f10952d = false;

    /* renamed from: e */
    public ReaderWizard f10953e = null;

    /* renamed from: f */
    public TbsReaderView.ReaderCallback f10954f = null;

    /* renamed from: g */
    public Object f10955g = null;

    /* renamed from: h */
    public Context f10956h = null;

    /* renamed from: j */
    public String f10958j = "";

    /* loaded from: classes2.dex */
    public interface ReaderPreDownloadCallback {
        public static final int NOTIFY_PLUGIN_FAILED = -1;
        public static final int NOTIFY_PLUGIN_SUCCESS = 0;

        void onEvent(String str, int i, boolean z);
    }

    public TbsReaderPredownload(ReaderPreDownloadCallback readerPreDownloadCallback) {
        this.f10957i = null;
        this.f10957i = readerPreDownloadCallback;
        for (String str : f10949b) {
            this.f10951c.add(str);
        }
        m11895a();
    }

    /* renamed from: b */
    private void m11891b() {
        m11890b(3);
    }

    /* renamed from: a */
    public void m11895a() {
        this.f10950a = new Handler(Looper.getMainLooper()) { // from class: com.tencent.smtt.sdk.TbsReaderPredownload.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 3 && !TbsReaderPredownload.this.f10951c.isEmpty()) {
                    TbsReaderPredownload tbsReaderPredownload = TbsReaderPredownload.this;
                    if (!tbsReaderPredownload.f10952d) {
                        String removeFirst = tbsReaderPredownload.f10951c.removeFirst();
                        TbsReaderPredownload tbsReaderPredownload2 = TbsReaderPredownload.this;
                        tbsReaderPredownload2.f10958j = removeFirst;
                        if (!tbsReaderPredownload2.m11892a(removeFirst)) {
                            TbsReaderPredownload.this.m11894a(-1);
                        }
                    }
                }
            }
        };
    }

    /* renamed from: a */
    public void m11894a(int i) {
        if (this.f10957i != null) {
            this.f10957i.onEvent(this.f10958j, i, this.f10951c.isEmpty());
        }
    }

    /* renamed from: a */
    public void m11893a(int i, int i2) {
        this.f10950a.sendMessageDelayed(this.f10950a.obtainMessage(i), i2);
    }

    /* renamed from: a */
    public boolean m11892a(String str) {
        if (this.f10955g == null || this.f10953e == null || !ReaderWizard.isSupportExt(str)) {
            return false;
        }
        return this.f10953e.checkPlugin(this.f10955g, this.f10956h, str, true);
    }

    /* renamed from: b */
    public void m11890b(int i) {
        this.f10950a.removeMessages(i);
    }

    /* renamed from: c */
    public boolean m11889c(int i) {
        return this.f10950a.hasMessages(i);
    }

    public boolean init(Context context) {
        if (context == null) {
            return false;
        }
        this.f10956h = context.getApplicationContext();
        boolean a = TbsReaderView.m11887a(context.getApplicationContext());
        this.f10954f = new TbsReaderView.ReaderCallback() { // from class: com.tencent.smtt.sdk.TbsReaderPredownload.1
            @Override // com.tencent.smtt.sdk.TbsReaderView.ReaderCallback
            public void onCallBackAction(Integer num, Object obj, Object obj2) {
                int intValue;
                if (num.intValue() == 5012 && 5014 != (intValue = ((Integer) obj).intValue())) {
                    if (5013 == intValue || intValue == 0) {
                        TbsReaderPredownload.this.m11894a(0);
                    } else {
                        TbsReaderPredownload.this.m11894a(-1);
                    }
                    TbsReaderPredownload tbsReaderPredownload = TbsReaderPredownload.this;
                    tbsReaderPredownload.f10958j = "";
                    tbsReaderPredownload.m11893a(3, 100);
                }
            }
        };
        try {
            if (this.f10953e == null) {
                this.f10953e = new ReaderWizard(this.f10954f);
            }
            if (this.f10955g == null) {
                this.f10955g = this.f10953e.getTbsReader();
            }
            return this.f10955g != null ? this.f10953e.initTbsReader(this.f10955g, context.getApplicationContext()) : a;
        } catch (NullPointerException unused) {
            Log.e("TbsReaderPredownload", "Unexpect null object!");
            return false;
        }
    }

    public void pause() {
        this.f10952d = true;
    }

    public void shutdown() {
        this.f10957i = null;
        this.f10952d = false;
        this.f10951c.clear();
        m11891b();
        ReaderWizard readerWizard = this.f10953e;
        if (readerWizard != null) {
            readerWizard.destroy(this.f10955g);
            this.f10955g = null;
        }
        this.f10956h = null;
    }

    public void start(String str) {
        this.f10952d = false;
        m11890b(3);
        this.f10951c.add(str);
        m11893a(3, 100);
    }

    public void startAll() {
        this.f10952d = false;
        if (!false && !m11889c(3)) {
            m11893a(3, 100);
        }
    }
}
