package com.niming.weipa.ui.hot_video;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.ui.discovered.model.DiscoverRecommendModel;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotShortVideoAdapter2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0004\u001b\u001c\u001d\u001eB\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J\u001c\u0010\u0014\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J\u001c\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0011H\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0006¨\u0006\u001f"}, d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2$ViewHolder;", "datas", "", "Lcom/niming/weipa/model/VideoInfo2;", "(Ljava/util/List;)V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "getDatas", "()Ljava/util/List;", "setDatas", "getItemCount", "", "getItemViewType", "position", "onBindViewHolder", "", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "Companion", "HotShortAdItemView", "HotShortVideoItemView", "ViewHolder", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class b extends RecyclerView.Adapter<d> {

    /* renamed from: c  reason: collision with root package name */
    private static final int f8786c = 0;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public Context f8788a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private List<? extends VideoInfo2> f8789b;
    public static final a e = new a(null);

    /* renamed from: d  reason: collision with root package name */
    private static final int f8787d = 1;

    /* compiled from: HotShortVideoAdapter2.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final int a() {
            return b.f8786c;
        }

        public final int b() {
            return b.f8787d;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: HotShortVideoAdapter2.kt */
    /* renamed from: com.niming.weipa.ui.hot_video.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public final class C0313b extends d {

        /* renamed from: b  reason: collision with root package name */
        private SampleCoverVideo f8790b;

        /* renamed from: c  reason: collision with root package name */
        private ImageView f8791c;

        /* renamed from: d  reason: collision with root package name */
        private TextView f8792d;
        private TextView e;
        final /* synthetic */ b f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0313b(@NotNull b bVar, View itemView) {
            super(bVar, itemView);
            Intrinsics.checkParameterIsNotNull(itemView, "itemView");
            this.f = bVar;
            this.f8790b = (SampleCoverVideo) itemView.findViewById(R.id.detailVideoPlayer);
            this.f8791c = (ImageView) itemView.findViewById(R.id.ivAd);
            this.f8792d = (TextView) itemView.findViewById(R.id.tvCheckDetail);
            this.e = (TextView) itemView.findViewById(R.id.tvTitle);
        }

        public final SampleCoverVideo a() {
            return this.f8790b;
        }

        public final ImageView b() {
            return this.f8791c;
        }

        public final TextView c() {
            return this.f8792d;
        }

        public final TextView d() {
            return this.e;
        }

        public final void a(SampleCoverVideo sampleCoverVideo) {
            this.f8790b = sampleCoverVideo;
        }

        public final void b(TextView textView) {
            this.e = textView;
        }

        public final void a(ImageView imageView) {
            this.f8791c = imageView;
        }

        public final void a(TextView textView) {
            this.f8792d = textView;
        }
    }

    /* compiled from: HotShortVideoAdapter2.kt */
    /* loaded from: classes2.dex */
    public class c extends d {

        /* renamed from: b  reason: collision with root package name */
        private SampleCoverVideo f8793b;

        /* renamed from: c  reason: collision with root package name */
        private TextView f8794c;

        /* renamed from: d  reason: collision with root package name */
        private TextView f8795d;
        private TextView e;
        private ImageView f;
        private TextView g;
        private TextView h;
        private TextView i;
        private TextView j;
        private LinearLayout k;
        final /* synthetic */ b l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull b bVar, View itemView) {
            super(bVar, itemView);
            Intrinsics.checkParameterIsNotNull(itemView, "itemView");
            this.l = bVar;
            this.f8793b = (SampleCoverVideo) itemView.findViewById(R.id.detailVideoPlayer);
            this.f8794c = (TextView) itemView.findViewById(R.id.tvTimeDown);
            this.f8795d = (TextView) itemView.findViewById(R.id.tvHot);
            this.e = (TextView) itemView.findViewById(R.id.tvTitle);
            this.f = (ImageView) itemView.findViewById(R.id.ivAvatar);
            this.g = (TextView) itemView.findViewById(R.id.tvNickname);
            this.h = (TextView) itemView.findViewById(R.id.tvAddFocusOn);
            this.i = (TextView) itemView.findViewById(R.id.tvNeedVip);
            this.j = (TextView) itemView.findViewById(R.id.tvNeedVip2);
            this.k = (LinearLayout) itemView.findViewById(R.id.llLabelContainer);
        }

        public final SampleCoverVideo a() {
            return this.f8793b;
        }

        public final void b(TextView textView) {
            this.f8794c = textView;
        }

        public final void c(TextView textView) {
            this.f8795d = textView;
        }

        public final TextView d() {
            return this.h;
        }

        public final TextView e() {
            return this.f8794c;
        }

        public final TextView f() {
            return this.f8795d;
        }

        public final void g(TextView textView) {
            this.e = textView;
        }

        public final TextView h() {
            return this.j;
        }

        public final TextView i() {
            return this.g;
        }

        public final TextView j() {
            return this.e;
        }

        public final void a(SampleCoverVideo sampleCoverVideo) {
            this.f8793b = sampleCoverVideo;
        }

        public final ImageView b() {
            return this.f;
        }

        public final LinearLayout c() {
            return this.k;
        }

        public final void d(TextView textView) {
            this.i = textView;
        }

        public final void e(TextView textView) {
            this.j = textView;
        }

        public final void f(TextView textView) {
            this.g = textView;
        }

        public final TextView g() {
            return this.i;
        }

        public final void a(ImageView imageView) {
            this.f = imageView;
        }

        public final void a(TextView textView) {
            this.h = textView;
        }

        public final void a(LinearLayout linearLayout) {
            this.k = linearLayout;
        }
    }

    /* compiled from: HotShortVideoAdapter2.kt */
    /* loaded from: classes2.dex */
    public class d extends RecyclerView.a0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f8796a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull b bVar, View itemView) {
            super(itemView);
            Intrinsics.checkParameterIsNotNull(itemView, "itemView");
            this.f8796a = bVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoAdapter2.kt */
    /* loaded from: classes2.dex */
    public static final class e extends Lambda implements Function1<TextView, Unit> {
        final /* synthetic */ VideoInfo2.CategoryBean $bean;
        final /* synthetic */ d $holder$inlined;
        final /* synthetic */ b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(VideoInfo2.CategoryBean categoryBean, b bVar, d dVar) {
            super(1);
            this.$bean = categoryBean;
            this.this$0 = bVar;
            this.$holder$inlined = dVar;
        }

        public final void a(@NotNull TextView it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiscoverRecommendModel.DataBean dataBean = new DiscoverRecommendModel.DataBean();
            VideoInfo2.CategoryBean bean = this.$bean;
            Intrinsics.checkExpressionValueIsNotNull(bean, "bean");
            dataBean.setKey_id(bean.getType_id());
            VideoInfo2.CategoryBean bean2 = this.$bean;
            Intrinsics.checkExpressionValueIsNotNull(bean2, "bean");
            dataBean.setKeys_title(bean2.getTitle());
            DiscoveredDetailActivity2.u0.a(this.this$0.getContext(), dataBean);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoAdapter2.kt */
    /* loaded from: classes2.dex */
    public static final class f extends Lambda implements Function1<TextView, Unit> {
        final /* synthetic */ Ad2 $ad;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Ad2 ad2) {
            super(1);
            this.$ad = ad2;
        }

        public final void a(TextView textView) {
            Context context = b.this.getContext();
            if (context != null) {
                String link = this.$ad.getLink();
                Intrinsics.checkExpressionValueIsNotNull(link, "ad.link");
                com.niming.weipa.utils.b.a((Activity) context, link, false, false, this.$ad.getPosition(), 12, (Object) null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    public b(@NotNull List<? extends VideoInfo2> datas) {
        Intrinsics.checkParameterIsNotNull(datas, "datas");
        this.f8789b = datas;
    }

    public final void a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f8788a = context;
    }

    @NotNull
    public final List<VideoInfo2> d() {
        return this.f8789b;
    }

    @NotNull
    public final Context getContext() {
        Context context = this.f8788a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f8789b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return ((VideoInfo2) this.f8789b.get(i)).isAd() ? f8786c : f8787d;
    }

    public final void setDatas(@NotNull List<? extends VideoInfo2> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f8789b = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0113  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull com.niming.weipa.ui.hot_video.b.d r18, int r19) {
        /*
            Method dump skipped, instructions count: 627
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.ui.hot_video.b.onBindViewHolder(com.niming.weipa.ui.hot_video.b$d, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public d onCreateViewHolder(@NotNull ViewGroup parent, int i) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "parent.context");
        this.f8788a = context;
        Context context2 = this.f8788a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        View shortVideoItemView = LayoutInflater.from(context2).inflate(R.layout.item_view_hot_short_video, parent, false);
        View adItemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_view_ad, parent, false);
        if (i == f8786c) {
            Intrinsics.checkExpressionValueIsNotNull(adItemView, "adItemView");
            return new C0313b(this, adItemView);
        }
        Intrinsics.checkExpressionValueIsNotNull(shortVideoItemView, "shortVideoItemView");
        return new c(this, shortVideoItemView);
    }
}
