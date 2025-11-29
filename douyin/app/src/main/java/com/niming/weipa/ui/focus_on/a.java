package com.niming.weipa.ui.focus_on;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.i;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.lxj.xpopup.b;
import com.lxj.xpopup.core.BasePopupView;
import com.niming.baseadapter.a;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.LabelModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.focus_on.widget.CategoriesPopupView;
import com.niming.weipa.utils.v;
import com.niming.weipa.widget.TipView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AllCategoriesFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u0097\u00012\u00020\u0001:\u0004\u0097\u0001\u0098\u0001B\u0005¢\u0006\u0002\u0010\u0002J4\u0010v\u001a\u00020w2\"\u0010x\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n00j\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n`12\u0006\u0010y\u001a\u00020\nH\u0002J\b\u0010z\u001a\u00020\u0010H\u0016J\u0010\u0010{\u001a\u00020w2\u0006\u0010<\u001a\u00020=H\u0002J\b\u0010|\u001a\u00020wH\u0002J\b\u0010}\u001a\u00020wH\u0002J\b\u0010~\u001a\u00020wH\u0002J\b\u0010\u007f\u001a\u00020wH\u0002J\t\u0010\u0080\u0001\u001a\u00020wH\u0002J\t\u0010\u0081\u0001\u001a\u00020wH\u0002J\t\u0010\u0082\u0001\u001a\u00020wH\u0002J-\u0010\u0083\u0001\u001a\u00020w2\"\u0010B\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020C00j\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020C`1H\u0002J\u0013\u0010\u0084\u0001\u001a\u00020w2\b\u0010y\u001a\u0004\u0018\u00010\nH\u0016J\u0014\u0010\u0085\u0001\u001a\u00020w2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\nH\u0016JT\u0010\u0087\u0001\u001a\u00020w2\u001b\u0010\u0088\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u008a\u00010\u0089\u0001j\n\u0012\u0005\u0012\u00030\u008a\u0001`\u008b\u00012\u001b\u0010\u008c\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u008a\u00010\u0089\u0001j\n\u0012\u0005\u0012\u00030\u008a\u0001`\u008b\u00012\u000f\u0010\u008d\u0001\u001a\n\u0012\u0005\u0012\u00030\u008f\u00010\u008e\u0001H\u0002J\t\u0010\u0090\u0001\u001a\u00020wH\u0002J\u0014\u0010\u0091\u0001\u001a\u00020w2\t\b\u0002\u0010\u0092\u0001\u001a\u00020\u0016H\u0002J)\u0010\u0093\u0001\u001a\u00020w2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u001b2\u0006\u0010F\u001a\u00020\u00102\u0006\u00106\u001a\u00020\u001bH\u0002J/\u0010\u0094\u0001\u001a\u00020w2\u0007\u0010\u0086\u0001\u001a\u00020\n2\u001b\u0010\u0095\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u0096\u00010\u0089\u0001j\n\u0012\u0005\u0012\u00030\u0096\u0001`\u008b\u0001H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020 X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020 X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\u001a\u0010(\u001a\u00020 X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R\u000e\u0010+\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010,\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR6\u0010/\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n00j\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n`1X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u00106\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001c\"\u0004\b8\u0010\u001eR6\u00109\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n00j\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n`1X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00103\"\u0004\b;\u00105R\u001a\u0010<\u001a\u00020=X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR6\u0010B\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020C00j\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020C`1X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u00103\"\u0004\bE\u00105R\u001a\u0010F\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0012\"\u0004\bH\u0010\u0014R\u001a\u0010I\u001a\u00020JX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001a\u0010O\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001a\u0010U\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010R\"\u0004\bW\u0010TR\u001a\u0010X\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010R\"\u0004\bZ\u0010TR\u001a\u0010[\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010R\"\u0004\b]\u0010TR\u001a\u0010^\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010R\"\u0004\b`\u0010TR\u001a\u0010a\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010R\"\u0004\bc\u0010TR\u001a\u0010d\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010R\"\u0004\bf\u0010TR\u001a\u0010g\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010R\"\u0004\bi\u0010TR\u001a\u0010j\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010R\"\u0004\bl\u0010TR\u001a\u0010m\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010R\"\u0004\bo\u0010TR\u001a\u0010p\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010R\"\u0004\br\u0010TR6\u0010s\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n00j\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n`1X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u00103\"\u0004\bu\u00105¨\u0006\u0099\u0001"}, d2 = {"Lcom/niming/weipa/ui/focus_on/AllCategoriesFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/profile/adapter/ProfileLikeOrUnLockAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/profile/adapter/ProfileLikeOrUnLockAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/profile/adapter/ProfileLikeOrUnLockAdapter;)V", "headerView", "Landroid/view/View;", "getHeaderView", "()Landroid/view/View;", "setHeaderView", "(Landroid/view/View;)V", "headerViewHeight", "", "getHeaderViewHeight", "()I", "setHeaderViewHeight", "(I)V", "isShowTitle", "", "()Z", "setShowTitle", "(Z)V", "is_long", "", "()Ljava/lang/String;", "set_long", "(Ljava/lang/String;)V", "llHotContainer", "Landroid/widget/LinearLayout;", "getLlHotContainer", "()Landroid/widget/LinearLayout;", "setLlHotContainer", "(Landroid/widget/LinearLayout;)V", "llRankType", "getLlRankType", "setLlRankType", "llVideoType", "getLlVideoType", "setLlVideoType", "num", "order_key", "getOrder_key", "setOrder_key", "payTypeMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getPayTypeMap", "()Ljava/util/HashMap;", "setPayTypeMap", "(Ljava/util/HashMap;)V", "paytype", "getPaytype", "setPaytype", "rankMap", "getRankMap", "setRankMap", "rvHeader", "Landroidx/recyclerview/widget/RecyclerView;", "getRvHeader", "()Landroidx/recyclerview/widget/RecyclerView;", "setRvHeader", "(Landroidx/recyclerview/widget/RecyclerView;)V", "stateMap", "Lcom/niming/weipa/ui/focus_on/AllCategoriesFragment$Selected;", "getStateMap", "setStateMap", "tag_id", "getTag_id", "setTag_id", "topHeaderAdapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getTopHeaderAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setTopHeaderAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "tvAllVideo", "Landroid/widget/TextView;", "getTvAllVideo", "()Landroid/widget/TextView;", "setTvAllVideo", "(Landroid/widget/TextView;)V", "tvComprehensiveRanking", "getTvComprehensiveRanking", "setTvComprehensiveRanking", "tvLatest", "getTvLatest", "setTvLatest", "tvLikeMost", "getTvLikeMost", "setTvLikeMost", "tvLongVideo", "getTvLongVideo", "setTvLongVideo", "tvPayDiamond", "getTvPayDiamond", "setTvPayDiamond", "tvPayFree", "getTvPayFree", "setTvPayFree", "tvPayType", "getTvPayType", "setTvPayType", "tvPayVip", "getTvPayVip", "setTvPayVip", "tvPlayMost", "getTvPlayMost", "setTvPlayMost", "tvShortVideo", "getTvShortVideo", "setTvShortVideo", "videoTypeMap", "getVideoTypeMap", "setVideoTypeMap", "chooseLabel", "", "map", "view", "getViewRes", "initHeaderTab", "initLabel", "initMap", "initRecyclerView", "initRefreshLayout", "initRvHeaderView", "initTitle", "initUI", "initVideoTypeState", "initView", "onClick", "v", "optionData", "itemData", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/VideoInfo2;", "Lkotlin/collections/ArrayList;", "dataList", "ad2List", "", "Lcom/niming/weipa/model/Ad2;", "searchTagHot", "searchVideo", "showLoading", "searchVideoList", "showPartShadow", "videoTypeList", "Lcom/niming/weipa/model/LabelModel;", "Companion", "Selected", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class a extends com.niming.weipa.base.a {
    public static final C0304a f1 = new C0304a(null);
    @Nullable
    private com.niming.weipa.ui.profile.adapter.m C0;
    @NotNull
    public View D0;
    private int E0;
    @NotNull
    public RecyclerView O0;
    @NotNull
    public LinearLayout P0;
    @NotNull
    public TextView Q0;
    @NotNull
    public TextView R0;
    @NotNull
    public TextView S0;
    @NotNull
    public TextView T0;
    @NotNull
    public LinearLayout U0;
    @NotNull
    public TextView V0;
    @NotNull
    public TextView W0;
    @NotNull
    public TextView X0;
    @NotNull
    public LinearLayout Y0;
    @NotNull
    public TextView Z0;
    @NotNull
    public TextView a1;
    @NotNull
    public TextView b1;
    @NotNull
    public TextView c1;
    private int d1;
    private HashMap e1;
    @NotNull
    private com.chad.library.adapter.base.a B0 = new com.chad.library.adapter.base.a(null, 1, null);
    @NotNull
    private HashMap<Integer, View> F0 = new HashMap<>();
    @NotNull
    private HashMap<Integer, View> G0 = new HashMap<>();
    @NotNull
    private HashMap<Integer, View> H0 = new HashMap<>();
    @NotNull
    private HashMap<Integer, b> I0 = new HashMap<>();
    private boolean J0 = true;
    @NotNull
    private String K0 = "";
    @NotNull
    private String L0 = "";
    private int M0 = -1;
    @NotNull
    private String N0 = "";

    /* compiled from: AllCategoriesFragment.kt */
    /* renamed from: com.niming.weipa.ui.focus_on.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0304a {
        private C0304a() {
        }

        @NotNull
        public final a a(boolean z) {
            Bundle bundle = new Bundle();
            a aVar = new a();
            bundle.putBoolean("isShowTitle", z);
            aVar.setArguments(bundle);
            return aVar;
        }

        public /* synthetic */ C0304a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: AllCategoriesFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private boolean f8560a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private String f8561b;

        /* renamed from: c  reason: collision with root package name */
        private int f8562c;

        public b(boolean z, @NotNull String value, int i) {
            Intrinsics.checkParameterIsNotNull(value, "value");
            this.f8560a = z;
            this.f8561b = value;
            this.f8562c = i;
        }

        public static /* synthetic */ b a(b bVar, boolean z, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = bVar.f8560a;
            }
            if ((i2 & 2) != 0) {
                str = bVar.f8561b;
            }
            if ((i2 & 4) != 0) {
                i = bVar.f8562c;
            }
            return bVar.a(z, str, i);
        }

        @NotNull
        public final b a(boolean z, @NotNull String value, int i) {
            Intrinsics.checkParameterIsNotNull(value, "value");
            return new b(z, value, i);
        }

        public final void a(int i) {
            this.f8562c = i;
        }

        public final boolean a() {
            return this.f8560a;
        }

        @NotNull
        public final String b() {
            return this.f8561b;
        }

        public final int c() {
            return this.f8562c;
        }

        public final int d() {
            return this.f8562c;
        }

        public final boolean e() {
            return this.f8560a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                if (obj instanceof b) {
                    b bVar = (b) obj;
                    if ((this.f8560a == bVar.f8560a) && Intrinsics.areEqual(this.f8561b, bVar.f8561b)) {
                        if (this.f8562c == bVar.f8562c) {
                        }
                    }
                }
                return false;
            }
            return true;
        }

        @NotNull
        public final String f() {
            return this.f8561b;
        }

        public int hashCode() {
            boolean z = this.f8560a;
            if (z) {
                z = true;
            }
            int i = z ? 1 : 0;
            int i2 = z ? 1 : 0;
            int i3 = i * 31;
            String str = this.f8561b;
            return ((i3 + (str != null ? str.hashCode() : 0)) * 31) + this.f8562c;
        }

        @NotNull
        public String toString() {
            return "Selected(selected=" + this.f8560a + ", value=" + this.f8561b + ", id=" + this.f8562c + ")";
        }

        public final void a(boolean z) {
            this.f8560a = z;
        }

        public final void a(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.f8561b = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends Lambda implements Function1<String, Unit> {
        c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) a.this).w0 = 1;
            a.this.d(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d implements a.b {
        d() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a() && a.this.u() != null) {
                ArrayList a2 = com.niming.weipa.utils.j.a(new VideoInfo2[0]);
                com.niming.weipa.ui.profile.adapter.m u = a.this.u();
                if (u == null) {
                    Intrinsics.throwNpe();
                }
                a2.addAll(u.getData());
                String V = a.this.V();
                int hashCode = V.hashCode();
                if (hashCode != 0) {
                    if (hashCode != 48) {
                        if (hashCode == 49 && V.equals("1")) {
                            VideoDetailActivity.a aVar = VideoDetailActivity.C0;
                            Activity activity = ((com.niming.framework.base.a) a.this).q0;
                            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                            Object obj = a2.get(i);
                            Intrinsics.checkExpressionValueIsNotNull(obj, "data[position]");
                            VideoDetailActivity.a.a(aVar, activity, (VideoInfo2) obj, 0, 4, null);
                        }
                    } else if (V.equals("0")) {
                        com.niming.weipa.utils.b bVar = com.niming.weipa.utils.b.f9284a;
                        Activity activity2 = ((com.niming.framework.base.a) a.this).q0;
                        Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
                        if (a2 != null) {
                            com.niming.weipa.utils.b.a(bVar, (Context) activity2, a2, i, false, 8, (Object) null);
                            return;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type java.util.ArrayList<com.niming.weipa.model.VideoInfo2>");
                    }
                } else if (V.equals("")) {
                    Object obj2 = a2.get(i);
                    Intrinsics.checkExpressionValueIsNotNull(obj2, "data[position]");
                    if (((VideoInfo2) obj2).getIs_long() == 1) {
                        VideoDetailActivity.a aVar2 = VideoDetailActivity.C0;
                        Activity activity3 = ((com.niming.framework.base.a) a.this).q0;
                        Intrinsics.checkExpressionValueIsNotNull(activity3, "activity");
                        Object obj3 = a2.get(i);
                        Intrinsics.checkExpressionValueIsNotNull(obj3, "data[position]");
                        VideoDetailActivity.a.a(aVar2, activity3, (VideoInfo2) obj3, 0, 4, null);
                        return;
                    }
                    com.niming.weipa.utils.b bVar2 = com.niming.weipa.utils.b.f9284a;
                    Activity activity4 = ((com.niming.framework.base.a) a.this).q0;
                    Intrinsics.checkExpressionValueIsNotNull(activity4, "activity");
                    if (a2 != null) {
                        com.niming.weipa.utils.b.a(bVar2, (Context) activity4, a2, i, false, 8, (Object) null);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type java.util.ArrayList<com.niming.weipa.model.VideoInfo2>");
                }
            }
        }
    }

    /* compiled from: AllCategoriesFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends RecyclerView.q {
        e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NotNull RecyclerView recyclerView, int i, int i2) {
            Integer num;
            Intrinsics.checkParameterIsNotNull(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i, i2);
            RecyclerView.m layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                View childAt = layoutManager.getChildAt(0);
                if (childAt == null) {
                    Intrinsics.throwNpe();
                }
                num = Integer.valueOf(layoutManager.getPosition(childAt));
            } else {
                num = null;
            }
            LogUtils.b("headerViewHeight = " + a.this.w() + "; dy = " + i2 + ";  currentposition = " + num);
            if (num == null) {
                Intrinsics.throwNpe();
            }
            if (num.intValue() >= 1) {
                TipView tvChoose = (TipView) a.this.a(R.id.tvChoose);
                Intrinsics.checkExpressionValueIsNotNull(tvChoose, "tvChoose");
                tvChoose.setVisibility(0);
                return;
            }
            TipView tvChoose2 = (TipView) a.this.a(R.id.tvChoose);
            Intrinsics.checkExpressionValueIsNotNull(tvChoose2, "tvChoose");
            tvChoose2.setVisibility(8);
            LogUtils.b("currentposition 小于1");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f implements com.scwang.smartrefresh.layout.c.d {
        f() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            a.this.d1 = 0;
            ((com.niming.weipa.base.a) a.this).w0 = 1;
            a.a(a.this, false, 1, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g implements com.scwang.smartrefresh.layout.c.b {
        g() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) a.this).w0++;
            a.a(a.this, false, 1, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends Lambda implements Function1<View, Unit> {
        h() {
            super(1);
        }

        public final void a(View it) {
            a aVar = a.this;
            HashMap<Integer, View> D = aVar.D();
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            aVar.a(D, it);
            ((com.niming.weipa.base.a) a.this).w0 = 1;
            a.this.d(true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            a(view);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends Lambda implements Function1<View, Unit> {
        i() {
            super(1);
        }

        public final void a(View it) {
            a aVar = a.this;
            HashMap<Integer, View> T = aVar.T();
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            aVar.a(T, it);
            ((com.niming.weipa.base.a) a.this).w0 = 1;
            a.this.d(true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            a(view);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j extends Lambda implements Function1<View, Unit> {
        j() {
            super(1);
        }

        public final void a(View it) {
            a aVar = a.this;
            HashMap<Integer, View> B = aVar.B();
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            aVar.a(B, it);
            ((com.niming.weipa.base.a) a.this).w0 = 1;
            a.this.d(true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            a(view);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            List<Object> data = a.this.H().getData();
            ArrayList a2 = com.niming.weipa.utils.j.a(new LabelModel[0]);
            for (Object obj : data) {
                if (obj != null) {
                    a2.add((LabelModel) obj);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.LabelModel");
                }
            }
            a aVar = a.this;
            TitleView titleView = (TitleView) aVar.a(R.id.titleView);
            Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
            aVar.a(titleView, a2);
        }
    }

    /* compiled from: AllCategoriesFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l extends com.niming.weipa.e.a {
        l() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List data = com.niming.framework.b.g.a(result.getData(), LabelModel.class);
                a.this.H().getData().clear();
                LabelModel labelModel = new LabelModel();
                labelModel.setId(-1);
                labelModel.setTitle("全部标签");
                labelModel.setSelected(true);
                a.this.H().a((com.chad.library.adapter.base.a) labelModel);
                com.chad.library.adapter.base.a H = a.this.H();
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                H.a((Collection) data);
                a.a(a.this, false, 1, (Object) null);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: AllCategoriesFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f8567b;

        m(String str) {
            this.f8567b = str;
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            a.this.o();
            a.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) a.this.a(R.id.refreshLayout);
            if (xRefreshLayout != null) {
                xRefreshLayout.b();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) a.this.a(R.id.refreshLayout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.g();
            }
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            List<VideoInfo2> a2 = com.niming.framework.b.g.a(result.getData(), VideoInfo2.class);
            ArrayList a3 = com.niming.weipa.utils.j.a(new VideoInfo2[0]);
            if (a2 != null && a2.size() > 0) {
                for (VideoInfo2 it : a2) {
                    if (!TextUtils.isEmpty(this.f8567b)) {
                        Intrinsics.checkExpressionValueIsNotNull(it, "it");
                        it.setIs_long(Integer.parseInt(this.f8567b));
                    }
                }
                List<Ad2> e = v.f9338a.e();
                if (e != null) {
                    a.this.a(a3, (ArrayList) a2, e);
                }
            }
            if (((com.niming.weipa.base.a) a.this).w0 == 1) {
                if (a3.size() == 0) {
                    com.niming.weipa.ui.profile.adapter.m u = a.this.u();
                    if (u != null) {
                        u.clear();
                    }
                    TextView textView = (TextView) a.this.a(R.id.tvNull);
                    if (textView != null) {
                        textView.setVisibility(0);
                        return;
                    }
                    return;
                }
                TextView textView2 = (TextView) a.this.a(R.id.tvNull);
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                com.niming.weipa.ui.profile.adapter.m u2 = a.this.u();
                if (u2 != null) {
                    u2.replaceAll(a3);
                }
            } else if (a3.size() == 0) {
                a aVar = a.this;
                ((com.niming.weipa.base.a) aVar).w0--;
            } else {
                com.niming.weipa.ui.profile.adapter.m u3 = a.this.u();
                if (u3 != null) {
                    u3.addAll(a3);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n extends Lambda implements Function2<HashMap<Integer, b>, String, Unit> {
        final /* synthetic */ Ref.ObjectRef $popupView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(Ref.ObjectRef objectRef) {
            super(2);
            this.$popupView = objectRef;
        }

        public final void a(@NotNull HashMap<Integer, b> stateMap, @NotNull String videoTitle) {
            Intrinsics.checkParameterIsNotNull(stateMap, "stateMap");
            Intrinsics.checkParameterIsNotNull(videoTitle, "videoTitle");
            a.this.e(stateMap);
            List<Object> data = a.this.H().getData();
            if (data != null) {
                for (LabelModel labelModel : (ArrayList) data) {
                    labelModel.setSelected(Intrinsics.areEqual(labelModel.getTitle(), videoTitle));
                }
                a.this.H().notifyDataSetChanged();
                ((com.niming.weipa.base.a) a.this).w0 = 1;
                a.this.d(true);
                ((CategoriesPopupView) this.$popupView.element).c();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.LabelModel> /* = java.util.ArrayList<com.niming.weipa.model.LabelModel> */");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(HashMap<Integer, b> hashMap, String str) {
            a(hashMap, str);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AllCategoriesFragment.kt */
    /* loaded from: classes2.dex */
    public static final class o extends com.lxj.xpopup.d.i {
        o() {
        }

        public final void a(@Nullable BasePopupView basePopupView) {
        }

        public final void b(@Nullable BasePopupView basePopupView) {
        }
    }

    private final void W() {
        d0();
    }

    private final void X() {
        HashMap<Integer, View> hashMap = this.F0;
        TextView textView = this.Q0;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvComprehensiveRanking");
        }
        Integer valueOf = Integer.valueOf(textView.getId());
        TextView textView2 = this.Q0;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvComprehensiveRanking");
        }
        hashMap.put(valueOf, textView2);
        HashMap<Integer, View> hashMap2 = this.F0;
        TextView textView3 = this.R0;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPlayMost");
        }
        Integer valueOf2 = Integer.valueOf(textView3.getId());
        TextView textView4 = this.R0;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPlayMost");
        }
        hashMap2.put(valueOf2, textView4);
        HashMap<Integer, View> hashMap3 = this.F0;
        TextView textView5 = this.S0;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeMost");
        }
        Integer valueOf3 = Integer.valueOf(textView5.getId());
        TextView textView6 = this.S0;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeMost");
        }
        hashMap3.put(valueOf3, textView6);
        HashMap<Integer, View> hashMap4 = this.F0;
        TextView textView7 = this.T0;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLatest");
        }
        Integer valueOf4 = Integer.valueOf(textView7.getId());
        TextView textView8 = this.T0;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLatest");
        }
        hashMap4.put(valueOf4, textView8);
        HashMap<Integer, View> hashMap5 = this.G0;
        TextView textView9 = this.V0;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAllVideo");
        }
        Integer valueOf5 = Integer.valueOf(textView9.getId());
        TextView textView10 = this.V0;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAllVideo");
        }
        hashMap5.put(valueOf5, textView10);
        HashMap<Integer, View> hashMap6 = this.G0;
        TextView textView11 = this.W0;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLongVideo");
        }
        Integer valueOf6 = Integer.valueOf(textView11.getId());
        TextView textView12 = this.W0;
        if (textView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLongVideo");
        }
        hashMap6.put(valueOf6, textView12);
        HashMap<Integer, View> hashMap7 = this.G0;
        TextView textView13 = this.X0;
        if (textView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShortVideo");
        }
        Integer valueOf7 = Integer.valueOf(textView13.getId());
        TextView textView14 = this.X0;
        if (textView14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShortVideo");
        }
        hashMap7.put(valueOf7, textView14);
        HashMap<Integer, View> hashMap8 = this.H0;
        TextView textView15 = this.Z0;
        if (textView15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayType");
        }
        Integer valueOf8 = Integer.valueOf(textView15.getId());
        TextView textView16 = this.Z0;
        if (textView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayType");
        }
        hashMap8.put(valueOf8, textView16);
        HashMap<Integer, View> hashMap9 = this.H0;
        TextView textView17 = this.a1;
        if (textView17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayVip");
        }
        Integer valueOf9 = Integer.valueOf(textView17.getId());
        TextView textView18 = this.a1;
        if (textView18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayVip");
        }
        hashMap9.put(valueOf9, textView18);
        HashMap<Integer, View> hashMap10 = this.H0;
        TextView textView19 = this.b1;
        if (textView19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayDiamond");
        }
        Integer valueOf10 = Integer.valueOf(textView19.getId());
        TextView textView20 = this.b1;
        if (textView20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayDiamond");
        }
        hashMap10.put(valueOf10, textView20);
        HashMap<Integer, View> hashMap11 = this.H0;
        TextView textView21 = this.c1;
        if (textView21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayFree");
        }
        Integer valueOf11 = Integer.valueOf(textView21.getId());
        TextView textView22 = this.c1;
        if (textView22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayFree");
        }
        hashMap11.put(valueOf11, textView22);
        TextView textView23 = this.Q0;
        if (textView23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvComprehensiveRanking");
        }
        b bVar = new b(true, "", textView23.getId());
        HashMap<Integer, b> hashMap12 = this.I0;
        TextView textView24 = this.Q0;
        if (textView24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvComprehensiveRanking");
        }
        hashMap12.put(Integer.valueOf(textView24.getId()), bVar);
        TextView textView25 = this.R0;
        if (textView25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPlayMost");
        }
        b bVar2 = new b(false, "play", textView25.getId());
        HashMap<Integer, b> hashMap13 = this.I0;
        TextView textView26 = this.R0;
        if (textView26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPlayMost");
        }
        hashMap13.put(Integer.valueOf(textView26.getId()), bVar2);
        TextView textView27 = this.S0;
        if (textView27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeMost");
        }
        b bVar3 = new b(false, "like", textView27.getId());
        HashMap<Integer, b> hashMap14 = this.I0;
        TextView textView28 = this.S0;
        if (textView28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeMost");
        }
        hashMap14.put(Integer.valueOf(textView28.getId()), bVar3);
        TextView textView29 = this.T0;
        if (textView29 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLatest");
        }
        b bVar4 = new b(false, "online_at", textView29.getId());
        HashMap<Integer, b> hashMap15 = this.I0;
        TextView textView30 = this.T0;
        if (textView30 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLatest");
        }
        hashMap15.put(Integer.valueOf(textView30.getId()), bVar4);
        TextView textView31 = this.V0;
        if (textView31 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAllVideo");
        }
        b bVar5 = new b(true, "", textView31.getId());
        HashMap<Integer, b> hashMap16 = this.I0;
        TextView textView32 = this.V0;
        if (textView32 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAllVideo");
        }
        hashMap16.put(Integer.valueOf(textView32.getId()), bVar5);
        TextView textView33 = this.W0;
        if (textView33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLongVideo");
        }
        b bVar6 = new b(false, "1", textView33.getId());
        HashMap<Integer, b> hashMap17 = this.I0;
        TextView textView34 = this.W0;
        if (textView34 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLongVideo");
        }
        hashMap17.put(Integer.valueOf(textView34.getId()), bVar6);
        TextView textView35 = this.X0;
        if (textView35 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShortVideo");
        }
        b bVar7 = new b(false, "0", textView35.getId());
        HashMap<Integer, b> hashMap18 = this.I0;
        TextView textView36 = this.X0;
        if (textView36 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShortVideo");
        }
        hashMap18.put(Integer.valueOf(textView36.getId()), bVar7);
        TextView textView37 = this.Z0;
        if (textView37 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayType");
        }
        b bVar8 = new b(true, "", textView37.getId());
        HashMap<Integer, b> hashMap19 = this.I0;
        TextView textView38 = this.Z0;
        if (textView38 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayType");
        }
        hashMap19.put(Integer.valueOf(textView38.getId()), bVar8);
        TextView textView39 = this.a1;
        if (textView39 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayVip");
        }
        b bVar9 = new b(false, "1", textView39.getId());
        HashMap<Integer, b> hashMap20 = this.I0;
        TextView textView40 = this.a1;
        if (textView40 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayVip");
        }
        hashMap20.put(Integer.valueOf(textView40.getId()), bVar9);
        TextView textView41 = this.b1;
        if (textView41 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayDiamond");
        }
        b bVar10 = new b(false, "2", textView41.getId());
        HashMap<Integer, b> hashMap21 = this.I0;
        TextView textView42 = this.b1;
        if (textView42 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayDiamond");
        }
        hashMap21.put(Integer.valueOf(textView42.getId()), bVar10);
        TextView textView43 = this.c1;
        if (textView43 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayFree");
        }
        b bVar11 = new b(false, "3", textView43.getId());
        HashMap<Integer, b> hashMap22 = this.I0;
        TextView textView44 = this.c1;
        if (textView44 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayFree");
        }
        hashMap22.put(Integer.valueOf(textView44.getId()), bVar11);
        e(this.I0);
    }

    private final void Y() {
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.C0 = new com.niming.weipa.ui.profile.adapter.m(activity);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.C0);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(z0.a(10.0f));
        fVar.d(true);
        fVar.b(false);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        com.niming.weipa.ui.profile.adapter.m mVar = this.C0;
        if (mVar != null) {
            mVar.setOnItemClickListener(new d());
        }
        ((RecyclerView) a(R.id.recyclerView)).addOnScrollListener(new e());
        View inflate = getLayoutInflater().inflate(com.wechat.zeroone_twenty_five_0125.R.layout.item_view_all_categories_header, (ViewGroup) null, false);
        Intrinsics.checkExpressionValueIsNotNull(inflate, "layoutInflater.inflate(R…ries_header, null, false)");
        this.D0 = inflate;
        com.niming.weipa.ui.profile.adapter.m mVar2 = this.C0;
        if (mVar2 != null) {
            View view = this.D0;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerView");
            }
            mVar2.addHeaderView(view);
        }
        View view2 = this.D0;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById = view2.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.rvHeader);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "headerView.findViewById(R.id.rvHeader)");
        this.O0 = (RecyclerView) findViewById;
        View view3 = this.D0;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById2 = view3.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.llRankType);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "headerView.findViewById(R.id.llRankType)");
        this.P0 = (LinearLayout) findViewById2;
        View view4 = this.D0;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById3 = view4.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tvComprehensiveRanking);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "headerView.findViewById(…d.tvComprehensiveRanking)");
        this.Q0 = (TextView) findViewById3;
        View view5 = this.D0;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById4 = view5.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tvPlayMost);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "headerView.findViewById(R.id.tvPlayMost)");
        this.R0 = (TextView) findViewById4;
        View view6 = this.D0;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById5 = view6.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tvLikeMost);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "headerView.findViewById(R.id.tvLikeMost)");
        this.S0 = (TextView) findViewById5;
        View view7 = this.D0;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById6 = view7.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tvLatest);
        Intrinsics.checkExpressionValueIsNotNull(findViewById6, "headerView.findViewById(R.id.tvLatest)");
        this.T0 = (TextView) findViewById6;
        View view8 = this.D0;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById7 = view8.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.llVideoType);
        Intrinsics.checkExpressionValueIsNotNull(findViewById7, "headerView.findViewById(R.id.llVideoType)");
        this.U0 = (LinearLayout) findViewById7;
        View view9 = this.D0;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById8 = view9.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tvAllVideo);
        Intrinsics.checkExpressionValueIsNotNull(findViewById8, "headerView.findViewById(R.id.tvAllVideo)");
        this.V0 = (TextView) findViewById8;
        View view10 = this.D0;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById9 = view10.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tvLongVideo);
        Intrinsics.checkExpressionValueIsNotNull(findViewById9, "headerView.findViewById(R.id.tvLongVideo)");
        this.W0 = (TextView) findViewById9;
        View view11 = this.D0;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById10 = view11.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tvShortVideo);
        Intrinsics.checkExpressionValueIsNotNull(findViewById10, "headerView.findViewById(R.id.tvShortVideo)");
        this.X0 = (TextView) findViewById10;
        View view12 = this.D0;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById11 = view12.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.llHotContainer);
        Intrinsics.checkExpressionValueIsNotNull(findViewById11, "headerView.findViewById(R.id.llHotContainer)");
        this.Y0 = (LinearLayout) findViewById11;
        View view13 = this.D0;
        if (view13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById12 = view13.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tvPayType);
        Intrinsics.checkExpressionValueIsNotNull(findViewById12, "headerView.findViewById(R.id.tvPayType)");
        this.Z0 = (TextView) findViewById12;
        View view14 = this.D0;
        if (view14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById13 = view14.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tvPayVip);
        Intrinsics.checkExpressionValueIsNotNull(findViewById13, "headerView.findViewById(R.id.tvPayVip)");
        this.a1 = (TextView) findViewById13;
        View view15 = this.D0;
        if (view15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById14 = view15.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tvPayDiamond);
        Intrinsics.checkExpressionValueIsNotNull(findViewById14, "headerView.findViewById(R.id.tvPayDiamond)");
        this.b1 = (TextView) findViewById14;
        View view16 = this.D0;
        if (view16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById15 = view16.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tvPayFree);
        Intrinsics.checkExpressionValueIsNotNull(findViewById15, "headerView.findViewById(R.id.tvPayFree)");
        this.c1 = (TextView) findViewById15;
        a0();
    }

    private final void Z() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new f());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new g());
    }

    private final void a0() {
        RecyclerView recyclerView = this.O0;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvHeader");
        }
        b(recyclerView);
        X();
        LinearLayout linearLayout = this.P0;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llRankType");
        }
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            LinearLayout linearLayout2 = this.P0;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llRankType");
            }
            com.niming.weipa.utils.i.a(linearLayout2.getChildAt(i2), 0L, new h(), 1, null);
        }
        LinearLayout linearLayout3 = this.U0;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llVideoType");
        }
        int childCount2 = linearLayout3.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            LinearLayout linearLayout4 = this.U0;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llVideoType");
            }
            com.niming.weipa.utils.i.a(linearLayout4.getChildAt(i3), 0L, new i(), 1, null);
        }
        LinearLayout linearLayout5 = this.Y0;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llHotContainer");
        }
        int childCount3 = linearLayout5.getChildCount();
        for (int i4 = 0; i4 < childCount3; i4++) {
            LinearLayout linearLayout6 = this.Y0;
            if (linearLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llHotContainer");
            }
            com.niming.weipa.utils.i.a(linearLayout6.getChildAt(i4), 0L, new j(), 1, null);
        }
        W();
    }

    private final void b0() {
        a((TitleView) a(R.id.titleView), "所有分类");
        TitleView titleView = (TitleView) a(R.id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        View bottomLine = titleView.getBottomLine();
        Intrinsics.checkExpressionValueIsNotNull(bottomLine, "titleView.bottomLine");
        bottomLine.setVisibility(8);
        if (this.J0) {
            TitleView titleView2 = (TitleView) a(R.id.titleView);
            Intrinsics.checkExpressionValueIsNotNull(titleView2, "titleView");
            titleView2.setVisibility(0);
            return;
        }
        TitleView titleView3 = (TitleView) a(R.id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView3, "titleView");
        titleView3.setVisibility(4);
    }

    private final void c0() {
        b0();
        Y();
        ((TipView) a(R.id.tvChoose)).setOnClickListener(new k());
        Z();
    }

    private final void d0() {
        com.niming.weipa.e.c.b().s(new l());
    }

    @NotNull
    public final String A() {
        return this.L0;
    }

    @NotNull
    public final HashMap<Integer, View> B() {
        return this.H0;
    }

    @NotNull
    public final String C() {
        return this.N0;
    }

    @NotNull
    public final HashMap<Integer, View> D() {
        return this.F0;
    }

    @NotNull
    public final RecyclerView E() {
        RecyclerView recyclerView = this.O0;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvHeader");
        }
        return recyclerView;
    }

    @NotNull
    public final HashMap<Integer, b> F() {
        return this.I0;
    }

    public final int G() {
        return this.M0;
    }

    @NotNull
    public final com.chad.library.adapter.base.a H() {
        return this.B0;
    }

    @NotNull
    public final TextView I() {
        TextView textView = this.V0;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAllVideo");
        }
        return textView;
    }

    @NotNull
    public final TextView J() {
        TextView textView = this.Q0;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvComprehensiveRanking");
        }
        return textView;
    }

    @NotNull
    public final TextView K() {
        TextView textView = this.T0;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLatest");
        }
        return textView;
    }

    @NotNull
    public final TextView L() {
        TextView textView = this.S0;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeMost");
        }
        return textView;
    }

    @NotNull
    public final TextView M() {
        TextView textView = this.W0;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLongVideo");
        }
        return textView;
    }

    @NotNull
    public final TextView N() {
        TextView textView = this.b1;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayDiamond");
        }
        return textView;
    }

    @NotNull
    public final TextView O() {
        TextView textView = this.c1;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayFree");
        }
        return textView;
    }

    @NotNull
    public final TextView P() {
        TextView textView = this.Z0;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayType");
        }
        return textView;
    }

    @NotNull
    public final TextView Q() {
        TextView textView = this.a1;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayVip");
        }
        return textView;
    }

    @NotNull
    public final TextView R() {
        TextView textView = this.R0;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPlayMost");
        }
        return textView;
    }

    @NotNull
    public final TextView S() {
        TextView textView = this.X0;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShortVideo");
        }
        return textView;
    }

    @NotNull
    public final HashMap<Integer, View> T() {
        return this.G0;
    }

    public final boolean U() {
        return this.J0;
    }

    @NotNull
    public final String V() {
        return this.K0;
    }

    public View a(int i2) {
        if (this.e1 == null) {
            this.e1 = new HashMap();
        }
        View view = (View) this.e1.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.e1.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public final void d(@NotNull HashMap<Integer, View> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "<set-?>");
        this.G0 = hashMap;
    }

    public final void e(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.W0 = textView;
    }

    public final void f(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.b1 = textView;
    }

    public final void g(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.c1 = textView;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_all_categories;
    }

    public final void h(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.Z0 = textView;
    }

    public final void i(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.a1 = textView;
    }

    public final void j(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.R0 = textView;
    }

    public final void k(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.X0 = textView;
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
        HashMap hashMap = this.e1;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final com.niming.weipa.ui.profile.adapter.m u() {
        return this.C0;
    }

    @NotNull
    public final View v() {
        View view = this.D0;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        return view;
    }

    public final int w() {
        return this.E0;
    }

    @NotNull
    public final LinearLayout x() {
        LinearLayout linearLayout = this.Y0;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llHotContainer");
        }
        return linearLayout;
    }

    @NotNull
    public final LinearLayout y() {
        LinearLayout linearLayout = this.P0;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llRankType");
        }
        return linearLayout;
    }

    @NotNull
    public final LinearLayout z() {
        LinearLayout linearLayout = this.U0;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llVideoType");
        }
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(HashMap<Integer, b> hashMap) {
        for (Map.Entry<Integer, b> entry : hashMap.entrySet()) {
            View view = this.F0.get(entry.getKey());
            if (view != null) {
                view.setSelected(entry.getValue().e());
            }
            View view2 = this.F0.get(entry.getKey());
            if (view2 != null) {
                view2.setTag(entry.getValue().f());
            }
            View view3 = this.G0.get(entry.getKey());
            if (view3 != null) {
                view3.setSelected(entry.getValue().e());
            }
            View view4 = this.G0.get(entry.getKey());
            if (view4 != null) {
                view4.setTag(entry.getValue().f());
            }
            View view5 = this.H0.get(entry.getKey());
            if (view5 != null) {
                view5.setSelected(entry.getValue().e());
            }
            View view6 = this.H0.get(entry.getKey());
            if (view6 != null) {
                view6.setTag(entry.getValue().f());
            }
        }
    }

    public final void c(@NotNull HashMap<Integer, b> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "<set-?>");
        this.I0 = hashMap;
    }

    public final void d(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.K0 = str;
    }

    public final void b(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.D0 = view;
    }

    public final void c(boolean z) {
        this.J0 = z;
    }

    public final void d(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.S0 = textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(boolean z) {
        String str = "";
        this.L0 = str;
        this.K0 = str;
        this.M0 = -1;
        this.N0 = str;
        for (Map.Entry<Integer, View> entry : this.F0.entrySet()) {
            if (entry.getValue().isSelected()) {
                Object tag = entry.getValue().getTag();
                if (tag != null) {
                    this.L0 = (String) tag;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
            }
        }
        for (Map.Entry<Integer, View> entry2 : this.G0.entrySet()) {
            if (entry2.getValue().isSelected()) {
                Object tag2 = entry2.getValue().getTag();
                if (tag2 != null) {
                    this.K0 = (String) tag2;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
            }
        }
        for (Map.Entry<Integer, View> entry3 : this.H0.entrySet()) {
            if (entry3.getValue().isSelected()) {
                Object tag3 = entry3.getValue().getTag();
                if (tag3 != null) {
                    this.N0 = (String) tag3;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
            }
        }
        for (Object obj : this.B0.getData()) {
            if (obj != null) {
                LabelModel labelModel = (LabelModel) obj;
                if (labelModel.isSelected()) {
                    if (Intrinsics.areEqual(labelModel.getTitle(), "全部标签")) {
                        this.M0 = -1;
                    }
                    this.M0 = labelModel.getId();
                    str = labelModel.getTitle();
                    Intrinsics.checkExpressionValueIsNotNull(str, "item.title");
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.LabelModel");
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        for (Map.Entry<Integer, b> entry4 : this.I0.entrySet()) {
            if (entry4.getValue().e()) {
                View view = this.F0.get(entry4.getKey());
                if (view != null) {
                    sb.append("·");
                    if (view != null) {
                        sb.append(((TextView) view).getText());
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
                    }
                }
                View view2 = this.G0.get(entry4.getKey());
                if (view2 != null) {
                    sb.append("·");
                    if (view2 != null) {
                        sb.append(((TextView) view2).getText());
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
                    }
                }
                View view3 = this.H0.get(entry4.getKey());
                if (view3 != null) {
                    sb.append("·");
                    if (view3 != null) {
                        sb.append(((TextView) view3).getText());
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
                    }
                } else {
                    continue;
                }
            }
        }
        TipView tipView = (TipView) a(R.id.tvChoose);
        if (tipView != null) {
            String sb2 = sb.toString();
            Intrinsics.checkExpressionValueIsNotNull(sb2, "titleStrBuilder.toString()");
            tipView.setTip(sb2);
        }
        if (z) {
            s();
        }
        a(this.K0, this.L0, this.M0, this.N0);
    }

    public final void b(int i2) {
        this.E0 = i2;
    }

    public final void c(int i2) {
        this.M0 = i2;
    }

    public final void b(@NotNull HashMap<Integer, View> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "<set-?>");
        this.F0 = hashMap;
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.N0 = str;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.L0 = str;
    }

    public final void c(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.T0 = textView;
    }

    public final void b(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkParameterIsNotNull(linearLayout, "<set-?>");
        this.P0 = linearLayout;
    }

    public final void c(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkParameterIsNotNull(linearLayout, "<set-?>");
        this.U0 = linearLayout;
    }

    public final void b(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.Q0 = textView;
    }

    private final void b(RecyclerView recyclerView) {
        recyclerView.setAdapter(this.B0);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.q0, 0, false));
        com.niming.weipa.ui.focus_on.widget.e eVar = new com.niming.weipa.ui.focus_on.widget.e();
        eVar.a(new c());
        this.B0.a(LabelModel.class, eVar, (i.f) null);
    }

    public final void a(@NotNull com.chad.library.adapter.base.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.B0 = aVar;
    }

    public final void a(@Nullable com.niming.weipa.ui.profile.adapter.m mVar) {
        this.C0 = mVar;
    }

    public final void a(@NotNull HashMap<Integer, View> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "<set-?>");
        this.H0 = hashMap;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        Bundle arguments = getArguments();
        Boolean valueOf = arguments != null ? Boolean.valueOf(arguments.getBoolean("isShowTitle", true)) : null;
        if (valueOf == null) {
            Intrinsics.throwNpe();
        }
        this.J0 = valueOf.booleanValue();
        setStatusLoading((XRefreshLayout) a(R.id.refreshLayout));
        c0();
    }

    public final void a(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "<set-?>");
        this.O0 = recyclerView;
    }

    public final void a(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.V0 = textView;
    }

    public final void a(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkParameterIsNotNull(linearLayout, "<set-?>");
        this.Y0 = linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.niming.weipa.ui.focus_on.widget.CategoriesPopupView, T] */
    public final void a(View view, ArrayList<LabelModel> arrayList) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        b.a a2 = new b.a(this.q0).a(view).b((Boolean) true).a(new o());
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        BasePopupView a3 = a2.a((BasePopupView) new CategoriesPopupView(activity, arrayList, this.I0));
        if (a3 != null) {
            objectRef.element = (CategoriesPopupView) a3;
            ((CategoriesPopupView) objectRef.element).setOnClickListener(new n(objectRef));
            ((CategoriesPopupView) objectRef.element).r();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.CategoriesPopupView");
    }

    static /* synthetic */ void a(a aVar, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        aVar.d(z);
    }

    private final void a(String str, String str2, int i2, String str3) {
        com.niming.weipa.e.c.b().a(this.w0, str, i2, str2, str3, new m(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ArrayList<VideoInfo2> arrayList, ArrayList<VideoInfo2> arrayList2, List<? extends Ad2> list) {
        if (!list.isEmpty()) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.d1++;
                if (i2 != 0 && this.d1 % v.f9338a.f() == 0) {
                    VideoInfo2 videoInfo2 = new VideoInfo2();
                    videoInfo2.setAd(true);
                    if (v.f9338a.f() == list.size()) {
                        videoInfo2.setAd2((Ad2) list.get((this.d1 / list.size()) % list.size()));
                    } else {
                        videoInfo2.setAd2((Ad2) list.get(this.d1 % list.size()));
                    }
                    videoInfo2.setType(VideoInfo2.AD_MODEL);
                    arrayList.add(i2, videoInfo2);
                }
                arrayList.add(arrayList2.get(i2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(HashMap<Integer, View> hashMap, View view) {
        for (Map.Entry<Integer, View> entry : hashMap.entrySet()) {
            boolean z = entry.getKey().intValue() == view.getId();
            entry.getValue().setSelected(z);
            b bVar = this.I0.get(entry.getKey());
            if (bVar != null) {
                bVar.a(z);
            }
        }
    }
}
