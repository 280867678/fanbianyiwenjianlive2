package com.seven.movie.lvideo.mvp.p093ui.adapter;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.delayclick.AntiShake;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.lvideo.C4721R;
import com.seven.movie.lvideo.mvp.model.entity.FoundTagBean;
import com.tencent.smtt.sdk.TbsListener;

/* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.FoundTagAdapter */
/* loaded from: classes14.dex */
public class FoundTagAdapter extends HLWBaseAdapter<FoundTagBean, HLWBaseViewHolder> {
    Context mContext;

    public FoundTagAdapter(Context context) {
        super(C4721R.C4728layout.found_tag);
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, final FoundTagBean foundTagBean) {
        hLWBaseViewHolder.getmHImageConfig().providerDeepBg();
        hLWBaseViewHolder.setImageUrl(C4721R.C4726id.img_thumb, foundTagBean.getCoverAddr());
        int i = C4721R.C4726id.text_tag;
        hLWBaseViewHolder.setText(i, "# " + foundTagBean.getName());
        hLWBaseViewHolder.getView(C4721R.C4726id.img_thumb).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.adapter.-$$Lambda$FoundTagAdapter$hmnFTA4vwl9yvrgLIpAD79MclfA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FoundTagAdapter.lambda$convert$0(FoundTagBean.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$convert$0(FoundTagBean foundTagBean, View view) {
        if (!AntiShake.check(Integer.valueOf(C4721R.C4726id.img_thumb))) {
            Bundle bundle = new Bundle();
            bundle.putString(ApiConstant.DATA, foundTagBean.getName());
            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_TITLELVIDEO_ACTIVITY, bundle);
        }
    }

    /* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.FoundTagAdapter$VideoGridInset */
    /* loaded from: classes14.dex */
    public static class VideoGridInset extends RecyclerView.ItemDecoration {
        int height;
        int margin;
        int space;

        public VideoGridInset(Context context) {
            this.space = (int) DeviceUtils.dpToPixel(context, 8.0f);
            this.margin = (int) DeviceUtils.dpToPixel(context, 12.0f);
            this.height = ((((((int) DeviceUtils.getScreenWidth(context)) - (this.margin * 2)) - this.space) / 2) * 240) / TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
            if (childLayoutPosition > 0) {
                if (childLayoutPosition % 2 == 1) {
                    rect.left = this.margin;
                    rect.right = this.space / 2;
                } else {
                    rect.left = this.space / 2;
                    rect.right = this.margin;
                }
                rect.bottom = this.space;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = this.height;
                view.setLayoutParams(layoutParams);
            }
        }
    }
}
