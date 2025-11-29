package com.niming.weipa.p274ui.profile.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.blankj.utilcode.util.LogUtils;
import com.niming.weipa.p274ui.focus_on.ErrorFragment;
import com.niming.weipa.p274ui.profile.ProfileBuyLongVideoFragment;
import com.niming.weipa.p274ui.profile.ProfileBuyLouFengFragment;
import com.niming.weipa.p274ui.profile.ProfileBuyPrivatePhotoFragment;
import com.niming.weipa.p274ui.profile.ProfileBuyShortVideoFragment;
import com.niming.weipa.p274ui.profile.ProfileLikeLongVideoFragment;
import com.niming.weipa.p274ui.profile.ProfileLikeLouFengFragment;
import com.niming.weipa.p274ui.profile.ProfileLikePrivatePhotoFragment;
import com.niming.weipa.p274ui.profile.ProfileLikeShortVideoFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CommentViewpagerAdapter.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012H\u0016J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0015\u001a\u00020\u0012H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0018"}, m3936d2 = {"Lcom/niming/weipa/ui/profile/adapter/CommentViewpagerAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "isProfileLike", "", "tabTitle", "", "", "fm", "Landroidx/fragment/app/FragmentManager;", "(ZLjava/util/List;Landroidx/fragment/app/FragmentManager;)V", "()Z", "setProfileLike", "(Z)V", "getTabTitle", "()Ljava/util/List;", "setTabTitle", "(Ljava/util/List;)V", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "getPageTitle", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.a.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class CommentViewpagerAdapter extends FragmentStatePagerAdapter {

    /* renamed from: e */
    private boolean f28239e;
    @NotNull

    /* renamed from: f */
    private List<String> f28240f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentViewpagerAdapter(boolean z, @NotNull List<String> tabTitle, @Nullable FragmentManager gVar) {
        super(gVar);
        Intrinsics.checkParameterIsNotNull(tabTitle, "tabTitle");
        if (gVar == null) {
            Intrinsics.throwNpe();
        }
        this.f28239e = z;
        this.f28240f = tabTitle;
    }

    /* renamed from: a */
    public final void m7465a(@NotNull List<String> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f28240f = list;
    }

    /* renamed from: a */
    public final void m7464a(boolean z) {
        this.f28239e = z;
    }

    /* renamed from: d */
    public final boolean m7463d() {
        return this.f28239e;
    }

    @NotNull
    /* renamed from: e */
    public final List<String> m7462e() {
        return this.f28240f;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    @NotNull
    /* renamed from: a */
    public Fragment mo6500a(int i) {
        LogUtils.m27671b("position = " + i + " isProfileLike = " + this.f28239e);
        if (this.f28239e) {
            switch (i) {
                case 0:
                    ProfileLikeShortVideoFragment t = ProfileLikeShortVideoFragment.m7367t();
                    Intrinsics.checkExpressionValueIsNotNull(t, "ProfileLikeShortVideoFragment.newInstance()");
                    return t;
                case 1:
                    ProfileLikeLongVideoFragment v = ProfileLikeLongVideoFragment.m7388v();
                    Intrinsics.checkExpressionValueIsNotNull(v, "ProfileLikeLongVideoFragment.newInstance()");
                    return v;
                case 2:
                    return ProfileLikePrivatePhotoFragment.f28279j.m7374a();
                case 3:
                    return ProfileLikeLouFengFragment.f28276j.m7380a();
            }
        } else {
            switch (i) {
                case 0:
                    ProfileBuyShortVideoFragment t2 = ProfileBuyShortVideoFragment.m7409t();
                    Intrinsics.checkExpressionValueIsNotNull(t2, "ProfileBuyShortVideoFragment.newInstance()");
                    return t2;
                case 1:
                    ProfileBuyLongVideoFragment v2 = ProfileBuyLongVideoFragment.m7430v();
                    Intrinsics.checkExpressionValueIsNotNull(v2, "ProfileBuyLongVideoFragment.newInstance()");
                    return v2;
                case 2:
                    return ProfileBuyPrivatePhotoFragment.f28265j.m7416a();
                case 3:
                    return ProfileBuyLouFengFragment.f28262j.m7422a();
            }
        }
        return ErrorFragment.f27433j.m8480a();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo4051b() {
        return this.f28240f.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    /* renamed from: c */
    public CharSequence mo7095c(int i) {
        return this.f28240f.get(i);
    }
}
