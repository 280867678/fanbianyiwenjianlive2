package com.toad.jcchat.main;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.model.GroupBean;
import co.tinode.tinodesdk.model.JCCoreUserData;
import co.tinode.tinodesdk.p041db.MessageDb;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class NewsSearchAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    Context f47635a;

    /* renamed from: c */
    private LayoutInflater f47637c;

    /* renamed from: e */
    private AbstractC13710d f47639e;

    /* renamed from: d */
    private List<Object> f47638d = new ArrayList();

    /* renamed from: b */
    String f47636b = "";

    /* renamed from: com.toad.jcchat.main.NewsSearchAdapter$a */
    /* loaded from: classes5.dex */
    class C13703a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        RelativeLayout f47640a;

        /* renamed from: b */
        TextView f47641b;

        /* renamed from: c */
        TextView f47642c;

        /* renamed from: d */
        TextView f47643d;

        /* renamed from: e */
        ImageView f47644e;

        /* renamed from: f */
        ImageView f47645f;

        public C13703a(View view) {
            super(view);
            this.f47640a = (RelativeLayout) view.findViewById(C13465R.C13468id.layout_item);
            TextView textView = (TextView) view.findViewById(C13465R.C13468id.tv_index);
            this.f47643d = textView;
            textView.setVisibility(8);
            this.f47645f = (ImageView) view.findViewById(C13465R.C13468id.iv_online);
            this.f47640a.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.main.NewsSearchAdapter.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (NewsSearchAdapter.this.f47639e != null) {
                        NewsSearchAdapter.this.f47639e.mo25776a(C13703a.this.getLayoutPosition());
                    }
                }
            });
            ImageView imageView = (ImageView) view.findViewById(C13465R.C13468id.iv_logo);
            this.f47644e = imageView;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.main.NewsSearchAdapter.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (NewsSearchAdapter.this.f47639e != null) {
                        NewsSearchAdapter.this.f47639e.mo25775b(C13703a.this.getLayoutPosition());
                    }
                }
            });
            this.f47641b = (TextView) view.findViewById(C13465R.C13468id.tv_title);
            this.f47642c = (TextView) view.findViewById(C13465R.C13468id.tv_line);
        }
    }

    /* renamed from: com.toad.jcchat.main.NewsSearchAdapter$b */
    /* loaded from: classes5.dex */
    class C13706b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        LinearLayout f47651a;

        /* renamed from: b */
        TextView f47652b;

        /* renamed from: c */
        TextView f47653c;

        /* renamed from: d */
        ImageView f47654d;

        public C13706b(View view) {
            super(view);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(C13465R.C13468id.layout_item);
            this.f47651a = linearLayout;
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.main.NewsSearchAdapter.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (NewsSearchAdapter.this.f47639e != null) {
                        NewsSearchAdapter.this.f47639e.mo25776a(C13706b.this.getLayoutPosition());
                    }
                }
            });
            this.f47654d = (ImageView) view.findViewById(C13465R.C13468id.iv_logo);
            this.f47652b = (TextView) view.findViewById(C13465R.C13468id.tv_title);
            this.f47653c = (TextView) view.findViewById(C13465R.C13468id.tv_index);
        }
    }

    /* renamed from: com.toad.jcchat.main.NewsSearchAdapter$c */
    /* loaded from: classes5.dex */
    class C13708c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        LinearLayout f47658a;

        /* renamed from: b */
        TextView f47659b;

        /* renamed from: c */
        TextView f47660c;

        /* renamed from: d */
        TextView f47661d;

        /* renamed from: e */
        TextView f47662e;

        /* renamed from: f */
        ImageView f47663f;

        /* renamed from: g */
        ImageView f47664g;

        /* renamed from: h */
        ImageView f47665h;

        public C13708c(View view) {
            super(view);
            this.f47659b = (TextView) view.findViewById(C13465R.C13468id.tv_title);
            this.f47660c = (TextView) view.findViewById(C13465R.C13468id.tv_lastuse);
            this.f47661d = (TextView) view.findViewById(C13465R.C13468id.ui_unread);
            this.f47665h = (ImageView) view.findViewById(C13465R.C13468id.iv_group_flag);
            this.f47658a = (LinearLayout) view.findViewById(C13465R.C13468id.item_content);
            this.f47663f = (ImageView) view.findViewById(C13465R.C13468id.iv_logo);
            this.f47662e = (TextView) view.findViewById(C13465R.C13468id.tv_message);
            ImageView imageView = (ImageView) view.findViewById(C13465R.C13468id.iv_online);
            this.f47664g = imageView;
            imageView.setVisibility(8);
            this.f47658a.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.main.NewsSearchAdapter.c.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (NewsSearchAdapter.this.f47639e != null) {
                        NewsSearchAdapter.this.f47639e.mo25776a(C13708c.this.getLayoutPosition());
                    }
                }
            });
        }
    }

    /* renamed from: com.toad.jcchat.main.NewsSearchAdapter$d */
    /* loaded from: classes5.dex */
    public interface AbstractC13710d {
        /* renamed from: a */
        void mo25776a(int i);

        /* renamed from: b */
        void mo25775b(int i);
    }

    /* renamed from: com.toad.jcchat.main.NewsSearchAdapter$e */
    /* loaded from: classes5.dex */
    class C13711e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f47669a;

        public C13711e(View view) {
            super(view);
            this.f47669a = (TextView) view.findViewById(C13465R.C13468id.tv_title);
        }
    }

    public NewsSearchAdapter(Context context, AbstractC13710d dVar) {
        this.f47635a = context;
        this.f47639e = dVar;
        this.f47637c = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public Object m25779a(int i) {
        return this.f47638d.get(i);
    }

    /* renamed from: a */
    public void m25780a() {
        this.f47638d.clear();
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m25777a(String str) {
        this.f47636b = str;
        this.f47638d.clear();
        if (JCCoreHttpInterface.isNull(str)) {
            notifyDataSetChanged();
            return;
        }
        List<JCCoreUserData> j = C13472a.m26100a().m26049j();
        ArrayList arrayList = new ArrayList();
        for (JCCoreUserData jCCoreUserData : j) {
            if (!("" + jCCoreUserData.getName()).contains(str)) {
                if (("" + jCCoreUserData.getNickname()).contains(str)) {
                }
            }
            arrayList.add(jCCoreUserData);
        }
        if (arrayList.size() > 0) {
            this.f47638d.add("好友");
            this.f47638d.addAll(arrayList);
        }
        List<GroupBean> k = C13472a.m26100a().m26048k();
        ArrayList arrayList2 = new ArrayList();
        for (GroupBean groupBean : k) {
            if (("" + groupBean.getName()).contains(str)) {
                arrayList2.add(groupBean);
            }
        }
        if (arrayList2.size() > 0) {
            this.f47638d.add("群聊");
            this.f47638d.addAll(arrayList2);
        }
        List<StoredMessage> loadSearch = MessageDb.loadSearch(str);
        if (loadSearch.size() > 0) {
            this.f47638d.add("消息记录");
            this.f47638d.addAll(loadSearch);
        }
        notifyDataSetChanged();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Object> list = this.f47638d;
        if (list == null || list.size() < 1) {
            return 0;
        }
        return this.f47638d.size();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        Object a = m25779a(i);
        if (a instanceof String) {
            return 0;
        }
        if (a instanceof JCCoreUserData) {
            return 1;
        }
        if (a instanceof StoredMessage) {
            return 2;
        }
        return a instanceof GroupBean ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02eb  */
    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(android.support.p022v7.widget.RecyclerView.ViewHolder r9, int r10) {
        /*
            Method dump skipped, instructions count: 753
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jcchat.main.NewsSearchAdapter.onBindViewHolder(android.support.v7.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new C13711e(this.f47637c.inflate(C13465R.C13469layout.jcchat_item_globalsearch_title, viewGroup, false));
        }
        if (i == 1) {
            return new C13703a(this.f47637c.inflate(C13465R.C13469layout.jcchat_item_friend, viewGroup, false));
        }
        if (i == 2) {
            return new C13708c(this.f47637c.inflate(C13465R.C13469layout.jcchat_item_conversation, viewGroup, false));
        }
        if (i != 3) {
            return null;
        }
        return new C13706b(this.f47637c.inflate(C13465R.C13469layout.jcchat_item_grouplist, viewGroup, false));
    }
}
