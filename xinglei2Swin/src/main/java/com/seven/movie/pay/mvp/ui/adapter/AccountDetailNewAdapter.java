package com.seven.movie.pay.mvp.ui.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.pay.bean.rep.AccountDetailp;
import com.seven.movie.commonservice.pay.bean.rep.AccountRecordDetailp;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.entity.req.MultiTypePayData;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.cli.HelpFormatter;
import org.slf4j.Marker;

public class AccountDetailNewAdapter extends Adapter<ViewHolder> {
    private Context mContext;
    private List<MultiTypePayData> mTypePayDataList;

    static class ContentVH extends ViewHolder {
        LinearLayout llLine;
        TextView tvContent;
        TextView tvMoney;
        TextView tvName;
        TextView tvOrder;
        TextView tvTime;

        public ContentVH(View view) {
            super(view);
            view.setTag(Boolean.valueOf(false));
            this.tvName = (TextView) view.findViewById(R.id.tv_name);
            this.tvMoney = (TextView) view.findViewById(R.id.tv_money);
            this.tvTime = (TextView) view.findViewById(R.id.tv_time);
            this.tvOrder = (TextView) view.findViewById(R.id.tv_order);
            this.tvContent = (TextView) view.findViewById(R.id.tv_content);
            this.llLine = (LinearLayout) view.findViewById(R.id.ll_line);
        }

        public void bindData(Context context, MultiTypePayData multiTypePayData) {
            if (multiTypePayData.getData() instanceof AccountRecordDetailp) {
                AccountRecordDetailp accountRecordDetailp = (AccountRecordDetailp) multiTypePayData.getData();
                this.tvName.setText(StringUtils.emptyString(accountRecordDetailp.getIncomeFrom()));
                this.tvMoney.setTextColor(ContextCompat.getColor(context, accountRecordDetailp.getIncomeType() == (byte) 1 ? R.color.red : R.color.text_title));
                context = this.tvMoney;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(accountRecordDetailp.getIncomeType() == (byte) 1 ? Marker.ANY_NON_NULL_MARKER : HelpFormatter.DEFAULT_OPT_PREFIX);
                stringBuilder.append(accountRecordDetailp.getRealTradeAmount());
                context.setText(stringBuilder.toString());
                this.tvTime.setText(StringUtils.emptyString(accountRecordDetailp.getGmtCreate()));
                int i = 8;
                this.tvOrder.setVisibility(TextUtils.isEmpty(accountRecordDetailp.getOrderId()) ? 8 : 0);
                context = this.tvOrder;
                stringBuilder = new StringBuilder();
                stringBuilder.append("订单ID:");
                stringBuilder.append(StringUtils.emptyString(accountRecordDetailp.getOrderId()));
                context.setText(stringBuilder.toString());
                this.llLine.setVisibility(accountRecordDetailp.isShowLine() ? 0 : 4);
                context = this.tvContent;
                if (!TextUtils.isEmpty(accountRecordDetailp.getContent())) {
                    i = 0;
                }
                context.setVisibility(i);
                this.tvContent.setText(StringUtils.emptyString(accountRecordDetailp.getContent()));
            }
        }
    }

    static class TitleVH extends ViewHolder {
        TextView mTvDate;
        TextView tvTotalIncome;
        TextView tvTotalOut;

        public TitleVH(View view) {
            super(view);
            this.mTvDate = (TextView) view.findViewById(R.id.tv_date);
            this.tvTotalIncome = (TextView) view.findViewById(R.id.tv_total_income);
            this.tvTotalOut = (TextView) view.findViewById(R.id.tv_total_out);
            view.setTag(Boolean.valueOf(true));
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

    public AccountDetailNewAdapter(Context context) {
        this.mContext = context;
    }

    public void setData(List<MultiTypePayData> list) {
        this.mTypePayDataList = new ArrayList();
        this.mTypePayDataList.addAll(list);
        notifyDataSetChanged();
    }

    public void addData(List<MultiTypePayData> list) {
        if (list == null) {
            return;
        }
        if (list.size() != 0) {
            if (this.mTypePayDataList == null) {
                this.mTypePayDataList = new ArrayList();
            }
            this.mTypePayDataList.addAll(list);
            notifyDataSetChanged();
        }
    }

    @NonNull
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new ContentVH(LayoutInflater.from(this.mContext).inflate(R.layout.item_account_detail, viewGroup, false));
        }
        return new TitleVH(LayoutInflater.from(this.mContext).inflate(R.layout.item_title, viewGroup, false));
    }

    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {
        if (viewHolder instanceof TitleVH) {
            ((TitleVH) viewHolder).bindData((MultiTypePayData) this.mTypePayDataList.get(i));
        } else if (viewHolder instanceof ContentVH) {
            ((ContentVH) viewHolder).bindData(this.mContext, (MultiTypePayData) this.mTypePayDataList.get(i));
        }
    }

    public int getItemCount() {
        List list = this.mTypePayDataList;
        return list != null ? list.size() : 0;
    }

    public int getItemViewType(int i) {
        return ((MultiTypePayData) this.mTypePayDataList.get(i)).getPosterType();
    }

    public int getDataListSize() {
        List list = this.mTypePayDataList;
        return list != null ? list.size() : 0;
    }

    public void clearData() {
        List list = this.mTypePayDataList;
        if (list != null) {
            list.clear();
            notifyDataSetChanged();
        }
    }

    public boolean isExistMonth(int i) {
        List list = this.mTypePayDataList;
        if (list != null) {
            if (list.size() != 0) {
                int i2 = 0;
                while (i2 < this.mTypePayDataList.size()) {
                    if (((MultiTypePayData) this.mTypePayDataList.get(i2)).getPosterType() == 11 && ((AccountDetailp) ((MultiTypePayData) this.mTypePayDataList.get(i2)).getData()).getMonthInt() == i) {
                        return true;
                    }
                    i2++;
                }
            }
        }
        return false;
    }
}
