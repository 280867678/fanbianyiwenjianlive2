package com.niming.weipa.p274ui.profile;

import android.os.Bundle;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.ProfileAdapterChangeEvent;
import com.niming.weipa.model.RefreshEvent;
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

/* renamed from: com.niming.weipa.ui.profile.j */
/* loaded from: classes2.dex */
public class ProfileLikeShortVideoFragment extends BaseShortVideoFragment {
    /* renamed from: e */
    static /* synthetic */ int m7368e(ProfileLikeShortVideoFragment jVar) {
        int i = jVar.f26886h;
        jVar.f26886h = i - 1;
        return i;
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: s */
    protected void mo7215s() {
        HttpHelper2.m8877a().m8839e(this.f26886h, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.j.1
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getData(), VideoInfo2.class);
                    if (b != null && ProfileLikeShortVideoFragment.this.f28310k != null) {
                        if (ProfileLikeShortVideoFragment.this.f26886h == 1) {
                            ProfileLikeShortVideoFragment.this.f28310k.replaceAll(b);
                        } else {
                            ProfileLikeShortVideoFragment.this.f28310k.addAll(b);
                            if (ObjectUtils.m27083a((Collection) b)) {
                                ProfileLikeShortVideoFragment.m7368e(ProfileLikeShortVideoFragment.this);
                            }
                        }
                    } else {
                        return;
                    }
                }
                ProfileLikeShortVideoFragment.this.setStatusComplete();
                if (ProfileLikeShortVideoFragment.this.refreshLayout != null) {
                    ProfileLikeShortVideoFragment.this.refreshLayout.mo5905q();
                    ProfileLikeShortVideoFragment.this.refreshLayout.mo5907p();
                }
            }
        });
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: a */
    protected void mo7219a(int i, int i2, int i3) {
        FireBaseUtil.m6407a().m6404a("我的-点击 喜欢-短视频 进入次级视频");
        VideoListActivity.m8038b(this.f26512c, (ArrayList) this.f28310k.getData(), i, this.f26886h + 1);
    }

    /* renamed from: t */
    public static ProfileLikeShortVideoFragment m7367t() {
        Bundle bundle = new Bundle();
        ProfileLikeShortVideoFragment jVar = new ProfileLikeShortVideoFragment();
        jVar.setArguments(bundle);
        return jVar;
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseShortVideoFragment
    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void mo7332a(RefreshEvent refreshEvent) {
        if (refreshEvent.isCode(6)) {
            if (this.f28310k != null) {
                VideoInfo2 videoInfo2 = (VideoInfo2) refreshEvent.getData();
                VideoInfo2 videoInfo22 = null;
                for (T t : this.f28310k.getData()) {
                    if (t.getId() == videoInfo2.getId()) {
                        videoInfo22 = t;
                    }
                }
                this.f28310k.remove((BaseEmptyAdapter) videoInfo22);
                this.f28310k.replaceAll(this.f28310k.getData());
            }
        } else if (refreshEvent.isCode(7) && this.f28310k != null) {
            VideoInfo2 videoInfo23 = (VideoInfo2) refreshEvent.getData();
            for (T t2 : this.f28310k.getData()) {
                if (t2.getId() == videoInfo23.getId()) {
                    return;
                }
            }
            this.f28310k.insert(0, videoInfo23);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m7373a(ProfileAdapterChangeEvent profileAdapterChangeEvent) {
        if (profileAdapterChangeEvent.getIndex() == 0 && profileAdapterChangeEvent.getLike().booleanValue()) {
            mo7215s();
        }
    }
}
