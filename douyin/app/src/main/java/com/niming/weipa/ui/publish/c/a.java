package com.niming.weipa.ui.publish.c;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.b;
import com.niming.weipa.model.LoufenModel2;
import com.niming.weipa.ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.ui.publish.view.DateCenterItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DateCenterAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\"\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J$\u0010\u0011\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J$\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0014R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/niming/weipa/ui/publish/adapter/DateCenterAdapter;", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/LoufenModel2;", "context", "Landroid/content/Context;", "isShowMenu", "", "(Landroid/content/Context;Z)V", "()Z", "setShowMenu", "(Z)V", "createCommonItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "createNullItemView", "onBindView", "", "itemView", "position", "itemData", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class a extends b<LoufenModel2> {
    private boolean q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateCenterAdapter.kt */
    /* renamed from: com.niming.weipa.ui.publish.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC0331a implements View.OnClickListener {
        final /* synthetic */ int p0;

        View$OnClickListenerC0331a(int i) {
            this.p0 = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ((com.niming.baseadapter.a) a.this).listener.a(this.p0, -1, -1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Context context, boolean z) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.q0 = z;
    }

    @Override // com.niming.baseadapter.b
    @NotNull
    protected View b(@Nullable Context context, int i, @Nullable ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    public final boolean d() {
        return this.q0;
    }

    public /* synthetic */ a(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? false : z);
    }

    public final void a(boolean z) {
        this.q0 = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable LoufenModel2 loufenModel2) {
        if (view instanceof DateCenterItemView) {
            ((DateCenterItemView) view).setData(loufenModel2, i);
            view.setOnClickListener(new View$OnClickListenerC0331a(i));
        }
    }

    @Override // com.niming.baseadapter.b
    @NotNull
    protected View a(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        DateCenterItemView dateCenterItemView = new DateCenterItemView(context, this.q0);
        dateCenterItemView.addAdapterReference(this);
        return dateCenterItemView;
    }
}
