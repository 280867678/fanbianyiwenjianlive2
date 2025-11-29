package com.one.cucumber.adapter;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.FeedbackBean;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class MyFeedBackAdapter extends RecyclerView.Adapter<C8701a> implements View.OnClickListener {

    /* renamed from: a */
    private List<FeedbackBean> f28179a;

    /* renamed from: b */
    private AbstractC8702b f28180b;

    /* renamed from: com.one.cucumber.adapter.MyFeedBackAdapter$b */
    /* loaded from: classes4.dex */
    public interface AbstractC8702b {
        /* renamed from: a */
        void mo38872a(int i);
    }

    public MyFeedBackAdapter() {
        this.f28179a = new ArrayList();
    }

    public MyFeedBackAdapter(List<FeedbackBean> list) {
        this.f28179a = list;
    }

    @AbstractC0208af
    /* renamed from: a */
    public C8701a onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_my_feedback, viewGroup, false);
        inflate.setOnClickListener(this);
        return new C8701a(inflate);
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af C8701a aVar, int i) {
        aVar.itemView.setTag(Integer.valueOf(i));
        aVar.f28181a.setText(this.f28179a.get(i).getTags());
        aVar.f28182b.setText(this.f28179a.get(i).getGmtCreate());
        aVar.f28183c.setText(this.f28179a.get(i).getContent());
    }

    /* renamed from: a */
    public void m41849a(FeedbackBean feedbackBean) {
        this.f28179a.add(feedbackBean);
    }

    /* renamed from: a */
    public void m41848a(List<FeedbackBean> list) {
        this.f28179a = list;
    }

    /* renamed from: a */
    public List<FeedbackBean> m41852a() {
        return this.f28179a;
    }

    /* renamed from: b */
    public void m41847b() {
        this.f28179a.clear();
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(AbstractC8702b bVar) {
        this.f28180b = bVar;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f28179a.size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC8702b bVar = this.f28180b;
        if (bVar != null) {
            bVar.mo38872a(((Integer) view.getTag()).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.MyFeedBackAdapter$a */
    /* loaded from: classes4.dex */
    public class C8701a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f28181a;

        /* renamed from: b */
        TextView f28182b;

        /* renamed from: c */
        TextView f28183c;

        /* renamed from: d */
        TextView f28184d;

        /* renamed from: e */
        CircleImageView f28185e;

        public C8701a(View view) {
            super(view);
            this.f28181a = (TextView) view.findViewById(C8607R.C8610id.tv_title);
            this.f28182b = (TextView) view.findViewById(C8607R.C8610id.tv_time);
            this.f28183c = (TextView) view.findViewById(C8607R.C8610id.tv_content);
            this.f28184d = (TextView) view.findViewById(C8607R.C8610id.tv_status);
            this.f28185e = (CircleImageView) view.findViewById(C8607R.C8610id.iv_icon);
        }
    }
}
