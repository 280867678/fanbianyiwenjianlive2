package com.seven.movie.lvideo.mvp.ui.adapter;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.State;
import com.common.use.delayclick.AntiShake;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.model.entity.FoundTagBean;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;

public class FoundTagAdapter extends HLWBaseAdapter<FoundTagBean, HLWBaseViewHolder> {
    Context mContext;

    public static class VideoGridInset extends ItemDecoration {
        int height;
        int margin;
        int space;

        public VideoGridInset(Context context) {
            this.space = (int) DeviceUtils.dpToPixel(context, 8.0f);
            this.margin = (int) DeviceUtils.dpToPixel(context, 12.0f);
            this.height = ((((((int) DeviceUtils.getScreenWidth(context)) - (this.margin * 2)) - this.space) / 2) * 240) / ErrorCode.NEEDDOWNLOAD_FALSE_2;
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, State state) {
            recyclerView = recyclerView.getChildLayoutPosition(view);
            if (recyclerView > null) {
                if (recyclerView % 2 == 1) {
                    rect.left = this.margin;
                    rect.right = this.space / 2;
                } else {
                    rect.left = this.space / 2;
                    rect.right = this.margin;
                }
                rect.bottom = this.space;
                rect = view.getLayoutParams();
                rect.height = this.height;
                view.setLayoutParams(rect);
            }
        }
    }

    public FoundTagAdapter(Context context) {
        super(R.layout.found_tag);
        this.mContext = context;
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, FoundTagBean foundTagBean) {
        hLWBaseViewHolder.getmHImageConfig().providerDeepBg();
        hLWBaseViewHolder.setImageUrl(R.id.img_thumb, foundTagBean.getCoverAddr());
        int i = R.id.text_tag;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("# ");
        stringBuilder.append(foundTagBean.getName());
        hLWBaseViewHolder.setText(i, stringBuilder.toString());
        hLWBaseViewHolder.getView(R.id.img_thumb).setOnClickListener(new -$$Lambda$FoundTagAdapter$hmnFTA4vwl9yvrgLIpAD79MclfA(foundTagBean));
    }

    static /* synthetic */ void lambda$convert$0(FoundTagBean foundTagBean, View view) {
        if (AntiShake.check(Integer.valueOf(R.id.img_thumb)) == null) {
            view = new Bundle();
            view.putString(ApiConstant.DATA, foundTagBean.getName());
            Utils.navigation(AppManager.getAppManager().getTopActivity(), LVideo.LVIDEO_TITLELVIDEO_ACTIVITY, view);
        }
    }
}
