package com.seven.movie.user.mvp.p113ui.activity;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.TimeUtils;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.pay.bean.rep.Promotionp;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.MySearchPromotionContract;
import com.seven.movie.user.mvp.presenter.MySearchPromotionPresenter;
import com.seven.movie.user.p112di.component.DaggerMySearchPromotionComponent;
import com.seven.movie.user.p112di.module.MySearchPromotionModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.USER_MY_SEARCH_PROMOTION)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\bH\u0014J\b\u0010\u000b\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\u0006\u0010\u0013\u001a\u00020\b¨\u0006\u0014"}, m104d2 = {"Lcom/seven/movie/user/mvp/ui/activity/MySearchPromotionActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/user/mvp/presenter/MySearchPromotionPresenter;", "Lcom/seven/movie/user/mvp/contract/MySearchPromotionContract$View;", "()V", "getLayoutId", "", "initSearchView", "", "initTitleBarView", "initWidget", "killMyself", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showData", "promotion", "Lcom/seven/movie/commonservice/pay/bean/rep/Promotionp;", "showEmpty", "showNodata", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.activity.MySearchPromotionActivity */
/* loaded from: classes6.dex */
public final class MySearchPromotionActivity extends HLWBaseActivity<MySearchPromotionPresenter> implements MySearchPromotionContract.View {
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

    public static final /* synthetic */ MySearchPromotionPresenter access$getMPresenter$p(MySearchPromotionActivity mySearchPromotionActivity) {
        return (MySearchPromotionPresenter) mySearchPromotionActivity.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerMySearchPromotionComponent.builder().appComponent(appComponent).mySearchPromotionModule(new MySearchPromotionModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
        ImmersionBar.with(this).statusBarDarkFont(true, 0.2f).init();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_mysearch_promotion;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initSearchView();
    }

    public final void initSearchView() {
        ((EditText) _$_findCachedViewById(C5753R.C5758id.et_search)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.seven.movie.user.mvp.ui.activity.MySearchPromotionActivity$initSearchView$1
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                MySearchPromotionPresenter access$getMPresenter$p;
                if (MySearchPromotionActivity.access$getMPresenter$p(MySearchPromotionActivity.this) == null || (access$getMPresenter$p = MySearchPromotionActivity.access$getMPresenter$p(MySearchPromotionActivity.this)) == null) {
                    return false;
                }
                EditText et_search = (EditText) MySearchPromotionActivity.this._$_findCachedViewById(C5753R.C5758id.et_search);
                Intrinsics.checkNotNullExpressionValue(et_search, "et_search");
                return access$getMPresenter$p.isActionSearch(i, et_search.getText().toString());
            }
        });
        ((EditText) _$_findCachedViewById(C5753R.C5758id.et_search)).addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.user.mvp.ui.activity.MySearchPromotionActivity$initSearchView$2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@NotNull Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
                ImageView iv_cancel = (ImageView) MySearchPromotionActivity.this._$_findCachedViewById(C5753R.C5758id.iv_cancel);
                Intrinsics.checkNotNullExpressionValue(iv_cancel, "iv_cancel");
                boolean z = true;
                iv_cancel.setVisibility(s.toString().length() > 0 ? 0 : 8);
                if (s.toString().length() != 0) {
                    z = false;
                }
                if (z) {
                    MySearchPromotionActivity.this.showNodata();
                }
            }
        });
        ((ImageView) _$_findCachedViewById(C5753R.C5758id.iv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.MySearchPromotionActivity$initSearchView$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((EditText) MySearchPromotionActivity.this._$_findCachedViewById(C5753R.C5758id.et_search)).setText("");
            }
        });
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.MySearchPromotionActivity$initSearchView$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySearchPromotionActivity.this.killMyself();
            }
        });
    }

    @Override // com.seven.movie.user.mvp.contract.MySearchPromotionContract.View
    public void showEmpty() {
        LinearLayout ll_item_layout = (LinearLayout) _$_findCachedViewById(C5753R.C5758id.ll_item_layout);
        Intrinsics.checkNotNullExpressionValue(ll_item_layout, "ll_item_layout");
        ll_item_layout.setVisibility(8);
        TextView tv_empty = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_empty);
        Intrinsics.checkNotNullExpressionValue(tv_empty, "tv_empty");
        tv_empty.setVisibility(0);
    }

    @Override // com.seven.movie.user.mvp.contract.MySearchPromotionContract.View
    public void showData(@Nullable Promotionp promotionp) {
        String str;
        String str2;
        LinearLayout ll_item_layout = (LinearLayout) _$_findCachedViewById(C5753R.C5758id.ll_item_layout);
        Intrinsics.checkNotNullExpressionValue(ll_item_layout, "ll_item_layout");
        ll_item_layout.setVisibility(0);
        TextView tv_empty = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_empty);
        Intrinsics.checkNotNullExpressionValue(tv_empty, "tv_empty");
        tv_empty.setVisibility(8);
        TextView tv_user_name = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_user_name);
        Intrinsics.checkNotNullExpressionValue(tv_user_name, "tv_user_name");
        if (promotionp == null || (str = promotionp.getInvitationCode()) == null) {
            str = "";
        }
        tv_user_name.setText(str);
        TextView tv_user_mobile = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_user_mobile);
        Intrinsics.checkNotNullExpressionValue(tv_user_mobile, "tv_user_mobile");
        if (promotionp == null || (str2 = promotionp.getCellphone()) == null) {
            str2 = "尚未注册";
        }
        tv_user_mobile.setText(str2);
        long stringToLongMoney = MoneyUtils.getStringToLongMoney(promotionp != null ? promotionp.getRegisterTime() : null) * 1000;
        if (Long.valueOf(stringToLongMoney).equals(0)) {
            TextView tv_user_time = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_user_time);
            Intrinsics.checkNotNullExpressionValue(tv_user_time, "tv_user_time");
            tv_user_time.setText("");
            return;
        }
        TextView tv_user_time2 = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_user_time);
        Intrinsics.checkNotNullExpressionValue(tv_user_time2, "tv_user_time");
        tv_user_time2.setText(TimeUtils.getHLWTime(stringToLongMoney));
    }

    public final void showNodata() {
        LinearLayout ll_item_layout = (LinearLayout) _$_findCachedViewById(C5753R.C5758id.ll_item_layout);
        Intrinsics.checkNotNullExpressionValue(ll_item_layout, "ll_item_layout");
        ll_item_layout.setVisibility(8);
        TextView tv_empty = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_empty);
        Intrinsics.checkNotNullExpressionValue(tv_empty, "tv_empty");
        tv_empty.setVisibility(8);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }
}
