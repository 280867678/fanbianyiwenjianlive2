package com.seven.movie.search.mvp.presenter;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.util.ArrayMap;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.common.use.util.KeyboardUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.HFragmentMgr;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.lvideo.service.FileCacheService;
import com.seven.movie.commonservice.operation.bean.SecondCollectEvent;
import com.seven.movie.commonservice.operation.service.OperationManager;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.search.C5441R;
import com.seven.movie.search.mvp.contract.SearchNewContract;
import com.seven.movie.search.mvp.model.HistoryUtils;
import com.seven.movie.search.mvp.p101ui.fragment.SearchHistoryFragment;
import java.util.ArrayList;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class SearchNewPresenter extends HLWBasePresenter<SearchNewContract.Model, SearchNewContract.View> {
    public static final int HISTORY = 1;
    public static final int RESULT = 2;
    private FragmentManager mFragmentManager;
    private SearchHistoryFragment mSearchHistoryFragment;
    private boolean isFirst = true;
    public boolean isResult = true;
    private int searchType = 0;
    private int intoLocation = 0;
    private ArrayMap<String, String> arrayMap = new ArrayMap<>();
    private boolean isSearchOnclick = false;
    FileCacheService fileCacheService = (FileCacheService) ARouterUtils.convertServiceForUri(RouterHub.SearchComponent.SEARCH_LIKE_SERVICE);

    public int getSearchType() {
        return this.searchType;
    }

    @Inject
    public SearchNewPresenter(SearchNewContract.Model model, SearchNewContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        if (bundle != null) {
            this.searchType = bundle.getInt(RouterHub.ARG_SEARCH_TYPE);
            this.intoLocation = bundle.getInt(RouterHub.ARG_SEARCH_INTO_LOCATION);
        }
        ((SearchNewContract.View) this.mRootView).showContentView(false);
        getSearchContent();
        showFragment(1);
        ((SearchNewContract.View) this.mRootView).initShowSoftInput();
    }

    public void getSearchContent() {
        String hotSearchKeyWordPath = SessionManager.getDefault().getSessionBrand().getHotSearchKeyWordPath();
        if (!TextUtils.isEmpty(hotSearchKeyWordPath)) {
            this.fileCacheService.searchContent(hotSearchKeyWordPath, composeNoLoading(), new NetModelCallback<ArrayMap<String, String>>() { // from class: com.seven.movie.search.mvp.presenter.SearchNewPresenter.1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(String str) {
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(ArrayMap<String, String> arrayMap) {
                    if (((BasePresenter) SearchNewPresenter.this).mRootView != null) {
                        SearchNewPresenter.this.arrayMap = arrayMap;
                    }
                }
            });
        }
    }

    @Subscriber(tag = EventBusHub.SEARCH_RESULT)
    public void closeKeyboard(boolean z) {
        ((SearchNewContract.View) this.mRootView).clearFoucusHideKeyBoard();
    }

    @Subscriber(tag = EventBusHub.SEARCH_RESULT)
    public void showResultFragment(String str) {
        this.isSearchOnclick = true;
        this.isResult = false;
        ((SearchNewContract.View) this.mRootView).setSearchText(str);
        this.mFragmentManager = ((SearchNewContract.View) this.mRootView).getFragment().getChildFragmentManager();
        ((SearchNewContract.View) this.mRootView).showResultFragment(str, this.mFragmentManager.beginTransaction(), 0);
    }

    @Subscriber(tag = EventBusHub.SEARCH_RESULT_BY_NAME)
    public void showNameResultFragment(String str) {
        OperationManager.getInstance().recordSecondLog(SecondCollectEvent.RECORD_TYPE_IMG_SEARCH_MOVIE);
        this.isResult = false;
        ((SearchNewContract.View) this.mRootView).setSearchText(str);
        this.mFragmentManager = ((SearchNewContract.View) this.mRootView).getFragment().getChildFragmentManager();
        ((SearchNewContract.View) this.mRootView).showResultFragment(str, this.mFragmentManager.beginTransaction(), 1);
    }

    public boolean isActionSearch(int i) {
        if (i != 3) {
            return false;
        }
        String searchText = ((SearchNewContract.View) this.mRootView).getSearchText();
        if (TextUtils.isEmpty(searchText)) {
            searchText = ((SearchNewContract.View) this.mRootView).getSearchHitText();
        }
        if (TextUtils.isEmpty(searchText) || searchText.equals(((SearchNewContract.View) this.mRootView).getHActivity().getString(C5441R.string.search_input_num)) || Values.getInstance().getSearchInputTips().equals(searchText)) {
            searchText = "";
        }
        if (!TextUtils.isEmpty(searchText)) {
            ((SearchNewContract.View) this.mRootView).setSearchText(searchText);
            HistoryUtils.saveData(searchText);
            KeyboardUtils.hideSoftInput(((SearchNewContract.View) this.mRootView).getFragment().getActivity());
            EventBus.getDefault().post(true, EventBusHub.HISTORY_DATA);
            showFragment(2);
            ((SearchNewContract.View) this.mRootView).hideSoftInput();
        }
        return true;
    }

    public void search(String str) {
        ((SearchNewContract.View) this.mRootView).setSearchText(str);
        HistoryUtils.saveData(str);
        KeyboardUtils.hideSoftInput(((SearchNewContract.View) this.mRootView).getFragment().getActivity());
        EventBus.getDefault().post(true, EventBusHub.HISTORY_DATA);
        showFragment(2);
        ((SearchNewContract.View) this.mRootView).hideSoftInput();
    }

    public void showSoftInput() {
        if (!KeyboardUtils.isSoftInputVisible(((SearchNewContract.View) this.mRootView).getFragment().getActivity())) {
            ((SearchNewContract.View) this.mRootView).showSoftInput();
        }
    }

    public void hideSoftInfut() {
        if (KeyboardUtils.isSoftInputVisible(((SearchNewContract.View) this.mRootView).getFragment().getActivity())) {
            ((SearchNewContract.View) this.mRootView).hideSoftInput();
        }
    }

    public void searchTextChange(Editable editable) {
        boolean z = true;
        if (this.isSearchOnclick) {
            this.isSearchOnclick = false;
            SearchNewContract.View view = (SearchNewContract.View) this.mRootView;
            if (editable.toString().length() <= 0) {
                z = false;
            }
            view.showCancelText(z);
            ((SearchNewContract.View) this.mRootView).showContentView(false);
        } else if (editable.toString().length() > 0) {
            ((SearchNewContract.View) this.mRootView).showCancelText(true);
            showFragmentContent(editable);
        } else {
            if (!this.mSearchHistoryFragment.isVisible()) {
                showFragment(1);
            } else {
                ((SearchNewContract.View) this.mRootView).showContentView(false);
            }
            ((SearchNewContract.View) this.mRootView).showCancelText(false);
        }
    }

    public void setSearchOnclick(boolean z) {
        this.isSearchOnclick = z;
    }

    public void showFragmentContent(Editable editable) {
        ArrayMap<String, String> arrayMap = this.arrayMap;
        if (arrayMap != null && arrayMap.size() != 0) {
            String str = this.arrayMap.get(editable.toString());
            if (!TextUtils.isEmpty(str) && ((SearchNewContract.View) this.mRootView).isShowContentView()) {
                ((SearchNewContract.View) this.mRootView).setContentData(editable.toString());
                ((SearchNewContract.View) this.mRootView).setDatas(getData(str));
            } else if (!TextUtils.isEmpty(str)) {
                ((SearchNewContract.View) this.mRootView).setContentData(editable.toString());
                ((SearchNewContract.View) this.mRootView).setDatas(getData(str));
                ((SearchNewContract.View) this.mRootView).showContentView(true);
            } else if (((SearchNewContract.View) this.mRootView).isShowContentView()) {
                ((SearchNewContract.View) this.mRootView).showContentView(false);
            }
        } else if (((SearchNewContract.View) this.mRootView).isShowContentView()) {
            ((SearchNewContract.View) this.mRootView).showContentView(false);
        }
    }

    public ArrayList<String> getData(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        for (String str2 : str.split(CommonUtils.COMMA_STR)) {
            arrayList.add(str2);
        }
        return arrayList;
    }

    public void setCancelOnClick() {
        ((SearchNewContract.View) this.mRootView).setSearchText("");
        if (!this.mSearchHistoryFragment.isVisible()) {
            showFragment(1);
        }
    }

    public void backOnClick() {
        if (this.isResult) {
            ((SearchNewContract.View) this.mRootView).onNewLeftTitleClick();
        } else {
            showFragment(1);
        }
    }

    @Subscriber(tag = EventBusHub.MAIN.BACK_TO_MAIN_NO_HOME)
    public void backToHome(String str) {
        ((SearchNewContract.View) this.mRootView).hideSoftInput();
        HFragmentMgr.getInstance().clearFrontFragment();
        Transformer.getInstance().unDispose();
        if (this.searchType == 6) {
            EventBus.getDefault().post(Integer.valueOf(this.intoLocation), EventBusHub.SHORT_VIDEO_BACK);
        }
    }

    public void showFragment(int i, String str) {
        ((SearchNewContract.View) this.mRootView).showContentView(false);
        this.mFragmentManager = ((SearchNewContract.View) this.mRootView).getFragment().getChildFragmentManager();
        FragmentTransaction beginTransaction = this.mFragmentManager.beginTransaction();
        if (i == 1) {
            this.mSearchHistoryFragment = new SearchHistoryFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", this.searchType);
            this.mSearchHistoryFragment.setArguments(bundle);
            beginTransaction.replace(C5441R.C5446id.ll_fragment, this.mSearchHistoryFragment).commitAllowingStateLoss();
            ((SearchNewContract.View) this.mRootView).clearFoucusHideKeyBoard();
            this.isResult = true;
        } else if (i == 2) {
            this.isResult = false;
            if (!TextUtils.isEmpty(str)) {
                ((SearchNewContract.View) this.mRootView).showResultFragment(str, beginTransaction, 0);
                return;
            }
            V v = this.mRootView;
            ((SearchNewContract.View) v).showResultFragment(((SearchNewContract.View) v).getSearchText(), beginTransaction, 0);
        }
    }

    public void showFragment(int i) {
        showFragment(i, "");
    }

    @Subscriber(tag = EventBusHub.SEARCH_HOT)
    public void resultHot(String str) {
        if (this.isFirst) {
            ((SearchNewContract.View) this.mRootView).setSearchHotText(StringUtils.emptyString(str));
            this.isFirst = false;
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
    }
}
