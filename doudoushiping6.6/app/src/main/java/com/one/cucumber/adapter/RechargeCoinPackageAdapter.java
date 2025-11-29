package com.one.cucumber.adapter;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.VipPackageBean;
import com.one.cucumber.p292ui.video.AbstractC10557i;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class RechargeCoinPackageAdapter extends RecyclerView.Adapter<C8710a> implements View.OnClickListener {

    /* renamed from: b */
    private Context f28234b;

    /* renamed from: c */
    private AbstractC10557i f28235c;

    /* renamed from: e */
    private AbstractC8711b f28237e;

    /* renamed from: d */
    private int f28236d = -1;

    /* renamed from: a */
    private ArrayList<VipPackageBean> f28233a = new ArrayList<>();

    /* renamed from: com.one.cucumber.adapter.RechargeCoinPackageAdapter$b */
    /* loaded from: classes4.dex */
    public interface AbstractC8711b {
        /* renamed from: a */
        void m41804a(VipPackageBean vipPackageBean, int i);
    }

    public RechargeCoinPackageAdapter(Context context, AbstractC10557i iVar) {
        this.f28234b = context;
        this.f28235c = iVar;
    }

    /* renamed from: a */
    public void m41807a(ArrayList<VipPackageBean> arrayList) {
        this.f28233a = arrayList;
        notifyDataSetChanged();
    }

    @AbstractC0208af
    /* renamed from: a */
    public C8710a onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_attention_list, viewGroup, false);
        inflate.setOnClickListener(this);
        return new C8710a(inflate);
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af C8710a aVar, int i) {
        this.f28233a.get(i);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f28233a.size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC8711b bVar = this.f28237e;
        if (bVar != null) {
            bVar.m41804a(this.f28233a.get(((Integer) view.getTag()).intValue()), ((Integer) view.getTag()).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.RechargeCoinPackageAdapter$a */
    /* loaded from: classes4.dex */
    public class C8710a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f28238a;

        /* renamed from: b */
        TextView f28239b;

        /* renamed from: c */
        ImageView f28240c;

        /* renamed from: d */
        TextView f28241d;

        public C8710a(View view) {
            super(view);
            this.f28240c = (ImageView) view.findViewById(C8607R.C8610id.img_avatar);
            this.f28238a = (TextView) view.findViewById(C8607R.C8610id.tv_name);
            this.f28239b = (TextView) view.findViewById(C8607R.C8610id.tv_focus_button);
            this.f28241d = (TextView) view.findViewById(C8607R.C8610id.tv_attention_time);
        }
    }

    /* renamed from: a */
    public void m41808a(AbstractC8711b bVar) {
        this.f28237e = bVar;
    }

    /* renamed from: a */
    public void m41811a(int i) {
        if (this.f28236d != i) {
            this.f28236d = i;
            notifyDataSetChanged();
        }
    }

    /* renamed from: a */
    public int m41812a() {
        int i;
        if (this.f28233a.size() <= 0 || (i = this.f28236d) <= -1) {
            return 0;
        }
        return this.f28233a.get(i).getId();
    }

    /* renamed from: b */
    public VipPackageBean m41806b() {
        int i;
        if (this.f28233a.size() <= 0 || (i = this.f28236d) <= -1) {
            return null;
        }
        return this.f28233a.get(i);
    }

    /* renamed from: c */
    public void m41805c() {
        this.f28236d = 0;
    }
}
