package co.tinode.tindroid;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.JCUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p477jc.helper.WeSwipeHelper;

/* loaded from: classes2.dex */
public class MyAgentConversationAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f3739a;

    /* renamed from: b */
    public LayoutInflater f3740b;

    /* renamed from: c */
    public List<Topic> f3741c;

    /* renamed from: d */
    public OnWidgetsClickListener f3742d;

    /* loaded from: classes2.dex */
    public class ConversationViewHolder extends RecyclerView.ViewHolder implements WeSwipeHelper.SwipeLayoutTypeCallBack {
        public LinearLayout item_content;
        public ImageView iv_group_flag;
        public ImageView iv_logo;
        public ImageView iv_online;
        public LinearLayout slide;
        public RelativeLayout slide_itemView;
        public TextView tv_delete;
        public TextView tv_lastuse;
        public TextView tv_message;
        public TextView tv_title;
        public TextView ui_unread;

        public ConversationViewHolder(View view) {
            super(view);
            this.iv_group_flag = (ImageView) view.findViewById(C1528R.C1531id.iv_group_flag);
            this.slide_itemView = (RelativeLayout) view.findViewById(C1528R.C1531id.slide_itemView);
            this.item_content = (LinearLayout) view.findViewById(C1528R.C1531id.item_content);
            this.slide = (LinearLayout) view.findViewById(C1528R.C1531id.slide);
            this.tv_title = (TextView) view.findViewById(C1528R.C1531id.tv_title);
            this.tv_lastuse = (TextView) view.findViewById(C1528R.C1531id.tv_lastuse);
            this.ui_unread = (TextView) view.findViewById(C1528R.C1531id.ui_unread);
            this.iv_logo = (ImageView) view.findViewById(C1528R.C1531id.iv_logo);
            this.iv_online = (ImageView) view.findViewById(C1528R.C1531id.iv_online);
            this.tv_message = (TextView) view.findViewById(C1528R.C1531id.tv_message);
            this.tv_delete = (TextView) view.findViewById(C1528R.C1531id.tv_delete);
            this.slide_itemView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MyAgentConversationAdapter.ConversationViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ConversationViewHolder conversationViewHolder = ConversationViewHolder.this;
                    OnWidgetsClickListener onWidgetsClickListener = MyAgentConversationAdapter.this.f3742d;
                    if (onWidgetsClickListener != null) {
                        onWidgetsClickListener.onWidgetsClick(conversationViewHolder.getLayoutPosition());
                    }
                }
            });
            this.tv_delete.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MyAgentConversationAdapter.ConversationViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ConversationViewHolder conversationViewHolder = ConversationViewHolder.this;
                    OnWidgetsClickListener onWidgetsClickListener = MyAgentConversationAdapter.this.f3742d;
                    if (onWidgetsClickListener != null) {
                        onWidgetsClickListener.onWidgetsLongClick(conversationViewHolder.getLayoutPosition());
                    }
                }
            });
        }

        @Override // p477jc.helper.WeSwipeHelper.SwipeLayoutTypeCallBack
        public float getSwipeWidth() {
            return JCUtil.dip2px(MyAgentConversationAdapter.this.f3739a, 91.0f);
        }

        @Override // p477jc.helper.WeSwipeHelper.SwipeLayoutTypeCallBack
        public View needSwipeLayout() {
            return this.slide_itemView;
        }

        @Override // p477jc.helper.WeSwipeHelper.SwipeLayoutTypeCallBack
        public View onScreenView() {
            return this.item_content;
        }
    }

    /* loaded from: classes2.dex */
    public interface OnWidgetsClickListener {
        void onWidgetsClick(int i);

        void onWidgetsLongClick(int i);
    }

    public MyAgentConversationAdapter(Context context, List<Topic> list, OnWidgetsClickListener onWidgetsClickListener) {
        ArrayList arrayList = new ArrayList();
        this.f3741c = arrayList;
        this.f3739a = context;
        arrayList.addAll(list);
        this.f3742d = onWidgetsClickListener;
        this.f3740b = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public Object m68535a(int i) {
        List<Topic> list = this.f3741c;
        Topic topic = null;
        if (list == null) {
            return null;
        }
        if (i >= 0 && i < list.size()) {
            topic = this.f3741c.remove(i);
        }
        notifyItemRemoved(i);
        return topic;
    }

    /* renamed from: a */
    public void m68534a(List<Topic> list) {
        this.f3741c.clear();
        this.f3741c.addAll(list);
        List<Topic> list2 = this.f3741c;
        if (list2 != null) {
            Collections.sort(list2, new Comparator<Topic>() { // from class: co.tinode.tindroid.MyAgentConversationAdapter.1
                public int compare(Topic topic, Topic topic2) {
                    if (topic2.getMsgTime() == null) {
                        return -1;
                    }
                    return (topic.getMsgTime() != null && topic2.getMsgTime().getTime() <= topic.getMsgTime().getTime()) ? -1 : 1;
                }
            });
        }
        notifyDataSetChanged();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Topic> list = this.f3741c;
        if (list == null || list.size() < 1) {
            return 0;
        }
        return this.f3741c.size();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a5  */
    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(android.support.p022v7.widget.RecyclerView.ViewHolder r10, int r11) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.MyAgentConversationAdapter.onBindViewHolder(android.support.v7.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 0) {
            return null;
        }
        return new ConversationViewHolder(this.f3740b.inflate(C1528R.C1532layout.ui_item_conversation, viewGroup, false));
    }
}
