package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.blankj.utilcode.util.SizeUtils;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.p298ui.focus_on.adapter.VipTypeTopAdAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Ad2VipTypeScrollItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0012"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/Ad2VipTypeScrollItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/VipTypeTopAdAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/VipTypeTopAdAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/VipTypeTopAdAdapter;)V", "getViewRes", "", "initRecyclerView", "", "initView", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.Ad2VipTypeScrollItemView */
/* loaded from: classes2.dex */
public final class Ad2VipTypeScrollItemView extends BaseView<RecommendModel> {
    @NotNull

    /* renamed from: a */
    public VipTypeTopAdAdapter f30305a;

    /* renamed from: b */
    private HashMap f30306b;

    /* renamed from: a */
    public View m9707a(int i) {
        if (this.f30306b == null) {
            this.f30306b = new HashMap();
        }
        View view = (View) this.f30306b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30306b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m9708a() {
        HashMap hashMap = this.f30306b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_vip_type_ad_scroll;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ad2VipTypeScrollItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @NotNull
    public final VipTypeTopAdAdapter getAdapter() {
        VipTypeTopAdAdapter adVar = this.f30305a;
        if (adVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return adVar;
    }

    public final void setAdapter(@NotNull VipTypeTopAdAdapter adVar) {
        Intrinsics.checkParameterIsNotNull(adVar, "<set-?>");
        this.f30305a = adVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
            layoutParams2.m36549a(true);
            setLayoutParams(layoutParams2);
            m9706b();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((RecommendModel) data).getAd_2_data() != null) {
            T data2 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            if (((RecommendModel) data2).getAd_2_data().size() != 0) {
                VipTypeTopAdAdapter adVar = this.f30305a;
                if (adVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                T data3 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                adVar.replaceAll(((RecommendModel) data3).getAd_2_data());
                return;
            }
        }
        RecyclerView recyclerView = (RecyclerView) m9707a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setVisibility(8);
    }

    /* renamed from: b */
    private final void m9706b() {
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.f30305a = new VipTypeTopAdAdapter(context);
        RecyclerView recyclerView = (RecyclerView) m9707a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        VipTypeTopAdAdapter adVar = this.f30305a;
        if (adVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(adVar);
        RecyclerView recyclerView2 = (RecyclerView) m9707a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.context, 0, false));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(8.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        ((RecyclerView) m9707a(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
    }
}
