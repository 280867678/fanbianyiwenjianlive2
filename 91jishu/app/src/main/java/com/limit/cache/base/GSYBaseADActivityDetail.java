package com.limit.cache.base;

import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.limit.cache.base.GSYBaseADActivityDetail;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p342ui.widget.GSYADVideoPlayer;
import com.limit.cache.p342ui.widget.SmartPickVideo;
import com.limit.shortvideo.p347dc.LongAdData;
import com.limit.shortvideo.p347dc.LongAdDataItem;
import com.shuyu.gsyvideoplayer.C6212a;
import com.shuyu.gsyvideoplayer.p356k.C6231a;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6241e;
import com.shuyu.gsyvideoplayer.p358m.C6238b;
import com.shuyu.gsyvideoplayer.utils.OrientationOption;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p093l.C1459g;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public abstract class GSYBaseADActivityDetail<T extends GSYBaseVideoPlayer, R extends GSYADVideoPlayer> extends GSYBaseActivityDetail<T> {

    /* renamed from: x */
    protected OrientationUtils f22812x;

    /* renamed from: y */
    private int f22813y = 0;

    /* renamed from: z */
    public boolean f22814z = false;

    /* renamed from: com.limit.cache.base.GSYBaseADActivityDetail$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5346a implements View.OnClickListener {
        View$OnClickListenerC5346a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GSYBaseADActivityDetail.this.m7663P0();
            GSYBaseADActivityDetail.this.mo6186z0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.base.GSYBaseADActivityDetail$b */
    /* loaded from: classes.dex */
    public class C5347b extends C6238b {
        C5347b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m7660b() {
            ((SmartPickVideo) GSYBaseADActivityDetail.this.mo6235C0()).m5216i();
        }

        /* JADX WARN: Type inference failed for: r4v11, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r4v16, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r4v2, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r4v23, types: [com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r4v25, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r5v10, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView] */
        /* JADX WARN: Type inference failed for: r5v12, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, android.widget.FrameLayout] */
        /* JADX WARN: Type inference failed for: r5v7, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        @Override // com.shuyu.gsyvideoplayer.p358m.C6238b, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
        /* renamed from: k */
        public void mo4982k(String str, Object... objArr) {
            GSYBaseADActivityDetail.this.mo6222N0().getCurrentPlayer().release();
            GSYBaseADActivityDetail.this.mo6222N0().onVideoReset();
            GSYBaseADActivityDetail.this.mo6235C0().getCurrentPlayer().release();
            GSYBaseADActivityDetail.this.mo6235C0().onVideoReset();
            GSYBaseADActivityDetail.this.mo6235C0().setVisibility(0);
            GSYBaseADActivityDetail.this.mo6222N0().setVisibility(8);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.limit.cache.base.a
                @Override // java.lang.Runnable
                public final void run() {
                    GSYBaseADActivityDetail.C5347b.this.m7660b();
                }
            }, 1000L);
            for (LongAdDataItem longAdDataItem : GSYBaseADActivityDetail.this.m7665L0()) {
                if (str.equals(longAdDataItem.getUrl_path()) && longAdDataItem.getType() == 2) {
                    GSYBaseADActivityDetail.this.mo6222N0().getCurrentPlayer().release();
                    GSYBaseADActivityDetail.this.mo6222N0().onVideoReset();
                    GSYBaseADActivityDetail.this.mo6235C0().initUIState();
                    GSYBaseADActivityDetail.this.mo6235C0().getCurrentPlayer().startPlayLogic();
                    return;
                }
            }
            GSYBaseADActivityDetail.this.mo6235C0().getCurrentPlayer().startPlayLogic();
            if (GSYBaseADActivityDetail.this.mo6222N0().getCurrentPlayer().isIfCurrentIsFullscreen()) {
                GSYBaseADActivityDetail.this.mo6222N0().removeFullWindowViewOnly();
                if (GSYBaseADActivityDetail.this.mo6235C0().getCurrentPlayer().isIfCurrentIsFullscreen()) {
                    return;
                }
                GSYBaseADActivityDetail.this.m7653J0();
                GSYBaseADActivityDetail.this.mo6235C0().m4886x680d6882(GSYBaseADActivityDetail.this.mo6222N0().m4887x95e46b76());
            }
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.C6238b, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
        /* renamed from: n */
        public void mo4980n(String str, Object... objArr) {
            super.mo4980n(str, objArr);
            GSYBaseADActivityDetail gSYBaseADActivityDetail = GSYBaseADActivityDetail.this;
            gSYBaseADActivityDetail.f22812x.setEnable(gSYBaseADActivityDetail.mo6239A0());
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.C6238b, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
        /* renamed from: o */
        public void mo4979o(String str, Object... objArr) {
            super.mo4979o(str, objArr);
            C1459g.m20685c("onPlayError", "url:" + str);
        }

        /* JADX WARN: Type inference failed for: r1v4, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r1v8, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        @Override // com.shuyu.gsyvideoplayer.p358m.C6238b, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
        /* renamed from: r */
        public void mo4977r(String str, Object... objArr) {
            OrientationUtils orientationUtils = GSYBaseADActivityDetail.this.f22812x;
            if (orientationUtils != null) {
                orientationUtils.backToProtVideo();
            }
            if (GSYBaseADActivityDetail.this.mo6235C0().getCurrentPlayer().isIfCurrentIsFullscreen()) {
                GSYBaseADActivityDetail.this.mo6235C0().onBackFullscreen();
            }
        }
    }

    /* renamed from: com.limit.cache.base.GSYBaseADActivityDetail$c */
    /* loaded from: classes.dex */
    class C5348c implements AbstractC6241e {

        /* renamed from: a */
        private int f22817a = 0;

        C5348c() {
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6241e
        /* renamed from: a */
        public void mo5000a(int i, int i2, int i3, int i4) {
            int i5 = i3 / IjkMediaCodecInfo.RANK_MAX;
            C1459g.m20685c("AD", "广告时间:" + i5);
            int unused = GSYBaseADActivityDetail.this.f22813y;
            this.f22817a = i5;
        }
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: D0 */
    public OrientationOption mo7659D0() {
        return null;
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: F */
    public void mo4997F(String str, Object... objArr) {
        super.mo4997F(str, objArr);
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: G */
    public void mo4996G(String str, Object... objArr) {
        super.mo4996G(str, objArr);
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: G0 */
    public void mo7656G0() {
        super.mo7656G0();
        OrientationUtils orientationUtils = new OrientationUtils(this, mo6222N0(), mo7659D0());
        this.f22812x = orientationUtils;
        orientationUtils.setEnable(false);
        if (mo6222N0().getFullscreenButton() != null) {
            mo6222N0().getFullscreenButton().setOnClickListener(new View$OnClickListenerC5346a());
        }
        mo6224M0().setVideoAllCallBack(new C5347b()).build((StandardGSYVideoPlayer) mo6222N0());
        mo6222N0().setStartAfterPrepared(true);
        mo6222N0().setGSYVideoProgressListener(new C5348c());
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: L */
    public void mo4993L(String str, Object... objArr) {
    }

    /* renamed from: L0 */
    public List<LongAdDataItem> m7665L0() {
        LongAdData m7461i = C5379k.m7461i();
        return m7461i != null ? m7461i.getList() : new ArrayList();
    }

    /* renamed from: M0 */
    public abstract C6231a mo6224M0();

    /* renamed from: N0 */
    public abstract R mo6222N0();

    /* renamed from: O0 */
    protected boolean m7664O0() {
        return (mo6222N0().getCurrentPlayer().getCurrentState() < 0 || mo6222N0().getCurrentPlayer().getCurrentState() == 0 || mo6222N0().getCurrentPlayer().getCurrentState() == 6) ? false : true;
    }

    /* renamed from: P0 */
    public void m7663P0() {
        if (this.f22812x.getIsLand() != 1) {
            this.f22812x.resolveByClick();
        }
        mo6222N0().startWindowFullscreen(this, m7658E0(), m7657F0());
    }

    /* renamed from: Q0 */
    public void m7662Q0() {
        mo6222N0().setVisibility(0);
        mo6235C0().setVisibility(8);
        mo6222N0().startPlayLogic();
        if (mo6222N0().getCurrentPlayer().isIfCurrentIsFullscreen()) {
            m7663P0();
            mo6222N0().m4886x680d6882(mo6235C0().m4887x95e46b76());
        }
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: n */
    public void mo4980n(String str, Object... objArr) {
        super.mo4980n(str, objArr);
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f22812x;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (C6212a.m5041p(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        boolean z = this.f22819u;
        if (!this.f22820v && mo6222N0().getVisibility() == 0 && m7664O0()) {
            this.f22819u = false;
            mo6222N0().getCurrentPlayer().onConfigurationChanged(this, configuration, this.f22812x, m7658E0(), m7657F0());
        }
        super.onConfigurationChanged(configuration);
        this.f22819u = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C6212a.m5037t();
        OrientationUtils orientationUtils = this.f22812x;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C6212a.m5039r();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C6212a.m5038s();
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: z0 */
    public void mo6186z0() {
    }
}
