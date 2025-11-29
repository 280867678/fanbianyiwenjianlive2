package com.seven.movie.home.mvp.p080ui.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.seven.movie.home.mvp.model.entity.rep.HomePageTabRep;
import com.seven.movie.home.mvp.p080ui.fragment.HomeContentFragment;
import com.seven.movie.home.mvp.p080ui.fragment.HomeLiveFragment;
import com.seven.movie.home.mvp.p080ui.view.IDispatch;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u000f\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\u0014\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018R!\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeVPAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;)V", "fragmentActivity", "Landroidx/fragment/app/FragmentActivity;", "(Landroidx/fragment/app/FragmentActivity;)V", "listFragment", "Ljava/util/ArrayList;", "Lcom/seven/movie/home/mvp/ui/view/IDispatch;", "Lkotlin/collections/ArrayList;", "getListFragment", "()Ljava/util/ArrayList;", "createFragment", "Landroidx/fragment/app/Fragment;", "position", "", "getItemCount", "initData", "", "data", "", "Lcom/seven/movie/home/mvp/model/entity/rep/HomePageTabRep;", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.adapter.NewerHomeVPAdapter */
/* loaded from: classes12.dex */
public final class NewerHomeVPAdapter extends FragmentStateAdapter {
    @NotNull
    private final ArrayList<IDispatch> listFragment = new ArrayList<>();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewerHomeVPAdapter(@NotNull FragmentManager fragmentManager, @NotNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewerHomeVPAdapter(@NotNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
    }

    @NotNull
    public final ArrayList<IDispatch> getListFragment() {
        return this.listFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.listFragment.size();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NotNull
    public Fragment createFragment(int i) {
        return this.listFragment.get(i).provideFragment();
    }

    public final void initData(@NotNull List<HomePageTabRep> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.listFragment.clear();
        for (HomePageTabRep homePageTabRep : data) {
            if (homePageTabRep.isLivePage()) {
                this.listFragment.add(HomeLiveFragment.Companion.newInstance());
            } else {
                this.listFragment.add(HomeContentFragment.Companion.newInstance(homePageTabRep));
            }
        }
        notifyDataSetChanged();
    }
}
