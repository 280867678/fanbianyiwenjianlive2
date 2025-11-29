package com.limit.cache.adapter;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MoviesBt;
import com.p481cw.p482x173d658.R;
import java.util.List;
import p063c.p089d.p090a.p093l.C1482y;

/* loaded from: classes.dex */
public class BtAdapter extends BaseQuickAdapter<MoviesBt, BaseViewHolder> {

    /* renamed from: a */
    private boolean f22691a;

    public BtAdapter(int i, List<MoviesBt> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m7849d(MoviesBt moviesBt, View view) {
        C1482y.m20596b(moviesBt.getBt_url(), this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, final MoviesBt moviesBt) {
        baseViewHolder.setText(R.id.tv_bt_url, moviesBt.getBt_url());
        baseViewHolder.getView(R.id.tv_copy).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BtAdapter.this.m7849d(moviesBt, view);
            }
        });
    }

    /* renamed from: b */
    public void m7851b(boolean z) {
        this.f22691a = z;
        notifyDataSetChanged();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        if (this.f22691a) {
            return super.getItemCount();
        }
        return 3;
    }
}
