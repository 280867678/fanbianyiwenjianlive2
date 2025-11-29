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

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f6896b = {"docx", "pptx", "xlsx", "pdf", "epub", "txt"};

    /* renamed from: i  reason: collision with root package name */
    public ReaderPreDownloadCallback f6904i;

    /* renamed from: a  reason: collision with root package name */
    public Handler f6897a = null;

    /* renamed from: c  reason: collision with root package name */
    public LinkedList<String> f6898c = new LinkedList<>();

    /* renamed from: d  reason: collision with root package name */
    public boolean f6899d = false;

    /* renamed from: e  reason: collision with root package name */
    public ReaderWizard f6900e = null;

    /* renamed from: f  reason: collision with root package name */
    public TbsReaderView.ReaderCallback f6901f = null;

    /* renamed from: g  reason: collision with root package name */
    public Object f6902g = null;

    /* renamed from: h  reason: collision with root package name */
    public Context f6903h = null;
    public String j = "";

    /* loaded from: classes2.dex */
    public interface ReaderPreDownloadCallback {
        public static final int NOTIFY_PLUGIN_FAILED = -1;
        public static final int NOTIFY_PLUGIN_SUCCESS = 0;

        void onEvent(String str, int i2, boolean z);
    }

    public TbsReaderPredownload(ReaderPreDownloadCallback readerPreDownloadCallback) {
        this.f6904i = null;
        this.f6904i = readerPreDownloadCallback;
        for (String str : f6896b) {
            this.f6898c.add(str);
        }
        a();
    }

    private void b() {
        b(3);
    }

    public void a() {
        this.f6897a = new Handler(Looper.getMainLooper()) { // from class: com.tencent.smtt.sdk.TbsReaderPredownload.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 3 && !TbsReaderPredownload.this.f6898c.isEmpty()) {
                    TbsReaderPredownload tbsReaderPredownload = TbsReaderPredownload.this;
                    if (!tbsReaderPredownload.f6899d) {
                        String removeFirst = tbsReaderPredownload.f6898c.removeFirst();
                        TbsReaderPredownload tbsReaderPredownload2 = TbsReaderPredownload.this;
                        tbsReaderPredownload2.j = removeFirst;
                        if (!tbsReaderPredownload2.a(removeFirst)) {
                            TbsReaderPredownload.this.a(-1);
                        }
                    }
                }
            }
        };
    }

    public void a(int i2) {
        if (this.f6904i != null) {
            this.f6904i.onEvent(this.j, i2, this.f6898c.isEmpty());
        }
    }

    public void a(int i2, int i3) {
        this.f6897a.sendMessageDelayed(this.f6897a.obtainMessage(i2), i3);
    }

    public boolean a(String str) {
        if (this.f6902g == null || this.f6900e == null || !ReaderWizard.isSupportExt(str)) {
            return false;
        }
        return this.f6900e.checkPlugin(this.f6902g, this.f6903h, str, true);
    }

    public void b(int i2) {
        this.f6897a.removeMessages(i2);
    }

    public boolean c(int i2) {
        return this.f6897a.hasMessages(i2);
    }

    public boolean init(Context context) {
        if (context == null) {
            return false;
        }
        this.f6903h = context.getApplicationContext();
        boolean a2 = TbsReaderView.a(context.getApplicationContext());
        this.f6901f = new TbsReaderView.ReaderCallback() { // from class: com.tencent.smtt.sdk.TbsReaderPredownload.1
            @Override // com.tencent.smtt.sdk.TbsReaderView.ReaderCallback
            public void onCallBackAction(Integer num, Object obj, Object obj2) {
                int intValue;
                if (num.intValue() == 5012 && 5014 != (intValue = ((Integer) obj).intValue())) {
                    if (5013 == intValue || intValue == 0) {
                        TbsReaderPredownload.this.a(0);
                    } else {
                        TbsReaderPredownload.this.a(-1);
                    }
                    TbsReaderPredownload tbsReaderPredownload = TbsReaderPredownload.this;
                    tbsReaderPredownload.j = "";
                    tbsReaderPredownload.a(3, 100);
                }
            }
        };
        try {
            if (this.f6900e == null) {
                this.f6900e = new ReaderWizard(this.f6901f);
            }
            if (this.f6902g == null) {
                this.f6902g = this.f6900e.getTbsReader();
            }
            return this.f6902g != null ? this.f6900e.initTbsReader(this.f6902g, context.getApplicationContext()) : a2;
        } catch (NullPointerException unused) {
            Log.e("TbsReaderPredownload", "Unexpect null object!");
            return false;
        }
    }

    public void pause() {
        this.f6899d = true;
    }

    public void shutdown() {
        this.f6904i = null;
        this.f6899d = false;
        this.f6898c.clear();
        b();
        ReaderWizard readerWizard = this.f6900e;
        if (readerWizard != null) {
            readerWizard.destroy(this.f6902g);
            this.f6902g = null;
        }
        this.f6903h = null;
    }

    public void start(String str) {
        this.f6899d = false;
        b(3);
        this.f6898c.add(str);
        a(3, 100);
    }

    public void startAll() {
        this.f6899d = false;
        if (!false && !c(3)) {
            a(3, 100);
        }
    }
}
