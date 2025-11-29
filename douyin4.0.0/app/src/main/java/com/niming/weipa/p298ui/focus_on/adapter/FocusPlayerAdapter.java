package com.niming.weipa.p298ui.focus_on.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.p298ui.focus_on.widget.FocusPlayerItemView;
import com.niming.weipa.widget.CircleImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FocusPlayerAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J$\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\u0011"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/RelationListBean;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "onBindView", "", "itemView", "position", "itemData", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.adapter.l  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FocusPlayerAdapter extends BaseAdapter<RelationListBean> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusPlayerAdapter(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new FocusPlayerItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable RelationListBean relationListBean) {
        if (view instanceof FocusPlayerItemView) {
            ((FocusPlayerItemView) view).setData(relationListBean);
            ((ImageView) view.findViewById(C5205R.C5207id.ivBlueAdd)).setOnClickListener(new View$OnClickListenerC5572a(i, view));
            ((CircleImageView) view.findViewById(C5205R.C5207id.ivAvatar)).setOnClickListener(new View$OnClickListenerC5573b(i, view));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FocusPlayerAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.adapter.l$a */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5572a implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ int f30109b;

        /* renamed from: c */
        final /* synthetic */ View f30110c;

        View$OnClickListenerC5572a(int i, View view) {
            this.f30109b = i;
            this.f30110c = view;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseAdapter.AbstractC5107a aVar = FocusPlayerAdapter.this.listener;
            int i = this.f30109b;
            ImageView imageView = (ImageView) this.f30110c.findViewById(C5205R.C5207id.ivBlueAdd);
            Intrinsics.checkExpressionValueIsNotNull(imageView, "itemView.ivBlueAdd");
            aVar.mo6818a(i, -1, imageView.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FocusPlayerAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.adapter.l$b */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5573b implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ int f30112b;

        /* renamed from: c */
        final /* synthetic */ View f30113c;

        View$OnClickListenerC5573b(int i, View view) {
            this.f30112b = i;
            this.f30113c = view;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseAdapter.AbstractC5107a aVar = FocusPlayerAdapter.this.listener;
            int i = this.f30112b;
            CircleImageView circleImageView = (CircleImageView) this.f30113c.findViewById(C5205R.C5207id.ivAvatar);
            Intrinsics.checkExpressionValueIsNotNull(circleImageView, "itemView.ivAvatar");
            aVar.mo6818a(i, -1, circleImageView.getId());
        }
    }
}
