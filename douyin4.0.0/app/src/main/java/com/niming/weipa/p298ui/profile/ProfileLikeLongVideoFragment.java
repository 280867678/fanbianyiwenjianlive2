package com.niming.weipa.p298ui.profile;

import android.os.Bundle;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.ProfileAdapterChangeEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment;
import com.niming.weipa.utils.FireBaseUtil;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: com.niming.weipa.ui.profile.h */
/* loaded from: classes2.dex */
public class ProfileLikeLongVideoFragment extends BaseLongVideoFragment {
    /* renamed from: e */
    static /* synthetic */ int m8252e(ProfileLikeLongVideoFragment hVar) {
        int i = hVar.f29122h;
        hVar.f29122h = i - 1;
        return i;
    }

    /* renamed from: t */
    public static ProfileLikeLongVideoFragment m8251t() {
        Bundle bundle = new Bundle();
        ProfileLikeLongVideoFragment hVar = new ProfileLikeLongVideoFragment();
        hVar.setArguments(bundle);
        return hVar;
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: s */
    protected void mo7385s() {
        HttpHelper2.m11293a().m11187k(this.f29122h, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.h.1
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                    if (b != null && ProfileLikeLongVideoFragment.this.f31412k != null) {
                        if (ProfileLikeLongVideoFragment.this.f29122h == 1) {
                            ProfileLikeLongVideoFragment.this.f31412k.replaceAll(b);
                        } else {
                            ProfileLikeLongVideoFragment.this.f31412k.addAll(b);
                            if (ObjectUtils.m30709a((Collection) b)) {
                                ProfileLikeLongVideoFragment.m8252e(ProfileLikeLongVideoFragment.this);
                            }
                        }
                    } else {
                        return;
                    }
                }
                ProfileLikeLongVideoFragment.this.setStatusComplete();
                if (ProfileLikeLongVideoFragment.this.refreshLayout != null) {
                    ProfileLikeLongVideoFragment.this.refreshLayout.mo5826q();
                    ProfileLikeLongVideoFragment.this.refreshLayout.mo5828p();
                }
            }
        });
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: a */
    protected void mo7227a(int i, int i2, int i3) {
        FireBaseUtil.m6459a().m6456a("我的-点击 喜欢-长视频 进入长视频播放界面");
        VideoDetailActivity.f29995c.m10230a(getContext(), (VideoInfo2) this.f31412k.getData().get(i), 0);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m8257a(ProfileAdapterChangeEvent profileAdapterChangeEvent) {
        if (profileAdapterChangeEvent.getIndex() == 1 && profileAdapterChangeEvent.getLike().booleanValue()) {
            mo7385s();
        }
    }
}
