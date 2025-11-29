package com.niming.weipa.ui.focus_on.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.c;
import com.niming.baseadapter.j;
import com.niming.weipa.R;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.widget.Ad2VipTypeScrollItemView;
import com.niming.weipa.ui.focus_on.widget.Ad3IndexTypeImageView;
import com.niming.weipa.ui.focus_on.widget.IndexTypeVideo1PreviewView;
import com.niming.weipa.ui.focus_on.widget.IndexTypeVideo2RowView;
import com.niming.weipa.ui.focus_on.widget.IndexTypeVideo3SixLongView;
import com.niming.weipa.ui.focus_on.widget.IndexTypeVideo4OneFourLongView;
import com.niming.weipa.ui.focus_on.widget.IndexTypeVideo5NineShortView;
import com.niming.weipa.ui.focus_on.widget.IndexTypeVideo6WaterFallView2;
import com.niming.weipa.ui.focus_on.widget.RecommendDataNullView;
import com.niming.weipa.ui.focus_on.widget.VipTypeTopAd1View;
import com.niming.weipa.ui.focus_on.widget.VipTypeUserInfoView;
import com.niming.weipa.ui.profile.widget.LongAdItemView;
import com.niming.weipa.ui.profile.widget.LongVideoItemView;
import com.niming.weipa.ui.profile.widget.SearchModelItemView;
import com.niming.weipa.ui.profile.widget.ShortVideoItemView;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RecommendedAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001BB\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\"\u00101\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u00103\u001a\u00020\t2\b\u00104\u001a\u0004\u0018\u000105H\u0014J\u000e\u00106\u001a\b\u0012\u0004\u0012\u00020\u000207H\u0014J\"\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u0001022\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\u0002H\u0014J\u0010\u0010=\u001a\u0002092\u0006\u0010>\u001a\u00020?H\u0016J\u0010\u0010+\u001a\u0002092\u0006\u0010>\u001a\u00020?H\u0016J\u0010\u0010@\u001a\u0002092\u0006\u0010>\u001a\u00020?H\u0016J\u0015\u0010/\u001a\u0002092\u0006\u0010+\u001a\u00020,H\u0007¢\u0006\u0002\bAR\u0014\u0010\b\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000bR\u0014\u0010\u001a\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000bR\u0014\u0010\u001c\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000bR\u0014\u0010\u001e\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000bR\u0014\u0010 \u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u000bR\u0014\u0010\"\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u000bR\u0014\u0010$\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u000bR\u0014\u0010&\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010(\"\u0004\b)\u0010*R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u0006C"}, d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "isVipTab", "", "(Landroid/content/Context;Z)V", "TYPE_BIG_ONE_FOUR_VIDEO4", "", "getTYPE_BIG_ONE_FOUR_VIDEO4", "()I", "TYPE_IMAGE_AD", "getTYPE_IMAGE_AD", "TYPE_MODEL_AD1_BANNER", "getTYPE_MODEL_AD1_BANNER", "TYPE_MODEL_AD2_SCROLL", "getTYPE_MODEL_AD2_SCROLL", "TYPE_MODEL_AD3_IMAGE", "getTYPE_MODEL_AD3_IMAGE", "TYPE_MODEL_AD4_IMAGE", "getTYPE_MODEL_AD4_IMAGE", "TYPE_MODEL_NULL", "getTYPE_MODEL_NULL", "TYPE_MODEL_USER_INFO", "getTYPE_MODEL_USER_INFO", "TYPE_NINE_SHORT_VIDEO5", "getTYPE_NINE_SHORT_VIDEO5", "TYPE_PREVIEW_VIDEO1", "getTYPE_PREVIEW_VIDEO1", "TYPE_RECOMMEND_VIDEO", "getTYPE_RECOMMEND_VIDEO", "TYPE_ROW_VIDEO2", "getTYPE_ROW_VIDEO2", "TYPE_SIX_LONG_VIDEO3", "getTYPE_SIX_LONG_VIDEO3", "TYPE_VIP_MODEL_AD1", "getTYPE_VIP_MODEL_AD1", "TYPE_WATER_FALL_VIDEO6", "getTYPE_WATER_FALL_VIDEO6", "()Z", "setVipTab", "(Z)V", "onViewDetachedFromWindow", "Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter$OnViewStateFromWindow;", "getOnViewDetachedFromWindow", "()Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter$OnViewStateFromWindow;", "setOnViewDetachedFromWindow", "(Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter$OnViewStateFromWindow;)V", "createItemView", "Landroid/view/View;", "viewType", "parent", "Landroid/view/ViewGroup;", "offerMultiItemViewType", "Lcom/niming/baseadapter/IMulItemViewType;", "onBindView", "", "itemView", "position", "itemData", "onViewAttachedToWindow", "holder", "Lcom/niming/baseadapter/BaseViewHolder;", "onViewRecycled", "setOnViewDetachedFromWindow1", "OnViewStateFromWindow", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class a0 extends com.niming.baseadapter.a<RecommendModel> {
    @Nullable
    private a D0;
    private boolean E0;
    private final int o0 = 1;
    private final int p0 = 2;
    private final int q0 = 3;
    private final int r0 = 4;
    private final int s0 = 5;
    private final int t0 = 12;
    private final int u0 = 6;
    private final int v0 = 7;
    private final int w0 = 8;
    private final int x0 = 9;
    private final int y0 = 10;
    private final int z0 = 11;
    private final int A0 = 13;
    private final int B0 = 14;
    private final int C0 = 100;

    /* compiled from: RecommendedAdapter.kt */
    /* loaded from: classes2.dex */
    public interface a {
        void a(@NotNull c cVar);

        void b(@NotNull c cVar);
    }

    /* compiled from: RecommendedAdapter.kt */
    /* loaded from: classes2.dex */
    public static final class b implements j<RecommendModel> {
        b() {
        }

        /* renamed from: a */
        public int getItemViewType(int i, @NotNull RecommendModel t) {
            Intrinsics.checkParameterIsNotNull(t, "t");
            int k = a0.this.k();
            String module = t.getModule();
            if (module == null) {
                return k;
            }
            int hashCode = module.hashCode();
            if (hashCode == -160931185) {
                return module.equals(RecommendModel.MODULE_USER_INFO) ? a0.this.l() : k;
            }
            switch (hashCode) {
                case 2988821:
                    if (!module.equals(RecommendModel.MODULE_AD1_BANNER)) {
                        return k;
                    }
                    if (a0.this.t()) {
                        return a0.this.r();
                    }
                    return a0.this.g();
                case 2988822:
                    return module.equals(RecommendModel.MODULE_AD2_SCROLL) ? a0.this.h() : k;
                case 2988823:
                    return module.equals(RecommendModel.MODULE_AD3_IMAGE) ? a0.this.i() : k;
                case 2988824:
                    return module.equals(RecommendModel.MODULE_AD4_BANNER) ? a0.this.j() : k;
                default:
                    switch (hashCode) {
                        case 452783469:
                            return module.equals(RecommendModel.MODULE_VIDEO_1_LONG_V_SCROLL) ? a0.this.n() : k;
                        case 452783470:
                            return module.equals(RecommendModel.MODULE_VIDEO_2_SHORT_V_SCROLL) ? a0.this.p() : k;
                        case 452783471:
                            return module.equals(RecommendModel.MODULE_VIDEO_3_V_DOUBLE) ? a0.this.q() : k;
                        case 452783472:
                            return module.equals(RecommendModel.MODULE_VIDEO_4_V_FIVE) ? a0.this.e() : k;
                        case 452783473:
                            return module.equals(RecommendModel.MODULE_VIDEO_5_V_THIRD) ? a0.this.m() : k;
                        case 452783474:
                            return module.equals(RecommendModel.MODULE_VIDEO_6_WATER_FALL) ? a0.this.s() : k;
                        default:
                            return k;
                    }
            }
        }

        @Override // com.niming.baseadapter.j
        @Nullable
        public View getItemView(int i) {
            LogUtils.b("RecommendedAdapter", "getItemView");
            return null;
        }

        @Override // com.niming.baseadapter.j
        public int getViewTypeCount() {
            LogUtils.b("RecommendedAdapter", "getViewTypeCount");
            return 11;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(@NotNull Context context, boolean z) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.E0 = z;
    }

    public final void a(boolean z) {
        this.E0 = z;
    }

    /* renamed from: b */
    public void onViewRecycled(@NotNull c holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewRecycled(holder);
        if (!com.niming.weipa.c.a.a((Activity) getContext())) {
            View view = holder.itemView;
            if (view instanceof Ad2VipTypeScrollItemView) {
                if (view != null) {
                    RecyclerView recyclerView = (RecyclerView) ((Ad2VipTypeScrollItemView) view).a(R.id.recyclerView);
                    Intrinsics.checkExpressionValueIsNotNull(recyclerView, "view.recyclerView");
                    recyclerView.getRecycledViewPool().b();
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.Ad2VipTypeScrollItemView");
            } else if (view instanceof Ad3IndexTypeImageView) {
                if (view != null) {
                    com.niming.framework.image.a.c(getContext()).a((View) ((ImageView) ((Ad3IndexTypeImageView) view).a(R.id.iv_ad)));
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.Ad3IndexTypeImageView");
            } else if (view instanceof VipTypeTopAd1View) {
                if (view != null) {
                    VipTypeTopAd1View vipTypeTopAd1View = (VipTypeTopAd1View) view;
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.VipTypeTopAd1View");
            } else if (view instanceof IndexTypeVideo1PreviewView) {
                LogUtils.b("onViewRecycled", "RecommendModelVideo1View");
                View view2 = holder.itemView;
                if (view2 != null) {
                    RecyclerView recyclerView2 = (RecyclerView) ((IndexTypeVideo1PreviewView) view2).a(R.id.recyclerView);
                    Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recommendModelVideo1View.recyclerView");
                    recyclerView2.getRecycledViewPool().b();
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.IndexTypeVideo1PreviewView");
            } else if (view instanceof IndexTypeVideo2RowView) {
                LogUtils.b("onViewRecycled", "RecommendModelVideo2View");
                View view3 = holder.itemView;
                if (view3 != null) {
                    RecyclerView recyclerView3 = (RecyclerView) ((IndexTypeVideo2RowView) view3).a(R.id.recyclerView);
                    Intrinsics.checkExpressionValueIsNotNull(recyclerView3, "recommendModelVideo2View.recyclerView");
                    recyclerView3.getRecycledViewPool().b();
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.IndexTypeVideo2RowView");
            } else if (view instanceof IndexTypeVideo3SixLongView) {
                LogUtils.b("onViewRecycled", "RecommendModelVideo3View");
                View view4 = holder.itemView;
                if (view4 != null) {
                    RecyclerView recyclerView4 = (RecyclerView) ((IndexTypeVideo3SixLongView) view4).a(R.id.recyclerView);
                    Intrinsics.checkExpressionValueIsNotNull(recyclerView4, "recommendModelVideo3View.recyclerView");
                    recyclerView4.getRecycledViewPool().b();
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.IndexTypeVideo3SixLongView");
            } else if (view instanceof IndexTypeVideo4OneFourLongView) {
                if (view != null) {
                    IndexTypeVideo4OneFourLongView indexTypeVideo4OneFourLongView = (IndexTypeVideo4OneFourLongView) view;
                    RecyclerView recyclerView5 = (RecyclerView) indexTypeVideo4OneFourLongView.a(R.id.recyclerView);
                    Intrinsics.checkExpressionValueIsNotNull(recyclerView5, "view.recyclerView");
                    recyclerView5.getRecycledViewPool().b();
                    com.niming.framework.image.a.c(getContext()).a((View) indexTypeVideo4OneFourLongView.getIvCover());
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.IndexTypeVideo4OneFourLongView");
            } else if (!(view instanceof IndexTypeVideo5NineShortView)) {
                boolean z = view instanceof IndexTypeVideo6WaterFallView2;
            } else if (view != null) {
                RecyclerView recyclerView6 = (RecyclerView) ((IndexTypeVideo5NineShortView) view).a(R.id.recyclerView);
                Intrinsics.checkExpressionValueIsNotNull(recyclerView6, "view.recyclerView");
                recyclerView6.getRecycledViewPool().b();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.IndexTypeVideo5NineShortView");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (i == this.x0) {
            return new Ad2VipTypeScrollItemView(context);
        }
        if (i == this.y0) {
            return new Ad3IndexTypeImageView(context);
        }
        if (i == this.A0) {
            return new VipTypeTopAd1View(context);
        }
        if (i == this.B0) {
            return new VipTypeUserInfoView(context);
        }
        if (i == this.o0) {
            return new IndexTypeVideo1PreviewView(context);
        }
        if (i == this.p0) {
            return new IndexTypeVideo2RowView(context);
        }
        if (i == this.q0) {
            return new IndexTypeVideo3SixLongView(context, this.E0);
        }
        if (i == this.s0) {
            return new IndexTypeVideo4OneFourLongView(context, this.E0);
        }
        if (i == this.r0) {
            return new IndexTypeVideo5NineShortView(context, this.E0);
        }
        if (i != this.t0) {
            if (i == this.w0) {
                return new VipTypeTopAd1View(context);
            }
            if (i == this.C0) {
                return new RecommendDataNullView(context);
            }
        }
        if (i == VideoInfo2.SHORT_VIDEO_MODEL) {
            return new ShortVideoItemView(context);
        }
        if (i == VideoInfo2.LONG_VIDEO_MODEL) {
            return new LongVideoItemView(context);
        }
        if (i == VideoInfo2.SEARCH_MODEL) {
            return new SearchModelItemView(context);
        }
        if (i == VideoInfo2.AD_MODEL) {
            return new LongAdItemView(context);
        }
        return new RecommendDataNullView(context);
    }

    @Nullable
    public final a d() {
        return this.D0;
    }

    public final int e() {
        return this.s0;
    }

    public final int f() {
        return this.u0;
    }

    public final int g() {
        return this.z0;
    }

    public final int h() {
        return this.x0;
    }

    public final int i() {
        return this.y0;
    }

    public final int j() {
        return this.A0;
    }

    public final int k() {
        return this.C0;
    }

    public final int l() {
        return this.B0;
    }

    public final int m() {
        return this.r0;
    }

    public final int n() {
        return this.o0;
    }

    public final int o() {
        return this.v0;
    }

    @Override // com.niming.baseadapter.p
    @NotNull
    protected j<RecommendModel> offerMultiItemViewType() {
        return new b();
    }

    public final int p() {
        return this.p0;
    }

    public final int q() {
        return this.q0;
    }

    public final int r() {
        return this.w0;
    }

    public final int s() {
        return this.t0;
    }

    public final boolean t() {
        return this.E0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @NotNull RecommendModel itemData) {
        Intrinsics.checkParameterIsNotNull(itemData, "itemData");
        if (view instanceof Ad2VipTypeScrollItemView) {
            ((Ad2VipTypeScrollItemView) view).setData(itemData);
        } else if (view instanceof Ad3IndexTypeImageView) {
            ((Ad3IndexTypeImageView) view).setData(itemData);
        } else if (view instanceof VipTypeUserInfoView) {
            ((VipTypeUserInfoView) view).setData(itemData.getTabListModel());
        } else if (view instanceof IndexTypeVideo1PreviewView) {
            ((IndexTypeVideo1PreviewView) view).setData(itemData);
        } else if (view instanceof IndexTypeVideo2RowView) {
            ((IndexTypeVideo2RowView) view).setData(itemData);
        } else if (view instanceof IndexTypeVideo3SixLongView) {
            ((IndexTypeVideo3SixLongView) view).setData(itemData);
        } else if (view instanceof IndexTypeVideo4OneFourLongView) {
            ((IndexTypeVideo4OneFourLongView) view).setData(itemData);
        } else if (view instanceof IndexTypeVideo5NineShortView) {
            ((IndexTypeVideo5NineShortView) view).setData(itemData);
        } else if (view instanceof IndexTypeVideo6WaterFallView2) {
            ((IndexTypeVideo6WaterFallView2) view).setData(itemData);
        } else if (view instanceof VipTypeTopAd1View) {
            ((VipTypeTopAd1View) view).setData(itemData);
        } else if (view instanceof RecommendDataNullView) {
            ((RecommendDataNullView) view).setData(itemData);
        }
    }

    @Override // com.niming.baseadapter.p
    public void onViewAttachedToWindow(@NotNull c holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewAttachedToWindow(holder);
        a aVar = this.D0;
        if (aVar != null) {
            aVar.a(holder);
        }
    }

    /* renamed from: a */
    public void onViewDetachedFromWindow(@NotNull c holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        a aVar = this.D0;
        if (aVar != null) {
            aVar.b(holder);
        }
    }

    public final void a(@Nullable a aVar) {
        this.D0 = aVar;
    }

    @JvmName(name = "setOnViewDetachedFromWindow1")
    public final void b(@NotNull a onViewDetachedFromWindow) {
        Intrinsics.checkParameterIsNotNull(onViewDetachedFromWindow, "onViewDetachedFromWindow");
        this.D0 = onViewDetachedFromWindow;
    }
}
