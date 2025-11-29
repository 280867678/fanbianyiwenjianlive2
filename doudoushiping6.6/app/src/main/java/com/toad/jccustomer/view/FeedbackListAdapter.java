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
import com.toad.jccustomer.C14030R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class FeedbackListAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public LayoutInflater f48786a;

    /* renamed from: b */
    public List<Object> f48787b = new ArrayList();

    /* renamed from: c */
    public OnWidgetsClickListener f48788c;

    /* renamed from: d */
    public FooterData f48789d;

    /* loaded from: classes5.dex */
    public class FAQViewHolder extends RecyclerView.ViewHolder {
        public RelativeLayout layout_enter;
        public LinearLayout layout_item;
        public RatingBar ratingBar;
        public TextView tv_cstServiceNickname;
        public LinearLayout tv_detail;
        public TextView tv_detail_sub;
        public TextView tv_enter;
        public TextView tv_pingjia_desc;
        public TextView tv_problem;
        public TextView tv_problemTitle;
        public TextView tv_ratingBar;
        public TextView tv_service;
        public TextView tv_status;
        public TextView tv_time;
        public TextView tv_unread;

        public FAQViewHolder(View view) {
            super(view);
            this.layout_item = (LinearLayout) view.findViewById(C14030R.C14033id.layout_item);
            this.tv_status = (TextView) view.findViewById(C14030R.C14033id.tv_status);
            this.tv_time = (TextView) view.findViewById(C14030R.C14033id.tv_time);
            this.tv_cstServiceNickname = (TextView) view.findViewById(C14030R.C14033id.tv_cstServiceNickname);
            this.tv_problem = (TextView) view.findViewById(C14030R.C14033id.tv_problem);
            this.tv_problemTitle = (TextView) view.findViewById(C14030R.C14033id.tv_problemTitle);
            this.ratingBar = (RatingBar) view.findViewById(C14030R.C14033id.ratingBar);
            this.tv_ratingBar = (TextView) view.findViewById(C14030R.C14033id.tv_ratingBar);
            this.tv_pingjia_desc = (TextView) view.findViewById(C14030R.C14033id.tv_pingjia_desc);
            this.tv_detail = (LinearLayout) view.findViewById(C14030R.C14033id.tv_detail);
            this.tv_enter = (TextView) view.findViewById(C14030R.C14033id.tv_enter);
            this.layout_enter = (RelativeLayout) view.findViewById(C14030R.C14033id.layout_enter);
            this.tv_unread = (TextView) view.findViewById(C14030R.C14033id.tv_unread);
            this.tv_service = (TextView) view.findViewById(C14030R.C14033id.tv_service);
            this.tv_detail_sub = (TextView) view.findViewById(C14030R.C14033id.tv_detail_sub);
            this.layout_enter.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.FeedbackListAdapter.FAQViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    FAQViewHolder fAQViewHolder = FAQViewHolder.this;
                    OnWidgetsClickListener onWidgetsClickListener = FeedbackListAdapter.this.f48788c;
                    if (onWidgetsClickListener != null) {
                        onWidgetsClickListener.onWidgetsClick(fAQViewHolder.getLayoutPosition());
                    }
                }
            });
            this.tv_detail.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.FeedbackListAdapter.FAQViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    FAQViewHolder fAQViewHolder = FAQViewHolder.this;
                    OnWidgetsClickListener onWidgetsClickListener = FeedbackListAdapter.this.f48788c;
                    if (onWidgetsClickListener != null) {
                        onWidgetsClickListener.onWidgetsDetailClick(fAQViewHolder.getLayoutPosition());
                    }
                }
            });
        }
    }

    /* loaded from: classes5.dex */
    public interface OnWidgetsClickListener {
        void onWidgetsClick(int i);

        void onWidgetsDetailClick(int i);
    }

    public FeedbackListAdapter(Context context) {
        this.f48786a = LayoutInflater.from(context);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Object> list = this.f48787b;
        int i = 0;
        if (list == null || list.size() < 1) {
            return 0;
        }
        int size = this.f48787b.size();
        if (this.f48789d != null) {
            i = 1;
        }
        return size + i;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i < this.f48787b.size() ? 0 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0197  */
    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(android.support.p022v7.widget.RecyclerView.ViewHolder r9, int r10) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jccustomer.view.FeedbackListAdapter.onBindViewHolder(android.support.v7.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new FAQViewHolder(this.f48786a.inflate(C14030R.C14034layout.jccustomer_item_feedbacklist, viewGroup, false));
        }
        if (i != 1) {
            return null;
        }
        return new FooterHolder(this.f48786a.inflate(C14030R.C14034layout.jccore_ui_layout_footer, viewGroup, false));
    }
}
