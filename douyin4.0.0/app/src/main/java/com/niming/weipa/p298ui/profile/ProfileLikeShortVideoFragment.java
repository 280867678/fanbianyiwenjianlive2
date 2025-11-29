package com.niming.weipa.p298ui.profile;

import android.os.Bundle;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.ProfileAdapterChangeEvent;
import com.niming.weipa.model.RefreshEvent;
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

/* renamed from: com.niming.weipa.ui.profile.m */
/* loaded from: classes2.dex */
public class ProfileLikeShortVideoFragment extends BaseShortVideoFragment {
    /* renamed from: e */
    static /* synthetic */ int m8202e(ProfileLikeShortVideoFragment mVar) {
        int i = mVar.f29122h;
        mVar.f29122h = i - 1;
        return i;
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: s */
    protected void mo8014s() {
        HttpHelper2.m11293a().m11191j(this.f29122h, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.m.1
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                    if (b != null && ProfileLikeShortVideoFragment.this.f31424k != null) {
                        if (ProfileLikeShortVideoFragment.this.f29122h == 1) {
                            ProfileLikeShortVideoFragment.this.f31424k.replaceAll(b);
                        } else {
                            ProfileLikeShortVideoFragment.this.f31424k.addAll(b);
                            if (ObjectUtils.m30709a((Collection) b)) {
                                ProfileLikeShortVideoFragment.m8202e(ProfileLikeShortVideoFragment.this);
                            }
                        }
                    } else {
                        return;
                    }
                }
                ProfileLikeShortVideoFragment.this.setStatusComplete();
                if (ProfileLikeShortVideoFragment.this.refreshLayout != null) {
                    ProfileLikeShortVideoFragment.this.refreshLayout.mo5826q();
                    ProfileLikeShortVideoFragment.this.refreshLayout.mo5828p();
                }
            }
        });
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: a */
    protected void mo8018a(int i, int i2, int i3) {
        FireBaseUtil.m6459a().m6456a("我的-点击 喜欢-短视频 进入次级视频");
        VideoListActivity.m9150c(this.f28719c, (ArrayList) this.f31424k.getData(), i, this.f29122h + 1);
    }

    /* renamed from: t */
    public static ProfileLikeShortVideoFragment m8201t() {
        Bundle bundle = new Bundle();
        ProfileLikeShortVideoFragment mVar = new ProfileLikeShortVideoFragment();
        mVar.setArguments(bundle);
        return mVar;
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment
    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void mo8164a(RefreshEvent refreshEvent) {
        if (refreshEvent.isCode(6)) {
            if (this.f31424k != null) {
                VideoInfo2 videoInfo2 = (VideoInfo2) refreshEvent.getData();
                VideoInfo2 videoInfo22 = null;
                for (T t : this.f31424k.getData()) {
                    if (t.getId() == videoInfo2.getId()) {
                        videoInfo22 = t;
                    }
                }
                this.f31424k.remove((BaseEmptyAdapter) videoInfo22);
                this.f31424k.replaceAll(this.f31424k.getData());
            }
        } else if (refreshEvent.isCode(7) && this.f31424k != null) {
            VideoInfo2 videoInfo23 = (VideoInfo2) refreshEvent.getData();
            for (T t2 : this.f31424k.getData()) {
                if (t2.getId() == videoInfo23.getId()) {
                    return;
                }
            }
            this.f31424k.insert(0, videoInfo23);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m8207a(ProfileAdapterChangeEvent profileAdapterChangeEvent) {
        if (profileAdapterChangeEvent.getIndex() == 0 && profileAdapterChangeEvent.getLike().booleanValue()) {
            mo8014s();
        }
    }
}
