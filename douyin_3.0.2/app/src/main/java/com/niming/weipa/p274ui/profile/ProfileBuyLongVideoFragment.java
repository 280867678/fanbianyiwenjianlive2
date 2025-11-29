package com.niming.weipa.p274ui.profile;

import android.os.Bundle;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.ProfileAdapterChangeEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment;
import com.niming.weipa.utils.FireBaseUtil;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: com.niming.weipa.ui.profile.b */
/* loaded from: classes2.dex */
public class ProfileBuyLongVideoFragment extends BaseLongVideoFragment {
    /* renamed from: e */
    static /* synthetic */ int m7431e(ProfileBuyLongVideoFragment bVar) {
        int i = bVar.f26886h;
        bVar.f26886h = i - 1;
        return i;
    }

    /* renamed from: v */
    public static ProfileBuyLongVideoFragment m7430v() {
        Bundle bundle = new Bundle();
        ProfileBuyLongVideoFragment bVar = new ProfileBuyLongVideoFragment();
        bVar.setArguments(bundle);
        return bVar;
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: P_ */
    public void mo7346P_() {
        setStatusLoading(this.refreshLayout);
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: s */
    protected void mo7047s() {
        HttpHelper2.m8877a().m8823i(this.f26886h, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.b.1
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getData(), VideoInfo2.class);
                    if (b != null && ProfileBuyLongVideoFragment.this.f28298k != null) {
                        if (ProfileBuyLongVideoFragment.this.f26886h == 1) {
                            ProfileBuyLongVideoFragment.this.f28298k.replaceAll(b);
                        } else {
                            ProfileBuyLongVideoFragment.this.f28298k.addAll(b);
                            if (ObjectUtils.m27083a((Collection) b)) {
                                ProfileBuyLongVideoFragment.m7431e(ProfileBuyLongVideoFragment.this);
                            }
                        }
                    } else {
                        return;
                    }
                }
                ProfileBuyLongVideoFragment.this.setStatusComplete();
                if (ProfileBuyLongVideoFragment.this.refreshLayout != null) {
                    ProfileBuyLongVideoFragment.this.refreshLayout.mo5905q();
                    ProfileBuyLongVideoFragment.this.refreshLayout.mo5907p();
                }
            }
        });
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: a */
    protected void mo6939a(int i, int i2, int i3) {
        FireBaseUtil.m6407a().m6404a("我的-点击 购买-长视频 进入长视频播放界面");
        VideoDetailActivity.f27502c.m8349a(getContext(), (VideoInfo2) this.f28298k.getData().get(i));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m7436a(ProfileAdapterChangeEvent profileAdapterChangeEvent) {
        if (profileAdapterChangeEvent.getIndex() == 1 && !profileAdapterChangeEvent.getLike().booleanValue()) {
            mo7047s();
        }
    }
}
