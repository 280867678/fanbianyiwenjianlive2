package com.niming.weipa.ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.t;
import com.niming.framework.base.BaseView;
import com.niming.weipa.R;
import com.niming.weipa.c.a;
import com.niming.weipa.model.FloorListModel;
import com.niming.weipa.ui.focus_on.adapter.h;
import com.niming.weipa.widget.f;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FloorItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0014J\b\u0010\u0014\u001a\u00020\u0012H\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/FloorItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/FloorListModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "labelAdapter", "Lcom/niming/weipa/ui/focus_on/adapter/FloorLabelAdapter;", "getLabelAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/FloorLabelAdapter;", "setLabelAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/FloorLabelAdapter;)V", "priceAdapter", "getPriceAdapter", "setPriceAdapter", "getViewRes", "", "initRecyclerView", "", "initView", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class FloorItemView extends BaseView<FloorListModel> {
    @Nullable
    private h o0;
    @Nullable
    private h p0;
    private HashMap q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloorItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    private final void b() {
        f fVar = new f(t.a(5.0f));
        fVar.b(false);
        fVar.d(false);
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.o0 = new h(context, true);
        RecyclerView rvLabel = (RecyclerView) a(R.id.rvLabel);
        Intrinsics.checkExpressionValueIsNotNull(rvLabel, "rvLabel");
        rvLabel.setAdapter(this.o0);
        RecyclerView rvLabel2 = (RecyclerView) a(R.id.rvLabel);
        Intrinsics.checkExpressionValueIsNotNull(rvLabel2, "rvLabel");
        rvLabel2.setLayoutManager(new LinearLayoutManager(this.context, 0, false));
        ((RecyclerView) a(R.id.rvLabel)).addItemDecoration(fVar);
        Context context2 = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        this.p0 = new h(context2, false);
        RecyclerView rvPrice = (RecyclerView) a(R.id.rvPrice);
        Intrinsics.checkExpressionValueIsNotNull(rvPrice, "rvPrice");
        rvPrice.setAdapter(this.p0);
        RecyclerView rvPrice2 = (RecyclerView) a(R.id.rvPrice);
        Intrinsics.checkExpressionValueIsNotNull(rvPrice2, "rvPrice");
        rvPrice2.setLayoutManager(new LinearLayoutManager(this.context, 0, false));
        ((RecyclerView) a(R.id.rvPrice)).addItemDecoration(fVar);
    }

    public View a(int i) {
        if (this.q0 == null) {
            this.q0 = new HashMap();
        }
        View view = (View) this.q0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.q0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.q0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final h getLabelAdapter() {
        return this.o0;
    }

    @Nullable
    public final h getPriceAdapter() {
        return this.p0;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.item_view_floor;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        b();
    }

    public final void setLabelAdapter(@Nullable h hVar) {
        this.o0 = hVar;
    }

    public final void setPriceAdapter(@Nullable h hVar) {
        this.p0 = hVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        h hVar = this.o0;
        if (hVar != null) {
            T data = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            hVar.replaceAll(((FloorListModel) data).getServing());
        }
        h hVar2 = this.p0;
        if (hVar2 != null) {
            T data2 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            hVar2.replaceAll(((FloorListModel) data2).getServing_money());
        }
        Context context = this.context;
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        a.e(context, ((FloorListModel) data3).getCover(), (ImageView) a(R.id.ivCover));
        TextView tvTitle = (TextView) a(R.id.tvTitle);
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
            TextView tvPerson = (TextView) a(R.id.tvPerson);
            Intrinsics.checkExpressionValueIsNotNull(tvPerson, "tvPerson");
            tvPerson.setVisibility(8);
        } else {
            TextView tvPerson2 = (TextView) a(R.id.tvPerson);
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
            TextView tvAge = (TextView) a(R.id.tvAge);
            Intrinsics.checkExpressionValueIsNotNull(tvAge, "tvAge");
            tvAge.setVisibility(8);
        } else {
            TextView tvAge2 = (TextView) a(R.id.tvAge);
            Intrinsics.checkExpressionValueIsNotNull(tvAge2, "tvAge");
            T data8 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data8, "data");
            tvAge2.setText(((FloorListModel) data8).getAge());
        }
        TextView tvAddress = (TextView) a(R.id.tvAddress);
        Intrinsics.checkExpressionValueIsNotNull(tvAddress, "tvAddress");
        StringBuilder sb = new StringBuilder();
        T data9 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data9, "data");
        sb.append(((FloorListModel) data9).getProvince());
        T data10 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data10, "data");
        sb.append(((FloorListModel) data10).getCity());
        tvAddress.setText(sb.toString());
        TextView tvHeartNum = (TextView) a(R.id.tvHeartNum);
        Intrinsics.checkExpressionValueIsNotNull(tvHeartNum, "tvHeartNum");
        T data11 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data11, "data");
        tvHeartNum.setText(String.valueOf(((FloorListModel) data11).getLike_count()));
        TextView tvPublishTime = (TextView) a(R.id.tvPublishTime);
        Intrinsics.checkExpressionValueIsNotNull(tvPublishTime, "tvPublishTime");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("发布时间：");
        T data12 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data12, "data");
        sb2.append(((FloorListModel) data12).getCreated_at());
        tvPublishTime.setText(sb2.toString());
    }
}
