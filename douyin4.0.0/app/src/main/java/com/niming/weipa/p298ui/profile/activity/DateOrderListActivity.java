package com.niming.weipa.p298ui.profile.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.p298ui.profile.adapter.DateOrderListAdapter;
import com.niming.weipa.utils.CommonExt;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DateOrderListActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\n\u001a\u00020\u0006H\u0002¨\u0006\f"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/DateOrderListActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "getViewRes", "", "initTabLayout", "", "initView", "savedInstanceState", "Landroid/os/Bundle;", "initViewPager", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.activity.DateOrderListActivity */
/* loaded from: classes2.dex */
public final class DateOrderListActivity extends BaseActivity {

    /* renamed from: a */
    public static final C5983a f31213a = new C5983a(null);

    /* renamed from: b */
    private HashMap f31214b;

    @JvmStatic
    /* renamed from: a */
    public static final void m8536a(@NotNull Context context) {
        f31213a.m8533a(context);
    }

    /* renamed from: a */
    public View m8537a(int i) {
        if (this.f31214b == null) {
            this.f31214b = new HashMap();
        }
        View view = (View) this.f31214b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31214b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8538a() {
        HashMap hashMap = this.f31214b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_date_order_list;
    }

    /* compiled from: DateOrderListActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/DateOrderListActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.DateOrderListActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5983a {
        private C5983a() {
        }

        public /* synthetic */ C5983a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m8533a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, DateOrderListActivity.class));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) m8537a(C5205R.C5207id.titleView), "约啪订单");
        m8535b();
        m8534c();
    }

    /* renamed from: b */
    private final void m8535b() {
        ArrayList a = CommonExt.m6539a("购买订单", "销售订单");
        ViewPager viewpager = (ViewPager) m8537a(C5205R.C5207id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(viewpager, "viewpager");
        viewpager.setAdapter(new DateOrderListAdapter(a, getSupportFragmentManager()));
    }

    /* renamed from: c */
    private final void m8534c() {
        ((SmartTabLayout) m8537a(C5205R.C5207id.pageTab)).setViewPager((ViewPager) m8537a(C5205R.C5207id.viewpager));
    }
}
