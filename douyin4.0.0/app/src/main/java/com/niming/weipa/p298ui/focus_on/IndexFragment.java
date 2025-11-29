package com.niming.weipa.p298ui.focus_on;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.TabListModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.AllCategoriesActivity;
import com.niming.weipa.p298ui.focus_on.activity.FindActivity;
import com.niming.weipa.p298ui.focus_on.adapter.FocusOnAdapter;
import com.niming.weipa.p298ui.focus_on.manager.OnViewStateFromWindow;
import com.niming.weipa.p298ui.focus_on.widget.Ad1RecommendModelView;
import com.niming.weipa.p298ui.focus_on.widget.BaseViewHolderViewHolder;
import com.niming.weipa.p298ui.profile.activity.CreationCenterActivity;
import com.niming.weipa.p298ui.profile.activity.HistoryActivity;
import com.niming.weipa.p298ui.vip.DiamondDetailActivity;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: IndexFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 *2\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0011H\u0002J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0011H\u0002J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0018H\u0016J\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\b\u0010\u001f\u001a\u00020\u0011H\u0016J\u0018\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0016J\u0006\u0010$\u001a\u00020\u0011J\u0010\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u000eH\u0002J\u0010\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020\u0011H\u0002J\u0012\u0010)\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u0018H\u0002R*\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006+"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/IndexFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "tabTitle", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/TabListModel;", "Lkotlin/collections/ArrayList;", "getTabTitle", "()Ljava/util/ArrayList;", "setTabTitle", "(Ljava/util/ArrayList;)V", "getCurrentFragment", "Lcom/niming/weipa/ui/focus_on/RecommendedFragment;", "position", "", "getViewRes", "handleTab", "", "initListener", "initSearchNum", "initTabLayout", "initTopColor", "initView", "view", "Landroid/view/View;", "initViewPager", "onClick", "v", "onMessageEvent", "refreshEvent", "Lcom/niming/weipa/model/RefreshEvent;", "onResume", "onVisibleToUserChanged", "isVisibleToUser", "", "invokeInResumeOrPause", "renderDiamondNumUI", "setTopBg", TtmlNode.f19485z, "", "tabList", "viewListener", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.p  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class IndexFragment extends AbstractC5212a {

    /* renamed from: j */
    public static final C5634a f30236j = new C5634a(null);
    @NotNull

    /* renamed from: k */
    private ArrayList<TabListModel> f30237k = CommonExt.m6539a(new TabListModel[0]);

    /* renamed from: l */
    private HashMap f30238l;

    /* renamed from: c */
    public View m9837c(int i) {
        if (this.f30238l == null) {
            this.f30238l = new HashMap();
        }
        View view = (View) this.f30238l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30238l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_index;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9832t();
    }

    /* renamed from: t */
    public void m9832t() {
        HashMap hashMap = this.f30238l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/LinearLayout;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.p$b */
    /* loaded from: classes2.dex */
    public static final class C5635b extends Lambda implements Function1<LinearLayout, Unit> {
        C5635b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(LinearLayout linearLayout) {
            m9825a(linearLayout);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9825a(LinearLayout linearLayout) {
            AllCategoriesActivity.C5495a aVar = AllCategoriesActivity.f29916a;
            Activity activity = IndexFragment.this.f28719c;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m10449a(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.p$c */
    /* loaded from: classes2.dex */
    public static final class C5636c extends Lambda implements Function1<TextView, Unit> {
        C5636c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9824a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9824a(TextView textView) {
            FindActivity.C5514a aVar = FindActivity.f29949c;
            Activity activity = IndexFragment.this.f28719c;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m10360a(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.p$d */
    /* loaded from: classes2.dex */
    public static final class C5637d extends Lambda implements Function1<TextView, Unit> {
        C5637d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9823a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9823a(TextView textView) {
            DiamondDetailActivity.C6420a aVar = DiamondDetailActivity.f32216b;
            Activity activity = IndexFragment.this.f28719c;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m7016a(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.p$e */
    /* loaded from: classes2.dex */
    public static final class C5638e extends Lambda implements Function1<ImageView, Unit> {
        C5638e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m9822a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9822a(ImageView imageView) {
            DiamondDetailActivity.C6420a aVar = DiamondDetailActivity.f32216b;
            Activity activity = IndexFragment.this.f28719c;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m7016a(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.p$f */
    /* loaded from: classes2.dex */
    public static final class C5639f extends Lambda implements Function1<ImageView, Unit> {
        C5639f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m9821a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9821a(ImageView imageView) {
            UserInfo2 userInfo2 = IndexFragment.this.m11487m();
            Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
            if (TextUtils.isEmpty(userInfo2.getUpload_auth())) {
                ActivityJumpUtil.f32629a.m6600e(IndexFragment.this.f28719c);
                return;
            }
            CreationCenterActivity.C5968a aVar = CreationCenterActivity.f31195a;
            Activity activity = IndexFragment.this.f28719c;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m8546a(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.p$g */
    /* loaded from: classes2.dex */
    public static final class C5640g extends Lambda implements Function1<ImageView, Unit> {
        C5640g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m9820a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9820a(ImageView imageView) {
            HistoryActivity.C5987a aVar = HistoryActivity.f31236a;
            Activity activity = IndexFragment.this.f28719c;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m8481a(activity);
        }
    }

    /* renamed from: a */
    public final void m9843a(@NotNull ArrayList<TabListModel> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f30237k = arrayList;
    }

    @NotNull
    /* renamed from: r */
    public final ArrayList<TabListModel> m9834r() {
        return this.f30237k;
    }

    /* compiled from: IndexFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/IndexFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/IndexFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.p$a */
    /* loaded from: classes2.dex */
    public static final class C5634a {
        private C5634a() {
        }

        public /* synthetic */ C5634a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final IndexFragment m9826a() {
            Bundle bundle = new Bundle();
            IndexFragment pVar = new IndexFragment();
            pVar.setArguments(bundle);
            return pVar;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        v.getId();
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.niming.framework.base.BaseFragment, com.niming.framework.base.FragmentUserVisibleController.AbstractC5145b
    /* renamed from: a */
    public void mo8941a(boolean z, boolean z2) {
        super.mo8941a(z, z2);
        LogUtils.m31413b("===isVisibleToUser:" + z + "  invokeInResumeOrPause:" + z2 + "  isHidden():" + isHidden());
        StringBuilder sb = new StringBuilder();
        sb.append("===isVisible():");
        sb.append(isVisible());
        LogUtils.m31413b(sb.toString());
        if (!z || !isVisible()) {
            EventUtils.m12180c(new NoticeEvent(3));
            LogUtils.m31413b("===暂停播放");
            return;
        }
        EventUtils.m12180c(new NoticeEvent(2));
        LogUtils.m31413b("===开始可见 可以播放");
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6934a(view);
        m9830v();
        m9827y();
        m9831u();
        m9833s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m9836d(int i) {
        TabListModel tabListModel = this.f30237k.get(i);
        Intrinsics.checkExpressionValueIsNotNull(tabListModel, "tabTitle[position]");
        if (TextUtils.isEmpty(tabListModel.getBackup_background())) {
            TabListModel tabListModel2 = this.f30237k.get(i);
            Intrinsics.checkExpressionValueIsNotNull(tabListModel2, "tabTitle[position]");
            String background = tabListModel2.getBackground();
            Intrinsics.checkExpressionValueIsNotNull(background, "tabTitle[position].background");
            m9838b(background);
            return;
        }
        TabListModel tabListModel3 = this.f30237k.get(i);
        Intrinsics.checkExpressionValueIsNotNull(tabListModel3, "tabTitle[position]");
        String backup_background = tabListModel3.getBackup_background();
        Intrinsics.checkExpressionValueIsNotNull(backup_background, "tabTitle[position].backup_background");
        m9838b(backup_background);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m9838b(String str) {
        try {
            m9837c(C5205R.C5207id.topBg).setBackgroundColor(Color.parseColor(str));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final void m9835e(int i) {
        try {
            m9837c(C5205R.C5207id.topBg).setBackgroundColor(i);
        } catch (Exception unused) {
        }
    }

    /* renamed from: u */
    private final void m9831u() {
        C6545i.m6557a((LinearLayout) m9837c(C5205R.C5207id.llScreen), 0L, new C5635b(), 1, null);
        C6545i.m6557a((TextView) m9837c(C5205R.C5207id.tv_search), 0L, new C5636c(), 1, null);
        C6545i.m6557a((TextView) m9837c(C5205R.C5207id.tvDiamondNum), 0L, new C5637d(), 1, null);
        C6545i.m6557a((ImageView) m9837c(C5205R.C5207id.ivDiamond), 0L, new C5638e(), 1, null);
        C6545i.m6557a((ImageView) m9837c(C5205R.C5207id.ivCamera), 0L, new C5639f(), 1, null);
        C6545i.m6557a((ImageView) m9837c(C5205R.C5207id.ivHistory), 0L, new C5640g(), 1, null);
    }

    /* renamed from: s */
    public final void m9833s() {
        TextView tvDiamondNum = (TextView) m9837c(C5205R.C5207id.tvDiamondNum);
        Intrinsics.checkExpressionValueIsNotNull(tvDiamondNum, "tvDiamondNum");
        UserInfo2 userInfo2 = m11487m();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        tvDiamondNum.setText(String.valueOf(userInfo2.getCoins()));
    }

    /* renamed from: v */
    private final void m9830v() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null) {
            AuthLoginDeviceModel.ConfigBean config = authLoginDeviceModel.getConfig();
            Intrinsics.checkExpressionValueIsNotNull(config, "config");
            AuthLoginDeviceModel.ConfigBean.RuleBean rule = config.getRule();
            Intrinsics.checkExpressionValueIsNotNull(rule, "config.rule");
            if (rule.getVideo_all() == null) {
                TextView tv_search = (TextView) m9837c(C5205R.C5207id.tv_search);
                Intrinsics.checkExpressionValueIsNotNull(tv_search, "tv_search");
                tv_search.setHint("搜索10万个视频");
                return;
            }
            TextView tv_search2 = (TextView) m9837c(C5205R.C5207id.tv_search);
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
    /* renamed from: w */
    public final void m9829w() {
        ViewPager viewPager = (ViewPager) m9837c(C5205R.C5207id.viewpager);
        if (viewPager != null) {
            viewPager.setAdapter(new FocusOnAdapter(this.f30237k, getChildFragmentManager()));
        }
        ViewPager viewpager = (ViewPager) m9837c(C5205R.C5207id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(viewpager, "viewpager");
        viewpager.setOffscreenPageLimit(this.f30237k.size());
        ViewPager viewPager2 = (ViewPager) m9837c(C5205R.C5207id.viewpager);
        if (viewPager2 != null) {
            viewPager2.m35130a(new C5641h());
        }
        m9841b((ViewPager) m9837c(C5205R.C5207id.viewpager));
        m9828x();
    }

    /* compiled from: IndexFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, m3940d2 = {"com/niming/weipa/ui/focus_on/IndexFragment$initViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.p$h */
    /* loaded from: classes2.dex */
    public static final class C5641h implements ViewPager.AbstractC1246d {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: b */
        public void mo6017b(int i) {
        }

        C5641h() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            IndexFragment.this.m9842b(i);
            if (i == 0) {
                IndexFragment pVar = IndexFragment.this;
                Activity activity = pVar.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                pVar.m9835e(activity.getResources().getColor(R.color.main_color));
                return;
            }
            IndexFragment.this.m9836d(i);
            RecommendedFragment a = IndexFragment.this.m9849a(i);
            if (a != null) {
                a.m10470b(new C5642a(i));
            }
        }

        /* compiled from: IndexFragment.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001e\u0010\t\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0017¨\u0006\n"}, m3940d2 = {"com/niming/weipa/ui/focus_on/IndexFragment$initViewPager$1$onPageSelected$1", "Lcom/niming/weipa/ui/focus_on/manager/OnViewStateFromWindow;", "onViewAttachedToWindow", "", "holder", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "tabModel", "Lcom/niming/weipa/model/TabListModel;", "onViewDetachedFromWindow", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.ui.focus_on.p$h$a */
        /* loaded from: classes2.dex */
        public static final class C5642a implements OnViewStateFromWindow {

            /* renamed from: b */
            final /* synthetic */ int f30241b;

            C5642a(int i) {
                this.f30241b = i;
            }

            @Override // com.niming.weipa.p298ui.focus_on.manager.OnViewStateFromWindow
            @SuppressLint({"ResourceType"})
            /* renamed from: a */
            public void mo6913a(@NotNull BaseViewHolderViewHolder<RecommendBinderModel> holder, @NotNull TabListModel tabModel) {
                Intrinsics.checkParameterIsNotNull(holder, "holder");
                Intrinsics.checkParameterIsNotNull(tabModel, "tabModel");
                if (holder instanceof Ad1RecommendModelView) {
                    TabListModel tabListModel = IndexFragment.this.m9834r().get(this.f30241b);
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel, "tabTitle[position]");
                    Activity activity = IndexFragment.this.f28719c;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    tabListModel.setBackup_background(activity.getResources().getString(R.color.main_color));
                    TabListModel tabListModel2 = IndexFragment.this.m9834r().get(this.f30241b);
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel2, "tabTitle[position]");
                    Activity activity2 = IndexFragment.this.f28719c;
                    Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
                    tabListModel2.setBackup_highlight_font(activity2.getResources().getString(R.color.color_text_white));
                    TabListModel tabListModel3 = IndexFragment.this.m9834r().get(this.f30241b);
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel3, "tabTitle[position]");
                    Activity activity3 = IndexFragment.this.f28719c;
                    Intrinsics.checkExpressionValueIsNotNull(activity3, "activity");
                    tabListModel3.setBackup_small_font(activity3.getResources().getString(R.color.color_text_warm_grey));
                    IndexFragment pVar = IndexFragment.this;
                    TabListModel tabListModel4 = IndexFragment.this.m9834r().get(this.f30241b);
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel4, "tabTitle[position]");
                    String backup_background = tabListModel4.getBackup_background();
                    Intrinsics.checkExpressionValueIsNotNull(backup_background, "tabTitle[position].backup_background");
                    pVar.m9838b(backup_background);
                    IndexFragment.this.m9842b(this.f30241b);
                }
            }

            @Override // com.niming.weipa.p298ui.focus_on.manager.OnViewStateFromWindow
            /* renamed from: b */
            public void mo6912b(@NotNull BaseViewHolderViewHolder<RecommendBinderModel> holder, @NotNull TabListModel tabModel) {
                Intrinsics.checkParameterIsNotNull(holder, "holder");
                Intrinsics.checkParameterIsNotNull(tabModel, "tabModel");
                if (holder instanceof Ad1RecommendModelView) {
                    TabListModel tabListModel = IndexFragment.this.m9834r().get(this.f30241b);
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel, "tabTitle[position]");
                    String str = null;
                    tabListModel.setBackup_background(str);
                    TabListModel tabListModel2 = IndexFragment.this.m9834r().get(this.f30241b);
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel2, "tabTitle[position]");
                    tabListModel2.setBackup_highlight_font(str);
                    TabListModel tabListModel3 = IndexFragment.this.m9834r().get(this.f30241b);
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel3, "tabTitle[position]");
                    tabListModel3.setBackup_small_font(str);
                    IndexFragment pVar = IndexFragment.this;
                    TabListModel tabListModel4 = IndexFragment.this.m9834r().get(this.f30241b);
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel4, "tabTitle[position]");
                    String background = tabListModel4.getBackground();
                    Intrinsics.checkExpressionValueIsNotNull(background, "tabTitle[position].background");
                    pVar.m9838b(background);
                    IndexFragment.this.m9842b(this.f30241b);
                }
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public final RecommendedFragment m9849a(int i) {
        ViewPager viewpager = (ViewPager) m9837c(C5205R.C5207id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(viewpager, "viewpager");
        PagerAdapter adapter = viewpager.getAdapter();
        Object a = adapter != null ? adapter.mo6277a((ViewGroup) ((ViewPager) m9837c(C5205R.C5207id.viewpager)), i) : null;
        if (a instanceof RecommendedFragment) {
            return (RecommendedFragment) a;
        }
        return null;
    }

    /* compiled from: IndexFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3940d2 = {"com/niming/weipa/ui/focus_on/IndexFragment$viewListener$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayout", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.p$j */
    /* loaded from: classes2.dex */
    public static final class ViewTreeObserver$OnGlobalLayoutListenerC5644j implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        final /* synthetic */ View f30244b;

        ViewTreeObserver$OnGlobalLayoutListenerC5644j(View view) {
            this.f30244b = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.f30244b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.f30244b.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            ViewPager viewPager = (ViewPager) IndexFragment.this.m9837c(C5205R.C5207id.viewpager);
            if (viewPager != null) {
                viewPager.setCurrentItem(1);
            }
        }
    }

    /* renamed from: b */
    private final void m9841b(View view) {
        ViewTreeObserver viewTreeObserver;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5644j(view));
        }
    }

    /* renamed from: b */
    public final void m9842b(int i) {
        View a;
        int size = this.f30237k.size();
        for (int i2 = 0; i2 < size; i2++) {
            SmartTabLayout smartTabLayout = (SmartTabLayout) m9837c(C5205R.C5207id.tabLayout);
            TextView textView = (smartTabLayout == null || (a = smartTabLayout.m6039a(i2)) == null) ? null : (TextView) a.findViewById(R.id.custom_text);
            TabListModel tabListModel = this.f30237k.get(i);
            Intrinsics.checkExpressionValueIsNotNull(tabListModel, "tabTitle[position]");
            TabListModel tabListModel2 = tabListModel;
            if (i2 == i) {
                if (textView != null) {
                    textView.setTextSize(18.0f);
                }
                if (TextUtils.isEmpty(tabListModel2.getBackup_highlight_font())) {
                    if (textView != null) {
                        textView.setTextColor(Color.parseColor(tabListModel2.getHighlight_font()));
                    }
                } else if (textView != null) {
                    textView.setTextColor(Color.parseColor(tabListModel2.getBackup_highlight_font()));
                }
                if (textView != null) {
                    textView.setTypeface(Typeface.defaultFromStyle(1));
                }
            } else {
                if (textView != null) {
                    textView.setTextSize(18.0f);
                }
                if (TextUtils.isEmpty(tabListModel2.getBackup_small_font())) {
                    if (textView != null) {
                        textView.setTextColor(Color.parseColor(tabListModel2.getSmall_font()));
                    }
                } else if (textView != null) {
                    textView.setTextColor(Color.parseColor(tabListModel2.getBackup_small_font()));
                }
                if (textView != null) {
                    textView.setTypeface(Typeface.defaultFromStyle(0));
                }
            }
            if (textView != null) {
                TabListModel tabListModel3 = this.f30237k.get(i2);
                Intrinsics.checkExpressionValueIsNotNull(tabListModel3, "tabTitle[index]");
                textView.setText(tabListModel3.getTitle());
            }
        }
    }

    /* renamed from: x */
    private final void m9828x() {
        SmartTabLayout smartTabLayout = (SmartTabLayout) m9837c(C5205R.C5207id.tabLayout);
        if (smartTabLayout != null) {
            smartTabLayout.setViewPager((ViewPager) m9837c(C5205R.C5207id.viewpager));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m9848a(@NotNull RefreshEvent refreshEvent) {
        Intrinsics.checkParameterIsNotNull(refreshEvent, "refreshEvent");
        if (refreshEvent.getCode() == 26 || refreshEvent.getCode() == 27) {
            m9833s();
        }
    }

    /* compiled from: IndexFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/IndexFragment$tabList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.p$i */
    /* loaded from: classes2.dex */
    public static final class C5643i extends AbsHttpCallback {
        C5643i() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<TabListModel> parseArray = JSONUtil.m12168b(result.getData(), TabListModel.class);
                TabListModel tabListModel = new TabListModel();
                tabListModel.setTitle("关注");
                tabListModel.setId(-1);
                IndexFragment.this.m9834r().add(tabListModel);
                Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                for (TabListModel tabListModel2 : parseArray) {
                    IndexFragment.this.m9834r().add(tabListModel2);
                }
                IndexFragment.this.m9829w();
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: y */
    private final void m9827y() {
        HttpHelper2.m11293a().m11156u(new C5643i());
    }
}
