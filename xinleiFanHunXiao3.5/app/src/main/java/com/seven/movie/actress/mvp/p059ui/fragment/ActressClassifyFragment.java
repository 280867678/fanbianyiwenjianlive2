package com.seven.movie.actress.mvp.p059ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.actress.C3623R;
import com.seven.movie.actress.mvp.contract.ActressClassifyContract;
import com.seven.movie.actress.mvp.presenter.ActressClassifyPresenter;
import com.seven.movie.actress.p058di.component.DaggerActressClassifyComponent;
import com.seven.movie.actress.p058di.module.ActressClassifyModule;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.widget.filter.FilterLabelAdapter;
import com.seven.movie.commonres.widget.filter.FilterLabelView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.player.mvp.model.entity.req.AvQueryBean;
import java.util.List;

@Route(path = RouterHub.ACTRESS_CLASSIFY_FRAGMENT)
/* renamed from: com.seven.movie.actress.mvp.ui.fragment.ActressClassifyFragment */
/* loaded from: classes8.dex */
public class ActressClassifyFragment extends HLWBaseFragment<ActressClassifyPresenter> implements ActressClassifyContract.View {
    private static final int TYPE_SELECTION_AGE = 1;
    private static final int TYPE_SELECTION_CLASSIFY = 0;
    private static final int TYPE_SELECTION_CUP = 2;
    @BindView(2131427607)
    FilterLabelView flvMovieFilter;
    private ActressListFragment mListFragment;

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerActressClassifyComponent.builder().appComponent(appComponent).actressClassifyModule(new ActressClassifyModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C3623R.C3630layout.fragment_actress_classify, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        this.mListFragment = (ActressListFragment) getChildFragmentManager().findFragmentById(C3623R.C3628id.movie_list_fragment);
        AvQueryBean avQueryBean = new AvQueryBean();
        avQueryBean.setQueryType(1);
        avQueryBean.setAgeRange(0);
        avQueryBean.setCup("");
        this.mListFragment.setQuery(avQueryBean);
        this.flvMovieFilter.setOnTabClickListener(new FilterLabelAdapter.ClickListener() { // from class: com.seven.movie.actress.mvp.ui.fragment.ActressClassifyFragment.1
            @Override // com.seven.movie.commonres.widget.filter.FilterLabelAdapter.ClickListener
            public void onItemCLickListener(int i, int i2, String str) {
                if (i == 0) {
                    ActressClassifyFragment.this.mListFragment.setQueryType(Integer.valueOf(i2 + 1));
                } else if (i == 1) {
                    ActressClassifyFragment.this.mListFragment.setAgeRange(Integer.valueOf(i2));
                } else if (i == 2) {
                    if (i2 == 0) {
                        ActressClassifyFragment.this.mListFragment.setCup("");
                    } else {
                        ActressClassifyFragment.this.mListFragment.setCup(str);
                    }
                }
            }
        });
        ((ActressClassifyPresenter) this.mPresenter).refreshTabData(getActivity());
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressClassifyContract.View
    public void refreshTabDataSuccess(List<List<String>> list) {
        this.flvMovieFilter.setDataList(list);
    }
}
