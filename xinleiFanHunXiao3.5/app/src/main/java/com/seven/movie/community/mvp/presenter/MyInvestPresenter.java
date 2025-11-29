package com.seven.movie.community.mvp.presenter;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.community.mvp.contract.MyInvestContract;
import com.seven.movie.community.mvp.p073ui.fragment.OneDollarDatingFragment;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u001eH\u0002R*\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0013\"\u0004\b\u001c\u0010\u0015¨\u0006\""}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/MyInvestPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/MyInvestContract$Model;", "Lcom/seven/movie/community/mvp/contract/MyInvestContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/MyInvestContract$Model;Lcom/seven/movie/community/mvp/contract/MyInvestContract$View;)V", "fragments", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "Lkotlin/collections/ArrayList;", "getFragments", "()Ljava/util/ArrayList;", "setFragments", "(Ljava/util/ArrayList;)V", "status", "", "", "getStatus", "()Ljava/util/List;", "setStatus", "(Ljava/util/List;)V", "titles", "", "getTitles", "setTitles", "types", "getTypes", "setTypes", "init", "", "dataIntent", "Landroid/content/Intent;", "initFragment", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes11.dex */
public final class MyInvestPresenter extends HLWBasePresenter<MyInvestContract.Model, MyInvestContract.View> {
    @NotNull
    private ArrayList<Fragment> fragments = new ArrayList<>();
    @NotNull
    private List<Integer> status;
    @NotNull
    private List<String> titles;
    @NotNull
    private List<Integer> types;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MyInvestPresenter(@NotNull MyInvestContract.Model model, @NotNull MyInvestContract.View rootView) {
        super(model, rootView);
        List<String> listOf;
        List<Integer> listOf2;
        List<Integer> listOf3;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"进行中", "已结束", "已开奖", "已退款"});
        this.titles = listOf;
        listOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 3, 3, 3});
        this.types = listOf2;
        listOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1, 2, 3});
        this.status = listOf3;
    }

    @NotNull
    public final List<String> getTitles() {
        return this.titles;
    }

    public final void setTitles(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.titles = list;
    }

    @NotNull
    public final List<Integer> getTypes() {
        return this.types;
    }

    public final void setTypes(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.types = list;
    }

    @NotNull
    public final List<Integer> getStatus() {
        return this.status;
    }

    public final void setStatus(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.status = list;
    }

    @NotNull
    public final ArrayList<Fragment> getFragments() {
        return this.fragments;
    }

    public final void setFragments(@NotNull ArrayList<Fragment> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.fragments = arrayList;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        initFragment();
        ((MyInvestContract.View) this.mRootView).initViewPager(this.fragments, this.titles);
    }

    private final void initFragment() {
        for (Number number : this.status) {
            int intValue = number.intValue();
            OneDollarDatingFragment oneDollarDatingFragment = new OneDollarDatingFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", this.types.get(intValue).intValue());
            bundle.putInt(ApiConstant.DATA, intValue);
            bundle.putInt(ApiConstant.FROM, 2);
            oneDollarDatingFragment.setArguments(bundle);
            this.fragments.add(oneDollarDatingFragment);
        }
    }
}
