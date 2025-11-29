package com.limit.cache.p346h;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import com.limit.cache.bean.AdMsgEvent;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p343f.C5584d;
import com.limit.cache.p348ui.widget.MarqueeView;
import com.limit.shortvideo.p352dc.MarqueeData;
import com.limit.shortvideo.p352dc.MarqueeDataItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import org.greenrobot.eventbus.C8162c;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.h.v */
/* loaded from: classes.dex */
public final class C5683v {

    /* renamed from: a */
    public static final C5683v f23550a = new C5683v();

    /* renamed from: b */
    private static C5685b f23551b;

    /* renamed from: c */
    private static ArrayList<MarqueeDataItem> f23552c;
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: d */
    private static MarqueeView f23553d;

    /* renamed from: e */
    private static Timer f23554e;

    /* renamed from: f */
    private static HandlerC5684a f23555f;

    /* renamed from: g */
    private static boolean f23556g;

    /* renamed from: com.limit.cache.h.v$a */
    /* loaded from: classes.dex */
    public static final class HandlerC5684a extends Handler {
        public HandlerC5684a() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C7603l.m1980e(message, "msg");
            super.handleMessage(message);
            if (message.what == 0) {
                Object obj = message.obj;
                Objects.requireNonNull(obj, "null cannot be cast to non-null type com.limit.shortvideo.dc.MarqueeDataItem");
                MarqueeDataItem marqueeDataItem = (MarqueeDataItem) obj;
                C5683v.f23550a.m7616h(C5683v.f23553d, marqueeDataItem.getId(), marqueeDataItem.getMsg(), marqueeDataItem.getUrl());
                if (!C5683v.f23556g) {
                    return;
                }
                C8162c.m177c().m168l(new AdMsgEvent(marqueeDataItem.getId(), marqueeDataItem.getMsg(), marqueeDataItem.getUrl()));
            }
        }
    }

    /* renamed from: com.limit.cache.h.v$b */
    /* loaded from: classes.dex */
    public static final class C5685b extends TimerTask {

        /* renamed from: a */
        private int f23557a;

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            MarqueeDataItem marqueeDataItem;
            int i = this.f23557a;
            ArrayList arrayList = C5683v.f23552c;
            if (i >= (arrayList == null ? 0 : arrayList.size())) {
                cancel();
                return;
            }
            Message message = new Message();
            message.what = 0;
            ArrayList arrayList2 = C5683v.f23552c;
            String str = null;
            message.obj = arrayList2 == null ? null : (MarqueeDataItem) arrayList2.get(this.f23557a);
            HandlerC5684a handlerC5684a = C5683v.f23555f;
            if (handlerC5684a != null) {
                handlerC5684a.sendMessage(message);
            }
            ArrayList arrayList3 = C5683v.f23552c;
            if (arrayList3 != null && (marqueeDataItem = (MarqueeDataItem) arrayList3.get(this.f23557a)) != null) {
                str = marqueeDataItem.getMsg();
            }
            Log.e("视频弹幕", C7603l.m1974k("跑马灯:", str));
            this.f23557a++;
        }
    }

    private C5683v() {
    }

    /* renamed from: f */
    public static final void m7618f(MarqueeView marqueeView, boolean z) {
        MarqueeData m8248n;
        List<MarqueeDataItem> list;
        ArrayList<MarqueeDataItem> arrayList;
        MarqueeData m8248n2;
        C7603l.m1980e(marqueeView, "marqueeTextView");
        f23556g = z;
        f23552c = new ArrayList<>();
        if (!z ? (m8248n = C5479l.m8248n()) != null && (list = m8248n.getShort()) != null && (arrayList = f23552c) != null : (m8248n2 = C5479l.m8248n()) != null && (list = m8248n2.getLong()) != null && (arrayList = f23552c) != null) {
            arrayList.addAll(list);
        }
        f23553d = marqueeView;
        f23555f = new HandlerC5684a();
        f23554e = new Timer();
        C5685b c5685b = new C5685b();
        f23551b = c5685b;
        Timer timer = f23554e;
        if (timer == null) {
            return;
        }
        timer.schedule(c5685b, 0L, 120000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static final void m7615i(MarqueeView marqueeView, String str, String str2, String str3, View view) {
        C7603l.m1980e(marqueeView, "$this_apply");
        C7603l.m1980e(str, "$id");
        C7603l.m1980e(str2, "$url");
        if (!marqueeView.m5387m()) {
            return;
        }
        if (f23556g) {
            C5584d.f23406a.m7849b(marqueeView.f25287a, str);
        } else {
            C5584d.f23406a.m7848c(marqueeView.f25287a, str);
        }
        C5477j.m8298o(marqueeView.f25287a, str2, str3);
    }

    /* renamed from: e */
    public final void m7619e() {
        MarqueeView marqueeView = f23553d;
        if (marqueeView != null) {
            boolean z = false;
            if (marqueeView != null && marqueeView.m5387m()) {
                z = true;
            }
            if (!z) {
                return;
            }
            Timer timer = f23554e;
            if (timer != null) {
                timer.cancel();
            }
            C5685b c5685b = f23551b;
            if (c5685b != null) {
                c5685b.cancel();
            }
            MarqueeView marqueeView2 = f23553d;
            if (marqueeView2 != null) {
                marqueeView2.m5390j();
            }
            MarqueeView marqueeView3 = f23553d;
            if (marqueeView3 != null) {
                marqueeView3.setVisibility(8);
            }
            f23553d = null;
            f23554e = null;
        }
    }

    /* renamed from: h */
    public final void m7616h(final MarqueeView marqueeView, final String str, final String str2, final String str3) {
        C7603l.m1980e(str, "id");
        C7603l.m1980e(str3, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        if (marqueeView == null) {
            return;
        }
        marqueeView.setVisibility(0);
        marqueeView.setFocusable(true);
        marqueeView.requestFocus();
        marqueeView.setText(str2);
        marqueeView.m5384p();
        marqueeView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.h.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5683v.m7615i(MarqueeView.this, str, str3, str2, view);
            }
        });
    }
}
