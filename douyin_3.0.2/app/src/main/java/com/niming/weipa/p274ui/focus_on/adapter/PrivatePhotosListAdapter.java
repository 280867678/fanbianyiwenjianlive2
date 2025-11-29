package com.niming.weipa.p274ui.focus_on.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.baseadapter.BaseViewHolder;
import com.niming.framework.image.GlideApp;
import com.niming.framework.image.GlideRequests;
import com.niming.weipa.C4800R;
import com.niming.weipa.model.PhotosListModel;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p274ui.focus_on.widget.PrivatePhotosListItemView;
import com.niming.weipa.p274ui.focus_on.widget.RecommendDataNullView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PrivatePhotosListAdapter.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\"\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J$\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/PrivatePhotosListAdapter;", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/PhotosListModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createCommonItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "createNullItemView", "onBindView", "", "itemView", "position", "itemData", "onViewRecycled", "holder", "Lcom/niming/baseadapter/BaseViewHolder;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.a.m  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class PrivatePhotosListAdapter extends BaseEmptyAdapter<PhotosListModel> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivatePhotosListAdapter(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable PhotosListModel photosListModel) {
        if (view instanceof PrivatePhotosListItemView) {
            ((PrivatePhotosListItemView) view).setData(photosListModel);
            view.setOnClickListener(new View$OnClickListenerC4988a(i, view));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivatePhotosListAdapter.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a.m$a */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC4988a implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ int f27471b;

        /* renamed from: c */
        final /* synthetic */ View f27472c;

        View$OnClickListenerC4988a(int i, View view) {
            this.f27471b = i;
            this.f27472c = view;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PrivatePhotosListAdapter.this.listener.mo6642a(this.f27471b, -1, ((PrivatePhotosListItemView) this.f27472c).getId());
        }
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    @NotNull
    /* renamed from: a */
    protected View mo6654a(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new PrivatePhotosListItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    @NotNull
    /* renamed from: b */
    protected View mo6651b(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new RecommendDataNullView(context);
    }

    /* renamed from: a */
    public void onViewRecycled(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewRecycled(holder);
        LogUtils.m27671b("私照onViewRecycled");
        if ((holder.f6243a instanceof PrivatePhotosListItemView) && !ImageLoaderUtils.m9167a(getContext())) {
            LogUtils.m27671b("回收私照内存");
            GlideRequests c = GlideApp.m9644c(getContext());
            View view = holder.f6243a;
            Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
            c.m25347a((View) ((ImageView) view.findViewById(C4800R.C4802id.ivCover)));
        }
    }
}
