package e.t.a.j.b;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.slzhibo.library.websocket.nvwebsocket.WsStatus;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: WsSender.java */
/* loaded from: classes2.dex */
public class h implements Handler.Callback {

    /* renamed from: b  reason: collision with root package name */
    public HandlerThread f14110b;

    /* renamed from: c  reason: collision with root package name */
    public Handler f14111c;

    /* renamed from: d  reason: collision with root package name */
    public ConcurrentLinkedQueue<String> f14112d;

    /* renamed from: e  reason: collision with root package name */
    public f f14113e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f14114f;

    public h(f fVar) {
        if (fVar != null) {
            this.f14113e = fVar;
            this.f14112d = new ConcurrentLinkedQueue<>();
            return;
        }
        throw new NullPointerException("SocketController can not be null!");
    }

    public final void a(int i2) {
        Handler handler;
        if (!this.f14112d.isEmpty() && (handler = this.f14111c) != null) {
            if (i2 == 0) {
                handler.sendEmptyMessage(0);
            } else {
                handler.sendEmptyMessageDelayed(0, i2);
            }
        }
    }

    public void b() {
        this.f14112d.clear();
        Handler handler = this.f14111c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        try {
            if (this.f14110b == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 18) {
                this.f14110b.quitSafely();
            } else {
                this.f14110b.quit();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            if (this.f14113e.e() == WsStatus.CONNECT_SUCCESS) {
                String poll = this.f14112d.poll();
                if (TextUtils.equals("ping", poll)) {
                    this.f14114f = false;
                }
                this.f14113e.a(poll);
                a(0);
                return true;
            }
            this.f14112d.clear();
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return true;
        }
    }

    public void a() {
        HandlerThread handlerThread = this.f14110b;
        if (handlerThread == null || !handlerThread.isAlive()) {
            this.f14110b = new HandlerThread("Socket-SendThread");
            this.f14110b.setPriority(4);
            this.f14110b.start();
            this.f14111c = new Handler(this.f14110b.getLooper(), this);
        }
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.equals("ping", str)) {
                if (!this.f14114f) {
                    this.f14114f = true;
                } else {
                    return;
                }
            }
            this.f14112d.offer(str);
            a(0);
        }
    }
}
