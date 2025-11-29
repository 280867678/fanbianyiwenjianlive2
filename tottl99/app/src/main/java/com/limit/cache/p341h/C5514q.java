package com.limit.cache.p341h;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import com.limit.cache.bean.AdMsgEvent;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p339f.C5446d;
import com.limit.cache.p343ui.widget.MarqueeView;
import com.limit.shortvideo.p348dc.MarqueeData;
import com.limit.shortvideo.p348dc.MarqueeDataItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import org.greenrobot.eventbus.C7759c;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.h.q */
/* loaded from: classes.dex */
public final class C5514q {

    /* renamed from: a */
    public static final C5514q f21053a = new C5514q();

    /* renamed from: b */
    private static C5516b f21054b;

    /* renamed from: c */
    private static ArrayList<MarqueeDataItem> f21055c;
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: d */
    private static MarqueeView f21056d;

    /* renamed from: e */
    private static Timer f21057e;

    /* renamed from: f */
    private static HandlerC5515a f21058f;

    /* renamed from: g */
    private static boolean f21059g;

    /* renamed from: com.limit.cache.h.q$a */
    /* loaded from: classes.dex */
    public static final class HandlerC5515a extends Handler {
        public HandlerC5515a() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C7234l.m30617e(message, "msg");
            super.handleMessage(message);
            if (message.what == 0) {
                Object obj = message.obj;
                Objects.requireNonNull(obj, "null cannot be cast to non-null type com.limit.shortvideo.dc.MarqueeDataItem");
                MarqueeDataItem marqueeDataItem = (MarqueeDataItem) obj;
                C5514q.f21053a.mo21165h(C5514q.f21056d, marqueeDataItem.getId(), marqueeDataItem.getMsg(), marqueeDataItem.getUrl());
                if (!C5514q.f21059g) {
                    return;
                }
                C7759c.m32683c().mo26425l(new AdMsgEvent(marqueeDataItem.getId(), marqueeDataItem.getMsg(), marqueeDataItem.getUrl()));
            }
        }
    }

    /* renamed from: com.limit.cache.h.q$b */
    /* loaded from: classes.dex */
    public static final class C5516b extends TimerTask {

        /* renamed from: a */
        private int f21060a;

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            MarqueeDataItem marqueeDataItem;
            int i = this.f21060a;
            ArrayList arrayList = C5514q.f21055c;
            if (i >= (arrayList == null ? 0 : arrayList.size())) {
                cancel();
                return;
            }
            Message message = new Message();
            message.what = 0;
            ArrayList arrayList2 = C5514q.f21055c;
            String str = null;
            message.obj = arrayList2 == null ? null : (MarqueeDataItem) arrayList2.get(this.f21060a);
            HandlerC5515a handlerC5515a = C5514q.f21058f;
            if (handlerC5515a != null) {
                handlerC5515a.sendMessage(message);
            }
            ArrayList arrayList3 = C5514q.f21055c;
            if (arrayList3 != null && (marqueeDataItem = (MarqueeDataItem) arrayList3.get(this.f21060a)) != null) {
                str = marqueeDataItem.getMsg();
            }
            Log.e("视频弹幕", C7234l.m30623k("跑马灯:", str));
            this.f21060a++;
        }
    }

    private C5514q() {
    }

    /* renamed from: f */
    public static final void m24477f(MarqueeView marqueeView, boolean z) {
        MarqueeData m23871k;
        List<MarqueeDataItem> list;
        ArrayList<MarqueeDataItem> arrayList;
        MarqueeData m23871k2;
        C7234l.m30617e(marqueeView, "marqueeTextView");
        f21059g = z;
        f21055c = new ArrayList<>();
        if (!z ? (m23871k = C5354k.m23871k()) != null && (list = m23871k.getShort()) != null && (arrayList = f21055c) != null : (m23871k2 = C5354k.m23871k()) != null && (list = m23871k2.getLong()) != null && (arrayList = f21055c) != null) {
            arrayList.addAll(list);
        }
        f21056d = marqueeView;
        f21058f = new HandlerC5515a();
        f21057e = new Timer();
        C5516b c5516b = new C5516b();
        f21054b = c5516b;
        Timer timer = f21057e;
        if (timer == null) {
            return;
        }
        timer.schedule(c5516b, 0L, 120000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static final void m24479i(MarqueeView marqueeView, String str, String str2, String str3, View view) {
        C7234l.m30617e(marqueeView, "$this_apply");
        C7234l.m30617e(str, "$id");
        C7234l.m30617e(str2, "$url");
        if (!marqueeView.mo21886m()) {
            return;
        }
        if (f21059g) {
            C5446d.f20950a.mo21079b(marqueeView.f22389a, str);
        } else {
            C5446d.f20950a.mo21080c(marqueeView.f22389a, str);
        }
        C5352i.m23833k(marqueeView.f22389a, str2, str3);
    }

    /* renamed from: e */
    public final void mo21164e() {
        MarqueeView marqueeView = f21056d;
        if (marqueeView != null) {
            boolean z = false;
            if (marqueeView != null && marqueeView.mo21886m()) {
                z = true;
            }
            if (!z) {
                return;
            }
            Timer timer = f21057e;
            if (timer != null) {
                timer.cancel();
            }
            C5516b c5516b = f21054b;
            if (c5516b != null) {
                c5516b.cancel();
            }
            MarqueeView marqueeView2 = f21056d;
            if (marqueeView2 != null) {
                marqueeView2.mo21885j();
            }
            MarqueeView marqueeView3 = f21056d;
            if (marqueeView3 != null) {
                marqueeView3.setVisibility(8);
            }
            f21056d = null;
            f21057e = null;
        }
    }

    /* renamed from: h */
    public final void mo21165h(final MarqueeView marqueeView, final String str, final String str2, final String str3) {
        C7234l.m30617e(str, "id");
        C7234l.m30617e(str3, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        if (marqueeView == null) {
            return;
        }
        marqueeView.setVisibility(0);
        marqueeView.setFocusable(true);
        marqueeView.requestFocus();
        marqueeView.setText(str2);
        marqueeView.mo21890p();
        marqueeView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.h.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5514q.m24479i(MarqueeView.this, str, str3, str2, view);
            }
        });
    }
}
