package com.tencent.liteav.screencapture;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.display.VirtualDisplay;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Surface;
import android.view.WindowManager;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.rtmp.video.TXScreenCapture;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: TXCScreenCaptureImplSingleton.java */
@TargetApi(21)
/* loaded from: classes3.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    private static final String f1437b = "b";
    private static b c = new b();
    private Handler j;
    private Handler o;
    private HashMap<Surface, VirtualDisplay> d = new HashMap<>();
    private Context e = null;
    private MediaProjectionManager f = null;
    private MediaProjection g = null;
    private HashSet<C0091b> h = new HashSet<>();
    private int i = 1;
    private HashSet<Object> k = new HashSet<>();
    private boolean l = false;
    private WeakReference<com.tencent.liteav.basic.d.a> m = null;
    private HandlerThread n = new HandlerThread("TXCScreenCaptureImplSingleton");
    private int p = 0;
    private HashSet<a> q = new HashSet<>();
    private Runnable r = new Runnable() { // from class: com.tencent.liteav.screencapture.b.1
        @Override // java.lang.Runnable
        public void run() {
            b.this.f();
            synchronized (this) {
                if (b.this.e != null) {
                    int rotation = ((WindowManager) b.this.e.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (rotation == 0 || rotation == 2) {
                        if (b.this.p != 0) {
                            String str = b.f1437b;
                            TXCLog.d(str, "ORIENTATION_PORTRAIT, mDelegateSet size = " + b.this.q.size());
                            Iterator it2 = b.this.q.iterator();
                            while (it2.hasNext()) {
                                a aVar = (a) it2.next();
                                if (aVar != null) {
                                    aVar.a(0);
                                }
                            }
                        }
                        b.this.p = 0;
                        return;
                    }
                    if (b.this.p != 90) {
                        String str2 = b.f1437b;
                        TXCLog.d(str2, "ORIENTATION_LANDSCAPE, mDelegateSet size = " + b.this.q.size());
                        Iterator it3 = b.this.q.iterator();
                        while (it3.hasNext()) {
                            a aVar2 = (a) it3.next();
                            if (aVar2 != null) {
                                aVar2.a(90);
                            }
                        }
                    }
                    b.this.p = 90;
                }
            }
        }
    };

    /* renamed from: a  reason: collision with root package name */
    MediaProjection.Callback f1438a = new MediaProjection.Callback() { // from class: com.tencent.liteav.screencapture.b.2
        @Override // android.media.projection.MediaProjection.Callback
        public void onStop() {
            if (b.this.l) {
                b.this.l = false;
            }
        }
    };
    private BroadcastReceiver s = new BroadcastReceiver() { // from class: com.tencent.liteav.screencapture.b.7
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && intent.getAction().equalsIgnoreCase("TXScreenCapture.OnAssistantActivityResult")) {
                b.this.a(intent.getIntExtra("TXScreenCapture.RequestCode", 0), intent.getIntExtra("TXScreenCapture.ResultCode", 0), (Intent) intent.getParcelableExtra("TXScreenCapture.ResultData"));
            }
        }
    };

    /* compiled from: TXCScreenCaptureImplSingleton.java */
    /* loaded from: classes3.dex */
    public interface a {
        void a(int i);
    }

    private b() {
        this.j = null;
        this.o = null;
        this.j = new Handler(Looper.getMainLooper());
        this.n.start();
        this.o = new Handler(this.n.getLooper());
    }

    public static b a() {
        return c;
    }

    public void a(com.tencent.liteav.basic.d.a aVar) {
        if (aVar == null) {
            this.m = null;
        } else {
            this.m = new WeakReference<>(aVar);
        }
    }

    public void a(Context context) {
        synchronized (this) {
            if (this.e != context) {
                b();
                this.f = null;
                this.e = context;
                if (this.e != null) {
                    if (this.f == null) {
                        this.f = (MediaProjectionManager) this.e.getSystemService("media_projection");
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0051 A[Catch: all -> 0x0049, TryCatch #1 {, blocks: (B:4:0x0002, B:6:0x0007, B:9:0x000d, B:10:0x0024, B:12:0x002a, B:15:0x0040, B:19:0x004c, B:21:0x0051, B:22:0x005b), top: B:27:0x0002, inners: #0 }] */
    @TargetApi(21)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(Surface surface, int i, int i2) {
        boolean z;
        synchronized (this) {
            z = false;
            try {
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!(this.i == 3 || this.i == 4)) {
                C0091b bVar = new C0091b();
                bVar.c = i2;
                bVar.f1449b = i;
                bVar.f1448a = surface;
                this.h.add(bVar);
                z = h();
                if (!z) {
                    com.tencent.liteav.basic.util.b.a(this.m, (int) TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_START_FAILED, "录屏失败");
                }
            }
            MediaProjection mediaProjection = this.g;
            if (this.g != null) {
                this.l = true;
                VirtualDisplay createVirtualDisplay = this.g.createVirtualDisplay("TXCScreenCapture", i, i2, 1, 1, surface, null, null);
                if (createVirtualDisplay != null) {
                    this.i = 3;
                    this.d.put(surface, createVirtualDisplay);
                    z = true;
                }
            }
            if (!z) {
            }
        }
        return z;
    }

    public void a(Surface surface) {
        synchronized (this) {
            Iterator<C0091b> it2 = this.h.iterator();
            while (true) {
                if (it2.hasNext()) {
                    C0091b next = it2.next();
                    if (!(next == null || next.f1448a == null || next.f1449b == 0 || next.c == 0 || next.f1448a != surface)) {
                        this.h.remove(next);
                        break;
                    }
                } else {
                    break;
                }
            }
            if (this.d.containsKey(surface)) {
                this.d.get(surface).release();
                this.d.remove(surface);
                d();
            }
        }
    }

    public void b() {
        synchronized (this) {
            e();
        }
    }

    private void d() {
        this.i = 4;
        this.j.postDelayed(new Runnable() { // from class: com.tencent.liteav.screencapture.b.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (b.this) {
                    if (b.this.d.size() == 0) {
                        b.this.i();
                    }
                }
            }
        }, 1000L);
    }

    private void e() {
        for (VirtualDisplay virtualDisplay : this.d.values()) {
            if (virtualDisplay != null) {
                virtualDisplay.release();
            }
        }
        this.d.clear();
        this.k.clear();
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.o.postDelayed(this.r, 50L);
    }

    private void g() {
        this.o.removeCallbacks(this.r);
    }

    public void a(final a aVar) {
        this.j.post(new Runnable() { // from class: com.tencent.liteav.screencapture.b.4
            @Override // java.lang.Runnable
            public void run() {
                b.this.q.add(aVar);
            }
        });
    }

    public void b(final a aVar) {
        this.j.post(new Runnable() { // from class: com.tencent.liteav.screencapture.b.5
            @Override // java.lang.Runnable
            public void run() {
                b.this.q.remove(aVar);
            }
        });
    }

    @TargetApi(21)
    private boolean h() {
        if (this.i != 1) {
            return true;
        }
        if (this.e == null || this.f == null) {
            return false;
        }
        f();
        this.i = 2;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("TXScreenCapture.OnAssistantActivityResult");
        this.e.registerReceiver(this.s, intentFilter);
        Intent intent = new Intent(this.e, TXScreenCapture.TXScreenCaptureAssistantActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("TXScreenCapture.ScreenCaptureIntent", this.f.createScreenCaptureIntent());
        this.e.startActivity(intent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(21)
    public void i() {
        if (this.k.isEmpty()) {
            this.l = false;
            MediaProjection mediaProjection = this.g;
            if (mediaProjection != null) {
                mediaProjection.stop();
                this.g.unregisterCallback(this.f1438a);
            }
            try {
                if (this.e != null) {
                    this.e.unregisterReceiver(this.s);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.g = null;
            this.i = 1;
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(21)
    public void a(int i, int i2, Intent intent) {
        try {
            synchronized (this) {
                try {
                    if (this.e != null) {
                        this.e.unregisterReceiver(this.s);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (i == 1001 && i2 == -1 && this.i == 2) {
                    this.g = this.f.getMediaProjection(i2, intent);
                    this.g.registerCallback(this.f1438a, this.j);
                    this.l = true;
                    if (this.h.size() == 0) {
                        com.tencent.liteav.basic.util.b.a(this.m, (int) TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_START_FAILED, "录屏失败");
                        this.i = 1;
                        return;
                    }
                    Iterator<C0091b> it2 = this.h.iterator();
                    while (it2.hasNext()) {
                        C0091b next = it2.next();
                        if (!(next == null || next.f1448a == null || next.f1449b == 0 || next.c == 0)) {
                            VirtualDisplay createVirtualDisplay = this.g.createVirtualDisplay("TXCScreenCapture", next.f1449b, next.c, 1, 1, next.f1448a, null, null);
                            if (createVirtualDisplay == null) {
                                com.tencent.liteav.basic.util.b.a(this.m, (int) TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_START_FAILED, "录屏失败");
                                this.i = 1;
                                return;
                            }
                            this.d.put(next.f1448a, createVirtualDisplay);
                        }
                    }
                    this.h.clear();
                    this.i = 3;
                    if (this.m != null) {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.liteav.screencapture.b.6
                            @Override // java.lang.Runnable
                            public void run() {
                                com.tencent.liteav.basic.d.a aVar;
                                if (b.this.m != null && (aVar = (com.tencent.liteav.basic.d.a) b.this.m.get()) != null) {
                                    Bundle bundle = new Bundle();
                                    bundle.putString("EVT_MSG", "录屏启动成功");
                                    aVar.onNotifyEvent(1004, bundle);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                this.i = 1;
                com.tencent.liteav.basic.util.b.a(this.m, (int) TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_START_FAILED, "录屏失败");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            this.i = 1;
            com.tencent.liteav.basic.util.b.a(this.m, (int) TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_START_FAILED, "录屏失败");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TXCScreenCaptureImplSingleton.java */
    /* renamed from: com.tencent.liteav.screencapture.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class C0091b {

        /* renamed from: a  reason: collision with root package name */
        Surface f1448a;

        /* renamed from: b  reason: collision with root package name */
        int f1449b;
        int c;

        private C0091b() {
        }
    }
}
