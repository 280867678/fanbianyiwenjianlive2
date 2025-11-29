package com.seven.movie.player.mvp.ui.adapter;

import android.content.Context;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView.LayoutParams;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.ad.bean.PPreview;
import com.seven.movie.player.R;
import java.util.ArrayList;
import java.util.List;

public class HotspotAdapter extends HLWBaseAdapter<String, HLWBaseViewHolder> {
    public void onBindViewHolder(HLWBaseViewHolder hLWBaseViewHolder, int i) {
        super.onBindViewHolder(hLWBaseViewHolder, i);
        LayoutParams layoutParams = (LayoutParams) hLWBaseViewHolder.itemView.getLayoutParams();
        float f = 0.0f;
        layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, i == 0 ? 0.0f : 4.0f));
        Context context = this.mContext;
        if (i != this.mData.size() - 1) {
            f = 4.0f;
        }
        layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(context, f));
    }

    public HotspotAdapter(int i) {
        super(i);
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, String str) {
        hLWBaseViewHolder.getmHImageConfig().providerPlaceholderPosterHorizontal();
        hLWBaseViewHolder.getmHImageConfig().loadRounderImage((ImageView) hLWBaseViewHolder.getView(R.id.iv_preview_image), str, 4);
    }

    public void setJpgData(PPreview pPreview) {
        if (pPreview != null) {
            List arrayList = new ArrayList();
            for (int i = 0; i < pPreview.getSecond().size(); i++) {
                arrayList.add(String.format(pPreview.getUrl(), new Object[]{pPreview.getSecond().get(i)}));
            }
            setNewData(arrayList);
        }
    }
}
