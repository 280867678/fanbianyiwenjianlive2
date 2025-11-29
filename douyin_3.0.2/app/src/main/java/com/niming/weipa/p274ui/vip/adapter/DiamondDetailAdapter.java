package com.niming.weipa.p274ui.vip.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p274ui.vip.widget.VipDetail3Item;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiamondDetailAdapter.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\"\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¨\u0006\u0011"}, m3936d2 = {"Lcom/niming/weipa/ui/vip/adapter/DiamondDetailAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/VipListsModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "onBindView", "", "itemView", "position", "itemData", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.vip.a.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class DiamondDetailAdapter extends BaseAdapter<VipListsModel> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiamondDetailAdapter(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        VipDetail3Item vipDetail3Item = new VipDetail3Item(context, 2);
        vipDetail3Item.addAdapterReference(this);
        return vipDetail3Item;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @NotNull VipListsModel itemData) {
        Intrinsics.checkParameterIsNotNull(itemData, "itemData");
        if (view instanceof VipDetail3Item) {
            ((VipDetail3Item) view).setData(itemData);
        }
    }
}
