package com.niming.weipa.ui.discovered.a;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.c;
import com.niming.baseadapter.j;
import com.niming.framework.image.d;
import com.niming.weipa.model.HomeData2;
import com.niming.weipa.ui.profile.widget.ShortAdItemView;
import com.niming.weipa.ui.profile.widget.ShortVideoItemView;
import com.niming.weipa.utils.u;
import com.wechat.zeroone_twenty_five_0125.R;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RecommendShortVideoAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J$\u0010\f\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0014J\"\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0002H\u0014J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/niming/weipa/ui/discovered/adapter/RecommendShortVideoAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/HomeData2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "type_ad", "", "getType_ad", "()I", "type_video", "getType_video", "createItemView", "Landroid/view/View;", "viewType", "parent", "Landroid/view/ViewGroup;", "offerMultiItemViewType", "Lcom/niming/baseadapter/IMulItemViewType;", "onBindView", "", "itemView", "position", "itemData", "onViewRecycled", "holder", "Lcom/niming/baseadapter/BaseViewHolder;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class f extends com.niming.baseadapter.a<HomeData2> {
    private final int o0 = 1;
    private final int p0 = 2;

    /* compiled from: RecommendShortVideoAdapter.kt */
    /* loaded from: classes2.dex */
    public static final class a implements j<HomeData2> {
        a() {
        }

        /* renamed from: a */
        public int getItemViewType(int i, @NotNull HomeData2 t) {
            Intrinsics.checkParameterIsNotNull(t, "t");
            String type = t.getType();
            if (type != null) {
                int hashCode = type.hashCode();
                if (hashCode != 97) {
                    if (hashCode == 118 && type.equals("v")) {
                        return f.this.e();
                    }
                } else if (type.equals("a")) {
                    return f.this.d();
                }
            }
            return f.this.e();
        }

        @Override // com.niming.baseadapter.j
        @Nullable
        public View getItemView(int i) {
            return null;
        }

        @Override // com.niming.baseadapter.j
        public int getViewTypeCount() {
            return 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendShortVideoAdapter.kt */
    /* loaded from: classes2.dex */
    public static final class b implements View.OnClickListener {
        final /* synthetic */ int p0;

        b(int i) {
            this.p0 = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ((com.niming.baseadapter.a) f.this).listener.a(this.p0, 0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    @NotNull
    public View createItemView(@Nullable Context context, int i, @Nullable ViewGroup viewGroup) {
        if (i == this.o0) {
            return new ShortVideoItemView(context);
        }
        if (i == this.p0) {
            return new ShortAdItemView(context);
        }
        return new ShortVideoItemView(context);
    }

    public final int d() {
        return this.p0;
    }

    public final int e() {
        return this.o0;
    }

    @Override // com.niming.baseadapter.p
    @NotNull
    protected j<HomeData2> offerMultiItemViewType() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @NotNull HomeData2 itemData) {
        Intrinsics.checkParameterIsNotNull(itemData, "itemData");
        if (view != null) {
            view.setOnClickListener(new b(i));
        }
        if (view instanceof ShortVideoItemView) {
            ((ShortVideoItemView) view).setData(itemData.getVideo());
        } else if (view instanceof ShortAdItemView) {
            ((ShortAdItemView) view).setData(itemData.getAd());
        }
    }

    /* renamed from: a */
    public void onViewRecycled(@NotNull c holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewRecycled(holder);
        View view = holder.itemView;
        if (view instanceof ShortVideoItemView) {
            if (view != null) {
                ShortVideoItemView shortVideoItemView = (ShortVideoItemView) view;
                ImageView imageView = (ImageView) shortVideoItemView.findViewById(R.id.iv_cover);
                ImageView imageView2 = (ImageView) shortVideoItemView.findViewById(R.id.ivAvatar);
                if (imageView != null) {
                    u.a("onViewRecycled", "onViewRecycled");
                    Context context = getContext();
                    if (context != null) {
                        Activity activity = (Activity) context;
                        if (!com.niming.weipa.c.a.a(activity)) {
                            LogUtils.b("wulawula", "释放短视频图片内存");
                            com.niming.framework.image.a.a(activity).a((View) imageView);
                            com.niming.framework.image.a.a(activity).a((View) imageView2);
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
                    }
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.profile.widget.ShortVideoItemView");
            }
        }
        View view2 = holder.itemView;
        if (!(view2 instanceof ShortAdItemView)) {
            return;
        }
        if (view2 != null) {
            ShortAdItemView shortAdItemView = (ShortAdItemView) view2;
            if (shortAdItemView.r0 != null) {
                u.a("onViewRecycled", "onViewRecycled");
                Context context2 = getContext();
                if (context2 != null) {
                    Activity activity2 = (Activity) context2;
                    if (!com.niming.weipa.c.a.a(activity2)) {
                        LogUtils.b("wulawula", "释放短视频广告图片内存");
                        d a2 = com.niming.framework.image.a.a(activity2);
                        ImageView imageView3 = shortAdItemView.r0;
                        if (imageView3 == null) {
                            Intrinsics.throwNpe();
                        }
                        a2.a((View) imageView3);
                        com.niming.framework.image.a.a(activity2).a((View) shortAdItemView.getIvAvatar());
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
