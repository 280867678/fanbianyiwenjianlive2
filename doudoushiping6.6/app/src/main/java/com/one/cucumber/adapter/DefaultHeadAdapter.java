package com.one.cucumber.adapter;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.one.cucumber.C8607R;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes4.dex */
public class DefaultHeadAdapter extends RecyclerView.Adapter<C8694a> implements View.OnClickListener {

    /* renamed from: a */
    private int[] f28139a = {C8607R.C8609drawable.mine_personal_head_1, C8607R.C8609drawable.mine_personal_head_2, C8607R.C8609drawable.mine_personal_head_3, C8607R.C8609drawable.mine_personal_head_4, C8607R.C8609drawable.mine_personal_head_5, C8607R.C8609drawable.mine_personal_head_6, C8607R.C8609drawable.mine_personal_head_7, C8607R.C8609drawable.mine_personal_head_8, C8607R.C8609drawable.mine_personal_head_9, C8607R.C8609drawable.mine_personal_head_10, C8607R.C8609drawable.mine_personal_head_11, C8607R.C8609drawable.mine_personal_head_12};

    /* renamed from: b */
    private int f28140b = -1;

    /* renamed from: c */
    private AbstractC8695b f28141c;

    /* renamed from: com.one.cucumber.adapter.DefaultHeadAdapter$b */
    /* loaded from: classes4.dex */
    public interface AbstractC8695b {
        void onItemClick(int i, int i2);
    }

    @AbstractC0208af
    /* renamed from: a */
    public C8694a onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_default_head, viewGroup, false);
        inflate.setOnClickListener(this);
        return new C8694a(inflate);
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af C8694a aVar, int i) {
        aVar.f28142a.setImageResource(this.f28139a[i]);
        aVar.itemView.setTag(Integer.valueOf(i));
    }

    /* renamed from: a */
    public void m41884a(int i) {
        this.f28140b = i;
        notifyDataSetChanged();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f28139a.length;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f28141c != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            this.f28141c.onItemClick(this.f28139a[intValue], intValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.DefaultHeadAdapter$a */
    /* loaded from: classes4.dex */
    public class C8694a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        CircleImageView f28142a;

        /* renamed from: b */
        ImageView f28143b;

        public C8694a(View view) {
            super(view);
            this.f28142a = (CircleImageView) view.findViewById(C8607R.C8610id.iv_icon);
            this.f28143b = (ImageView) view.findViewById(C8607R.C8610id.iv_mark);
        }
    }

    public void setOnItemClickListener(AbstractC8695b bVar) {
        this.f28141c = bVar;
    }
}
