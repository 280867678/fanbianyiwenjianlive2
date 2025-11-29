package com.one.tomato.mvp.ui.peripheral.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.mcxtzhang.indexlib.IndexBar.widget.IndexBar;
import com.mcxtzhang.indexlib.suspension.SuspensionDecoration;
import com.one.tomato.R$id;
import com.one.tomato.entity.CityBean;
import com.one.tomato.entity.db.CityDBean;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity;
import com.one.tomato.mvp.ui.peripheral.adapter.CityCodeAdapter;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.widget.ClearEditText;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.anko.AsyncKt;

/* compiled from: CityChooseActivity.kt */
/* loaded from: classes3.dex */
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void loadMore() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void onEmptyRefresh(View view, int i) {
        Intrinsics.checkParameterIsNotNull(view, "view");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void refresh() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public CityCodeAdapter createAdapter() {
        return new CityCodeAdapter(getMContext(), getRecyclerView());
    }

    /* compiled from: CityChooseActivity.kt */
    /* loaded from: classes3.dex */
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
        ((ClearEditText) _$_findCachedViewById(R$id.et_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.one.tomato.mvp.ui.peripheral.view.CityChooseActivity$initView$1
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 3) {
                    return false;
                }
                ClearEditText et_input = (ClearEditText) CityChooseActivity.this._$_findCachedViewById(R$id.et_input);
                Intrinsics.checkExpressionValueIsNotNull(et_input, "et_input");
                String obj = et_input.getText().toString();
                int length = obj.length() - 1;
                int i2 = 0;
                boolean z = false;
                while (i2 <= length) {
                    boolean z2 = obj.charAt(!z ? i2 : length) <= ' ';
                    if (!z) {
                        if (!z2) {
                            z = true;
                        } else {
                            i2++;
                        }
                    } else if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                }
                String obj2 = obj.subSequence(i2, length + 1).toString();
                if (TextUtils.isEmpty(obj2)) {
                    return true;
                }
                ArrayList<CityDBean> cityList = DBUtil.getCityList(obj2);
                Intrinsics.checkExpressionValueIsNotNull(cityList, "DBUtil.getCityList(content)");
                if (cityList == null || cityList.isEmpty()) {
                    CityChooseActivity.this.onEmpty("");
                } else {
                    CityChooseActivity.this.updateData(cityList);
                }
                ((ClearEditText) CityChooseActivity.this._$_findCachedViewById(R$id.et_input)).setSelection(obj2.length());
                return true;
            }
        });
        ((ClearEditText) _$_findCachedViewById(R$id.et_input)).addTextChangedListener(new TextWatcher() { // from class: com.one.tomato.mvp.ui.peripheral.view.CityChooseActivity$initView$2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkParameterIsNotNull(s, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkParameterIsNotNull(s, "s");
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                ArrayList arrayList;
                ArrayList arrayList2;
                Intrinsics.checkParameterIsNotNull(s, "s");
                if (s.toString().length() == 0) {
                    arrayList = CityChooseActivity.this.countryDBList;
                    if (!arrayList.isEmpty()) {
                        CityChooseActivity cityChooseActivity = CityChooseActivity.this;
                        arrayList2 = cityChooseActivity.countryDBList;
                        cityChooseActivity.updateData(arrayList2);
                        return;
                    }
                    return;
                }
                ClearEditText et_input = (ClearEditText) CityChooseActivity.this._$_findCachedViewById(R$id.et_input);
                Intrinsics.checkExpressionValueIsNotNull(et_input, "et_input");
                String obj = et_input.getText().toString();
                int length = obj.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean z2 = obj.charAt(!z ? i : length) <= ' ';
                    if (!z) {
                        if (!z2) {
                            z = true;
                        } else {
                            i++;
                        }
                    } else if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                }
                ArrayList<CityDBean> cityList = DBUtil.getCityList(obj.subSequence(i, length + 1).toString());
                Intrinsics.checkExpressionValueIsNotNull(cityList, "DBUtil.getCityList(content)");
                if (cityList == null || cityList.isEmpty()) {
                    CityChooseActivity.this.onEmpty("");
                } else {
                    CityChooseActivity.this.updateData(cityList);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void initRecyclerView() {
        super.initRecyclerView();
        this.suspensionDecoration = new SuspensionDecoration(this, this.mDatas);
        SuspensionDecoration suspensionDecoration = this.suspensionDecoration;
        if (suspensionDecoration != null) {
            suspensionDecoration.setColorTitleBg(Color.parseColor("#F5F5F7"));
        }
        SuspensionDecoration suspensionDecoration2 = this.suspensionDecoration;
        if (suspensionDecoration2 != null) {
            suspensionDecoration2.setColorTitleFont(Color.parseColor("#121213"));
        }
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            SuspensionDecoration suspensionDecoration3 = this.suspensionDecoration;
            if (suspensionDecoration3 != null) {
                recyclerView.addItemDecoration(suspensionDecoration3);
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

    @Override // com.one.tomato.mvp.base.view.IBaseView
    public void onEmpty(Object obj) {
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        CityCodeAdapter adapter = getAdapter();
        if (adapter != null) {
            adapter.setEmptyViewState(2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateData(ArrayList<CityDBean> arrayList) {
        this.mDatas.clear();
        CityBean cityBean = new CityBean("北京", "110");
        CityBean top2 = cityBean.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top2, "cityBean.setTop(true)");
        top2.setBaseIndexTag("↑");
        this.mDatas.add(cityBean);
        CityBean cityBean2 = new CityBean("上海", "111");
        CityBean top3 = cityBean2.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top3, "cityBean1.setTop(true)");
        top3.setBaseIndexTag("↑");
        this.mDatas.add(cityBean2);
        CityBean cityBean3 = new CityBean("广州", "112");
        CityBean top4 = cityBean3.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top4, "cityBean2.setTop(true)");
        top4.setBaseIndexTag("↑");
        this.mDatas.add(cityBean3);
        CityBean cityBean4 = new CityBean("深圳", "113");
        CityBean top5 = cityBean4.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top5, "cityBean3.setTop(true)");
        top5.setBaseIndexTag("↑");
        this.mDatas.add(cityBean4);
        CityBean cityBean5 = new CityBean("成都", "114");
        CityBean top6 = cityBean5.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top6, "cityBean4.setTop(true)");
        top6.setBaseIndexTag("↑");
        this.mDatas.add(cityBean5);
        CityBean cityBean6 = new CityBean("武汉", "115");
        CityBean top7 = cityBean6.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top7, "cityBean5.setTop(true)");
        top7.setBaseIndexTag("↑");
        this.mDatas.add(cityBean6);
        CityBean cityBean7 = new CityBean("长沙", "116");
        CityBean top8 = cityBean7.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top8, "cityBean6.setTop(true)");
        top8.setBaseIndexTag("↑");
        this.mDatas.add(cityBean7);
        CityBean cityBean8 = new CityBean("重庆", "117");
        CityBean top9 = cityBean8.setTop(true);
        Intrinsics.checkExpressionValueIsNotNull(top9, "cityBean7.setTop(true)");
        top9.setBaseIndexTag("↑");
        this.mDatas.add(cityBean8);
        Iterator<CityDBean> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            CityDBean countryDB = it2.next();
            ArrayList<CityBean> arrayList2 = this.mDatas;
            Intrinsics.checkExpressionValueIsNotNull(countryDB, "countryDB");
            arrayList2.add(new CityBean(countryDB.getCityName(), countryDB.getCityCode()));
        }
        CityCodeAdapter adapter = getAdapter();
        if (adapter != null) {
            adapter.setNewData(this.mDatas);
        }
        CityCodeAdapter adapter2 = getAdapter();
        if (adapter2 != null) {
            adapter2.setEnableLoadMore(false);
        }
        IndexBar needRealIndex = ((IndexBar) _$_findCachedViewById(R$id.indexBar)).setmPressedShowTextView((TextView) _$_findCachedViewById(R$id.tvSideBarHint)).setNeedRealIndex(false);
        RecyclerView recyclerView = getRecyclerView();
        RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        if (layoutManager != null) {
            needRealIndex.setmLayoutManager((LinearLayoutManager) layoutManager);
            IndexBar indexBar = (IndexBar) _$_findCachedViewById(R$id.indexBar);
            Intrinsics.checkExpressionValueIsNotNull(indexBar, "indexBar");
            indexBar.setVisibility(0);
            ((IndexBar) _$_findCachedViewById(R$id.indexBar)).setmSourceDatas(this.mDatas).invalidate();
            SuspensionDecoration suspensionDecoration = this.suspensionDecoration;
            if (suspensionDecoration != null) {
                suspensionDecoration.setmDatas(this.mDatas);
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
        CityBean item;
        CityBean item2;
        Intent intent = new Intent();
        CityCodeAdapter adapter = getAdapter();
        String str = null;
        intent.putExtra("city_name", (adapter == null || (item2 = adapter.getItem(i)) == null) ? null : item2.getCityName());
        CityCodeAdapter adapter2 = getAdapter();
        if (!(adapter2 == null || (item = adapter2.getItem(i)) == null)) {
            str = item.getCityCode();
        }
        intent.putExtra("city_code", str);
        setResult(-1, intent);
        finish();
    }
}
