package com.seven.movie.community.mvp.p073ui.adapter;

import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.community.bean.rep.CommunityTypeItem;
import com.seven.movie.community.C4334R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0014J\u0016\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/IndicatorAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/community/bean/rep/CommunityTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "selectPosition", "", "getSelectPosition", "()I", "setSelectPosition", "(I)V", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "getViewPager", "()Landroidx/viewpager/widget/ViewPager;", "setViewPager", "(Landroidx/viewpager/widget/ViewPager;)V", "convert", "", "holder", "p1", "setupViewPager", "PageCallBack", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.adapter.IndicatorAdapter */
/* loaded from: classes11.dex */
public final class IndicatorAdapter extends HLWBaseAdapter<CommunityTypeItem, HLWBaseViewHolder> {
    private int selectPosition;
    @Nullable
    private ViewPager viewPager;

    public IndicatorAdapter() {
        super(C4334R.C4341layout.item_indicator);
    }

    @Nullable
    public final ViewPager getViewPager() {
        return this.viewPager;
    }

    public final void setViewPager(@Nullable ViewPager viewPager) {
        this.viewPager = viewPager;
    }

    public final int getSelectPosition() {
        return this.selectPosition;
    }

    public final void setSelectPosition(int i) {
        this.selectPosition = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@NotNull HLWBaseViewHolder holder, @Nullable CommunityTypeItem communityTypeItem) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ImageView imageView = (ImageView) holder.getView(C4334R.C4339id.iv_indicator);
        if (imageView != null) {
            imageView.setImageResource(holder.getLayoutPosition() == this.selectPosition ? C4334R.C4338drawable.white_point : C4334R.C4338drawable.grey_point);
        }
    }

    public final void setupViewPager(@NotNull ViewPager viewPager, int i) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        if (viewPager.getAdapter() != null) {
            this.viewPager = viewPager;
            this.selectPosition = i;
            if (viewPager.getAdapter() != null) {
                viewPager.addOnPageChangeListener(new PageCallBack());
                return;
            }
            return;
        }
        throw new IllegalAccessException("error ");
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/IndicatorAdapter$PageCallBack;", "Landroidx/viewpager/widget/ViewPager$SimpleOnPageChangeListener;", "(Lcom/seven/movie/community/mvp/ui/adapter/IndicatorAdapter;)V", "onPageSelected", "", "position", "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.adapter.IndicatorAdapter$PageCallBack */
    /* loaded from: classes11.dex */
    public final class PageCallBack extends ViewPager.SimpleOnPageChangeListener {
        public PageCallBack() {
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            IndicatorAdapter.this.setSelectPosition(i);
            IndicatorAdapter.this.notifyDataSetChanged();
        }
    }
}
