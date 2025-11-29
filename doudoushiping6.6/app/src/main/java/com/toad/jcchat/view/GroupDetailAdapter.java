package com.toad.jcchat.view;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.model.GroupMenberBean;
import com.toad.jcchat.C13465R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes5.dex */
public class GroupDetailAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    Context f47876a;

    /* renamed from: b */
    Topic f47877b;

    /* renamed from: c */
    private LayoutInflater f47878c;

    /* renamed from: d */
    private List<GroupMenberBean> f47879d = new ArrayList();

    /* renamed from: e */
    private AbstractC13791c f47880e;

    /* renamed from: com.toad.jcchat.view.GroupDetailAdapter$a */
    /* loaded from: classes5.dex */
    class C13781a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f47882a;

        /* renamed from: b */
        TextView f47883b;

        /* renamed from: c */
        ImageView f47884c;

        /* renamed from: d */
        ImageView f47885d;

        /* renamed from: e */
        RelativeLayout f47886e;

        /* renamed from: f */
        LinearLayout f47887f;

        public C13781a(View view) {
            super(view);
            this.f47882a = (TextView) view.findViewById(C13465R.C13468id.tv_title);
            this.f47883b = (TextView) view.findViewById(C13465R.C13468id.tv_role);
            this.f47884c = (ImageView) view.findViewById(C13465R.C13468id.iv_logo);
            ImageView imageView = (ImageView) view.findViewById(C13465R.C13468id.iv_delete);
            this.f47885d = imageView;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupDetailAdapter.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (GroupDetailAdapter.this.f47880e != null) {
                        GroupDetailAdapter.this.f47880e.mo25710c(C13781a.this.getLayoutPosition());
                    }
                }
            });
            this.f47884c.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupDetailAdapter.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (GroupDetailAdapter.this.f47880e != null) {
                        GroupDetailAdapter.this.f47880e.mo25709d(C13781a.this.getLayoutPosition());
                    }
                }
            });
            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C13465R.C13468id.layout_tem);
            this.f47886e = relativeLayout;
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupDetailAdapter.a.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (GroupDetailAdapter.this.f47880e != null) {
                        GroupDetailAdapter.this.f47880e.mo25708e(C13781a.this.getLayoutPosition());
                    }
                }
            });
            this.f47887f = (LinearLayout) view.findViewById(C13465R.C13468id.layout_content);
        }
    }

    /* renamed from: com.toad.jcchat.view.GroupDetailAdapter$b */
    /* loaded from: classes5.dex */
    class C13785b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        ImageView f47895a;

        /* renamed from: b */
        TextView f47896b;

        /* renamed from: c */
        TextView f47897c;

        /* renamed from: d */
        TextView f47898d;

        /* renamed from: e */
        TextView f47899e;

        /* renamed from: f */
        TextView f47900f;

        /* renamed from: g */
        RelativeLayout f47901g;

        /* renamed from: h */
        LinearLayout f47902h;

        /* renamed from: i */
        FrameLayout f47903i;

        public C13785b(View view) {
            super(view);
            this.f47895a = (ImageView) view.findViewById(C13465R.C13468id.iv_logo);
            this.f47897c = (TextView) view.findViewById(C13465R.C13468id.tv_groupid);
            this.f47898d = (TextView) view.findViewById(C13465R.C13468id.tv_addmenbers);
            this.f47899e = (TextView) view.findViewById(C13465R.C13468id.tv_mgrset);
            this.f47896b = (TextView) view.findViewById(C13465R.C13468id.tv_name);
            this.f47902h = (LinearLayout) view.findViewById(C13465R.C13468id.layout_role);
            this.f47900f = (TextView) view.findViewById(C13465R.C13468id.tv_count);
            this.f47903i = (FrameLayout) view.findViewById(C13465R.C13468id.layout_groupName);
            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C13465R.C13468id.layout_logo);
            this.f47901g = relativeLayout;
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupDetailAdapter.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (GroupDetailAdapter.this.f47880e != null) {
                        GroupDetailAdapter.this.f47880e.mo25707g();
                    }
                }
            });
            this.f47898d.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupDetailAdapter.b.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (GroupDetailAdapter.this.f47880e != null) {
                        GroupDetailAdapter.this.f47880e.mo25705i();
                    }
                }
            });
            this.f47899e.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupDetailAdapter.b.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (GroupDetailAdapter.this.f47880e != null) {
                        GroupDetailAdapter.this.f47880e.mo25704j();
                    }
                }
            });
            this.f47903i.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupDetailAdapter.b.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (GroupDetailAdapter.this.f47880e != null) {
                        GroupDetailAdapter.this.f47880e.mo25706h();
                    }
                }
            });
            this.f47895a.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupDetailAdapter.b.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Topic topic = GroupDetailAdapter.this.f47877b;
                    if (topic != null) {
                        String groupPhoto = topic.getGroupPhoto();
                        if (GroupDetailAdapter.this.f47880e != null) {
                            GroupDetailAdapter.this.f47880e.mo25711a(groupPhoto);
                        }
                    }
                }
            });
        }
    }

    /* renamed from: com.toad.jcchat.view.GroupDetailAdapter$c */
    /* loaded from: classes5.dex */
    public interface AbstractC13791c {
        /* renamed from: a */
        void mo25711a(String str);

        /* renamed from: c */
        void mo25710c(int i);

        /* renamed from: d */
        void mo25709d(int i);

        /* renamed from: e */
        void mo25708e(int i);

        /* renamed from: g */
        void mo25707g();

        /* renamed from: h */
        void mo25706h();

        /* renamed from: i */
        void mo25705i();

        /* renamed from: j */
        void mo25704j();
    }

    public GroupDetailAdapter(Context context, Topic topic, AbstractC13791c cVar) {
        this.f47876a = context;
        this.f47877b = topic;
        this.f47880e = cVar;
        this.f47878c = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public int m25717a() {
        List<GroupMenberBean> list = this.f47879d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: a */
    public Object m25716a(int i) {
        return i == 0 ? "头部" : this.f47879d.get(i - 1);
    }

    /* renamed from: a */
    public void m25714a(List<GroupMenberBean> list) {
        this.f47879d.clear();
        this.f47879d.addAll(list);
        m25713b();
        notifyDataSetChanged();
    }

    /* renamed from: b */
    public void m25713b() {
        List<GroupMenberBean> list = this.f47879d;
        if (list != null) {
            Collections.sort(list, new Comparator<GroupMenberBean>() { // from class: com.toad.jcchat.view.GroupDetailAdapter.1
                /* renamed from: a */
                public int compare(GroupMenberBean groupMenberBean, GroupMenberBean groupMenberBean2) {
                    if (groupMenberBean2.getMembership() < groupMenberBean.getMembership()) {
                        return 1;
                    }
                    return groupMenberBean2.getMembership() == groupMenberBean.getMembership() ? 0 : -1;
                }
            });
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<GroupMenberBean> list = this.f47879d;
        if (list == null || list.size() < 1) {
            return 1;
        }
        return this.f47879d.size() + 1;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i == 0 ? 0 : 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0152, code lost:
        if (r10.getMembership() == 2) goto L40;
     */
    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(android.support.p022v7.widget.RecyclerView.ViewHolder r9, int r10) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jcchat.view.GroupDetailAdapter.onBindViewHolder(android.support.v7.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new C13785b(this.f47878c.inflate(C13465R.C13469layout.jcchat_item_groupdetail_head, viewGroup, false));
        }
        if (i != 1) {
            return null;
        }
        return new C13781a(this.f47878c.inflate(C13465R.C13469layout.jcchat_item_groupcreate, viewGroup, false));
    }
}
