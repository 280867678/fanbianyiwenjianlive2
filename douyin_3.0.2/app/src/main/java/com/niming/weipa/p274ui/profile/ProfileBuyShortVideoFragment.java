package com.niming.weipa.p274ui.profile;

import android.os.Bundle;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.ProfileAdapterChangeEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.p274ui.profile.profile_home.BaseShortVideoFragment;
import com.niming.weipa.utils.FireBaseUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: com.niming.weipa.ui.profile.e */
/* loaded from: classes2.dex */
public class ProfileBuyShortVideoFragment extends BaseShortVideoFragment {
    /* renamed from: e */
    static /* synthetic */ int m7410e(ProfileBuyShortVideoFragment eVar) {
        int i = eVar.f26886h;
        eVar.f26886h = i - 1;
        return i;
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: s */
    protected void mo7215s() {
        HttpHelper2.m8877a().m8827h(this.f26886h, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.e.1
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getData(), VideoInfo2.class);
                    if (b != null && ProfileBuyShortVideoFragment.this.f28310k != null) {
                        if (ProfileBuyShortVideoFragment.this.f26886h == 1) {
                            ProfileBuyShortVideoFragment.this.f28310k.replaceAll(b);
                        } else {
                            ProfileBuyShortVideoFragment.this.f28310k.addAll(b);
                            if (ObjectUtils.m27083a((Collection) b)) {
                                ProfileBuyShortVideoFragment.m7410e(ProfileBuyShortVideoFragment.this);
                            }
                        }
                    } else {
                        return;
                    }
                }
                ProfileBuyShortVideoFragment.this.setStatusComplete();
                if (ProfileBuyShortVideoFragment.this.refreshLayout != null) {
                    ProfileBuyShortVideoFragment.this.refreshLayout.mo5905q();
                    ProfileBuyShortVideoFragment.this.refreshLayout.mo5907p();
                }
            }
        });
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: a */
    protected void mo7219a(int i, int i2, int i3) {
        FireBaseUtil.m6407a().m6404a("我的-点击 购买-短视频 进入次级播放界面");
        VideoListActivity.m8034d(this.f26512c, (ArrayList) this.f28310k.getData(), i, this.f26886h + 1);
    }

    /* renamed from: t */
    public static ProfileBuyShortVideoFragment m7409t() {
        Bundle bundle = new Bundle();
        ProfileBuyShortVideoFragment eVar = new ProfileBuyShortVideoFragment();
        eVar.setArguments(bundle);
        return eVar;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m7415a(ProfileAdapterChangeEvent profileAdapterChangeEvent) {
        if (profileAdapterChangeEvent.getIndex() == 0 && !profileAdapterChangeEvent.getLike().booleanValue()) {
            mo7215s();
        }
    }
}
