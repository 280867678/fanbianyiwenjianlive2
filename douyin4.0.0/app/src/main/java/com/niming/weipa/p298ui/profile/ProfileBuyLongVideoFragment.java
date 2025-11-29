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

/* renamed from: com.niming.weipa.ui.profile.b */
/* loaded from: classes2.dex */
public class ProfileBuyLongVideoFragment extends BaseLongVideoFragment {
    /* renamed from: e */
    static /* synthetic */ int m8296e(ProfileBuyLongVideoFragment bVar) {
        int i = bVar.f29122h;
        bVar.f29122h = i - 1;
        return i;
    }

    /* renamed from: t */
    public static ProfileBuyLongVideoFragment m8295t() {
        Bundle bundle = new Bundle();
        ProfileBuyLongVideoFragment bVar = new ProfileBuyLongVideoFragment();
        bVar.setArguments(bundle);
        return bVar;
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: P_ */
    public void mo8177P_() {
        setStatusLoading(this.refreshLayout);
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: s */
    protected void mo7385s() {
        HttpHelper2.m11293a().m11178n(this.f29122h, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.b.1
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                    if (b != null && ProfileBuyLongVideoFragment.this.f31412k != null) {
                        if (ProfileBuyLongVideoFragment.this.f29122h == 1) {
                            ProfileBuyLongVideoFragment.this.f31412k.replaceAll(b);
                        } else {
                            ProfileBuyLongVideoFragment.this.f31412k.addAll(b);
                            if (ObjectUtils.m30709a((Collection) b)) {
                                ProfileBuyLongVideoFragment.m8296e(ProfileBuyLongVideoFragment.this);
                            }
                        }
                    } else {
                        return;
                    }
                }
                ProfileBuyLongVideoFragment.this.setStatusComplete();
                if (ProfileBuyLongVideoFragment.this.refreshLayout != null) {
                    ProfileBuyLongVideoFragment.this.refreshLayout.mo5826q();
                    ProfileBuyLongVideoFragment.this.refreshLayout.mo5828p();
                }
            }
        });
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: a */
    protected void mo7227a(int i, int i2, int i3) {
        FireBaseUtil.m6459a().m6456a("我的-点击 购买-长视频 进入长视频播放界面");
        VideoDetailActivity.f29995c.m10230a(getContext(), (VideoInfo2) this.f31412k.getData().get(i), 0);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m8301a(ProfileAdapterChangeEvent profileAdapterChangeEvent) {
        if (profileAdapterChangeEvent.getIndex() == 1 && !profileAdapterChangeEvent.getLike().booleanValue()) {
            mo7385s();
        }
    }
}
