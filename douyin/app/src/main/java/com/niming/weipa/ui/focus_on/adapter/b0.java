package com.niming.weipa.ui.focus_on.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.widget.b;
import com.niming.weipa.ui.focus_on.widget.c;
import com.niming.weipa.ui.focus_on.widget.d;
import com.niming.weipa.ui.focus_on.widget.j;
import com.niming.weipa.ui.focus_on.widget.k;
import com.niming.weipa.ui.focus_on.widget.l;
import com.niming.weipa.ui.focus_on.widget.m;
import com.niming.weipa.ui.focus_on.widget.n;
import com.niming.weipa.ui.focus_on.widget.o;
import com.niming.weipa.ui.focus_on.widget.r;
import com.niming.weipa.ui.focus_on.widget.s;
import com.niming.weipa.ui.profile.widget.f;
import com.niming.weipa.ui.profile.widget.g;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RecommendedAdapter2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001NB%\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0014\u0010?\u001a\u00020@2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030AJ\b\u0010B\u001a\u00020\u000bH\u0016J\u0010\u0010C\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u000bH\u0016J\u001e\u0010E\u001a\u00020@2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010D\u001a\u00020\u000bH\u0016J\u001e\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020\u000bH\u0016J\u0016\u0010K\u001a\u00020@2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0016\u00109\u001a\u00020@2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u001e\u0010L\u001a\u00020@2\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006J\u0015\u0010=\u001a\u00020@2\u0006\u00109\u001a\u00020:H\u0007¢\u0006\u0002\bMR\u0014\u0010\n\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u0014\u0010\u0018\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u0014\u0010\u001a\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\rR\u0014\u0010\u001c\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\rR\u0014\u0010\u001e\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\rR\u0014\u0010 \u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\rR\u0014\u0010\"\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\rR\u0014\u0010$\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\rR\u0014\u0010&\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\rR\u0014\u0010(\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\rR\u0014\u0010*\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\rR\u001a\u0010,\u001a\u00020-X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u00106\"\u0004\b7\u00108R\u001c\u00109\u001a\u0004\u0018\u00010:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006O"}, d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter2;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "datas", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "isVipTab", "", "(Ljava/util/ArrayList;Z)V", "TYPE_BIG_ONE_FOUR_VIDEO4", "", "getTYPE_BIG_ONE_FOUR_VIDEO4", "()I", "TYPE_IMAGE_AD", "getTYPE_IMAGE_AD", "TYPE_MODEL_AD1_BANNER", "getTYPE_MODEL_AD1_BANNER", "TYPE_MODEL_AD2_SCROLL", "getTYPE_MODEL_AD2_SCROLL", "TYPE_MODEL_AD3_IMAGE", "getTYPE_MODEL_AD3_IMAGE", "TYPE_MODEL_AD4_IMAGE", "getTYPE_MODEL_AD4_IMAGE", "TYPE_MODEL_NULL", "getTYPE_MODEL_NULL", "TYPE_MODEL_USER_INFO", "getTYPE_MODEL_USER_INFO", "TYPE_NINE_SHORT_VIDEO5", "getTYPE_NINE_SHORT_VIDEO5", "TYPE_PREVIEW_VIDEO1", "getTYPE_PREVIEW_VIDEO1", "TYPE_RECOMMEND_VIDEO", "getTYPE_RECOMMEND_VIDEO", "TYPE_ROW_VIDEO2", "getTYPE_ROW_VIDEO2", "TYPE_SIX_LONG_VIDEO3", "getTYPE_SIX_LONG_VIDEO3", "TYPE_VIP_MODEL_AD1", "getTYPE_VIP_MODEL_AD1", "TYPE_WATER_FALL_HEADER", "getTYPE_WATER_FALL_HEADER", "TYPE_WATER_FALL_VIDEO6", "getTYPE_WATER_FALL_VIDEO6", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "getDatas", "()Ljava/util/ArrayList;", "setDatas", "(Ljava/util/ArrayList;)V", "()Z", "setVipTab", "(Z)V", "onViewDetachedFromWindow", "Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter2$OnViewStateFromWindow;", "getOnViewDetachedFromWindow", "()Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter2$OnViewStateFromWindow;", "setOnViewDetachedFromWindow", "(Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter2$OnViewStateFromWindow;)V", "addAll", "", "", "getItemCount", "getItemViewType", "position", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onViewAttachedToWindow", "replaceAll", "setOnViewDetachedFromWindow1", "OnViewStateFromWindow", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class b0 extends RecyclerView.Adapter<d<RecommendBinderModel>> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public Context f8608a;

    /* renamed from: b  reason: collision with root package name */
    private final int f8609b = 10;

    /* renamed from: c  reason: collision with root package name */
    private final int f8610c = 11;

    /* renamed from: d  reason: collision with root package name */
    private final int f8611d = 12;
    private final int e = 13;
    private final int f = 14;
    private final int g = 15;
    private final int h = 25;
    private final int i = 16;
    private final int j = 17;
    private final int k = 18;
    private final int l = 19;
    private final int m = 20;
    private final int n = 21;
    private final int o = 23;
    private final int p = 24;
    private final int q = 100;
    @Nullable
    private a r;
    @NotNull
    private ArrayList<RecommendBinderModel> s;
    private boolean t;

    /* compiled from: RecommendedAdapter2.kt */
    /* loaded from: classes2.dex */
    public interface a {
        void a(@NotNull d<RecommendBinderModel> dVar);

        void b(@NotNull d<RecommendBinderModel> dVar);
    }

    public b0(@NotNull ArrayList<RecommendBinderModel> datas, boolean z) {
        Intrinsics.checkParameterIsNotNull(datas, "datas");
        this.s = datas;
        this.t = z;
    }

    public final void a(boolean z) {
        this.t = z;
    }

    public final void addAll(@NotNull List<? extends RecommendBinderModel> datas) {
        Intrinsics.checkParameterIsNotNull(datas, "datas");
        this.s.addAll(datas);
        notifyItemRangeInserted(this.s.size(), datas.size());
    }

    public final void b(@NotNull ArrayList<RecommendBinderModel> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.s = arrayList;
    }

    @NotNull
    public final ArrayList<RecommendBinderModel> d() {
        return this.s;
    }

    @Nullable
    public final a e() {
        return this.r;
    }

    public final int f() {
        return this.f;
    }

    public final int g() {
        return this.i;
    }

    @NotNull
    public final Context getContext() {
        Context context = this.f8608a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.s.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int i2;
        int i3 = this.q;
        RecommendBinderModel recommendBinderModel = this.s.get(i);
        Intrinsics.checkExpressionValueIsNotNull(recommendBinderModel, "datas[position]");
        RecommendBinderModel recommendBinderModel2 = recommendBinderModel;
        if (recommendBinderModel2.getRecommendModel() != null) {
            RecommendModel recommendModel = recommendBinderModel2.getRecommendModel();
            Intrinsics.checkExpressionValueIsNotNull(recommendModel, "t.recommendModel");
            String module = recommendModel.getModule();
            if (module == null) {
                return i3;
            }
            int hashCode = module.hashCode();
            if (hashCode == -160931185) {
                return module.equals(RecommendModel.MODULE_USER_INFO) ? this.p : i3;
            }
            switch (hashCode) {
                case 2988821:
                    if (!module.equals(RecommendModel.MODULE_AD1_BANNER)) {
                        return i3;
                    }
                    if (this.t) {
                        i2 = this.k;
                    } else {
                        i2 = this.n;
                    }
                    return i2;
                case 2988822:
                    return module.equals(RecommendModel.MODULE_AD2_SCROLL) ? this.l : i3;
                case 2988823:
                    return module.equals(RecommendModel.MODULE_AD3_IMAGE) ? this.m : i3;
                case 2988824:
                    return module.equals(RecommendModel.MODULE_AD4_BANNER) ? this.o : i3;
                default:
                    switch (hashCode) {
                        case 452783469:
                            return module.equals(RecommendModel.MODULE_VIDEO_1_LONG_V_SCROLL) ? this.f8609b : i3;
                        case 452783470:
                            return module.equals(RecommendModel.MODULE_VIDEO_2_SHORT_V_SCROLL) ? this.f8610c : i3;
                        case 452783471:
                            return module.equals(RecommendModel.MODULE_VIDEO_3_V_DOUBLE) ? this.f8611d : i3;
                        case 452783472:
                            return module.equals(RecommendModel.MODULE_VIDEO_4_V_FIVE) ? this.f : i3;
                        case 452783473:
                            return module.equals(RecommendModel.MODULE_VIDEO_5_V_THIRD) ? this.e : i3;
                        case 452783474:
                            return module.equals(RecommendModel.MODULE_VIDEO_6_WATER_FALL) ? this.g : i3;
                        default:
                            return i3;
                    }
            }
        } else if (recommendBinderModel2.getVideoInfo2() == null) {
            return i3;
        } else {
            VideoInfo2 videoInfo2 = recommendBinderModel2.getVideoInfo2();
            Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "t.videoInfo2");
            int type = videoInfo2.getType();
            int i4 = VideoInfo2.SEARCH_MODEL;
            if (type == i4) {
                return i4;
            }
            VideoInfo2 videoInfo22 = recommendBinderModel2.getVideoInfo2();
            Intrinsics.checkExpressionValueIsNotNull(videoInfo22, "t.videoInfo2");
            int type2 = videoInfo22.getType();
            int i5 = VideoInfo2.AD_MODEL;
            if (type2 == i5) {
                return i5;
            }
            VideoInfo2 videoInfo23 = recommendBinderModel2.getVideoInfo2();
            Intrinsics.checkExpressionValueIsNotNull(videoInfo23, "t.videoInfo2");
            return videoInfo23.getIs_long();
        }
    }

    public final int h() {
        return this.n;
    }

    public final int i() {
        return this.l;
    }

    public final int j() {
        return this.m;
    }

    public final int k() {
        return this.o;
    }

    public final int l() {
        return this.q;
    }

    public final int m() {
        return this.p;
    }

    public final int n() {
        return this.e;
    }

    public final int o() {
        return this.f8609b;
    }

    public final int p() {
        return this.j;
    }

    public final int q() {
        return this.f8610c;
    }

    public final int r() {
        return this.f8611d;
    }

    public final int s() {
        return this.k;
    }

    public final int t() {
        return this.h;
    }

    public final int u() {
        return this.g;
    }

    public final boolean v() {
        return this.t;
    }

    public final void a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f8608a = context;
    }

    /* renamed from: b */
    public void onViewDetachedFromWindow(@NotNull d<RecommendBinderModel> holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        a aVar = this.r;
        if (aVar != null) {
            aVar.a(holder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public d<RecommendBinderModel> onCreateViewHolder(@NotNull ViewGroup parent, int i) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "parent.context");
        this.f8608a = context;
        if (i == this.n) {
            Context context2 = this.f8608a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view = LayoutInflater.from(context2).inflate(R.layout.item_view_recommend_ad, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view, "view");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
                layoutParams2.a(true);
                view.setLayoutParams(layoutParams2);
                Context context3 = this.f8608a;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new com.niming.weipa.ui.focus_on.widget.a(context3, view);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.l) {
            Context context4 = this.f8608a;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view2 = LayoutInflater.from(context4).inflate(R.layout.item_view_vip_type_ad_scroll, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view2, "view");
            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
            if (layoutParams3 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams4 = (StaggeredGridLayoutManager.LayoutParams) layoutParams3;
                layoutParams4.a(true);
                view2.setLayoutParams(layoutParams4);
                Context context5 = this.f8608a;
                if (context5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new b(context5, view2);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.m) {
            Context context6 = this.f8608a;
            if (context6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view3 = LayoutInflater.from(context6).inflate(R.layout.item_view_index_type_image_ad, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view3, "view");
            ViewGroup.LayoutParams layoutParams5 = view3.getLayoutParams();
            if (layoutParams5 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams6 = (StaggeredGridLayoutManager.LayoutParams) layoutParams5;
                layoutParams6.a(true);
                view3.setLayoutParams(layoutParams6);
                Context context7 = this.f8608a;
                if (context7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new c(context7, view3);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.o) {
            Context context8 = this.f8608a;
            if (context8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view4 = LayoutInflater.from(context8).inflate(R.layout.item_view_vip_type_top_ad, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view4, "view");
            ViewGroup.LayoutParams layoutParams7 = view4.getLayoutParams();
            if (layoutParams7 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams8 = (StaggeredGridLayoutManager.LayoutParams) layoutParams7;
                layoutParams8.a(true);
                view4.setLayoutParams(layoutParams8);
                Context context9 = this.f8608a;
                if (context9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new r(context9, view4);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.p) {
            Context context10 = this.f8608a;
            if (context10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view5 = LayoutInflater.from(context10).inflate(R.layout.item_view_vip_type_userinfo, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view5, "view");
            ViewGroup.LayoutParams layoutParams9 = view5.getLayoutParams();
            if (layoutParams9 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams10 = (StaggeredGridLayoutManager.LayoutParams) layoutParams9;
                layoutParams10.a(true);
                view5.setLayoutParams(layoutParams10);
                Context context11 = this.f8608a;
                if (context11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new s(context11, view5);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.f8609b) {
            Context context12 = this.f8608a;
            if (context12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view6 = LayoutInflater.from(context12).inflate(R.layout.item_view_recommend_video_1, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view6, "view");
            ViewGroup.LayoutParams layoutParams11 = view6.getLayoutParams();
            if (layoutParams11 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams12 = (StaggeredGridLayoutManager.LayoutParams) layoutParams11;
                layoutParams12.a(true);
                view6.setLayoutParams(layoutParams12);
                Context context13 = this.f8608a;
                if (context13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new j(context13, view6);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.f8610c) {
            Context context14 = this.f8608a;
            if (context14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view7 = LayoutInflater.from(context14).inflate(R.layout.item_view_recommend_video_2, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view7, "view");
            ViewGroup.LayoutParams layoutParams13 = view7.getLayoutParams();
            if (layoutParams13 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams14 = (StaggeredGridLayoutManager.LayoutParams) layoutParams13;
                layoutParams14.a(true);
                view7.setLayoutParams(layoutParams14);
                Context context15 = this.f8608a;
                if (context15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new k(context15, view7);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.f8611d) {
            Context context16 = this.f8608a;
            if (context16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view8 = LayoutInflater.from(context16).inflate(R.layout.item_view_recommend_video_3, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view8, "view");
            ViewGroup.LayoutParams layoutParams15 = view8.getLayoutParams();
            if (layoutParams15 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams16 = (StaggeredGridLayoutManager.LayoutParams) layoutParams15;
                layoutParams16.a(true);
                view8.setLayoutParams(layoutParams16);
                Context context17 = this.f8608a;
                if (context17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new l(context17, view8, this.t);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.f) {
            Context context18 = this.f8608a;
            if (context18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view9 = LayoutInflater.from(context18).inflate(R.layout.item_view_recommend_video_3, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view9, "view");
            ViewGroup.LayoutParams layoutParams17 = view9.getLayoutParams();
            if (layoutParams17 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams18 = (StaggeredGridLayoutManager.LayoutParams) layoutParams17;
                layoutParams18.a(true);
                view9.setLayoutParams(layoutParams18);
                Context context19 = this.f8608a;
                if (context19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new m(context19, view9, this.t);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.e) {
            Context context20 = this.f8608a;
            if (context20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view10 = LayoutInflater.from(context20).inflate(R.layout.item_view_recommend_video_3, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view10, "view");
            ViewGroup.LayoutParams layoutParams19 = view10.getLayoutParams();
            if (layoutParams19 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams20 = (StaggeredGridLayoutManager.LayoutParams) layoutParams19;
                layoutParams20.a(true);
                view10.setLayoutParams(layoutParams20);
                Context context21 = this.f8608a;
                if (context21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new n(context21, view10, this.t);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == this.g) {
            Context context22 = this.f8608a;
            if (context22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view11 = LayoutInflater.from(context22).inflate(R.layout.item_view_water_fall_header, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view11, "view");
            ViewGroup.LayoutParams layoutParams21 = view11.getLayoutParams();
            if (layoutParams21 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams22 = (StaggeredGridLayoutManager.LayoutParams) layoutParams21;
                layoutParams22.a(true);
                view11.setLayoutParams(layoutParams22);
                Context context23 = this.f8608a;
                if (context23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new o(context23, view11);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == VideoInfo2.SHORT_VIDEO_MODEL) {
            Context context24 = this.f8608a;
            if (context24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view12 = LayoutInflater.from(context24).inflate(R.layout.view_item_short_video, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view12, "view");
            ViewGroup.LayoutParams layoutParams23 = view12.getLayoutParams();
            if (layoutParams23 != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams24 = (StaggeredGridLayoutManager.LayoutParams) layoutParams23;
                Context context25 = this.f8608a;
                if (context25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                return new com.niming.weipa.ui.profile.widget.j(context25, view12);
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        } else if (i == VideoInfo2.LONG_VIDEO_MODEL) {
            Context context26 = this.f8608a;
            if (context26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view13 = LayoutInflater.from(context26).inflate(R.layout.view_item_long_video, parent, false);
            Context context27 = this.f8608a;
            if (context27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            Intrinsics.checkExpressionValueIsNotNull(view13, "view");
            return new g(context27, view13);
        } else if (i == VideoInfo2.AD_MODEL) {
            Context context28 = this.f8608a;
            if (context28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view14 = LayoutInflater.from(context28).inflate(R.layout.view_item_long_ad, parent, false);
            Context context29 = this.f8608a;
            if (context29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            Intrinsics.checkExpressionValueIsNotNull(view14, "view");
            return new f(context29, view14);
        } else {
            Context context30 = this.f8608a;
            if (context30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            View view15 = LayoutInflater.from(context30).inflate(R.layout.view_item_long_ad, parent, false);
            Intrinsics.checkExpressionValueIsNotNull(view15, "view");
            return new com.niming.weipa.ui.profile.widget.d(view15);
        }
    }

    public final void a(@NotNull ArrayList<RecommendBinderModel> datas) {
        Intrinsics.checkParameterIsNotNull(datas, "datas");
        this.s.clear();
        this.s.addAll(datas);
        notifyDataSetChanged();
    }

    @JvmName(name = "setOnViewDetachedFromWindow1")
    public final void b(@NotNull a onViewDetachedFromWindow) {
        Intrinsics.checkParameterIsNotNull(onViewDetachedFromWindow, "onViewDetachedFromWindow");
        this.r = onViewDetachedFromWindow;
    }

    /* renamed from: a */
    public void onBindViewHolder(@NotNull d<RecommendBinderModel> holder, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        RecommendBinderModel recommendBinderModel = this.s.get(i);
        Intrinsics.checkExpressionValueIsNotNull(recommendBinderModel, "datas[position]");
        RecommendBinderModel recommendBinderModel2 = recommendBinderModel;
        if (holder instanceof com.niming.weipa.ui.focus_on.widget.a) {
            holder.a(recommendBinderModel2);
        } else if (holder instanceof b) {
            holder.a(recommendBinderModel2);
        } else if (holder instanceof c) {
            holder.a(recommendBinderModel2);
        } else if (holder instanceof r) {
            holder.a(recommendBinderModel2);
        } else if (holder instanceof s) {
            holder.a(recommendBinderModel2);
        } else if (holder instanceof j) {
            holder.a(recommendBinderModel2);
        } else if (holder instanceof k) {
            holder.a(recommendBinderModel2);
        } else if (holder instanceof l) {
            holder.a(recommendBinderModel2);
        } else if (holder instanceof m) {
            holder.a(recommendBinderModel2);
        } else if (holder instanceof n) {
            holder.a(recommendBinderModel2);
        } else if (holder instanceof o) {
            holder.a(recommendBinderModel2);
        } else if (holder instanceof com.niming.weipa.ui.profile.widget.j) {
            ((com.niming.weipa.ui.profile.widget.j) holder).a(recommendBinderModel2, i, this.s);
        } else if (holder instanceof g) {
            holder.a(recommendBinderModel2);
        } else if (holder instanceof f) {
            holder.a(recommendBinderModel2);
        } else if (holder instanceof com.niming.weipa.ui.profile.widget.d) {
            holder.a(recommendBinderModel2);
        }
    }

    /* renamed from: a */
    public void onViewAttachedToWindow(@NotNull d<RecommendBinderModel> holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewAttachedToWindow(holder);
        a aVar = this.r;
        if (aVar != null) {
            aVar.b(holder);
        }
    }

    public final void a(@Nullable a aVar) {
        this.r = aVar;
    }
}
