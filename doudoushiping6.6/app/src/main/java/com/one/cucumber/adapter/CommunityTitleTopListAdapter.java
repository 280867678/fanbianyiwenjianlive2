package com.one.cucumber.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.TopicBean;
import com.one.cucumber.p292ui.mine.TopicListActivity;
import com.one.cucumber.p292ui.topic.TopicDetailsActivity;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class CommunityTitleTopListAdapter extends RecyclerView.Adapter<C8687a> implements View.OnClickListener {

    /* renamed from: a */
    private ArrayList<TopicBean> f28119a = new ArrayList<>();

    /* renamed from: b */
    private Context f28120b;

    /* renamed from: c */
    private AbstractC8688b f28121c;

    /* renamed from: com.one.cucumber.adapter.CommunityTitleTopListAdapter$b */
    /* loaded from: classes4.dex */
    public interface AbstractC8688b {
        /* renamed from: a */
        void m41893a(TopicBean topicBean, int i);
    }

    public CommunityTitleTopListAdapter(Context context) {
        this.f28120b = context;
    }

    /* renamed from: a */
    public void m41894a(ArrayList<TopicBean> arrayList) {
        this.f28119a = arrayList;
        notifyDataSetChanged();
    }

    @AbstractC0208af
    /* renamed from: a */
    public C8687a onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_title_topic_list, viewGroup, false);
        inflate.setOnClickListener(this);
        return new C8687a(inflate);
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af C8687a aVar, @SuppressLint({"RecyclerView"}) final int i) {
        final TopicBean topicBean = this.f28119a.get(i);
        if (topicBean != null) {
            aVar.itemView.setTag(Integer.valueOf(i));
            if (i == 3) {
                aVar.f28125a.setText("@全部话题");
            } else {
                TextView textView = aVar.f28125a;
                textView.setText("#" + topicBean.getTopicName() + "#");
            }
            aVar.f28125a.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.CommunityTitleTopListAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (i == 3) {
                        TopicListActivity.m38812b(CommunityTitleTopListAdapter.this.f28120b);
                    } else {
                        TopicDetailsActivity.m37940a(CommunityTitleTopListAdapter.this.f28120b, topicBean.getId());
                    }
                }
            });
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return Math.min(this.f28119a.size(), 4);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC8688b bVar = this.f28121c;
        if (bVar != null) {
            bVar.m41893a(this.f28119a.get(((Integer) view.getTag()).intValue()), ((Integer) view.getTag()).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.CommunityTitleTopListAdapter$a */
    /* loaded from: classes4.dex */
    public class C8687a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f28125a;

        public C8687a(View view) {
            super(view);
            this.f28125a = (TextView) view.findViewById(C8607R.C8610id.tv_topic_name);
        }
    }

    /* renamed from: a */
    public void m41896a(AbstractC8688b bVar) {
        this.f28121c = bVar;
    }
}
