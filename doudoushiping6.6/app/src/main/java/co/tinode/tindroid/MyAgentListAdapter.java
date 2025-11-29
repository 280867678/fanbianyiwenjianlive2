package co.tinode.tindroid;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tindroid.bean.MyAgent;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.recycler.FooterHolder;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import java.util.ArrayList;
import java.util.List;
import p477jc.glide.Glide;
import p477jc.glide.request.RequestOptions;

/* loaded from: classes2.dex */
public class MyAgentListAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f3760a;

    /* renamed from: b */
    public LayoutInflater f3761b;

    /* renamed from: c */
    public List<MyAgent> f3762c = new ArrayList();

    /* renamed from: d */
    public OnWidgetsClickListener f3763d;

    /* loaded from: classes2.dex */
    public class MyAgentViewHolder extends RecyclerView.ViewHolder {
        public RoundedImageView avatar;
        public ImageView iv_online;
        public RelativeLayout layout_item;
        public TextView tv_line;
        public TextView tv_title;

        public MyAgentViewHolder(View view) {
            super(view);
            this.layout_item = (RelativeLayout) view.findViewById(C1528R.C1531id.layout_item);
            this.avatar = (RoundedImageView) view.findViewById(C1528R.C1531id.avatar);
            this.iv_online = (ImageView) view.findViewById(C1528R.C1531id.iv_online);
            this.tv_title = (TextView) view.findViewById(C1528R.C1531id.tv_title);
            this.tv_line = (TextView) view.findViewById(C1528R.C1531id.tv_line);
            this.layout_item.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MyAgentListAdapter.MyAgentViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    MyAgentViewHolder myAgentViewHolder = MyAgentViewHolder.this;
                    OnWidgetsClickListener onWidgetsClickListener = MyAgentListAdapter.this.f3763d;
                    if (onWidgetsClickListener != null) {
                        onWidgetsClickListener.onWidgetsClick(myAgentViewHolder.getAdapterPosition());
                    }
                }
            });
        }
    }

    /* loaded from: classes2.dex */
    public interface OnWidgetsClickListener {
        void onWidgetsClick(int i);
    }

    public MyAgentListAdapter(Context context, OnWidgetsClickListener onWidgetsClickListener) {
        this.f3760a = context;
        this.f3763d = onWidgetsClickListener;
        this.f3761b = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public MyAgent m68531a(int i) {
        List<MyAgent> list = this.f3762c;
        if (list != null && i <= list.size()) {
            try {
                return this.f3762c.get(i);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<MyAgent> list = this.f3762c;
        if (list == null || list.size() < 1) {
            return 0;
        }
        return this.f3762c.size() + 0;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i < this.f3762c.size() ? 0 : 1;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        TextView textView;
        if (viewHolder instanceof MyAgentViewHolder) {
            MyAgentViewHolder myAgentViewHolder = (MyAgentViewHolder) viewHolder;
            MyAgent a = m68531a(i);
            TextView textView2 = myAgentViewHolder.tv_title;
            textView2.setText("" + a.getNickname());
            if (a.getOnlineStatus() == 1) {
                myAgentViewHolder.iv_online.setImageResource(C1528R.C1530drawable.ui_shape_icon_online);
                textView = myAgentViewHolder.tv_line;
                str = "在线";
            } else {
                myAgentViewHolder.iv_online.setImageResource(C1528R.C1530drawable.ui_shape_icon_offline);
                textView = myAgentViewHolder.tv_line;
                str = "离线";
            }
            textView.setText(str);
            Glide.with(this.f3760a).load(JCCoreHttpInterface.isNull(a.getLogo()) ? JCCoreInterface.getInstance().getJcCoreUserData().getDefaultAgentLogo() : a.getLogo()).apply(new RequestOptions().placeholder(C1528R.C1530drawable.ui_bg_pictureloading_small).error(C1528R.C1530drawable.ui_photo_left)).into(myAgentViewHolder.avatar);
        } else if (viewHolder instanceof FooterHolder) {
            ((FooterHolder) viewHolder).bindHolder(null);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new MyAgentViewHolder(this.f3761b.inflate(C1528R.C1532layout.ui_item_myagent, viewGroup, false));
        }
        if (i != 1) {
            return null;
        }
        return new FooterHolder(this.f3761b.inflate(C1528R.C1532layout.ui_layout_footer, viewGroup, false));
    }
}
