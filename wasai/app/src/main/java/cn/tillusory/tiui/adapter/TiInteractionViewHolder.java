package cn.tillusory.tiui.adapter;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import cn.tillusory.tiui.C1559R;

/* loaded from: classes.dex */
public class TiInteractionViewHolder extends RecyclerView.AbstractC0681x {
    public ImageView downloadIV;
    public ImageView loadingIV;
    public ImageView thumbIV;

    public TiInteractionViewHolder(View view) {
        super(view);
        this.thumbIV = (ImageView) view.findViewById(C1559R.C1561id.thumbIV);
        this.downloadIV = (ImageView) view.findViewById(C1559R.C1561id.downloadIV);
        this.loadingIV = (ImageView) view.findViewById(C1559R.C1561id.loadingIV);
    }

    public void startLoadingAnimation() {
        this.loadingIV.startAnimation(AnimationUtils.loadAnimation(this.itemView.getContext(), C1559R.anim.loading_animation));
    }

    public void stopLoadingAnimation() {
        this.loadingIV.clearAnimation();
    }
}
