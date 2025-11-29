package com.seven.movie.user.mvp.adapter;

import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.user.bean.OrderPaymentp;
import com.seven.movie.user.C5753R;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/user/mvp/adapter/FeedBackOrderAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/user/bean/OrderPaymentp;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "status", "", "convert", "", "holder", "data", "getStatus", "", "setStatus", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class FeedBackOrderAdapter extends HLWBaseAdapter<OrderPaymentp, HLWBaseViewHolder> {
    private int status = 40001;

    private final String getStatus(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "待审核" : "超时" : "关闭" : "取消" : "已完成" : "进行中";
    }

    public final void setStatus(int i) {
    }

    public FeedBackOrderAdapter() {
        super(C5753R.C5760layout.item_feed_back_order);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable OrderPaymentp orderPaymentp) {
        String str;
        String str2;
        String str3;
        if (hLWBaseViewHolder != null) {
            int i = C5753R.C5758id.tv_name;
            if (orderPaymentp == null || (str3 = orderPaymentp.getSkuName()) == null) {
                str3 = "";
            }
            hLWBaseViewHolder.setText(i, str3);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C5753R.C5758id.tv_money, orderPaymentp != null ? orderPaymentp.getRealTradeAmount() : null);
        }
        if (hLWBaseViewHolder != null) {
            int i2 = C5753R.C5758id.tv_time;
            if (orderPaymentp == null || (str2 = orderPaymentp.getCreateTime()) == null) {
                str2 = "";
            }
            hLWBaseViewHolder.setText(i2, str2);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(C5753R.C5758id.tv_status, false);
        }
        if (hLWBaseViewHolder != null) {
            int i3 = C5753R.C5758id.tv_order;
            StringBuilder sb = new StringBuilder();
            sb.append("订单ID:");
            if (orderPaymentp == null || (str = orderPaymentp.getId()) == null) {
                str = "";
            }
            sb.append(str);
            hLWBaseViewHolder.setText(i3, sb.toString());
        }
    }
}
