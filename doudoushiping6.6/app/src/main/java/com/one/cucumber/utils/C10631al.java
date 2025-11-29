package com.one.cucumber.utils;

import android.content.Context;
import com.one.cucumber.C8607R;
import com.one.cucumber.widget.PagerSlidingTabStrip;

/* renamed from: com.one.cucumber.utils.al */
/* loaded from: classes4.dex */
public class C10631al {
    /* renamed from: a */
    public static void m36598a(Context context, PagerSlidingTabStrip pagerSlidingTabStrip) {
        pagerSlidingTabStrip.setShouldExpand(true);
        pagerSlidingTabStrip.setIsShowAllTabs(false);
        pagerSlidingTabStrip.setBackgroundColor(context.getResources().getColor(C8607R.color.white));
        pagerSlidingTabStrip.setIndicatorColor(context.getResources().getColor(C8607R.color.colorPrimary));
        pagerSlidingTabStrip.setTextColor(context.getResources().getColor(C8607R.color.text_middle));
        pagerSlidingTabStrip.setSelectedTextColor(context.getResources().getColor(C8607R.color.text_dark));
    }

    /* renamed from: b */
    public static void m36597b(Context context, PagerSlidingTabStrip pagerSlidingTabStrip) {
        pagerSlidingTabStrip.setShouldExpand(true);
        pagerSlidingTabStrip.setIsShowAllTabs(false);
        pagerSlidingTabStrip.setBackgroundColor(context.getResources().getColor(C8607R.color.colorPrimary));
        pagerSlidingTabStrip.setIndicatorColor(context.getResources().getColor(C8607R.color.text_dark));
        pagerSlidingTabStrip.setTextColor(context.getResources().getColor(C8607R.color.text_middle));
        pagerSlidingTabStrip.setSelectedTextColor(context.getResources().getColor(C8607R.color.text_dark));
        pagerSlidingTabStrip.setUnderlineColor(context.getResources().getColor(C8607R.color.colorPrimary));
    }
}
