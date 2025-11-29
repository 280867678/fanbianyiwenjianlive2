package com.niming.weipa.p274ui.focus_on.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.BaseViewHolder;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p274ui.focus_on.widget.RecommendedVideo1ChildView;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RecommendedVideo1Adapter.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J$\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016¨\u0006\u0014"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/RecommendedVideo1Adapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "onBindView", "", "itemView", "position", "itemData", "onViewRecycled", "holder", "Lcom/niming/baseadapter/BaseViewHolder;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.a.o  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class RecommendedVideo1Adapter extends BaseAdapter<VideoInfo2> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendedVideo1Adapter(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        RecommendedVideo1ChildView recommendedVideo1ChildView = new RecommendedVideo1ChildView(context);
        recommendedVideo1ChildView.addAdapterReference(this);
        return recommendedVideo1ChildView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable VideoInfo2 videoInfo2) {
        if (view instanceof RecommendedVideo1ChildView) {
            ((RecommendedVideo1ChildView) view).setData(videoInfo2);
            view.setOnClickListener(new View$OnClickListenerC4990a(i, view));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendedVideo1Adapter.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a.o$a */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC4990a implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ int f27481b;

        /* renamed from: c */
        final /* synthetic */ View f27482c;

        View$OnClickListenerC4990a(int i, View view) {
            this.f27481b = i;
            this.f27482c = view;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RecommendedVideo1Adapter.this.listener.mo6642a(this.f27481b, -1, ((RecommendedVideo1ChildView) this.f27482c).getId());
        }
    }

    /* renamed from: a */
    public void onViewRecycled(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewRecycled(holder);
        if ((holder.f6243a instanceof RecommendedVideo1ChildView) && !ImageLoaderUtils.m9167a(getContext())) {
            View view = holder.f6243a;
            if (view != null) {
                ImageView ivVideoCover = ((RecommendedVideo1ChildView) view).getIvVideoCover();
                if (ivVideoCover != null) {
                    GlideApp.m9644c(getContext()).m25347a((View) ivVideoCover);
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.RecommendedVideo1ChildView");
        }
    }
}
