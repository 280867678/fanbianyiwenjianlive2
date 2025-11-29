package com.niming.weipa.p274ui.profile.profile_home;

import android.os.Bundle;
import android.view.View;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.focus_on.activity.VideoDetailActivity;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.profile.profile_home.c */
/* loaded from: classes2.dex */
public class PersonalHomePageLongFragment extends BaseLongVideoFragment {
    /* renamed from: b */
    static /* synthetic */ int m7221b(PersonalHomePageLongFragment cVar) {
        int i = cVar.f26886h;
        cVar.f26886h = i - 1;
        return i;
    }

    /* renamed from: b */
    public static PersonalHomePageLongFragment m7220b(String str) {
        Bundle bundle = new Bundle();
        PersonalHomePageLongFragment cVar = new PersonalHomePageLongFragment();
        bundle.putString("targetId", str);
        cVar.setArguments(bundle);
        return cVar;
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment, com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        mo7047s();
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: s */
    protected void mo7047s() {
        HttpHelper2.m8877a().m8858b(this.f26886h, this.f28299l, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.profile_home.c.1
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List<VideoInfo2> b = JSONUtil.m9778b(result.getDataStr("data"), VideoInfo2.class);
                    if (b != null) {
                        for (VideoInfo2 videoInfo2 : b) {
                            videoInfo2.setHiddenAvatar(true);
                        }
                        if (PersonalHomePageLongFragment.this.f26886h == 1) {
                            PersonalHomePageLongFragment.this.f28298k.replaceAll(b);
                        } else {
                            PersonalHomePageLongFragment.this.f28298k.addAll(b);
                            if (ObjectUtils.m27083a((Collection) b)) {
                                PersonalHomePageLongFragment.m7221b(PersonalHomePageLongFragment.this);
                            }
                        }
                    } else {
                        return;
                    }
                }
                PersonalHomePageLongFragment.this.setStatusComplete();
                if (PersonalHomePageLongFragment.this.refreshLayout != null) {
                    PersonalHomePageLongFragment.this.refreshLayout.mo5905q();
                    PersonalHomePageLongFragment.this.refreshLayout.mo5907p();
                }
            }
        });
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: a */
    protected void mo6939a(int i, int i2, int i3) {
        VideoDetailActivity.f27502c.m8349a(getContext(), (VideoInfo2) this.f28298k.getData().get(i));
    }
}
