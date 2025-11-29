package com.seven.movie.home.mvp.ui.adapter;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.home.R;
import com.seven.movie.home.mvp.model.entity.rep.HomePageTabRep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0014J\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeRVAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/home/mvp/model/entity/rep/HomePageTabRep;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "selectPosition", "", "viewPager2", "Landroidx/viewpager2/widget/ViewPager2;", "vpAdapter", "Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeVPAdapter;", "convert", "", "viewHolder", "model", "setupViewPager", "viewPager", "PageCallBack", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class NewerHomeRVAdapter extends HLWBaseAdapter<HomePageTabRep, HLWBaseViewHolder> {
    private int selectPosition;
    private ViewPager2 viewPager2;
    private NewerHomeVPAdapter vpAdapter;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeRVAdapter$PageCallBack;", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "(Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeRVAdapter;)V", "onPageSelected", "", "position", "", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public final class PageCallBack extends OnPageChangeCallback {
        public void onPageSelected(int i) {
            NewerHomeRVAdapter.this.selectPosition = i;
            NewerHomeRVAdapter.this.notifyDataSetChanged();
        }
    }

    public NewerHomeRVAdapter() {
        super(R.layout.item_home_tab);
    }

    public static final /* synthetic */ ViewPager2 access$getViewPager2$p(NewerHomeRVAdapter newerHomeRVAdapter) {
        newerHomeRVAdapter = newerHomeRVAdapter.viewPager2;
        if (newerHomeRVAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager2");
        }
        return newerHomeRVAdapter;
    }

    public static final /* synthetic */ NewerHomeVPAdapter access$getVpAdapter$p(NewerHomeRVAdapter newerHomeRVAdapter) {
        newerHomeRVAdapter = newerHomeRVAdapter.vpAdapter;
        if (newerHomeRVAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpAdapter");
        }
        return newerHomeRVAdapter;
    }

    protected void convert(@NotNull HLWBaseViewHolder hLWBaseViewHolder, @NotNull HomePageTabRep homePageTabRep) {
        Intrinsics.checkNotNullParameter(hLWBaseViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(homePageTabRep, "model");
        int layoutPosition = hLWBaseViewHolder.getLayoutPosition();
        Object obj = this.selectPosition == layoutPosition ? 1 : null;
        ImageView imageView = (ImageView) hLWBaseViewHolder.getView(R.id.iv_item_tab);
        String bgImgSelect = obj != null ? homePageTabRep.getBgImgSelect() : homePageTabRep.getBgImg();
        HImageConfig hImageConfig = new HImageConfig(this.mContext);
        hImageConfig.providerPlaceholderPosterVertical();
        hImageConfig.preLoadImg(obj != null ? homePageTabRep.getBgImg() : homePageTabRep.getBgImgSelect());
        if (bgImgSelect != null) {
            hImageConfig.loadAutoImgSize(imageView, bgImgSelect, new View[0]);
        }
        imageView.setOnClickListener(new NewerHomeRVAdapter$convert$2(this, layoutPosition));
    }

    public final void setupViewPager(@NotNull ViewPager2 viewPager2) {
        Intrinsics.checkNotNullParameter(viewPager2, "viewPager");
        if (viewPager2.getAdapter() != null) {
            this.viewPager2 = viewPager2;
            Adapter adapter = viewPager2.getAdapter();
            if (adapter == null) {
                return;
            }
            if (adapter != null) {
                this.vpAdapter = (NewerHomeVPAdapter) adapter;
                viewPager2.registerOnPageChangeCallback(new PageCallBack());
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.home.mvp.ui.adapter.NewerHomeVPAdapter");
        }
        throw new IllegalAccessException("error ");
    }
}
