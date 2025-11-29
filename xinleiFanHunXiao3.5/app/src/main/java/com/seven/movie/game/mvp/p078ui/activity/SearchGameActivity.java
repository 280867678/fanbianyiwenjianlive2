package com.seven.movie.game.mvp.p078ui.activity;

import android.app.Activity;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.game.C4510R;
import com.seven.movie.game.mvp.contract.SearchGameContract;
import com.seven.movie.game.mvp.presenter.SearchGamePresenter;
import com.seven.movie.game.p077di.component.DaggerSearchGameComponent;
import com.seven.movie.game.p077di.module.SearchGameModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.GameComponent.GAME_CENTER_SEARCH)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\bH\u0014J\b\u0010\u000b\u001a\u00020\bH\u0014J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0014J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0011"}, m104d2 = {"Lcom/seven/movie/game/mvp/ui/activity/SearchGameActivity;", "Lcom/seven/movie/common/base/HLWBasePageActivity;", "Lcom/seven/movie/game/mvp/presenter/SearchGamePresenter;", "Lcom/seven/movie/game/mvp/contract/SearchGameContract$View;", "()V", "getLayoutId", "", "initListener", "", "initRecyclerView", "initTitleBarView", "initWidget", "killMyself", "onResume", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_game_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.game.mvp.ui.activity.SearchGameActivity */
/* loaded from: classes12.dex */
public final class SearchGameActivity extends HLWBasePageActivity<SearchGamePresenter> implements SearchGameContract.View {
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public static final /* synthetic */ SearchGamePresenter access$getMPresenter$p(SearchGameActivity searchGameActivity) {
        return (SearchGamePresenter) searchGameActivity.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerSearchGameComponent.builder().appComponent(appComponent).searchGameModule(new SearchGameModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4510R.C4517layout.activity_search_game;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
        ImmersionBar.with(this).statusBarDarkFont(true, 0.2f).init();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    @Override // com.seven.movie.common.base.HLWBasePageActivity, com.seven.movie.common.base.HLWBaseActivity
    protected void initWidget() {
        super.initWidget();
        initListener();
    }

    @Override // com.seven.movie.common.base.HLWBasePageActivity
    protected void initRecyclerView() {
        Activity hActivity = getHActivity();
        SearchGamePresenter searchGamePresenter = (SearchGamePresenter) this.mPresenter;
        Boolean valueOf = searchGamePresenter != null ? Boolean.valueOf(searchGamePresenter.isBigIcon()) : null;
        Intrinsics.checkNotNull(valueOf);
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(hActivity, valueOf.booleanValue() ? 2 : 3));
    }

    private final void initListener() {
        ((TextView) _$_findCachedViewById(C4510R.C4515id.tv_search)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.game.mvp.ui.activity.SearchGameActivity$initListener$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                SearchGamePresenter access$getMPresenter$p = SearchGameActivity.access$getMPresenter$p(SearchGameActivity.this);
                if (access$getMPresenter$p != null) {
                    EditText et_search = (EditText) SearchGameActivity.this._$_findCachedViewById(C4510R.C4515id.et_search);
                    Intrinsics.checkNotNullExpressionValue(et_search, "et_search");
                    access$getMPresenter$p.searchText(et_search.getText().toString());
                }
            }
        });
        ((ImageView) _$_findCachedViewById(C4510R.C4515id.iv_back)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.game.mvp.ui.activity.SearchGameActivity$initListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchGameActivity.this.killMyself();
            }
        });
        ((EditText) _$_findCachedViewById(C4510R.C4515id.et_search)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.seven.movie.game.mvp.ui.activity.SearchGameActivity$initListener$3
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(@Nullable TextView textView, int i, @Nullable KeyEvent keyEvent) {
                SearchGamePresenter access$getMPresenter$p;
                if (i == 3 && (access$getMPresenter$p = SearchGameActivity.access$getMPresenter$p(SearchGameActivity.this)) != null) {
                    EditText et_search = (EditText) SearchGameActivity.this._$_findCachedViewById(C4510R.C4515id.et_search);
                    Intrinsics.checkNotNullExpressionValue(et_search, "et_search");
                    access$getMPresenter$p.searchText(et_search.getText().toString());
                }
                return true;
            }
        });
        ((EditText) _$_findCachedViewById(C4510R.C4515id.et_search)).addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.game.mvp.ui.activity.SearchGameActivity$initListener$4
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if ((editable != null ? editable.length() : 0) > 0) {
                    ImageView iv_cancel = (ImageView) SearchGameActivity.this._$_findCachedViewById(C4510R.C4515id.iv_cancel);
                    Intrinsics.checkNotNullExpressionValue(iv_cancel, "iv_cancel");
                    iv_cancel.setVisibility(0);
                    return;
                }
                ImageView iv_cancel2 = (ImageView) SearchGameActivity.this._$_findCachedViewById(C4510R.C4515id.iv_cancel);
                Intrinsics.checkNotNullExpressionValue(iv_cancel2, "iv_cancel");
                iv_cancel2.setVisibility(8);
            }
        });
        ((ImageView) _$_findCachedViewById(C4510R.C4515id.iv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.game.mvp.ui.activity.SearchGameActivity$initListener$5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((EditText) SearchGameActivity.this._$_findCachedViewById(C4510R.C4515id.et_search)).setText("");
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        SearchGamePresenter searchGamePresenter;
        super.onResume();
        P p = this.mPresenter;
        Intrinsics.checkNotNull(p);
        if (((SearchGamePresenter) p).isLoginGame() && (searchGamePresenter = (SearchGamePresenter) this.mPresenter) != null) {
            searchGamePresenter.exitRecord();
        }
    }
}
