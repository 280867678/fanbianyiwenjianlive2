package com.limit.cache.base;

import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.limit.cache.base.GSYBaseADActivityDetail;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p343ui.widget.GSYADVideoPlayer;
import com.limit.cache.p343ui.widget.SmartPickVideo;
import com.limit.shortvideo.p348dc.LongAdData;
import com.limit.shortvideo.p348dc.LongAdDataItem;
import com.shuyu.gsyvideoplayer.C6185a;
import com.shuyu.gsyvideoplayer.p357k.C6204a;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6214e;
import com.shuyu.gsyvideoplayer.p359m.C6211b;
import com.shuyu.gsyvideoplayer.utils.OrientationOption;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p093l.C1441g;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public abstract class GSYBaseADActivityDetail<T extends GSYBaseVideoPlayer, R extends GSYADVideoPlayer> extends GSYBaseActivityDetail<T> {

    /* renamed from: x */
    protected OrientationUtils f20659x;

    /* renamed from: y */
    private int f20660y = 0;

    /* renamed from: z */
    public boolean f20661z = false;

    /* renamed from: com.limit.cache.base.GSYBaseADActivityDetail$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5321a implements View.OnClickListener {
        View$OnClickListenerC5321a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GSYBaseADActivityDetail.this.mo19369P0();
            GSYBaseADActivityDetail.this.mo19372z0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.base.GSYBaseADActivityDetail$b */
    /* loaded from: classes.dex */
    public class C5322b extends C6211b {
        C5322b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void mo19374b() {
            ((SmartPickVideo) GSYBaseADActivityDetail.this.mo19379C0()).mo21931i();
        }

        /* JADX WARN: Type inference failed for: r4v11, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r4v16, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r4v2, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r4v23, types: [com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r4v25, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r5v10, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView] */
        /* JADX WARN: Type inference failed for: r5v12, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, android.widget.FrameLayout] */
        /* JADX WARN: Type inference failed for: r5v7, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        @Override // com.shuyu.gsyvideoplayer.p359m.C6211b, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
        /* renamed from: k */
        public void mo19268k(String str, Object... objArr) {
            GSYBaseADActivityDetail.this.mo19367N0().getCurrentPlayer().release();
            GSYBaseADActivityDetail.this.mo19367N0().onVideoReset();
            GSYBaseADActivityDetail.this.mo19379C0().getCurrentPlayer().release();
            GSYBaseADActivityDetail.this.mo19379C0().onVideoReset();
            GSYBaseADActivityDetail.this.mo19379C0().setVisibility(0);
            GSYBaseADActivityDetail.this.mo19367N0().setVisibility(8);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.limit.cache.base.a
                @Override // java.lang.Runnable
                public final void run() {
                    GSYBaseADActivityDetail.C5322b.this.mo19374b();
                }
            }, 1000L);
            for (LongAdDataItem longAdDataItem : GSYBaseADActivityDetail.this.mo19365L0()) {
                if (str.equals(longAdDataItem.getUrl_path()) && longAdDataItem.getType() == 2) {
                    GSYBaseADActivityDetail.this.mo19367N0().getCurrentPlayer().release();
                    GSYBaseADActivityDetail.this.mo19367N0().onVideoReset();
                    GSYBaseADActivityDetail.this.mo19379C0().initUIState();
                    GSYBaseADActivityDetail.this.mo19379C0().getCurrentPlayer().startPlayLogic();
                    return;
                }
            }
            GSYBaseADActivityDetail.this.mo19379C0().getCurrentPlayer().startPlayLogic();
            if (GSYBaseADActivityDetail.this.mo19367N0().getCurrentPlayer().isIfCurrentIsFullscreen()) {
                GSYBaseADActivityDetail.this.mo19367N0().removeFullWindowViewOnly();
                if (GSYBaseADActivityDetail.this.mo19379C0().getCurrentPlayer().isIfCurrentIsFullscreen()) {
                    return;
                }
                GSYBaseADActivityDetail.this.mo19386J0();
                GSYBaseADActivityDetail.this.mo19379C0().m32910x680d6882(GSYBaseADActivityDetail.this.mo19367N0().m32911x95e46b76());
            }
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.C6211b, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
        /* renamed from: n */
        public void mo19371n(String str, Object... objArr) {
            super.mo19371n(str, objArr);
            GSYBaseADActivityDetail gSYBaseADActivityDetail = GSYBaseADActivityDetail.this;
            gSYBaseADActivityDetail.f20659x.setEnable(gSYBaseADActivityDetail.mo19377A0());
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.C6211b, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
        /* renamed from: o */
        public void mo19269o(String str, Object... objArr) {
            super.mo19269o(str, objArr);
            C1441g.m7355c("onPlayError", "url:" + str);
        }

        /* JADX WARN: Type inference failed for: r1v4, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r1v8, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        @Override // com.shuyu.gsyvideoplayer.p359m.C6211b, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
        /* renamed from: r */
        public void mo19270r(String str, Object... objArr) {
            OrientationUtils orientationUtils = GSYBaseADActivityDetail.this.f20659x;
            if (orientationUtils != null) {
                orientationUtils.backToProtVideo();
            }
            if (GSYBaseADActivityDetail.this.mo19379C0().getCurrentPlayer().isIfCurrentIsFullscreen()) {
                GSYBaseADActivityDetail.this.mo19379C0().onBackFullscreen();
            }
        }
    }

    /* renamed from: com.limit.cache.base.GSYBaseADActivityDetail$c */
    /* loaded from: classes.dex */
    class C5323c implements AbstractC6214e {

        /* renamed from: a */
        private int f20664a = 0;

        C5323c() {
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6214e
        /* renamed from: a */
        public void mo19375a(int i, int i2, int i3, int i4) {
            int i5 = i3 / IjkMediaCodecInfo.RANK_MAX;
            C1441g.m7355c("AD", "广告时间:" + i5);
            int unused = GSYBaseADActivityDetail.this.f20660y;
            this.f20664a = i5;
        }
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: D0 */
    public OrientationOption mo19362D0() {
        return null;
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: F */
    public void mo19266F(String str, Object... objArr) {
        super.mo19266F(str, objArr);
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: G */
    public void mo19267G(String str, Object... objArr) {
        super.mo19267G(str, objArr);
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: G0 */
    public void mo19363G0() {
        super.mo19363G0();
        OrientationUtils orientationUtils = new OrientationUtils(this, mo19367N0(), mo19362D0());
        this.f20659x = orientationUtils;
        orientationUtils.setEnable(false);
        if (mo19367N0().getFullscreenButton() != null) {
            mo19367N0().getFullscreenButton().setOnClickListener(new View$OnClickListenerC5321a());
        }
        mo19366M0().setVideoAllCallBack(new C5322b()).build((StandardGSYVideoPlayer) mo19367N0());
        mo19367N0().setStartAfterPrepared(true);
        mo19367N0().setGSYVideoProgressListener(new C5323c());
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: L */
    public void mo19364L(String str, Object... objArr) {
    }

    /* renamed from: L0 */
    public List<LongAdDataItem> mo19365L0() {
        LongAdData m23869i = C5354k.m23869i();
        return m23869i != null ? m23869i.getList() : new ArrayList();
    }

    /* renamed from: M0 */
    public abstract C6204a mo19366M0();

    /* renamed from: N0 */
    public abstract R mo19367N0();

    /* renamed from: O0 */
    protected boolean mo19368O0() {
        return (mo19367N0().getCurrentPlayer().getCurrentState() < 0 || mo19367N0().getCurrentPlayer().getCurrentState() == 0 || mo19367N0().getCurrentPlayer().getCurrentState() == 6) ? false : true;
    }

    /* renamed from: P0 */
    public void mo19369P0() {
        if (this.f20659x.getIsLand() != 1) {
            this.f20659x.resolveByClick();
        }
        mo19367N0().startWindowFullscreen(this, mo19380E0(), mo19381F0());
    }

    /* renamed from: Q0 */
    public void mo19370Q0() {
        mo19367N0().setVisibility(0);
        mo19379C0().setVisibility(8);
        mo19367N0().startPlayLogic();
        if (mo19367N0().getCurrentPlayer().isIfCurrentIsFullscreen()) {
            mo19369P0();
            mo19367N0().m32910x680d6882(mo19379C0().m32911x95e46b76());
        }
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: n */
    public void mo19371n(String str, Object... objArr) {
        super.mo19371n(str, objArr);
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f20659x;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (C6185a.m26973p(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        boolean z = this.f20666u;
        if (!this.f20667v && mo19367N0().getVisibility() == 0 && mo19368O0()) {
            this.f20666u = false;
            mo19367N0().getCurrentPlayer().onConfigurationChanged(this, configuration, this.f20659x, mo19380E0(), mo19381F0());
        }
        super.onConfigurationChanged(configuration);
        this.f20666u = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C6185a.m26977t();
        OrientationUtils orientationUtils = this.f20659x;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C6185a.m26975r();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C6185a.m26976s();
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: z0 */
    public void mo19372z0() {
    }
}
