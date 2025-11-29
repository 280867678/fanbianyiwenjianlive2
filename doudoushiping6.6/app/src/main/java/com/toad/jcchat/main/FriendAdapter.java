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
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.PinyinUtil;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.model.JCCoreUserData;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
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
public class FriendAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    Context f47511a;

    /* renamed from: b */
    AbstractC13663d f47512b;

    /* renamed from: c */
    SlideBar f47513c;

    /* renamed from: d */
    private LayoutInflater f47514d;

    /* renamed from: e */
    private List<JCCoreUserData> f47515e = new ArrayList();

    /* renamed from: f */
    private Map<String, Integer> f47516f;

    /* renamed from: com.toad.jcchat.main.FriendAdapter$a */
    /* loaded from: classes5.dex */
    class C13656a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        RelativeLayout f47521a;

        /* renamed from: b */
        TextView f47522b;

        /* renamed from: c */
        TextView f47523c;

        /* renamed from: d */
        TextView f47524d;

        /* renamed from: e */
        ImageView f47525e;

        /* renamed from: f */
        ImageView f47526f;

        public C13656a(View view) {
            super(view);
            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C13465R.C13468id.layout_item);
            this.f47521a = relativeLayout;
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.main.FriendAdapter.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    C13656a aVar = C13656a.this;
                    AbstractC13663d dVar = FriendAdapter.this.f47512b;
                    if (dVar != null) {
                        dVar.mo25837b(aVar.getLayoutPosition());
                    }
                }
            });
            ImageView imageView = (ImageView) view.findViewById(C13465R.C13468id.iv_logo);
            this.f47525e = imageView;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.main.FriendAdapter.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    C13656a aVar = C13656a.this;
                    AbstractC13663d dVar = FriendAdapter.this.f47512b;
                    if (dVar != null) {
                        dVar.mo25836c(aVar.getLayoutPosition());
                    }
                }
            });
            this.f47522b = (TextView) view.findViewById(C13465R.C13468id.tv_title);
            this.f47523c = (TextView) view.findViewById(C13465R.C13468id.tv_line);
            this.f47526f = (ImageView) view.findViewById(C13465R.C13468id.iv_online);
            this.f47524d = (TextView) view.findViewById(C13465R.C13468id.tv_index);
        }
    }

    /* renamed from: com.toad.jcchat.main.FriendAdapter$b */
    /* loaded from: classes5.dex */
    class C13659b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        LinearLayout f47532a;

        /* renamed from: b */
        TextView f47533b;

        C13659b(View view) {
            super(view);
            this.f47533b = (TextView) view.findViewById(C13465R.C13468id.tv_unread);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(C13465R.C13468id.layout_item);
            this.f47532a = linearLayout;
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.main.FriendAdapter.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    C13659b bVar = C13659b.this;
                    AbstractC13663d dVar = FriendAdapter.this.f47512b;
                    if (dVar != null) {
                        dVar.mo25837b(bVar.getLayoutPosition());
                    }
                }
            });
        }
    }

    /* renamed from: com.toad.jcchat.main.FriendAdapter$c */
    /* loaded from: classes5.dex */
    class C13661c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        LinearLayout f47537a;

        public C13661c(View view) {
            super(view);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(C13465R.C13468id.layout_item);
            this.f47537a = linearLayout;
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.main.FriendAdapter.c.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    C13661c cVar = C13661c.this;
                    AbstractC13663d dVar = FriendAdapter.this.f47512b;
                    if (dVar != null) {
                        dVar.mo25837b(cVar.getLayoutPosition());
                    }
                }
            });
        }
    }

    /* renamed from: com.toad.jcchat.main.FriendAdapter$d */
    /* loaded from: classes5.dex */
    public interface AbstractC13663d {
        /* renamed from: b */
        void mo25837b(int i);

        /* renamed from: c */
        void mo25836c(int i);
    }

    public FriendAdapter(Context context, SlideBar slideBar, AbstractC13663d dVar) {
        this.f47511a = context;
        this.f47513c = slideBar;
        this.f47512b = dVar;
        this.f47514d = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public int m25849a(String str) {
        if (this.f47516f.containsKey(str)) {
            return this.f47516f.get(str).intValue();
        }
        return -1;
    }

    /* renamed from: a */
    public String m25850a(int i) {
        Object b = m25847b(i);
        return b instanceof JCCoreUserData ? PinyinUtil.formatAlpha(((JCCoreUserData) b).getNickname()) : "";
    }

    /* renamed from: a */
    public void m25851a() {
        if (this.f47515e != null) {
            notifyDataSetChanged();
        }
    }

    /* renamed from: a */
    public void m25848a(List<JCCoreUserData> list) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                JCCoreUserData jCCoreUserData = list.get(size);
                jCCoreUserData.setIndex(PinyinUtil.formatAlpha(jCCoreUserData.getNickname()));
            }
            Collections.sort(list, new Comparator<JCCoreUserData>() { // from class: com.toad.jcchat.main.FriendAdapter.1
                /* renamed from: a */
                public int compare(JCCoreUserData jCCoreUserData2, JCCoreUserData jCCoreUserData3) {
                    return jCCoreUserData2.getIndex().compareToIgnoreCase(jCCoreUserData3.getIndex());
                }
            });
            Collections.sort(list, new Comparator<JCCoreUserData>() { // from class: com.toad.jcchat.main.FriendAdapter.2
                /* renamed from: a */
                public int compare(JCCoreUserData jCCoreUserData2, JCCoreUserData jCCoreUserData3) {
                    if (!jCCoreUserData2.getIndex().equals("#") || jCCoreUserData3.getIndex().equals("#")) {
                        return (jCCoreUserData2.getIndex().equals("#") || !jCCoreUserData3.getIndex().equals("#")) ? 0 : -1;
                    }
                    return 1;
                }
            });
            Collections.sort(this.f47515e, new Comparator<JCCoreUserData>() { // from class: com.toad.jcchat.main.FriendAdapter.3
                /* renamed from: a */
                public int compare(JCCoreUserData jCCoreUserData2, JCCoreUserData jCCoreUserData3) {
                    if (!jCCoreUserData2.getIndex().equals(jCCoreUserData3.getIndex())) {
                        return 0;
                    }
                    String str = Tinode.TOPIC_USR_PREFIX + jCCoreUserData2.getTinodeIdEncode();
                    String str2 = Tinode.TOPIC_USR_PREFIX + jCCoreUserData3.getTinodeIdEncode();
                    boolean isTopicOnline = Cache.getTinode().isHasTopicOnline(str) ? Cache.getTinode().isTopicOnline(str) : jCCoreUserData2.getOnlineStatus() == 1;
                    boolean isTopicOnline2 = Cache.getTinode().isHasTopicOnline(str2) ? Cache.getTinode().isTopicOnline(str2) : jCCoreUserData3.getOnlineStatus() == 1;
                    if (!isTopicOnline2 || isTopicOnline) {
                        return isTopicOnline == isTopicOnline2 ? 0 : -1;
                    }
                    return 1;
                }
            });
            this.f47516f = new HashMap();
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                this.f47516f.put(list.get(size2).getIndex(), Integer.valueOf(size2 + 2));
            }
            String[] strArr = (String[]) this.f47516f.keySet().toArray(new String[0]);
            Arrays.sort(strArr, new Comparator<String>() { // from class: com.toad.jcchat.main.FriendAdapter.4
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
            this.f47513c.setLetters(strArr);
            this.f47513c.requestLayout();
            this.f47515e.clear();
            this.f47515e.addAll(list);
            notifyDataSetChanged();
        }
    }

    /* renamed from: b */
    public Object m25847b(int i) {
        if (i < 2) {
            return i == 0 ? "好友请求" : i == 1 ? "群聊" : "非法";
        }
        int i2 = i - 2;
        List<JCCoreUserData> list = this.f47515e;
        if (list != null && i2 <= list.size()) {
            try {
                return this.f47515e.get(i2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<JCCoreUserData> list = this.f47515e;
        if (list == null || list.size() < 1) {
            return 2;
        }
        return this.f47515e.size() + 2;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ImageView imageView;
        int i2;
        int i3 = 0;
        if (viewHolder instanceof C13656a) {
            C13656a aVar = (C13656a) viewHolder;
            JCCoreUserData jCCoreUserData = (JCCoreUserData) m25847b(i);
            JCCoreUserData jCCoreUserData2 = null;
            Object b = m25847b(i - 1);
            if (b instanceof JCCoreUserData) {
                jCCoreUserData2 = (JCCoreUserData) b;
            }
            if (jCCoreUserData2 == null || !jCCoreUserData2.getIndex().equalsIgnoreCase(jCCoreUserData.getIndex())) {
                aVar.f47524d.setText(jCCoreUserData.getIndex());
                aVar.f47524d.setVisibility(0);
            } else {
                aVar.f47524d.setVisibility(8);
            }
            aVar.f47522b.setText("" + jCCoreUserData.getNickname());
            Glide.with(this.f47511a).load(jCCoreUserData.getLogo()).apply(new RequestOptions().circleCrop().placeholder(C13465R.C13467drawable.jcchat_bg_pictureloading_big).error(C13465R.C13467drawable.jcchat_photo_right_circle)).into(aVar.f47525e);
            String str = Tinode.TOPIC_USR_PREFIX + jCCoreUserData.getTinodeIdEncode();
            if (!Cache.getTinode().isHasTopicOnline(str) ? jCCoreUserData.getOnlineStatus() != 1 : !Cache.getTinode().isTopicOnline(str)) {
                aVar.f47523c.setText("离线");
                imageView = aVar.f47526f;
                i2 = C13465R.C13467drawable.jcchat_shape_icon_offline;
            } else {
                aVar.f47523c.setText("在线");
                imageView = aVar.f47526f;
                i2 = C13465R.C13467drawable.jcchat_shape_icon_online;
            }
            imageView.setImageResource(i2);
        } else if (viewHolder instanceof C13659b) {
            C13659b bVar = (C13659b) viewHolder;
            int o = C13472a.m26100a().m26044o();
            bVar.f47533b.setText("" + o);
            TextView textView = bVar.f47533b;
            if (o <= 0) {
                i3 = 8;
            }
            textView.setVisibility(i3);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new C13659b(this.f47514d.inflate(C13465R.C13469layout.jcchat_item_friendrequest, viewGroup, false));
        }
        if (i == 1) {
            return new C13661c(this.f47514d.inflate(C13465R.C13469layout.jcchat_item_groupchat, viewGroup, false));
        }
        if (i != 2) {
            return null;
        }
        return new C13656a(this.f47514d.inflate(C13465R.C13469layout.jcchat_item_friend, viewGroup, false));
    }
}
