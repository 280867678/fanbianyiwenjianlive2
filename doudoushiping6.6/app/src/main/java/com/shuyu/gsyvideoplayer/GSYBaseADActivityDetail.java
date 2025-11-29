package com.shuyu.gsyvideoplayer;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import com.shuyu.gsyvideoplayer.p322a.C11633a;
import com.shuyu.gsyvideoplayer.p324c.C11645b;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.GSYADVideoPlayer;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

/* loaded from: classes4.dex */
public abstract class GSYBaseADActivityDetail<T extends GSYBaseVideoPlayer, R extends GSYADVideoPlayer> extends GSYBaseActivityDetail<T> {

    /* renamed from: a */
    protected OrientationUtils f39719a;

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail
    /* renamed from: d */
    public void mo33150d() {
    }

    /* renamed from: h */
    public abstract R m33156h();

    /* renamed from: i */
    public abstract C11633a m33155i();

    /* renamed from: j */
    public abstract boolean m33154j();

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail
    /* renamed from: a */
    public void mo33153a() {
        super.mo33153a();
        this.f39719a = new OrientationUtils(this, m33156h());
        this.f39719a.setEnable(false);
        if (m33156h().getFullscreenButton() != null) {
            m33156h().getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.GSYBaseADActivityDetail.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    GSYBaseADActivityDetail.this.m33157g();
                    GSYBaseADActivityDetail.this.mo33150d();
                }
            });
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail
    /* renamed from: b */
    public void mo33152b() {
        super.mo33152b();
        m33155i().setVideoAllCallBack(new C11645b() { // from class: com.shuyu.gsyvideoplayer.GSYBaseADActivityDetail.2
            @Override // com.shuyu.gsyvideoplayer.p324c.C11645b, com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
            /* renamed from: c */
            public void mo33102c(String str, Object... objArr) {
                super.mo33102c(str, objArr);
                GSYBaseADActivityDetail.this.f39719a.setEnable(GSYBaseADActivityDetail.this.m33145o());
            }

            /* JADX WARN: Type inference failed for: r1v18, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
            /* JADX WARN: Type inference failed for: r1v23, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
            /* JADX WARN: Type inference failed for: r1v9, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
            @Override // com.shuyu.gsyvideoplayer.p324c.C11645b, com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
            /* renamed from: m */
            public void mo33092m(String str, Object... objArr) {
                GSYBaseADActivityDetail.this.m33156h().getCurrentPlayer().release();
                GSYBaseADActivityDetail.this.m33156h().onVideoReset();
                GSYBaseADActivityDetail.this.m33156h().setVisibility(8);
                GSYBaseADActivityDetail.this.m33147m().getCurrentPlayer().startAfterPrepared();
                if (GSYBaseADActivityDetail.this.m33156h().getCurrentPlayer().isIfCurrentIsFullscreen()) {
                    GSYBaseADActivityDetail.this.m33156h().removeFullWindowViewOnly();
                    if (!GSYBaseADActivityDetail.this.m33147m().getCurrentPlayer().isIfCurrentIsFullscreen()) {
                        GSYBaseADActivityDetail.this.mo33151c();
                        GSYBaseADActivityDetail.this.m33147m().setSaveBeforeFullSystemUiVisibility(GSYBaseADActivityDetail.this.m33156h().getSaveBeforeFullSystemUiVisibility());
                    }
                }
            }

            /* JADX WARN: Type inference failed for: r1v4, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
            /* JADX WARN: Type inference failed for: r1v8, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
            @Override // com.shuyu.gsyvideoplayer.p324c.C11645b, com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
            /* renamed from: o */
            public void mo33090o(String str, Object... objArr) {
                if (GSYBaseADActivityDetail.this.f39719a != null) {
                    GSYBaseADActivityDetail.this.f39719a.backToProtVideo();
                }
                if (GSYBaseADActivityDetail.this.m33147m().getCurrentPlayer().isIfCurrentIsFullscreen()) {
                    GSYBaseADActivityDetail.this.m33147m().onBackFullscreen();
                }
            }
        }).build((StandardGSYVideoPlayer) m33156h());
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail
    /* renamed from: c */
    public void mo33151c() {
        if (this.f39724d.getIsLand() != 1) {
            this.f39724d.resolveByClick();
        }
        m33147m().startWindowFullscreen(this, m33149k(), m33148l());
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f39719a;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (!C11643c.m33111a((Context) this)) {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C11643c.m33108c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C11643c.m33107d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C11643c.m33109b();
        OrientationUtils orientationUtils = this.f39719a;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        boolean z = this.f39722b;
        if (!this.f39723c && m33156h().getVisibility() == 0 && m33159e()) {
            this.f39722b = false;
            m33156h().getCurrentPlayer().onConfigurationChanged(this, configuration, this.f39719a, m33149k(), m33148l());
        }
        super.onConfigurationChanged(configuration);
        this.f39722b = z;
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: c */
    public void mo33102c(String str, Object... objArr) {
        super.mo33102c(str, objArr);
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: d */
    public void mo33101d(String str, Object... objArr) {
        super.mo33101d(str, objArr);
        if (m33154j()) {
            m33158f();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: n */
    public void mo33091n(String str, Object... objArr) {
        super.mo33091n(str, objArr);
        ((GSYVideoPlayer) objArr[1]).getBackButton().setVisibility(8);
    }

    /* renamed from: e */
    protected boolean m33159e() {
        return (m33156h().getCurrentPlayer().getCurrentState() < 0 || m33156h().getCurrentPlayer().getCurrentState() == 0 || m33156h().getCurrentPlayer().getCurrentState() == 6) ? false : true;
    }

    /* renamed from: f */
    public void m33158f() {
        m33156h().setVisibility(0);
        m33156h().startPlayLogic();
        if (m33147m().getCurrentPlayer().isIfCurrentIsFullscreen()) {
            m33157g();
            m33156h().setSaveBeforeFullSystemUiVisibility(m33147m().getSaveBeforeFullSystemUiVisibility());
        }
    }

    /* renamed from: g */
    public void m33157g() {
        if (this.f39719a.getIsLand() != 1) {
            this.f39719a.resolveByClick();
        }
        m33156h().startWindowFullscreen(this, m33149k(), m33148l());
    }
}
