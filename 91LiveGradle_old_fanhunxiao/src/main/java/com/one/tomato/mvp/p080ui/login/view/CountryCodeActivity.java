package com.one.tomato.mvp.p080ui.login.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.mcxtzhang.indexlib.IndexBar.widget.C2210IndexBar;
import com.mcxtzhang.indexlib.suspension.SuspensionDecoration;
import com.one.tomato.R$id;
import com.one.tomato.adapter.CountryDividerItemDecoration;
import com.one.tomato.entity.C2388Ad;
import com.one.tomato.entity.Country;
import com.one.tomato.entity.p079db.CountryDB;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity;
import com.one.tomato.mvp.p080ui.login.adapter.CountryCodeAdapter;
import com.one.tomato.mvp.p080ui.login.impl.ICountryCodeContact$ICountryCodeView;
import com.one.tomato.mvp.p080ui.login.presenter.CountryCodePresenter;
import com.one.tomato.thirdpart.recyclerview.BaseLinearLayoutManager;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.widget.ClearEditText;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.login.view.CountryCodeActivity */
/* compiled from: CountryCodeActivity.kt */
public final class CountryCodeActivity extends MvpBaseRecyclerViewActivity<ICountryCodeContact$ICountryCodeView, CountryCodePresenter, CountryCodeAdapter, Country> implements ICountryCodeContact$ICountryCodeView {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private final ArrayList<CountryDB> countryDBList = new ArrayList<>();
    private final ArrayList<Country> mDatas = new ArrayList<>();
    private BaseLinearLayoutManager mManager;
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

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void loadMore() {
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void refresh() {
    }

    /* renamed from: com.one.tomato.mvp.ui.login.view.CountryCodeActivity$Companion */
    /* compiled from: CountryCodeActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context, int i) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent();
            intent.setClass(context, CountryCodeActivity.class);
            ((Activity) context).startActivityForResult(intent, i);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public CountryCodeAdapter createAdapter() {
        return new CountryCodeAdapter(getMContext(), getRecyclerView());
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void onEmptyRefresh(View view, int i) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        requestCountryList();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public CountryCodePresenter createPresenter() {
        return new CountryCodePresenter();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        super.initView();
        initTitleBar();
        TextView titleTV = getTitleTV();
        if (titleTV != null) {
            titleTV.setText(R.string.country_code_title);
        }
        ((ClearEditText) _$_findCachedViewById(R$id.et_input)).setOnEditorActionListener(new CountryCodeActivity$initView$1(this));
        ((ClearEditText) _$_findCachedViewById(R$id.et_input)).addTextChangedListener(new CountryCodeActivity$initView$2(this));
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void initRecyclerView() {
        super.initRecyclerView();
        this.mManager = new BaseLinearLayoutManager(this, 1, false);
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setLayoutManager(this.mManager);
        }
        RecyclerView recyclerView2 = getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(getAdapter());
        }
        CountryCodeAdapter countryCodeAdapter = (CountryCodeAdapter) getAdapter();
        if (countryCodeAdapter != null) {
            countryCodeAdapter.setEnableLoadMore(false);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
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
        RecyclerView recyclerView2 = getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new CountryDividerItemDecoration(this, 1));
        }
        requestCountryList();
    }

    private final void requestCountryList() {
        CountryCodePresenter countryCodePresenter = (CountryCodePresenter) getMPresenter();
        if (countryCodePresenter != null) {
            countryCodePresenter.requestListFromDB();
        }
        CountryCodeAdapter countryCodeAdapter = (CountryCodeAdapter) getAdapter();
        if (countryCodeAdapter != null) {
            countryCodeAdapter.setEmptyViewState(0, null);
        }
    }

    @Override // com.one.tomato.mvp.p080ui.login.impl.ICountryCodeContact$ICountryCodeView
    public void handleCountryListFromDB(ArrayList<CountryDB> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, C2388Ad.TYPE_LIST);
        if (arrayList.isEmpty()) {
            CountryCodePresenter countryCodePresenter = (CountryCodePresenter) getMPresenter();
            if (countryCodePresenter != null) {
                countryCodePresenter.requestListFromServer();
                return;
            }
            return;
        }
        this.countryDBList.addAll(arrayList);
        updateData(arrayList);
    }

    @Override // com.one.tomato.mvp.p080ui.login.impl.ICountryCodeContact$ICountryCodeView
    public void handleCountryListFromServer(ArrayList<CountryDB> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, C2388Ad.TYPE_LIST);
        if (arrayList.isEmpty()) {
            onEmpty("");
            return;
        }
        this.countryDBList.addAll(arrayList);
        DBUtil.saveCountryList(arrayList);
        updateData(arrayList);
    }

    public void onEmpty(Object obj) {
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        CountryCodeAdapter countryCodeAdapter = (CountryCodeAdapter) getAdapter();
        if (countryCodeAdapter != null) {
            countryCodeAdapter.setEmptyViewState(2, null);
        }
    }

    @Override // com.one.tomato.mvp.base.view.IBaseView
    public void onError(String str) {
        CountryCodeAdapter countryCodeAdapter = (CountryCodeAdapter) getAdapter();
        if (countryCodeAdapter != null) {
            countryCodeAdapter.setEmptyViewState(1, null);
        }
    }

    /* access modifiers changed from: private */
    public final void updateData(ArrayList<CountryDB> arrayList) {
        this.mDatas.clear();
        Iterator<CountryDB> it = arrayList.iterator();
        while (it.hasNext()) {
            CountryDB next = it.next();
            ArrayList<Country> arrayList2 = this.mDatas;
            Intrinsics.checkExpressionValueIsNotNull(next, "countryDB");
            arrayList2.add(new Country(next.getCountryCode(), next.getCountryName()));
        }
        Country country = new Country("+86");
        Country top = country.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top, "china.setTop(true)");
        top.setBaseIndexTag("↑");
        Country country2 = new Country("+852");
        Country top2 = country2.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top2, "gang.setTop(true)");
        top2.setBaseIndexTag("↑");
        Country country3 = new Country("+853");
        Country top3 = country3.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top3, "ao.setTop(true)");
        top3.setBaseIndexTag("↑");
        Country country4 = new Country("+886");
        Country top4 = country4.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top4, "tai.setTop(true)");
        top4.setBaseIndexTag("↑");
        if (this.mDatas.contains(country4)) {
            int indexOf = this.mDatas.indexOf(country4);
            Country country5 = this.mDatas.get(indexOf);
            Intrinsics.checkExpressionValueIsNotNull(country5, "mDatas.get(index)");
            country4.setCountryName(country5.getCountryName());
            this.mDatas.remove(indexOf);
            this.mDatas.add(0, country4);
        }
        if (this.mDatas.contains(country3)) {
            int indexOf2 = this.mDatas.indexOf(country3);
            Country country6 = this.mDatas.get(indexOf2);
            Intrinsics.checkExpressionValueIsNotNull(country6, "mDatas.get(index)");
            country3.setCountryName(country6.getCountryName());
            this.mDatas.remove(indexOf2);
            this.mDatas.add(0, country3);
        }
        if (this.mDatas.contains(country2)) {
            int indexOf3 = this.mDatas.indexOf(country2);
            Country country7 = this.mDatas.get(indexOf3);
            Intrinsics.checkExpressionValueIsNotNull(country7, "mDatas.get(index)");
            country2.setCountryName(country7.getCountryName());
            this.mDatas.remove(indexOf3);
            this.mDatas.add(0, country2);
        }
        if (this.mDatas.contains(country)) {
            int indexOf4 = this.mDatas.indexOf(country);
            Country country8 = this.mDatas.get(indexOf4);
            Intrinsics.checkExpressionValueIsNotNull(country8, "mDatas.get(index)");
            country.setCountryName(country8.getCountryName());
            this.mDatas.remove(indexOf4);
            this.mDatas.add(0, country);
        }
        CountryCodeAdapter countryCodeAdapter = (CountryCodeAdapter) getAdapter();
        if (countryCodeAdapter != null) {
            countryCodeAdapter.setNewData(this.mDatas);
        }
        CountryCodeAdapter countryCodeAdapter2 = (CountryCodeAdapter) getAdapter();
        if (countryCodeAdapter2 != null) {
            countryCodeAdapter2.setEnableLoadMore(false);
        }
        ((C2210IndexBar) _$_findCachedViewById(R$id.indexBar)).setmPressedShowTextView((TextView) _$_findCachedViewById(R$id.tvSideBarHint)).setNeedRealIndex(false).setmLayoutManager(this.mManager);
        C2210IndexBar indexBar = (C2210IndexBar) _$_findCachedViewById(R$id.indexBar);
        Intrinsics.checkExpressionValueIsNotNull(indexBar, "indexBar");
        indexBar.setVisibility(0);
        ((C2210IndexBar) _$_findCachedViewById(R$id.indexBar)).setmSourceDatas(this.mDatas).invalidate();
        SuspensionDecoration suspensionDecoration2 = this.suspensionDecoration;
        if (suspensionDecoration2 != null) {
            suspensionDecoration2.setmDatas(this.mDatas);
        }
    }

    public final void onItemClick(int i) {
        Country country;
        Country country2;
        Intent intent = new Intent();
        CountryCodeAdapter countryCodeAdapter = (CountryCodeAdapter) getAdapter();
        String str = null;
        intent.putExtra("country_name", (countryCodeAdapter == null || (country2 = (Country) countryCodeAdapter.getItem(i)) == null) ? null : country2.getCountryName());
        CountryCodeAdapter countryCodeAdapter2 = (CountryCodeAdapter) getAdapter();
        if (!(countryCodeAdapter2 == null || (country = (Country) countryCodeAdapter2.getItem(i)) == null)) {
            str = country.getCountryCode();
        }
        intent.putExtra("country_code", str);
        setResult(-1, intent);
        finish();
    }
}
