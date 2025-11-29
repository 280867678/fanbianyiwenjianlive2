package com.seven.movie.actress.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.actress.R;
import com.seven.movie.actress.di.component.DaggerActressClassifyComponent;
import com.seven.movie.actress.di.module.ActressClassifyModule;
import com.seven.movie.actress.mvp.contract.ActressClassifyContract$View;
import com.seven.movie.actress.mvp.presenter.ActressClassifyPresenter;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.widget.filter.FilterLabelAdapter.ClickListener;
import com.seven.movie.commonres.widget.filter.FilterLabelView;
import com.seven.movie.player.mvp.model.entity.req.AvQueryBean;
import java.util.List;

@Route(path = "/actress/ActressClassifyFragment")
public class ActressClassifyFragment extends HLWBaseFragment<ActressClassifyPresenter> implements ActressClassifyContract$View {
    private static final int TYPE_SELECTION_AGE = 1;
    private static final int TYPE_SELECTION_CLASSIFY = 0;
    private static final int TYPE_SELECTION_CUP = 2;
    @BindView(2131427607)
    FilterLabelView flvMovieFilter;
    private ActressListFragment mListFragment;

    public void setData(@Nullable Object obj) {
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerActressClassifyComponent.builder().appComponent(appComponent).actressClassifyModule(new ActressClassifyModule(this)).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_actress_classify, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
        this.mListFragment = (ActressListFragment) getChildFragmentManager().findFragmentById(R.id.movie_list_fragment);
        AvQueryBean avQueryBean = new AvQueryBean();
        avQueryBean.setQueryType(Integer.valueOf(1));
        avQueryBean.setAgeRange(Integer.valueOf(0));
        avQueryBean.setCup("");
        this.mListFragment.setQuery(avQueryBean);
        this.flvMovieFilter.setOnTabClickListener(new ClickListener() {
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

    public void refreshTabDataSuccess(List<List<String>> list) {
        this.flvMovieFilter.setDataList(list);
    }
}
