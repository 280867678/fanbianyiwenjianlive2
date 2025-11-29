package com.one.tomato.mvp.p080ui.vip.p081ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.thirdpart.recyclerview.BaseGridLayoutManager;
import com.one.tomato.thirdpart.recyclerview.GridItemDecoration;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.ViewUtil;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipRightActivity */
/* compiled from: VipRightActivity.kt */
public final class VipRightActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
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
        return R.layout.activity_vip_right;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* renamed from: com.one.tomato.mvp.ui.vip.ui.VipRightActivity$Companion */
    /* compiled from: VipRightActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent();
            intent.setClass(context, VipRightActivity.class);
            context.startActivity(intent);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        initTitleBar();
        TextView titleTV = getTitleTV();
        if (titleTV != null) {
            titleTV.setText(R.string.vip_right);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        initVipRight();
        initVipExplain();
    }

    private final void initVipRight() {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = (T) new ArrayList();
        String[] stringArray = getResources().getStringArray(R.array.vip_right_compare_list);
        Intrinsics.checkExpressionValueIsNotNull(stringArray, "resources.getStringArray…y.vip_right_compare_list)");
        ref$ObjectRef.element.addAll(ArraysKt.asList(stringArray));
        VipRightActivity$initVipRight$adapter$1 vipRightActivity$initVipRight$adapter$1 = new VipRightActivity$initVipRight$adapter$1(this, ref$ObjectRef, getMContext(), R.layout.item_credit_rule, ref$ObjectRef.element, (RecyclerView) _$_findCachedViewById(R$id.recyclerView));
        GridItemDecoration.Builder builder = new GridItemDecoration.Builder(getMContext());
        builder.setVerticalSpan(R.dimen.common_divider);
        builder.setHorizontalSpan(R.dimen.common_divider);
        builder.setColor(getResources().getColor(R.color.divider));
        builder.setShowLastLine(false);
        ((RecyclerView) _$_findCachedViewById(R$id.recyclerView)).addItemDecoration(builder.build());
        ((RecyclerView) _$_findCachedViewById(R$id.recyclerView)).setLayoutManager(new BaseGridLayoutManager(getMContext(), 3));
        ((RecyclerView) _$_findCachedViewById(R$id.recyclerView)).setAdapter(vipRightActivity$initVipRight$adapter$1);
        vipRightActivity$initVipRight$adapter$1.setEnableLoadMore(false);
    }

    private final void initVipExplain() {
        ViewUtil.initTextViewWithSpannableString((TextView) _$_findCachedViewById(R$id.tv_vip_right_explain_list5), new String[]{AppUtil.getString(R.string.vip_right_explain_list5_1), AppUtil.getString(R.string.potato_tip5), "@", AppUtil.getString(R.string.vip_right_explain_list5_2)}, new String[]{String.valueOf(Color.parseColor("#646464")), String.valueOf(Color.parseColor("#149eff")), String.valueOf(Color.parseColor("#646464")), String.valueOf(Color.parseColor("#646464"))}, new String[]{"16", "16", "16", "16"});
        ((TextView) _$_findCachedViewById(R$id.tv_vip_right_explain_list5)).setOnClickListener(VipRightActivity$initVipExplain$1.INSTANCE);
    }
}
