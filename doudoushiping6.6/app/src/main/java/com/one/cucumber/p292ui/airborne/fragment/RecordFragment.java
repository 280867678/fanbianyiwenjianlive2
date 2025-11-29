package com.one.cucumber.p292ui.airborne.fragment;

import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.view.ViewPager;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.ListFragmentPagerAdapter;
import com.one.cucumber.base.BaseLazyFragment;
import com.one.cucumber.entity.AirborneSessionBean;
import com.one.cucumber.main.SlidingTabLayout;
import com.one.cucumber.p281db.DataDB;
import com.tomatolive.library.utils.GsonUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.airborne.fragment.RecordFragment */
/* loaded from: classes4.dex */
public class RecordFragment extends BaseLazyFragment {

    /* renamed from: a */
    private int f31146a = 0;

    /* renamed from: b */
    private String f31147b = "";

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.one.cucumber.ui.airborne.fragment.RecordFragment$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC9375a {

        /* renamed from: a */
        public static final int f31149a = 0;

        /* renamed from: b */
        public static final int f31150b = 1;
    }

    /* renamed from: a */
    public static RecordFragment m40231a(int i, String str) {
        RecordFragment recordFragment = new RecordFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        bundle.putString("id", str);
        recordFragment.setArguments(bundle);
        return recordFragment;
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: f */
    protected int mo37950f() {
        return C8607R.C8611layout.fragment_airborne_record;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: a */
    public boolean mo38079a(@AbstractC0209ag Bundle bundle) {
        if (bundle != null) {
            this.f31146a = bundle.getInt("type", 0);
            this.f31147b = bundle.getString("id", "");
        }
        return super.mo38079a(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: g */
    public void mo37949g() {
        super.mo37949g();
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) m41497c(C8607R.C8610id.tab_layout);
        ViewPager viewPager = (ViewPager) m41497c(C8607R.C8610id.view_pager);
        ArrayList arrayList = new ArrayList();
        List list = (List) GsonUtils.fromJson(DataDB.m41330a().m41319b(DataDB.f29442b, "").getData(), new TypeToken<List<AirborneSessionBean>>() { // from class: com.one.cucumber.ui.airborne.fragment.RecordFragment.1
        }.getType());
        String[] strArr = new String[list.size()];
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            AirborneSessionBean airborneSessionBean = (AirborneSessionBean) list.get(i2);
            strArr[i2] = airborneSessionBean.getName();
            if (TextUtils.equals(this.f31147b, airborneSessionBean.getId())) {
                i = i2;
            }
            if (this.f31146a == 0) {
                arrayList.add(PastRecordFragment.m40236d(airborneSessionBean.getId()));
            } else {
                arrayList.add(InvestRecordFragment.m40249b(airborneSessionBean.getId(), airborneSessionBean.getPeriod()));
            }
        }
        ListFragmentPagerAdapter listFragmentPagerAdapter = new ListFragmentPagerAdapter(getChildFragmentManager());
        listFragmentPagerAdapter.m41858b(arrayList);
        viewPager.setOffscreenPageLimit(arrayList.size());
        viewPager.setAdapter(listFragmentPagerAdapter);
        if (list.isEmpty()) {
            slidingTabLayout.setVisibility(8);
        } else {
            slidingTabLayout.setViewPager(viewPager, strArr);
        }
        viewPager.setCurrentItem(i);
    }
}
