package com.niming.weipa.p298ui.focus_on.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.p298ui.focus_on.widget.RoundImageViewBinder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YuePaoImageAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J$\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\u0011"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/YuePaoImageAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "onBindView", "", "itemView", "position", "itemData", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.adapter.ae  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class YuePaoImageAdapter extends BaseAdapter<String> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YuePaoImageAdapter(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new RoundImageViewBinder(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable String str) {
        if (view instanceof RoundImageViewBinder) {
            ((RoundImageViewBinder) view).setData(str);
            view.setOnClickListener(new View$OnClickListenerC5566a(i, view));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: YuePaoImageAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.adapter.ae$a */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5566a implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ int f30084b;

        /* renamed from: c */
        final /* synthetic */ View f30085c;

        View$OnClickListenerC5566a(int i, View view) {
            this.f30084b = i;
            this.f30085c = view;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseAdapter.AbstractC5107a aVar = YuePaoImageAdapter.this.listener;
            if (aVar != null) {
                aVar.mo6818a(this.f30084b, ((RoundImageViewBinder) this.f30085c).getId(), -1);
            }
        }
    }
}
