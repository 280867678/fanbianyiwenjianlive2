package com.seven.movie.community.mvp.p073ui.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.seven.movie.commonres.widget.tablayout.PagerAdapter2;
import com.seven.movie.community.mvp.p073ui.fragment.CommunityApplyMovieFragment;
import com.seven.movie.community.mvp.p073ui.fragment.CommunityPageFragment;
import com.seven.movie.community.mvp.p073ui.widget.listener.ICommunity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u000f\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fH\u0016J\b\u0010\u0019\u001a\u00020\fH\u0016J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\fH\u0016J\u0014\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u001eR\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR!\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/CommunityPageAdapter;", "Lcom/seven/movie/commonres/widget/tablayout/PagerAdapter2;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;)V", "fragmentActivity", "Landroidx/fragment/app/FragmentActivity;", "(Landroidx/fragment/app/FragmentActivity;)V", "fragmentMap", "", "", "Lcom/seven/movie/community/mvp/ui/widget/listener/ICommunity;", "getFragmentMap", "()Ljava/util/Map;", "list", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getList", "()Ljava/util/ArrayList;", "createFragment", "Landroidx/fragment/app/Fragment;", "position", "getItemCount", "getPageTitle", "initData", "", "pages", "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.adapter.CommunityPageAdapter */
/* loaded from: classes11.dex */
public final class CommunityPageAdapter extends PagerAdapter2 {
    @NotNull
    private final ArrayList<String> list = new ArrayList<>();
    @NotNull
    private final Map<Integer, ICommunity> fragmentMap = new HashMap();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunityPageAdapter(@NotNull FragmentManager fragmentManager, @NotNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
    }

    @NotNull
    public final ArrayList<String> getList() {
        return this.list;
    }

    @NotNull
    public final Map<Integer, ICommunity> getFragmentMap() {
        return this.fragmentMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunityPageAdapter(@NotNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
    }

    @Override // com.seven.movie.commonres.widget.tablayout.PagerAdapter2
    @NotNull
    public String getPageTitle(int i) {
        String str = this.list.get(i);
        Intrinsics.checkNotNullExpressionValue(str, "list[position]");
        return str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.list.size();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NotNull
    public Fragment createFragment(int i) {
        if (i == 4) {
            return new CommunityApplyMovieFragment();
        }
        CommunityPageFragment newInstance = CommunityPageFragment.Companion.newInstance(i);
        this.fragmentMap.put(Integer.valueOf(i), newInstance);
        return newInstance.provideFragment();
    }

    public final void initData(@NotNull List<String> pages) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        this.list.clear();
        this.list.addAll(pages);
        notifyDataSetChanged();
    }
}
