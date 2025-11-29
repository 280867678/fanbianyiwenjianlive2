package com.seven.movie.lvideo.mvp.ui.adapter;

import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView.LayoutParams;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.R;

public class ShortVideoAdapter extends HLWBaseAdapter<LVideoPage, HLWBaseViewHolder> {
    public ShortVideoAdapter() {
        super(R.layout.item_short_video);
    }

    public void onBindViewHolder(HLWBaseViewHolder hLWBaseViewHolder, int i) {
        super.onBindViewHolder(hLWBaseViewHolder, i);
        i -= getHeaderLayoutCount();
        if (getRecyclerView().getLayoutManager() instanceof GridLayoutManager) {
            LayoutParams layoutParams = (LayoutParams) hLWBaseViewHolder.itemView.getLayoutParams();
            if (i >= 0) {
                i %= 3;
                if (i == 0) {
                    layoutParams.setMarginStart(0);
                    layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, 0.75f));
                } else if (i == 1) {
                    layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, 0.75f));
                    layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, 0.75f));
                } else if (i == 2) {
                    layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, 0.75f));
                    layoutParams.setMarginEnd(0);
                }
            }
        }
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, LVideoPage lVideoPage) {
        hLWBaseViewHolder.getmHImageConfig().loadImg((ImageView) hLWBaseViewHolder.getView(R.id.iv_image), lVideoPage.getCoverAddr());
        int i = R.id.iv_goods;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(lVideoPage.getLikeCount());
        stringBuilder.append("");
        hLWBaseViewHolder.setText(i, stringBuilder.toString());
        hLWBaseViewHolder.itemView.setOnClickListener(new ShortVideoAdapter$1(this, lVideoPage));
    }
}
