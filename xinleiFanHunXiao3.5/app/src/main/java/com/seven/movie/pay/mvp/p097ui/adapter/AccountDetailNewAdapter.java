package com.seven.movie.pay.mvp.p097ui.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.pay.bean.rep.AccountDetailp;
import com.seven.movie.commonservice.pay.bean.rep.AccountRecordDetailp;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.model.entity.req.MultiTypePayData;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.cli.HelpFormatter;
import org.slf4j.Marker;

/* renamed from: com.seven.movie.pay.mvp.ui.adapter.AccountDetailNewAdapter */
/* loaded from: classes2.dex */
public class AccountDetailNewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private Context mContext;
    private List<MultiTypePayData> mTypePayDataList;

    public AccountDetailNewAdapter(Context context) {
        this.mContext = context;
    }

    public void setData(List<MultiTypePayData> list) {
        this.mTypePayDataList = new ArrayList();
        this.mTypePayDataList.addAll(list);
        notifyDataSetChanged();
    }

    public void addData(List<MultiTypePayData> list) {
        if (list != null && list.size() != 0) {
            if (this.mTypePayDataList == null) {
                this.mTypePayDataList = new ArrayList();
            }
            this.mTypePayDataList.addAll(list);
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new ContentVH(LayoutInflater.from(this.mContext).inflate(C5080R.C5087layout.item_account_detail, viewGroup, false));
        }
        return new TitleVH(LayoutInflater.from(this.mContext).inflate(C5080R.C5087layout.item_title, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof TitleVH) {
            ((TitleVH) viewHolder).bindData(this.mTypePayDataList.get(i));
        } else if (viewHolder instanceof ContentVH) {
            ((ContentVH) viewHolder).bindData(this.mContext, this.mTypePayDataList.get(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<MultiTypePayData> list = this.mTypePayDataList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.mTypePayDataList.get(i).getPosterType();
    }

    public int getDataListSize() {
        List<MultiTypePayData> list = this.mTypePayDataList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void clearData() {
        List<MultiTypePayData> list = this.mTypePayDataList;
        if (list != null) {
            list.clear();
            notifyDataSetChanged();
        }
    }

    /* renamed from: com.seven.movie.pay.mvp.ui.adapter.AccountDetailNewAdapter$TitleVH */
    /* loaded from: classes2.dex */
    static class TitleVH extends RecyclerView.ViewHolder {
        TextView mTvDate;
        TextView tvTotalIncome;
        TextView tvTotalOut;

        public TitleVH(View view) {
            super(view);
            this.mTvDate = (TextView) view.findViewById(C5080R.C5085id.tv_date);
            this.tvTotalIncome = (TextView) view.findViewById(C5080R.C5085id.tv_total_income);
            this.tvTotalOut = (TextView) view.findViewById(C5080R.C5085id.tv_total_out);
            view.setTag(true);
        }

        public void bindData(MultiTypePayData multiTypePayData) {
            if (multiTypePayData.getData() instanceof AccountDetailp) {
                AccountDetailp accountDetailp = (AccountDetailp) multiTypePayData.getData();
                this.mTvDate.setText(StringUtils.emptyString(accountDetailp.getMonth()));
                this.tvTotalIncome.setText(accountDetailp.getRealTotalIn());
                this.tvTotalOut.setText(accountDetailp.getRealTotalOut());
            }
        }
    }

    /* renamed from: com.seven.movie.pay.mvp.ui.adapter.AccountDetailNewAdapter$ContentVH */
    /* loaded from: classes2.dex */
    static class ContentVH extends RecyclerView.ViewHolder {
        LinearLayout llLine;
        TextView tvContent;
        TextView tvMoney;
        TextView tvName;
        TextView tvOrder;
        TextView tvTime;

        public ContentVH(View view) {
            super(view);
            view.setTag(false);
            this.tvName = (TextView) view.findViewById(C5080R.C5085id.tv_name);
            this.tvMoney = (TextView) view.findViewById(C5080R.C5085id.tv_money);
            this.tvTime = (TextView) view.findViewById(C5080R.C5085id.tv_time);
            this.tvOrder = (TextView) view.findViewById(C5080R.C5085id.tv_order);
            this.tvContent = (TextView) view.findViewById(C5080R.C5085id.tv_content);
            this.llLine = (LinearLayout) view.findViewById(C5080R.C5085id.ll_line);
        }

        public void bindData(Context context, MultiTypePayData multiTypePayData) {
            if (multiTypePayData.getData() instanceof AccountRecordDetailp) {
                AccountRecordDetailp accountRecordDetailp = (AccountRecordDetailp) multiTypePayData.getData();
                this.tvName.setText(StringUtils.emptyString(accountRecordDetailp.getIncomeFrom()));
                this.tvMoney.setTextColor(ContextCompat.getColor(context, accountRecordDetailp.getIncomeType() == 1 ? C5080R.C5083color.red : C5080R.C5083color.text_title));
                TextView textView = this.tvMoney;
                StringBuilder sb = new StringBuilder();
                sb.append(accountRecordDetailp.getIncomeType() == 1 ? Marker.ANY_NON_NULL_MARKER : HelpFormatter.DEFAULT_OPT_PREFIX);
                sb.append(accountRecordDetailp.getRealTradeAmount());
                textView.setText(sb.toString());
                this.tvTime.setText(StringUtils.emptyString(accountRecordDetailp.getGmtCreate()));
                int i = 8;
                this.tvOrder.setVisibility(TextUtils.isEmpty(accountRecordDetailp.getOrderId()) ? 8 : 0);
                TextView textView2 = this.tvOrder;
                textView2.setText("订单ID:" + StringUtils.emptyString(accountRecordDetailp.getOrderId()));
                this.llLine.setVisibility(accountRecordDetailp.isShowLine() ? 0 : 4);
                TextView textView3 = this.tvContent;
                if (!TextUtils.isEmpty(accountRecordDetailp.getContent())) {
                    i = 0;
                }
                textView3.setVisibility(i);
                this.tvContent.setText(StringUtils.emptyString(accountRecordDetailp.getContent()));
            }
        }
    }

    public boolean isExistMonth(int i) {
        List<MultiTypePayData> list = this.mTypePayDataList;
        if (!(list == null || list.size() == 0)) {
            for (int i2 = 0; i2 < this.mTypePayDataList.size(); i2++) {
                if (this.mTypePayDataList.get(i2).getPosterType() == 11 && ((AccountDetailp) this.mTypePayDataList.get(i2).getData()).getMonthInt() == i) {
                    return true;
                }
            }
        }
        return false;
    }
}
