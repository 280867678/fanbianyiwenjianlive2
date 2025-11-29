package com.niming.weipa.p298ui.hot_video;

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
import com.niming.weipa.p298ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.p298ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0004\u001b\u001c\u001d\u001eB\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J\u001c\u0010\u0014\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J\u001c\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0011H\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0006¨\u0006\u001f"}, m3940d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2$ViewHolder;", "datas", "", "Lcom/niming/weipa/model/VideoInfo2;", "(Ljava/util/List;)V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "getDatas", "()Ljava/util/List;", "setDatas", "getItemCount", "", "getItemViewType", "position", "onBindViewHolder", "", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "Companion", "HotShortAdItemView", "HotShortVideoItemView", "ViewHolder", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.hot_video.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class HotShortVideoAdapter2 extends RecyclerView.Adapter<C5821d> {

    /* renamed from: d */
    private static final int f30675d = 0;
    @NotNull

    /* renamed from: a */
    public Context f30677a;
    @NotNull

    /* renamed from: c */
    private List<? extends VideoInfo2> f30678c;

    /* renamed from: b */
    public static final C5818a f30674b = new C5818a(null);

    /* renamed from: e */
    private static final int f30676e = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoAdapter2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "invoke", "com/niming/weipa/ui/hot_video/HotShortVideoAdapter2$onBindViewHolder$2$1"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.b$e */
    /* loaded from: classes2.dex */
    public static final class C5822e extends Lambda implements Function1<TextView, Unit> {
        final /* synthetic */ VideoInfo2.CategoryBean $bean;
        final /* synthetic */ C5821d $holder$inlined;
        final /* synthetic */ HotShortVideoAdapter2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5822e(VideoInfo2.CategoryBean categoryBean, HotShortVideoAdapter2 bVar, C5821d dVar) {
            super(1);
            this.$bean = categoryBean;
            this.this$0 = bVar;
            this.$holder$inlined = dVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9106a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9106a(@NotNull TextView it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiscoverRecommendModel.DataBean dataBean = new DiscoverRecommendModel.DataBean();
            VideoInfo2.CategoryBean bean = this.$bean;
            Intrinsics.checkExpressionValueIsNotNull(bean, "bean");
            dataBean.setKey_id(bean.getType_id());
            VideoInfo2.CategoryBean bean2 = this.$bean;
            Intrinsics.checkExpressionValueIsNotNull(bean2, "bean");
            dataBean.setKeys_title(bean2.getTitle());
            DiscoveredDetailActivity2.f29447c.m10961a(this.this$0.m9144a(), dataBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoAdapter2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.b$f */
    /* loaded from: classes2.dex */
    public static final class C5823f extends Lambda implements Function1<TextView, Unit> {
        final /* synthetic */ Ad2 $ad;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5823f(Ad2 ad2) {
            super(1);
            this.$ad = ad2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9105a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9105a(TextView textView) {
            Context a = HotShortVideoAdapter2.this.m9144a();
            if (a != null) {
                String link = this.$ad.getLink();
                Intrinsics.checkExpressionValueIsNotNull(link, "ad.link");
                ActivityJumpUtil.m6610a((Activity) a, link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    public HotShortVideoAdapter2(@NotNull List<? extends VideoInfo2> datas) {
        Intrinsics.checkParameterIsNotNull(datas, "datas");
        this.f30678c = datas;
    }

    /* renamed from: a */
    public final void m9140a(@NotNull List<? extends VideoInfo2> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f30678c = list;
    }

    @NotNull
    /* renamed from: b */
    public final List<VideoInfo2> m9139b() {
        return this.f30678c;
    }

    @NotNull
    /* renamed from: a */
    public final Context m9144a() {
        Context context = this.f30677a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return context;
    }

    /* renamed from: a */
    public final void m9143a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f30677a = context;
    }

    /* compiled from: HotShortVideoAdapter2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2$Companion;", "", "()V", "TYPE_AD", "", "getTYPE_AD", "()I", "TYPE_VIDEO", "getTYPE_VIDEO", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.b$a */
    /* loaded from: classes2.dex */
    public static final class C5818a {
        private C5818a() {
        }

        public /* synthetic */ C5818a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m9136a() {
            return HotShortVideoAdapter2.f30675d;
        }

        /* renamed from: b */
        public final int m9135b() {
            return HotShortVideoAdapter2.f30676e;
        }
    }

    /* compiled from: HotShortVideoAdapter2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0096\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2;Landroid/view/View;)V", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.b$d */
    /* loaded from: classes2.dex */
    public class C5821d extends RecyclerView.AbstractC0959t {

        /* renamed from: b */
        final /* synthetic */ HotShortVideoAdapter2 f30695b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5821d(HotShortVideoAdapter2 bVar, @NotNull View itemView) {
            super(itemView);
            Intrinsics.checkParameterIsNotNull(itemView, "itemView");
            this.f30695b = bVar;
        }
    }

    /* compiled from: HotShortVideoAdapter2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0096\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\"\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\n \b*\u0004\u0018\u00010\u000e0\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\n \b*\u0004\u0018\u00010\u00140\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\n \b*\u0004\u0018\u00010\u001a0\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\n \b*\u0004\u0018\u00010\u001a0\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\"\u0010\"\u001a\n \b*\u0004\u0018\u00010\u001a0\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\"\u0010%\u001a\n \b*\u0004\u0018\u00010\u001a0\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001c\"\u0004\b'\u0010\u001eR\"\u0010(\u001a\n \b*\u0004\u0018\u00010\u001a0\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010\u001eR\"\u0010+\u001a\n \b*\u0004\u0018\u00010\u001a0\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001c\"\u0004\b-\u0010\u001eR\"\u0010.\u001a\n \b*\u0004\u0018\u00010\u001a0\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010\u001e¨\u00061"}, m3940d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2$HotShortVideoItemView;", "Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2$ViewHolder;", "Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2;", "itemView", "Landroid/view/View;", "(Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2;Landroid/view/View;)V", "detailVideoPlayer", "Lcom/niming/weipa/ui/hot_video/SampleCoverVideo;", "kotlin.jvm.PlatformType", "getDetailVideoPlayer", "()Lcom/niming/weipa/ui/hot_video/SampleCoverVideo;", "setDetailVideoPlayer", "(Lcom/niming/weipa/ui/hot_video/SampleCoverVideo;)V", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "setIvAvatar", "(Landroid/widget/ImageView;)V", "llLabelContainer", "Landroid/widget/LinearLayout;", "getLlLabelContainer", "()Landroid/widget/LinearLayout;", "setLlLabelContainer", "(Landroid/widget/LinearLayout;)V", "tvAddFocusOn", "Landroid/widget/TextView;", "getTvAddFocusOn", "()Landroid/widget/TextView;", "setTvAddFocusOn", "(Landroid/widget/TextView;)V", "tvFishTimeDown", "getTvFishTimeDown", "setTvFishTimeDown", "tvHot", "getTvHot", "setTvHot", "tvNeedVip", "getTvNeedVip", "setTvNeedVip", "tvNeedVip2", "getTvNeedVip2", "setTvNeedVip2", "tvNickname", "getTvNickname", "setTvNickname", "tvTitle", "getTvTitle", "setTvTitle", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.b$c */
    /* loaded from: classes2.dex */
    public class C5820c extends C5821d {

        /* renamed from: a */
        final /* synthetic */ HotShortVideoAdapter2 f30684a;

        /* renamed from: c */
        private SampleCoverVideo f30685c;

        /* renamed from: d */
        private TextView f30686d;

        /* renamed from: e */
        private TextView f30687e;

        /* renamed from: f */
        private TextView f30688f;

        /* renamed from: g */
        private ImageView f30689g;

        /* renamed from: h */
        private TextView f30690h;

        /* renamed from: i */
        private TextView f30691i;

        /* renamed from: j */
        private TextView f30692j;

        /* renamed from: k */
        private TextView f30693k;

        /* renamed from: l */
        private LinearLayout f30694l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5820c(HotShortVideoAdapter2 bVar, @NotNull View itemView) {
            super(bVar, itemView);
            Intrinsics.checkParameterIsNotNull(itemView, "itemView");
            this.f30684a = bVar;
            this.f30685c = (SampleCoverVideo) itemView.findViewById(R.id.detailVideoPlayer);
            this.f30686d = (TextView) itemView.findViewById(R.id.tvTimeDown);
            this.f30687e = (TextView) itemView.findViewById(R.id.tvHot);
            this.f30688f = (TextView) itemView.findViewById(R.id.tvTitle);
            this.f30689g = (ImageView) itemView.findViewById(R.id.ivAvatar);
            this.f30690h = (TextView) itemView.findViewById(R.id.tvNickname);
            this.f30691i = (TextView) itemView.findViewById(R.id.tvAddFocusOn);
            this.f30692j = (TextView) itemView.findViewById(R.id.tvNeedVip);
            this.f30693k = (TextView) itemView.findViewById(R.id.tvNeedVip2);
            this.f30694l = (LinearLayout) itemView.findViewById(R.id.llLabelContainer);
        }

        /* renamed from: a */
        public final SampleCoverVideo m9126a() {
            return this.f30685c;
        }

        /* renamed from: a */
        public final void m9122a(SampleCoverVideo sampleCoverVideo) {
            this.f30685c = sampleCoverVideo;
        }

        /* renamed from: a */
        public final void m9123a(TextView textView) {
            this.f30686d = textView;
        }

        /* renamed from: b */
        public final TextView m9121b() {
            return this.f30686d;
        }

        /* renamed from: b */
        public final void m9120b(TextView textView) {
            this.f30687e = textView;
        }

        /* renamed from: c */
        public final TextView m9119c() {
            return this.f30687e;
        }

        /* renamed from: c */
        public final void m9118c(TextView textView) {
            this.f30688f = textView;
        }

        /* renamed from: d */
        public final TextView m9117d() {
            return this.f30688f;
        }

        /* renamed from: a */
        public final void m9125a(ImageView imageView) {
            this.f30689g = imageView;
        }

        /* renamed from: e */
        public final ImageView m9115e() {
            return this.f30689g;
        }

        /* renamed from: d */
        public final void m9116d(TextView textView) {
            this.f30690h = textView;
        }

        /* renamed from: f */
        public final TextView m9113f() {
            return this.f30690h;
        }

        /* renamed from: e */
        public final void m9114e(TextView textView) {
            this.f30691i = textView;
        }

        /* renamed from: g */
        public final TextView m9111g() {
            return this.f30691i;
        }

        /* renamed from: f */
        public final void m9112f(TextView textView) {
            this.f30692j = textView;
        }

        /* renamed from: h */
        public final TextView m9109h() {
            return this.f30692j;
        }

        /* renamed from: g */
        public final void m9110g(TextView textView) {
            this.f30693k = textView;
        }

        /* renamed from: i */
        public final TextView m9108i() {
            return this.f30693k;
        }

        /* renamed from: a */
        public final void m9124a(LinearLayout linearLayout) {
            this.f30694l = linearLayout;
        }

        /* renamed from: j */
        public final LinearLayout m9107j() {
            return this.f30694l;
        }
    }

    /* compiled from: HotShortVideoAdapter2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\"\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\n \b*\u0004\u0018\u00010\u000e0\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\n \b*\u0004\u0018\u00010\u00140\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\n \b*\u0004\u0018\u00010\u00140\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, m3940d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2$HotShortAdItemView;", "Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2$ViewHolder;", "Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2;", "itemView", "Landroid/view/View;", "(Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2;Landroid/view/View;)V", "detailVideoPlayer", "Lcom/niming/weipa/ui/hot_video/SampleCoverVideo;", "kotlin.jvm.PlatformType", "getDetailVideoPlayer", "()Lcom/niming/weipa/ui/hot_video/SampleCoverVideo;", "setDetailVideoPlayer", "(Lcom/niming/weipa/ui/hot_video/SampleCoverVideo;)V", "ivAd", "Landroid/widget/ImageView;", "getIvAd", "()Landroid/widget/ImageView;", "setIvAd", "(Landroid/widget/ImageView;)V", "tvCheckDetail", "Landroid/widget/TextView;", "getTvCheckDetail", "()Landroid/widget/TextView;", "setTvCheckDetail", "(Landroid/widget/TextView;)V", "tvTitle", "getTvTitle", "setTvTitle", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.b$b */
    /* loaded from: classes2.dex */
    public final class C5819b extends C5821d {

        /* renamed from: a */
        final /* synthetic */ HotShortVideoAdapter2 f30679a;

        /* renamed from: c */
        private SampleCoverVideo f30680c;

        /* renamed from: d */
        private ImageView f30681d;

        /* renamed from: e */
        private TextView f30682e;

        /* renamed from: f */
        private TextView f30683f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5819b(HotShortVideoAdapter2 bVar, @NotNull View itemView) {
            super(bVar, itemView);
            Intrinsics.checkParameterIsNotNull(itemView, "itemView");
            this.f30679a = bVar;
            this.f30680c = (SampleCoverVideo) itemView.findViewById(R.id.detailVideoPlayer);
            this.f30681d = (ImageView) itemView.findViewById(R.id.ivAd);
            this.f30682e = (TextView) itemView.findViewById(R.id.tvCheckDetail);
            this.f30683f = (TextView) itemView.findViewById(R.id.tvTitle);
        }

        /* renamed from: a */
        public final SampleCoverVideo m9134a() {
            return this.f30680c;
        }

        /* renamed from: a */
        public final void m9131a(SampleCoverVideo sampleCoverVideo) {
            this.f30680c = sampleCoverVideo;
        }

        /* renamed from: a */
        public final void m9133a(ImageView imageView) {
            this.f30681d = imageView;
        }

        /* renamed from: b */
        public final ImageView m9130b() {
            return this.f30681d;
        }

        /* renamed from: a */
        public final void m9132a(TextView textView) {
            this.f30682e = textView;
        }

        /* renamed from: c */
        public final TextView m9128c() {
            return this.f30682e;
        }

        /* renamed from: b */
        public final void m9129b(TextView textView) {
            this.f30683f = textView;
        }

        /* renamed from: d */
        public final TextView m9127d() {
            return this.f30683f;
        }
    }

    @NotNull
    /* renamed from: a */
    public C5821d onCreateViewHolder(@NotNull ViewGroup parent, int i) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "parent.context");
        this.f30677a = context;
        Context context2 = this.f30677a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        View shortVideoItemView = LayoutInflater.from(context2).inflate(R.layout.item_view_hot_short_video, parent, false);
        View adItemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_view_ad, parent, false);
        if (i == f30675d) {
            Intrinsics.checkExpressionValueIsNotNull(adItemView, "adItemView");
            return new C5819b(this, adItemView);
        }
        Intrinsics.checkExpressionValueIsNotNull(shortVideoItemView, "shortVideoItemView");
        return new C5820c(this, shortVideoItemView);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0117  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull com.niming.weipa.p298ui.hot_video.HotShortVideoAdapter2.C5821d r14, int r15) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.p298ui.hot_video.HotShortVideoAdapter2.onBindViewHolder(com.niming.weipa.ui.hot_video.b$d, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return ((VideoInfo2) this.f30678c.get(i)).isAd() ? f30675d : f30676e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f30678c.size();
    }
}
