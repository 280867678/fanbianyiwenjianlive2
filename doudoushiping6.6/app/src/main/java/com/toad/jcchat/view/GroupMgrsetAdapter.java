package com.toad.jcchat.view;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import co.tinode.tinodesdk.model.GroupMenberBean;
import com.toad.jcchat.C13465R;
import java.util.ArrayList;
import java.util.List;
import p477jc.glide.Glide;
import p477jc.glide.request.RequestOptions;

/* loaded from: classes5.dex */
public class GroupMgrsetAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    Context f48014a;

    /* renamed from: b */
    private LayoutInflater f48015b;

    /* renamed from: c */
    private List<GroupMenberBean> f48016c = new ArrayList();

    /* renamed from: d */
    private AbstractC13829b f48017d;

    /* renamed from: com.toad.jcchat.view.GroupMgrsetAdapter$a */
    /* loaded from: classes5.dex */
    class C13827a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f48018a;

        /* renamed from: b */
        TextView f48019b;

        /* renamed from: c */
        ImageView f48020c;

        /* renamed from: d */
        ImageView f48021d;

        public C13827a(View view) {
            super(view);
            this.f48018a = (TextView) view.findViewById(C13465R.C13468id.tv_title);
            TextView textView = (TextView) view.findViewById(C13465R.C13468id.tv_role);
            this.f48019b = textView;
            textView.setVisibility(8);
            this.f48020c = (ImageView) view.findViewById(C13465R.C13468id.iv_logo);
            ImageView imageView = (ImageView) view.findViewById(C13465R.C13468id.iv_delete);
            this.f48021d = imageView;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupMgrsetAdapter.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (GroupMgrsetAdapter.this.f48017d != null) {
                        GroupMgrsetAdapter.this.f48017d.mo25643a(C13827a.this.getLayoutPosition());
                    }
                }
            });
        }
    }

    /* renamed from: com.toad.jcchat.view.GroupMgrsetAdapter$b */
    /* loaded from: classes5.dex */
    public interface AbstractC13829b {
        /* renamed from: a */
        void mo25643a(int i);
    }

    public GroupMgrsetAdapter(Context context, AbstractC13829b bVar) {
        this.f48014a = context;
        this.f48017d = bVar;
        this.f48015b = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public Object m25683a(int i) {
        return this.f48016c.get(i);
    }

    /* renamed from: a */
    public void m25681a(List<GroupMenberBean> list) {
        this.f48016c.clear();
        this.f48016c.addAll(list);
        notifyDataSetChanged();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<GroupMenberBean> list = this.f48016c;
        if (list == null || list.size() < 1) {
            return 0;
        }
        return this.f48016c.size();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof C13827a) {
            C13827a aVar = (C13827a) viewHolder;
            GroupMenberBean groupMenberBean = (GroupMenberBean) m25683a(i);
            aVar.f48018a.setText(groupMenberBean.getNickname());
            Glide.with(this.f48014a).load(groupMenberBean.getLogo()).apply(new RequestOptions().circleCrop().placeholder(C13465R.C13467drawable.jcchat_bg_pictureloading_big).error(C13465R.C13467drawable.jcchat_photo_left_circle)).into(aVar.f48020c);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 0) {
            return null;
        }
        return new C13827a(this.f48015b.inflate(C13465R.C13469layout.jcchat_item_groupcreate, viewGroup, false));
    }
}
