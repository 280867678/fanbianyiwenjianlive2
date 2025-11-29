package com.one.cucumber.adapter;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.notification.FansBean;
import com.one.cucumber.p280d.C8930b;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class AttentionUserAvatarsAdapter extends RecyclerView.Adapter<C8637a> implements View.OnClickListener {

    /* renamed from: a */
    private ArrayList<FansBean> f27836a = new ArrayList<>();

    /* renamed from: b */
    private Context f27837b;

    /* renamed from: c */
    private AbstractC8638b f27838c;

    /* renamed from: com.one.cucumber.adapter.AttentionUserAvatarsAdapter$b */
    /* loaded from: classes4.dex */
    public interface AbstractC8638b {
        /* renamed from: a */
        void mo37202a(FansBean fansBean, int i);
    }

    public AttentionUserAvatarsAdapter(Context context) {
        this.f27837b = context;
    }

    /* renamed from: a */
    public void m42004a(ArrayList<FansBean> arrayList) {
        this.f27836a = arrayList;
        notifyDataSetChanged();
    }

    @AbstractC0208af
    /* renamed from: a */
    public C8637a onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_focus_user_acatars, viewGroup, false);
        inflate.setOnClickListener(this);
        return new C8637a(inflate);
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af C8637a aVar, int i) {
        aVar.f27840b.setText(this.f27836a.get(i).getName());
        C8930b.m41342a(aVar.f27839a, this.f27836a.get(i).getIcon());
        aVar.itemView.setTag(Integer.valueOf(i));
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.f27836a.size() >= 5) {
            return 5;
        }
        return this.f27836a.size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC8638b bVar = this.f27838c;
        if (bVar != null) {
            bVar.mo37202a(this.f27836a.get(((Integer) view.getTag()).intValue()), ((Integer) view.getTag()).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.AttentionUserAvatarsAdapter$a */
    /* loaded from: classes4.dex */
    public class C8637a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        CircleImageView f27839a;

        /* renamed from: b */
        TextView f27840b;

        public C8637a(View view) {
            super(view);
            this.f27839a = (CircleImageView) view.findViewById(C8607R.C8610id.img_avatar);
            this.f27840b = (TextView) view.findViewById(C8607R.C8610id.tv_label);
        }
    }

    /* renamed from: a */
    public void m42005a(AbstractC8638b bVar) {
        this.f27838c = bVar;
    }
}
