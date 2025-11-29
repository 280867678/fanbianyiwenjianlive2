package com.niming.weipa.p274ui.discovered;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.ScreenUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.lili.dwalulu.R;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.C4800R;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.p274ui.discovered.fragment.DiscoveredDetailLongVideoFragment;
import com.niming.weipa.p274ui.discovered.fragment.DiscoveredDetailShortVideoFragment;
import com.niming.weipa.p274ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.p274ui.discovered.p275a.DiscoveredDetailFragmentAdapter;
import com.niming.weipa.utils.CommonExt;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoveredDetailActivity2.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u001bH\u0002J\u0012\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u001bH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006#"}, m3936d2 = {"Lcom/niming/weipa/ui/discovered/DiscoveredDetailActivity2;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "dataBean", "Lcom/niming/weipa/ui/discovered/model/DiscoverRecommendModel$DataBean;", "getDataBean", "()Lcom/niming/weipa/ui/discovered/model/DiscoverRecommendModel$DataBean;", "setDataBean", "(Lcom/niming/weipa/ui/discovered/model/DiscoverRecommendModel$DataBean;)V", "fragmentList", "", "Lcom/niming/weipa/base/BaseFragment;", "getFragmentList", "()Ljava/util/List;", "setFragmentList", "(Ljava/util/List;)V", "titleList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getTitleList", "()Ljava/util/ArrayList;", "setTitleList", "(Ljava/util/ArrayList;)V", "getViewRes", "", "init", "", "initTabLayout", "initUI", "initView", "savedInstanceState", "Landroid/os/Bundle;", "initViewPager", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.DiscoveredDetailActivity2 */
/* loaded from: classes2.dex */
public final class DiscoveredDetailActivity2 extends BaseActivity {

    /* renamed from: c */
    public static final C4871a f27116c = new C4871a(null);
    @NotNull

    /* renamed from: a */
    public DiscoverRecommendModel.DataBean f27117a;
    @NotNull

    /* renamed from: b */
    public List<? extends AbstractC4808a> f27118b;
    @NotNull

    /* renamed from: d */
    private ArrayList<String> f27119d = CommonExt.m6454a("短視頻", "長視頻");

    /* renamed from: e */
    private HashMap f27120e;

    /* renamed from: a */
    public View m8761a(int i) {
        if (this.f27120e == null) {
            this.f27120e = new HashMap();
        }
        View view = (View) this.f27120e.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27120e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: d */
    public void m8755d() {
        HashMap hashMap = this.f27120e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_discovered_detail2;
    }

    @NotNull
    /* renamed from: a */
    public final DiscoverRecommendModel.DataBean m8762a() {
        DiscoverRecommendModel.DataBean dataBean = this.f27117a;
        if (dataBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBean");
        }
        return dataBean;
    }

    /* renamed from: a */
    public final void m8760a(@NotNull DiscoverRecommendModel.DataBean dataBean) {
        Intrinsics.checkParameterIsNotNull(dataBean, "<set-?>");
        this.f27117a = dataBean;
    }

    /* renamed from: a */
    public final void m8759a(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f27119d = arrayList;
    }

    @NotNull
    /* renamed from: b */
    public final ArrayList<String> m8757b() {
        return this.f27119d;
    }

    /* renamed from: a */
    public final void m8758a(@NotNull List<? extends AbstractC4808a> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f27118b = list;
    }

    @NotNull
    /* renamed from: c */
    public final List<AbstractC4808a> m8756c() {
        List list = this.f27118b;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentList");
        }
        return list;
    }

    /* compiled from: DiscoveredDetailActivity2.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m3936d2 = {"Lcom/niming/weipa/ui/discovered/DiscoveredDetailActivity2$Companion;", "", "()V", TtmlNode.f17432L, "", "context", "Landroid/content/Context;", "item", "Lcom/niming/weipa/ui/discovered/model/DiscoverRecommendModel$DataBean;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredDetailActivity2$a */
    /* loaded from: classes2.dex */
    public static final class C4871a {
        private C4871a() {
        }

        public /* synthetic */ C4871a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m8751a(@NotNull Context context, @NotNull DiscoverRecommendModel.DataBean item) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(item, "item");
            Intent intent = new Intent(context, DiscoveredDetailActivity2.class);
            intent.putExtra("dataBean", item);
            context.startActivity(intent);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        Serializable serializableExtra = getIntent().getSerializableExtra("dataBean");
        if (serializableExtra != null) {
            this.f27117a = (DiscoverRecommendModel.DataBean) serializableExtra;
            AbstractC4808a[] aVarArr = new AbstractC4808a[2];
            DiscoveredDetailShortVideoFragment.C4888a aVar = DiscoveredDetailShortVideoFragment.f27157j;
            DiscoverRecommendModel.DataBean dataBean = this.f27117a;
            if (dataBean == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataBean");
            }
            aVarArr[0] = aVar.m8683a(String.valueOf(dataBean.getKey_id()));
            DiscoveredDetailLongVideoFragment.C4885a aVar2 = DiscoveredDetailLongVideoFragment.f27153j;
            DiscoverRecommendModel.DataBean dataBean2 = this.f27117a;
            if (dataBean2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataBean");
            }
            aVarArr[1] = aVar2.m8690a(String.valueOf(dataBean2.getKey_id()));
            this.f27118b = CommonExt.m6454a(aVarArr);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.discovered.model.DiscoverRecommendModel.DataBean");
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        m8754e();
    }

    /* renamed from: e */
    private final void m8754e() {
        BarUtils.m26418b((Activity) this, false);
        ScreenUtils.m26830a(this.activity);
        TitleView titleView = (TitleView) m8761a(C4800R.C4802id.titleView);
        DiscoverRecommendModel.DataBean dataBean = this.f27117a;
        if (dataBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBean");
        }
        initTitle(titleView, dataBean.getKeys_title());
        m8752g();
        m8753f();
    }

    /* renamed from: f */
    private final void m8753f() {
        ((SmartTabLayout) m8761a(C4800R.C4802id.tabLayout)).setViewPager((ViewPager) m8761a(C4800R.C4802id.viewPager));
    }

    /* renamed from: g */
    private final void m8752g() {
        ViewPager viewPager = (ViewPager) m8761a(C4800R.C4802id.viewPager);
        Intrinsics.checkExpressionValueIsNotNull(viewPager, "viewPager");
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        ArrayList<String> arrayList = this.f27119d;
        List<? extends AbstractC4808a> list = this.f27118b;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentList");
        }
        viewPager.setAdapter(new DiscoveredDetailFragmentAdapter(supportFragmentManager, arrayList, list));
    }
}
