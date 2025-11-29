package com.huantansheng.easyphotos.p336ui.p337a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import p063c.p221k.p222a.C3132f;
import p063c.p221k.p222a.C3134h;
import p063c.p221k.p222a.C3136j;
import p063c.p221k.p222a.p226n.p230c.C3150a;
import p063c.p221k.p222a.p226n.p230c.p231b.C3152a;

/* renamed from: com.huantansheng.easyphotos.ui.a.h */
/* loaded from: classes.dex */
public class C5287h extends RecyclerView.AbstractC0679h<C5290c> {

    /* renamed from: a */
    private List<C3152a> f20401a = new ArrayList();

    /* renamed from: b */
    private AbstractC5289b f20402b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.h$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5288a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ C3152a f20403a;

        View$OnClickListenerC5288a(C3152a c3152a) {
            this.f20403a = c3152a;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C5287h.this.f20402b != null) {
                C5287h.this.f20402b.mo8829L(this.f20403a.f13141b);
                C5287h.this.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.h$b */
    /* loaded from: classes.dex */
    public interface AbstractC5289b {
        /* renamed from: L */
        void mo8829L(String str);
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.h$c */
    /* loaded from: classes.dex */
    public static class C5290c extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        TextView f20405a;

        public C5290c(View view) {
            super(view);
            this.f20405a = (TextView) view.findViewById(C3132f.f12930W);
        }
    }

    public C5287h(Context context, AbstractC5289b abstractC5289b) {
        this.f20402b = abstractC5289b;
        this.f20401a.add(0, new C3152a(context.getString(C3136j.f13019r), context.getString(C3136j.f13018q)));
        this.f20401a.add(new C3152a(context.getString(C3136j.f13017p), "-1"));
        this.f20401a.addAll(C3150a.f13132a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: b */
    public void onBindViewHolder(C5290c c5290c, int i) {
        C3152a c3152a = this.f20401a.get(i);
        c5290c.f20405a.setText(c3152a.f13140a);
        c5290c.itemView.setOnClickListener(new View$OnClickListenerC5288a(c3152a));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: c */
    public C5290c mo27673onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5290c(LayoutInflater.from(viewGroup.getContext()).inflate(C3134h.f12999p, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        List<C3152a> list = this.f20401a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
