package com.seven.movie.home.mvp.p080ui.adapter;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.mvp.model.entity.rep.HomePageTabRep;
import com.seven.movie.home.mvp.p080ui.view.IDispatch;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0014J\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeRVAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/home/mvp/model/entity/rep/HomePageTabRep;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "selectPosition", "", "viewPager2", "Landroidx/viewpager2/widget/ViewPager2;", "vpAdapter", "Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeVPAdapter;", "convert", "", "viewHolder", "model", "setupViewPager", "viewPager", "PageCallBack", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.adapter.NewerHomeRVAdapter */
/* loaded from: classes12.dex */
public final class NewerHomeRVAdapter extends HLWBaseAdapter<HomePageTabRep, HLWBaseViewHolder> {
    private int selectPosition;
    private ViewPager2 viewPager2;
    private NewerHomeVPAdapter vpAdapter;

    public NewerHomeRVAdapter() {
        super(C4541R.C4548layout.item_home_tab);
    }

    public static final /* synthetic */ ViewPager2 access$getViewPager2$p(NewerHomeRVAdapter newerHomeRVAdapter) {
        ViewPager2 viewPager2 = newerHomeRVAdapter.viewPager2;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager2");
        }
        return viewPager2;
    }

    public static final /* synthetic */ NewerHomeVPAdapter access$getVpAdapter$p(NewerHomeRVAdapter newerHomeRVAdapter) {
        NewerHomeVPAdapter newerHomeVPAdapter = newerHomeRVAdapter.vpAdapter;
        if (newerHomeVPAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpAdapter");
        }
        return newerHomeVPAdapter;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@NotNull HLWBaseViewHolder viewHolder, @NotNull HomePageTabRep model) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(model, "model");
        final int layoutPosition = viewHolder.getLayoutPosition();
        boolean z = this.selectPosition == layoutPosition;
        ImageView imageView = (ImageView) viewHolder.getView(C4541R.C4546id.iv_item_tab);
        String bgImgSelect = z ? model.getBgImgSelect() : model.getBgImg();
        HImageConfig hImageConfig = new HImageConfig(this.mContext);
        hImageConfig.providerPlaceholderPosterVertical();
        hImageConfig.preLoadImg(z ? model.getBgImg() : model.getBgImgSelect());
        if (bgImgSelect != null) {
            hImageConfig.loadAutoImgSize(imageView, bgImgSelect, new View[0]);
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.home.mvp.ui.adapter.NewerHomeRVAdapter$convert$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i;
                int i2;
                NewerHomeVPAdapter access$getVpAdapter$p;
                ArrayList<IDispatch> listFragment;
                IDispatch iDispatch;
                i = NewerHomeRVAdapter.this.selectPosition;
                if (!(i == layoutPosition || (access$getVpAdapter$p = NewerHomeRVAdapter.access$getVpAdapter$p(NewerHomeRVAdapter.this)) == null || (listFragment = access$getVpAdapter$p.getListFragment()) == null || (iDispatch = listFragment.get(layoutPosition)) == null)) {
                    iDispatch.initPosition();
                }
                ViewPager2 access$getViewPager2$p = NewerHomeRVAdapter.access$getViewPager2$p(NewerHomeRVAdapter.this);
                int i3 = layoutPosition;
                i2 = NewerHomeRVAdapter.this.selectPosition;
                access$getViewPager2$p.setCurrentItem(i3, Math.abs(i2 - layoutPosition) < 3);
            }
        });
    }

    public final void setupViewPager(@NotNull ViewPager2 viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        if (viewPager.getAdapter() != null) {
            this.viewPager2 = viewPager;
            RecyclerView.Adapter adapter = viewPager.getAdapter();
            if (adapter == null) {
                return;
            }
            if (adapter != null) {
                this.vpAdapter = (NewerHomeVPAdapter) adapter;
                viewPager.registerOnPageChangeCallback(new PageCallBack());
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.home.mvp.ui.adapter.NewerHomeVPAdapter");
        }
        throw new IllegalAccessException("error ");
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeRVAdapter$PageCallBack;", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "(Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeRVAdapter;)V", "onPageSelected", "", "position", "", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.home.mvp.ui.adapter.NewerHomeRVAdapter$PageCallBack */
    /* loaded from: classes12.dex */
    public final class PageCallBack extends ViewPager2.OnPageChangeCallback {
        public PageCallBack() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i) {
            NewerHomeRVAdapter.this.selectPosition = i;
            NewerHomeRVAdapter.this.notifyDataSetChanged();
        }
    }
}
