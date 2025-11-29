package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.p001v4.app.FragmentManager;
import android.support.p001v4.view.ViewPager;
import com.blmvl.blvl.fragment.MyTicketFragment;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomMagicIndicatorUtil;
import p067e.p130f.p131a.p135d.ComViewPagerHelper;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView;

/* loaded from: classes.dex */
public class MyTicketActivity extends AbsActivity {

    /* renamed from: com.blmvl.blvl.activity.MyTicketActivity$a */
    /* loaded from: classes.dex */
    public class C0647a extends ComViewPagerHelper {
        public C0647a(Context context, Activity activity, List list, List list2, List list3, FragmentManager fragmentManager) {
            super(context, activity, list, list2, list3, fragmentManager);
        }

        @Override // p067e.p130f.p131a.p135d.ComViewPagerHelper
        /* renamed from: a */
        public IPagerTitleView mo9153a(Context context, int i, ViewPager viewPager, List<String> list, List<Integer> list2) {
            return CustomMagicIndicatorUtil.m9467a(context, i, list, viewPager);
        }

        @Override // p067e.p130f.p131a.p135d.ComViewPagerHelper
        /* renamed from: a */
        public boolean mo9157a() {
            return true;
        }

        @Override // p067e.p130f.p131a.p135d.ComViewPagerHelper
        /* renamed from: c */
        public IPagerIndicator mo9144c(Context context) {
            return CustomMagicIndicatorUtil.m9469a(context, MyTicketActivity.this.getResources().getColor(R.color.color_fcd935));
        }
    }

    /* renamed from: G */
    public final void m21000G() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(R.string.str_available_use));
        arrayList.add(getString(R.string.str_used));
        arrayList.add(getString(R.string.str_expired));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(MyTicketFragment.m20392a(1));
        arrayList2.add(MyTicketFragment.m20392a(2));
        arrayList2.add(MyTicketFragment.m20392a(3));
        new C0647a(this, this, arrayList, arrayList2, null, getSupportFragmentManager());
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(getString(R.string.str_my_ticket));
        m21000G();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_my_ticket;
    }
}
