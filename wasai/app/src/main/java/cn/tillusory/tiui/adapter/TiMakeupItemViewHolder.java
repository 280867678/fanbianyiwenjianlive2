package cn.tillusory.tiui.adapter;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import cn.tillusory.tiui.C1559R;

/* loaded from: classes.dex */
public class TiMakeupItemViewHolder extends RecyclerView.AbstractC0681x {
    public ImageView downloadIV;
    public ImageView loadingIV;
    public TextView nameTV;
    public ImageView thumbIV;

    public TiMakeupItemViewHolder(View view) {
        super(view);
        this.thumbIV = (ImageView) view.findViewById(C1559R.C1561id.thumbIV);
        this.downloadIV = (ImageView) view.findViewById(C1559R.C1561id.downloadIV);
        this.loadingIV = (ImageView) view.findViewById(C1559R.C1561id.loadingIV);
        this.nameTV = (TextView) view.findViewById(C1559R.C1561id.nameTV);
    }

    public void startLoadingAnimation() {
        this.loadingIV.startAnimation(AnimationUtils.loadAnimation(this.itemView.getContext(), C1559R.anim.loading_animation));
    }

    public void stopLoadingAnimation() {
        this.loadingIV.clearAnimation();
    }
}
