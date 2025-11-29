package com.seven.movie.game.mvp.ui.activity;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.game.R;
import com.seven.movie.game.di.component.DaggerSearchGameComponent;
import com.seven.movie.game.di.module.SearchGameModule;
import com.seven.movie.game.mvp.contract.SearchGameContract$View;
import com.seven.movie.game.mvp.presenter.SearchGamePresenter;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\bH\u0014J\b\u0010\u000b\u001a\u00020\bH\u0014J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0014J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0011"}, d2 = {"Lcom/seven/movie/game/mvp/ui/activity/SearchGameActivity;", "Lcom/seven/movie/common/base/HLWBasePageActivity;", "Lcom/seven/movie/game/mvp/presenter/SearchGamePresenter;", "Lcom/seven/movie/game/mvp/contract/SearchGameContract$View;", "()V", "getLayoutId", "", "initListener", "", "initRecyclerView", "initTitleBarView", "initWidget", "killMyself", "onResume", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_game_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/game/SearchGameActivity")
public final class SearchGameActivity extends HLWBasePageActivity<SearchGamePresenter> implements SearchGameContract$View {
    private HashMap _$_findViewCache;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerSearchGameComponent.builder().appComponent(appComponent).searchGameModule(new SearchGameModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_search_game;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
        ImmersionBar.with(this).statusBarDarkFont(true, 0.2f).init();
    }

    public void killMyself() {
        finish();
    }

    protected void initWidget() {
        super.initWidget();
        initListener();
    }

    protected void initRecyclerView() {
        Context hActivity = getHActivity();
        SearchGamePresenter searchGamePresenter = (SearchGamePresenter) this.mPresenter;
        Boolean valueOf = searchGamePresenter != null ? Boolean.valueOf(searchGamePresenter.isBigIcon()) : null;
        Intrinsics.checkNotNull(valueOf);
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(hActivity, valueOf.booleanValue() ? 2 : 3));
    }

    private final void initListener() {
        ((TextView) _$_findCachedViewById(R.id.tv_search)).setOnClickListener(new SearchGameActivity$initListener$1(this));
        ((ImageView) _$_findCachedViewById(R.id.iv_back)).setOnClickListener(new SearchGameActivity$initListener$2(this));
        ((EditText) _$_findCachedViewById(R.id.et_search)).setOnEditorActionListener(new SearchGameActivity$initListener$3(this));
        ((EditText) _$_findCachedViewById(R.id.et_search)).addTextChangedListener(new SearchGameActivity$initListener$4(this));
        ((ImageView) _$_findCachedViewById(R.id.iv_cancel)).setOnClickListener(new SearchGameActivity$initListener$5(this));
    }

    protected void onResume() {
        super.onResume();
        IPresenter iPresenter = this.mPresenter;
        Intrinsics.checkNotNull(iPresenter);
        if (((SearchGamePresenter) iPresenter).isLoginGame()) {
            SearchGamePresenter searchGamePresenter = (SearchGamePresenter) this.mPresenter;
            if (searchGamePresenter != null) {
                searchGamePresenter.exitRecord();
            }
        }
    }
}
