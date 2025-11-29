package com.seven.movie.player.mvp.p099ui.adapter;

import android.content.Context;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.p069ad.bean.PPreview;
import com.seven.movie.player.C5252R;
import java.util.ArrayList;

/* renamed from: com.seven.movie.player.mvp.ui.adapter.HotspotAdapter */
/* loaded from: classes2.dex */
public class HotspotAdapter extends HLWBaseAdapter<String, HLWBaseViewHolder> {
    public void onBindViewHolder(HLWBaseViewHolder hLWBaseViewHolder, int i) {
        super.onBindViewHolder((HotspotAdapter) hLWBaseViewHolder, i);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) hLWBaseViewHolder.itemView.getLayoutParams();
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

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, String str) {
        hLWBaseViewHolder.getmHImageConfig().providerPlaceholderPosterHorizontal();
        hLWBaseViewHolder.getmHImageConfig().loadRounderImage((ImageView) hLWBaseViewHolder.getView(C5252R.C5257id.iv_preview_image), str, 4);
    }

    public void setJpgData(PPreview pPreview) {
        if (pPreview != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < pPreview.getSecond().size(); i++) {
                arrayList.add(String.format(pPreview.getUrl(), pPreview.getSecond().get(i)));
            }
            setNewData(arrayList);
        }
    }
}
