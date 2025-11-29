package com.huantansheng.easyphotos.p332ui.p333a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import p063c.p219j.p220a.C3090f;
import p063c.p219j.p220a.C3092h;
import p063c.p219j.p220a.C3094j;
import p063c.p219j.p220a.p224n.p228c.C3108a;
import p063c.p219j.p220a.p224n.p228c.p229b.C3110a;

/* renamed from: com.huantansheng.easyphotos.ui.a.h */
/* loaded from: classes.dex */
public class C5189h extends RecyclerView.AbstractC0662h<C5192c> {

    /* renamed from: a */
    private List<C3110a> f20215a = new ArrayList();

    /* renamed from: b */
    private AbstractC5191b f20216b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.h$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5190a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ C3110a f20217a;

        View$OnClickListenerC5190a(C3110a c3110a) {
            this.f20217a = c3110a;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C5189h.this.f20216b != null) {
                C5189h.this.f20216b.mo18710E(this.f20217a.f13107b);
                C5189h.this.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.h$b */
    /* loaded from: classes.dex */
    public interface AbstractC5191b {
        /* renamed from: E */
        void mo18710E(String str);
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.h$c */
    /* loaded from: classes.dex */
    public static class C5192c extends RecyclerView.AbstractC0658d0 {

        /* renamed from: a */
        TextView f20219a;

        public C5192c(View view) {
            super(view);
            this.f20219a = (TextView) view.findViewById(C3090f.f12896W);
        }
    }

    public C5189h(Context context, AbstractC5191b abstractC5191b) {
        this.f20216b = abstractC5191b;
        this.f20215a.add(0, new C3110a(context.getString(C3094j.f12985r), context.getString(C3094j.f12984q)));
        this.f20215a.add(new C3110a(context.getString(C3094j.f12983p), "-1"));
        this.f20215a.addAll(C3108a.f13098a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    /* renamed from: b */
    public void onBindViewHolder(C5192c c5192c, int i) {
        C3110a c3110a = this.f20215a.get(i);
        c5192c.f20219a.setText(c3110a.f13106a);
        c5192c.itemView.setOnClickListener(new View$OnClickListenerC5190a(c3110a));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    /* renamed from: c */
    public C5192c mo33103onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5192c(LayoutInflater.from(viewGroup.getContext()).inflate(C3092h.f12965p, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public int getItemCount() {
        List<C3110a> list = this.f20215a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
