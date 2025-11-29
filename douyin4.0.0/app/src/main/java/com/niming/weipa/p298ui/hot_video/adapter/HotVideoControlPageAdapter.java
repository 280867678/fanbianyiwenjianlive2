package com.niming.weipa.p298ui.hot_video.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.niming.weipa.model.VideoLoadModel2;
import com.niming.weipa.p298ui.hot_video.HotShortVideoFragment2;
import com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageFragment3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotVideoControlPageAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0010"}, m3940d2 = {"Lcom/niming/weipa/ui/hot_video/adapter/HotVideoControlPageAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "videoLoadModel", "Lcom/niming/weipa/model/VideoLoadModel2;", "(Landroidx/fragment/app/FragmentManager;Lcom/niming/weipa/model/VideoLoadModel2;)V", "getVideoLoadModel", "()Lcom/niming/weipa/model/VideoLoadModel2;", "setVideoLoadModel", "(Lcom/niming/weipa/model/VideoLoadModel2;)V", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.hot_video.a.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class HotVideoControlPageAdapter extends FragmentStatePagerAdapter {
    @NotNull

    /* renamed from: e */
    private VideoLoadModel2 f30667e;

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo6275b() {
        return 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotVideoControlPageAdapter(@NotNull FragmentManager fragmentManager, @NotNull VideoLoadModel2 videoLoadModel) {
        super(fragmentManager);
        Intrinsics.checkParameterIsNotNull(fragmentManager, "fragmentManager");
        Intrinsics.checkParameterIsNotNull(videoLoadModel, "videoLoadModel");
        this.f30667e = videoLoadModel;
    }

    /* renamed from: a */
    public final void m9172a(@NotNull VideoLoadModel2 videoLoadModel2) {
        Intrinsics.checkParameterIsNotNull(videoLoadModel2, "<set-?>");
        this.f30667e = videoLoadModel2;
    }

    @NotNull
    /* renamed from: d */
    public final VideoLoadModel2 m9171d() {
        return this.f30667e;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    @NotNull
    /* renamed from: a */
    public Fragment mo6675a(int i) {
        if (i == 0) {
            return HotShortVideoFragment2.f30746k.m9019a(this.f30667e);
        }
        return PersonalHomePageFragment3.C6117a.m8027a(PersonalHomePageFragment3.f31478j, null, true, 1, null);
    }
}
