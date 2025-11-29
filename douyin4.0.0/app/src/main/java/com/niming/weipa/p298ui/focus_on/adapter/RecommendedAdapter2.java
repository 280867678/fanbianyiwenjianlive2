package com.niming.weipa.p298ui.focus_on.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p298ui.focus_on.widget.Ad1RecommendModelView;
import com.niming.weipa.p298ui.focus_on.widget.Ad2VipTypeScrollItemView2;
import com.niming.weipa.p298ui.focus_on.widget.Ad3IndexTypeImageView2;
import com.niming.weipa.p298ui.focus_on.widget.BaseViewHolderViewHolder;
import com.niming.weipa.p298ui.focus_on.widget.IndexTypeVideo1PreviewView2;
import com.niming.weipa.p298ui.focus_on.widget.IndexTypeVideo2RowView2;
import com.niming.weipa.p298ui.focus_on.widget.IndexTypeVideo3SixLongView2;
import com.niming.weipa.p298ui.focus_on.widget.IndexTypeVideo4OneFourLongView2;
import com.niming.weipa.p298ui.focus_on.widget.IndexTypeVideo5NineShortView2;
import com.niming.weipa.p298ui.focus_on.widget.IndexTypeWaterFallHeaderView;
import com.niming.weipa.p298ui.focus_on.widget.VipTypeTopAd1View2;
import com.niming.weipa.p298ui.focus_on.widget.VipTypeUserInfoView2;
import com.niming.weipa.p298ui.profile.widget.ErrorWaterFallItemView;
import com.niming.weipa.p298ui.profile.widget.LongAdWaterFallItemView;
import com.niming.weipa.p298ui.profile.widget.LongVideoWaterFallItemView;
import com.niming.weipa.p298ui.profile.widget.ShortVideoWaterFallItemView;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RecommendedAdapter2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001NB%\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0014\u0010?\u001a\u00020@2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030AJ\b\u0010B\u001a\u00020\u000bH\u0016J\u0010\u0010C\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u000bH\u0016J\u001e\u0010E\u001a\u00020@2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010D\u001a\u00020\u000bH\u0016J\u001e\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020\u000bH\u0016J\u0016\u0010K\u001a\u00020@2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0016\u00109\u001a\u00020@2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u001e\u0010L\u001a\u00020@2\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006J\u0015\u0010=\u001a\u00020@2\u0006\u00109\u001a\u00020:H\u0007¢\u0006\u0002\bMR\u0014\u0010\n\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u0014\u0010\u0018\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u0014\u0010\u001a\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\rR\u0014\u0010\u001c\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\rR\u0014\u0010\u001e\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\rR\u0014\u0010 \u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\rR\u0014\u0010\"\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\rR\u0014\u0010$\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\rR\u0014\u0010&\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\rR\u0014\u0010(\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\rR\u0014\u0010*\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\rR\u001a\u0010,\u001a\u00020-X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u00106\"\u0004\b7\u00108R\u001c\u00109\u001a\u0004\u0018\u00010:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006O"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter2;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "datas", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "isVipTab", "", "(Ljava/util/ArrayList;Z)V", "TYPE_BIG_ONE_FOUR_VIDEO4", "", "getTYPE_BIG_ONE_FOUR_VIDEO4", "()I", "TYPE_IMAGE_AD", "getTYPE_IMAGE_AD", "TYPE_MODEL_AD1_BANNER", "getTYPE_MODEL_AD1_BANNER", "TYPE_MODEL_AD2_SCROLL", "getTYPE_MODEL_AD2_SCROLL", "TYPE_MODEL_AD3_IMAGE", "getTYPE_MODEL_AD3_IMAGE", "TYPE_MODEL_AD4_IMAGE", "getTYPE_MODEL_AD4_IMAGE", "TYPE_MODEL_NULL", "getTYPE_MODEL_NULL", "TYPE_MODEL_USER_INFO", "getTYPE_MODEL_USER_INFO", "TYPE_NINE_SHORT_VIDEO5", "getTYPE_NINE_SHORT_VIDEO5", "TYPE_PREVIEW_VIDEO1", "getTYPE_PREVIEW_VIDEO1", "TYPE_RECOMMEND_VIDEO", "getTYPE_RECOMMEND_VIDEO", "TYPE_ROW_VIDEO2", "getTYPE_ROW_VIDEO2", "TYPE_SIX_LONG_VIDEO3", "getTYPE_SIX_LONG_VIDEO3", "TYPE_VIP_MODEL_AD1", "getTYPE_VIP_MODEL_AD1", "TYPE_WATER_FALL_HEADER", "getTYPE_WATER_FALL_HEADER", "TYPE_WATER_FALL_VIDEO6", "getTYPE_WATER_FALL_VIDEO6", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "getDatas", "()Ljava/util/ArrayList;", "setDatas", "(Ljava/util/ArrayList;)V", "()Z", "setVipTab", "(Z)V", "onViewDetachedFromWindow", "Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter2$OnViewStateFromWindow;", "getOnViewDetachedFromWindow", "()Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter2$OnViewStateFromWindow;", "setOnViewDetachedFromWindow", "(Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter2$OnViewStateFromWindow;)V", "addAll", "", "", "getItemCount", "getItemViewType", "position", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onViewAttachedToWindow", "replaceAll", "setOnViewDetachedFromWindow1", "OnViewStateFromWindow", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.adapter.ab  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class RecommendedAdapter2 extends RecyclerView.Adapter<BaseViewHolderViewHolder<RecommendBinderModel>> {
    @NotNull

    /* renamed from: a */
    public Context f30062a;

    /* renamed from: b */
    private final int f30063b = 10;

    /* renamed from: c */
    private final int f30064c = 11;

    /* renamed from: d */
    private final int f30065d = 12;

    /* renamed from: e */
    private final int f30066e = 13;

    /* renamed from: f */
    private final int f30067f = 14;

    /* renamed from: g */
    private final int f30068g = 15;

    /* renamed from: h */
    private final int f30069h = 25;

    /* renamed from: i */
    private final int f30070i = 16;

    /* renamed from: j */
    private final int f30071j = 17;

    /* renamed from: k */
    private final int f30072k = 18;

    /* renamed from: l */
    private final int f30073l = 19;

    /* renamed from: m */
    private final int f30074m = 20;

    /* renamed from: n */
    private final int f30075n = 21;

    /* renamed from: o */
    private final int f30076o = 23;

    /* renamed from: p */
    private final int f30077p = 24;

    /* renamed from: q */
    private final int f30078q = 100;
    @Nullable

    /* renamed from: r */
    private AbstractC5565a f30079r;
    @NotNull

    /* renamed from: s */
    private ArrayList<RecommendBinderModel> f30080s;

    /* renamed from: t */
    private boolean f30081t;

    /* compiled from: RecommendedAdapter2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\b"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter2$OnViewStateFromWindow;", "", "onViewAttachedToWindow", "", "holder", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "onViewDetachedFromWindow", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.adapter.ab$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5565a {
        /* renamed from: a */
        void mo10132a(@NotNull BaseViewHolderViewHolder<RecommendBinderModel> dVar);

        /* renamed from: b */
        void mo10131b(@NotNull BaseViewHolderViewHolder<RecommendBinderModel> dVar);
    }

    public RecommendedAdapter2(@NotNull ArrayList<RecommendBinderModel> datas, boolean z) {
        Intrinsics.checkParameterIsNotNull(datas, "datas");
        this.f30080s = datas;
        this.f30081t = z;
    }

    /* renamed from: a */
    public final void m10155a(boolean z) {
        this.f30081t = z;
    }

    /* renamed from: b */
    public final void m10151b(@NotNull ArrayList<RecommendBinderModel> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f30080s = arrayList;
    }

    @NotNull
    /* renamed from: s */
    public final ArrayList<RecommendBinderModel> m10134s() {
        return this.f30080s;
    }

    /* renamed from: t */
    public final boolean m10133t() {
        return this.f30081t;
    }

    @NotNull
    /* renamed from: a */
    public final Context m10163a() {
        Context context = this.f30062a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return context;
    }

    /* renamed from: a */
    public final void m10162a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f30062a = context;
    }

    /* renamed from: b */
    public final int m10154b() {
        return this.f30063b;
    }

    /* renamed from: c */
    public final int m10150c() {
        return this.f30064c;
    }

    /* renamed from: d */
    public final int m10149d() {
        return this.f30065d;
    }

    /* renamed from: e */
    public final int m10148e() {
        return this.f30066e;
    }

    /* renamed from: f */
    public final int m10147f() {
        return this.f30067f;
    }

    /* renamed from: g */
    public final int m10146g() {
        return this.f30068g;
    }

    /* renamed from: h */
    public final int m10145h() {
        return this.f30069h;
    }

    /* renamed from: i */
    public final int m10144i() {
        return this.f30070i;
    }

    /* renamed from: j */
    public final int m10143j() {
        return this.f30071j;
    }

    /* renamed from: k */
    public final int m10142k() {
        return this.f30072k;
    }

    /* renamed from: l */
    public final int m10141l() {
        return this.f30073l;
    }

    /* renamed from: m */
    public final int m10140m() {
        return this.f30074m;
    }

    /* renamed from: n */
    public final int m10139n() {
        return this.f30075n;
    }

    /* renamed from: o */
    public final int m10138o() {
        return this.f30076o;
    }

    /* renamed from: p */
    public final int m10137p() {
        return this.f30077p;
    }

    /* renamed from: q */
    public final int m10136q() {
        return this.f30078q;
    }

    /* renamed from: a */
    public final void m10157a(@NotNull ArrayList<RecommendBinderModel> datas) {
        Intrinsics.checkParameterIsNotNull(datas, "datas");
        this.f30080s.clear();
        this.f30080s.addAll(datas);
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public final void m10156a(@NotNull List<? extends RecommendBinderModel> datas) {
        Intrinsics.checkParameterIsNotNull(datas, "datas");
        this.f30080s.addAll(datas);
        notifyItemRangeInserted(this.f30080s.size(), datas.size());
    }

    @NotNull
    /* renamed from: a */
    public BaseViewHolderViewHolder<RecommendBinderModel> onCreateViewHolder(@NotNull ViewGroup parent, int i) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "parent.context");
        this.f30062a = context;
        if (i == this.f30075n) {
            Context context2 = this.f30062a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view = LayoutInflater.from(context2).inflate(R.layout.item_view_recommend_ad, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view, "view");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
                layoutParams2.m36549a(true);
                view.setLayoutParams(layoutParams2);
                Context context3 = this.f30062a;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new Ad1RecommendModelView(context3, view);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.f30073l) {
            Context context4 = this.f30062a;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view2 = LayoutInflater.from(context4).inflate(R.layout.item_view_vip_type_ad_scroll, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view2, "view");
            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
            if (layoutParams3 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams4 = (StaggeredGridLayoutManager.LayoutParams) layoutParams3;
                layoutParams4.m36549a(true);
                view2.setLayoutParams(layoutParams4);
                Context context5 = this.f30062a;
                if (context5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new Ad2VipTypeScrollItemView2(context5, view2);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.f30074m) {
            Context context6 = this.f30062a;
            if (context6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view3 = LayoutInflater.from(context6).inflate(R.layout.item_view_index_type_image_ad, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view3, "view");
            ViewGroup.LayoutParams layoutParams5 = view3.getLayoutParams();
            if (layoutParams5 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams6 = (StaggeredGridLayoutManager.LayoutParams) layoutParams5;
                layoutParams6.m36549a(true);
                view3.setLayoutParams(layoutParams6);
                Context context7 = this.f30062a;
                if (context7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new Ad3IndexTypeImageView2(context7, view3);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.f30076o) {
            Context context8 = this.f30062a;
            if (context8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view4 = LayoutInflater.from(context8).inflate(R.layout.item_view_vip_type_top_ad, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view4, "view");
            ViewGroup.LayoutParams layoutParams7 = view4.getLayoutParams();
            if (layoutParams7 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams8 = (StaggeredGridLayoutManager.LayoutParams) layoutParams7;
                layoutParams8.m36549a(true);
                view4.setLayoutParams(layoutParams8);
                Context context9 = this.f30062a;
                if (context9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new VipTypeTopAd1View2(context9, view4);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.f30077p) {
            Context context10 = this.f30062a;
            if (context10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view5 = LayoutInflater.from(context10).inflate(R.layout.item_view_vip_type_userinfo, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view5, "view");
            ViewGroup.LayoutParams layoutParams9 = view5.getLayoutParams();
            if (layoutParams9 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams10 = (StaggeredGridLayoutManager.LayoutParams) layoutParams9;
                layoutParams10.m36549a(true);
                view5.setLayoutParams(layoutParams10);
                Context context11 = this.f30062a;
                if (context11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new VipTypeUserInfoView2(context11, view5);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.f30063b) {
            Context context12 = this.f30062a;
            if (context12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view6 = LayoutInflater.from(context12).inflate(R.layout.item_view_recommend_video_1, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view6, "view");
            ViewGroup.LayoutParams layoutParams11 = view6.getLayoutParams();
            if (layoutParams11 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams12 = (StaggeredGridLayoutManager.LayoutParams) layoutParams11;
                layoutParams12.m36549a(true);
                view6.setLayoutParams(layoutParams12);
                Context context13 = this.f30062a;
                if (context13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new IndexTypeVideo1PreviewView2(context13, view6);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.f30064c) {
            Context context14 = this.f30062a;
            if (context14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view7 = LayoutInflater.from(context14).inflate(R.layout.item_view_recommend_video_2, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view7, "view");
            ViewGroup.LayoutParams layoutParams13 = view7.getLayoutParams();
            if (layoutParams13 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams14 = (StaggeredGridLayoutManager.LayoutParams) layoutParams13;
                layoutParams14.m36549a(true);
                view7.setLayoutParams(layoutParams14);
                Context context15 = this.f30062a;
                if (context15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new IndexTypeVideo2RowView2(context15, view7);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.f30065d) {
            Context context16 = this.f30062a;
            if (context16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view8 = LayoutInflater.from(context16).inflate(R.layout.item_view_recommend_video_3, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view8, "view");
            ViewGroup.LayoutParams layoutParams15 = view8.getLayoutParams();
            if (layoutParams15 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams16 = (StaggeredGridLayoutManager.LayoutParams) layoutParams15;
                layoutParams16.m36549a(true);
                view8.setLayoutParams(layoutParams16);
                Context context17 = this.f30062a;
                if (context17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new IndexTypeVideo3SixLongView2(context17, view8, this.f30081t);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.f30067f) {
            Context context18 = this.f30062a;
            if (context18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view9 = LayoutInflater.from(context18).inflate(R.layout.item_view_recommend_video_3, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view9, "view");
            ViewGroup.LayoutParams layoutParams17 = view9.getLayoutParams();
            if (layoutParams17 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams18 = (StaggeredGridLayoutManager.LayoutParams) layoutParams17;
                layoutParams18.m36549a(true);
                view9.setLayoutParams(layoutParams18);
                Context context19 = this.f30062a;
                if (context19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new IndexTypeVideo4OneFourLongView2(context19, view9, this.f30081t);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.f30066e) {
            Context context20 = this.f30062a;
            if (context20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view10 = LayoutInflater.from(context20).inflate(R.layout.item_view_recommend_video_3, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view10, "view");
            ViewGroup.LayoutParams layoutParams19 = view10.getLayoutParams();
            if (layoutParams19 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams20 = (StaggeredGridLayoutManager.LayoutParams) layoutParams19;
                layoutParams20.m36549a(true);
                view10.setLayoutParams(layoutParams20);
                Context context21 = this.f30062a;
                if (context21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new IndexTypeVideo5NineShortView2(context21, view10, this.f30081t);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.f30068g) {
            Context context22 = this.f30062a;
            if (context22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view11 = LayoutInflater.from(context22).inflate(R.layout.item_view_water_fall_header, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view11, "view");
            ViewGroup.LayoutParams layoutParams21 = view11.getLayoutParams();
            if (layoutParams21 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams22 = (StaggeredGridLayoutManager.LayoutParams) layoutParams21;
                layoutParams22.m36549a(true);
                view11.setLayoutParams(layoutParams22);
                Context context23 = this.f30062a;
                if (context23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new IndexTypeWaterFallHeaderView(context23, view11);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == VideoInfo2.SHORT_VIDEO_MODEL) {
            Context context24 = this.f30062a;
            if (context24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view12 = LayoutInflater.from(context24).inflate(R.layout.view_item_short_video, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view12, "view");
            ViewGroup.LayoutParams layoutParams23 = view12.getLayoutParams();
            if (layoutParams23 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams24 = (StaggeredGridLayoutManager.LayoutParams) layoutParams23;
                Context context25 = this.f30062a;
                if (context25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new ShortVideoWaterFallItemView(context25, view12);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == VideoInfo2.LONG_VIDEO_MODEL) {
            Context context26 = this.f30062a;
            if (context26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view13 = LayoutInflater.from(context26).inflate(R.layout.view_item_long_video, parent, false);
            Context context27 = this.f30062a;
            if (context27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            Intrinsics.checkExpressionValueIsNotNull(view13, "view");
            return new LongVideoWaterFallItemView(context27, view13);
        } else if (i == VideoInfo2.AD_MODEL) {
            Context context28 = this.f30062a;
            if (context28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view14 = LayoutInflater.from(context28).inflate(R.layout.view_item_long_ad, parent, false);
            Context context29 = this.f30062a;
            if (context29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            Intrinsics.checkExpressionValueIsNotNull(view14, "view");
            return new LongAdWaterFallItemView(context29, view14);
        } else {
            Context context30 = this.f30062a;
            if (context30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view15 = LayoutInflater.from(context30).inflate(R.layout.view_item_long_ad, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view15, "view");
            return new ErrorWaterFallItemView(view15);
        }
    }

    /* renamed from: a */
    public void onBindViewHolder(@NotNull BaseViewHolderViewHolder<RecommendBinderModel> holder, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        RecommendBinderModel recommendBinderModel = this.f30080s.get(i);
        Intrinsics.checkExpressionValueIsNotNull(recommendBinderModel, "datas[position]");
        RecommendBinderModel recommendBinderModel2 = recommendBinderModel;
        if (holder instanceof Ad1RecommendModelView) {
            holder.mo7858a(recommendBinderModel2);
        } else if (holder instanceof Ad2VipTypeScrollItemView2) {
            holder.mo7858a(recommendBinderModel2);
        } else if (holder instanceof Ad3IndexTypeImageView2) {
            holder.mo7858a(recommendBinderModel2);
        } else if (holder instanceof VipTypeTopAd1View2) {
            holder.mo7858a(recommendBinderModel2);
        } else if (holder instanceof VipTypeUserInfoView2) {
            holder.mo7858a(recommendBinderModel2);
        } else if (holder instanceof IndexTypeVideo1PreviewView2) {
            holder.mo7858a(recommendBinderModel2);
        } else if (holder instanceof IndexTypeVideo2RowView2) {
            holder.mo7858a(recommendBinderModel2);
        } else if (holder instanceof IndexTypeVideo3SixLongView2) {
            holder.mo7858a(recommendBinderModel2);
        } else if (holder instanceof IndexTypeVideo4OneFourLongView2) {
            holder.mo7858a(recommendBinderModel2);
        } else if (holder instanceof IndexTypeVideo5NineShortView2) {
            holder.mo7858a(recommendBinderModel2);
        } else if (holder instanceof IndexTypeWaterFallHeaderView) {
            holder.mo7858a(recommendBinderModel2);
        } else if (holder instanceof ShortVideoWaterFallItemView) {
            ((ShortVideoWaterFallItemView) holder).m7859a(recommendBinderModel2, i, this.f30080s);
        } else if (holder instanceof LongVideoWaterFallItemView) {
            holder.mo7858a(recommendBinderModel2);
        } else if (holder instanceof LongAdWaterFallItemView) {
            holder.mo7858a(recommendBinderModel2);
        } else if (holder instanceof ErrorWaterFallItemView) {
            holder.mo7858a(recommendBinderModel2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int i2 = this.f30078q;
        RecommendBinderModel recommendBinderModel = this.f30080s.get(i);
        Intrinsics.checkExpressionValueIsNotNull(recommendBinderModel, "datas[position]");
        RecommendBinderModel recommendBinderModel2 = recommendBinderModel;
        if (recommendBinderModel2.getRecommendModel() != null) {
            RecommendModel recommendModel = recommendBinderModel2.getRecommendModel();
            Intrinsics.checkExpressionValueIsNotNull(recommendModel, "t.recommendModel");
            String module = recommendModel.getModule();
            if (module == null) {
                return i2;
            }
            int hashCode = module.hashCode();
            if (hashCode == -160931185) {
                return module.equals(RecommendModel.MODULE_USER_INFO) ? this.f30077p : i2;
            }
            switch (hashCode) {
                case 2988821:
                    if (!module.equals(RecommendModel.MODULE_AD1_BANNER)) {
                        return i2;
                    }
                    if (this.f30081t) {
                        return this.f30072k;
                    }
                    return this.f30075n;
                case 2988822:
                    return module.equals(RecommendModel.MODULE_AD2_SCROLL) ? this.f30073l : i2;
                case 2988823:
                    return module.equals(RecommendModel.MODULE_AD3_IMAGE) ? this.f30074m : i2;
                case 2988824:
                    return module.equals(RecommendModel.MODULE_AD4_BANNER) ? this.f30076o : i2;
                default:
                    switch (hashCode) {
                        case 452783469:
                            return module.equals(RecommendModel.MODULE_VIDEO_1_LONG_V_SCROLL) ? this.f30063b : i2;
                        case 452783470:
                            return module.equals(RecommendModel.MODULE_VIDEO_2_SHORT_V_SCROLL) ? this.f30064c : i2;
                        case 452783471:
                            return module.equals(RecommendModel.MODULE_VIDEO_3_V_DOUBLE) ? this.f30065d : i2;
                        case 452783472:
                            return module.equals(RecommendModel.MODULE_VIDEO_4_V_FIVE) ? this.f30067f : i2;
                        case 452783473:
                            return module.equals(RecommendModel.MODULE_VIDEO_5_V_THIRD) ? this.f30066e : i2;
                        case 452783474:
                            return module.equals(RecommendModel.MODULE_VIDEO_6_WATER_FALL) ? this.f30068g : i2;
                        default:
                            return i2;
                    }
            }
        } else if (recommendBinderModel2.getVideoInfo2() == null) {
            return i2;
        } else {
            VideoInfo2 videoInfo2 = recommendBinderModel2.getVideoInfo2();
            Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "t.videoInfo2");
            if (videoInfo2.getType() == VideoInfo2.SEARCH_MODEL) {
                return VideoInfo2.SEARCH_MODEL;
            }
            VideoInfo2 videoInfo22 = recommendBinderModel2.getVideoInfo2();
            Intrinsics.checkExpressionValueIsNotNull(videoInfo22, "t.videoInfo2");
            if (videoInfo22.getType() == VideoInfo2.AD_MODEL) {
                return VideoInfo2.AD_MODEL;
            }
            VideoInfo2 videoInfo23 = recommendBinderModel2.getVideoInfo2();
            Intrinsics.checkExpressionValueIsNotNull(videoInfo23, "t.videoInfo2");
            return videoInfo23.getIs_long();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f30080s.size();
    }

    /* renamed from: a */
    public void onViewDetachedFromWindow(@NotNull BaseViewHolderViewHolder<RecommendBinderModel> holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        AbstractC5565a aVar = this.f30079r;
        if (aVar != null) {
            aVar.mo10132a(holder);
        }
    }

    /* renamed from: b */
    public void onViewAttachedToWindow(@NotNull BaseViewHolderViewHolder<RecommendBinderModel> holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewAttachedToWindow(holder);
        AbstractC5565a aVar = this.f30079r;
        if (aVar != null) {
            aVar.mo10131b(holder);
        }
    }

    /* renamed from: a */
    public final void m10160a(@Nullable AbstractC5565a aVar) {
        this.f30079r = aVar;
    }

    @Nullable
    /* renamed from: r */
    public final AbstractC5565a m10135r() {
        return this.f30079r;
    }

    @JvmName(name = "setOnViewDetachedFromWindow1")
    /* renamed from: b */
    public final void m10153b(@NotNull AbstractC5565a onViewDetachedFromWindow) {
        Intrinsics.checkParameterIsNotNull(onViewDetachedFromWindow, "onViewDetachedFromWindow");
        this.f30079r = onViewDetachedFromWindow;
    }
}
