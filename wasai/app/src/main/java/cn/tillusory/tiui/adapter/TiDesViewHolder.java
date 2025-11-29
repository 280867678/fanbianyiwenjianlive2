package cn.tillusory.tiui.adapter;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import cn.tillusory.tiui.C1559R;

/* loaded from: classes.dex */
public class TiDesViewHolder extends RecyclerView.AbstractC0681x {
    public View tiCover;
    public ImageView tiImageIV;
    public View tiShadow;
    public TextView tiTextTV;

    public TiDesViewHolder(View view) {
        super(view);
        this.tiTextTV = (TextView) view.findViewById(C1559R.C1561id.tiTextTV);
        this.tiImageIV = (ImageView) view.findViewById(C1559R.C1561id.tiImageIV);
        this.tiCover = view.findViewById(C1559R.C1561id.tiCover);
        this.tiShadow = view.findViewById(C1559R.C1561id.tiShadow);
    }
}
