package com.toad.jccustomer.view;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.basic.recycler.FooterData;
import co.tinode.tinodesdk.basic.recycler.FooterHolder;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import com.toad.jccustomer.C14030R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class RecordAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f48879a;

    /* renamed from: b */
    public LayoutInflater f48880b;

    /* renamed from: c */
    public List<Object> f48881c = new ArrayList();

    /* renamed from: d */
    public OnWidgetsClickListener f48882d;

    /* renamed from: e */
    public FooterData f48883e;

    /* loaded from: classes5.dex */
    public class FAQViewHolder extends RecyclerView.ViewHolder {
        public RoundedImageView iv_kefu;
        public LinearLayout layout_item;
        public RelativeLayout layout_open;
        public RatingBar ratingBar;
        public TextView tv_cstServiceNickname;
        public TextView tv_kefu;
        public TextView tv_open;
        public TextView tv_pingjia_desc;
        public TextView tv_problem;
        public TextView tv_ratingBar;
        public TextView tv_status;
        public TextView tv_time;
        public TextView tv_unread;

        public FAQViewHolder(View view) {
            super(view);
            this.layout_item = (LinearLayout) view.findViewById(C14030R.C14033id.layout_item);
            this.iv_kefu = (RoundedImageView) view.findViewById(C14030R.C14033id.iv_kefu);
            this.tv_status = (TextView) view.findViewById(C14030R.C14033id.tv_status);
            this.tv_time = (TextView) view.findViewById(C14030R.C14033id.tv_time);
            this.tv_cstServiceNickname = (TextView) view.findViewById(C14030R.C14033id.tv_cstServiceNickname);
            this.tv_problem = (TextView) view.findViewById(C14030R.C14033id.tv_problem);
            this.tv_kefu = (TextView) view.findViewById(C14030R.C14033id.tv_kefu);
            this.ratingBar = (RatingBar) view.findViewById(C14030R.C14033id.ratingBar);
            this.tv_ratingBar = (TextView) view.findViewById(C14030R.C14033id.tv_ratingBar);
            this.tv_pingjia_desc = (TextView) view.findViewById(C14030R.C14033id.tv_pingjia_desc);
            this.tv_open = (TextView) view.findViewById(C14030R.C14033id.tv_open);
            this.layout_open = (RelativeLayout) view.findViewById(C14030R.C14033id.layout_open);
            this.tv_unread = (TextView) view.findViewById(C14030R.C14033id.tv_unread);
            this.layout_open.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.RecordAdapter.FAQViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    FAQViewHolder fAQViewHolder = FAQViewHolder.this;
                    OnWidgetsClickListener onWidgetsClickListener = RecordAdapter.this.f48882d;
                    if (onWidgetsClickListener != null) {
                        onWidgetsClickListener.onWidgetsClick(fAQViewHolder.getLayoutPosition());
                    }
                }
            });
        }
    }

    /* loaded from: classes5.dex */
    public interface OnWidgetsClickListener {
        void onWidgetsClick(int i);
    }

    public RecordAdapter(Context context) {
        this.f48879a = context;
        this.f48880b = LayoutInflater.from(context);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Object> list = this.f48881c;
        int i = 0;
        if (list == null || list.size() < 1) {
            return 0;
        }
        int size = this.f48881c.size();
        if (this.f48883e != null) {
            i = 1;
        }
        return size + i;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i < this.f48881c.size() ? 0 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01da  */
    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(android.support.p022v7.widget.RecyclerView.ViewHolder r7, int r8) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jccustomer.view.RecordAdapter.onBindViewHolder(android.support.v7.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new FAQViewHolder(this.f48880b.inflate(C14030R.C14034layout.jccustomer_item_record, viewGroup, false));
        }
        if (i != 1) {
            return null;
        }
        return new FooterHolder(this.f48880b.inflate(C14030R.C14034layout.jccore_ui_layout_footer, viewGroup, false));
    }
}
