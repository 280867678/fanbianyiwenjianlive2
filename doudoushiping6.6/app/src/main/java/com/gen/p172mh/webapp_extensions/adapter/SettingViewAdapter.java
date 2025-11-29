package com.gen.p172mh.webapp_extensions.adapter;

import android.graphics.Color;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.views.player.C5668e;
import com.gen.p172mh.webapp_extensions.views.player.C5669f;
import com.gen.p172mh.webapp_extensions.views.player.C5672g;
import com.gen.p172mh.webapp_extensions.views.player.C5674h;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.adapter.SettingViewAdapter */
/* loaded from: classes3.dex */
public class SettingViewAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: a */
    List<C5235a> f15541a = new ArrayList();

    /* renamed from: b */
    C5672g.AbstractC5673a f15542b;

    /* renamed from: a */
    public void m52297a(List<C5235a> list) {
        this.f15541a.clear();
        this.f15541a.addAll(list);
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m52298a(C5672g.AbstractC5673a aVar) {
        this.f15542b = aVar;
    }

    @AbstractC0208af
    /* renamed from: a */
    public ViewHolder onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5201R.C5205layout.item_web_sdk_setting, viewGroup, false));
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af ViewHolder viewHolder, int i) {
        String str;
        if (i == 0) {
            str = this.f15541a.get(i).m52291b() + C5668e.m51687f();
        } else if (i == 1) {
            str = this.f15541a.get(i).m52291b() + C5674h.m51666f();
        } else if (i != 2) {
            str = "";
        } else {
            str = this.f15541a.get(i).m52291b() + C5669f.m51685a(viewHolder.itemView.getContext());
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#666666")), str.indexOf("·"), str.length(), 34);
        viewHolder.f15544b.setImageResource(this.f15541a.get(i).m52294a());
        viewHolder.f15545c.setText(spannableString);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f15541a.size();
    }

    /* renamed from: com.gen.mh.webapp_extensions.adapter.SettingViewAdapter$ViewHolder */
    /* loaded from: classes3.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: b */
        private ImageView f15544b;

        /* renamed from: c */
        private TextView f15545c;

        public ViewHolder(View view) {
            super(view);
            this.f15544b = (ImageView) view.findViewById(C5201R.C5204id.iv_video_image);
            this.f15545c = (TextView) view.findViewById(C5201R.C5204id.tv_video_data);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.adapter.SettingViewAdapter.ViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (SettingViewAdapter.this.f15542b != null) {
                        SettingViewAdapter.this.f15542b.mo51676a(ViewHolder.this.getAdapterPosition());
                    }
                }
            });
        }
    }

    /* renamed from: com.gen.mh.webapp_extensions.adapter.SettingViewAdapter$a */
    /* loaded from: classes3.dex */
    public static class C5235a {

        /* renamed from: a */
        public int f15548a;

        /* renamed from: b */
        public String f15549b;

        /* renamed from: c */
        public int f15550c;

        /* renamed from: a */
        public void m52293a(int i) {
            this.f15550c = i;
        }

        /* renamed from: a */
        public int m52294a() {
            return this.f15548a;
        }

        /* renamed from: b */
        public void m52290b(int i) {
            this.f15548a = i;
        }

        /* renamed from: b */
        public String m52291b() {
            return this.f15549b;
        }

        /* renamed from: a */
        public void m52292a(String str) {
            this.f15549b = str;
        }
    }
}
