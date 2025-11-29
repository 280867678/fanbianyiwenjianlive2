package com.limit.cache.base;

import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.limit.cache.base.GSYBaseADActivityDetail;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p348ui.widget.GSYADVideoPlayer;
import com.limit.cache.p348ui.widget.SmartPickVideo;
import com.limit.shortvideo.p352dc.LongAdData;
import com.limit.shortvideo.p352dc.LongAdDataItem;
import com.shuyu.gsyvideoplayer.C6554a;
import com.shuyu.gsyvideoplayer.p361k.C6573a;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6583e;
import com.shuyu.gsyvideoplayer.p363m.C6580b;
import com.shuyu.gsyvideoplayer.utils.OrientationOption;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p093l.C1474g;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public abstract class GSYBaseADActivityDetail<T extends GSYBaseVideoPlayer, R extends GSYADVideoPlayer> extends GSYBaseActivityDetail<T> {

    /* renamed from: x */
    protected OrientationUtils f23062x;

    /* renamed from: y */
    private int f23063y = 0;

    /* renamed from: z */
    public boolean f23064z = false;

    /* renamed from: com.limit.cache.base.GSYBaseADActivityDetail$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5439a implements View.OnClickListener {
        View$OnClickListenerC5439a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GSYBaseADActivityDetail.this.m8481Z0();
            GSYBaseADActivityDetail.this.mo6537J0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.base.GSYBaseADActivityDetail$b */
    /* loaded from: classes.dex */
    public class C5440b extends C6580b {
        C5440b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m8478b() {
            ((SmartPickVideo) GSYBaseADActivityDetail.this.mo6531M0()).m5345i();
        }

        /* JADX WARN: Type inference failed for: r4v11, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r4v16, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r4v2, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r4v23, types: [com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r4v25, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r5v10, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView] */
        /* JADX WARN: Type inference failed for: r5v12, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, android.widget.FrameLayout] */
        /* JADX WARN: Type inference failed for: r5v7, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        @Override // com.shuyu.gsyvideoplayer.p363m.C6580b, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
        /* renamed from: l */
        public void mo5109l(String str, Object... objArr) {
            GSYBaseADActivityDetail.this.mo6518X0().getCurrentPlayer().release();
            GSYBaseADActivityDetail.this.mo6518X0().onVideoReset();
            GSYBaseADActivityDetail.this.mo6531M0().getCurrentPlayer().release();
            GSYBaseADActivityDetail.this.mo6531M0().onVideoReset();
            GSYBaseADActivityDetail.this.mo6531M0().setVisibility(0);
            GSYBaseADActivityDetail.this.mo6518X0().setVisibility(8);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.limit.cache.base.a
                @Override // java.lang.Runnable
                public final void run() {
                    GSYBaseADActivityDetail.C5440b.this.m8478b();
                }
            }, 1000L);
            for (LongAdDataItem longAdDataItem : GSYBaseADActivityDetail.this.m8483V0()) {
                if (str.equals(longAdDataItem.getUrl_path()) && longAdDataItem.getType() == 2) {
                    GSYBaseADActivityDetail.this.mo6518X0().getCurrentPlayer().release();
                    GSYBaseADActivityDetail.this.mo6518X0().onVideoReset();
                    GSYBaseADActivityDetail.this.mo6531M0().initUIState();
                    GSYBaseADActivityDetail.this.mo6531M0().getCurrentPlayer().startPlayLogic();
                    return;
                }
            }
            GSYBaseADActivityDetail.this.mo6531M0().getCurrentPlayer().startPlayLogic();
            if (GSYBaseADActivityDetail.this.mo6518X0().getCurrentPlayer().isIfCurrentIsFullscreen()) {
                GSYBaseADActivityDetail.this.mo6518X0().removeFullWindowViewOnly();
                if (GSYBaseADActivityDetail.this.mo6531M0().getCurrentPlayer().isIfCurrentIsFullscreen()) {
                    return;
                }
                GSYBaseADActivityDetail.this.m8471T0();
                GSYBaseADActivityDetail.this.mo6531M0().m5013x680d6882(GSYBaseADActivityDetail.this.mo6518X0().m5014x95e46b76());
            }
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.C6580b, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
        /* renamed from: q */
        public void mo5107q(String str, Object... objArr) {
            super.mo5107q(str, objArr);
            GSYBaseADActivityDetail gSYBaseADActivityDetail = GSYBaseADActivityDetail.this;
            gSYBaseADActivityDetail.f23062x.setEnable(gSYBaseADActivityDetail.mo6535K0());
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.C6580b, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
        /* renamed from: r */
        public void mo5106r(String str, Object... objArr) {
            super.mo5106r(str, objArr);
            C1474g.m21706c("onPlayError", "url:" + str);
        }

        /* JADX WARN: Type inference failed for: r1v4, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r1v8, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        @Override // com.shuyu.gsyvideoplayer.p363m.C6580b, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
        /* renamed from: v */
        public void mo5104v(String str, Object... objArr) {
            OrientationUtils orientationUtils = GSYBaseADActivityDetail.this.f23062x;
            if (orientationUtils != null) {
                orientationUtils.backToProtVideo();
            }
            if (GSYBaseADActivityDetail.this.mo6531M0().getCurrentPlayer().isIfCurrentIsFullscreen()) {
                GSYBaseADActivityDetail.this.mo6531M0().onBackFullscreen();
            }
        }
    }

    /* renamed from: com.limit.cache.base.GSYBaseADActivityDetail$c */
    /* loaded from: classes.dex */
    class C5441c implements AbstractC6583e {

        /* renamed from: a */
        private int f23067a = 0;

        C5441c() {
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6583e
        /* renamed from: a */
        public void mo5127a(int i, int i2, int i3, int i4) {
            int i5 = i3 / IjkMediaCodecInfo.RANK_MAX;
            C1474g.m21706c("AD", "广告时间:" + i5);
            int unused = GSYBaseADActivityDetail.this.f23063y;
            this.f23067a = i5;
        }
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: J0 */
    public void mo6537J0() {
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: M */
    public void mo5124M(String str, Object... objArr) {
        super.mo5124M(str, objArr);
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: N0 */
    public OrientationOption mo8477N0() {
        return null;
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: P */
    public void mo5123P(String str, Object... objArr) {
        super.mo5123P(str, objArr);
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: Q0 */
    public void mo8474Q0() {
        super.mo8474Q0();
        OrientationUtils orientationUtils = new OrientationUtils(this, mo6518X0(), mo8477N0());
        this.f23062x = orientationUtils;
        orientationUtils.setEnable(false);
        if (mo6518X0().getFullscreenButton() != null) {
            mo6518X0().getFullscreenButton().setOnClickListener(new View$OnClickListenerC5439a());
        }
        mo6520W0().setVideoAllCallBack(new C5440b()).build((StandardGSYVideoPlayer) mo6518X0());
        mo6518X0().setStartAfterPrepared(true);
        mo6518X0().setGSYVideoProgressListener(new C5441c());
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: V */
    public void mo5120V(String str, Object... objArr) {
    }

    /* renamed from: V0 */
    public List<LongAdDataItem> m8483V0() {
        LongAdData m8252j = C5479l.m8252j();
        return m8252j != null ? m8252j.getList() : new ArrayList();
    }

    /* renamed from: W0 */
    public abstract C6573a mo6520W0();

    /* renamed from: X0 */
    public abstract R mo6518X0();

    /* renamed from: Y0 */
    protected boolean m8482Y0() {
        return (mo6518X0().getCurrentPlayer().getCurrentState() < 0 || mo6518X0().getCurrentPlayer().getCurrentState() == 0 || mo6518X0().getCurrentPlayer().getCurrentState() == 6) ? false : true;
    }

    /* renamed from: Z0 */
    public void m8481Z0() {
        if (this.f23062x.getIsLand() != 1) {
            this.f23062x.resolveByClick();
        }
        mo6518X0().startWindowFullscreen(this, m8476O0(), m8475P0());
    }

    /* renamed from: a1 */
    public void m8480a1() {
        mo6518X0().setVisibility(0);
        mo6531M0().setVisibility(8);
        mo6518X0().startPlayLogic();
        if (mo6518X0().getCurrentPlayer().isIfCurrentIsFullscreen()) {
            m8481Z0();
            mo6518X0().m5013x680d6882(mo6531M0().m5014x95e46b76());
        }
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f23062x;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (C6554a.m5168p(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        boolean z = this.f23069u;
        if (!this.f23070v && mo6518X0().getVisibility() == 0 && m8482Y0()) {
            this.f23069u = false;
            mo6518X0().getCurrentPlayer().onConfigurationChanged(this, configuration, this.f23062x, m8476O0(), m8475P0());
        }
        super.onConfigurationChanged(configuration);
        this.f23069u = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C6554a.m5164t();
        OrientationUtils orientationUtils = this.f23062x;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C6554a.m5166r();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C6554a.m5165s();
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: q */
    public void mo5107q(String str, Object... objArr) {
        super.mo5107q(str, objArr);
    }
}
