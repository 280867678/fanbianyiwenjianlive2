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
    public static final String[] f33364b = {"docx", "pptx", "xlsx", "pdf", "epub", "txt"};

    /* renamed from: i */
    public ReaderPreDownloadCallback f33372i;

    /* renamed from: a */
    public Handler f33365a = null;

    /* renamed from: c */
    public LinkedList<String> f33366c = new LinkedList<>();

    /* renamed from: d */
    public boolean f33367d = false;

    /* renamed from: e */
    public ReaderWizard f33368e = null;

    /* renamed from: f */
    public TbsReaderView.ReaderCallback f33369f = null;

    /* renamed from: g */
    public Object f33370g = null;

    /* renamed from: h */
    public Context f33371h = null;

    /* renamed from: j */
    public String f33373j = "";

    /* loaded from: classes2.dex */
    public interface ReaderPreDownloadCallback {
        public static final int NOTIFY_PLUGIN_FAILED = -1;
        public static final int NOTIFY_PLUGIN_SUCCESS = 0;

        void onEvent(String str, int i, boolean z);
    }

    public TbsReaderPredownload(ReaderPreDownloadCallback readerPreDownloadCallback) {
        this.f33372i = null;
        this.f33372i = readerPreDownloadCallback;
        for (String str : f33364b) {
            this.f33366c.add(str);
        }
        m8116a();
    }

    /* renamed from: b */
    private void m8112b() {
        m8111b(3);
    }

    /* renamed from: a */
    public void m8116a() {
        this.f33365a = new Handler(Looper.getMainLooper()) { // from class: com.tencent.smtt.sdk.TbsReaderPredownload.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 3 && !TbsReaderPredownload.this.f33366c.isEmpty()) {
                    TbsReaderPredownload tbsReaderPredownload = TbsReaderPredownload.this;
                    if (!tbsReaderPredownload.f33367d) {
                        String removeFirst = tbsReaderPredownload.f33366c.removeFirst();
                        TbsReaderPredownload tbsReaderPredownload2 = TbsReaderPredownload.this;
                        tbsReaderPredownload2.f33373j = removeFirst;
                        if (!tbsReaderPredownload2.m8113a(removeFirst)) {
                            TbsReaderPredownload.this.m8115a(-1);
                        }
                    }
                }
            }
        };
    }

    /* renamed from: a */
    public void m8115a(int i) {
        if (this.f33372i != null) {
            this.f33372i.onEvent(this.f33373j, i, this.f33366c.isEmpty());
        }
    }

    /* renamed from: a */
    public void m8114a(int i, int i2) {
        this.f33365a.sendMessageDelayed(this.f33365a.obtainMessage(i), i2);
    }

    /* renamed from: a */
    public boolean m8113a(String str) {
        if (this.f33370g == null || this.f33368e == null || !ReaderWizard.isSupportExt(str)) {
            return false;
        }
        return this.f33368e.checkPlugin(this.f33370g, this.f33371h, str, true);
    }

    /* renamed from: b */
    public void m8111b(int i) {
        this.f33365a.removeMessages(i);
    }

    /* renamed from: c */
    public boolean m8110c(int i) {
        return this.f33365a.hasMessages(i);
    }

    public boolean init(Context context) {
        if (context == null) {
            return false;
        }
        this.f33371h = context.getApplicationContext();
        boolean a = TbsReaderView.m8108a(context.getApplicationContext());
        this.f33369f = new TbsReaderView.ReaderCallback() { // from class: com.tencent.smtt.sdk.TbsReaderPredownload.1
            @Override // com.tencent.smtt.sdk.TbsReaderView.ReaderCallback
            public void onCallBackAction(Integer num, Object obj, Object obj2) {
                int intValue;
                if (num.intValue() == 5012 && 5014 != (intValue = ((Integer) obj).intValue())) {
                    if (5013 == intValue || intValue == 0) {
                        TbsReaderPredownload.this.m8115a(0);
                    } else {
                        TbsReaderPredownload.this.m8115a(-1);
                    }
                    TbsReaderPredownload tbsReaderPredownload = TbsReaderPredownload.this;
                    tbsReaderPredownload.f33373j = "";
                    tbsReaderPredownload.m8114a(3, 100);
                }
            }
        };
        try {
            if (this.f33368e == null) {
                this.f33368e = new ReaderWizard(this.f33369f);
            }
            if (this.f33370g == null) {
                this.f33370g = this.f33368e.getTbsReader();
            }
            return this.f33370g != null ? this.f33368e.initTbsReader(this.f33370g, context.getApplicationContext()) : a;
        } catch (NullPointerException unused) {
            Log.e("TbsReaderPredownload", "Unexpect null object!");
            return false;
        }
    }

    public void pause() {
        this.f33367d = true;
    }

    public void shutdown() {
        this.f33372i = null;
        this.f33367d = false;
        this.f33366c.clear();
        m8112b();
        ReaderWizard readerWizard = this.f33368e;
        if (readerWizard != null) {
            readerWizard.destroy(this.f33370g);
            this.f33370g = null;
        }
        this.f33371h = null;
    }

    public void start(String str) {
        this.f33367d = false;
        m8111b(3);
        this.f33366c.add(str);
        m8114a(3, 100);
    }

    public void startAll() {
        this.f33367d = false;
        if (!false && !m8110c(3)) {
            m8114a(3, 100);
        }
    }
}
