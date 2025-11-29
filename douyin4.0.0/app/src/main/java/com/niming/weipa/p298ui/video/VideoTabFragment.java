package com.niming.weipa.p298ui.video;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.LabelModel;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.FindActivity;
import com.niming.weipa.p298ui.focus_on.adapter.VideoTabChildAdapter;
import com.niming.weipa.utils.CommonExt;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fJ\b\u0010\u0010\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\b\u0010\u0012\u001a\u00020\u000eH\u0002J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0002J\u0012\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0002J\u0010\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0015H\u0002R*\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u001c"}, m3940d2 = {"Lcom/niming/weipa/ui/video/VideoTabFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "tabTitle", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/LabelModel;", "Lkotlin/collections/ArrayList;", "getTabTitle", "()Ljava/util/ArrayList;", "setTabTitle", "(Ljava/util/ArrayList;)V", "getViewRes", "", "handleTab", "", "position", "initListener", "initSearchNum", "initTabLayout", "initView", "view", "Landroid/view/View;", "initViewPager", "onClick", "v", "searchRecommendType", "viewListener", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.b.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class VideoTabFragment extends AbstractC5212a {

    /* renamed from: j */
    public static final C5297a f29426j = new C5297a(null);
    @NotNull

    /* renamed from: k */
    private ArrayList<LabelModel> f29427k = CommonExt.m6539a(new LabelModel[0]);

    /* renamed from: l */
    private HashMap f29428l;

    /* renamed from: b */
    public View m11036b(int i) {
        if (this.f29428l == null) {
            this.f29428l = new HashMap();
        }
        View view = (View) this.f29428l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f29428l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_tab_video;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m11031s();
    }

    /* renamed from: s */
    public void m11031s() {
        HashMap hashMap = this.f29428l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m11037a(@NotNull ArrayList<LabelModel> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f29427k = arrayList;
    }

    @NotNull
    /* renamed from: r */
    public final ArrayList<LabelModel> m11032r() {
        return this.f29427k;
    }

    /* compiled from: VideoTabFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/video/VideoTabFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/video/VideoTabFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.b.a$a */
    /* loaded from: classes2.dex */
    public static final class C5297a {
        private C5297a() {
        }

        public /* synthetic */ C5297a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final VideoTabFragment m11025a() {
            Bundle bundle = new Bundle();
            VideoTabFragment aVar = new VideoTabFragment();
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6934a(view);
        m11027w();
        m11030t();
        m11026x();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoTabFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.b.a$b */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5298b implements View.OnClickListener {
        View$OnClickListenerC5298b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FindActivity.C5514a aVar = FindActivity.f29949c;
            Activity activity = VideoTabFragment.this.f28719c;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m10360a(activity);
        }
    }

    /* renamed from: t */
    private final void m11030t() {
        ((TextView) m11036b(C5205R.C5207id.tv_search)).setOnClickListener(new View$OnClickListenerC5298b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public final void m11029u() {
        SmartTabLayout smartTabLayout = (SmartTabLayout) m11036b(C5205R.C5207id.tabLayout);
        if (smartTabLayout != null) {
            smartTabLayout.setViewPager((ViewPager) m11036b(C5205R.C5207id.viewpager));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public final void m11028v() {
        ViewPager viewPager = (ViewPager) m11036b(C5205R.C5207id.viewpager);
        if (viewPager != null) {
            viewPager.setAdapter(new VideoTabChildAdapter(this.f29427k, getChildFragmentManager()));
        }
        ViewPager viewpager = (ViewPager) m11036b(C5205R.C5207id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(viewpager, "viewpager");
        viewpager.setOffscreenPageLimit(1);
        ViewPager viewPager2 = (ViewPager) m11036b(C5205R.C5207id.viewpager);
        if (viewPager2 != null) {
            viewPager2.m35130a(new C5299c());
        }
        if (((ViewPager) m11036b(C5205R.C5207id.viewpager)) != null) {
            ViewPager viewpager2 = (ViewPager) m11036b(C5205R.C5207id.viewpager);
            Intrinsics.checkExpressionValueIsNotNull(viewpager2, "viewpager");
            m11035b(viewpager2);
        }
    }

    /* compiled from: VideoTabFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, m3940d2 = {"com/niming/weipa/ui/video/VideoTabFragment$initViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.b.a$c */
    /* loaded from: classes2.dex */
    public static final class C5299c implements ViewPager.AbstractC1246d {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: b */
        public void mo6017b(int i) {
        }

        C5299c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            VideoTabFragment.this.m11040a(i);
        }
    }

    /* compiled from: VideoTabFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3940d2 = {"com/niming/weipa/ui/video/VideoTabFragment$viewListener$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayout", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.b.a$e */
    /* loaded from: classes2.dex */
    public static final class ViewTreeObserver$OnGlobalLayoutListenerC5301e implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        final /* synthetic */ View f29433b;

        ViewTreeObserver$OnGlobalLayoutListenerC5301e(View view) {
            this.f29433b = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.f29433b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.f29433b.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            ViewPager viewPager = (ViewPager) VideoTabFragment.this.m11036b(C5205R.C5207id.viewpager);
            if (viewPager != null) {
                viewPager.setCurrentItem(1);
            }
        }
    }

    /* renamed from: b */
    private final void m11035b(View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5301e(view));
    }

    /* renamed from: a */
    public final void m11040a(int i) {
        View a;
        int size = this.f29427k.size();
        for (int i2 = 0; i2 < size; i2++) {
            SmartTabLayout smartTabLayout = (SmartTabLayout) m11036b(C5205R.C5207id.tabLayout);
            TextView textView = (smartTabLayout == null || (a = smartTabLayout.m6039a(i2)) == null) ? null : (TextView) a.findViewById(R.id.custom_text);
            if (i2 == i) {
                if (textView != null) {
                    textView.setTextSize(20.0f);
                }
                if (textView != null) {
                    textView.setTextColor(getResources().getColor(R.color.white));
                }
                if (textView != null) {
                    textView.setTypeface(Typeface.defaultFromStyle(1));
                }
            } else {
                if (textView != null) {
                    textView.setTextSize(16.0f);
                }
                if (textView != null) {
                    textView.setTextColor(getResources().getColor(R.color.color_white_a60));
                }
                if (textView != null) {
                    textView.setTypeface(Typeface.defaultFromStyle(0));
                }
            }
        }
    }

    /* renamed from: w */
    private final void m11027w() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null) {
            AuthLoginDeviceModel.ConfigBean config = authLoginDeviceModel.getConfig();
            Intrinsics.checkExpressionValueIsNotNull(config, "config");
            AuthLoginDeviceModel.ConfigBean.RuleBean rule = config.getRule();
            Intrinsics.checkExpressionValueIsNotNull(rule, "config.rule");
            if (rule.getVideo_all() == null) {
                TextView tv_search = (TextView) m11036b(C5205R.C5207id.tv_search);
                Intrinsics.checkExpressionValueIsNotNull(tv_search, "tv_search");
                tv_search.setHint("搜索10万个视频");
                return;
            }
            TextView tv_search2 = (TextView) m11036b(C5205R.C5207id.tv_search);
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

    /* compiled from: VideoTabFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/video/VideoTabFragment$searchRecommendType$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.b.a$d */
    /* loaded from: classes2.dex */
    public static final class C5300d extends AbsHttpCallback {
        C5300d() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), LabelModel.class);
                LabelModel labelModel = new LabelModel();
                labelModel.setTitle("关注");
                LabelModel labelModel2 = new LabelModel();
                labelModel2.setTitle("推荐");
                b.add(0, labelModel);
                b.add(1, labelModel2);
                VideoTabFragment aVar = VideoTabFragment.this;
                if (b != null) {
                    aVar.m11037a((ArrayList) b);
                    VideoTabFragment.this.m11028v();
                    VideoTabFragment.this.m11029u();
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.LabelModel> /* = java.util.ArrayList<com.niming.weipa.model.LabelModel> */");
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: x */
    private final void m11026x() {
        HttpHelper2.m11293a().m11146y(new C5300d());
    }
}
