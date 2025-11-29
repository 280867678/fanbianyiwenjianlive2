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

/* renamed from: com.tencent.liteav.audio.impl.c */
/* loaded from: classes5.dex */
public class C12358c {

    /* renamed from: a */
    private static final C12358c f42141a = new C12358c();

    /* renamed from: b */
    private ConcurrentHashMap<Integer, WeakReference<AbstractC12363e>> f42142b = new ConcurrentHashMap<>();

    /* renamed from: c */
    private PhoneStateListener f42143c = null;

    /* renamed from: d */
    private Context f42144d;

    /* renamed from: a */
    public static C12358c m30348a() {
        return f42141a;
    }

    private C12358c() {
    }

    /* renamed from: a */
    public synchronized void m30342a(AbstractC12363e eVar) {
        if (eVar != null) {
            this.f42142b.put(Integer.valueOf(eVar.hashCode()), new WeakReference<>(eVar));
        }
    }

    /* renamed from: b */
    public synchronized void m30340b(AbstractC12363e eVar) {
        if (eVar != null) {
            if (this.f42142b.containsKey(Integer.valueOf(eVar.hashCode()))) {
                this.f42142b.remove(Integer.valueOf(eVar.hashCode()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m30347a(int i) {
        Iterator<Map.Entry<Integer, WeakReference<AbstractC12363e>>> it2 = this.f42142b.entrySet().iterator();
        while (it2.hasNext()) {
            AbstractC12363e eVar = it2.next().getValue().get();
            if (eVar != null) {
                eVar.mo30339b(i);
            } else {
                it2.remove();
            }
        }
    }

    /* renamed from: a */
    public void m30346a(Context context) {
        if (this.f42143c == null) {
            this.f42144d = context.getApplicationContext();
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.liteav.audio.impl.c.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C12358c.this.f42143c == null) {
                        C12358c.this.f42143c = new PhoneStateListener() { // from class: com.tencent.liteav.audio.impl.c.1.1
                            @Override // android.telephony.PhoneStateListener
                            public void onCallStateChanged(int i, String str) {
                                super.onCallStateChanged(i, str);
                                TXCLog.m29915i("AudioCenter:TXCTelephonyMgr", "onCallStateChanged:" + i);
                                C12358c.this.m30347a(i);
                            }
                        };
                        ((TelephonyManager) C12358c.this.f42144d.getSystemService("phone")).listen(C12358c.this.f42143c, 32);
                    }
                }
            });
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        if (this.f42143c != null && this.f42144d != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.liteav.audio.impl.c.2
                @Override // java.lang.Runnable
                public void run() {
                    if (!(C12358c.this.f42143c == null || C12358c.this.f42144d == null)) {
                        ((TelephonyManager) C12358c.this.f42144d.getApplicationContext().getSystemService("phone")).listen(C12358c.this.f42143c, 0);
                    }
                    C12358c.this.f42143c = null;
                }
            });
        }
    }
}
