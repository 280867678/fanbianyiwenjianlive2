package com.seven.movie.search.mvp.contract;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import java.util.ArrayList;

public interface SearchNewContract {

    public interface Model extends IModel {
    }

    public interface View extends IView {
        void changeSearchButtonText(int i);

        void clearFoucusHideKeyBoard();

        Fragment getFragment();

        String getSearchHitText();

        String getSearchText();

        void hiddenNewLoading();

        void hideSoftInput();

        void initShowSoftInput();

        boolean isShowContentView();

        void onNewLeftTitleClick();

        void setContentData(String str);

        void setDatas(ArrayList<String> arrayList);

        void setSearchHotText(String str);

        void setSearchText(String str);

        void showCancelText(boolean z);

        void showContentView(boolean z);

        void showNewLoading();

        void showResultFragment(String str, FragmentTransaction fragmentTransaction, int i);

        void showSoftInput();
    }
}
