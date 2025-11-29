package com.niming.weipa.p298ui.vip.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p298ui.vip.widget.DiamondPayItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiamondDetailAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0002J\"\u0010\t\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\"\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0002H\u0014¨\u0006\u0013"}, m3940d2 = {"Lcom/niming/weipa/ui/vip/adapter/DiamondDetailAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/VipListsModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "chooseItem", "", "data", "createItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "onBindView", "itemView", "position", "itemData", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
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
        return new DiamondPayItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @NotNull VipListsModel itemData) {
        Intrinsics.checkParameterIsNotNull(itemData, "itemData");
        if (view instanceof DiamondPayItemView) {
            DiamondPayItemView diamondPayItemView = (DiamondPayItemView) view;
            diamondPayItemView.setData(itemData);
            diamondPayItemView.setRecommendItemViewListener(new C6455a(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiamondDetailAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, m3940d2 = {"<anonymous>", "", "view", "Lcom/niming/weipa/ui/vip/widget/DiamondPayItemView;", "kotlin.jvm.PlatformType", "data", "Lcom/niming/weipa/model/VipListsModel;", "clickCell"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.a.b$a */
    /* loaded from: classes2.dex */
    public static final class C6455a implements DiamondPayItemView.AbstractC6467a {

        /* renamed from: b */
        final /* synthetic */ int f32282b;

        C6455a(int i) {
            this.f32282b = i;
        }

        @Override // com.niming.weipa.p298ui.vip.widget.DiamondPayItemView.AbstractC6467a
        /* renamed from: a */
        public final void mo6868a(DiamondPayItemView diamondPayItemView, VipListsModel data) {
            DiamondDetailAdapter.this.listener.mo6818a(this.f32282b, -1, -1);
            DiamondDetailAdapter bVar = DiamondDetailAdapter.this;
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            bVar.m6917a(data);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m6917a(VipListsModel vipListsModel) {
        for (VipListsModel vipListsModel2 : getData()) {
            vipListsModel2.setSelected(vipListsModel2.getId() == vipListsModel.getId());
        }
        notifyDataSetHasChanged();
    }
}
