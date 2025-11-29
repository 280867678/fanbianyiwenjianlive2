package com.limit.cache.p340h;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import com.limit.cache.bean.AdMsgEvent;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p338f.C5472d;
import com.limit.cache.p342ui.widget.MarqueeView;
import com.limit.shortvideo.p347dc.MarqueeData;
import com.limit.shortvideo.p347dc.MarqueeDataItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import org.greenrobot.eventbus.C7786c;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.h.q */
/* loaded from: classes.dex */
public final class C5540q {

    /* renamed from: a */
    public static final C5540q f23205a = new C5540q();

    /* renamed from: b */
    private static C5542b f23206b;

    /* renamed from: c */
    private static ArrayList<MarqueeDataItem> f23207c;
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: d */
    private static MarqueeView f23208d;

    /* renamed from: e */
    private static Timer f23209e;

    /* renamed from: f */
    private static HandlerC5541a f23210f;

    /* renamed from: g */
    private static boolean f23211g;

    /* renamed from: com.limit.cache.h.q$a */
    /* loaded from: classes.dex */
    public static final class HandlerC5541a extends Handler {
        public HandlerC5541a() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C7261l.m1863e(message, "msg");
            super.handleMessage(message);
            if (message.what == 0) {
                Object obj = message.obj;
                Objects.requireNonNull(obj, "null cannot be cast to non-null type com.limit.shortvideo.dc.MarqueeDataItem");
                MarqueeDataItem marqueeDataItem = (MarqueeDataItem) obj;
                C5540q.f23205a.m6961h(C5540q.f23208d, marqueeDataItem.getId(), marqueeDataItem.getMsg(), marqueeDataItem.getUrl());
                if (!C5540q.f23211g) {
                    return;
                }
                C7786c.m177c().m168l(new AdMsgEvent(marqueeDataItem.getId(), marqueeDataItem.getMsg(), marqueeDataItem.getUrl()));
            }
        }
    }

    /* renamed from: com.limit.cache.h.q$b */
    /* loaded from: classes.dex */
    public static final class C5542b extends TimerTask {

        /* renamed from: a */
        private int f23212a;

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            MarqueeDataItem marqueeDataItem;
            int i = this.f23212a;
            ArrayList arrayList = C5540q.f23207c;
            if (i >= (arrayList == null ? 0 : arrayList.size())) {
                cancel();
                return;
            }
            Message message = new Message();
            message.what = 0;
            ArrayList arrayList2 = C5540q.f23207c;
            String str = null;
            message.obj = arrayList2 == null ? null : (MarqueeDataItem) arrayList2.get(this.f23212a);
            HandlerC5541a handlerC5541a = C5540q.f23210f;
            if (handlerC5541a != null) {
                handlerC5541a.sendMessage(message);
            }
            ArrayList arrayList3 = C5540q.f23207c;
            if (arrayList3 != null && (marqueeDataItem = (MarqueeDataItem) arrayList3.get(this.f23212a)) != null) {
                str = marqueeDataItem.getMsg();
            }
            Log.e("视频弹幕", C7261l.m1857k("跑马灯:", str));
            this.f23212a++;
        }
    }

    private C5540q() {
    }

    /* renamed from: f */
    public static final void m6963f(MarqueeView marqueeView, boolean z) {
        MarqueeData m7459k;
        List<MarqueeDataItem> list;
        ArrayList<MarqueeDataItem> arrayList;
        MarqueeData m7459k2;
        C7261l.m1863e(marqueeView, "marqueeTextView");
        f23211g = z;
        f23207c = new ArrayList<>();
        if (!z ? (m7459k = C5379k.m7459k()) != null && (list = m7459k.getShort()) != null && (arrayList = f23207c) != null : (m7459k2 = C5379k.m7459k()) != null && (list = m7459k2.getLong()) != null && (arrayList = f23207c) != null) {
            arrayList.addAll(list);
        }
        f23208d = marqueeView;
        f23210f = new HandlerC5541a();
        f23209e = new Timer();
        C5542b c5542b = new C5542b();
        f23206b = c5542b;
        Timer timer = f23209e;
        if (timer == null) {
            return;
        }
        timer.schedule(c5542b, 0L, 120000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static final void m6960i(MarqueeView marqueeView, String str, String str2, String str3, View view) {
        C7261l.m1863e(marqueeView, "$this_apply");
        C7261l.m1863e(str, "$id");
        C7261l.m1863e(str2, "$url");
        if (!marqueeView.m5257m()) {
            return;
        }
        if (f23211g) {
            C5472d.f23102a.m7111b(marqueeView.f24541a, str);
        } else {
            C5472d.f23102a.m7110c(marqueeView.f24541a, str);
        }
        C5377i.m7503k(marqueeView.f24541a, str2, str3);
    }

    /* renamed from: e */
    public final void m6964e() {
        MarqueeView marqueeView = f23208d;
        if (marqueeView != null) {
            boolean z = false;
            if (marqueeView != null && marqueeView.m5257m()) {
                z = true;
            }
            if (!z) {
                return;
            }
            Timer timer = f23209e;
            if (timer != null) {
                timer.cancel();
            }
            C5542b c5542b = f23206b;
            if (c5542b != null) {
                c5542b.cancel();
            }
            MarqueeView marqueeView2 = f23208d;
            if (marqueeView2 != null) {
                marqueeView2.m5260j();
            }
            MarqueeView marqueeView3 = f23208d;
            if (marqueeView3 != null) {
                marqueeView3.setVisibility(8);
            }
            f23208d = null;
            f23209e = null;
        }
    }

    /* renamed from: h */
    public final void m6961h(final MarqueeView marqueeView, final String str, final String str2, final String str3) {
        C7261l.m1863e(str, "id");
        C7261l.m1863e(str3, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        if (marqueeView == null) {
            return;
        }
        marqueeView.setVisibility(0);
        marqueeView.setFocusable(true);
        marqueeView.requestFocus();
        marqueeView.setText(str2);
        marqueeView.m5254p();
        marqueeView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.h.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5540q.m6960i(MarqueeView.this, str, str3, str2, view);
            }
        });
    }
}
