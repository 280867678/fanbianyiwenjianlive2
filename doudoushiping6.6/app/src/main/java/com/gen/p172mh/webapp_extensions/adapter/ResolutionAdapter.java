package com.gen.p172mh.webapp_extensions.adapter;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.views.player.C5668e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.adapter.ResolutionAdapter */
/* loaded from: classes2.dex */
public class ResolutionAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: a */
    List<Map> f15534a = new ArrayList();

    /* renamed from: b */
    AbstractC5233a f15535b;

    /* renamed from: com.gen.mh.webapp_extensions.adapter.ResolutionAdapter$a */
    /* loaded from: classes3.dex */
    public interface AbstractC5233a {
        /* renamed from: a */
        void mo51847a();

        /* renamed from: a */
        void mo51846a(int i);
    }

    /* renamed from: a */
    public void m52302a(AbstractC5233a aVar) {
        this.f15535b = aVar;
    }

    /* renamed from: a */
    public void m52301a(List<Map> list) {
        this.f15534a = list;
        notifyDataSetChanged();
    }

    @AbstractC0208af
    /* renamed from: a */
    public ViewHolder onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5201R.C5205layout.item_web_sdk_resolution, viewGroup, false));
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af ViewHolder viewHolder, int i) {
        viewHolder.f15537b.setText((String) this.f15534a.get(i).get("title"));
        viewHolder.f15536a.setVisibility(i == C5668e.f16441h ? 0 : 4);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f15534a.size();
    }

    /* renamed from: com.gen.mh.webapp_extensions.adapter.ResolutionAdapter$ViewHolder */
    /* loaded from: classes3.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        ImageView f15536a;

        /* renamed from: b */
        TextView f15537b;

        public ViewHolder(View view) {
            super(view);
            this.f15537b = (TextView) view.findViewById(C5201R.C5204id.tv_video_resolution);
            this.f15536a = (ImageView) view.findViewById(C5201R.C5204id.iv_video_resolution);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.adapter.ResolutionAdapter.ViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (C5668e.f16441h == ViewHolder.this.getAdapterPosition()) {
                        ResolutionAdapter.this.f15535b.mo51847a();
                        return;
                    }
                    C5668e.f16441h = ViewHolder.this.getAdapterPosition();
                    ResolutionAdapter.this.notifyDataSetChanged();
                    if (ResolutionAdapter.this.f15535b != null) {
                        ResolutionAdapter.this.f15535b.mo51846a(C5668e.f16441h);
                    }
                }
            });
        }
    }
}
