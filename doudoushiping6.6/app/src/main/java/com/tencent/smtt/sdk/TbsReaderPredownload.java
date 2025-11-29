package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.tencent.smtt.sdk.TbsReaderView;
import com.umeng.socialize.p418c.C16310c;
import java.util.LinkedList;

/* loaded from: classes5.dex */
public class TbsReaderPredownload {
    public static final int READER_SO_SUCCESS = 2;
    public static final int READER_WAIT_IN_QUEUE = 3;

    /* renamed from: b */
    static final String[] f46001b = {"docx", "pptx", "xlsx", "pdf", "epub", C16310c.f50906t};

    /* renamed from: i */
    ReaderPreDownloadCallback f46009i;

    /* renamed from: a */
    Handler f46002a = null;

    /* renamed from: c */
    LinkedList<String> f46003c = new LinkedList<>();

    /* renamed from: d */
    boolean f46004d = false;

    /* renamed from: e */
    ReaderWizard f46005e = null;

    /* renamed from: f */
    TbsReaderView.ReaderCallback f46006f = null;

    /* renamed from: g */
    Object f46007g = null;

    /* renamed from: h */
    Context f46008h = null;

    /* renamed from: j */
    String f46010j = "";

    /* loaded from: classes5.dex */
    public interface ReaderPreDownloadCallback {
        public static final int NOTIFY_PLUGIN_FAILED = -1;
        public static final int NOTIFY_PLUGIN_SUCCESS = 0;

        void onEvent(String str, int i, boolean z);
    }

    public TbsReaderPredownload(ReaderPreDownloadCallback readerPreDownloadCallback) {
        this.f46009i = null;
        this.f46009i = readerPreDownloadCallback;
        for (String str : f46001b) {
            this.f46003c.add(str);
        }
        m27156a();
    }

    /* renamed from: b */
    private void m27152b() {
        m27151b(3);
    }

    /* renamed from: a */
    void m27156a() {
        this.f46002a = new Handler(Looper.getMainLooper()) { // from class: com.tencent.smtt.sdk.TbsReaderPredownload.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 3 && !TbsReaderPredownload.this.f46003c.isEmpty() && !TbsReaderPredownload.this.f46004d) {
                    String removeFirst = TbsReaderPredownload.this.f46003c.removeFirst();
                    TbsReaderPredownload tbsReaderPredownload = TbsReaderPredownload.this;
                    tbsReaderPredownload.f46010j = removeFirst;
                    if (!tbsReaderPredownload.m27153a(removeFirst)) {
                        TbsReaderPredownload.this.m27155a(-1);
                    }
                }
            }
        };
    }

    /* renamed from: a */
    void m27155a(int i) {
        if (this.f46009i != null) {
            this.f46009i.onEvent(this.f46010j, i, this.f46003c.isEmpty());
        }
    }

    /* renamed from: a */
    void m27154a(int i, int i2) {
        this.f46002a.sendMessageDelayed(this.f46002a.obtainMessage(i), i2);
    }

    /* renamed from: a */
    boolean m27153a(String str) {
        if (this.f46007g == null || this.f46005e == null || !ReaderWizard.isSupportExt(str)) {
            return false;
        }
        return this.f46005e.checkPlugin(this.f46007g, this.f46008h, str, true);
    }

    /* renamed from: b */
    void m27151b(int i) {
        this.f46002a.removeMessages(i);
    }

    /* renamed from: c */
    boolean m27150c(int i) {
        return this.f46002a.hasMessages(i);
    }

    public boolean init(Context context) {
        if (context == null) {
            return false;
        }
        this.f46008h = context.getApplicationContext();
        boolean a = TbsReaderView.m27148a(context.getApplicationContext());
        this.f46006f = new TbsReaderView.ReaderCallback() { // from class: com.tencent.smtt.sdk.TbsReaderPredownload.1
            @Override // com.tencent.smtt.sdk.TbsReaderView.ReaderCallback
            public void onCallBackAction(Integer num, Object obj, Object obj2) {
                int intValue;
                if (num.intValue() == 5012 && 5014 != (intValue = ((Integer) obj).intValue())) {
                    if (5013 == intValue || intValue == 0) {
                        TbsReaderPredownload.this.m27155a(0);
                    } else {
                        TbsReaderPredownload.this.m27155a(-1);
                    }
                    TbsReaderPredownload tbsReaderPredownload = TbsReaderPredownload.this;
                    tbsReaderPredownload.f46010j = "";
                    tbsReaderPredownload.m27154a(3, 100);
                }
            }
        };
        try {
            if (this.f46005e == null) {
                this.f46005e = new ReaderWizard(this.f46006f);
            }
            if (this.f46007g == null) {
                this.f46007g = this.f46005e.getTbsReader();
            }
            return this.f46007g != null ? this.f46005e.initTbsReader(this.f46007g, context.getApplicationContext()) : a;
        } catch (NullPointerException unused) {
            Log.e("TbsReaderPredownload", "Unexpect null object!");
            return false;
        }
    }

    public void pause() {
        this.f46004d = true;
    }

    public void shutdown() {
        this.f46009i = null;
        this.f46004d = false;
        this.f46003c.clear();
        m27152b();
        ReaderWizard readerWizard = this.f46005e;
        if (readerWizard != null) {
            readerWizard.destroy(this.f46007g);
            this.f46007g = null;
        }
        this.f46008h = null;
    }

    public void start(String str) {
        this.f46004d = false;
        m27151b(3);
        this.f46003c.add(str);
        m27154a(3, 100);
    }

    public void startAll() {
        this.f46004d = false;
        if (!false && !m27150c(3)) {
            m27154a(3, 100);
        }
    }
}
