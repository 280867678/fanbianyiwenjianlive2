package com.toad.jcchat.view;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.basic.recycler.FooterData;
import co.tinode.tinodesdk.model.GroupMenberBean;
import com.toad.jcchat.C13465R;
import java.util.ArrayList;
import java.util.List;
import p477jc.glide.Glide;
import p477jc.glide.request.RequestOptions;

/* loaded from: classes5.dex */
public class GroupMgrSelectMenberAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    Context f47996a;

    /* renamed from: c */
    AbstractC13955j f47998c;

    /* renamed from: d */
    private LayoutInflater f47999d;

    /* renamed from: f */
    private AbstractC13826b f48001f;

    /* renamed from: g */
    private FooterData f48002g;

    /* renamed from: e */
    private List<GroupMenberBean> f48000e = new ArrayList();

    /* renamed from: b */
    SparseBooleanArray f47997b = new SparseBooleanArray();

    /* renamed from: com.toad.jcchat.view.GroupMgrSelectMenberAdapter$a */
    /* loaded from: classes5.dex */
    class C13824a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f48003a;

        /* renamed from: b */
        TextView f48004b;

        /* renamed from: c */
        TextView f48005c;

        /* renamed from: d */
        TextView f48006d;

        /* renamed from: e */
        ImageView f48007e;

        /* renamed from: f */
        ImageView f48008f;

        /* renamed from: g */
        RelativeLayout f48009g;

        /* renamed from: h */
        CheckBox f48010h;

        public C13824a(View view) {
            super(view);
            this.f48003a = (TextView) view.findViewById(C13465R.C13468id.tv_title);
            this.f48004b = (TextView) view.findViewById(C13465R.C13468id.tv_line);
            this.f48005c = (TextView) view.findViewById(C13465R.C13468id.tv_chat);
            this.f48007e = (ImageView) view.findViewById(C13465R.C13468id.iv_logo);
            this.f48008f = (ImageView) view.findViewById(C13465R.C13468id.iv_online);
            this.f48010h = (CheckBox) view.findViewById(C13465R.C13468id.checkBox);
            this.f48009g = (RelativeLayout) view.findViewById(C13465R.C13468id.layout_tem);
            TextView textView = (TextView) view.findViewById(C13465R.C13468id.tv_index);
            this.f48006d = textView;
            textView.setVisibility(8);
            this.f48009g.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupMgrSelectMenberAdapter.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    C13824a aVar = C13824a.this;
                    if (GroupMgrSelectMenberAdapter.this.m25688a(aVar.getLayoutPosition()) != null) {
                        C13824a aVar2 = C13824a.this;
                        if (GroupMgrSelectMenberAdapter.this.f47997b.get(aVar2.getLayoutPosition())) {
                            C13824a aVar3 = C13824a.this;
                            GroupMgrSelectMenberAdapter.this.f47997b.delete(aVar3.getLayoutPosition());
                        } else {
                            C13824a aVar4 = C13824a.this;
                            GroupMgrSelectMenberAdapter.this.f47997b.put(aVar4.getLayoutPosition(), true);
                        }
                        if (GroupMgrSelectMenberAdapter.this.f48001f != null) {
                            GroupMgrSelectMenberAdapter.this.f48001f.m25684a(C13824a.this.getLayoutPosition());
                        }
                        GroupMgrSelectMenberAdapter.this.f47998c.mo25587a();
                        GroupMgrSelectMenberAdapter.this.notifyDataSetChanged();
                    }
                }
            });
        }
    }

    /* renamed from: com.toad.jcchat.view.GroupMgrSelectMenberAdapter$b */
    /* loaded from: classes5.dex */
    public interface AbstractC13826b {
        /* renamed from: a */
        void m25684a(int i);
    }

    public GroupMgrSelectMenberAdapter(Context context, AbstractC13955j jVar) {
        this.f47996a = context;
        this.f47998c = jVar;
        this.f47999d = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public int m25689a() {
        SparseBooleanArray sparseBooleanArray = this.f47997b;
        if (sparseBooleanArray == null) {
            return 0;
        }
        return sparseBooleanArray.size();
    }

    /* renamed from: a */
    public GroupMenberBean m25688a(int i) {
        return this.f48000e.get(i);
    }

    /* renamed from: a */
    public void m25686a(List<GroupMenberBean> list) {
        this.f48000e.clear();
        this.f48000e.addAll(list);
        notifyDataSetChanged();
    }

    /* renamed from: b */
    public Long[] m25685b() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f48000e.size(); i++) {
            if (this.f47997b.get(i)) {
                arrayList.add(Long.valueOf(this.f48000e.get(i).getId()));
            }
        }
        return (Long[]) arrayList.toArray(new Long[arrayList.size()]);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<GroupMenberBean> list = this.f48000e;
        int i = 0;
        if (list == null || list.size() < 1) {
            return 0;
        }
        int size = this.f48000e.size();
        if (this.f48002g != null) {
            i = 1;
        }
        return size + i;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        TextView textView;
        if (viewHolder instanceof C13824a) {
            C13824a aVar = (C13824a) viewHolder;
            GroupMenberBean a = m25688a(i);
            aVar.f48003a.setText(JCCoreHttpInterface.isNull(a.getNickname()) ? a.getName() : a.getNickname());
            Tinode tinode = Cache.getTinode();
            if (tinode.isTopicOnline(Tinode.TOPIC_USR_PREFIX + a.getTinodeIdEncode())) {
                aVar.f48008f.setImageResource(C13465R.C13467drawable.jcchat_shape_icon_online);
                textView = aVar.f48004b;
                str = "在线";
            } else {
                aVar.f48008f.setImageResource(C13465R.C13467drawable.jcchat_shape_icon_offline);
                textView = aVar.f48004b;
                str = "离线";
            }
            textView.setText(str);
            aVar.f48005c.setVisibility(8);
            aVar.f48010h.setVisibility(0);
            if (this.f47997b.get(i)) {
                aVar.f48010h.setChecked(true);
            } else {
                aVar.f48010h.setChecked(false);
            }
            Glide.with(this.f47996a).load(a.getLogo()).apply(new RequestOptions().circleCrop().placeholder(C13465R.C13467drawable.jcchat_bg_pictureloading_big).error(C13465R.C13467drawable.jcchat_photo_right_circle)).into(aVar.f48007e);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 0) {
            return null;
        }
        return new C13824a(this.f47999d.inflate(C13465R.C13469layout.jcchat_item_groupcreate_selectmenber, viewGroup, false));
    }
}
