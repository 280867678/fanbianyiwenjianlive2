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
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final c f732a = new c();

    /* renamed from: b  reason: collision with root package name */
    private ConcurrentHashMap<Integer, WeakReference<e>> f733b = new ConcurrentHashMap<>();
    private PhoneStateListener c = null;
    private Context d;

    public static c a() {
        return f732a;
    }

    private c() {
    }

    public synchronized void a(e eVar) {
        if (eVar != null) {
            this.f733b.put(Integer.valueOf(eVar.hashCode()), new WeakReference<>(eVar));
        }
    }

    public synchronized void b(e eVar) {
        if (eVar != null) {
            if (this.f733b.containsKey(Integer.valueOf(eVar.hashCode()))) {
                this.f733b.remove(Integer.valueOf(eVar.hashCode()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(int i) {
        Iterator<Map.Entry<Integer, WeakReference<e>>> it2 = this.f733b.entrySet().iterator();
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
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.liteav.audio.impl.c.1
                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.c == null) {
                        c.this.c = new PhoneStateListener() { // from class: com.tencent.liteav.audio.impl.c.1.1
                            @Override // android.telephony.PhoneStateListener
                            public void onCallStateChanged(int i, String str) {
                                super.onCallStateChanged(i, str);
                                TXCLog.i("AudioCenter:TXCTelephonyMgr", "onCallStateChanged:" + i);
                                c.this.a(i);
                            }
                        };
                        ((TelephonyManager) c.this.d.getSystemService("phone")).listen(c.this.c, 32);
                    }
                }
            });
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        if (this.c != null && this.d != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.liteav.audio.impl.c.2
                @Override // java.lang.Runnable
                public void run() {
                    if (!(c.this.c == null || c.this.d == null)) {
                        ((TelephonyManager) c.this.d.getApplicationContext().getSystemService("phone")).listen(c.this.c, 0);
                    }
                    c.this.c = null;
                }
            });
        }
    }
}
