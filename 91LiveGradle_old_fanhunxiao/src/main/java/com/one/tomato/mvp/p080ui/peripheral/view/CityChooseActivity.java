package com.one.tomato.mvp.p080ui.peripheral.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.support.p005v7.widget.LinearLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.mcxtzhang.indexlib.IndexBar.widget.C2210IndexBar;
import com.mcxtzhang.indexlib.suspension.SuspensionDecoration;
import com.one.tomato.R$id;
import com.one.tomato.entity.CityBean;
import com.one.tomato.entity.p079db.CityDBean;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity;
import com.one.tomato.mvp.p080ui.peripheral.adapter.CityCodeAdapter;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.widget.ClearEditText;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.anko.AsyncKt;

/* renamed from: com.one.tomato.mvp.ui.peripheral.view.CityChooseActivity */
/* compiled from: CityChooseActivity.kt */
public final class CityChooseActivity extends MvpBaseRecyclerViewActivity<IBaseView, MvpBasePresenter<IBaseView>, CityCodeAdapter, CityBean> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private final ArrayList<CityDBean> countryDBList = new ArrayList<>();
    private final ArrayList<CityBean> mDatas = new ArrayList<>();
    private SuspensionDecoration suspensionDecoration;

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
        return R.layout.activity_country_code;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void loadMore() {
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void onEmptyRefresh(View view, int i) {
        Intrinsics.checkParameterIsNotNull(view, "view");
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void refresh() {
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public CityCodeAdapter createAdapter() {
        return new CityCodeAdapter(getMContext(), getRecyclerView());
    }

    /* renamed from: com.one.tomato.mvp.ui.peripheral.view.CityChooseActivity$Companion */
    /* compiled from: CityChooseActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context, int i) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent();
            intent.setClass(context, CityChooseActivity.class);
            ((Activity) context).startActivityForResult(intent, i);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        super.initView();
        initTitleBar();
        TextView titleTV = getTitleTV();
        if (titleTV != null) {
            titleTV.setText(R.string.location_pick);
        }
        ((ClearEditText) _$_findCachedViewById(R$id.et_input)).setOnEditorActionListener(new CityChooseActivity$initView$1(this));
        ((ClearEditText) _$_findCachedViewById(R$id.et_input)).addTextChangedListener(new CityChooseActivity$initView$2(this));
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void initRecyclerView() {
        super.initRecyclerView();
        this.suspensionDecoration = new SuspensionDecoration(this, this.mDatas);
        SuspensionDecoration suspensionDecoration2 = this.suspensionDecoration;
        if (suspensionDecoration2 != null) {
            suspensionDecoration2.setColorTitleBg(Color.parseColor("#F5F5F7"));
        }
        SuspensionDecoration suspensionDecoration3 = this.suspensionDecoration;
        if (suspensionDecoration3 != null) {
            suspensionDecoration3.setColorTitleFont(Color.parseColor("#121213"));
        }
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            SuspensionDecoration suspensionDecoration4 = this.suspensionDecoration;
            if (suspensionDecoration4 != null) {
                recyclerView.addItemDecoration(suspensionDecoration4);
            } else {
                Intrinsics.throwNpe();
                throw null;
            }
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        initCity();
    }

    public void onEmpty(Object obj) {
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        CityCodeAdapter cityCodeAdapter = (CityCodeAdapter) getAdapter();
        if (cityCodeAdapter != null) {
            cityCodeAdapter.setEmptyViewState(2, null);
        }
    }

    /* access modifiers changed from: private */
    public final void updateData(ArrayList<CityDBean> arrayList) {
        this.mDatas.clear();
        CityBean cityBean = new CityBean("北京", "110");
        CityBean top = cityBean.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top, "cityBean.setTop(true)");
        top.setBaseIndexTag("↑");
        this.mDatas.add(cityBean);
        CityBean cityBean2 = new CityBean("上海", "111");
        CityBean top2 = cityBean2.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top2, "cityBean1.setTop(true)");
        top2.setBaseIndexTag("↑");
        this.mDatas.add(cityBean2);
        CityBean cityBean3 = new CityBean("广州", "112");
        CityBean top3 = cityBean3.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top3, "cityBean2.setTop(true)");
        top3.setBaseIndexTag("↑");
        this.mDatas.add(cityBean3);
        CityBean cityBean4 = new CityBean("深圳", "113");
        CityBean top4 = cityBean4.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top4, "cityBean3.setTop(true)");
        top4.setBaseIndexTag("↑");
        this.mDatas.add(cityBean4);
        CityBean cityBean5 = new CityBean("成都", "114");
        CityBean top5 = cityBean5.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top5, "cityBean4.setTop(true)");
        top5.setBaseIndexTag("↑");
        this.mDatas.add(cityBean5);
        CityBean cityBean6 = new CityBean("武汉", "115");
        CityBean top6 = cityBean6.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top6, "cityBean5.setTop(true)");
        top6.setBaseIndexTag("↑");
        this.mDatas.add(cityBean6);
        CityBean cityBean7 = new CityBean("长沙", "116");
        CityBean top7 = cityBean7.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top7, "cityBean6.setTop(true)");
        top7.setBaseIndexTag("↑");
        this.mDatas.add(cityBean7);
        CityBean cityBean8 = new CityBean("重庆", "117");
        CityBean top8 = cityBean8.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top8, "cityBean7.setTop(true)");
        top8.setBaseIndexTag("↑");
        this.mDatas.add(cityBean8);
        Iterator<CityDBean> it = arrayList.iterator();
        while (it.hasNext()) {
            CityDBean next = it.next();
            ArrayList<CityBean> arrayList2 = this.mDatas;
            Intrinsics.checkExpressionValueIsNotNull(next, "countryDB");
            arrayList2.add(new CityBean(next.getCityName(), next.getCityCode()));
        }
        CityCodeAdapter cityCodeAdapter = (CityCodeAdapter) getAdapter();
        if (cityCodeAdapter != null) {
            cityCodeAdapter.setNewData(this.mDatas);
        }
        CityCodeAdapter cityCodeAdapter2 = (CityCodeAdapter) getAdapter();
        if (cityCodeAdapter2 != null) {
            cityCodeAdapter2.setEnableLoadMore(false);
        }
        C2210IndexBar needRealIndex = ((C2210IndexBar) _$_findCachedViewById(R$id.indexBar)).setmPressedShowTextView((TextView) _$_findCachedViewById(R$id.tvSideBarHint)).setNeedRealIndex(false);
        RecyclerView recyclerView = getRecyclerView();
        RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        if (layoutManager != null) {
            needRealIndex.setmLayoutManager((LinearLayoutManager) layoutManager);
            C2210IndexBar indexBar = (C2210IndexBar) _$_findCachedViewById(R$id.indexBar);
            Intrinsics.checkExpressionValueIsNotNull(indexBar, "indexBar");
            indexBar.setVisibility(0);
            ((C2210IndexBar) _$_findCachedViewById(R$id.indexBar)).setmSourceDatas(this.mDatas).invalidate();
            SuspensionDecoration suspensionDecoration2 = this.suspensionDecoration;
            if (suspensionDecoration2 != null) {
                suspensionDecoration2.setmDatas(this.mDatas);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.support.v7.widget.LinearLayoutManager");
    }

    private final void initCity() {
        ArrayList<CityDBean> cityList = DBUtil.getCityList();
        if (!(cityList == null || cityList.isEmpty())) {
            this.countryDBList.addAll(cityList);
            updateData(cityList);
            return;
        }
        AsyncKt.doAsync$default(this, null, new CityChooseActivity$initCity$1(this), 1, null);
    }

    public final void onItemClick(int i) {
        CityBean cityBean;
        CityBean cityBean2;
        Intent intent = new Intent();
        CityCodeAdapter cityCodeAdapter = (CityCodeAdapter) getAdapter();
        String str = null;
        intent.putExtra("city_name", (cityCodeAdapter == null || (cityBean2 = (CityBean) cityCodeAdapter.getItem(i)) == null) ? null : cityBean2.getCityName());
        CityCodeAdapter cityCodeAdapter2 = (CityCodeAdapter) getAdapter();
        if (!(cityCodeAdapter2 == null || (cityBean = (CityBean) cityCodeAdapter2.getItem(i)) == null)) {
            str = cityBean.getCityCode();
        }
        intent.putExtra("city_code", str);
        setResult(-1, intent);
        finish();
    }
}
