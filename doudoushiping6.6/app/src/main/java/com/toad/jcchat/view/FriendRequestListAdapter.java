package com.toad.jcchat.view;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.basic.recycler.FooterData;
import co.tinode.tinodesdk.basic.recycler.FooterHolder;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.bean.FriendRequestBean;
import java.util.ArrayList;
import java.util.List;
import p477jc.helper.WeSwipeHelper;

/* loaded from: classes5.dex */
public class FriendRequestListAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    Context f47730a;

    /* renamed from: b */
    private LayoutInflater f47731b;

    /* renamed from: c */
    private List<FriendRequestBean> f47732c = new ArrayList();

    /* renamed from: d */
    private AbstractC13739b f47733d;

    /* renamed from: e */
    private FooterData f47734e;

    /* renamed from: com.toad.jcchat.view.FriendRequestListAdapter$a */
    /* loaded from: classes5.dex */
    class C13735a extends RecyclerView.ViewHolder implements WeSwipeHelper.SwipeLayoutTypeCallBack {

        /* renamed from: a */
        RoundedImageView f47735a;

        /* renamed from: b */
        ImageView f47736b;

        /* renamed from: c */
        TextView f47737c;

        /* renamed from: d */
        TextView f47738d;

        /* renamed from: e */
        TextView f47739e;

        /* renamed from: f */
        RelativeLayout f47740f;

        /* renamed from: g */
        LinearLayout f47741g;

        /* renamed from: h */
        LinearLayout f47742h;

        public C13735a(View view) {
            super(view);
            this.f47735a = (RoundedImageView) view.findViewById(C13465R.C13468id.avatar);
            this.f47736b = (ImageView) view.findViewById(C13465R.C13468id.iv_group_flag);
            this.f47737c = (TextView) view.findViewById(C13465R.C13468id.tv_title);
            this.f47738d = (TextView) view.findViewById(C13465R.C13468id.tv_status);
            this.f47739e = (TextView) view.findViewById(C13465R.C13468id.tv_delete);
            this.f47740f = (RelativeLayout) view.findViewById(C13465R.C13468id.slide_itemView);
            this.f47741g = (LinearLayout) view.findViewById(C13465R.C13468id.item_content);
            this.f47742h = (LinearLayout) view.findViewById(C13465R.C13468id.slide);
            this.f47735a.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.FriendRequestListAdapter.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (FriendRequestListAdapter.this.f47733d != null) {
                        FriendRequestListAdapter.this.f47733d.mo25761c(C13735a.this.getLayoutPosition());
                    }
                }
            });
            this.f47739e.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.FriendRequestListAdapter.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (FriendRequestListAdapter.this.f47733d != null) {
                        FriendRequestListAdapter.this.f47733d.mo25762b(C13735a.this.getLayoutPosition());
                    }
                }
            });
            this.f47741g.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.FriendRequestListAdapter.a.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (FriendRequestListAdapter.this.f47733d != null) {
                        FriendRequestListAdapter.this.f47733d.mo25763a(C13735a.this.getLayoutPosition());
                    }
                }
            });
        }

        @Override // p477jc.helper.WeSwipeHelper.SwipeLayoutTypeCallBack
        public float getSwipeWidth() {
            return JCUtil.dip2px(FriendRequestListAdapter.this.f47730a, 80.0f);
        }

        @Override // p477jc.helper.WeSwipeHelper.SwipeLayoutTypeCallBack
        public View needSwipeLayout() {
            return this.f47740f;
        }

        @Override // p477jc.helper.WeSwipeHelper.SwipeLayoutTypeCallBack
        public View onScreenView() {
            return this.f47741g;
        }
    }

    /* renamed from: com.toad.jcchat.view.FriendRequestListAdapter$b */
    /* loaded from: classes5.dex */
    public interface AbstractC13739b {
        /* renamed from: a */
        void mo25763a(int i);

        /* renamed from: b */
        void mo25762b(int i);

        /* renamed from: c */
        void mo25761c(int i);
    }

    public FriendRequestListAdapter(Context context, AbstractC13739b bVar) {
        this.f47730a = context;
        this.f47733d = bVar;
        this.f47731b = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public Object m25768a(int i) {
        return this.f47732c.get(i);
    }

    /* renamed from: a */
    public void m25769a() {
        this.f47732c.clear();
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m25767a(FooterData footerData) {
        this.f47734e = footerData;
        notifyItemChanged(getItemCount() - 1);
    }

    /* renamed from: a */
    public void m25766a(FriendRequestBean friendRequestBean) {
        List<FriendRequestBean> list;
        if (friendRequestBean != null && (list = this.f47732c) != null) {
            list.remove(friendRequestBean);
            notifyDataSetChanged();
        }
    }

    /* renamed from: a */
    public void m25764a(List<FriendRequestBean> list) {
        this.f47732c.addAll(list);
        notifyDataSetChanged();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<FriendRequestBean> list = this.f47732c;
        int i = 0;
        if (list == null || list.size() < 1) {
            return 0;
        }
        int size = this.f47732c.size();
        if (this.f47734e != null) {
            i = 1;
        }
        return size + i;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        List<FriendRequestBean> list = this.f47732c;
        return (list == null || i >= list.size()) ? 2 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x008e, code lost:
        if (r13.getStatus() == 4) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ac, code lost:
        if (r13.getStatus() == 4) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e1, code lost:
        if (r13.getStatus() == 4) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e3, code lost:
        r13 = r12.f47738d;
        r0 = "被删除";
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0124, code lost:
        if (r13.getStatus() == 4) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0126, code lost:
        r13 = r12.f47738d;
        r0 = "已删除";
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x012b, code lost:
        r12.f47738d.setText("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:?, code lost:
        return;
     */
    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(android.support.p022v7.widget.RecyclerView.ViewHolder r12, int r13) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jcchat.view.FriendRequestListAdapter.onBindViewHolder(android.support.v7.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new C13735a(this.f47731b.inflate(C13465R.C13469layout.jcchat_item_friendrequest_msg, viewGroup, false));
        }
        if (i != 2) {
            return null;
        }
        return new FooterHolder(this.f47731b.inflate(C13465R.C13469layout.jcchat_layout_footer, viewGroup, false));
    }
}
