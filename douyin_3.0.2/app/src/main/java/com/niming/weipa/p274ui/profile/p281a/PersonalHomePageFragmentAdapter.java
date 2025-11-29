package com.niming.weipa.p274ui.profile.p281a;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p274ui.profile.profile_home.PersonalHomePageLongFragment;
import com.niming.weipa.p274ui.profile.profile_home.PersonalHomePageShortFragment;

/* renamed from: com.niming.weipa.ui.profile.a.f */
/* loaded from: classes2.dex */
public class PersonalHomePageFragmentAdapter extends FragmentStatePagerAdapter {

    /* renamed from: e */
    private VideoInfo2 f28245e;

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo4051b() {
        return 2;
    }

    public PersonalHomePageFragmentAdapter(FragmentManager gVar, VideoInfo2 videoInfo2) {
        super(gVar);
        this.f28245e = videoInfo2;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    /* renamed from: a */
    public Fragment mo6500a(int i) {
        if (i == 0) {
            return PersonalHomePageShortFragment.m7216b(this.f28245e.getUser().getCode());
        }
        return PersonalHomePageLongFragment.m7220b(this.f28245e.getUser().getCode());
    }
}
