package com.niming.weipa.p298ui.profile.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.p298ui.profile.ProfileLikeOrUnLockFragment;
import com.niming.weipa.p298ui.profile.adapter.CommonViewPagerAdapter;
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

/* compiled from: LikeAndUnlockActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010J\b\u0010\u0014\u001a\u00020\u0012H\u0002J\u0012\u0010\u0015\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0012H\u0002J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R*\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0004j\b\u0012\u0004\u0012\u00020\f`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u001d"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/LikeAndUnlockActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "fragmentList", "Ljava/util/ArrayList;", "Lcom/niming/weipa/ui/profile/ProfileLikeOrUnLockFragment;", "Lkotlin/collections/ArrayList;", "getFragmentList", "()Ljava/util/ArrayList;", "setFragmentList", "(Ljava/util/ArrayList;)V", "titles", "", "getTitles", "setTitles", "getViewRes", "", "handleTab", "", "position", "initTabLayout", "initView", "savedInstanceState", "Landroid/os/Bundle;", "initViewPager", "viewListener", "v", "Landroid/view/View;", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.activity.LikeAndUnlockActivity */
/* loaded from: classes2.dex */
public final class LikeAndUnlockActivity extends BaseActivity {

    /* renamed from: a */
    public static final C5998a f31248a = new C5998a(null);
    @NotNull

    /* renamed from: b */
    private ArrayList<String> f31249b = CommonExt.m6539a("收藏", "解鎖");
    @NotNull

    /* renamed from: c */
    private ArrayList<ProfileLikeOrUnLockFragment> f31250c = CommonExt.m6539a(ProfileLikeOrUnLockFragment.f31376k.m8223a(true), ProfileLikeOrUnLockFragment.f31376k.m8223a(false));

    /* renamed from: d */
    private HashMap f31251d;

    @JvmStatic
    /* renamed from: a */
    public static final void m8475a(@NotNull Context context) {
        f31248a.m8466a(context);
    }

    /* renamed from: b */
    public View m8471b(int i) {
        if (this.f31251d == null) {
            this.f31251d = new HashMap();
        }
        View view = (View) this.f31251d.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31251d.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: c */
    public void m8469c() {
        HashMap hashMap = this.f31251d;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_like_and_unlock;
    }

    @NotNull
    /* renamed from: a */
    public final ArrayList<String> m8477a() {
        return this.f31249b;
    }

    /* renamed from: a */
    public final void m8473a(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f31249b = arrayList;
    }

    @NotNull
    /* renamed from: b */
    public final ArrayList<ProfileLikeOrUnLockFragment> m8472b() {
        return this.f31250c;
    }

    /* renamed from: b */
    public final void m8470b(@NotNull ArrayList<ProfileLikeOrUnLockFragment> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f31250c = arrayList;
    }

    /* compiled from: LikeAndUnlockActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/LikeAndUnlockActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.LikeAndUnlockActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5998a {
        private C5998a() {
        }

        public /* synthetic */ C5998a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m8466a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, LikeAndUnlockActivity.class));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) m8471b(C5205R.C5207id.titleView));
        m8468d();
        m8467e();
    }

    /* compiled from: LikeAndUnlockActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/LikeAndUnlockActivity$initViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.LikeAndUnlockActivity$b */
    /* loaded from: classes2.dex */
    public static final class C5999b implements ViewPager.AbstractC1246d {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: b */
        public void mo6017b(int i) {
        }

        C5999b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            LikeAndUnlockActivity.this.m8476a(i);
        }
    }

    /* renamed from: d */
    private final void m8468d() {
        ViewPager viewpager = (ViewPager) m8471b(C5205R.C5207id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(viewpager, "viewpager");
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "supportFragmentManager");
        viewpager.setAdapter(new CommonViewPagerAdapter(supportFragmentManager, this.f31250c, this.f31249b));
        ((ViewPager) m8471b(C5205R.C5207id.viewpager)).m35130a(new C5999b());
        SmartTabLayout pageTab = (SmartTabLayout) m8471b(C5205R.C5207id.pageTab);
        Intrinsics.checkExpressionValueIsNotNull(pageTab, "pageTab");
        m8474a(pageTab);
    }

    /* compiled from: LikeAndUnlockActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/LikeAndUnlockActivity$viewListener$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayout", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.LikeAndUnlockActivity$c */
    /* loaded from: classes2.dex */
    public static final class ViewTreeObserver$OnGlobalLayoutListenerC6000c implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        final /* synthetic */ View f31254b;

        ViewTreeObserver$OnGlobalLayoutListenerC6000c(View view) {
            this.f31254b = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.f31254b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.f31254b.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            LikeAndUnlockActivity.this.m8476a(0);
        }
    }

    /* renamed from: a */
    private final void m8474a(View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC6000c(view));
    }

    /* renamed from: e */
    private final void m8467e() {
        ((SmartTabLayout) m8471b(C5205R.C5207id.pageTab)).setViewPager((ViewPager) m8471b(C5205R.C5207id.viewpager));
    }

    /* renamed from: a */
    public final void m8476a(int i) {
        int size = this.f31249b.size();
        for (int i2 = 0; i2 < size; i2++) {
            TextView tvTitle = (TextView) ((SmartTabLayout) m8471b(C5205R.C5207id.pageTab)).m6039a(i2).findViewById(R.id.custom_text);
            if (i2 == i) {
                tvTitle.setTextColor(getResources().getColor(R.color.color_text_white));
                Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
                tvTitle.setTypeface(Typeface.defaultFromStyle(1));
            } else {
                tvTitle.setTextColor(getResources().getColor(R.color.color_text_gray));
                Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
                tvTitle.setTypeface(Typeface.defaultFromStyle(0));
            }
        }
    }
}
