package com.seven.movie.live.mvp.p091ui.adapter;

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
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.live.C4675R;
import com.seven.movie.live.mvp.model.entity.rep.LiveDepositConfigResponse;
import com.seven.movie.live.mvp.p091ui.adapter.ChargeItemAdapter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.seven.movie.live.mvp.ui.adapter.ChargeItemAdapter */
/* loaded from: classes13.dex */
public class ChargeItemAdapter extends RecyclerView.Adapter<ViewHolder> {
    int chooseIndex = 0;
    String coinName = "";
    List<LiveDepositConfigResponse.AmountListBean> data = new ArrayList();
    public LinearLayout oldChoose;

    /* renamed from: com.seven.movie.live.mvp.ui.adapter.ChargeItemAdapter$ViewHolder_ViewBinding */
    /* loaded from: classes13.dex */
    public class ViewHolder_ViewBinding implements Unbinder {
        private ViewHolder target;

        @UiThread
        public ViewHolder_ViewBinding(ViewHolder viewHolder, View view) {
            this.target = viewHolder;
            viewHolder.layoutFrame = (LinearLayout) Utils.findRequiredViewAsType(view, C4675R.C4680id.layout_frame, "field 'layoutFrame'", LinearLayout.class);
            viewHolder.textCoin = (TextView) Utils.findRequiredViewAsType(view, C4675R.C4680id.text_coin, "field 'textCoin'", TextView.class);
            viewHolder.textMoney = (TextView) Utils.findRequiredViewAsType(view, C4675R.C4680id.text_money, "field 'textMoney'", TextView.class);
        }

        @Override // butterknife.Unbinder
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

    public void setData(List<LiveDepositConfigResponse.AmountListBean> list) {
        this.data = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C4675R.C4682layout.charge_item_frame, viewGroup, false));
    }

    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {
        LiveDepositConfigResponse.AmountListBean amountListBean = this.data.get(i);
        TextView textView = viewHolder.textCoin;
        textView.setText(amountListBean.getCoin() + this.coinName);
        TextView textView2 = viewHolder.textMoney;
        textView2.setText("¥" + (amountListBean.getAmount() / 100));
        if (this.chooseIndex == i) {
            viewHolder.layoutFrame.setBackground(DrawableCompat.wrap(ContextCompat.getDrawable(viewHolder.layoutFrame.getContext(), C4675R.C4679drawable.radius_4_yellow)));
            TextView textView3 = viewHolder.textCoin;
            textView3.setTextColor(ContextCompat.getColor(textView3.getContext(), C4675R.C4678color.theme));
            viewHolder.textMoney.setTextColor(ContextCompat.getColor(viewHolder.textCoin.getContext(), C4675R.C4678color.theme));
            return;
        }
        viewHolder.layoutFrame.setBackground(DrawableCompat.wrap(ContextCompat.getDrawable(viewHolder.layoutFrame.getContext(), C4675R.C4679drawable.radius_4_999)));
        TextView textView4 = viewHolder.textCoin;
        textView4.setTextColor(ContextCompat.getColor(textView4.getContext(), C4675R.C4678color.text_9f));
        viewHolder.textMoney.setTextColor(ContextCompat.getColor(viewHolder.textCoin.getContext(), C4675R.C4678color.text_9f));
    }

    public LiveDepositConfigResponse.AmountListBean getChooseIndex() {
        return this.data.get(this.chooseIndex);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    public void setCoinName(String str) {
        this.coinName = str;
    }

    /* renamed from: com.seven.movie.live.mvp.ui.adapter.ChargeItemAdapter$ViewHolder */
    /* loaded from: classes13.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(2131428167)
        LinearLayout layoutFrame;
        @BindView(2131428953)
        TextView textCoin;
        @BindView(2131428960)
        TextView textMoney;

        ViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.live.mvp.ui.adapter.-$$Lambda$ChargeItemAdapter$ViewHolder$JQddKTw_AaL1zQ8f7FhBDrtwwNY
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ChargeItemAdapter.ViewHolder.this.lambda$new$0$ChargeItemAdapter$ViewHolder(view2);
                }
            });
        }

        public /* synthetic */ void lambda$new$0$ChargeItemAdapter$ViewHolder(View view) {
            int max = Math.max(0, getAdapterPosition());
            ChargeItemAdapter chargeItemAdapter = ChargeItemAdapter.this;
            if (chargeItemAdapter.chooseIndex != max) {
                chargeItemAdapter.chooseIndex = max;
                chargeItemAdapter.notifyDataSetChanged();
            }
        }
    }
}
