package com.seven.movie.commonres.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.entity.MyListBean;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.widget.PersonalCenterNewView;

/* loaded from: classes10.dex */
public class MyListAdapter extends HLWBaseAdapter<MyListBean, HLWBaseViewHolder> {
    public static final int STATUS_CREATOR = 3;
    public static final int STATUS_FEEDBACK = 4;
    public static final int STATUS_LIST = 1;
    public static final int STATUS_PERSONAL = 2;
    private int status;

    public MyListAdapter(int i) {
        super(C4053R.C4060layout.item_my_list);
        this.status = i;
    }

    public void onBindViewHolder(HLWBaseViewHolder hLWBaseViewHolder, int i) {
        super.onBindViewHolder((MyListAdapter) hLWBaseViewHolder, i);
        ((ViewGroup.MarginLayoutParams) ((GridLayoutManager.LayoutParams) hLWBaseViewHolder.itemView.getLayoutParams())).height = (int) DeviceUtils.dpToPixel(this.mContext, this.status == 1 ? 112.0f : 88.0f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MyListBean myListBean) {
        PersonalCenterNewView personalCenterNewView = (PersonalCenterNewView) hLWBaseViewHolder.getView(C4053R.C4058id.pcnw_item);
        int i = this.status;
        if (i == 1) {
            setListView(personalCenterNewView);
        } else if (i == 2) {
            setPersonalView(personalCenterNewView);
        } else if (i == 3) {
            setCreatorView(personalCenterNewView);
        } else if (i == 4) {
            setFeedbackView(personalCenterNewView);
        }
        personalCenterNewView.setImageResId(myListBean.getResId());
        personalCenterNewView.setText(myListBean.getName());
    }

    public void setListView(PersonalCenterNewView personalCenterNewView) {
        personalCenterNewView.setTextSize(13.0f);
        personalCenterNewView.setMarginTop(DeviceUtils.dpToPixel(this.mContext, 6.0f));
    }

    public void setPersonalView(PersonalCenterNewView personalCenterNewView) {
        personalCenterNewView.setTextSize(12.0f);
        personalCenterNewView.setMarginTop(DeviceUtils.dpToPixel(this.mContext, 4.0f));
    }

    public void setCreatorView(PersonalCenterNewView personalCenterNewView) {
        personalCenterNewView.setTextSize(12.0f);
        personalCenterNewView.setMarginTop(DeviceUtils.dpToPixel(this.mContext, 6.0f));
    }

    public void setFeedbackView(PersonalCenterNewView personalCenterNewView) {
        personalCenterNewView.setTextSize(14.0f);
        personalCenterNewView.setTextColor(C4053R.C4056color.color_333);
        personalCenterNewView.setMarginTop(DeviceUtils.dpToPixel(this.mContext, 6.0f));
    }
}
