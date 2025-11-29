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
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.rtmp.video.TXScreenCapture;
import com.umeng.socialize.net.dplus.C16398a;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

@TargetApi(21)
/* renamed from: com.tencent.liteav.screencapture.b */
/* loaded from: classes5.dex */
public class C12942b {

    /* renamed from: b */
    private static final String f45232b = "b";

    /* renamed from: c */
    private static C12942b f45233c = new C12942b();

    /* renamed from: j */
    private Handler f45241j;

    /* renamed from: o */
    private Handler f45246o;

    /* renamed from: d */
    private HashMap<Surface, VirtualDisplay> f45235d = new HashMap<>();

    /* renamed from: e */
    private Context f45236e = null;

    /* renamed from: f */
    private MediaProjectionManager f45237f = null;

    /* renamed from: g */
    private MediaProjection f45238g = null;

    /* renamed from: h */
    private HashSet<C12951b> f45239h = new HashSet<>();

    /* renamed from: i */
    private int f45240i = 1;

    /* renamed from: k */
    private HashSet<Object> f45242k = new HashSet<>();

    /* renamed from: l */
    private boolean f45243l = false;

    /* renamed from: m */
    private WeakReference<AbstractC12414a> f45244m = null;

    /* renamed from: n */
    private HandlerThread f45245n = new HandlerThread("TXCScreenCaptureImplSingleton");

    /* renamed from: p */
    private int f45247p = 0;

    /* renamed from: q */
    private HashSet<AbstractC12950a> f45248q = new HashSet<>();

    /* renamed from: r */
    private Runnable f45249r = new Runnable() { // from class: com.tencent.liteav.screencapture.b.1
        @Override // java.lang.Runnable
        public void run() {
            C12942b.this.m27768f();
            synchronized (this) {
                if (C12942b.this.f45236e != null) {
                    int rotation = ((WindowManager) C12942b.this.f45236e.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (rotation == 0 || rotation == 2) {
                        if (C12942b.this.f45247p != 0) {
                            String str = C12942b.f45232b;
                            TXCLog.m29917d(str, "ORIENTATION_PORTRAIT, mDelegateSet size = " + C12942b.this.f45248q.size());
                            Iterator it2 = C12942b.this.f45248q.iterator();
                            while (it2.hasNext()) {
                                AbstractC12950a aVar = (AbstractC12950a) it2.next();
                                if (aVar != null) {
                                    aVar.mo27761a(0);
                                }
                            }
                        }
                        C12942b.this.f45247p = 0;
                        return;
                    }
                    if (C12942b.this.f45247p != 90) {
                        String str2 = C12942b.f45232b;
                        TXCLog.m29917d(str2, "ORIENTATION_LANDSCAPE, mDelegateSet size = " + C12942b.this.f45248q.size());
                        Iterator it3 = C12942b.this.f45248q.iterator();
                        while (it3.hasNext()) {
                            AbstractC12950a aVar2 = (AbstractC12950a) it3.next();
                            if (aVar2 != null) {
                                aVar2.mo27761a(90);
                            }
                        }
                    }
                    C12942b.this.f45247p = 90;
                }
            }
        }
    };

    /* renamed from: a */
    MediaProjection.Callback f45234a = new MediaProjection.Callback() { // from class: com.tencent.liteav.screencapture.b.2
        @Override // android.media.projection.MediaProjection.Callback
        public void onStop() {
            if (C12942b.this.f45243l) {
                C12942b.this.f45243l = false;
            }
        }
    };

    /* renamed from: s */
    private BroadcastReceiver f45250s = new BroadcastReceiver() { // from class: com.tencent.liteav.screencapture.b.7
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && intent.getAction().equalsIgnoreCase("TXScreenCapture.OnAssistantActivityResult")) {
                C12942b.this.m27787a(intent.getIntExtra("TXScreenCapture.RequestCode", 0), intent.getIntExtra("TXScreenCapture.ResultCode", 0), (Intent) intent.getParcelableExtra("TXScreenCapture.ResultData"));
            }
        }
    };

    /* renamed from: com.tencent.liteav.screencapture.b$a */
    /* loaded from: classes5.dex */
    public interface AbstractC12950a {
        /* renamed from: a */
        void mo27761a(int i);
    }

    private C12942b() {
        this.f45241j = null;
        this.f45246o = null;
        this.f45241j = new Handler(Looper.getMainLooper());
        this.f45245n.start();
        this.f45246o = new Handler(this.f45245n.getLooper());
    }

    /* renamed from: a */
    public static C12942b m27788a() {
        return f45233c;
    }

    /* renamed from: a */
    public void m27783a(AbstractC12414a aVar) {
        if (aVar == null) {
            this.f45244m = null;
        } else {
            this.f45244m = new WeakReference<>(aVar);
        }
    }

    /* renamed from: a */
    public void m27786a(Context context) {
        synchronized (this) {
            if (this.f45236e != context) {
                m27777b();
                this.f45237f = null;
                this.f45236e = context;
                if (this.f45236e != null) {
                    if (this.f45237f == null) {
                        this.f45237f = (MediaProjectionManager) this.f45236e.getSystemService("media_projection");
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050 A[Catch: all -> 0x0048, TryCatch #1 {, blocks: (B:4:0x0002, B:6:0x0007, B:9:0x000d, B:10:0x0024, B:12:0x002a, B:15:0x003f, B:19:0x004b, B:21:0x0050, B:22:0x0059), top: B:27:0x0002, inners: #0 }] */
    @android.annotation.TargetApi(21)
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m27784a(android.view.Surface r13, int r14, int r15) {
        /*
            r12 = this;
            monitor-enter(r12)
            r0 = 0
            int r1 = r12.f45240i     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            r2 = 3
            if (r1 == r2) goto L24
            int r1 = r12.f45240i     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            r3 = 4
            if (r1 != r3) goto Ld
            goto L24
        Ld:
            com.tencent.liteav.screencapture.b$b r1 = new com.tencent.liteav.screencapture.b$b     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            r2 = 0
            r1.<init>()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            r1.f45262c = r15     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            r1.f45261b = r14     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            r1.f45260a = r13     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            java.util.HashSet<com.tencent.liteav.screencapture.b$b> r13 = r12.f45239h     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            r13.add(r1)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            boolean r13 = r12.m27764h()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            r0 = r13
            goto L4e
        L24:
            android.media.projection.MediaProjection r1 = r12.f45238g     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            android.media.projection.MediaProjection r1 = r12.f45238g     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            if (r1 == 0) goto L4e
            r1 = 1
            r12.f45243l = r1     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            android.media.projection.MediaProjection r3 = r12.f45238g     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            java.lang.String r4 = "TXCScreenCapture"
            r7 = 1
            r8 = 1
            r10 = 0
            r11 = 0
            r5 = r14
            r6 = r15
            r9 = r13
            android.hardware.display.VirtualDisplay r14 = r3.createVirtualDisplay(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            if (r14 != 0) goto L3f
            goto L4e
        L3f:
            r12.f45240i = r2     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            java.util.HashMap<android.view.Surface, android.hardware.display.VirtualDisplay> r15 = r12.f45235d     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            r15.put(r13, r14)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            r0 = 1
            goto L4e
        L48:
            r13 = move-exception
            goto L5b
        L4a:
            r13 = move-exception
            r13.printStackTrace()     // Catch: java.lang.Throwable -> L48
        L4e:
            if (r0 != 0) goto L59
            java.lang.ref.WeakReference<com.tencent.liteav.basic.d.a> r13 = r12.f45244m     // Catch: java.lang.Throwable -> L48
            r14 = -1308(0xfffffffffffffae4, float:NaN)
            java.lang.String r15 = "录屏失败"
            com.tencent.liteav.basic.util.C12462b.m29887a(r13, r14, r15)     // Catch: java.lang.Throwable -> L48
        L59:
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L48
            return r0
        L5b:
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L48
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.screencapture.C12942b.m27784a(android.view.Surface, int, int):boolean");
    }

    /* renamed from: a */
    public void m27785a(Surface surface) {
        synchronized (this) {
            Iterator<C12951b> it2 = this.f45239h.iterator();
            while (true) {
                if (it2.hasNext()) {
                    C12951b next = it2.next();
                    if (!(next == null || next.f45260a == null || next.f45261b == 0 || next.f45262c == 0 || next.f45260a != surface)) {
                        this.f45239h.remove(next);
                        break;
                    }
                } else {
                    break;
                }
            }
            if (this.f45235d.containsKey(surface)) {
                this.f45235d.get(surface).release();
                this.f45235d.remove(surface);
                m27772d();
            }
        }
    }

    /* renamed from: b */
    public void m27777b() {
        synchronized (this) {
            m27770e();
        }
    }

    /* renamed from: d */
    private void m27772d() {
        this.f45240i = 4;
        this.f45241j.postDelayed(new Runnable() { // from class: com.tencent.liteav.screencapture.b.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (C12942b.this) {
                    if (C12942b.this.f45235d.size() == 0) {
                        C12942b.this.m27762i();
                    }
                }
            }
        }, 1000L);
    }

    /* renamed from: e */
    private void m27770e() {
        for (VirtualDisplay virtualDisplay : this.f45235d.values()) {
            if (virtualDisplay != null) {
                virtualDisplay.release();
            }
        }
        this.f45235d.clear();
        this.f45242k.clear();
        m27762i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m27768f() {
        this.f45246o.postDelayed(this.f45249r, 50L);
    }

    /* renamed from: g */
    private void m27766g() {
        this.f45246o.removeCallbacks(this.f45249r);
    }

    /* renamed from: a */
    public void m27782a(final AbstractC12950a aVar) {
        this.f45241j.post(new Runnable() { // from class: com.tencent.liteav.screencapture.b.4
            @Override // java.lang.Runnable
            public void run() {
                C12942b.this.f45248q.add(aVar);
            }
        });
    }

    /* renamed from: b */
    public void m27776b(final AbstractC12950a aVar) {
        this.f45241j.post(new Runnable() { // from class: com.tencent.liteav.screencapture.b.5
            @Override // java.lang.Runnable
            public void run() {
                C12942b.this.f45248q.remove(aVar);
            }
        });
    }

    @TargetApi(21)
    /* renamed from: h */
    private boolean m27764h() {
        if (this.f45240i != 1) {
            return true;
        }
        if (this.f45236e == null || this.f45237f == null) {
            return false;
        }
        m27768f();
        this.f45240i = 2;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("TXScreenCapture.OnAssistantActivityResult");
        this.f45236e.registerReceiver(this.f45250s, intentFilter);
        Intent intent = new Intent(this.f45236e, TXScreenCapture.TXScreenCaptureAssistantActivity.class);
        intent.addFlags(C16398a.f51297ad);
        intent.putExtra("TXScreenCapture.ScreenCaptureIntent", this.f45237f.createScreenCaptureIntent());
        this.f45236e.startActivity(intent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(21)
    /* renamed from: i */
    public void m27762i() {
        if (this.f45242k.isEmpty()) {
            this.f45243l = false;
            MediaProjection mediaProjection = this.f45238g;
            if (mediaProjection != null) {
                mediaProjection.stop();
                this.f45238g.unregisterCallback(this.f45234a);
            }
            try {
                if (this.f45236e != null) {
                    this.f45236e.unregisterReceiver(this.f45250s);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f45238g = null;
            this.f45240i = 1;
            m27766g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(21)
    /* renamed from: a */
    public void m27787a(int i, int i2, Intent intent) {
        try {
            synchronized (this) {
                try {
                    if (this.f45236e != null) {
                        this.f45236e.unregisterReceiver(this.f45250s);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (i == 1001 && i2 == -1 && this.f45240i == 2) {
                    this.f45238g = this.f45237f.getMediaProjection(i2, intent);
                    this.f45238g.registerCallback(this.f45234a, this.f45241j);
                    this.f45243l = true;
                    if (this.f45239h.size() == 0) {
                        C12462b.m29887a(this.f45244m, (int) TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_START_FAILED, "录屏失败");
                        this.f45240i = 1;
                        return;
                    }
                    Iterator<C12951b> it2 = this.f45239h.iterator();
                    while (it2.hasNext()) {
                        C12951b next = it2.next();
                        if (!(next == null || next.f45260a == null || next.f45261b == 0 || next.f45262c == 0)) {
                            VirtualDisplay createVirtualDisplay = this.f45238g.createVirtualDisplay("TXCScreenCapture", next.f45261b, next.f45262c, 1, 1, next.f45260a, null, null);
                            if (createVirtualDisplay == null) {
                                C12462b.m29887a(this.f45244m, (int) TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_START_FAILED, "录屏失败");
                                this.f45240i = 1;
                                return;
                            }
                            this.f45235d.put(next.f45260a, createVirtualDisplay);
                        }
                    }
                    this.f45239h.clear();
                    this.f45240i = 3;
                    if (this.f45244m != null) {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.liteav.screencapture.b.6
                            @Override // java.lang.Runnable
                            public void run() {
                                AbstractC12414a aVar;
                                if (C12942b.this.f45244m != null && (aVar = (AbstractC12414a) C12942b.this.f45244m.get()) != null) {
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
                this.f45240i = 1;
                C12462b.m29887a(this.f45244m, (int) TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_START_FAILED, "录屏失败");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            this.f45240i = 1;
            C12462b.m29887a(this.f45244m, (int) TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_START_FAILED, "录屏失败");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.liteav.screencapture.b$b */
    /* loaded from: classes5.dex */
    public class C12951b {

        /* renamed from: a */
        Surface f45260a;

        /* renamed from: b */
        int f45261b;

        /* renamed from: c */
        int f45262c;

        private C12951b() {
        }
    }
}
