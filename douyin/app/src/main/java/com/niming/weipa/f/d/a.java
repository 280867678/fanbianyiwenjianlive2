package com.niming.weipa.f.d;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.b.g;
import com.niming.framework.basedb.h;
import com.niming.framework.net.Result;
import com.niming.weipa.R;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.LabelModel;
import com.niming.weipa.ui.focus_on.activity.FindActivity;
import com.niming.weipa.ui.focus_on.adapter.c0;
import com.niming.weipa.utils.j;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VideoTabFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fJ\b\u0010\u0010\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\b\u0010\u0012\u001a\u00020\u000eH\u0002J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0002J\u0012\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0002J\u0010\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0015H\u0002R*\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/niming/weipa/ui/video/VideoTabFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "tabTitle", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/LabelModel;", "Lkotlin/collections/ArrayList;", "getTabTitle", "()Ljava/util/ArrayList;", "setTabTitle", "(Ljava/util/ArrayList;)V", "getViewRes", "", "handleTab", "", "position", "initListener", "initSearchNum", "initTabLayout", "initView", "view", "Landroid/view/View;", "initViewPager", "onClick", "v", "searchRecommendType", "viewListener", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class a extends com.niming.weipa.base.a {
    public static final C0296a D0 = new C0296a(null);
    @NotNull
    private ArrayList<LabelModel> B0 = j.a(new LabelModel[0]);
    private HashMap C0;

    /* compiled from: VideoTabFragment.kt */
    /* renamed from: com.niming.weipa.f.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0296a {
        private C0296a() {
        }

        @NotNull
        public final a a() {
            Bundle bundle = new Bundle();
            a aVar = new a();
            aVar.setArguments(bundle);
            return aVar;
        }

        public /* synthetic */ C0296a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FindActivity.a aVar = FindActivity.r0;
            Activity activity = ((com.niming.framework.base.a) a.this).q0;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }
    }

    /* compiled from: VideoTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c implements ViewPager.h {
        c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageSelected(int i) {
            a.this.b(i);
        }
    }

    /* compiled from: VideoTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends com.niming.weipa.e.a {
        d() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = g.a(result.getData(), LabelModel.class);
                LabelModel labelModel = new LabelModel();
                labelModel.setTitle("关注");
                LabelModel labelModel2 = new LabelModel();
                labelModel2.setTitle("推荐");
                a2.add(0, labelModel);
                a2.add(1, labelModel2);
                a aVar = a.this;
                if (a2 != null) {
                    aVar.a((ArrayList) a2);
                    a.this.y();
                    a.this.x();
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.LabelModel> /* = java.util.ArrayList<com.niming.weipa.model.LabelModel> */");
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: VideoTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ View p0;

        e(View view) {
            this.p0 = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.p0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.p0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            ViewPager viewPager = (ViewPager) a.this.a(R.id.viewpager);
            if (viewPager != null) {
                viewPager.setCurrentItem(1);
            }
        }
    }

    private final void v() {
        ((TextView) a(R.id.tv_search)).setOnClickListener(new b());
    }

    private final void w() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null) {
            AuthLoginDeviceModel.ConfigBean config = authLoginDeviceModel.getConfig();
            Intrinsics.checkExpressionValueIsNotNull(config, "config");
            AuthLoginDeviceModel.ConfigBean.RuleBean rule = config.getRule();
            Intrinsics.checkExpressionValueIsNotNull(rule, "config.rule");
            if (rule.getVideo_all() == null) {
                TextView tv_search = (TextView) a(R.id.tv_search);
                Intrinsics.checkExpressionValueIsNotNull(tv_search, "tv_search");
                tv_search.setHint("搜索10万个视频");
                return;
            }
            TextView tv_search2 = (TextView) a(R.id.tv_search);
            Intrinsics.checkExpressionValueIsNotNull(tv_search2, "tv_search");
            StringBuilder sb = new StringBuilder();
            sb.append("搜索");
            AuthLoginDeviceModel.ConfigBean.RuleBean rule2 = config.getRule();
            Intrinsics.checkExpressionValueIsNotNull(rule2, "config.rule");
            sb.append(rule2.getVideo_all());
            sb.append("个视频");
            tv_search2.setHint(sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x() {
        SmartTabLayout smartTabLayout = (SmartTabLayout) a(R.id.tabLayout);
        if (smartTabLayout != null) {
            smartTabLayout.setViewPager((ViewPager) a(R.id.viewpager));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y() {
        ViewPager viewPager = (ViewPager) a(R.id.viewpager);
        if (viewPager != null) {
            viewPager.setAdapter(new c0(this.B0, getChildFragmentManager()));
        }
        ViewPager viewpager = (ViewPager) a(R.id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(viewpager, "viewpager");
        viewpager.setOffscreenPageLimit(1);
        ViewPager viewPager2 = (ViewPager) a(R.id.viewpager);
        if (viewPager2 != null) {
            viewPager2.a(new c());
        }
        if (((ViewPager) a(R.id.viewpager)) != null) {
            ViewPager viewpager2 = (ViewPager) a(R.id.viewpager);
            Intrinsics.checkExpressionValueIsNotNull(viewpager2, "viewpager");
            b(viewpager2);
        }
    }

    private final void z() {
        com.niming.weipa.e.c.b().q(new d());
    }

    public View a(int i) {
        if (this.C0 == null) {
            this.C0 = new HashMap();
        }
        View view = (View) this.C0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.C0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_tab_video;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    public void t() {
        HashMap hashMap = this.C0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final ArrayList<LabelModel> u() {
        return this.B0;
    }

    private final void b(View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new e(view));
    }

    public final void a(@NotNull ArrayList<LabelModel> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.B0 = arrayList;
    }

    public final void b(int i) {
        View a2;
        int size = this.B0.size();
        for (int i2 = 0; i2 < size; i2++) {
            SmartTabLayout smartTabLayout = (SmartTabLayout) a(R.id.tabLayout);
            TextView textView = (smartTabLayout == null || (a2 = smartTabLayout.a(i2)) == null) ? null : (TextView) a2.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.custom_text);
            if (i2 == i) {
                if (textView != null) {
                    textView.setTextSize(20.0f);
                }
                if (textView != null) {
                    textView.setTextColor(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.white));
                }
                if (textView != null) {
                    textView.setTypeface(Typeface.defaultFromStyle(1));
                }
            } else {
                if (textView != null) {
                    textView.setTextSize(16.0f);
                }
                if (textView != null) {
                    textView.setTextColor(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_white_a60));
                }
                if (textView != null) {
                    textView.setTypeface(Typeface.defaultFromStyle(0));
                }
            }
        }
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.a(view);
        w();
        v();
        z();
    }
}
