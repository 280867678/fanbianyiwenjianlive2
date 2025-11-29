package com.toad.jcchat.view;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.model.GroupBean;
import co.tinode.tinodesdk.model.JCCoreUserData;
import com.toad.jcchat.C13465R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class SearchFriendGroupAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    Context f48203a;

    /* renamed from: b */
    private LayoutInflater f48204b;

    /* renamed from: c */
    private List<Object> f48205c = new ArrayList();

    /* renamed from: d */
    private AbstractC13911c f48206d;

    /* renamed from: com.toad.jcchat.view.SearchFriendGroupAdapter$a */
    /* loaded from: classes5.dex */
    class C13904a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f48207a;

        /* renamed from: b */
        TextView f48208b;

        /* renamed from: c */
        TextView f48209c;

        /* renamed from: d */
        TextView f48210d;

        /* renamed from: e */
        ImageView f48211e;

        /* renamed from: f */
        ImageView f48212f;

        public C13904a(View view) {
            super(view);
            this.f48207a = (TextView) view.findViewById(C13465R.C13468id.tv_title);
            this.f48208b = (TextView) view.findViewById(C13465R.C13468id.tv_numner);
            this.f48210d = (TextView) view.findViewById(C13465R.C13468id.tv_temporaryChat);
            this.f48212f = (ImageView) view.findViewById(C13465R.C13468id.iv_online);
            this.f48210d.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.SearchFriendGroupAdapter.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (SearchFriendGroupAdapter.this.f48206d != null) {
                        SearchFriendGroupAdapter.this.f48206d.mo25628c(C13904a.this.getAdapterPosition());
                    }
                }
            });
            ImageView imageView = (ImageView) view.findViewById(C13465R.C13468id.iv_logo);
            this.f48211e = imageView;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.SearchFriendGroupAdapter.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (SearchFriendGroupAdapter.this.f48206d != null) {
                        SearchFriendGroupAdapter.this.f48206d.mo25627d(C13904a.this.getAdapterPosition());
                    }
                }
            });
            TextView textView = (TextView) view.findViewById(C13465R.C13468id.tv_addFriend);
            this.f48209c = textView;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.SearchFriendGroupAdapter.a.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (SearchFriendGroupAdapter.this.f48206d != null) {
                        SearchFriendGroupAdapter.this.f48206d.mo25626e(C13904a.this.getAdapterPosition());
                    }
                }
            });
        }
    }

    /* renamed from: com.toad.jcchat.view.SearchFriendGroupAdapter$b */
    /* loaded from: classes5.dex */
    class C13908b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f48220a;

        /* renamed from: b */
        TextView f48221b;

        /* renamed from: c */
        TextView f48222c;

        /* renamed from: d */
        ImageView f48223d;

        /* renamed from: e */
        RelativeLayout f48224e;

        public C13908b(View view) {
            super(view);
            this.f48220a = (TextView) view.findViewById(C13465R.C13468id.tv_title);
            this.f48221b = (TextView) view.findViewById(C13465R.C13468id.tv_applyGroup);
            this.f48223d = (ImageView) view.findViewById(C13465R.C13468id.iv_logo);
            this.f48221b.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.SearchFriendGroupAdapter.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (SearchFriendGroupAdapter.this.f48206d != null) {
                        SearchFriendGroupAdapter.this.f48206d.mo25626e(C13908b.this.getAdapterPosition());
                    }
                }
            });
            this.f48224e = (RelativeLayout) view.findViewById(C13465R.C13468id.layout_tem);
            this.f48222c = (TextView) view.findViewById(C13465R.C13468id.tv_numner);
            this.f48224e.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.SearchFriendGroupAdapter.b.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (SearchFriendGroupAdapter.this.f48206d != null) {
                        SearchFriendGroupAdapter.this.f48206d.mo25628c(C13908b.this.getAdapterPosition());
                    }
                }
            });
        }
    }

    /* renamed from: com.toad.jcchat.view.SearchFriendGroupAdapter$c */
    /* loaded from: classes5.dex */
    public interface AbstractC13911c {
        /* renamed from: c */
        void mo25628c(int i);

        /* renamed from: d */
        void mo25627d(int i);

        /* renamed from: e */
        void mo25626e(int i);
    }

    public SearchFriendGroupAdapter(Context context, AbstractC13911c cVar) {
        this.f48203a = context;
        this.f48206d = cVar;
        this.f48204b = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public Object m25632a(int i) {
        return this.f48205c.get(i);
    }

    /* renamed from: a */
    public void m25633a() {
        this.f48205c.clear();
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m25630a(Object obj) {
        List<Object> list;
        if (obj != null && (list = this.f48205c) != null && list.contains(obj)) {
            notifyDataSetChanged();
        }
    }

    /* renamed from: a */
    public void m25629a(List<Object> list) {
        this.f48205c.clear();
        this.f48205c.addAll(list);
        notifyDataSetChanged();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Object> list = this.f48205c;
        if (list == null || list.size() < 1) {
            return 0;
        }
        return this.f48205c.size();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        Object a = m25632a(i);
        return (!(a instanceof JCCoreUserData) && (a instanceof GroupBean)) ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bd  */
    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(android.support.p022v7.widget.RecyclerView.ViewHolder r9, int r10) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jcchat.view.SearchFriendGroupAdapter.onBindViewHolder(android.support.v7.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new C13904a(this.f48204b.inflate(C13465R.C13469layout.jcchat_item_gamer, viewGroup, false));
        }
        if (i != 1) {
            return null;
        }
        return new C13908b(this.f48204b.inflate(C13465R.C13469layout.jcchat_item_group, viewGroup, false));
    }
}
