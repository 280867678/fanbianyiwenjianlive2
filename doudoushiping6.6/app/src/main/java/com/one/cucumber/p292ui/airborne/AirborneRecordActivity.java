package com.one.cucumber.p292ui.airborne;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.view.ViewPager;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.ListFragmentPagerAdapter;
import com.one.cucumber.base.BaseCommonActivity;
import com.one.cucumber.main.SlidingTabLayout;
import com.one.cucumber.p292ui.airborne.fragment.RecordFragment;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.airborne.AirborneRecordActivity */
/* loaded from: classes4.dex */
public class AirborneRecordActivity extends BaseCommonActivity {

    /* renamed from: a */
    private String f31126a;

    /* renamed from: a */
    public static void m40257a(@AbstractC0208af Context context, String str) {
        Intent intent = new Intent(context, AirborneRecordActivity.class);
        intent.putExtra("id", str);
        context.startActivity(intent);
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected int mo38011a() {
        return C8607R.C8611layout.activity_airborne_record;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    public void mo38006a(@AbstractC0209ag Bundle bundle) {
        super.mo38006a(bundle);
        m41517m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    public boolean mo38007a(@AbstractC0208af Intent intent) {
        this.f31126a = intent.getStringExtra("id");
        return super.mo38007a(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: b */
    public void mo38003b() {
        super.mo38003b();
        ViewPager viewPager = (ViewPager) findViewById(C8607R.C8610id.view_pager);
        ArrayList arrayList = new ArrayList();
        arrayList.add(RecordFragment.m40231a(0, this.f31126a));
        arrayList.add(RecordFragment.m40231a(1, this.f31126a));
        ListFragmentPagerAdapter listFragmentPagerAdapter = new ListFragmentPagerAdapter(getSupportFragmentManager());
        listFragmentPagerAdapter.m41858b(arrayList);
        viewPager.setOffscreenPageLimit(arrayList.size());
        viewPager.setAdapter(listFragmentPagerAdapter);
        ((SlidingTabLayout) findViewById(C8607R.C8610id.tab_layout)).setViewPager(viewPager, getResources().getStringArray(C8607R.array.airborne_record_type));
        viewPager.setCurrentItem(1);
    }
}
