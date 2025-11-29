package com.seven.movie.search.mvp.ui.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.util.KeyboardUtils;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.SearchComponent;
import com.seven.movie.commonservice.operation.bean.SecondCollectEvent;
import com.seven.movie.commonservice.operation.service.OperationManager;
import com.seven.movie.search.R;
import com.seven.movie.search.di.component.DaggerSearchNewComponent;
import com.seven.movie.search.img.SelectImg;
import com.seven.movie.search.mvp.contract.SearchNewContract.View;
import com.seven.movie.search.mvp.presenter.SearchNewPresenter;
import com.seven.movie.search.mvp.ui.adapter.SearchContentAdapter;
import java.util.ArrayList;

@Route(path = "/search/SearchNewFragment")
public class SearchNewFragment extends HLWBaseFragment<SearchNewPresenter> implements View {
    private int SHOW_STATE = 1;
    @BindView(2131427627)
    ImageView ivCancel;
    @BindView(2131427641)
    ImageView ivImgSearch;
    private LinearLayoutManager linearLayoutManager;
    @BindView(2131427723)
    LinearLayout llFragment;
    @BindView(2131427515)
    EditText mEtSearch;
    @BindView(2131427933)
    RecyclerView rvList;
    private SearchContentAdapter searchContentAdapter;
    private Fragment targetFragment;
    private long time = 0;
    @BindView(2131428213)
    TextView tvSearch;

    protected boolean asActivity() {
        return true;
    }

    public Fragment getFragment() {
        return this;
    }

    public void setData(@Nullable Object obj) {
    }

    public static SearchNewFragment newInstance() {
        Fragment searchNewFragment = new SearchNewFragment();
        searchNewFragment.setArguments(new Bundle());
        return searchNewFragment;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerSearchNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public android.view.View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_search_new, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
        initLoadingView();
        initRecyclerView();
        initSearchView();
    }

    public void initSearchView() {
        this.mEtSearch.setOnEditorActionListener(new SearchNewFragment$1(this));
        this.mEtSearch.addTextChangedListener(new SearchNewFragment$2(this));
        this.ivImgSearch.setVisibility(RunEnv.getInstance().isKb() ? 8 : 0);
    }

    @OnClick({2131428213, 2131427627, 2131427624, 2131427641})
    public void onClick(android.view.View view) {
        view = view.getId();
        if (view == R.id.tv_search) {
            ((SearchNewPresenter) this.mPresenter).isActionSearch(3);
        } else if (view == R.id.iv_cancel) {
            ((SearchNewPresenter) this.mPresenter).setCancelOnClick();
        } else if (view == R.id.iv_back) {
            ((SearchNewPresenter) this.mPresenter).backOnClick();
        } else if (view == R.id.iv_img_search) {
            clearFoucusHideKeyBoard();
            OperationManager.getInstance().recordSecondLog(SecondCollectEvent.RECORD_TYPE_IMG_SEARCH);
            new SelectImg().chooseImg(getActivity(), new SearchNewFragment$3(this));
        }
    }

    private void selectImgSearch(String str) {
        ((SearchNewPresenter) this.mPresenter).isResult = false;
        this.targetFragment = (Fragment) ARouter.getInstance().build(SearchComponent.IMG_SEARCH_RESULT_FRAGMENT).navigation();
        Bundle bundle = new Bundle();
        bundle.putString(SearchComponent.ARGS_IMG_PATH, str);
        this.targetFragment.setArguments(bundle);
        getChildFragmentManager().beginTransaction().replace(R.id.ll_fragment, this.targetFragment).commitAllowingStateLoss();
    }

    public void changeSearchButtonText(int i) {
        this.SHOW_STATE = i;
    }

    public void showCancelText(boolean z) {
        this.ivCancel.setVisibility(z ? false : true);
    }

    public void onNewLeftTitleClick() {
        DeviceUtils.hideSoftKeyboard(getActivity(), this.mEtSearch);
        onLeftTitleClick();
    }

    public void clearFoucusHideKeyBoard() {
        this.mEtSearch.clearFocus();
        ((SearchNewPresenter) this.mPresenter).hideSoftInfut();
    }

    public void showSoftInput() {
        KeyboardUtils.showSoftInput(this.mEtSearch);
    }

    public void hideSoftInput() {
        DeviceUtils.hideSoftKeyboard(getActivity(), this.mEtSearch);
    }

    public String getSearchText() {
        return this.mEtSearch.getText().toString().trim();
    }

    public String getSearchHitText() {
        return this.mEtSearch.getHint().toString().trim();
    }

    public void showResultFragment(String str, FragmentTransaction fragmentTransaction, int i) {
        this.targetFragment = (Fragment) ARouter.getInstance().build(RouterHub.SEARCH_RESULT).navigation();
        Bundle bundle = new Bundle();
        bundle.putString(EventBusHub.SEARCH_TAG, str);
        bundle.putBoolean(EventBusHub.SEARCH_AS_ACTIVITY, false);
        bundle.putInt(EventBusHub.SEARCH_TYPE, i);
        bundle.putInt("type", ((SearchNewPresenter) this.mPresenter).getSearchType());
        this.targetFragment.setArguments(bundle);
        fragmentTransaction.replace(R.id.ll_fragment, this.targetFragment).commitAllowingStateLoss();
        clearFoucusHideKeyBoard();
    }

    public void setSearchText(String str) {
        this.mEtSearch.setText(str);
    }

    public void setSearchHotText(String str) {
        if (TextUtils.isEmpty(this.mEtSearch.getText().toString())) {
            this.mEtSearch.setHint(str);
        }
    }

    public void showContentView(boolean z) {
        int i = 8;
        this.llFragment.setVisibility(z ? 8 : 0);
        ViewGroup viewGroup = this.rvList;
        if (z) {
            i = 0;
        }
        viewGroup.setVisibility(i);
    }

    public boolean isShowContentView() {
        return this.rvList.getVisibility() == 0;
    }

    public void setDatas(ArrayList<String> arrayList) {
        this.searchContentAdapter.setNewData(arrayList);
    }

    public void setContentData(String str) {
        SearchContentAdapter searchContentAdapter = this.searchContentAdapter;
        if (searchContentAdapter != null) {
            searchContentAdapter.setContent(str);
        }
    }

    public void showNewLoading() {
        this.loadingDialog.showDialog();
    }

    public void hiddenNewLoading() {
        this.loadingDialog.hiddenDialog();
    }

    public void initShowSoftInput() {
        this.mEtSearch.requestFocus();
        ((SearchNewPresenter) this.mPresenter).showSoftInput();
        this.mEtSearch.setHint(Values.getInstance().getSearchInputTips());
    }

    public void initRecyclerView() {
        this.linearLayoutManager = new LinearLayoutManager(getActivity());
        this.rvList.setLayoutManager(this.linearLayoutManager);
        this.searchContentAdapter = new SearchContentAdapter();
        this.rvList.setAdapter(this.searchContentAdapter);
        this.searchContentAdapter.setOnItemClickListener(new SearchNewFragment$4(this));
    }
}
