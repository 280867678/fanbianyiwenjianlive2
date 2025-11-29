package com.seven.movie.search.mvp.presenter;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.util.ArrayMap;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.common.use.util.KeyboardUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.HFragmentMgr;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.SearchComponent;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.service.FileCacheService;
import com.seven.movie.commonservice.operation.bean.SecondCollectEvent;
import com.seven.movie.commonservice.operation.service.OperationManager;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.search.R;
import com.seven.movie.search.mvp.contract.SearchNewContract.Model;
import com.seven.movie.search.mvp.contract.SearchNewContract.View;
import com.seven.movie.search.mvp.model.HistoryUtils;
import com.seven.movie.search.mvp.ui.fragment.SearchHistoryFragment;
import java.util.ArrayList;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class SearchNewPresenter extends HLWBasePresenter<Model, View> {
    public static final int HISTORY = 1;
    public static final int RESULT = 2;
    private ArrayMap<String, String> arrayMap = new ArrayMap();
    FileCacheService fileCacheService = ((FileCacheService) ARouterUtils.convertServiceForUri(SearchComponent.SEARCH_LIKE_SERVICE));
    private int intoLocation = 0;
    private boolean isFirst = true;
    public boolean isResult = true;
    private boolean isSearchOnclick = false;
    private FragmentManager mFragmentManager;
    private SearchHistoryFragment mSearchHistoryFragment;
    private int searchType = 0;

    public int getSearchType() {
        return this.searchType;
    }

    @Inject
    public SearchNewPresenter(Model model, View view) {
        super(model, view);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        if (bundle != null) {
            this.searchType = bundle.getInt(RouterHub.ARG_SEARCH_TYPE);
            this.intoLocation = bundle.getInt(RouterHub.ARG_SEARCH_INTO_LOCATION);
        }
        ((View) this.mRootView).showContentView(false);
        getSearchContent();
        showFragment(1);
        ((View) this.mRootView).initShowSoftInput();
    }

    public void getSearchContent() {
        Object hotSearchKeyWordUrl = SessionManager.getDefault().getSessionBrand().getHotSearchKeyWordUrl();
        if (!TextUtils.isEmpty(hotSearchKeyWordUrl)) {
            this.fileCacheService.searchContent(hotSearchKeyWordUrl, composeNoLoading(), new SearchNewPresenter$1(this));
        }
    }

    @Subscriber(tag = "search_result")
    public void closeKeyboard(boolean z) {
        ((View) this.mRootView).clearFoucusHideKeyBoard();
    }

    @Subscriber(tag = "search_result")
    public void showResultFragment(String str) {
        this.isSearchOnclick = true;
        this.isResult = false;
        ((View) this.mRootView).setSearchText(str);
        this.mFragmentManager = ((View) this.mRootView).getFragment().getChildFragmentManager();
        ((View) this.mRootView).showResultFragment(str, this.mFragmentManager.beginTransaction(), 0);
    }

    @Subscriber(tag = "search_result_by_name")
    public void showNameResultFragment(String str) {
        OperationManager.getInstance().recordSecondLog(SecondCollectEvent.RECORD_TYPE_IMG_SEARCH_MOVIE);
        this.isResult = false;
        ((View) this.mRootView).setSearchText(str);
        this.mFragmentManager = ((View) this.mRootView).getFragment().getChildFragmentManager();
        ((View) this.mRootView).showResultFragment(str, this.mFragmentManager.beginTransaction(), 1);
    }

    public boolean isActionSearch(int i) {
        if (i != 3) {
            return false;
        }
        i = ((View) this.mRootView).getSearchText();
        if (TextUtils.isEmpty(i)) {
            i = ((View) this.mRootView).getSearchHitText();
        }
        if (TextUtils.isEmpty(i) || i.equals(((View) this.mRootView).getHActivity().getString(R.string.search_input_num)) || Values.getInstance().getSearchInputTips().equals(i)) {
            i = "";
        }
        if (!TextUtils.isEmpty(i)) {
            ((View) this.mRootView).setSearchText(i);
            HistoryUtils.saveData(i);
            KeyboardUtils.hideSoftInput(((View) this.mRootView).getFragment().getActivity());
            EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.HISTORY_DATA);
            showFragment(2);
            ((View) this.mRootView).hideSoftInput();
        }
        return true;
    }

    public void search(String str) {
        ((View) this.mRootView).setSearchText(str);
        HistoryUtils.saveData(str);
        KeyboardUtils.hideSoftInput(((View) this.mRootView).getFragment().getActivity());
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.HISTORY_DATA);
        showFragment(2);
        ((View) this.mRootView).hideSoftInput();
    }

    public void showSoftInput() {
        if (!KeyboardUtils.isSoftInputVisible(((View) this.mRootView).getFragment().getActivity())) {
            ((View) this.mRootView).showSoftInput();
        }
    }

    public void hideSoftInfut() {
        if (KeyboardUtils.isSoftInputVisible(((View) this.mRootView).getFragment().getActivity())) {
            ((View) this.mRootView).hideSoftInput();
        }
    }

    public void searchTextChange(Editable editable) {
        boolean z = true;
        if (this.isSearchOnclick) {
            this.isSearchOnclick = false;
            View view = (View) this.mRootView;
            if (editable.toString().length() <= null) {
                z = false;
            }
            view.showCancelText(z);
            ((View) this.mRootView).showContentView(false);
            return;
        }
        if (editable.toString().length() > 0) {
            ((View) this.mRootView).showCancelText(true);
            showFragmentContent(editable);
        } else {
            if (this.mSearchHistoryFragment.isVisible() == null) {
                showFragment(1);
            } else {
                ((View) this.mRootView).showContentView(false);
            }
            ((View) this.mRootView).showCancelText(false);
        }
    }

    public void setSearchOnclick(boolean z) {
        this.isSearchOnclick = z;
    }

    public void showFragmentContent(Editable editable) {
        ArrayMap arrayMap = this.arrayMap;
        if (arrayMap != null) {
            if (arrayMap.size() != 0) {
                String str = (String) this.arrayMap.get(editable.toString());
                if (!TextUtils.isEmpty(str) && ((View) this.mRootView).isShowContentView()) {
                    ((View) this.mRootView).setContentData(editable.toString());
                    ((View) this.mRootView).setDatas(getData(str));
                } else if (!TextUtils.isEmpty(str)) {
                    ((View) this.mRootView).setContentData(editable.toString());
                    ((View) this.mRootView).setDatas(getData(str));
                    ((View) this.mRootView).showContentView(true);
                } else if (((View) this.mRootView).isShowContentView() != null) {
                    ((View) this.mRootView).showContentView(false);
                }
                return;
            }
        }
        if (((View) this.mRootView).isShowContentView() != null) {
            ((View) this.mRootView).showContentView(false);
        }
    }

    public ArrayList<String> getData(String str) {
        ArrayList<String> arrayList = new ArrayList();
        str = str.split(",");
        for (Object add : str) {
            arrayList.add(add);
        }
        return arrayList;
    }

    public void setCancelOnClick() {
        ((View) this.mRootView).setSearchText("");
        if (!this.mSearchHistoryFragment.isVisible()) {
            showFragment(1);
        }
    }

    public void backOnClick() {
        if (this.isResult) {
            ((View) this.mRootView).onNewLeftTitleClick();
        } else {
            showFragment(1);
        }
    }

    @Subscriber(tag = "back_to_main_no_home")
    public void backToHome(String str) {
        ((View) this.mRootView).hideSoftInput();
        HFragmentMgr.getInstance().clearFrontFragment();
        Transformer.getInstance().unDispose();
        if (this.searchType == 6) {
            EventBus.getDefault().post(Integer.valueOf(this.intoLocation), EventBusHub.SHORT_VIDEO_BACK);
        }
    }

    public void showFragment(int i, String str) {
        ((View) this.mRootView).showContentView(false);
        this.mFragmentManager = ((View) this.mRootView).getFragment().getChildFragmentManager();
        FragmentTransaction beginTransaction = this.mFragmentManager.beginTransaction();
        if (i == 1) {
            this.mSearchHistoryFragment = new SearchHistoryFragment();
            i = new Bundle();
            i.putInt("type", this.searchType);
            this.mSearchHistoryFragment.setArguments(i);
            beginTransaction.replace(R.id.ll_fragment, this.mSearchHistoryFragment).commitAllowingStateLoss();
            ((View) this.mRootView).clearFoucusHideKeyBoard();
            this.isResult = true;
        } else if (i == 2) {
            this.isResult = false;
            if (TextUtils.isEmpty(str) == 0) {
                ((View) this.mRootView).showResultFragment(str, beginTransaction, 0);
                return;
            }
            i = this.mRootView;
            ((View) i).showResultFragment(((View) i).getSearchText(), beginTransaction, 0);
        }
    }

    public void showFragment(int i) {
        showFragment(i, "");
    }

    @Subscriber(tag = "search_hot")
    public void resultHot(String str) {
        if (this.isFirst) {
            ((View) this.mRootView).setSearchHotText(StringUtils.emptyString(str));
            this.isFirst = null;
        }
    }

    public void onDestroy() {
        super.onDestroy();
    }
}
