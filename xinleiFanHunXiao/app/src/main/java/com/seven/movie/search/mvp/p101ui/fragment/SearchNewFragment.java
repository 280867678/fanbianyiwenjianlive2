package com.seven.movie.search.mvp.p101ui.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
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
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.KeyboardUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.operation.bean.SecondCollectEvent;
import com.seven.movie.commonservice.operation.service.OperationManager;
import com.seven.movie.search.C5437R;
import com.seven.movie.search.img.SelectImg;
import com.seven.movie.search.mvp.contract.SearchNewContract;
import com.seven.movie.search.mvp.model.HistoryUtils;
import com.seven.movie.search.mvp.p101ui.adapter.SearchContentAdapter;
import com.seven.movie.search.mvp.presenter.SearchNewPresenter;
import com.seven.movie.search.p100di.component.DaggerSearchNewComponent;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.SEARCH_SEARCH)
/* renamed from: com.seven.movie.search.mvp.ui.fragment.SearchNewFragment */
/* loaded from: classes4.dex */
public class SearchNewFragment extends HLWBaseFragment<SearchNewPresenter> implements SearchNewContract.View {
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
    @BindView(2131428213)
    TextView tvSearch;
    private int SHOW_STATE = 1;
    private long time = 0;

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        return true;
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
    public Fragment getFragment() {
        return this;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static SearchNewFragment newInstance() {
        SearchNewFragment searchNewFragment = new SearchNewFragment();
        searchNewFragment.setArguments(new Bundle());
        return searchNewFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerSearchNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5437R.C5444layout.fragment_search_new, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initLoadingView();
        initRecyclerView();
        initSearchView();
    }

    public void initSearchView() {
        this.mEtSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.seven.movie.search.mvp.ui.fragment.SearchNewFragment.1
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (((BaseFragment) SearchNewFragment.this).mPresenter == null) {
                    return false;
                }
                return ((SearchNewPresenter) ((BaseFragment) SearchNewFragment.this).mPresenter).isActionSearch(i);
            }
        });
        this.mEtSearch.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.search.mvp.ui.fragment.SearchNewFragment.2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (System.currentTimeMillis() - SearchNewFragment.this.time > 100) {
                    SearchNewFragment.this.time = System.currentTimeMillis();
                    if (((BaseFragment) SearchNewFragment.this).mPresenter != null) {
                        ((SearchNewPresenter) ((BaseFragment) SearchNewFragment.this).mPresenter).searchTextChange(editable);
                    }
                }
            }
        });
        this.ivImgSearch.setVisibility(RunEnv.getInstance().isKb() ? 8 : 0);
    }

    @OnClick({2131428213, 2131427627, 2131427624, 2131427641})
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5437R.C5442id.tv_search) {
            ((SearchNewPresenter) this.mPresenter).isActionSearch(3);
        } else if (id == C5437R.C5442id.iv_cancel) {
            ((SearchNewPresenter) this.mPresenter).setCancelOnClick();
        } else if (id == C5437R.C5442id.iv_back) {
            ((SearchNewPresenter) this.mPresenter).backOnClick();
        } else if (id == C5437R.C5442id.iv_img_search) {
            clearFoucusHideKeyBoard();
            OperationManager.getInstance().recordSecondLog(SecondCollectEvent.RECORD_TYPE_IMG_SEARCH);
            new SelectImg().chooseImg(getActivity(), new SelectImg.ChoosePicListener() { // from class: com.seven.movie.search.mvp.ui.fragment.SearchNewFragment.3
                @Override // com.seven.movie.search.img.SelectImg.ChoosePicListener
                public void selectImg(@NotNull String str) {
                    SearchNewFragment.this.selectImgSearch(str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void selectImgSearch(String str) {
        ((SearchNewPresenter) this.mPresenter).isResult = false;
        this.targetFragment = (Fragment) ARouter.getInstance().build(RouterHub.SearchComponent.IMG_SEARCH_RESULT_FRAGMENT).navigation();
        Bundle bundle = new Bundle();
        bundle.putString(RouterHub.SearchComponent.ARGS_IMG_PATH, str);
        this.targetFragment.setArguments(bundle);
        getChildFragmentManager().beginTransaction().replace(C5437R.C5442id.ll_fragment, this.targetFragment).commitAllowingStateLoss();
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
    public void changeSearchButtonText(int i) {
        this.SHOW_STATE = i;
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
    public void showCancelText(boolean z) {
        this.ivCancel.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
    public void onNewLeftTitleClick() {
        DeviceUtils.hideSoftKeyboard(getActivity(), this.mEtSearch);
        onLeftTitleClick();
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
    public void clearFoucusHideKeyBoard() {
        this.mEtSearch.clearFocus();
        ((SearchNewPresenter) this.mPresenter).hideSoftInfut();
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
    public void showSoftInput() {
        KeyboardUtils.showSoftInput(this.mEtSearch);
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
    public void hideSoftInput() {
        DeviceUtils.hideSoftKeyboard(getActivity(), this.mEtSearch);
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
    public String getSearchText() {
        return this.mEtSearch.getText().toString().trim();
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
    public String getSearchHitText() {
        return this.mEtSearch.getHint().toString().trim();
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
    public void showResultFragment(String str, FragmentTransaction fragmentTransaction, int i) {
        this.targetFragment = (Fragment) ARouter.getInstance().build(RouterHub.SEARCH_RESULT).navigation();
        Bundle bundle = new Bundle();
        bundle.putString(EventBusHub.SEARCH_TAG, str);
        bundle.putBoolean(EventBusHub.SEARCH_AS_ACTIVITY, false);
        bundle.putInt(EventBusHub.SEARCH_TYPE, i);
        bundle.putInt("type", ((SearchNewPresenter) this.mPresenter).getSearchType());
        this.targetFragment.setArguments(bundle);
        fragmentTransaction.replace(C5437R.C5442id.ll_fragment, this.targetFragment).commitAllowingStateLoss();
        clearFoucusHideKeyBoard();
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
    public void setSearchText(String str) {
        this.mEtSearch.setText(str);
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
    public void setSearchHotText(String str) {
        if (TextUtils.isEmpty(this.mEtSearch.getText().toString())) {
            this.mEtSearch.setHint(str);
        }
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
    public void showContentView(boolean z) {
        int i = 8;
        this.llFragment.setVisibility(z ? 8 : 0);
        RecyclerView recyclerView = this.rvList;
        if (z) {
            i = 0;
        }
        recyclerView.setVisibility(i);
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
    public boolean isShowContentView() {
        return this.rvList.getVisibility() == 0;
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
    public void setDatas(ArrayList<String> arrayList) {
        this.searchContentAdapter.setNewData(arrayList);
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
    public void setContentData(String str) {
        SearchContentAdapter searchContentAdapter = this.searchContentAdapter;
        if (searchContentAdapter != null) {
            searchContentAdapter.setContent(str);
        }
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
    public void showNewLoading() {
        this.loadingDialog.showDialog();
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
    public void hiddenNewLoading() {
        this.loadingDialog.hiddenDialog();
    }

    @Override // com.seven.movie.search.mvp.contract.SearchNewContract.View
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
        this.searchContentAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.search.mvp.ui.fragment.SearchNewFragment.4
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                String emptyString = StringUtils.emptyString(SearchNewFragment.this.searchContentAdapter.getData().get(i));
                ((SearchNewPresenter) ((BaseFragment) SearchNewFragment.this).mPresenter).setSearchOnclick(true);
                SearchNewFragment.this.mEtSearch.setText(emptyString);
                ((SearchNewPresenter) ((BaseFragment) SearchNewFragment.this).mPresenter).showFragment(2, emptyString);
                HistoryUtils.saveData(emptyString);
                EventBus.getDefault().post(emptyString, EventBusHub.SEARCH_RESULT);
            }
        });
    }
}
