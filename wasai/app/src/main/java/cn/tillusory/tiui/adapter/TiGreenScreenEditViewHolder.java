package cn.tillusory.tiui.adapter;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import cn.tillusory.tiui.C1559R;

/* loaded from: classes.dex */
public class TiGreenScreenEditViewHolder extends RecyclerView.AbstractC0681x {
    public TextView nameTV;
    public ImageView thumbIV;

    public TiGreenScreenEditViewHolder(View view) {
        super(view);
        this.thumbIV = (ImageView) view.findViewById(C1559R.C1561id.thumbIV);
        this.nameTV = (TextView) view.findViewById(C1559R.C1561id.nameTV);
    }
}
