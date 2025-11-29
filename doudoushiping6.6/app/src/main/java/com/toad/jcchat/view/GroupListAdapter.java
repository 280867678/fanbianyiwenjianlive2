package com.toad.jcchat.view;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.PinyinUtil;
import co.tinode.tinodesdk.model.GroupBean;
import com.toad.jcchat.C13465R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p477jc.glide.Glide;
import p477jc.glide.request.RequestOptions;
import p477jc.slidebar.SlideBar;

/* loaded from: classes5.dex */
public class GroupListAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    Context f47973a;

    /* renamed from: b */
    AbstractC13822b f47974b;

    /* renamed from: c */
    SlideBar f47975c;

    /* renamed from: d */
    private LayoutInflater f47976d;

    /* renamed from: e */
    private List<GroupBean> f47977e = new ArrayList();

    /* renamed from: f */
    private Map<String, Integer> f47978f;

    /* renamed from: com.toad.jcchat.view.GroupListAdapter$a */
    /* loaded from: classes5.dex */
    class C13820a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        LinearLayout f47982a;

        /* renamed from: b */
        TextView f47983b;

        /* renamed from: c */
        TextView f47984c;

        /* renamed from: d */
        ImageView f47985d;

        public C13820a(View view) {
            super(view);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(C13465R.C13468id.layout_item);
            this.f47982a = linearLayout;
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupListAdapter.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    C13820a aVar = C13820a.this;
                    AbstractC13822b bVar = GroupListAdapter.this.f47974b;
                    if (bVar != null) {
                        bVar.mo25690a(aVar.getLayoutPosition());
                    }
                }
            });
            this.f47985d = (ImageView) view.findViewById(C13465R.C13468id.iv_logo);
            this.f47983b = (TextView) view.findViewById(C13465R.C13468id.tv_title);
            this.f47984c = (TextView) view.findViewById(C13465R.C13468id.tv_index);
        }
    }

    /* renamed from: com.toad.jcchat.view.GroupListAdapter$b */
    /* loaded from: classes5.dex */
    public interface AbstractC13822b {
        /* renamed from: a */
        void mo25690a(int i);
    }

    public GroupListAdapter(Context context, SlideBar slideBar) {
        this.f47973a = context;
        this.f47975c = slideBar;
        this.f47976d = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public int m25696a(String str) {
        if (this.f47978f.containsKey(str)) {
            return this.f47978f.get(str).intValue();
        }
        return -1;
    }

    /* renamed from: a */
    public String m25698a(int i) {
        GroupBean b = m25694b(i);
        return b instanceof GroupBean ? PinyinUtil.formatAlpha(b.getName()) : "";
    }

    /* renamed from: a */
    public void m25697a(AbstractC13822b bVar) {
        this.f47974b = bVar;
    }

    /* renamed from: a */
    public void m25695a(List<GroupBean> list) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                GroupBean groupBean = list.get(size);
                groupBean.setIndex(PinyinUtil.formatAlpha(groupBean.getName()));
            }
            Collections.sort(list, new Comparator<GroupBean>() { // from class: com.toad.jcchat.view.GroupListAdapter.1
                /* renamed from: a */
                public int compare(GroupBean groupBean2, GroupBean groupBean3) {
                    return groupBean2.getIndex().compareToIgnoreCase(groupBean3.getIndex());
                }
            });
            Collections.sort(list, new Comparator<GroupBean>() { // from class: com.toad.jcchat.view.GroupListAdapter.2
                /* renamed from: a */
                public int compare(GroupBean groupBean2, GroupBean groupBean3) {
                    if (!groupBean2.getIndex().equals("#") || groupBean3.getIndex().equals("#")) {
                        return (groupBean2.getIndex().equals("#") || !groupBean3.getIndex().equals("#")) ? 0 : -1;
                    }
                    return 1;
                }
            });
            this.f47978f = new HashMap();
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                this.f47978f.put(list.get(size2).getIndex(), Integer.valueOf(size2 + 2));
            }
            String[] strArr = (String[]) this.f47978f.keySet().toArray(new String[0]);
            Arrays.sort(strArr, new Comparator<String>() { // from class: com.toad.jcchat.view.GroupListAdapter.3
                /* renamed from: a */
                public int compare(String str, String str2) {
                    if (str.equals("#") && !str2.equals("#")) {
                        return 1;
                    }
                    if (str.equals("#") || !str2.equals("#")) {
                        return str.compareToIgnoreCase(str2);
                    }
                    return -1;
                }
            });
            this.f47975c.setLetters(strArr);
            this.f47977e.clear();
            this.f47977e.addAll(list);
            notifyDataSetChanged();
        }
    }

    /* renamed from: b */
    public GroupBean m25694b(int i) {
        List<GroupBean> list = this.f47977e;
        if (list == null || i >= list.size() || i < 0) {
            return null;
        }
        return this.f47977e.get(i);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<GroupBean> list = this.f47977e;
        if (list == null || list.size() < 1) {
            return 0;
        }
        return this.f47977e.size();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        TextView textView;
        int i2;
        if (viewHolder instanceof C13820a) {
            C13820a aVar = (C13820a) viewHolder;
            GroupBean b = m25694b(i);
            r5 = null;
            GroupBean b2 = m25694b(i - 1);
            if (b2 == null) {
            }
            if (b2 == null || !b2.getIndex().equalsIgnoreCase(b.getIndex())) {
                aVar.f47984c.setText(b.getIndex());
                textView = aVar.f47984c;
                i2 = 0;
            } else {
                textView = aVar.f47984c;
                i2 = 8;
            }
            textView.setVisibility(i2);
            TextView textView2 = aVar.f47983b;
            textView2.setText("" + b.getName());
            Glide.with(this.f47973a).load(b.getLogo()).apply(new RequestOptions().circleCrop().placeholder(C13465R.C13467drawable.jcchat_bg_pictureloading_big).error(C13465R.C13467drawable.jcchat_icon_qunliao)).into(aVar.f47985d);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 0) {
            return null;
        }
        return new C13820a(this.f47976d.inflate(C13465R.C13469layout.jcchat_item_grouplist, viewGroup, false));
    }
}
