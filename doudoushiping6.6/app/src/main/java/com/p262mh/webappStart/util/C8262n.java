package com.p262mh.webappStart.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.gen.p172mh.webapps.utils.Logger;

/* renamed from: com.mh.webappStart.util.n */
/* loaded from: classes4.dex */
public class C8262n {

    /* renamed from: f */
    private AbstractC8265a f26513f;

    /* renamed from: g */
    private boolean f26514g;

    /* renamed from: a */
    private final int f26508a = 0;

    /* renamed from: b */
    private final int f26509b = 1;

    /* renamed from: c */
    private final int f26510c = 2;

    /* renamed from: d */
    private long f26511d = 1000;

    /* renamed from: h */
    private final Runnable f26515h = new Runnable() { // from class: com.mh.webappStart.util.n.1
        @Override // java.lang.Runnable
        public void run() {
            C8262n.m43316a(C8262n.this);
            if (C8262n.this.f26513f != null) {
                C8262n.this.f26513f.onTime(C8262n.this.f26512e, C8262n.this.f26511d);
            }
            if (C8262n.this.f26514g) {
                C8262n.this.f26516i.sendEmptyMessage(0);
            }
        }
    };

    /* renamed from: i */
    private final Handler f26516i = new Handler(Looper.getMainLooper()) { // from class: com.mh.webappStart.util.n.2
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                C8262n.this.f26516i.postDelayed(C8262n.this.f26515h, C8262n.this.f26511d);
            } else if (i == 1) {
                C8262n.this.f26516i.removeMessages(0);
            } else if (i == 2) {
                C8262n.this.f26512e = 0;
                C8262n.this.f26516i.removeCallbacks(C8262n.this.f26515h);
                C8262n.this.f26516i.removeMessages(0);
            }
        }
    };

    /* renamed from: e */
    private int f26512e = 0;

    /* renamed from: com.mh.webappStart.util.n$a */
    /* loaded from: classes4.dex */
    public interface AbstractC8265a {
        void onTime(int i, long j);
    }

    /* renamed from: a */
    static /* synthetic */ int m43316a(C8262n nVar) {
        int i = nVar.f26512e;
        nVar.f26512e = i + 1;
        return i;
    }

    public C8262n() {
        this.f26514g = false;
        this.f26514g = false;
    }

    /* renamed from: a */
    public void m43319a() {
        Logger.m51440i("TimeCounter", "startCount: ");
        m43314a(true);
    }

    /* renamed from: a */
    public void m43314a(boolean z) {
        this.f26514g = true;
        if (z) {
            this.f26512e = 0;
        }
        this.f26516i.sendEmptyMessage(0);
    }

    /* renamed from: a */
    public void m43317a(AbstractC8265a aVar) {
        this.f26513f = aVar;
    }

    /* renamed from: b */
    public void m43313b() {
        Logger.m51440i("TimeCounter", "stop");
        this.f26516i.removeCallbacksAndMessages(null);
        this.f26514g = false;
    }

    /* renamed from: a */
    public void m43318a(long j) {
        this.f26511d = j;
    }
}
