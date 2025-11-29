package com.one.tomato.p083ui.income;

import android.content.Context;
import android.content.Intent;
import android.support.constraint.ConstraintLayout;
import android.view.View;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.RxUtils;
import com.totfq.liverr.R;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.income.IncomeCenterActivity */
/* compiled from: IncomeCenterActivity.kt */
public final class IncomeCenterActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;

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

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_income_center;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* renamed from: com.one.tomato.ui.income.IncomeCenterActivity$Companion */
    /* compiled from: IncomeCenterActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent();
            intent.setClass(context, IncomeCenterActivity.class);
            context.startActivity(intent);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        initTitleBar();
        TextView titleTV = getTitleTV();
        if (titleTV != null) {
            titleTV.setText(R.string.income_center_title);
        }
        TextView rightTV = getRightTV();
        if (rightTV != null) {
            rightTV.setVisibility(0);
        }
        TextView rightTV2 = getRightTV();
        if (rightTV2 != null) {
            rightTV2.setText(R.string.income_cash_recode_title);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        setListener();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onResume() {
        super.onResume();
        requestAccountAll();
    }

    private final void setListener() {
        TextView rightTV = getRightTV();
        if (rightTV != null) {
            rightTV.setOnClickListener(new IncomeCenterActivity$setListener$1(this));
        }
        ((ConstraintLayout) _$_findCachedViewById(R$id.cl_purse)).setOnClickListener(new IncomeCenterActivity$setListener$2(this));
        ((ConstraintLayout) _$_findCachedViewById(R$id.cl_game)).setOnClickListener(new IncomeCenterActivity$setListener$3(this));
        ((ConstraintLayout) _$_findCachedViewById(R$id.cl_live)).setOnClickListener(new IncomeCenterActivity$setListener$4(this));
        ((ConstraintLayout) _$_findCachedViewById(R$id.cl_up)).setOnClickListener(new IncomeCenterActivity$setListener$5(this));
        ((ConstraintLayout) _$_findCachedViewById(R$id.cl_spread)).setOnClickListener(new IncomeCenterActivity$setListener$6(this));
    }

    private final void requestAccountAll() {
        ApiImplService.Companion.getApiImplService().requestAccountAll(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).doOnSubscribe(new IncomeCenterActivity$requestAccountAll$1(this)).subscribe(new IncomeCenterActivity$requestAccountAll$2(this));
    }
}
