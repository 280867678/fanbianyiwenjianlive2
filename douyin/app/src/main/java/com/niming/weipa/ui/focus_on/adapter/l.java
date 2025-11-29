package com.niming.weipa.ui.focus_on.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.niming.baseadapter.a;
import com.niming.weipa.R;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.ui.focus_on.widget.FocusPlayerItemView;
import com.niming.weipa.widget.CircleImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FocusPlayerAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J$\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\u0011"}, d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/RelationListBean;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "onBindView", "", "itemView", "position", "itemData", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class l extends com.niming.baseadapter.a<RelationListBean> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FocusPlayerAdapter.kt */
    /* loaded from: classes2.dex */
    public static final class a implements View.OnClickListener {
        final /* synthetic */ int p0;
        final /* synthetic */ View q0;

        a(int i, View view) {
            this.p0 = i;
            this.q0 = view;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a.b bVar = ((com.niming.baseadapter.a) l.this).listener;
            int i = this.p0;
            ImageView imageView = (ImageView) this.q0.findViewById(R.id.ivBlueAdd);
            Intrinsics.checkExpressionValueIsNotNull(imageView, "itemView.ivBlueAdd");
            bVar.a(i, -1, imageView.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FocusPlayerAdapter.kt */
    /* loaded from: classes2.dex */
    public static final class b implements View.OnClickListener {
        final /* synthetic */ int p0;
        final /* synthetic */ View q0;

        b(int i, View view) {
            this.p0 = i;
            this.q0 = view;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a.b bVar = ((com.niming.baseadapter.a) l.this).listener;
            int i = this.p0;
            CircleImageView circleImageView = (CircleImageView) this.q0.findViewById(R.id.ivAvatar);
            Intrinsics.checkExpressionValueIsNotNull(circleImageView, "itemView.ivAvatar");
            bVar.a(i, -1, circleImageView.getId());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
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
            ((ImageView) view.findViewById(R.id.ivBlueAdd)).setOnClickListener(new a(i, view));
            ((CircleImageView) view.findViewById(R.id.ivAvatar)).setOnClickListener(new b(i, view));
        }
    }
}
