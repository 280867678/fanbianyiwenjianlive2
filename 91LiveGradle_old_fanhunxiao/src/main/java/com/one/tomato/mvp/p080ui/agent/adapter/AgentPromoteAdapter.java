package com.one.tomato.mvp.p080ui.agent.adapter;

import android.content.Context;
import android.support.p005v7.widget.RecyclerView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.AgentPromoteRecordBean;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.totfq.liverr.R;

/* renamed from: com.one.tomato.mvp.ui.agent.adapter.AgentPromoteAdapter */
/* compiled from: AgentPromoteAdapter.kt */
public final class AgentPromoteAdapter extends BaseRecyclerViewAdapter<AgentPromoteRecordBean> {
    public AgentPromoteAdapter(Context context, RecyclerView recyclerView) {
        super(context, R.layout.item_agent_promote_record, recyclerView);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, AgentPromoteRecordBean agentPromoteRecordBean) {
        String str;
        String str2;
        super.convert(baseViewHolder, (Object) agentPromoteRecordBean);
        Double d = null;
        TextView textView = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.text_name) : null;
        TextView textView2 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.text_time) : null;
        TextView textView3 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.text_promote_income) : null;
        TextView textView4 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.text_promote_income_2) : null;
        if (textView != null) {
            if (agentPromoteRecordBean == null || (str2 = agentPromoteRecordBean.getMemberName()) == null) {
                str2 = "";
            }
            textView.setText(str2);
        }
        if (textView2 != null) {
            if (agentPromoteRecordBean == null || (str = agentPromoteRecordBean.getMemberCreateTime()) == null) {
                str = "";
            }
            textView2.setText(str);
        }
        if (textView3 != null) {
            textView3.setText(String.valueOf(agentPromoteRecordBean != null ? Double.valueOf(agentPromoteRecordBean.getEarnAmount()) : null));
        }
        if (textView4 != null) {
            if (agentPromoteRecordBean != null) {
                d = Double.valueOf(agentPromoteRecordBean.getEarnLevelAmount());
            }
            textView4.setText(String.valueOf(d));
        }
    }
}
