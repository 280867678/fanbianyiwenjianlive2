package com.seven.movie.commonres.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.flyco.roundview.RoundFrameLayout;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import java.util.List;

public class MovieTagAdapter extends HLWBaseAdapter<String, HLWBaseViewHolder> {
    int[] colorList;
    ItemClickListener itemClickListener;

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

    public HLWBaseViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (HLWBaseViewHolder) super.onCreateViewHolder(viewGroup, i);
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, String str) {
        int i = this.colorList[hLWBaseViewHolder.getLayoutPosition() % 8];
        TextView textView = (TextView) hLWBaseViewHolder.getView(R$id.tv_g_btn);
        textView.setText(str);
        textView.setTextColor(i);
        ((RoundFrameLayout) hLWBaseViewHolder.getView(R$id.rfl_btn_click)).getDelegate().setStrokeColor(i);
        hLWBaseViewHolder.itemView.setOnClickListener(new -$$Lambda$MovieTagAdapter$-zx6aD9zMU7Keicbk7gjN6VychQ(this, str, hLWBaseViewHolder));
    }

    public /* synthetic */ void lambda$convert$0$MovieTagAdapter(String str, HLWBaseViewHolder hLWBaseViewHolder, View view) {
        view = this.itemClickListener;
        if (view != null) {
            view.onTagItemClick(str, hLWBaseViewHolder.getLayoutPosition());
        }
    }
}
