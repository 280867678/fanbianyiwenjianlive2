package com.niming.weipa.p298ui.profile;

import android.os.Bundle;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.ProfileAdapterChangeEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment;
import com.niming.weipa.utils.FireBaseUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: com.niming.weipa.ui.profile.f */
/* loaded from: classes2.dex */
public class ProfileBuyShortVideoFragment extends BaseShortVideoFragment {
    /* renamed from: e */
    static /* synthetic */ int m8274e(ProfileBuyShortVideoFragment fVar) {
        int i = fVar.f29122h;
        fVar.f29122h = i - 1;
        return i;
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: s */
    protected void mo8014s() {
        HttpHelper2.m11293a().m11181m(this.f29122h, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.f.1
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                    if (b != null && ProfileBuyShortVideoFragment.this.f31424k != null) {
                        if (ProfileBuyShortVideoFragment.this.f29122h == 1) {
                            ProfileBuyShortVideoFragment.this.f31424k.replaceAll(b);
                        } else {
                            ProfileBuyShortVideoFragment.this.f31424k.addAll(b);
                            if (ObjectUtils.m30709a((Collection) b)) {
                                ProfileBuyShortVideoFragment.m8274e(ProfileBuyShortVideoFragment.this);
                            }
                        }
                    } else {
                        return;
                    }
                }
                ProfileBuyShortVideoFragment.this.setStatusComplete();
                if (ProfileBuyShortVideoFragment.this.refreshLayout != null) {
                    ProfileBuyShortVideoFragment.this.refreshLayout.mo5826q();
                    ProfileBuyShortVideoFragment.this.refreshLayout.mo5828p();
                }
            }
        });
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: a */
    protected void mo8018a(int i, int i2, int i3) {
        FireBaseUtil.m6459a().m6456a("我的-点击 购买-短视频 进入次级播放界面");
        VideoListActivity.m9148e(this.f28719c, (ArrayList) this.f31424k.getData(), i, this.f29122h + 1);
    }

    /* renamed from: t */
    public static ProfileBuyShortVideoFragment m8273t() {
        Bundle bundle = new Bundle();
        ProfileBuyShortVideoFragment fVar = new ProfileBuyShortVideoFragment();
        fVar.setArguments(bundle);
        return fVar;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m8279a(ProfileAdapterChangeEvent profileAdapterChangeEvent) {
        if (profileAdapterChangeEvent.getIndex() == 0 && !profileAdapterChangeEvent.getLike().booleanValue()) {
            mo8014s();
        }
    }
}
