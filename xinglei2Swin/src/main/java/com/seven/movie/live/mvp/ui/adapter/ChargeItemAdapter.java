package com.seven.movie.live.mvp.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.live.R$color;
import com.seven.movie.live.R$drawable;
import com.seven.movie.live.R$id;
import com.seven.movie.live.R$layout;
import com.seven.movie.live.mvp.model.entity.rep.LiveDepositConfigResponse.AmountListBean;
import java.util.ArrayList;
import java.util.List;

public class ChargeItemAdapter extends Adapter<ViewHolder> {
    int chooseIndex = 0;
    String coinName = "";
    List<AmountListBean> data = new ArrayList();
    public LinearLayout oldChoose;

    public class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @BindView(2131428167)
        LinearLayout layoutFrame;
        @BindView(2131428953)
        TextView textCoin;
        @BindView(2131428960)
        TextView textMoney;

        ViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
            view.setOnClickListener(new -$$Lambda$ChargeItemAdapter$ViewHolder$JQddKTw_AaL1zQ8f7FhBDrtwwNY());
        }

        public /* synthetic */ void lambda$new$0$ChargeItemAdapter$ViewHolder(View view) {
            view = Math.max(0, getAdapterPosition());
            Adapter adapter = ChargeItemAdapter.this;
            if (adapter.chooseIndex != view) {
                adapter.chooseIndex = view;
                adapter.notifyDataSetChanged();
            }
        }
    }

    public class ViewHolder_ViewBinding implements Unbinder {
        private ViewHolder target;

        @UiThread
        public ViewHolder_ViewBinding(ViewHolder viewHolder, View view) {
            this.target = viewHolder;
            viewHolder.layoutFrame = (LinearLayout) Utils.findRequiredViewAsType(view, R$id.layout_frame, "field 'layoutFrame'", LinearLayout.class);
            viewHolder.textCoin = (TextView) Utils.findRequiredViewAsType(view, R$id.text_coin, "field 'textCoin'", TextView.class);
            viewHolder.textMoney = (TextView) Utils.findRequiredViewAsType(view, R$id.text_money, "field 'textMoney'", TextView.class);
        }

        @CallSuper
        public void unbind() {
            ViewHolder viewHolder = this.target;
            if (viewHolder != null) {
                this.target = null;
                viewHolder.layoutFrame = null;
                viewHolder.textCoin = null;
                viewHolder.textMoney = null;
                return;
            }
            throw new IllegalStateException("Bindings already cleared.");
        }
    }

    public void setData(List<AmountListBean> list) {
        this.data = list;
        notifyDataSetChanged();
    }

    @NonNull
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.charge_item_frame, viewGroup, false));
    }

    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {
        AmountListBean amountListBean = (AmountListBean) this.data.get(i);
        TextView textView = viewHolder.textCoin;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(amountListBean.getCoin());
        stringBuilder.append(this.coinName);
        textView.setText(stringBuilder.toString());
        textView = viewHolder.textMoney;
        stringBuilder = new StringBuilder();
        stringBuilder.append("¥");
        stringBuilder.append(amountListBean.getAmount() / 100);
        textView.setText(stringBuilder.toString());
        if (this.chooseIndex == i) {
            viewHolder.layoutFrame.setBackground(DrawableCompat.wrap(ContextCompat.getDrawable(viewHolder.layoutFrame.getContext(), R$drawable.radius_4_yellow)));
            i = viewHolder.textCoin;
            i.setTextColor(ContextCompat.getColor(i.getContext(), R$color.theme));
            viewHolder.textMoney.setTextColor(ContextCompat.getColor(viewHolder.textCoin.getContext(), R$color.theme));
            return;
        }
        viewHolder.layoutFrame.setBackground(DrawableCompat.wrap(ContextCompat.getDrawable(viewHolder.layoutFrame.getContext(), R$drawable.radius_4_999)));
        i = viewHolder.textCoin;
        i.setTextColor(ContextCompat.getColor(i.getContext(), R$color.text_9f));
        viewHolder.textMoney.setTextColor(ContextCompat.getColor(viewHolder.textCoin.getContext(), R$color.text_9f));
    }

    public AmountListBean getChooseIndex() {
        return (AmountListBean) this.data.get(this.chooseIndex);
    }

    public int getItemCount() {
        return this.data.size();
    }

    public void setCoinName(String str) {
        this.coinName = str;
    }
}
