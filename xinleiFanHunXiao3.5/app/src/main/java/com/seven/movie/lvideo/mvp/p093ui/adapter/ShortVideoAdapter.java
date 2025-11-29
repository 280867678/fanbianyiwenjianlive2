package com.seven.movie.lvideo.mvp.p093ui.adapter;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.util.GsonUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.C4717R;

/* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.ShortVideoAdapter */
/* loaded from: classes14.dex */
public class ShortVideoAdapter extends HLWBaseAdapter<LVideoPage, HLWBaseViewHolder> {
    public ShortVideoAdapter() {
        super(C4717R.C4724layout.item_short_video);
    }

    public void onBindViewHolder(HLWBaseViewHolder hLWBaseViewHolder, int i) {
        super.onBindViewHolder((ShortVideoAdapter) hLWBaseViewHolder, i);
        int headerLayoutCount = i - getHeaderLayoutCount();
        if (getRecyclerView().getLayoutManager() instanceof GridLayoutManager) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) hLWBaseViewHolder.itemView.getLayoutParams();
            if (headerLayoutCount >= 0) {
                int i2 = headerLayoutCount % 3;
                if (i2 == 0) {
                    layoutParams.setMarginStart(0);
                    layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, 0.75f));
                } else if (i2 == 1) {
                    layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, 0.75f));
                    layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, 0.75f));
                } else if (i2 == 2) {
                    layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, 0.75f));
                    layoutParams.setMarginEnd(0);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, final LVideoPage lVideoPage) {
        hLWBaseViewHolder.getmHImageConfig().loadImg((ImageView) hLWBaseViewHolder.getView(C4717R.C4722id.iv_image), lVideoPage.getCoverAddr());
        int i = C4717R.C4722id.iv_goods;
        hLWBaseViewHolder.setText(i, lVideoPage.getLikeCount() + "");
        hLWBaseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.adapter.ShortVideoAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Bundle bundle = new Bundle();
                bundle.putInt(ApiConstant.VIDEO_ID, lVideoPage.getId());
                bundle.putString("type", "shortVideoBuy");
                bundle.putInt(ApiConstant.DATA, SessionManager.getDefault().getSessionUser().getUserId());
                SessionManager.getDefault().putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(ShortVideoAdapter.this.getData()));
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_INFO_ACTIVITY, bundle);
            }
        });
    }
}
