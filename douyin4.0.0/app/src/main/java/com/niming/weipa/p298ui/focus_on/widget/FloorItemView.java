package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.FloorListModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.focus_on.adapter.FloorLabelAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FloorItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0014J\b\u0010\u0014\u001a\u00020\u0012H\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u0015"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/FloorItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/FloorListModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "labelAdapter", "Lcom/niming/weipa/ui/focus_on/adapter/FloorLabelAdapter;", "getLabelAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/FloorLabelAdapter;", "setLabelAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/FloorLabelAdapter;)V", "priceAdapter", "getPriceAdapter", "setPriceAdapter", "getViewRes", "", "initRecyclerView", "", "initView", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.FloorItemView */
/* loaded from: classes2.dex */
public final class FloorItemView extends BaseView<FloorListModel> {
    @Nullable

    /* renamed from: a */
    private FloorLabelAdapter f30325a;
    @Nullable

    /* renamed from: b */
    private FloorLabelAdapter f30326b;

    /* renamed from: c */
    private HashMap f30327c;

    /* renamed from: a */
    public View m9667a(int i) {
        if (this.f30327c == null) {
            this.f30327c = new HashMap();
        }
        View view = (View) this.f30327c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30327c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m9668a() {
        HashMap hashMap = this.f30327c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_floor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloorItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Nullable
    public final FloorLabelAdapter getLabelAdapter() {
        return this.f30325a;
    }

    public final void setLabelAdapter(@Nullable FloorLabelAdapter hVar) {
        this.f30325a = hVar;
    }

    @Nullable
    public final FloorLabelAdapter getPriceAdapter() {
        return this.f30326b;
    }

    public final void setPriceAdapter(@Nullable FloorLabelAdapter hVar) {
        this.f30326b = hVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        m9666b();
    }

    /* renamed from: b */
    private final void m9666b() {
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(5.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.f30325a = new FloorLabelAdapter(context, true);
        RecyclerView rvLabel = (RecyclerView) m9667a(C5205R.C5207id.rvLabel);
        Intrinsics.checkExpressionValueIsNotNull(rvLabel, "rvLabel");
        rvLabel.setAdapter(this.f30325a);
        RecyclerView rvLabel2 = (RecyclerView) m9667a(C5205R.C5207id.rvLabel);
        Intrinsics.checkExpressionValueIsNotNull(rvLabel2, "rvLabel");
        rvLabel2.setLayoutManager(new LinearLayoutManager(this.context, 0, false));
        SpaceViewItemLine fVar2 = fVar;
        ((RecyclerView) m9667a(C5205R.C5207id.rvLabel)).addItemDecoration(fVar2);
        Context context2 = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        this.f30326b = new FloorLabelAdapter(context2, false);
        RecyclerView rvPrice = (RecyclerView) m9667a(C5205R.C5207id.rvPrice);
        Intrinsics.checkExpressionValueIsNotNull(rvPrice, "rvPrice");
        rvPrice.setAdapter(this.f30326b);
        RecyclerView rvPrice2 = (RecyclerView) m9667a(C5205R.C5207id.rvPrice);
        Intrinsics.checkExpressionValueIsNotNull(rvPrice2, "rvPrice");
        rvPrice2.setLayoutManager(new LinearLayoutManager(this.context, 0, false));
        ((RecyclerView) m9667a(C5205R.C5207id.rvPrice)).addItemDecoration(fVar2);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        FloorLabelAdapter hVar = this.f30325a;
        if (hVar != null) {
            T data = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            hVar.replaceAll(((FloorListModel) data).getServing());
        }
        FloorLabelAdapter hVar2 = this.f30326b;
        if (hVar2 != null) {
            T data2 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            hVar2.replaceAll(((FloorListModel) data2).getServing_money());
        }
        Context context = this.context;
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        ImageLoaderUtils.m11497g(context, ((FloorListModel) data3).getCover(), (ImageView) m9667a(C5205R.C5207id.ivCover));
        TextView tvTitle = (TextView) m9667a(C5205R.C5207id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        tvTitle.setText(((FloorListModel) data4).getTitle());
        T data5 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data5, "data");
        String people = ((FloorListModel) data5).getPeople();
        Intrinsics.checkExpressionValueIsNotNull(people, "data.people");
        boolean z = true;
        if (people.length() == 0) {
            TextView tvPerson = (TextView) m9667a(C5205R.C5207id.tvPerson);
            Intrinsics.checkExpressionValueIsNotNull(tvPerson, "tvPerson");
            tvPerson.setVisibility(8);
        } else {
            TextView tvPerson2 = (TextView) m9667a(C5205R.C5207id.tvPerson);
            Intrinsics.checkExpressionValueIsNotNull(tvPerson2, "tvPerson");
            T data6 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data6, "data");
            tvPerson2.setText(((FloorListModel) data6).getPeople());
        }
        T data7 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data7, "data");
        String age = ((FloorListModel) data7).getAge();
        Intrinsics.checkExpressionValueIsNotNull(age, "data.age");
        if (age.length() != 0) {
            z = false;
        }
        if (z) {
            TextView tvAge = (TextView) m9667a(C5205R.C5207id.tvAge);
            Intrinsics.checkExpressionValueIsNotNull(tvAge, "tvAge");
            tvAge.setVisibility(8);
        } else {
            TextView tvAge2 = (TextView) m9667a(C5205R.C5207id.tvAge);
            Intrinsics.checkExpressionValueIsNotNull(tvAge2, "tvAge");
            T data8 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data8, "data");
            tvAge2.setText(((FloorListModel) data8).getAge());
        }
        TextView tvAddress = (TextView) m9667a(C5205R.C5207id.tvAddress);
        Intrinsics.checkExpressionValueIsNotNull(tvAddress, "tvAddress");
        StringBuilder sb = new StringBuilder();
        T data9 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data9, "data");
        sb.append(((FloorListModel) data9).getProvince());
        T data10 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data10, "data");
        sb.append(((FloorListModel) data10).getCity());
        tvAddress.setText(sb.toString());
        TextView tvHeartNum = (TextView) m9667a(C5205R.C5207id.tvHeartNum);
        Intrinsics.checkExpressionValueIsNotNull(tvHeartNum, "tvHeartNum");
        T data11 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data11, "data");
        tvHeartNum.setText(String.valueOf(((FloorListModel) data11).getLike_count()));
        TextView tvPublishTime = (TextView) m9667a(C5205R.C5207id.tvPublishTime);
        Intrinsics.checkExpressionValueIsNotNull(tvPublishTime, "tvPublishTime");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("发布时间：");
        T data12 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data12, "data");
        sb2.append(((FloorListModel) data12).getCreated_at());
        tvPublishTime.setText(sb2.toString());
    }
}
