package com.niming.weipa.p274ui.profile.profile_home;

import android.os.Bundle;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.hot_video.activity.VideoListActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.profile.profile_home.d */
/* loaded from: classes2.dex */
public class PersonalHomePageShortFragment extends BaseShortVideoFragment {
    /* renamed from: b */
    static /* synthetic */ int m7217b(PersonalHomePageShortFragment dVar) {
        int i = dVar.f26886h;
        dVar.f26886h = i - 1;
        return i;
    }

    /* renamed from: b */
    public static PersonalHomePageShortFragment m7216b(String str) {
        Bundle bundle = new Bundle();
        PersonalHomePageShortFragment dVar = new PersonalHomePageShortFragment();
        bundle.putString("targetId", str);
        dVar.setArguments(bundle);
        return dVar;
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: s */
    protected void mo7215s() {
        HttpHelper2.m8877a().m8849c(this.f26886h, this.f28311l, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.profile_home.d.1
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List<VideoInfo2> b = JSONUtil.m9778b(result.getDataStr("data"), VideoInfo2.class);
                    if (b != null) {
                        for (VideoInfo2 videoInfo2 : b) {
                            videoInfo2.setHiddenAvatar(true);
                        }
                        if (PersonalHomePageShortFragment.this.f26886h == 1) {
                            PersonalHomePageShortFragment.this.f28310k.replaceAll(b);
                        } else {
                            PersonalHomePageShortFragment.this.f28310k.addAll(b);
                            if (ObjectUtils.m27083a((Collection) b)) {
                                PersonalHomePageShortFragment.m7217b(PersonalHomePageShortFragment.this);
                            }
                        }
                    } else {
                        return;
                    }
                }
                PersonalHomePageShortFragment.this.setStatusComplete();
                if (PersonalHomePageShortFragment.this.refreshLayout != null) {
                    PersonalHomePageShortFragment.this.refreshLayout.mo5905q();
                    PersonalHomePageShortFragment.this.refreshLayout.mo5907p();
                }
            }
        });
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: a */
    protected void mo7219a(int i, int i2, int i3) {
        VideoListActivity.m8033e(this.f26512c, (ArrayList) this.f28310k.getData(), i, this.f26886h + 1);
    }
}
