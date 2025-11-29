package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.p001v4.app.FragmentManager;
import android.support.p001v4.view.ViewPager;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.fragment.PersonalVideoCollectListFragment;
import com.blmvl.blvl.fragment.PersonalVideoListFragment;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomMagicIndicatorUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p135d.ComViewPagerHelper;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView;

/* loaded from: classes.dex */
public class MyLikeActivity extends AbsActivity {

    /* renamed from: b */
    public List<String> f621b = null;

    /* renamed from: com.blmvl.blvl.activity.MyLikeActivity$a */
    /* loaded from: classes.dex */
    public class C0646a extends ComViewPagerHelper {
        public C0646a(Context context, Activity activity, List list, List list2, List list3, FragmentManager fragmentManager) {
            super(context, activity, list, list2, list3, fragmentManager);
        }

        @Override // p067e.p130f.p131a.p135d.ComViewPagerHelper
        /* renamed from: a */
        public IPagerTitleView mo9153a(Context context, int i, ViewPager viewPager, List<String> list, List<Integer> list2) {
            return CustomMagicIndicatorUtil.m9466a(context, i, MyLikeActivity.this.f621b, viewPager, 16, MyLikeActivity.this.getResources().getColor(R.color.color_999), MyLikeActivity.this.getResources().getColor(R.color.color_1a));
        }

        @Override // p067e.p130f.p131a.p135d.ComViewPagerHelper
        /* renamed from: c */
        public IPagerIndicator mo9144c(Context context) {
            return CustomMagicIndicatorUtil.m9469a(context, MyLikeActivity.this.getResources().getColor(R.color.color_fcd935));
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.layout_my_like;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(getString(R.string.str_my_collect));
        ArrayList arrayList = new ArrayList();
        this.f621b = new ArrayList();
        arrayList.add(PersonalVideoListFragment.m20383a(2, AppUser.getInstance().getUser().getUid()));
        this.f621b.add(CustomWordUtil.m9463a((int) R.string.str_video));
        arrayList.add(PersonalVideoCollectListFragment.m20389a(2, AppUser.getInstance().getUser().getUid()));
        this.f621b.add(CustomWordUtil.m9463a((int) R.string.str_set));
        new C0646a(this, this, this.f621b, arrayList, null, getSupportFragmentManager());
    }
}
