package com.niming.weipa.p298ui.focus_on.adapter;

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
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.focus_on.widget.RecommendDataNullView;
import com.niming.weipa.p298ui.profile.widget.ShortVideoItemView;
import com.niming.weipa.p298ui.search.view.CommonLongVideoItemView;
import com.niming.weipa.utils.L;
import com.wechat.gogogo_0423.R;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AllCategoriesAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0014J\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016¨\u0006\u0016"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/AllCategoriesAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "offerMultiItemViewType", "Lcom/niming/baseadapter/IMulItemViewType;", "onBindView", "", "itemView", "position", "itemData", "onViewRecycled", "holder", "Lcom/niming/baseadapter/BaseViewHolder;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.adapter.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class AllCategoriesAdapter extends BaseAdapter<VideoInfo2> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AllCategoriesAdapter(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        switch (i) {
            case 0:
                return new ShortVideoItemView(context);
            case 1:
                return new CommonLongVideoItemView(context);
            default:
                return new RecommendDataNullView(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@NotNull View itemView, int i, @Nullable VideoInfo2 videoInfo2) {
        Intrinsics.checkParameterIsNotNull(itemView, "itemView");
        if (itemView instanceof ShortVideoItemView) {
            ((ShortVideoItemView) itemView).setData(videoInfo2);
            itemView.setOnClickListener(new View$OnClickListenerC5561b(i));
        } else if (itemView instanceof CommonLongVideoItemView) {
            ((CommonLongVideoItemView) itemView).setData(videoInfo2);
            itemView.setOnClickListener(new View$OnClickListenerC5562c(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.adapter.a$b */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5561b implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ int f30041b;

        View$OnClickListenerC5561b(int i) {
            this.f30041b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AllCategoriesAdapter.this.listener.mo6818a(this.f30041b, 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.adapter.a$c */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5562c implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ int f30043b;

        View$OnClickListenerC5562c(int i) {
            this.f30043b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AllCategoriesAdapter.this.listener.mo6818a(this.f30043b, 1, 0);
        }
    }

    /* compiled from: AllCategoriesAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016¨\u0006\u000b"}, m3940d2 = {"com/niming/weipa/ui/focus_on/adapter/AllCategoriesAdapter$offerMultiItemViewType$1", "Lcom/niming/baseadapter/IMulItemViewType;", "Lcom/niming/weipa/model/VideoInfo2;", "getItemView", "Landroid/view/View;", "viewType", "", "getItemViewType", "position", "t", "getViewTypeCount", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.adapter.a$a */
    /* loaded from: classes2.dex */
    public static final class C5560a implements IMulItemViewType<VideoInfo2> {
        @Override // com.niming.baseadapter.IMulItemViewType
        @Nullable
        public View getItemView(int i) {
            return null;
        }

        @Override // com.niming.baseadapter.IMulItemViewType
        public int getViewTypeCount() {
            return 2;
        }

        C5560a() {
        }

        /* renamed from: a */
        public int getItemViewType(int i, @NotNull VideoInfo2 t) {
            Intrinsics.checkParameterIsNotNull(t, "t");
            return t.getIs_long();
        }
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    protected IMulItemViewType<VideoInfo2> offerMultiItemViewType() {
        return new C5560a();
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
        if (holder.itemView instanceof CommonLongVideoItemView) {
            View view2 = holder.itemView;
            if (view2 != null) {
                CommonLongVideoItemView commonLongVideoItemView = (CommonLongVideoItemView) view2;
                if (commonLongVideoItemView.getIvCover() != null) {
                    L.m6439a("onViewRecycled", "onViewRecycled");
                    Context context2 = getContext();
                    if (context2 != null) {
                        Activity activity2 = (Activity) context2;
                        if (!ImageLoaderUtils.m11524a(activity2)) {
                            LogUtils.m31413b("wulawula", "释放长视频图片内存");
                            GlideRequests a = GlideApp.m12034a(activity2);
                            ImageView ivCover = commonLongVideoItemView.getIvCover();
                            if (ivCover == null) {
                                Intrinsics.throwNpe();
                            }
                            a.m28480a((View) ivCover);
                            ImageView ivAvatar = commonLongVideoItemView.getIvAvatar();
                            if (ivAvatar != null) {
                                GlideApp.m12034a(activity2).m28480a((View) ivAvatar);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.view.CommonLongVideoItemView");
        }
    }
}
