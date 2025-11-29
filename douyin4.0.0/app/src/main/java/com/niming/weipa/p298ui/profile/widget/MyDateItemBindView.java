package com.niming.weipa.p298ui.profile.widget;

import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.chad.library.adapter.base.binder.QuickItemBinder;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.framework.p291a.C5132b;
import com.niming.weipa.model.MyFloorListModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.utils.CommonExt;
import com.wechat.gogogo_0423.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MyDateItemBindView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J(\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0016J\u000e\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/MyDateItemBindView;", "Lcom/chad/library/adapter/base/binder/QuickItemBinder;", "Lcom/niming/weipa/model/MyFloorListModel;", "()V", "itemClick", "Lcom/niming/weipa/ui/profile/widget/MyDateItemBindView$OnItemClickListener;", "convert", "", "holder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "getLayoutId", "", "onChildClick", "view", "Landroid/view/View;", "position", "setOnItemClickListener", "onItemClickListener", "OnItemClickListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.h  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class MyDateItemBindView extends QuickItemBinder<MyFloorListModel> {

    /* renamed from: a */
    private AbstractC6159a f31630a;

    /* compiled from: MyDateItemBindView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/MyDateItemBindView$OnItemClickListener;", "", "onDeleteClick", "", "data", "Lcom/niming/weipa/model/MyFloorListModel;", "position", "", "onEditClick", "onSwitchStateClick", "onViewClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.h$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6159a {
        /* renamed from: a */
        void mo7871a(@NotNull MyFloorListModel myFloorListModel, int i);

        /* renamed from: b */
        void mo7870b(@NotNull MyFloorListModel myFloorListModel, int i);

        /* renamed from: c */
        void mo7869c(@NotNull MyFloorListModel myFloorListModel, int i);

        /* renamed from: d */
        void mo7868d(@NotNull MyFloorListModel myFloorListModel, int i);
    }

    @Override // com.chad.library.adapter.base.binder.QuickItemBinder
    /* renamed from: h */
    public int mo6120h() {
        return R.layout.item_view_my_date;
    }

    public MyDateItemBindView() {
        m27150a(R.id.btnDelete);
        m27150a(R.id.btnEditInfo);
        m27150a(R.id.viewBg);
        m27150a(R.id.btnState);
    }

    /* renamed from: a */
    public void mo6125a(@NotNull BaseViewHolder holder, @NotNull MyFloorListModel data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        LogUtils.m31413b("data = " + data.toString());
        TextView textView = (TextView) holder.getView(R.id.tvTime);
        TextView textView2 = (TextView) holder.getView(R.id.tvOrderState);
        ImageView imageView = (ImageView) holder.getView(R.id.ivFloorAvatar);
        TextView textView3 = (TextView) holder.getView(R.id.tvContent);
        TextView textView4 = (TextView) holder.getView(R.id.tvAddress);
        TextView textView5 = (TextView) holder.getView(R.id.tvAddress);
        TextView textView6 = (TextView) holder.getView(R.id.tvDeposit);
        TextView textView7 = (TextView) holder.getView(R.id.tvDiKou);
        Button button = (Button) holder.getView(R.id.btnEditInfo);
        Button button2 = (Button) holder.getView(R.id.btnDelete);
        Button button3 = (Button) holder.getView(R.id.btnState);
        if (TextUtils.isEmpty(data.getCreated_at())) {
            textView.setText("发布时间:未发布");
        } else {
            textView.setText("发布时间:" + data.getCreated_at());
        }
        textView3.setText(data.getTitle());
        if (data.getServing_money() == null || data.getServing_money().isEmpty()) {
            textView4.setText("不详");
        } else {
            List<String> serving_money = data.getServing_money();
            Intrinsics.checkExpressionValueIsNotNull(serving_money, "data.serving_money");
            Iterator<T> it = serving_money.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                while (it.hasNext()) {
                    next = ((String) next) + ' ' + ((String) it.next());
                }
                textView4.setText((CharSequence) next);
            } else {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
        }
        String province = data.getProvince();
        String city = data.getCity();
        if (TextUtils.isEmpty(province)) {
            textView5.setText(city);
        } else {
            textView5.setText(province + '.' + city);
        }
        if (data.getDecide_coins() == 0) {
            textView6.setText("未设置预约定金");
            textView7.setText("设置定金后用户才能预约");
        } else {
            textView6.setText("预约定金:" + data.getDecide_coins() + "钻石");
            textView7.setText("可在服务时抵扣" + data.getSub_money() + (char) 20803);
        }
        ImageLoaderUtils.m11506b(m27143d(), data.getCover(), imageView, SizeUtils.m30309a(6.0f));
        textView2.setText(data.getStatus_text());
        if (data.getCheck() == 2) {
            button.setVisibility(8);
            textView2.setTextColor(m27143d().getResources().getColor(R.color.color_red));
        } else if (data.getCheck() == 1) {
            button.setVisibility(0);
            textView2.setTextColor(m27143d().getResources().getColor(R.color.clearBlue));
        } else if (data.getCheck() == 0) {
            textView2.setTextColor(m27143d().getResources().getColor(R.color.clearBlue));
            button.setVisibility(8);
        } else if (data.getCheck() == -1) {
            button.setVisibility(0);
            textView2.setTextColor(m27143d().getResources().getColor(R.color.clearBlue));
        }
        if (CommonExt.m6550a().getIs_user_auth() == 1 && data.getCheck() == 1) {
            button3.setVisibility(0);
            if (data.getStatus() == 0) {
                button3.setText("打开");
            } else {
                button3.setText("关闭");
            }
        } else {
            button3.setVisibility(8);
        }
    }

    /* renamed from: a */
    public void mo6121c(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull MyFloorListModel data, int i) {
        AbstractC6159a aVar;
        AbstractC6159a aVar2;
        AbstractC6159a aVar3;
        AbstractC6159a aVar4;
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.mo6121c(holder, view, data, i);
        switch (view.getId()) {
            case R.id.btnDelete /* 2131296400 */:
                C5132b b = C5132b.m12191b();
                Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
                if (!b.m12190c() && (aVar = this.f31630a) != null) {
                    aVar.mo7869c(data, i);
                    return;
                }
                return;
            case R.id.btnEditInfo /* 2131296401 */:
                C5132b b2 = C5132b.m12191b();
                Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
                if (!b2.m12190c() && (aVar2 = this.f31630a) != null) {
                    aVar2.mo7870b(data, i);
                    return;
                }
                return;
            case R.id.btnState /* 2131296411 */:
                C5132b b3 = C5132b.m12191b();
                Intrinsics.checkExpressionValueIsNotNull(b3, "ClickUtils.getInstance()");
                if (!b3.m12190c() && (aVar3 = this.f31630a) != null) {
                    aVar3.mo7868d(data, i);
                    return;
                }
                return;
            case R.id.viewBg /* 2131297536 */:
                C5132b b4 = C5132b.m12191b();
                Intrinsics.checkExpressionValueIsNotNull(b4, "ClickUtils.getInstance()");
                if (!b4.m12190c() && (aVar4 = this.f31630a) != null) {
                    aVar4.mo7871a(data, i);
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    public final void m7872a(@NotNull AbstractC6159a onItemClickListener) {
        Intrinsics.checkParameterIsNotNull(onItemClickListener, "onItemClickListener");
        this.f31630a = onItemClickListener;
    }
}
