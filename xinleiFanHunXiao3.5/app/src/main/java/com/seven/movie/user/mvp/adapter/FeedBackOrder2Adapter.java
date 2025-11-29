package com.seven.movie.user.mvp.adapter;

import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.pay.bean.req.FeedBackOrderInfo;
import com.seven.movie.user.C5753R;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0006H\u0002J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0013"}, m104d2 = {"Lcom/seven/movie/user/mvp/adapter/FeedBackOrder2Adapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/pay/bean/req/FeedBackOrderInfo;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "type", "", "getType", "()I", "setType", "(I)V", "convert", "", "holder", "data", "getStatus", "", "status", "getStatusColor", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class FeedBackOrder2Adapter extends HLWBaseAdapter<FeedBackOrderInfo, HLWBaseViewHolder> {
    private int type;

    private final String getStatus(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "" : "处理中" : "失败" : "成功";
    }

    public FeedBackOrder2Adapter() {
        super(C5753R.C5760layout.item_feed_back_order);
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable FeedBackOrderInfo feedBackOrderInfo) {
        String str;
        String str2 = null;
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C5753R.C5758id.tv_name, feedBackOrderInfo != null ? feedBackOrderInfo.getName() : null);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C5753R.C5758id.tv_money, feedBackOrderInfo != null ? feedBackOrderInfo.getOrderAmount() : null);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C5753R.C5758id.tv_time, feedBackOrderInfo != null ? feedBackOrderInfo.getOrderTime() : null);
        }
        int i = this.type;
        if (i != 90001 && i != 90002) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(C5753R.C5758id.tv_order, true);
            }
            if (hLWBaseViewHolder != null) {
                int i2 = C5753R.C5758id.tv_order;
                StringBuilder sb = new StringBuilder();
                sb.append("订单ID：");
                if (feedBackOrderInfo != null) {
                    str2 = feedBackOrderInfo.getOrderId();
                }
                sb.append(str2);
                hLWBaseViewHolder.setText(i2, sb.toString());
            }
        } else if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(C5753R.C5758id.tv_order, false);
        }
        if (hLWBaseViewHolder != null) {
            int i3 = C5753R.C5758id.tv_status;
            if (feedBackOrderInfo == null || (str = feedBackOrderInfo.getOrderStatus()) == null) {
                str = "";
            }
            hLWBaseViewHolder.setText(i3, str);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setTextColor(C5753R.C5758id.tv_status, ContextCompat.getColor(this.mContext, getStatusColor(feedBackOrderInfo != null ? feedBackOrderInfo.getOrderStatusInt() : C5753R.C5756color.color_333)));
        }
    }

    public final int getStatusColor(int i) {
        if (i == 1) {
            return C5753R.C5756color.color_pass;
        }
        if (i == 2) {
            return C5753R.C5756color.red;
        }
        if (i != 3) {
            return C5753R.C5756color.color_333;
        }
        return C5753R.C5756color.color_333;
    }
}
