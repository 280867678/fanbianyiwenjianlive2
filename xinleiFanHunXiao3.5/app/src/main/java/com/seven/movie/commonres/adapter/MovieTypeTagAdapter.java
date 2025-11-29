package com.seven.movie.commonres.adapter;

import android.view.View;
import android.view.ViewGroup;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.content.bean.TypeBean;

/* loaded from: classes10.dex */
public class MovieTypeTagAdapter extends HLWBaseAdapter<TypeBean, HLWBaseViewHolder> {
    ItemClickListener itemClickListener;

    /* loaded from: classes10.dex */
    public interface ItemClickListener {
        void onTypeItemClick(TypeBean typeBean, int i);
    }

    public void setItemClickListener(ItemClickListener itemClickListener) {
        this.itemClickListener = itemClickListener;
    }

    public MovieTypeTagAdapter(int i) {
        super(i, null);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public HLWBaseViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (HLWBaseViewHolder) super.onCreateViewHolder(viewGroup, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(final HLWBaseViewHolder hLWBaseViewHolder, final TypeBean typeBean) {
        hLWBaseViewHolder.setText(C4053R.C4058id.tv_g_btn, typeBean.getName());
        hLWBaseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.adapter.-$$Lambda$MovieTypeTagAdapter$_b7hYjsZ6xOocCKB3fu7UCcITho
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MovieTypeTagAdapter.this.lambda$convert$0$MovieTypeTagAdapter(typeBean, hLWBaseViewHolder, view);
            }
        });
    }

    public /* synthetic */ void lambda$convert$0$MovieTypeTagAdapter(TypeBean typeBean, HLWBaseViewHolder hLWBaseViewHolder, View view) {
        ItemClickListener itemClickListener = this.itemClickListener;
        if (itemClickListener != null) {
            itemClickListener.onTypeItemClick(typeBean, hLWBaseViewHolder.getLayoutPosition());
        }
    }
}
