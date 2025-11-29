package com.niming.weipa.p298ui.focus_on.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.BaseViewHolder;
import com.niming.baseadapter.IMulItemViewType;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.focus_on.widget.Ad2VipTypeScrollItemView;
import com.niming.weipa.p298ui.focus_on.widget.Ad3IndexTypeImageView;
import com.niming.weipa.p298ui.focus_on.widget.IndexTypeVideo1PreviewView;
import com.niming.weipa.p298ui.focus_on.widget.IndexTypeVideo2RowView;
import com.niming.weipa.p298ui.focus_on.widget.IndexTypeVideo3SixLongView;
import com.niming.weipa.p298ui.focus_on.widget.IndexTypeVideo4OneFourLongView;
import com.niming.weipa.p298ui.focus_on.widget.IndexTypeVideo5NineShortView;
import com.niming.weipa.p298ui.focus_on.widget.IndexTypeVideo6WaterFallView2;
import com.niming.weipa.p298ui.focus_on.widget.RecommendDataNullView;
import com.niming.weipa.p298ui.focus_on.widget.VipTypeTopAd1View;
import com.niming.weipa.p298ui.focus_on.widget.VipTypeUserInfoView;
import com.niming.weipa.p298ui.profile.widget.LongAdItemView;
import com.niming.weipa.p298ui.profile.widget.LongVideoItemView;
import com.niming.weipa.p298ui.profile.widget.SearchModelItemView;
import com.niming.weipa.p298ui.profile.widget.ShortVideoItemView;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RecommendedAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001BB\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\"\u00101\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u00103\u001a\u00020\t2\b\u00104\u001a\u0004\u0018\u000105H\u0014J\u000e\u00106\u001a\b\u0012\u0004\u0012\u00020\u000207H\u0014J\"\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u0001022\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\u0002H\u0014J\u0010\u0010=\u001a\u0002092\u0006\u0010>\u001a\u00020?H\u0016J\u0010\u0010+\u001a\u0002092\u0006\u0010>\u001a\u00020?H\u0016J\u0010\u0010@\u001a\u0002092\u0006\u0010>\u001a\u00020?H\u0016J\u0015\u0010/\u001a\u0002092\u0006\u0010+\u001a\u00020,H\u0007¢\u0006\u0002\bAR\u0014\u0010\b\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000bR\u0014\u0010\u001a\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000bR\u0014\u0010\u001c\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000bR\u0014\u0010\u001e\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000bR\u0014\u0010 \u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u000bR\u0014\u0010\"\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u000bR\u0014\u0010$\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u000bR\u0014\u0010&\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010(\"\u0004\b)\u0010*R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u0006C"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "isVipTab", "", "(Landroid/content/Context;Z)V", "TYPE_BIG_ONE_FOUR_VIDEO4", "", "getTYPE_BIG_ONE_FOUR_VIDEO4", "()I", "TYPE_IMAGE_AD", "getTYPE_IMAGE_AD", "TYPE_MODEL_AD1_BANNER", "getTYPE_MODEL_AD1_BANNER", "TYPE_MODEL_AD2_SCROLL", "getTYPE_MODEL_AD2_SCROLL", "TYPE_MODEL_AD3_IMAGE", "getTYPE_MODEL_AD3_IMAGE", "TYPE_MODEL_AD4_IMAGE", "getTYPE_MODEL_AD4_IMAGE", "TYPE_MODEL_NULL", "getTYPE_MODEL_NULL", "TYPE_MODEL_USER_INFO", "getTYPE_MODEL_USER_INFO", "TYPE_NINE_SHORT_VIDEO5", "getTYPE_NINE_SHORT_VIDEO5", "TYPE_PREVIEW_VIDEO1", "getTYPE_PREVIEW_VIDEO1", "TYPE_RECOMMEND_VIDEO", "getTYPE_RECOMMEND_VIDEO", "TYPE_ROW_VIDEO2", "getTYPE_ROW_VIDEO2", "TYPE_SIX_LONG_VIDEO3", "getTYPE_SIX_LONG_VIDEO3", "TYPE_VIP_MODEL_AD1", "getTYPE_VIP_MODEL_AD1", "TYPE_WATER_FALL_VIDEO6", "getTYPE_WATER_FALL_VIDEO6", "()Z", "setVipTab", "(Z)V", "onViewDetachedFromWindow", "Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter$OnViewStateFromWindow;", "getOnViewDetachedFromWindow", "()Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter$OnViewStateFromWindow;", "setOnViewDetachedFromWindow", "(Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter$OnViewStateFromWindow;)V", "createItemView", "Landroid/view/View;", "viewType", "parent", "Landroid/view/ViewGroup;", "offerMultiItemViewType", "Lcom/niming/baseadapter/IMulItemViewType;", "onBindView", "", "itemView", "position", "itemData", "onViewAttachedToWindow", "holder", "Lcom/niming/baseadapter/BaseViewHolder;", "onViewRecycled", "setOnViewDetachedFromWindow1", "OnViewStateFromWindow", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.adapter.aa  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class RecommendedAdapter extends BaseAdapter<RecommendModel> {

    /* renamed from: a */
    private final int f30044a = 1;

    /* renamed from: b */
    private final int f30045b = 2;

    /* renamed from: c */
    private final int f30046c = 3;

    /* renamed from: d */
    private final int f30047d = 4;

    /* renamed from: e */
    private final int f30048e = 5;

    /* renamed from: f */
    private final int f30049f = 12;

    /* renamed from: g */
    private final int f30050g = 6;

    /* renamed from: h */
    private final int f30051h = 7;

    /* renamed from: i */
    private final int f30052i = 8;

    /* renamed from: j */
    private final int f30053j = 9;

    /* renamed from: k */
    private final int f30054k = 10;

    /* renamed from: l */
    private final int f30055l = 11;

    /* renamed from: m */
    private final int f30056m = 13;

    /* renamed from: n */
    private final int f30057n = 14;

    /* renamed from: o */
    private final int f30058o = 100;
    @Nullable

    /* renamed from: p */
    private AbstractC5563a f30059p;

    /* renamed from: q */
    private boolean f30060q;

    /* compiled from: RecommendedAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter$OnViewStateFromWindow;", "", "onViewAttachedToWindow", "", "holder", "Lcom/niming/baseadapter/BaseViewHolder;", "onViewDetachedFromWindow", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.adapter.aa$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5563a {
        /* renamed from: a */
        void m10166a(@NotNull BaseViewHolder cVar);

        /* renamed from: b */
        void m10165b(@NotNull BaseViewHolder cVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendedAdapter(@NotNull Context context, boolean z) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f30060q = z;
    }

    /* renamed from: a */
    public final void m10185a(boolean z) {
        this.f30060q = z;
    }

    /* renamed from: q */
    public final boolean m10167q() {
        return this.f30060q;
    }

    /* renamed from: a */
    public final int m10189a() {
        return this.f30044a;
    }

    /* renamed from: b */
    public final int m10184b() {
        return this.f30045b;
    }

    /* renamed from: c */
    public final int m10181c() {
        return this.f30046c;
    }

    /* renamed from: d */
    public final int m10180d() {
        return this.f30047d;
    }

    /* renamed from: e */
    public final int m10179e() {
        return this.f30048e;
    }

    /* renamed from: f */
    public final int m10178f() {
        return this.f30049f;
    }

    /* renamed from: g */
    public final int m10177g() {
        return this.f30050g;
    }

    /* renamed from: h */
    public final int m10176h() {
        return this.f30051h;
    }

    /* renamed from: i */
    public final int m10175i() {
        return this.f30052i;
    }

    /* renamed from: j */
    public final int m10174j() {
        return this.f30053j;
    }

    /* renamed from: k */
    public final int m10173k() {
        return this.f30054k;
    }

    /* renamed from: l */
    public final int m10172l() {
        return this.f30055l;
    }

    /* renamed from: m */
    public final int m10171m() {
        return this.f30056m;
    }

    /* renamed from: n */
    public final int m10170n() {
        return this.f30057n;
    }

    /* renamed from: o */
    public final int m10169o() {
        return this.f30058o;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (i == this.f30053j) {
            return new Ad2VipTypeScrollItemView(context);
        }
        if (i == this.f30054k) {
            return new Ad3IndexTypeImageView(context);
        }
        if (i == this.f30056m) {
            return new VipTypeTopAd1View(context);
        }
        if (i == this.f30057n) {
            return new VipTypeUserInfoView(context);
        }
        if (i == this.f30044a) {
            return new IndexTypeVideo1PreviewView(context);
        }
        if (i == this.f30045b) {
            return new IndexTypeVideo2RowView(context);
        }
        if (i == this.f30046c) {
            return new IndexTypeVideo3SixLongView(context, this.f30060q);
        }
        if (i == this.f30048e) {
            return new IndexTypeVideo4OneFourLongView(context, this.f30060q);
        }
        if (i == this.f30047d) {
            return new IndexTypeVideo5NineShortView(context, this.f30060q);
        }
        if (i != this.f30049f) {
            if (i == this.f30052i) {
                return new VipTypeTopAd1View(context);
            }
            if (i == this.f30058o) {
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

    /* compiled from: RecommendedAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016¨\u0006\u000b"}, m3940d2 = {"com/niming/weipa/ui/focus_on/adapter/RecommendedAdapter$offerMultiItemViewType$1", "Lcom/niming/baseadapter/IMulItemViewType;", "Lcom/niming/weipa/model/RecommendModel;", "getItemView", "Landroid/view/View;", "viewType", "", "getItemViewType", "position", "t", "getViewTypeCount", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.adapter.aa$b */
    /* loaded from: classes2.dex */
    public static final class C5564b implements IMulItemViewType<RecommendModel> {
        C5564b() {
        }

        @Override // com.niming.baseadapter.IMulItemViewType
        public int getViewTypeCount() {
            LogUtils.m31414b("RecommendedAdapter", "getViewTypeCount");
            return 11;
        }

        /* renamed from: a */
        public int getItemViewType(int i, @NotNull RecommendModel t) {
            Intrinsics.checkParameterIsNotNull(t, "t");
            int o = RecommendedAdapter.this.m10169o();
            String module = t.getModule();
            if (module == null) {
                return o;
            }
            int hashCode = module.hashCode();
            if (hashCode == -160931185) {
                return module.equals(RecommendModel.MODULE_USER_INFO) ? RecommendedAdapter.this.m10170n() : o;
            }
            switch (hashCode) {
                case 2988821:
                    if (!module.equals(RecommendModel.MODULE_AD1_BANNER)) {
                        return o;
                    }
                    if (RecommendedAdapter.this.m10167q()) {
                        return RecommendedAdapter.this.m10175i();
                    }
                    return RecommendedAdapter.this.m10172l();
                case 2988822:
                    return module.equals(RecommendModel.MODULE_AD2_SCROLL) ? RecommendedAdapter.this.m10174j() : o;
                case 2988823:
                    return module.equals(RecommendModel.MODULE_AD3_IMAGE) ? RecommendedAdapter.this.m10173k() : o;
                case 2988824:
                    return module.equals(RecommendModel.MODULE_AD4_BANNER) ? RecommendedAdapter.this.m10171m() : o;
                default:
                    switch (hashCode) {
                        case 452783469:
                            return module.equals(RecommendModel.MODULE_VIDEO_1_LONG_V_SCROLL) ? RecommendedAdapter.this.m10189a() : o;
                        case 452783470:
                            return module.equals(RecommendModel.MODULE_VIDEO_2_SHORT_V_SCROLL) ? RecommendedAdapter.this.m10184b() : o;
                        case 452783471:
                            return module.equals(RecommendModel.MODULE_VIDEO_3_V_DOUBLE) ? RecommendedAdapter.this.m10181c() : o;
                        case 452783472:
                            return module.equals(RecommendModel.MODULE_VIDEO_4_V_FIVE) ? RecommendedAdapter.this.m10179e() : o;
                        case 452783473:
                            return module.equals(RecommendModel.MODULE_VIDEO_5_V_THIRD) ? RecommendedAdapter.this.m10180d() : o;
                        case 452783474:
                            return module.equals(RecommendModel.MODULE_VIDEO_6_WATER_FALL) ? RecommendedAdapter.this.m10178f() : o;
                        default:
                            return o;
                    }
            }
        }

        @Override // com.niming.baseadapter.IMulItemViewType
        @Nullable
        public View getItemView(int i) {
            LogUtils.m31414b("RecommendedAdapter", "getItemView");
            return null;
        }
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    protected IMulItemViewType<RecommendModel> offerMultiItemViewType() {
        return new C5564b();
    }

    /* renamed from: a */
    public void onViewRecycled(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewRecycled(holder);
        if (!ImageLoaderUtils.m11524a((Activity) getContext())) {
            View view = holder.itemView;
            if (view instanceof Ad2VipTypeScrollItemView) {
                View view2 = holder.itemView;
                if (view2 != null) {
                    RecyclerView recyclerView = (RecyclerView) ((Ad2VipTypeScrollItemView) view2).m9707a(C5205R.C5207id.recyclerView);
                    Intrinsics.checkExpressionValueIsNotNull(recyclerView, "view.recyclerView");
                    recyclerView.getRecycledViewPool().m36711a();
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.Ad2VipTypeScrollItemView");
            } else if (view instanceof Ad3IndexTypeImageView) {
                View view3 = holder.itemView;
                if (view3 != null) {
                    GlideApp.m12024c(getContext()).m28480a((View) ((ImageView) ((Ad3IndexTypeImageView) view3).m9704a(C5205R.C5207id.iv_ad)));
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.Ad3IndexTypeImageView");
            } else if (view instanceof VipTypeTopAd1View) {
                View view4 = holder.itemView;
                if (view4 != null) {
                    VipTypeTopAd1View vipTypeTopAd1View = (VipTypeTopAd1View) view4;
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.VipTypeTopAd1View");
            } else if (view instanceof IndexTypeVideo1PreviewView) {
                LogUtils.m31414b("onViewRecycled", "RecommendModelVideo1View");
                View view5 = holder.itemView;
                if (view5 != null) {
                    RecyclerView recyclerView2 = (RecyclerView) ((IndexTypeVideo1PreviewView) view5).m9636a(C5205R.C5207id.recyclerView);
                    Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recommendModelVideo1View.recyclerView");
                    recyclerView2.getRecycledViewPool().m36711a();
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.IndexTypeVideo1PreviewView");
            } else if (view instanceof IndexTypeVideo2RowView) {
                LogUtils.m31414b("onViewRecycled", "RecommendModelVideo2View");
                View view6 = holder.itemView;
                if (view6 != null) {
                    RecyclerView recyclerView3 = (RecyclerView) ((IndexTypeVideo2RowView) view6).m9622a(C5205R.C5207id.recyclerView);
                    Intrinsics.checkExpressionValueIsNotNull(recyclerView3, "recommendModelVideo2View.recyclerView");
                    recyclerView3.getRecycledViewPool().m36711a();
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.IndexTypeVideo2RowView");
            } else if (view instanceof IndexTypeVideo3SixLongView) {
                LogUtils.m31414b("onViewRecycled", "RecommendModelVideo3View");
                View view7 = holder.itemView;
                if (view7 != null) {
                    RecyclerView recyclerView4 = (RecyclerView) ((IndexTypeVideo3SixLongView) view7).m9613a(C5205R.C5207id.recyclerView);
                    Intrinsics.checkExpressionValueIsNotNull(recyclerView4, "recommendModelVideo3View.recyclerView");
                    recyclerView4.getRecycledViewPool().m36711a();
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.IndexTypeVideo3SixLongView");
            } else if (view instanceof IndexTypeVideo4OneFourLongView) {
                View view8 = holder.itemView;
                if (view8 != null) {
                    IndexTypeVideo4OneFourLongView indexTypeVideo4OneFourLongView = (IndexTypeVideo4OneFourLongView) view8;
                    RecyclerView recyclerView5 = (RecyclerView) indexTypeVideo4OneFourLongView.m9596a(C5205R.C5207id.recyclerView);
                    Intrinsics.checkExpressionValueIsNotNull(recyclerView5, "view.recyclerView");
                    recyclerView5.getRecycledViewPool().m36711a();
                    GlideApp.m12024c(getContext()).m28480a((View) indexTypeVideo4OneFourLongView.getIvCover());
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.IndexTypeVideo4OneFourLongView");
            } else if (view instanceof IndexTypeVideo5NineShortView) {
                View view9 = holder.itemView;
                if (view9 != null) {
                    RecyclerView recyclerView6 = (RecyclerView) ((IndexTypeVideo5NineShortView) view9).m9576a(C5205R.C5207id.recyclerView);
                    Intrinsics.checkExpressionValueIsNotNull(recyclerView6, "view.recyclerView");
                    recyclerView6.getRecycledViewPool().m36711a();
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.IndexTypeVideo5NineShortView");
            } else {
                boolean z = view instanceof IndexTypeVideo6WaterFallView2;
            }
        }
    }

    /* renamed from: b */
    public void onViewDetachedFromWindow(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        AbstractC5563a aVar = this.f30059p;
        if (aVar != null) {
            aVar.m10166a(holder);
        }
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public void onViewAttachedToWindow(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewAttachedToWindow(holder);
        AbstractC5563a aVar = this.f30059p;
        if (aVar != null) {
            aVar.m10165b(holder);
        }
    }

    /* renamed from: a */
    public final void m10186a(@Nullable AbstractC5563a aVar) {
        this.f30059p = aVar;
    }

    @Nullable
    /* renamed from: p */
    public final AbstractC5563a m10168p() {
        return this.f30059p;
    }

    @JvmName(name = "setOnViewDetachedFromWindow1")
    /* renamed from: b */
    public final void m10182b(@NotNull AbstractC5563a onViewDetachedFromWindow) {
        Intrinsics.checkParameterIsNotNull(onViewDetachedFromWindow, "onViewDetachedFromWindow");
        this.f30059p = onViewDetachedFromWindow;
    }
}
