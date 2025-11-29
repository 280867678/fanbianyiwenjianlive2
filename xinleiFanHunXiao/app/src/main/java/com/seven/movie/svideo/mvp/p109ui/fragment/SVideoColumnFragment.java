package com.seven.movie.svideo.mvp.p109ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.adapter.multi.MultiTypePoster;
import com.seven.movie.common.adapter.multi.MultiTypePosterHelper;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.svideo.C5609R;
import com.seven.movie.svideo.mvp.contract.SVideoColumnContract;
import com.seven.movie.svideo.mvp.presenter.SVideoColumnPresenter;
import com.seven.movie.svideo.p108di.component.DaggerSVideoColumnComponent;
import java.util.List;
import org.simple.eventbus.Subscriber;

/* renamed from: com.seven.movie.svideo.mvp.ui.fragment.SVideoColumnFragment */
/* loaded from: classes.dex */
public class SVideoColumnFragment extends HLWBasePageFragment<SVideoColumnPresenter> implements SVideoColumnContract.View {
    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static SVideoColumnFragment newInstance() {
        SVideoColumnFragment sVideoColumnFragment = new SVideoColumnFragment();
        sVideoColumnFragment.setArguments(new Bundle());
        return sVideoColumnFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerSVideoColumnComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5609R.C5616layout.fragment_svideo_column, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        super.initRecyclerView();
        final GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 12);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.seven.movie.svideo.mvp.ui.fragment.SVideoColumnFragment.1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i) {
                List data;
                MultiTypePoster multiTypePoster;
                PosterInfo posterMovie;
                int spanCount = ((GridLayoutManager) gridLayoutManager).getSpanCount();
                if (((HLWBasePageFragment) SVideoColumnFragment.this).mAdapter == null || (data = ((HLWBasePageFragment) SVideoColumnFragment.this).mAdapter.getData()) == null || data.size() == 0 || (multiTypePoster = (MultiTypePoster) data.get(i)) == null) {
                    return spanCount;
                }
                int posterType = multiTypePoster.getPosterType();
                if (posterType == 4) {
                    return MultiTypePosterHelper.getAvatarArrangement();
                }
                return (posterType == 3 && (posterMovie = multiTypePoster.getPosterMovie()) != null) ? MultiTypePosterHelper.getFilmArrangement(MultiTypePosterHelper.convertPosterType(posterMovie.getCoverType())) : spanCount;
            }
        });
        this.ptrRecyclerView.configRecyclerView(gridLayoutManager);
        this.ptrRecyclerView.clipPaddingTop(16);
    }

    @Subscriber(tag = EventBusHub.MAIN.SCROLL_TOP_SVIDEO)
    public void scrollTop(int i) {
        if (this.sUserVisibleHint) {
            this.ptrRecyclerView.scrollToPosition(i);
        }
    }
}
