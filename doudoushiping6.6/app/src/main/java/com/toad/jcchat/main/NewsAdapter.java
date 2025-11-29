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
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.model.MsgServerData;
import co.tinode.tinodesdk.model.MsgServerPres;
import co.tinode.tinodesdk.model.TopicData;
import com.toad.jcchat.C13465R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p477jc.helper.WeSwipeHelper;

/* loaded from: classes5.dex */
public class NewsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    Context f47555a;

    /* renamed from: b */
    private LayoutInflater f47556b;

    /* renamed from: c */
    private List<Topic> f47557c = new ArrayList();

    /* renamed from: d */
    private AbstractC13674b f47558d;

    /* renamed from: com.toad.jcchat.main.NewsAdapter$a */
    /* loaded from: classes5.dex */
    class C13671a extends RecyclerView.ViewHolder implements WeSwipeHelper.SwipeLayoutTypeCallBack {

        /* renamed from: a */
        RelativeLayout f47560a;

        /* renamed from: b */
        LinearLayout f47561b;

        /* renamed from: c */
        LinearLayout f47562c;

        /* renamed from: d */
        TextView f47563d;

        /* renamed from: e */
        TextView f47564e;

        /* renamed from: f */
        TextView f47565f;

        /* renamed from: g */
        TextView f47566g;

        /* renamed from: h */
        TextView f47567h;

        /* renamed from: i */
        ImageView f47568i;

        /* renamed from: j */
        ImageView f47569j;

        /* renamed from: k */
        ImageView f47570k;

        C13671a(View view) {
            super(view);
            this.f47570k = (ImageView) view.findViewById(C13465R.C13468id.iv_group_flag);
            this.f47560a = (RelativeLayout) view.findViewById(C13465R.C13468id.slide_itemView);
            this.f47561b = (LinearLayout) view.findViewById(C13465R.C13468id.item_content);
            this.f47562c = (LinearLayout) view.findViewById(C13465R.C13468id.slide);
            this.f47563d = (TextView) view.findViewById(C13465R.C13468id.tv_title);
            this.f47564e = (TextView) view.findViewById(C13465R.C13468id.tv_lastuse);
            this.f47565f = (TextView) view.findViewById(C13465R.C13468id.ui_unread);
            this.f47568i = (ImageView) view.findViewById(C13465R.C13468id.iv_logo);
            this.f47569j = (ImageView) view.findViewById(C13465R.C13468id.iv_online);
            this.f47566g = (TextView) view.findViewById(C13465R.C13468id.tv_message);
            this.f47567h = (TextView) view.findViewById(C13465R.C13468id.tv_delete);
            this.f47560a.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.main.NewsAdapter.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (NewsAdapter.this.f47558d != null) {
                        NewsAdapter.this.f47558d.mo25820b(C13671a.this.getLayoutPosition());
                    }
                }
            });
            this.f47567h.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.main.NewsAdapter.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (NewsAdapter.this.f47558d != null) {
                        NewsAdapter.this.f47558d.mo25818c(C13671a.this.getLayoutPosition());
                    }
                }
            });
        }

        @Override // p477jc.helper.WeSwipeHelper.SwipeLayoutTypeCallBack
        public float getSwipeWidth() {
            return JCUtil.dip2px(NewsAdapter.this.f47555a, 91.0f);
        }

        @Override // p477jc.helper.WeSwipeHelper.SwipeLayoutTypeCallBack
        public View needSwipeLayout() {
            return this.f47560a;
        }

        @Override // p477jc.helper.WeSwipeHelper.SwipeLayoutTypeCallBack
        public View onScreenView() {
            return this.f47561b;
        }
    }

    /* renamed from: com.toad.jcchat.main.NewsAdapter$b */
    /* loaded from: classes5.dex */
    public interface AbstractC13674b {
        /* renamed from: b */
        void mo25820b(int i);

        /* renamed from: c */
        void mo25818c(int i);
    }

    public NewsAdapter(Context context, List<Topic> list, AbstractC13674b bVar) {
        this.f47555a = context;
        this.f47558d = bVar;
        this.f47556b = LayoutInflater.from(context);
    }

    /* renamed from: b */
    private void m25828b() {
        List<Topic> list = this.f47557c;
        if (list != null) {
            Collections.sort(list, new Comparator<Topic>() { // from class: com.toad.jcchat.main.NewsAdapter.1
                /* renamed from: a */
                public int compare(Topic topic, Topic topic2) {
                    if (topic2.getMsgTime() == null) {
                        return -1;
                    }
                    return (topic.getMsgTime() != null && topic2.getMsgTime().getTime() <= topic.getMsgTime().getTime()) ? -1 : 1;
                }
            });
        }
    }

    /* renamed from: a */
    public int m25834a() {
        List<Topic> list = this.f47557c;
        int i = 0;
        if (list == null) {
            return 0;
        }
        for (Topic topic : list) {
            i += topic.getUnreadCount();
        }
        return i;
    }

    /* renamed from: a */
    public Object m25833a(int i) {
        List<Topic> list = this.f47557c;
        Topic topic = null;
        if (list == null) {
            return null;
        }
        if (i >= 0 && i < list.size()) {
            topic = this.f47557c.remove(i);
        }
        notifyItemRemoved(i);
        return topic;
    }

    /* renamed from: a */
    public void m25832a(MsgServerData msgServerData) {
        Topic topic = Cache.getTinode().getTopic(TopicData.data2Object(msgServerData));
        if (topic != null || this.f47557c == null) {
            if (!this.f47557c.contains(topic)) {
                this.f47557c.add(0, topic);
            }
            m25828b();
            notifyItemRangeChanged(0, this.f47557c.size());
        }
    }

    /* renamed from: a */
    public void m25831a(MsgServerPres msgServerPres) {
        List<Topic> list;
        if (msgServerPres.what.equals("msg")) {
            Topic topic = Cache.getTinode().getTopic(TopicData.pres2Object(msgServerPres));
            if (topic != null && (list = this.f47557c) != null) {
                if (!list.contains(topic)) {
                    this.f47557c.add(0, topic);
                }
                m25828b();
            } else {
                return;
            }
        } else if (!msgServerPres.what.equals("on") && !msgServerPres.what.equals("off")) {
            return;
        }
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m25829a(List<Topic> list) {
        this.f47557c.clear();
        this.f47557c.addAll(list);
        m25828b();
        notifyDataSetChanged();
    }

    /* renamed from: b */
    public Object m25827b(int i) {
        return this.f47557c.get(i);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Topic> list = this.f47557c;
        if (list == null || list.size() < 1) {
            return 0;
        }
        return this.f47557c.size();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02b8  */
    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(android.support.p022v7.widget.RecyclerView.ViewHolder r18, int r19) {
        /*
            Method dump skipped, instructions count: 743
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jcchat.main.NewsAdapter.onBindViewHolder(android.support.v7.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 0) {
            return null;
        }
        return new C13671a(this.f47556b.inflate(C13465R.C13469layout.jcchat_item_conversation, viewGroup, false));
    }
}
