package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.p001v4.app.FragmentManager;
import android.support.p001v4.view.ViewPager;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.SortTagBean;
import com.blmvl.blvl.fragment.SortTagFragment;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomMagicIndicatorUtil;
import p067e.p130f.p131a.p135d.ComViewPagerHelper;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.ListUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class VideoSortTagActivity extends AbsActivity {

    /* renamed from: b */
    public View f965b;

    /* renamed from: com.blmvl.blvl.activity.VideoSortTagActivity$a */
    /* loaded from: classes.dex */
    public class C0703a extends HttpCallback {
        public C0703a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            VideoSortTagActivity.this.finish();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9104a(str);
            }
            VideoSortTagActivity.this.finish();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            VideoSortTagActivity.this.finish();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            VideoSortTagActivity.this.f965b.setVisibility(8);
            if (!TextUtils.isEmpty(str)) {
                VideoSortTagActivity.this.m20648c(JSON.parseArray(str, SortTagBean.class));
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.VideoSortTagActivity$b */
    /* loaded from: classes.dex */
    public class C0704b extends ComViewPagerHelper {
        public C0704b(Context context, Activity activity, List list, List list2, List list3, FragmentManager fragmentManager) {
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
            return false;
        }

        @Override // p067e.p130f.p131a.p135d.ComViewPagerHelper
        /* renamed from: c */
        public IPagerIndicator mo9144c(Context context) {
            return CustomMagicIndicatorUtil.m9469a(context, VideoSortTagActivity.this.getResources().getColor(R.color.color_fcd935));
        }
    }

    /* renamed from: G */
    public final void m20652G() {
        HttpUtil.m9647r(new C0703a());
    }

    /* renamed from: c */
    public final void m20648c(List<SortTagBean> list) {
        if (ListUtil.m9075b(list)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                arrayList.add(list.get(i).getTab_name());
                arrayList2.add(SortTagFragment.m20305a(list.get(i).getTags_ary()));
            }
            new C0704b(this, this, arrayList, arrayList2, null, getSupportFragmentManager());
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_video_sort_tag;
    }

    /* renamed from: a */
    public static void m20651a(Context context) {
        IntentUtil.m9081a(context, VideoSortTagActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(getString(R.string.str_sort_tag));
        this.f965b = findViewById(R.id.view_loading);
        m20652G();
    }
}
