package com.one.cucumber.p292ui.square.detail;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.request.RequestOptions;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AddressBean;
import com.one.cucumber.entity.SquareBean;
import com.one.cucumber.entity.SwitchVideoModel;
import com.one.cucumber.entity.event.ReleaseShortVideoStateEvent;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.video.AbstractC10532a;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10632am;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10676ba;
import com.one.cucumber.utils.C10700h;
import com.one.cucumber.utils.C10708m;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;
import com.one.cucumber.video.AbstractC10819c;
import com.one.cucumber.video.VideoPlayer;
import com.shuyu.gsyvideoplayer.C11665e;
import com.shuyu.gsyvideoplayer.p322a.C11633a;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11650g;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.Objects;

/* renamed from: com.one.cucumber.ui.square.detail.VideoDetailFragment */
/* loaded from: classes4.dex */
public class VideoDetailFragment extends BaseSquareDetailFragment implements AbstractC10819c {

    /* renamed from: a */
    protected OrientationUtils f34164a;

    /* renamed from: b */
    private VideoPlayer f34165b;

    /* renamed from: c */
    private TextView f34166c;

    /* renamed from: d */
    private boolean f34167d = false;

    /* renamed from: e */
    private int f34168e = 0;

    @Override // com.one.cucumber.video.AbstractC10819c
    /* renamed from: a */
    public void mo35474a(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: c */
    public void mo33102c(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: d */
    public void mo33101d(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: e */
    public void mo33100e(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: f */
    public void mo33099f(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: h */
    public void mo33097h(String str, Object... objArr) {
    }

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
    /* renamed from: n */
    public void mo33091n(String str, Object... objArr) {
    }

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

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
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

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: f */
    protected int mo37950f() {
        return C8607R.C8611layout.fragment_square_video_detail;
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: b */
    public void mo37964b(@AbstractC0209ag Bundle bundle) {
        super.mo37964b(bundle);
        C7741b.m43971f((Activity) Objects.requireNonNull(getActivity()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.p292ui.square.detail.BaseSquareDetailFragment, com.one.cucumber.base.BaseLazyFragment
    /* renamed from: g */
    public void mo37949g() {
        super.mo37949g();
        this.f34165b = (VideoPlayer) m41497c(C8607R.C8610id.video_player);
        this.f34166c = (TextView) m41497c(C8607R.C8610id.tv_content);
        int i = getResources().getDisplayMetrics().widthPixels;
        ViewGroup.LayoutParams layoutParams = this.f34165b.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = (i * 9) / 16;
        this.f34165b.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.p292ui.square.detail.BaseSquareDetailFragment, com.one.cucumber.base.BaseLazyFragment
    /* renamed from: h */
    public void mo37948h() {
        super.mo37948h();
        this.f34165b.setLockClickListener(new AbstractC11650g() { // from class: com.one.cucumber.ui.square.detail.VideoDetailFragment.1
            @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11650g
            /* renamed from: a */
            public void mo33103a(View view, boolean z) {
                VideoDetailFragment.this.f34164a.setEnable(!z);
                VideoDetailFragment.this.f34165b.getCurrentPlayer().setRotateViewAuto(!z);
            }
        });
        this.f34165b.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.square.detail.VideoDetailFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoDetailFragment.this.onBackPressed(view);
            }
        });
        if (this.f34165b.getFullscreenButton() != null) {
            this.f34165b.getFullscreenButton().setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.square.detail.VideoDetailFragment.3
                @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                public void onSafeClick(View view) {
                    if (VideoDetailFragment.this.f34164a.getIsLand() != 1) {
                        VideoDetailFragment.this.f34164a.resolveByClick();
                    }
                    VideoDetailFragment.this.f34165b.startWindowFullscreen(VideoDetailFragment.this.getActivity(), true, true);
                }
            });
        }
        this.f34165b.setConfigurationChanged(new AbstractC10556h() { // from class: com.one.cucumber.ui.square.detail.VideoDetailFragment.4
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                boolean booleanValue = ((Boolean) obj).booleanValue();
                if (VideoDetailFragment.this.f34165b.getCurrentVideoHeight() <= VideoDetailFragment.this.f34165b.getCurrentVideoWidth()) {
                    VideoDetailFragment.this.f34164a.setEnable(true);
                    VideoDetailFragment.this.f34165b.setAutoFullWithSize(false);
                    VideoDetailFragment.this.f34167d = true;
                } else if (!booleanValue) {
                    VideoDetailFragment.this.f34164a.setEnable(false);
                    VideoDetailFragment.this.f34165b.setAutoFullWithSize(true);
                    VideoDetailFragment.this.f34167d = false;
                }
            }
        });
    }

    @Override // com.one.cucumber.p292ui.square.detail.BaseSquareDetailFragment, com.one.cucumber.base.BaseLazyFragment
    /* renamed from: k */
    public void mo37947k() {
        super.mo37947k();
        int i = this.f34168e;
        if (i == 1) {
            this.f34165b.getCurrentPlayer().getStartButton().callOnClick();
        } else if (i == 2) {
            this.f34165b.m35763p();
            this.f34165b.getCurrentPlayer().setStartAfterPrepared(true);
        } else if (i == 3 && !this.f34165b.getBackPlayerState()) {
            this.f34165b.setBackPlayerState(false);
            this.f34165b.getCurrentPlayer().getStartButton().callOnClick();
        }
        this.f34168e = 0;
    }

    @Override // com.one.cucumber.p292ui.square.detail.BaseSquareDetailFragment, com.one.cucumber.base.BaseLazyFragment
    /* renamed from: l */
    public void mo37946l() {
        super.mo37946l();
        if (this.f34165b.getCurrentPlayer().isPlaying()) {
            this.f34168e = 1;
            this.f34165b.getCurrentPlayer().getStartButton().callOnClick();
        } else if (this.f34165b.getCurrentPlayer().getCurrentState() == 3) {
            this.f34168e = 2;
            this.f34165b.setBackPlayerState(true);
        } else if (this.f34165b.getCurrentState() == 1) {
            this.f34168e = 3;
            this.f34165b.getCurrentPlayer().setStartAfterPrepared(false);
        }
    }

    @Override // com.one.cucumber.p292ui.square.detail.BaseSquareDetailFragment
    /* renamed from: a */
    protected void mo37995a(@AbstractC0208af SquareBean squareBean) {
        this.f34166c.setText(C10708m.m36146b(squareBean.getTitle()));
        EventBus.getDefault().post(new ReleaseShortVideoStateEvent(1));
        m37992b(squareBean);
    }

    @Override // android.support.p019v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f34167d) {
            this.f34165b.onConfigurationChanged(getActivity(), configuration, this.f34164a, true, true);
        }
    }

    @Override // com.one.cucumber.base.BaseLazyFragment, com.one.cucumber.base.AbstractC8853a
    /* renamed from: a */
    public boolean mo37996a() {
        if (!this.f34165b.getIsFullScreen() || this.f34164a.getScreenType() != 0) {
            return false;
        }
        this.f34164a.setScreenType(1);
        C11665e.m33029a(getContext());
        return true;
    }

    @Override // com.one.cucumber.base.BaseLazyFragment, android.support.p019v4.app.Fragment
    public void onDestroyView() {
        VideoPlayer videoPlayer = this.f34165b;
        if (videoPlayer != null) {
            videoPlayer.getCurrentPlayer().onVideoPause();
            this.f34165b.setVideoAllCallBack(null);
        }
        C11665e.m33025b();
        m37991b(false);
        super.onDestroyView();
    }

    /* renamed from: b */
    private void m37992b(@AbstractC0208af SquareBean squareBean) {
        GSYVideoType.setShowType(0);
        new C11633a().setCacheWithPlay(true).setIsTouchWiget(true).setRotateViewAuto(false).setRotateWithSystem(false).setLockLand(false).setShowFullAnimation(false).setFullHideStatusBar(true).setNeedLockFull(true).setVideoAllCallBack(this).setStartAfterPrepared(false).setPlayTag(m41493e()).setPlayPosition(1).build((StandardGSYVideoPlayer) this.f34165b);
        this.f34164a = new OrientationUtils(getActivity(), this.f34165b);
        AddressBean address = squareBean.getAddress();
        this.f34165b.setSquareVideo(true);
        this.f34165b.setSquareVideoHideDownload(5 == squareBean.getType());
        this.f34165b.setOnSquareVideoEventListener(new VideoPlayer.AbstractC10807a() { // from class: com.one.cucumber.ui.square.detail.VideoDetailFragment.5
            @Override // com.one.cucumber.video.VideoPlayer.AbstractC10807a
            /* renamed from: a */
            public void mo35737a() {
                VideoDetailFragment.this.m38054n();
            }
        });
        this.f34165b.setHideShareToTv(true);
        this.f34165b.setAutoFullWithSize(true);
        String str = C10708m.m36153a(squareBean.getCover()) ? squareBean.getCover().get(0) : "";
        ImageView imageView = new ImageView(getContext());
        this.f34165b.setThumbImageView(imageView);
        C8930b.m41335b(imageView, str, (RequestOptions) null);
        this.f34165b.m35845a(false);
        this.f34165b.m35757s();
        this.f34165b.setVideoVipFlagState(0);
        this.f34165b.setMovId(squareBean.getId());
        String f = C10633an.m36595a().m36566f(C8911g.f29065az);
        if (!TextUtils.isEmpty(f)) {
            this.f34165b.setWaterMarkUrl(f);
        }
        int a = C10700h.m36195a().m36192a(address);
        ArrayList<SwitchVideoModel> switchVideoModelList = SwitchVideoModel.getSwitchVideoModelList(address, C10632am.m36596a(C8915i.m41412c(a), C8915i.m41414b(a)));
        if (C10708m.m36153a(switchVideoModelList)) {
            this.f34165b.setClarity(switchVideoModelList, C10676ba.m36374a(switchVideoModelList, address, C10633an.m36595a().m36560j()));
            this.f34165b.getCurrentPlayer().setStartAfterPrepared(true);
            this.f34165b.m35765o();
        }
    }

    /* renamed from: b */
    private void m37991b(boolean z) {
        if (z) {
            AbstractC10532a.m36898b(getContext());
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.getWindow().addFlags(128);
                return;
            }
            return;
        }
        AbstractC10532a.m36900a();
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.getWindow().clearFlags(128);
        }
    }

    @Override // com.one.cucumber.video.AbstractC10819c
    /* renamed from: b */
    public void mo35469b(String str, Object... objArr) {
        m37991b(true);
    }

    @Override // com.one.cucumber.video.AbstractC10819c
    /* renamed from: a */
    public void mo35494a(int i, int i2) {
        m37991b(false);
        C10537c.m36880a(getContext(), m38052o().getId(), "", false, i, i2);
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: g */
    public void mo33098g(String str, Object... objArr) {
        m37991b(false);
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: i */
    public void mo33096i(String str, Object... objArr) {
        m37991b(true);
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: m */
    public void mo33092m(String str, Object... objArr) {
        m37991b(false);
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: o */
    public void mo33090o(String str, Object... objArr) {
        this.f34164a.backToProtVideo();
    }
}
