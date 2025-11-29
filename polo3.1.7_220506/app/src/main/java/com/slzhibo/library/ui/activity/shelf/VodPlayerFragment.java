package com.slzhibo.library.ui.activity.shelf;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.model.HJProductUrlEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener;
import com.slzhibo.library.utils.live.vod.widget.PlayerView;
import java.util.List;
import p067e.blankj.utilcode.util.BarUtils;
import p067e.slzhibo.library.ui.presenter.VodPlayerPresenter;
import p067e.slzhibo.library.ui.view.iview.IVodPlayerView;

/* renamed from: com.slzhibo.library.ui.activity.shelf.VodPlayerFragment */
/* loaded from: classes2.dex */
public class VodPlayerFragment extends BaseFragment<VodPlayerPresenter> implements IVodPlayerView {

    /* renamed from: b */
    public PlayerView f5647b;

    /* renamed from: c */
    public HJProductContentEntity f5648c;

    /* renamed from: com.slzhibo.library.ui.activity.shelf.VodPlayerFragment$a */
    /* loaded from: classes2.dex */
    public class C2242a implements OnPlayVodListener {
        public C2242a() {
        }

        @Override // com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener
        public void onLineUrlError() {
            VodPlayerFragment.this.showToast(R$string.fq_hj_can_not_play);
            if (VodPlayerFragment.this.f5648c.isOnlineTranscodingSucBoolean()) {
                ((VodPlayerPresenter) VodPlayerFragment.this.mPresenter).m3867a(VodPlayerFragment.this.f5648c.f4635id, true);
            }
        }

        @Override // com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener
        public void onProgressChange(int i) {
        }

        @Override // com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener
        public void onShowThumbnail(ImageView imageView) {
            if (VodPlayerFragment.this.f5648c.isOnlineTranscodingSucBoolean()) {
                GlideUtils.loadImage(VodPlayerFragment.this.mContext, imageView, VodPlayerFragment.this.f5648c.imgUrl, R$drawable.fq_hj_video_default_bg, true);
            } else {
                GlideUtils.loadLocalImage(VodPlayerFragment.this.mContext, imageView, VodPlayerFragment.this.f5648c.getUri() != null ? VodPlayerFragment.this.f5648c.getUri() : VodPlayerFragment.this.f5648c.path);
            }
        }

        @Override // com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener
        public void onSubmitReport(View view, String str) {
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IVodPlayerView
    /* renamed from: g */
    public void mo3163g() {
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f5648c = (HJProductContentEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_hj_simple_player_view_player;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IVodPlayerView
    /* renamed from: h */
    public void mo3162h() {
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        BarUtils.m10411a(this.mActivity, false);
        this.f5647b = new PlayerView(this.mActivity, this.mFragmentRootView, 0).setBottomTitle(TextUtils.isEmpty(this.f5648c.fileName) ? this.f5648c.displayName : this.f5648c.fileName).showThumbnail(new C2242a());
        if (this.f5648c.isOnlineTranscodingSucBoolean()) {
            ((VodPlayerPresenter) this.mPresenter).m3867a(this.f5648c.f4635id, false);
        } else {
            this.f5647b.setPlaySource(this.f5648c.path);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        PlayerView playerView = this.f5647b;
        if (playerView != null) {
            playerView.onDestroy();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.p001v4.app.Fragment
    public void onPause() {
        super.onPause();
        PlayerView playerView = this.f5647b;
        if (playerView != null) {
            playerView.onPause();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        PlayerView playerView = this.f5647b;
        if (playerView != null) {
            playerView.onResume();
        }
    }

    /* renamed from: q */
    public void m17094q() {
        PlayerView playerView = this.f5647b;
        if (playerView != null) {
            playerView.stopPlay();
        }
    }

    /* renamed from: a */
    public static VodPlayerFragment m17099a(HJProductContentEntity hJProductContentEntity) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, hJProductContentEntity);
        VodPlayerFragment vodPlayerFragment = new VodPlayerFragment();
        vodPlayerFragment.setArguments(bundle);
        return vodPlayerFragment;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IVodPlayerView
    /* renamed from: b */
    public void mo3164b(List<HJProductUrlEntity> list, boolean z) {
        this.f5647b.setPlaySource(list);
        if (z) {
            this.f5647b.startPlay();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public VodPlayerPresenter createPresenter() {
        return new VodPlayerPresenter(this.mContext, this);
    }
}
