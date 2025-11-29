package com.niming.weipa.p298ui.focus_on.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.BaseViewHolder;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.focus_on.widget.IndexTypePreviewVideoChildView;
import com.wechat.gogogo_0423.R;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: IndexTypePreviewVideoAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J$\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016¨\u0006\u0014"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/IndexTypePreviewVideoAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "onBindView", "", "itemView", "position", "itemData", "onViewRecycled", "holder", "Lcom/niming/baseadapter/BaseViewHolder;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.adapter.o  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class IndexTypePreviewVideoAdapter extends BaseAdapter<VideoInfo2> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypePreviewVideoAdapter(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        IndexTypePreviewVideoChildView indexTypePreviewVideoChildView = new IndexTypePreviewVideoChildView(context);
        indexTypePreviewVideoChildView.addAdapterReference(this);
        return indexTypePreviewVideoChildView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable VideoInfo2 videoInfo2) {
        if (view instanceof IndexTypePreviewVideoChildView) {
            ((IndexTypePreviewVideoChildView) view).setData(videoInfo2);
            view.setOnClickListener(new View$OnClickListenerC5576a(i, view));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypePreviewVideoAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.adapter.o$a */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5576a implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ int f30120b;

        /* renamed from: c */
        final /* synthetic */ View f30121c;

        View$OnClickListenerC5576a(int i, View view) {
            this.f30120b = i;
            this.f30121c = view;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            IndexTypePreviewVideoAdapter.this.listener.mo6818a(this.f30120b, -1, ((IndexTypePreviewVideoChildView) this.f30121c).getId());
        }
    }

    /* renamed from: a */
    public void onViewRecycled(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewRecycled(holder);
        if ((holder.itemView instanceof IndexTypePreviewVideoChildView) && !ImageLoaderUtils.m11524a(getContext())) {
            LogUtils.m31413b("onViewRecycled  IndexTypePreviewVideoAdapter");
            View view = holder.itemView;
            if (view != null) {
                ImageView imageView = (ImageView) ((IndexTypePreviewVideoChildView) view).findViewById(R.id.ivVideoCover);
                if (imageView != null) {
                    GlideApp.m12024c(getContext()).m28480a((View) imageView);
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.IndexTypePreviewVideoChildView");
        }
    }
}
