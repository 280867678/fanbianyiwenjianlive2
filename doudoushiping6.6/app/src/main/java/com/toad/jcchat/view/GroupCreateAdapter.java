package com.toad.jcchat.view;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.model.JCCoreUserData;
import com.toad.jcchat.C13465R;
import java.util.ArrayList;
import java.util.List;
import p477jc.glide.Glide;
import p477jc.glide.request.RequestOptions;

/* loaded from: classes5.dex */
public class GroupCreateAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    Context f47811a;

    /* renamed from: b */
    private LayoutInflater f47812b;

    /* renamed from: c */
    private AbstractC13761b f47813c;

    /* renamed from: d */
    private ArrayList<JCCoreUserData> f47814d = new ArrayList<>();

    /* renamed from: com.toad.jcchat.view.GroupCreateAdapter$a */
    /* loaded from: classes5.dex */
    class C13759a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f47815a;

        /* renamed from: b */
        ImageView f47816b;

        /* renamed from: c */
        ImageView f47817c;

        /* renamed from: d */
        RelativeLayout f47818d;

        public C13759a(View view) {
            super(view);
            this.f47815a = (TextView) view.findViewById(C13465R.C13468id.tv_title);
            this.f47816b = (ImageView) view.findViewById(C13465R.C13468id.iv_logo);
            this.f47817c = (ImageView) view.findViewById(C13465R.C13468id.iv_delete);
            this.f47818d = (RelativeLayout) view.findViewById(C13465R.C13468id.layout_tem);
            this.f47817c.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupCreateAdapter.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    C13759a aVar = C13759a.this;
                    GroupCreateAdapter.this.m25740a(aVar.getLayoutPosition());
                    if (GroupCreateAdapter.this.f47813c != null) {
                        GroupCreateAdapter.this.f47813c.mo25735a(C13759a.this.getLayoutPosition());
                    }
                }
            });
        }
    }

    /* renamed from: com.toad.jcchat.view.GroupCreateAdapter$b */
    /* loaded from: classes5.dex */
    public interface AbstractC13761b {
        /* renamed from: a */
        void mo25735a(int i);
    }

    public GroupCreateAdapter(Context context) {
        this.f47811a = context;
        this.f47812b = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public ArrayList<JCCoreUserData> m25741a() {
        ArrayList<JCCoreUserData> arrayList = this.f47814d;
        return arrayList == null ? new ArrayList<>() : arrayList;
    }

    /* renamed from: a */
    public void m25740a(int i) {
        ArrayList<JCCoreUserData> arrayList = this.f47814d;
        if (arrayList != null && arrayList.size() >= 0 && i < this.f47814d.size() && i >= 0) {
            this.f47814d.remove(i);
            notifyItemRemoved(i);
        }
    }

    /* renamed from: a */
    public void m25739a(AbstractC13761b bVar) {
        this.f47813c = bVar;
    }

    /* renamed from: a */
    public void m25737a(List<JCCoreUserData> list) {
        this.f47814d.clear();
        this.f47814d.addAll(list);
        notifyDataSetChanged();
    }

    /* renamed from: b */
    public Object m25736b(int i) {
        return this.f47814d.get(i);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList<JCCoreUserData> arrayList = this.f47814d;
        if (arrayList == null || arrayList.size() < 1) {
            return 0;
        }
        return this.f47814d.size();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof C13759a) {
            C13759a aVar = (C13759a) viewHolder;
            JCCoreUserData jCCoreUserData = (JCCoreUserData) m25736b(i);
            aVar.f47815a.setText(JCCoreHttpInterface.isNull(jCCoreUserData.getNickname()) ? jCCoreUserData.getName() : jCCoreUserData.getNickname());
            Glide.with(this.f47811a).load(jCCoreUserData.getLogo()).apply(new RequestOptions().circleCrop().placeholder(C13465R.C13467drawable.jcchat_bg_pictureloading_big).error(C13465R.C13467drawable.jcchat_photo_right_circle)).into(aVar.f47816b);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 0) {
            return null;
        }
        return new C13759a(this.f47812b.inflate(C13465R.C13469layout.jcchat_item_groupcreate, viewGroup, false));
    }
}
