package com.niming.weipa.ui.focus_on.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.b;
import com.niming.baseadapter.c;
import com.niming.weipa.R;
import com.niming.weipa.model.FloorListModel;
import com.niming.weipa.ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.ui.focus_on.widget.FloorItemView;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FloorListAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J$\u0010\f\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J$\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015"}, d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/FloorListAdapter;", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/FloorListModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createCommonItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "createNullItemView", "onBindView", "", "itemView", "position", "itemData", "onViewRecycled", "holder", "Lcom/niming/baseadapter/BaseViewHolder;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class i extends b<FloorListModel> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FloorListAdapter.kt */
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
            ((com.niming.baseadapter.a) i.this).listener.a(this.p0, -1, ((FloorItemView) this.q0).getId());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Override // com.niming.baseadapter.b
    @NotNull
    protected View b(@Nullable Context context, int i, @Nullable ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable FloorListModel floorListModel) {
        if (view instanceof FloorItemView) {
            ((FloorItemView) view).setData(floorListModel);
            view.setOnClickListener(new a(i, view));
        } else if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("空空乳液～");
        }
    }

    @Override // com.niming.baseadapter.b
    @NotNull
    protected View a(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new FloorItemView(context);
    }

    /* renamed from: a */
    public void onViewRecycled(@NotNull c holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewRecycled(holder);
        View view = holder.itemView;
        if (!(view instanceof FloorItemView)) {
            return;
        }
        if (view != null) {
            FloorItemView floorItemView = (FloorItemView) view;
            if (!com.niming.weipa.c.a.a((Activity) getContext())) {
                LogUtils.b("wulawula", "释放楼凤内存");
                com.niming.framework.image.a.c(getContext()).a((View) ((ImageView) floorItemView.a(R.id.ivCover)));
                com.niming.framework.image.a.c(getContext()).a((View) ((ImageView) floorItemView.a(R.id.ivHeart)));
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.FloorItemView");
    }
}
