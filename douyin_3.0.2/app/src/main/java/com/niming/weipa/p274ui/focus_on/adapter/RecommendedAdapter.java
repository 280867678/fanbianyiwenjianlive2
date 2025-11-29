package com.niming.weipa.p274ui.focus_on.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.BaseViewHolder;
import com.niming.baseadapter.IMulItemViewType;
import com.niming.weipa.C4800R;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.p274ui.focus_on.widget.RecommendDataNullView;
import com.niming.weipa.p274ui.focus_on.widget.RecommendModelAdView;
import com.niming.weipa.p274ui.focus_on.widget.RecommendModelVideo1View;
import com.niming.weipa.p274ui.focus_on.widget.RecommendModelVideo2View;
import com.niming.weipa.p274ui.focus_on.widget.RecommendModelVideo3View;
import com.xsl.exvideolib.view.XPreviewVideoPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RecommendedAdapter.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0013J\"\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020#H\u0014J\"\u0010$\u001a\u00020\u00192\b\u0010%\u001a\u0004\u0018\u00010\u001d2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u0002H\u0014J\u0010\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u001bH\u0016J\u0010\u0010*\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u001bH\u0016J\u0010\u0010+\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u001bH\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006,"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "TYPE_MODEL_AD", "", "getTYPE_MODEL_AD", "()I", "TYPE_MODEL_NULL", "getTYPE_MODEL_NULL", "TYPE_MODEL_VIDEO_1", "getTYPE_MODEL_VIDEO_1", "TYPE_MODEL_VIDEO_2", "getTYPE_MODEL_VIDEO_2", "TYPE_MODEL_VIDEO_3", "getTYPE_MODEL_VIDEO_3", "adapterList", "Ljava/util/ArrayList;", "getAdapterList", "()Ljava/util/ArrayList;", "setAdapterList", "(Ljava/util/ArrayList;)V", "circleLocation", "", "viewHolderList", "Lcom/niming/baseadapter/BaseViewHolder;", "createItemView", "Landroid/view/View;", "viewType", "parent", "Landroid/view/ViewGroup;", "getAdapterVisibleList", "offerMultiItemViewType", "Lcom/niming/baseadapter/IMulItemViewType;", "onBindView", "itemView", "position", "itemData", "onViewAttachedToWindow", "holder", "onViewDetachedFromWindow", "onViewRecycled", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.a.n  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class RecommendedAdapter extends BaseAdapter<RecommendModel> {

    /* renamed from: a */
    private final int f27473a;

    /* renamed from: b */
    private final int f27474b = 1;

    /* renamed from: c */
    private final int f27475c = 2;

    /* renamed from: d */
    private final int f27476d = 3;

    /* renamed from: e */
    private final int f27477e = 100;
    @NotNull

    /* renamed from: f */
    private ArrayList<Integer> f27478f = new ArrayList<>();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendedAdapter(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: a */
    public final int m8432a() {
        return this.f27473a;
    }

    /* renamed from: b */
    public final int m8428b() {
        return this.f27474b;
    }

    /* renamed from: c */
    public final int m8425c() {
        return this.f27475c;
    }

    /* renamed from: d */
    public final int m8424d() {
        return this.f27476d;
    }

    /* renamed from: e */
    public final int m8423e() {
        return this.f27477e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (i == this.f27473a) {
            return new RecommendModelAdView(context);
        }
        if (i == this.f27474b) {
            return new RecommendModelVideo1View(context);
        }
        if (i == this.f27475c) {
            return new RecommendModelVideo2View(context);
        }
        if (i == this.f27476d) {
            return new RecommendModelVideo3View(context);
        }
        if (i == this.f27477e) {
            return new RecommendDataNullView(context);
        }
        return new RecommendDataNullView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @NotNull RecommendModel itemData) {
        Intrinsics.checkParameterIsNotNull(itemData, "itemData");
        if (view instanceof RecommendModelAdView) {
            ((RecommendModelAdView) view).setData(itemData);
        } else if (view instanceof RecommendModelVideo1View) {
            ((RecommendModelVideo1View) view).setData(itemData);
        } else if (view instanceof RecommendModelVideo2View) {
            ((RecommendModelVideo2View) view).setData(itemData);
        } else if (view instanceof RecommendModelVideo3View) {
            ((RecommendModelVideo3View) view).setData(itemData);
        } else if (view instanceof RecommendDataNullView) {
            ((RecommendDataNullView) view).setData(itemData);
        }
    }

    /* compiled from: RecommendedAdapter.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016¨\u0006\u000b"}, m3936d2 = {"com/niming/weipa/ui/focus_on/adapter/RecommendedAdapter$offerMultiItemViewType$1", "Lcom/niming/baseadapter/IMulItemViewType;", "Lcom/niming/weipa/model/RecommendModel;", "getItemView", "Landroid/view/View;", "viewType", "", "getItemViewType", "position", "t", "getViewTypeCount", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a.n$a */
    /* loaded from: classes2.dex */
    public static final class C4989a implements IMulItemViewType<RecommendModel> {
        C4989a() {
        }

        @Override // com.niming.baseadapter.IMulItemViewType
        public int getViewTypeCount() {
            LogUtils.m27672b("RecommendedAdapter", "getViewTypeCount");
            return 4;
        }

        /* renamed from: a */
        public int getItemViewType(int i, @NotNull RecommendModel t) {
            Intrinsics.checkParameterIsNotNull(t, "t");
            int e = RecommendedAdapter.this.m8423e();
            String module = t.getModule();
            if (module == null) {
                return e;
            }
            int hashCode = module.hashCode();
            if (hashCode == 3107) {
                return module.equals(RecommendModel.CLIENT_MODULE_AD) ? RecommendedAdapter.this.m8432a() : e;
            }
            switch (hashCode) {
                case 452783469:
                    return module.equals(RecommendModel.CLIENT_MODULE_VIDEO_1) ? RecommendedAdapter.this.m8428b() : e;
                case 452783470:
                    return module.equals(RecommendModel.CLIENT_MODULE_VIDEO_2) ? RecommendedAdapter.this.m8425c() : e;
                case 452783471:
                    return module.equals(RecommendModel.CLIENT_MODULE_VIDEO_3) ? RecommendedAdapter.this.m8424d() : e;
                default:
                    return e;
            }
        }

        @Override // com.niming.baseadapter.IMulItemViewType
        @Nullable
        public View getItemView(int i) {
            LogUtils.m27672b("RecommendedAdapter", "getItemView");
            return null;
        }
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    protected IMulItemViewType<RecommendModel> offerMultiItemViewType() {
        return new C4989a();
    }

    /* renamed from: a */
    public void onViewRecycled(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewRecycled(holder);
        View view = holder.f6243a;
        if (view instanceof RecommendModelVideo1View) {
            LogUtils.m27672b("onViewRecycled", "RecommendModelVideo1View");
            View view2 = holder.f6243a;
            if (view2 != null) {
                RecommendModelVideo1View recommendModelVideo1View = (RecommendModelVideo1View) view2;
                XPreviewVideoPlayer curPreviewVideoPlayer = recommendModelVideo1View.getCurPreviewVideoPlayer();
                if (curPreviewVideoPlayer == null || curPreviewVideoPlayer.getCurrentState() != 5) {
                    recommendModelVideo1View.m8103a();
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.RecommendModelVideo1View");
        } else if (view instanceof RecommendModelVideo2View) {
            LogUtils.m27672b("onViewRecycled", "RecommendModelVideo2View");
            View view3 = holder.f6243a;
            if (view3 != null) {
                RecyclerView recyclerView = (RecyclerView) ((RecommendModelVideo2View) view3).m8089a(C4800R.C4802id.recyclerView);
                Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recommendModelVideo2View.recyclerView");
                recyclerView.getRecycledViewPool().m32715a();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.RecommendModelVideo2View");
        } else if (view instanceof RecommendModelVideo3View) {
            LogUtils.m27672b("onViewRecycled", "RecommendModelVideo3View");
            View view4 = holder.f6243a;
            if (view4 != null) {
                RecyclerView recyclerView2 = (RecyclerView) ((RecommendModelVideo3View) view4).m8082a(C4800R.C4802id.recyclerView);
                Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recommendModelVideo3View.recyclerView");
                recyclerView2.getRecycledViewPool().m32715a();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.RecommendModelVideo3View");
        }
    }

    /* renamed from: a */
    public final void m8429a(@NotNull ArrayList<Integer> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f27478f = arrayList;
    }

    @NotNull
    /* renamed from: f */
    public final ArrayList<Integer> m8422f() {
        return this.f27478f;
    }

    @NotNull
    /* renamed from: g */
    public final ArrayList<Integer> m8421g() {
        return this.f27478f;
    }

    /* renamed from: b */
    public void onViewDetachedFromWindow(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        int f = holder.m32579f();
        if (this.f27478f.contains(Integer.valueOf(f))) {
            this.f27478f.remove(Integer.valueOf(f));
        }
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public void onViewAttachedToWindow(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewAttachedToWindow(holder);
        int f = holder.m32579f();
        if (!this.f27478f.contains(Integer.valueOf(f))) {
            this.f27478f.add(Integer.valueOf(f));
        }
    }

    /* renamed from: b */
    public final void m8426b(@NotNull ArrayList<BaseViewHolder> viewHolderList) {
        XPreviewVideoPlayer curPreviewVideoPlayer;
        XPreviewVideoPlayer curPreviewVideoPlayer2;
        Intrinsics.checkParameterIsNotNull(viewHolderList, "viewHolderList");
        RecommendModelVideo1View recommendModelVideo1View = null;
        Iterator<BaseViewHolder> it = viewHolderList.iterator();
        int i = 1000000;
        int i2 = 0;
        while (it.hasNext()) {
            BaseViewHolder item = it.next();
            Intrinsics.checkExpressionValueIsNotNull(item, "item");
            int f = item.m32579f();
            View view = item.f6243a;
            if (view != null) {
                RecommendModelVideo1View recommendModelVideo1View2 = (RecommendModelVideo1View) view;
                int[] iArr = new int[2];
                recommendModelVideo1View2.getLocationOnScreen(iArr);
                int i3 = iArr[1];
                if (1 <= i3 && i > i3) {
                    i = iArr[1];
                    recommendModelVideo1View = recommendModelVideo1View2;
                } else if (recommendModelVideo1View == null || (curPreviewVideoPlayer2 = recommendModelVideo1View.getCurPreviewVideoPlayer()) == null || curPreviewVideoPlayer2.getCurrentState() != 5) {
                    LogUtils.m27672b("onViewDetachedFromWindow", "onpuse " + f);
                    if (recommendModelVideo1View != null) {
                        recommendModelVideo1View.m8096b();
                    }
                }
                LogUtils.m27672b("onViewDetachedFromWindow", "locationScreen X = " + iArr[0] + ";  locationScreen Y = " + iArr[1]);
                i2 = f;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.RecommendModelVideo1View");
            }
        }
        if (recommendModelVideo1View == null || (curPreviewVideoPlayer = recommendModelVideo1View.getCurPreviewVideoPlayer()) == null || curPreviewVideoPlayer.getCurrentState() != 2) {
            LogUtils.m27672b("onViewDetachedFromWindow", "playing " + i2);
            if (recommendModelVideo1View != null) {
                recommendModelVideo1View.m8094c();
            }
        }
    }
}
