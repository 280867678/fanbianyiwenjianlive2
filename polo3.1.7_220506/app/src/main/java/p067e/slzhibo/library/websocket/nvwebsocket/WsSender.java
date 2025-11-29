package p067e.slzhibo.library.websocket.nvwebsocket;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.slzhibo.library.websocket.nvwebsocket.WsStatus;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: e.t.a.j.b.h */
/* loaded from: classes2.dex */
public class WsSender implements Handler.Callback {

    /* renamed from: b */
    public HandlerThread f20371b;

    /* renamed from: c */
    public Handler f20372c;

    /* renamed from: d */
    public ConcurrentLinkedQueue<String> f20373d;

    /* renamed from: e */
    public WsManager f20374e;

    /* renamed from: f */
    public boolean f20375f;

    public WsSender(WsManager fVar) {
        if (fVar != null) {
            this.f20374e = fVar;
            this.f20373d = new ConcurrentLinkedQueue<>();
            return;
        }
        throw new NullPointerException("SocketController can not be null!");
    }

    /* renamed from: a */
    public final void m988a(int i) {
        Handler handler;
        if (!this.f20373d.isEmpty() && (handler = this.f20372c) != null) {
            if (i == 0) {
                handler.sendEmptyMessage(0);
            } else {
                handler.sendEmptyMessageDelayed(0, i);
            }
        }
    }

    /* renamed from: b */
    public void m986b() {
        this.f20373d.clear();
        Handler handler = this.f20372c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        try {
            if (this.f20371b == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 18) {
                this.f20371b.quitSafely();
            } else {
                this.f20371b.quit();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            if (this.f20374e.m1027e() == WsStatus.CONNECT_SUCCESS) {
                String poll = this.f20373d.poll();
                if (TextUtils.equals("ping", poll)) {
                    this.f20375f = false;
                }
                this.f20374e.m1041a(poll);
                m988a(0);
                return true;
            }
            this.f20373d.clear();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    /* renamed from: a */
    public void m989a() {
        HandlerThread handlerThread = this.f20371b;
        if (handlerThread == null || !handlerThread.isAlive()) {
            this.f20371b = new HandlerThread("Socket-SendThread");
            this.f20371b.setPriority(4);
            this.f20371b.start();
            this.f20372c = new Handler(this.f20371b.getLooper(), this);
        }
    }

    /* renamed from: a */
    public void m987a(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.equals("ping", str)) {
                if (!this.f20375f) {
                    this.f20375f = true;
                } else {
                    return;
                }
            }
            this.f20373d.offer(str);
            m988a(0);
        }
    }
}
