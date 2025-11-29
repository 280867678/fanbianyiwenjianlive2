package com.seven.movie.common.adapter.provider;

import android.widget.LinearLayout.LayoutParams;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.flyco.roundview.RoundRelativeLayout;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.R;
import com.seven.movie.common.adapter.multi.MultiTypePoster;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;

public class PosterViewHeaderProvider extends BaseItemProvider<MultiTypePoster, HLWBaseViewHolder> {
    private void drawRoundLayout() {
    }

    public int viewType() {
        return 2;
    }

    public int layout() {
        return R.layout.hview_poster_header;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypePoster multiTypePoster, int i) {
        if (multiTypePoster != null) {
            RoundRelativeLayout roundRelativeLayout = (RoundRelativeLayout) hLWBaseViewHolder.getView(R.id.rrl_poster_header_container);
            LayoutParams layoutParams;
            if (multiTypePoster.getExtraType() == 2) {
                roundRelativeLayout.getDelegate().setBackgroundColor(ContextCompat.getColor(this.mContext, R.color.white));
                roundRelativeLayout.getDelegate().setCornerRadius_TL(ArmsUtils.dip2px(this.mContext, 4.0f));
                roundRelativeLayout.getDelegate().setCornerRadius_TR(ArmsUtils.dip2px(this.mContext, 4.0f));
                roundRelativeLayout.setPadding(ArmsUtils.dip2px(this.mContext, 12.0f), 0, ArmsUtils.dip2px(this.mContext, 12.0f), 0);
                layoutParams = (LayoutParams) roundRelativeLayout.getLayoutParams();
                layoutParams.height = ArmsUtils.dip2px(this.mContext, 54.0f);
                roundRelativeLayout.setLayoutParams(layoutParams);
            } else {
                roundRelativeLayout.getDelegate().setBackgroundColor(ContextCompat.getColor(this.mContext, R.color.bg_color));
                roundRelativeLayout.setPadding(0, 0, 0, 0);
                layoutParams = (LayoutParams) roundRelativeLayout.getLayoutParams();
                layoutParams.height = ArmsUtils.dip2px(this.mContext, 34.0f);
                roundRelativeLayout.setLayoutParams(layoutParams);
            }
            multiTypePoster = multiTypePoster.getPosterHeader();
            if (multiTypePoster != null) {
                hLWBaseViewHolder.setText(R.id.iv_poster_header_title, multiTypePoster.getTitle());
                hLWBaseViewHolder.addOnClickListener(new int[]{R.id.rrl_poster_header_container});
            }
        }
    }
}
