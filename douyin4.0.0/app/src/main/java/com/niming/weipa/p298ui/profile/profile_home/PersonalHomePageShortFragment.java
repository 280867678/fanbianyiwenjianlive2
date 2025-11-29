package com.niming.weipa.p298ui.profile.profile_home;

import android.os.Bundle;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.hot_video.activity.VideoListActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.profile.profile_home.g */
/* loaded from: classes2.dex */
public class PersonalHomePageShortFragment extends BaseShortVideoFragment {
    /* renamed from: b */
    static /* synthetic */ int m8016b(PersonalHomePageShortFragment gVar) {
        int i = gVar.f29122h;
        gVar.f29122h = i - 1;
        return i;
    }

    /* renamed from: b */
    public static PersonalHomePageShortFragment m8015b(String str) {
        Bundle bundle = new Bundle();
        PersonalHomePageShortFragment gVar = new PersonalHomePageShortFragment();
        bundle.putString("targetId", str);
        gVar.setArguments(bundle);
        return gVar;
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: s */
    protected void mo8014s() {
        HttpHelper2.m11293a().m11240c(this.f29122h, this.f31425l, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.profile_home.g.1
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List<VideoInfo2> b = JSONUtil.m12168b(result.getDataStr("data"), VideoInfo2.class);
                    if (b != null) {
                        for (VideoInfo2 videoInfo2 : b) {
                            videoInfo2.setHiddenAvatar(true);
                        }
                        if (PersonalHomePageShortFragment.this.f29122h == 1) {
                            PersonalHomePageShortFragment.this.f31424k.replaceAll(b);
                        } else {
                            PersonalHomePageShortFragment.this.f31424k.addAll(b);
                            if (ObjectUtils.m30709a((Collection) b)) {
                                PersonalHomePageShortFragment.m8016b(PersonalHomePageShortFragment.this);
                            }
                        }
                    } else {
                        return;
                    }
                }
                PersonalHomePageShortFragment.this.setStatusComplete();
                if (PersonalHomePageShortFragment.this.refreshLayout != null) {
                    PersonalHomePageShortFragment.this.refreshLayout.mo5826q();
                    PersonalHomePageShortFragment.this.refreshLayout.mo5828p();
                }
            }
        });
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: a */
    protected void mo8018a(int i, int i2, int i3) {
        VideoListActivity.m9147f(this.f28719c, (ArrayList) this.f31424k.getData(), i, this.f29122h + 1);
    }
}
