package com.seven.movie.agent.mvp.adapter;

import com.seven.movie.agent.C3715R;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.pay.bean.rep.AgentIncomeDetailp;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/agent/mvp/adapter/AgentIncomeAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/pay/bean/rep/AgentIncomeDetailp;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "incomep", "module_agent_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes9.dex */
public final class AgentIncomeAdapter extends HLWBaseAdapter<AgentIncomeDetailp, HLWBaseViewHolder> {
    public AgentIncomeAdapter() {
        super(C3715R.C3722layout.item_agent_income);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable AgentIncomeDetailp agentIncomeDetailp) {
        String str;
        String str2;
        String str3;
        if (hLWBaseViewHolder != null) {
            int i = C3715R.C3720id.tv_time;
            if (agentIncomeDetailp == null || (str3 = agentIncomeDetailp.getDate()) == null) {
                str3 = "";
            }
            hLWBaseViewHolder.setText(i, str3);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C3715R.C3720id.tv_subordinate_num, String.valueOf(agentIncomeDetailp != null ? Integer.valueOf(agentIncomeDetailp.getPersonNum()) : null));
        }
        if (hLWBaseViewHolder != null) {
            int i2 = C3715R.C3720id.tv_total_income;
            if (agentIncomeDetailp == null || (str2 = agentIncomeDetailp.getSettlement()) == null) {
                str2 = "";
            }
            hLWBaseViewHolder.setText(i2, str2);
        }
        if (hLWBaseViewHolder != null) {
            int i3 = C3715R.C3720id.tv_income;
            if (agentIncomeDetailp == null || (str = agentIncomeDetailp.getIncome()) == null) {
                str = "";
            }
            hLWBaseViewHolder.setText(i3, str);
        }
    }
}
