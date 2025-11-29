package com.niming.weipa.p298ui.focus_on.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.SearchIndexModel;
import com.niming.weipa.p298ui.focus_on.FindHotSearchFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FindSamplePagerAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0002\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0014\u001a\u00020\u0011H\u0016R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\r¨\u0006\u0017"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/FindSamplePagerAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "datas", "", "Lcom/niming/weipa/model/SearchIndexModel$TagBean;", "hotDatas", "Lcom/niming/weipa/model/SearchIndexModel$HotBean;", "(Landroidx/fragment/app/FragmentManager;Ljava/util/List;Ljava/util/List;)V", "getDatas", "()Ljava/util/List;", "setDatas", "(Ljava/util/List;)V", "getHotDatas", "setHotDatas", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "getPageTitle", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.adapter.g  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FindSamplePagerAdapter extends FragmentStatePagerAdapter {
    @NotNull

    /* renamed from: e */
    private List<? extends SearchIndexModel.TagBean> f30098e;
    @NotNull

    /* renamed from: f */
    private List<? extends SearchIndexModel.HotBean> f30099f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindSamplePagerAdapter(@NotNull FragmentManager fragmentManager, @NotNull List<? extends SearchIndexModel.TagBean> datas, @NotNull List<? extends SearchIndexModel.HotBean> hotDatas) {
        super(fragmentManager);
        Intrinsics.checkParameterIsNotNull(fragmentManager, "fragmentManager");
        Intrinsics.checkParameterIsNotNull(datas, "datas");
        Intrinsics.checkParameterIsNotNull(hotDatas, "hotDatas");
        this.f30098e = datas;
        this.f30099f = hotDatas;
    }

    /* renamed from: a */
    public final void m10102a(@NotNull List<? extends SearchIndexModel.TagBean> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f30098e = list;
    }

    /* renamed from: b */
    public final void m10101b(@NotNull List<? extends SearchIndexModel.HotBean> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f30099f = list;
    }

    @NotNull
    /* renamed from: d */
    public final List<SearchIndexModel.TagBean> m10100d() {
        return this.f30098e;
    }

    @NotNull
    /* renamed from: e */
    public final List<SearchIndexModel.HotBean> m10099e() {
        return this.f30099f;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo6275b() {
        return this.f30098e.size();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    @NotNull
    /* renamed from: a */
    public Fragment mo6675a(int i) {
        if (i != 0) {
            return FindHotSearchFragment.C5613a.m9919a(FindHotSearchFragment.f30198j, (SearchIndexModel.TagBean) this.f30098e.get(i), null, 2, null);
        }
        String a = JSONUtil.m12170a(this.f30099f);
        Intrinsics.checkExpressionValueIsNotNull(a, "JSONUtil.toJSONString(hotDatas)");
        return FindHotSearchFragment.f30198j.m9920a((SearchIndexModel.TagBean) this.f30098e.get(i), a);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    /* renamed from: c */
    public CharSequence mo6889c(int i) {
        return ((SearchIndexModel.TagBean) this.f30098e.get(i)).getTitle();
    }
}
