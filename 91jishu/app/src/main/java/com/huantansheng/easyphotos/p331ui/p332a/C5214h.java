package com.huantansheng.easyphotos.p331ui.p332a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import p063c.p219j.p220a.C3108f;
import p063c.p219j.p220a.C3110h;
import p063c.p219j.p220a.C3112j;
import p063c.p219j.p220a.p224n.p228c.C3126a;
import p063c.p219j.p220a.p224n.p228c.p229b.C3128a;

/* renamed from: com.huantansheng.easyphotos.ui.a.h */
/* loaded from: classes.dex */
public class C5214h extends RecyclerView.AbstractC0679h<C5217c> {

    /* renamed from: a */
    private List<C3128a> f20228a = new ArrayList();

    /* renamed from: b */
    private AbstractC5216b f20229b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.h$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5215a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ C3128a f20230a;

        View$OnClickListenerC5215a(C3128a c3128a) {
            this.f20230a = c3128a;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C5214h.this.f20229b != null) {
                C5214h.this.f20229b.mo7919E(this.f20230a.f13113b);
                C5214h.this.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.h$b */
    /* loaded from: classes.dex */
    public interface AbstractC5216b {
        /* renamed from: E */
        void mo7919E(String str);
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.h$c */
    /* loaded from: classes.dex */
    public static class C5217c extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        TextView f20232a;

        public C5217c(View view) {
            super(view);
            this.f20232a = (TextView) view.findViewById(C3108f.f12902W);
        }
    }

    public C5214h(Context context, AbstractC5216b abstractC5216b) {
        this.f20229b = abstractC5216b;
        this.f20228a.add(0, new C3128a(context.getString(C3112j.f12991r), context.getString(C3112j.f12990q)));
        this.f20228a.add(new C3128a(context.getString(C3112j.f12989p), "-1"));
        this.f20228a.addAll(C3126a.f13104a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: b */
    public void onBindViewHolder(C5217c c5217c, int i) {
        C3128a c3128a = this.f20228a.get(i);
        c5217c.f20232a.setText(c3128a.f13112a);
        c5217c.itemView.setOnClickListener(new View$OnClickListenerC5215a(c3128a));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: c */
    public C5217c mo26638onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5217c(LayoutInflater.from(viewGroup.getContext()).inflate(C3110h.f12971p, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        List<C3128a> list = this.f20228a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
