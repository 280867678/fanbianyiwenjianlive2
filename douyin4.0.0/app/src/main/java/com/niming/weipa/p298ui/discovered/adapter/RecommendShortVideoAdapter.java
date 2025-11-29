package com.niming.weipa.p298ui.discovered.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.BaseViewHolder;
import com.niming.baseadapter.IMulItemViewType;
import com.niming.framework.image.GlideApp;
import com.niming.framework.image.GlideRequests;
import com.niming.weipa.model.HomeData2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.profile.widget.ShortAdItemView;
import com.niming.weipa.p298ui.profile.widget.ShortVideoItemView;
import com.niming.weipa.utils.L;
import com.wechat.gogogo_0423.R;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RecommendShortVideoAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J$\u0010\f\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0014J\"\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0002H\u0014J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001b"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/adapter/RecommendShortVideoAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/HomeData2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "type_ad", "", "getType_ad", "()I", "type_video", "getType_video", "createItemView", "Landroid/view/View;", "viewType", "parent", "Landroid/view/ViewGroup;", "offerMultiItemViewType", "Lcom/niming/baseadapter/IMulItemViewType;", "onBindView", "", "itemView", "position", "itemData", "onViewRecycled", "holder", "Lcom/niming/baseadapter/BaseViewHolder;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.a.f  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class RecommendShortVideoAdapter extends BaseAdapter<HomeData2> {

    /* renamed from: a */
    private final int f29473a = 1;

    /* renamed from: b */
    private final int f29474b = 2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendShortVideoAdapter(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: a */
    public final int m10943a() {
        return this.f29473a;
    }

    /* renamed from: b */
    public final int m10938b() {
        return this.f29474b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    public View createItemView(@Nullable Context context, int i, @Nullable ViewGroup viewGroup) {
        if (i == this.f29473a) {
            return new ShortVideoItemView(context);
        }
        if (i == this.f29474b) {
            return new ShortAdItemView(context);
        }
        return new ShortVideoItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendShortVideoAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.a.f$b */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5331b implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ int f29477b;

        View$OnClickListenerC5331b(int i) {
            this.f29477b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RecommendShortVideoAdapter.this.listener.mo6818a(this.f29477b, 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @NotNull HomeData2 itemData) {
        Intrinsics.checkParameterIsNotNull(itemData, "itemData");
        if (view != null) {
            view.setOnClickListener(new View$OnClickListenerC5331b(i));
        }
        if (view instanceof ShortVideoItemView) {
            ((ShortVideoItemView) view).setData(itemData.getVideo());
        } else if (view instanceof ShortAdItemView) {
            ((ShortAdItemView) view).setData(itemData.getAd());
        }
    }

    /* compiled from: RecommendShortVideoAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016¨\u0006\u000b"}, m3940d2 = {"com/niming/weipa/ui/discovered/adapter/RecommendShortVideoAdapter$offerMultiItemViewType$1", "Lcom/niming/baseadapter/IMulItemViewType;", "Lcom/niming/weipa/model/HomeData2;", "getItemView", "Landroid/view/View;", "viewType", "", "getItemViewType", "position", "t", "getViewTypeCount", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.a.f$a */
    /* loaded from: classes2.dex */
    public static final class C5330a implements IMulItemViewType<HomeData2> {
        @Override // com.niming.baseadapter.IMulItemViewType
        @Nullable
        public View getItemView(int i) {
            return null;
        }

        @Override // com.niming.baseadapter.IMulItemViewType
        public int getViewTypeCount() {
            return 2;
        }

        C5330a() {
        }

        /* renamed from: a */
        public int getItemViewType(int i, @NotNull HomeData2 t) {
            Intrinsics.checkParameterIsNotNull(t, "t");
            String type = t.getType();
            if (type != null) {
                int hashCode = type.hashCode();
                if (hashCode != 97) {
                    if (hashCode == 118 && type.equals("v")) {
                        return RecommendShortVideoAdapter.this.m10943a();
                    }
                } else if (type.equals("a")) {
                    return RecommendShortVideoAdapter.this.m10938b();
                }
            }
            return RecommendShortVideoAdapter.this.m10943a();
        }
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    protected IMulItemViewType<HomeData2> offerMultiItemViewType() {
        return new C5330a();
    }

    /* renamed from: a */
    public void onViewRecycled(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewRecycled(holder);
        if (holder.itemView instanceof ShortVideoItemView) {
            View view = holder.itemView;
            if (view != null) {
                ShortVideoItemView shortVideoItemView = (ShortVideoItemView) view;
                ImageView imageView = (ImageView) shortVideoItemView.findViewById(R.id.iv_cover);
                ImageView imageView2 = (ImageView) shortVideoItemView.findViewById(R.id.ivAvatar);
                if (imageView != null) {
                    L.m6439a("onViewRecycled", "onViewRecycled");
                    Context context = getContext();
                    if (context != null) {
                        Activity activity = (Activity) context;
                        if (!ImageLoaderUtils.m11524a(activity)) {
                            LogUtils.m31413b("wulawula", "释放短视频图片内存");
                            GlideApp.m12034a(activity).m28480a((View) imageView);
                            GlideApp.m12034a(activity).m28480a((View) imageView2);
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
                    }
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.profile.widget.ShortVideoItemView");
            }
        }
        if (holder.itemView instanceof ShortAdItemView) {
            View view2 = holder.itemView;
            if (view2 != null) {
                ShortAdItemView shortAdItemView = (ShortAdItemView) view2;
                if (shortAdItemView.f31584d != null) {
                    L.m6439a("onViewRecycled", "onViewRecycled");
                    Context context2 = getContext();
                    if (context2 != null) {
                        Activity activity2 = (Activity) context2;
                        if (!ImageLoaderUtils.m11524a(activity2)) {
                            LogUtils.m31413b("wulawula", "释放短视频广告图片内存");
                            GlideRequests a = GlideApp.m12034a(activity2);
                            ImageView imageView3 = shortAdItemView.f31584d;
                            if (imageView3 == null) {
                                Intrinsics.throwNpe();
                            }
                            a.m28480a((View) imageView3);
                            GlideApp.m12034a(activity2).m28480a((View) shortAdItemView.getIvAvatar());
                            return;
                        }
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.profile.widget.ShortAdItemView");
        }
    }
}
