package com.seven.movie.actress.mvp.p059ui.adapter;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.util.StringUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.actress.C3623R;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.actress.bean.PActress;

/* renamed from: com.seven.movie.actress.mvp.ui.adapter.MovieAvatarNewAdapter */
/* loaded from: classes8.dex */
public class MovieAvatarNewAdapter extends HLWBaseAdapter<PActress, HLWBaseViewHolder> {
    private static final int NUM = 4;
    float divideWidth = 6.0f;
    private HEditHelper hEditHelper;
    private int type;

    public MovieAvatarNewAdapter() {
        super(C3623R.C3630layout.item_movie_avater);
    }

    public void onBindViewHolder(HLWBaseViewHolder hLWBaseViewHolder, int i) {
        super.onBindViewHolder((MovieAvatarNewAdapter) hLWBaseViewHolder, i);
        int headerLayoutCount = i - getHeaderLayoutCount();
        if (getRecyclerView().getLayoutManager() instanceof GridLayoutManager) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) hLWBaseViewHolder.itemView.getLayoutParams();
            if (headerLayoutCount != -1) {
                int i2 = headerLayoutCount % 4;
                if (i2 == 0) {
                    layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth * 2.0f));
                    layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth));
                } else if (i2 == 3) {
                    layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth));
                    layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth * 2.0f));
                } else {
                    layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth));
                    layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, this.divideWidth));
                }
            }
        }
    }

    public void sethEditHelper(HEditHelper hEditHelper) {
        this.hEditHelper = hEditHelper;
    }

    public void setType(int i) {
        this.type = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, PActress pActress) {
        hLWBaseViewHolder.getmHImageConfig().providerMCNAvatar();
        hLWBaseViewHolder.setImageUrl(C3623R.C3628id.iv_head, pActress.getHeadImg(), true);
        hLWBaseViewHolder.setText(C3623R.C3628id.tv_name, StringUtils.emptyString(pActress.getName()));
        final Bundle bundle = new Bundle();
        pActress.setModuleType(this.type);
        bundle.putParcelable(EventBusHub.ARGS_ACTRESS_INFO, pActress);
        hLWBaseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.actress.mvp.ui.adapter.-$$Lambda$MovieAvatarNewAdapter$preH5Vn8lcbbApXpLfMkUNRChvo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StartActivityUtils.startActressDetail(bundle);
            }
        });
    }
}
