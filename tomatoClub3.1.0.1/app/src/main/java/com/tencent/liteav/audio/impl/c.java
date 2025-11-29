package com.tencent.liteav.audio.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.tencent.liteav.basic.log.TXCLog;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: TXCTelephonyMgr.java */
/* loaded from: classes2.dex */
public class c {
    private static final c a = new c();
    private ConcurrentHashMap<Integer, WeakReference<e>> b = new ConcurrentHashMap<>();
    private PhoneStateListener c = null;
    private Context d;

    /* compiled from: TXCTelephonyMgr.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {

        /* compiled from: TXCTelephonyMgr.java */
        /* renamed from: com.tencent.liteav.audio.impl.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class C0106a extends PhoneStateListener {
            C0106a() {
            }

            @Override // android.telephony.PhoneStateListener
            public void onCallStateChanged(int i, String str) {
                super.onCallStateChanged(i, str);
                TXCLog.i("AudioCenter:TXCTelephonyMgr", "onCallStateChanged:" + i);
                c.this.a(i);
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.c == null) {
                c.this.c = new C0106a();
                ((TelephonyManager) c.this.d.getSystemService("phone")).listen(c.this.c, 32);
            }
        }
    }

    /* compiled from: TXCTelephonyMgr.java */
    /* loaded from: classes2.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!(c.this.c == null || c.this.d == null)) {
                ((TelephonyManager) c.this.d.getApplicationContext().getSystemService("phone")).listen(c.this.c, 0);
            }
            c.this.c = null;
        }
    }

    private c() {
    }

    protected void finalize() throws Throwable {
        super.finalize();
        if (this.c != null && this.d != null) {
            new Handler(Looper.getMainLooper()).post(new b());
        }
    }

    public synchronized void b(e eVar) {
        if (eVar != null) {
            if (this.b.containsKey(Integer.valueOf(eVar.hashCode()))) {
                this.b.remove(Integer.valueOf(eVar.hashCode()));
            }
        }
    }

    public static c a() {
        return a;
    }

    public synchronized void a(e eVar) {
        if (eVar != null) {
            this.b.put(Integer.valueOf(eVar.hashCode()), new WeakReference<>(eVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(int i) {
        Iterator<Map.Entry<Integer, WeakReference<e>>> it2 = this.b.entrySet().iterator();
        while (it2.hasNext()) {
            e eVar = it2.next().getValue().get();
            if (eVar != null) {
                eVar.b(i);
            } else {
                it2.remove();
            }
        }
    }

    public void a(Context context) {
        if (this.c == null) {
            this.d = context.getApplicationContext();
            new Handler(Looper.getMainLooper()).post(new a());
        }
    }
}
