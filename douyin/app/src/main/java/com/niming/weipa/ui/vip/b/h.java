package com.niming.weipa.ui.vip.b;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.a;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.ui.vip.widget.VipDetail3Item;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VipDetail3Adapter.kt */
/* loaded from: classes2.dex */
public final class h extends a<VipListsModel> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @NotNull VipListsModel itemData) {
        Intrinsics.checkParameterIsNotNull(itemData, "itemData");
        if (view instanceof VipDetail3Item) {
            ((VipDetail3Item) view).setData(itemData);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        VipDetail3Item vipDetail3Item = new VipDetail3Item(context, 1);
        vipDetail3Item.addAdapterReference(this);
        return vipDetail3Item;
    }
}
