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

/* renamed from: com.niming.weipa.ui.profile.g */
/* loaded from: classes2.dex */
public class ProfileLikeLongVideoFragment extends BaseLongVideoFragment {
    /* renamed from: e */
    static /* synthetic */ int m7389e(ProfileLikeLongVideoFragment gVar) {
        int i = gVar.f26886h;
        gVar.f26886h = i - 1;
        return i;
    }

    /* renamed from: v */
    public static ProfileLikeLongVideoFragment m7388v() {
        Bundle bundle = new Bundle();
        ProfileLikeLongVideoFragment gVar = new ProfileLikeLongVideoFragment();
        gVar.setArguments(bundle);
        return gVar;
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: s */
    protected void mo7047s() {
        HttpHelper2.m8877a().m8835f(this.f26886h, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.g.1
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getData(), VideoInfo2.class);
                    if (b != null && ProfileLikeLongVideoFragment.this.f28298k != null) {
                        if (ProfileLikeLongVideoFragment.this.f26886h == 1) {
                            ProfileLikeLongVideoFragment.this.f28298k.replaceAll(b);
                        } else {
                            ProfileLikeLongVideoFragment.this.f28298k.addAll(b);
                            if (ObjectUtils.m27083a((Collection) b)) {
                                ProfileLikeLongVideoFragment.m7389e(ProfileLikeLongVideoFragment.this);
                            }
                        }
                    } else {
                        return;
                    }
                }
                ProfileLikeLongVideoFragment.this.setStatusComplete();
                if (ProfileLikeLongVideoFragment.this.refreshLayout != null) {
                    ProfileLikeLongVideoFragment.this.refreshLayout.mo5905q();
                    ProfileLikeLongVideoFragment.this.refreshLayout.mo5907p();
                }
            }
        });
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: a */
    protected void mo6939a(int i, int i2, int i3) {
        FireBaseUtil.m6407a().m6404a("我的-点击 喜欢-长视频 进入长视频播放界面");
        VideoDetailActivity.f27502c.m8349a(getContext(), (VideoInfo2) this.f28298k.getData().get(i));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m7394a(ProfileAdapterChangeEvent profileAdapterChangeEvent) {
        if (profileAdapterChangeEvent.getIndex() == 1 && profileAdapterChangeEvent.getLike().booleanValue()) {
            mo7047s();
        }
    }
}
