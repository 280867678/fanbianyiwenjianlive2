package com.niming.weipa.p298ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.focus_on.adapter.IndexTypeSixLongVideoAdapter;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: IndexTypeVideo3SixLongView2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020,H\u0002J\b\u0010.\u001a\u00020,H\u0002J(\u0010/\u001a\u00020,2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0019H\u0002J\u0010\u00105\u001a\u00020,2\u0006\u00106\u001a\u00020\u0002H\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u00067"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeVideo3SixLongView2;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "isVipTab", "", "(Landroid/content/Context;Landroid/view/View;Z)V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeSixLongVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeSixLongVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeSixLongVideoAdapter;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "currentPage", "", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "data", "Lcom/niming/weipa/model/RecommendModel;", "getData", "()Lcom/niming/weipa/model/RecommendModel;", "setData", "(Lcom/niming/weipa/model/RecommendModel;)V", "()Z", "setVipTab", "(Z)V", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "initRecyclerView", "", "startChangeLoadMoreAni", "stopChangeLoadMoreAni", "tabChange", "protocol", "", "module_id", "page", "page_size", "update", "t", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.l  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class IndexTypeVideo3SixLongView2 extends BaseViewHolderViewHolder<RecommendBinderModel> {
    @NotNull

    /* renamed from: a */
    public RecommendModel f30475a;
    @NotNull

    /* renamed from: b */
    public IndexTypeSixLongVideoAdapter f30476b;

    /* renamed from: c */
    private int f30477c = 2;
    @NotNull

    /* renamed from: d */
    private final AbsHttpCallback f30478d = new C5755a();
    @NotNull

    /* renamed from: e */
    private Context f30479e;
    @NotNull

    /* renamed from: f */
    private View f30480f;

    /* renamed from: g */
    private boolean f30481g;

    /* compiled from: IndexTypeVideo3SixLongView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.l$1 */
    /* loaded from: classes2.dex */
    static final class C57511 extends Lambda implements Function1<TextView, Unit> {
        C57511() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9388a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9388a(TextView textView) {
            Context e = IndexTypeVideo3SixLongView2.this.m9394e();
            if (e != null) {
                String more_link = IndexTypeVideo3SixLongView2.this.m9408a().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a((Activity) e, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: IndexTypeVideo3SixLongView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.l$2 */
    /* loaded from: classes2.dex */
    static final class C57522 extends Lambda implements Function1<ImageView, Unit> {
        C57522() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m9387a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9387a(ImageView imageView) {
            Context e = IndexTypeVideo3SixLongView2.this.m9394e();
            if (e != null) {
                String more_link = IndexTypeVideo3SixLongView2.this.m9408a().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a((Activity) e, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: IndexTypeVideo3SixLongView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.l$3 */
    /* loaded from: classes2.dex */
    static final class C57533 extends Lambda implements Function1<View, Unit> {
        C57533() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m9386a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9386a(View view) {
            Context e = IndexTypeVideo3SixLongView2.this.m9394e();
            if (e != null) {
                String more_link = IndexTypeVideo3SixLongView2.this.m9408a().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a((Activity) e, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: IndexTypeVideo3SixLongView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.l$4 */
    /* loaded from: classes2.dex */
    static final class C57544 extends Lambda implements Function1<View, Unit> {
        C57544() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m9385a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9385a(View view) {
            IndexTypeVideo3SixLongView2 lVar = IndexTypeVideo3SixLongView2.this;
            String protocol = lVar.m9408a().getProtocol();
            Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
            lVar.m9399a(protocol, IndexTypeVideo3SixLongView2.this.m9408a().getId(), IndexTypeVideo3SixLongView2.this.m9396c(), IndexTypeVideo3SixLongView2.this.m9408a().getLimit());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypeVideo3SixLongView2(@NotNull Context context, @NotNull View view, boolean z) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.f30479e = context;
        this.f30480f = view;
        this.f30481g = z;
        m9391h();
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        C6545i.m6557a((TextView) itemView.findViewById(C5205R.C5207id.tvMore), 0L, new C57511(), 1, null);
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        C6545i.m6557a((ImageView) itemView2.findViewById(C5205R.C5207id.ivArrowMore), 0L, new C57522(), 1, null);
        View itemView3 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
        C6545i.m6557a(itemView3.findViewById(C5205R.C5207id.viewMoreBg), 0L, new C57533(), 1, null);
        View itemView4 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView4, "itemView");
        C6545i.m6557a(itemView4.findViewById(C5205R.C5207id.viewChangeBg), 0L, new C57544(), 1, null);
    }

    /* renamed from: a */
    public final void m9406a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f30479e = context;
    }

    /* renamed from: a */
    public final void m9405a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f30480f = view;
    }

    /* renamed from: a */
    public final void m9398a(boolean z) {
        this.f30481g = z;
    }

    @NotNull
    /* renamed from: e */
    public final Context m9394e() {
        return this.f30479e;
    }

    @NotNull
    /* renamed from: f */
    public final View m9393f() {
        return this.f30480f;
    }

    /* renamed from: g */
    public final boolean m9392g() {
        return this.f30481g;
    }

    @NotNull
    /* renamed from: a */
    public final RecommendModel m9408a() {
        RecommendModel recommendModel = this.f30475a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        return recommendModel;
    }

    /* renamed from: a */
    public final void m9403a(@NotNull RecommendModel recommendModel) {
        Intrinsics.checkParameterIsNotNull(recommendModel, "<set-?>");
        this.f30475a = recommendModel;
    }

    /* renamed from: a */
    public final void m9402a(@NotNull IndexTypeSixLongVideoAdapter qVar) {
        Intrinsics.checkParameterIsNotNull(qVar, "<set-?>");
        this.f30476b = qVar;
    }

    @NotNull
    /* renamed from: b */
    public final IndexTypeSixLongVideoAdapter m9397b() {
        IndexTypeSixLongVideoAdapter qVar = this.f30476b;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return qVar;
    }

    /* renamed from: a */
    public final void m9407a(int i) {
        this.f30477c = i;
    }

    /* renamed from: c */
    public final int m9396c() {
        return this.f30477c;
    }

    /* renamed from: h */
    private final void m9391h() {
        this.f30476b = new IndexTypeSixLongVideoAdapter(this.f30479e);
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        RecyclerView recyclerView = (RecyclerView) itemView.findViewById(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "itemView.recyclerView");
        IndexTypeSixLongVideoAdapter qVar = this.f30476b;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(qVar);
        IndexTypeSixLongVideoAdapter qVar2 = this.f30476b;
        if (qVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        qVar2.setOnItemClickListener(new C5756b());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f30479e, 2);
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(10.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        ((RecyclerView) itemView2.findViewById(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        View itemView3 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
        RecyclerView recyclerView2 = (RecyclerView) itemView3.findViewById(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "itemView.recyclerView");
        recyclerView2.setLayoutManager(gridLayoutManager);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo3SixLongView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.l$b */
    /* loaded from: classes2.dex */
    public static final class C5756b implements BaseAdapter.AbstractC5107a {
        C5756b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c() && i < IndexTypeVideo3SixLongView2.this.m9408a().getVideo_3_data().size()) {
                VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
                Context e = IndexTypeVideo3SixLongView2.this.m9394e();
                VideoInfo2 videoInfo2 = IndexTypeVideo3SixLongView2.this.m9408a().getVideo_3_data().get(i);
                Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "data.video_3_data[position]");
                VideoDetailActivity.C5539a.m10228a(aVar, e, videoInfo2, 0, 4, null);
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7858a(@NotNull RecommendBinderModel t) {
        Intrinsics.checkParameterIsNotNull(t, "t");
        RecommendModel recommendModel = t.getRecommendModel();
        Intrinsics.checkExpressionValueIsNotNull(recommendModel, "t.recommendModel");
        this.f30475a = recommendModel;
        RecommendModel recommendModel2 = this.f30475a;
        if (recommendModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (recommendModel2.getVideo_3_data() != null) {
            RecommendModel recommendModel3 = this.f30475a;
            if (recommendModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            if (recommendModel3.getVideo_3_data().size() != 0) {
                IndexTypeSixLongVideoAdapter qVar = this.f30476b;
                if (qVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                RecommendModel recommendModel4 = this.f30475a;
                if (recommendModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                qVar.replaceAll(recommendModel4.getVideo_3_data());
                RecommendModel recommendModel5 = this.f30475a;
                if (recommendModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                if (TextUtils.isEmpty(recommendModel5.getTitle())) {
                    View itemView = this.itemView;
                    Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
                    TextView textView = (TextView) itemView.findViewById(C5205R.C5207id.tvModelTitle);
                    Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvModelTitle");
                    textView.setVisibility(8);
                    View itemView2 = this.itemView;
                    Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
                    TextView textView2 = (TextView) itemView2.findViewById(C5205R.C5207id.tvMore);
                    Intrinsics.checkExpressionValueIsNotNull(textView2, "itemView.tvMore");
                    textView2.setVisibility(8);
                    View itemView3 = this.itemView;
                    Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
                    ImageView imageView = (ImageView) itemView3.findViewById(C5205R.C5207id.ivArrowMore);
                    Intrinsics.checkExpressionValueIsNotNull(imageView, "itemView.ivArrowMore");
                    imageView.setVisibility(8);
                    return;
                }
                View itemView4 = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView4, "itemView");
                TextView textView3 = (TextView) itemView4.findViewById(C5205R.C5207id.tvModelTitle);
                Intrinsics.checkExpressionValueIsNotNull(textView3, "itemView.tvModelTitle");
                textView3.setVisibility(0);
                View itemView5 = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView5, "itemView");
                TextView textView4 = (TextView) itemView5.findViewById(C5205R.C5207id.tvMore);
                Intrinsics.checkExpressionValueIsNotNull(textView4, "itemView.tvMore");
                textView4.setVisibility(0);
                View itemView6 = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView6, "itemView");
                ImageView imageView2 = (ImageView) itemView6.findViewById(C5205R.C5207id.ivArrowMore);
                Intrinsics.checkExpressionValueIsNotNull(imageView2, "itemView.ivArrowMore");
                imageView2.setVisibility(0);
                View itemView7 = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView7, "itemView");
                TextView textView5 = (TextView) itemView7.findViewById(C5205R.C5207id.tvModelTitle);
                Intrinsics.checkExpressionValueIsNotNull(textView5, "itemView.tvModelTitle");
                RecommendModel recommendModel6 = this.f30475a;
                if (recommendModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                textView5.setText(recommendModel6.getTitle());
                return;
            }
        }
        View itemView8 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView8, "itemView");
        ConstraintLayout constraintLayout = (ConstraintLayout) itemView8.findViewById(C5205R.C5207id.rootContainer3);
        Intrinsics.checkExpressionValueIsNotNull(constraintLayout, "itemView.rootContainer3");
        constraintLayout.setVisibility(8);
    }

    /* renamed from: i */
    private final void m9390i() {
        Animation loadAnimation = AnimationUtils.loadAnimation(this.f30479e, R.anim.rotate);
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        ((ImageView) itemView.findViewById(C5205R.C5207id.ivFrontChange)).startAnimation(loadAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public final void m9389j() {
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        ((ImageView) itemView.findViewById(C5205R.C5207id.ivFrontChange)).clearAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9399a(String str, int i, int i2, int i3) {
        m9390i();
        if (this.f30481g) {
            HttpHelper2.m11293a().m11250b(str, i, i2, i3, this.f30478d);
        } else {
            HttpHelper2.m11293a().m11273a(str, i, i2, i3, this.f30478d);
        }
    }

    /* compiled from: IndexTypeVideo3SixLongView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/IndexTypeVideo3SixLongView2$absHttpCallback$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.l$a */
    /* loaded from: classes2.dex */
    public static final class C5755a extends AbsHttpCallback {
        C5755a() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            IndexTypeVideo3SixLongView2.this.m9389j();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<VideoInfo2> b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (IndexTypeVideo3SixLongView2.this.m9396c() == 1) {
                    if (b.size() == 0) {
                        ToastUtils.m30052a("换不动了呢", new Object[0]);
                        return;
                    }
                    IndexTypeVideo3SixLongView2.this.m9397b().replaceAll(b);
                    IndexTypeVideo3SixLongView2.this.m9408a().setVideo_3_data(b);
                    IndexTypeVideo3SixLongView2 lVar = IndexTypeVideo3SixLongView2.this;
                    lVar.m9407a(lVar.m9396c() + 1);
                } else if (b.size() == 0) {
                    IndexTypeVideo3SixLongView2.this.m9407a(1);
                    IndexTypeVideo3SixLongView2 lVar2 = IndexTypeVideo3SixLongView2.this;
                    String protocol = lVar2.m9408a().getProtocol();
                    Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
                    lVar2.m9399a(protocol, IndexTypeVideo3SixLongView2.this.m9408a().getId(), IndexTypeVideo3SixLongView2.this.m9396c(), IndexTypeVideo3SixLongView2.this.m9408a().getLimit());
                } else {
                    IndexTypeVideo3SixLongView2.this.m9397b().replaceAll(b);
                    IndexTypeVideo3SixLongView2.this.m9408a().setVideo_3_data(b);
                    IndexTypeVideo3SixLongView2 lVar3 = IndexTypeVideo3SixLongView2.this;
                    lVar3.m9407a(lVar3.m9396c() + 1);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    @NotNull
    /* renamed from: d */
    public final AbsHttpCallback m9395d() {
        return this.f30478d;
    }
}
