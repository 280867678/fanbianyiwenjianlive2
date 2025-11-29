package com.hex.wanshiwu.v2.recharge;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.hex.entity.PayParam;
import com.hex.wanshiwu.base.BaseAdapter;

import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.recharge.ChargeItemAdapter */
/* loaded from: classes2.dex */
public class ChargeItemAdapter extends BaseAdapter<PayParam> {

    /* renamed from: d */
    public Context f32217d;

    /* renamed from: e */
    public OnChargeItemSelectListener f32218e;

    /* renamed from: com.hex.wanshiwu.v2.recharge.ChargeItemAdapter$OnChargeItemSelectListener */
    /* loaded from: classes2.dex */
    public interface OnChargeItemSelectListener {
        void onSelect(PayParam payParam);
    }

    public ChargeItemAdapter(Context context, OnChargeItemSelectListener onChargeItemSelectListener) {
        this.f32217d = context;
        this.f32218e = onChargeItemSelectListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public RecyclerView.ViewHolder mo8887b(ViewGroup viewGroup, int i) {
        return new RechargeTypeViewHolder(LayoutInflater.from(this.f32217d).inflate(R.layout.recharge_item, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.hex.wanshiwu.v2.recharge.ChargeItemAdapter$RechargeTypeViewHolder */
    /* loaded from: classes2.dex */
    public class RechargeTypeViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RechargeTypeView f32219a;

        public RechargeTypeViewHolder(@NonNull View view) {
            super(view);
            this.f32219a = (RechargeTypeView) view.findViewById(R.id.root);
        }

        /* renamed from: a */
        public void m9149a(final PayParam payParam) {
            this.f32219a.setRechargeTypeModel(payParam);
            this.f32219a.setSelected(payParam.isSelect);
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.d.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChargeItemAdapter.RechargeTypeViewHolder.this.m9148a(payParam, view);
                }
            });
        }

        /* renamed from: a */
        public /* synthetic */ void m9148a(PayParam payParam, View view) {
            List list = ChargeItemAdapter.this.f28536c;
            for (int i = 0; i < list.size(); i++) {
                if (((PayParam) list.get(i)).payid != payParam.payid) {
                    ((PayParam) list.get(i)).isSelect = false;
                } else {
                    payParam.isSelect = true;
                }
            }
            if (ChargeItemAdapter.this.f32218e != null) {
                ChargeItemAdapter.this.f32218e.onSelect(payParam);
            }
            ChargeItemAdapter.this.m37425e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public void mo8886b(RecyclerView.ViewHolder viewHolder, int i) {
        ((RechargeTypeViewHolder) viewHolder).m9149a(m14972f().get(i));
    }
}
