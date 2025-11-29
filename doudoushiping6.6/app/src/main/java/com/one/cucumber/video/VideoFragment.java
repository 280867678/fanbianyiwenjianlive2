package com.one.cucumber.video;

import android.content.res.Configuration;
import android.os.Handler;
import android.view.View;
import com.one.cucumber.p292ui.video.AbstractC10557i;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10624ag;
import com.shuyu.gsyvideoplayer.p322a.C11633a;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;

/* loaded from: classes4.dex */
public abstract class VideoFragment<T extends GSYBaseVideoPlayer> extends BaseRecyclerViewFragment implements AbstractC10819c {

    /* renamed from: a */
    private boolean f36538a;

    /* renamed from: ab */
    protected boolean f36539ab;

    /* renamed from: ac */
    protected boolean f36540ac;

    /* renamed from: ad */
    protected OrientationUtils f36541ad;

    /* renamed from: ae */
    public boolean f36542ae = false;

    /* renamed from: af */
    protected Handler f36543af;

    /* renamed from: ag */
    protected Runnable f36544ag;

    /* renamed from: B */
    public boolean m35948B() {
        return true;
    }

    /* renamed from: C */
    public boolean m35947C() {
        return true;
    }

    /* renamed from: D */
    public boolean m35946D() {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: f */
    public void mo33099f(String str, Object... objArr) {
    }

    /* renamed from: g */
    public abstract C11633a mo35944g();

    /* renamed from: h */
    public abstract void mo35943h();

    /* renamed from: i */
    public void mo33096i(String str, Object... objArr) {
    }

    /* renamed from: i */
    public abstract boolean mo35942i();

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: j */
    public void mo33095j(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: k */
    public void mo33094k(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: l */
    public void mo33093l(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: m */
    public void mo33092m(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: n */
    public void mo33091n(String str, Object... objArr) {
    }

    /* renamed from: p */
    public abstract T mo35941p();

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: p */
    public void mo33089p(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: q */
    public void mo33088q(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: r */
    public void mo33087r(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: s */
    public void mo33086s(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: t */
    public void mo33085t(String str, Object... objArr) {
    }

    /* renamed from: u */
    public void mo33084u(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: v */
    public void mo33083v(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: w */
    public void mo33082w(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: x */
    public void mo33081x(String str, Object... objArr) {
    }

    /* renamed from: y */
    public void m35940y() {
        this.f36543af = new Handler();
        this.f36544ag = new Runnable() { // from class: com.one.cucumber.video.VideoFragment.1
            @Override // java.lang.Runnable
            public void run() {
                ((VideoPlayer) VideoFragment.this.mo35941p()).m35777i();
            }
        };
        this.f36541ad = new OrientationUtils(getActivity(), mo35941p());
        this.f36541ad.setEnable(false);
        if (mo35941p().getFullscreenButton() != null) {
            mo35941p().getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.VideoFragment.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    VideoFragment.this.m35949A();
                    VideoFragment.this.mo35943h();
                }
            });
        }
        ((VideoPlayer) mo35941p()).setFeedbackListener(new AbstractC10557i() { // from class: com.one.cucumber.video.VideoFragment.3
            @Override // com.one.cucumber.p292ui.video.AbstractC10557i
            /* renamed from: a */
            public void mo35460a(Object obj) {
            }

            @Override // com.one.cucumber.p292ui.video.AbstractC10557i
            /* renamed from: a */
            public void mo35459a(Object obj, Object obj2) {
            }
        });
    }

    /* renamed from: z */
    public void m35939z() {
        m35940y();
    }

    /* renamed from: A */
    public void m35949A() {
        if (this.f36541ad.getIsLand() != 1) {
            this.f36541ad.resolveByClick();
        }
        mo35941p().startWindowFullscreen(this.mContext, m35948B(), m35947C());
    }

    /* renamed from: a */
    public void m35945a(boolean z) {
        this.f36538a = z;
    }

    @Override // android.support.p019v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        C10624ag.m36660a("UUUUUUUUU", "onConfigurationChanged1");
        if (this.f36539ab && !this.f36540ac && this.f36538a) {
            super.onConfigurationChanged(configuration);
            C10624ag.m36660a("UUUUUUUUU", "onConfigurationChanged2");
            C10624ag.m36654d("isPlay");
            mo35941p().onConfigurationChanged(getActivity(), configuration, this.f36541ad, m35948B(), m35947C());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: c */
    public void mo33102c(String str, Object... objArr) {
        C10624ag.m36654d("");
        ((VideoPlayer) mo35941p()).m35771l();
    }

    /* renamed from: d */
    public void mo33101d(String str, Object... objArr) {
        C10624ag.m36654d("");
        OrientationUtils orientationUtils = this.f36541ad;
        if (orientationUtils != null) {
            orientationUtils.setEnable(false);
            this.f36539ab = true;
            this.f36543af.removeCallbacks(this.f36544ag);
            ((VideoPlayer) mo35941p()).m35775j();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: e */
    public void mo33100e(String str, Object... objArr) {
        Handler handler;
        Runnable runnable;
        C10624ag.m36654d("");
        if (!(!((VideoPlayer) mo35941p()).f36585T || (handler = this.f36543af) == null || (runnable = this.f36544ag) == null)) {
            handler.postDelayed(runnable, 15000L);
        }
        parentInitSpeed(((VideoPlayer) mo35941p()).getSpeedView());
    }

    /* renamed from: g */
    public void mo33098g(String str, Object... objArr) {
        Handler handler = this.f36543af;
        if (handler != null) {
            handler.removeCallbacks(this.f36544ag);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: h */
    public void mo33097h(String str, Object... objArr) {
        Handler handler = this.f36543af;
        if (handler != null) {
            handler.removeCallbacks(this.f36544ag);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: o */
    public void mo33090o(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.f36541ad;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
    }

    @Override // com.one.cucumber.video.AbstractC10819c
    /* renamed from: a */
    public void mo35474a(String str, Object... objArr) {
        parentInitSpeed(((VideoPlayer) mo35941p().getCurrentPlayer()).getSpeedView());
    }

    /* renamed from: b */
    public void mo35469b(String str, Object... objArr) {
        Runnable runnable;
        Handler handler = this.f36543af;
        if (handler != null && (runnable = this.f36544ag) != null) {
            handler.removeCallbacks(runnable);
        }
    }
}
