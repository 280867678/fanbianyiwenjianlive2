package com.seven.movie.commonres.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.flyco.roundview.RoundFrameLayout;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import java.util.List;

/* loaded from: classes10.dex */
public class MovieTagAdapter extends HLWBaseAdapter<String, HLWBaseViewHolder> {
    int[] colorList;
    ItemClickListener itemClickListener;

    /* loaded from: classes10.dex */
    public interface ItemClickListener {
        void onTagItemClick(String str, int i);
    }

    public void setItemClickListener(ItemClickListener itemClickListener) {
        this.itemClickListener = itemClickListener;
    }

    public MovieTagAdapter(int i) {
        this(i, null, null);
    }

    public MovieTagAdapter(int i, @Nullable List<String> list, int[] iArr) {
        super(i, list);
        this.colorList = iArr;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public HLWBaseViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (HLWBaseViewHolder) super.onCreateViewHolder(viewGroup, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(final HLWBaseViewHolder hLWBaseViewHolder, final String str) {
        int i = this.colorList[hLWBaseViewHolder.getLayoutPosition() % 8];
        TextView textView = (TextView) hLWBaseViewHolder.getView(C4053R.C4058id.tv_g_btn);
        textView.setText(str);
        textView.setTextColor(i);
        ((RoundFrameLayout) hLWBaseViewHolder.getView(C4053R.C4058id.rfl_btn_click)).getDelegate().setStrokeColor(i);
        hLWBaseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.adapter.-$$Lambda$MovieTagAdapter$-zx6aD9zMU7Keicbk7gjN6VychQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MovieTagAdapter.this.lambda$convert$0$MovieTagAdapter(str, hLWBaseViewHolder, view);
            }
        });
    }

    public /* synthetic */ void lambda$convert$0$MovieTagAdapter(String str, HLWBaseViewHolder hLWBaseViewHolder, View view) {
        ItemClickListener itemClickListener = this.itemClickListener;
        if (itemClickListener != null) {
            itemClickListener.onTagItemClick(str, hLWBaseViewHolder.getLayoutPosition());
        }
    }
}
