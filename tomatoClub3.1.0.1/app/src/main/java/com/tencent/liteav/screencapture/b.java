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
/* loaded from: classes2.dex */
public class b {
    private static final String b = "b";
    private static b c = new b();
    private Handler j;
    private Handler o;
    private HashMap<Surface, VirtualDisplay> d = new HashMap<>();
    private Context e = null;
    private MediaProjectionManager f = null;
    private MediaProjection g = null;
    private HashSet<i> h = new HashSet<>();
    private int i = 1;
    private HashSet<Object> k = new HashSet<>();
    private boolean l = false;
    private WeakReference<com.tencent.liteav.basic.d.a> m = null;
    private HandlerThread n = new HandlerThread("TXCScreenCaptureImplSingleton");
    private int p = 0;

    /* renamed from: q  reason: collision with root package name */
    private HashSet<a> f253q = new HashSet<>();
    private Runnable r = new RunnableC0139b();
    MediaProjection.Callback a = new c();
    private BroadcastReceiver s = new h();

    /* compiled from: TXCScreenCaptureImplSingleton.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(int i);
    }

    /* compiled from: TXCScreenCaptureImplSingleton.java */
    /* renamed from: com.tencent.liteav.screencapture.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class RunnableC0139b implements Runnable {
        RunnableC0139b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f();
            synchronized (this) {
                if (b.this.e != null) {
                    int rotation = ((WindowManager) b.this.e.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (rotation == 0 || rotation == 2) {
                        if (b.this.p != 0) {
                            String str = b.b;
                            TXCLog.d(str, "ORIENTATION_PORTRAIT, mDelegateSet size = " + b.this.f253q.size());
                            Iterator it2 = b.this.f253q.iterator();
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
                        String str2 = b.b;
                        TXCLog.d(str2, "ORIENTATION_LANDSCAPE, mDelegateSet size = " + b.this.f253q.size());
                        Iterator it3 = b.this.f253q.iterator();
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
    }

    /* compiled from: TXCScreenCaptureImplSingleton.java */
    /* loaded from: classes2.dex */
    class c extends MediaProjection.Callback {
        c() {
        }

        @Override // android.media.projection.MediaProjection.Callback
        public void onStop() {
            if (b.this.l) {
                b.this.l = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TXCScreenCaptureImplSingleton.java */
    /* loaded from: classes2.dex */
    public class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (b.this) {
                if (b.this.d.size() == 0) {
                    b.this.i();
                }
            }
        }
    }

    /* compiled from: TXCScreenCaptureImplSingleton.java */
    /* loaded from: classes2.dex */
    class e implements Runnable {
        final /* synthetic */ a a;

        e(a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f253q.add(this.a);
        }
    }

    /* compiled from: TXCScreenCaptureImplSingleton.java */
    /* loaded from: classes2.dex */
    class f implements Runnable {
        final /* synthetic */ a a;

        f(a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f253q.remove(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TXCScreenCaptureImplSingleton.java */
    /* loaded from: classes2.dex */
    public class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.tencent.liteav.basic.d.a aVar;
            if (b.this.m != null && (aVar = (com.tencent.liteav.basic.d.a) b.this.m.get()) != null) {
                Bundle bundle = new Bundle();
                bundle.putString("EVT_MSG", "录屏启动成功");
                aVar.onNotifyEvent(1004, bundle);
            }
        }
    }

    /* compiled from: TXCScreenCaptureImplSingleton.java */
    /* loaded from: classes2.dex */
    class h extends BroadcastReceiver {
        h() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && intent.getAction().equalsIgnoreCase("TXScreenCapture.OnAssistantActivityResult")) {
                b.this.a(intent.getIntExtra("TXScreenCapture.RequestCode", 0), intent.getIntExtra("TXScreenCapture.ResultCode", 0), (Intent) intent.getParcelableExtra("TXScreenCapture.ResultData"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TXCScreenCaptureImplSingleton.java */
    /* loaded from: classes2.dex */
    public class i {
        Surface a;
        int b;
        int c;

        private i(b bVar) {
        }

        /* synthetic */ i(b bVar, RunnableC0139b bVar2) {
            this(bVar);
        }
    }

    private b() {
        this.j = null;
        this.o = null;
        this.j = new Handler(Looper.getMainLooper());
        this.n.start();
        this.o = new Handler(this.n.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(21)
    public void i() {
        if (this.k.isEmpty()) {
            this.l = false;
            MediaProjection mediaProjection = this.g;
            if (mediaProjection != null) {
                mediaProjection.stop();
                this.g.unregisterCallback(this.a);
            }
            try {
                if (this.e != null) {
                    this.e.unregisterReceiver(this.s);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.g = null;
            this.i = 1;
            g();
        }
    }

    private void d() {
        this.i = 4;
        this.j.postDelayed(new d(), 1000L);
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

    public void b() {
        synchronized (this) {
            e();
        }
    }

    public static b a() {
        return c;
    }

    public void b(a aVar) {
        this.j.post(new f(aVar));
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

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050 A[Catch: all -> 0x0048, TryCatch #1 {, blocks: (B:4:0x0002, B:6:0x0007, B:9:0x000d, B:10:0x0024, B:12:0x002a, B:15:0x003f, B:19:0x004b, B:21:0x0050, B:22:0x0059), top: B:27:0x0002, inners: #0 }] */
    @TargetApi(21)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(Surface surface, int i2, int i3) {
        boolean z;
        synchronized (this) {
            z = false;
            try {
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (!(this.i == 3 || this.i == 4)) {
                i iVar = new i(this, null);
                iVar.c = i3;
                iVar.b = i2;
                iVar.a = surface;
                this.h.add(iVar);
                z = h();
                if (!z) {
                    com.tencent.liteav.basic.util.b.a(this.m, (int) TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_START_FAILED, "录屏失败");
                }
            }
            MediaProjection mediaProjection = this.g;
            if (this.g != null) {
                this.l = true;
                VirtualDisplay createVirtualDisplay = this.g.createVirtualDisplay("TXCScreenCapture", i2, i3, 1, 1, surface, null, null);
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
            Iterator<i> it2 = this.h.iterator();
            while (true) {
                if (it2.hasNext()) {
                    i next = it2.next();
                    if (!(next == null || next.a == null || next.b == 0 || next.c == 0 || next.a != surface)) {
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

    public void a(a aVar) {
        this.j.post(new e(aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(21)
    public void a(int i2, int i3, Intent intent) {
        try {
            synchronized (this) {
                try {
                    if (this.e != null) {
                        this.e.unregisterReceiver(this.s);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                if (i2 == 1001 && i3 == -1 && this.i == 2) {
                    this.g = this.f.getMediaProjection(i3, intent);
                    this.g.registerCallback(this.a, this.j);
                    this.l = true;
                    if (this.h.size() == 0) {
                        com.tencent.liteav.basic.util.b.a(this.m, (int) TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_START_FAILED, "录屏失败");
                        this.i = 1;
                        return;
                    }
                    Iterator<i> it2 = this.h.iterator();
                    while (it2.hasNext()) {
                        i next = it2.next();
                        if (!(next == null || next.a == null || next.b == 0 || next.c == 0)) {
                            VirtualDisplay createVirtualDisplay = this.g.createVirtualDisplay("TXCScreenCapture", next.b, next.c, 1, 1, next.a, null, null);
                            if (createVirtualDisplay == null) {
                                com.tencent.liteav.basic.util.b.a(this.m, (int) TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_START_FAILED, "录屏失败");
                                this.i = 1;
                                return;
                            }
                            this.d.put(next.a, createVirtualDisplay);
                        }
                    }
                    this.h.clear();
                    this.i = 3;
                    if (this.m != null) {
                        new Handler(Looper.getMainLooper()).post(new g());
                        return;
                    }
                    return;
                }
                this.i = 1;
                com.tencent.liteav.basic.util.b.a(this.m, (int) TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_START_FAILED, "录屏失败");
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            this.i = 1;
            com.tencent.liteav.basic.util.b.a(this.m, (int) TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_START_FAILED, "录屏失败");
        }
    }
}
