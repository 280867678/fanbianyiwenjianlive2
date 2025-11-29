package com.gen.p172mh.webapp_extensions.views.player.custom;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.gen.p172mh.webapps.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.views.player.custom.CustomResolutionAdapter */
/* loaded from: classes4.dex */
public class CustomResolutionAdapter extends RecyclerView.Adapter<CustomResolutionViewHolder> {

    /* renamed from: c */
    AbstractC5621a f16303c;

    /* renamed from: e */
    int f16305e;

    /* renamed from: a */
    int f16301a = 0;

    /* renamed from: b */
    boolean f16302b = false;

    /* renamed from: d */
    List<C5665k> f16304d = new ArrayList();

    /* renamed from: com.gen.mh.webapp_extensions.views.player.custom.CustomResolutionAdapter$a */
    /* loaded from: classes4.dex */
    public interface AbstractC5621a {
        /* renamed from: a */
        void mo51809a(boolean z, int i, C5665k kVar);
    }

    public CustomResolutionAdapter(int i) {
        this.f16305e = i;
    }

    /* renamed from: a */
    public void m51816a(AbstractC5621a aVar) {
        this.f16303c = aVar;
    }

    /* renamed from: a */
    public void m51814a(List<C5665k> list, int i) {
        this.f16304d.clear();
        this.f16304d.addAll(list);
        Logger.m51440i("refreshData", list.toString());
        this.f16301a = i;
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m51818a(int i) {
        this.f16301a = i;
        notifyDataSetChanged();
    }

    @AbstractC0208af
    /* renamed from: a */
    public CustomResolutionViewHolder onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        return new CustomResolutionViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(this.f16305e, viewGroup, false));
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af CustomResolutionViewHolder customResolutionViewHolder, int i) {
        String str;
        Logger.m51440i("onBindViewHolder", this.f16304d.toString());
        final C5665k kVar = this.f16304d.get(i);
        TextView textView = customResolutionViewHolder.f16309a;
        if (this.f16302b) {
            str = kVar.m51698a() + "(" + (kVar.m51696c() / 1024) + "MB)";
        } else {
            str = kVar.m51698a();
        }
        textView.setText(str);
        if (!this.f16302b) {
            customResolutionViewHolder.f16310b.setVisibility(kVar.m51694e() == 4 ? 0 : 8);
        }
        final int layoutPosition = customResolutionViewHolder.getLayoutPosition();
        if (this.f16301a == kVar.m51694e()) {
            customResolutionViewHolder.f16309a.setSelected(true);
        } else {
            customResolutionViewHolder.f16309a.setSelected(false);
        }
        customResolutionViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.CustomResolutionAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CustomResolutionAdapter.this.f16303c != null) {
                    CustomResolutionAdapter.this.f16303c.mo51809a(CustomResolutionAdapter.this.f16301a == kVar.m51694e(), layoutPosition, kVar);
                }
                CustomResolutionAdapter.this.m51818a(kVar.m51694e());
            }
        });
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16304d.size();
    }
}
