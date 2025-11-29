package com.niming.weipa.p298ui.profile.profile_home;

import android.os.Bundle;
import android.view.View;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.profile.profile_home.f */
/* loaded from: classes2.dex */
public class PersonalHomePageLongFragment extends BaseLongVideoFragment {
    /* renamed from: b */
    static /* synthetic */ int m8020b(PersonalHomePageLongFragment fVar) {
        int i = fVar.f29122h;
        fVar.f29122h = i - 1;
        return i;
    }

    /* renamed from: b */
    public static PersonalHomePageLongFragment m8019b(String str) {
        Bundle bundle = new Bundle();
        PersonalHomePageLongFragment fVar = new PersonalHomePageLongFragment();
        bundle.putString("targetId", str);
        fVar.setArguments(bundle);
        return fVar;
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment, com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(View view) {
        super.mo6934a(view);
        mo7385s();
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: s */
    protected void mo7385s() {
        HttpHelper2.m11293a().m11254b(this.f29122h, this.f31413l, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.profile_home.f.1
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List<VideoInfo2> b = JSONUtil.m12168b(result.getDataStr("data"), VideoInfo2.class);
                    if (b != null) {
                        for (VideoInfo2 videoInfo2 : b) {
                            videoInfo2.setHiddenAvatar(true);
                        }
                        if (PersonalHomePageLongFragment.this.f29122h == 1) {
                            PersonalHomePageLongFragment.this.f31412k.replaceAll(b);
                        } else {
                            PersonalHomePageLongFragment.this.f31412k.addAll(b);
                            if (ObjectUtils.m30709a((Collection) b)) {
                                PersonalHomePageLongFragment.m8020b(PersonalHomePageLongFragment.this);
                            }
                        }
                    } else {
                        return;
                    }
                }
                PersonalHomePageLongFragment.this.setStatusComplete();
                if (PersonalHomePageLongFragment.this.refreshLayout != null) {
                    PersonalHomePageLongFragment.this.refreshLayout.mo5826q();
                    PersonalHomePageLongFragment.this.refreshLayout.mo5828p();
                }
            }
        });
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: a */
    protected void mo7227a(int i, int i2, int i3) {
        VideoDetailActivity.f29995c.m10230a(getContext(), (VideoInfo2) this.f31412k.getData().get(i), 0);
    }
}
