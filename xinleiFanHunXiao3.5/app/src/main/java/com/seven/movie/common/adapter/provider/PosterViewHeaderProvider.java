package com.seven.movie.common.adapter.provider;

import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.flyco.roundview.RoundRelativeLayout;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.C3954R;
import com.seven.movie.common.adapter.multi.MultiTypePoster;
import com.seven.movie.common.model.PosterHeader;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;

/* loaded from: classes10.dex */
public class PosterViewHeaderProvider extends BaseItemProvider<MultiTypePoster, HLWBaseViewHolder> {
    private void drawRoundLayout() {
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 2;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C3954R.C3961layout.hview_poster_header;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypePoster multiTypePoster, int i) {
        if (multiTypePoster != null) {
            RoundRelativeLayout roundRelativeLayout = (RoundRelativeLayout) hLWBaseViewHolder.getView(C3954R.C3959id.rrl_poster_header_container);
            if (multiTypePoster.getExtraType() == 2) {
                roundRelativeLayout.getDelegate().setBackgroundColor(ContextCompat.getColor(this.mContext, C3954R.C3957color.white));
                roundRelativeLayout.getDelegate().setCornerRadius_TL(ArmsUtils.dip2px(this.mContext, 4.0f));
                roundRelativeLayout.getDelegate().setCornerRadius_TR(ArmsUtils.dip2px(this.mContext, 4.0f));
                roundRelativeLayout.setPadding(ArmsUtils.dip2px(this.mContext, 12.0f), 0, ArmsUtils.dip2px(this.mContext, 12.0f), 0);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) roundRelativeLayout.getLayoutParams();
                layoutParams.height = ArmsUtils.dip2px(this.mContext, 54.0f);
                roundRelativeLayout.setLayoutParams(layoutParams);
            } else {
                roundRelativeLayout.getDelegate().setBackgroundColor(ContextCompat.getColor(this.mContext, C3954R.C3957color.bg_color));
                roundRelativeLayout.setPadding(0, 0, 0, 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) roundRelativeLayout.getLayoutParams();
                layoutParams2.height = ArmsUtils.dip2px(this.mContext, 34.0f);
                roundRelativeLayout.setLayoutParams(layoutParams2);
            }
            PosterHeader posterHeader = multiTypePoster.getPosterHeader();
            if (posterHeader != null) {
                hLWBaseViewHolder.setText(C3954R.C3959id.iv_poster_header_title, posterHeader.getTitle());
                hLWBaseViewHolder.addOnClickListener(C3954R.C3959id.rrl_poster_header_container);
            }
        }
    }
}
