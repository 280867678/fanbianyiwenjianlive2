package com.one.tomato.mvp.p080ui.agent.view;

import android.content.Context;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.UpRankListBean;
import com.one.tomato.thirdpart.roundimage.RoundedImageView;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.totfq.liverr.R;

/* renamed from: com.one.tomato.mvp.ui.agent.view.AgentIncomeRankActivity$addAdapter$1 */
/* compiled from: AgentIncomeRankActivity.kt */
public final class AgentIncomeRankActivity$addAdapter$1 extends BaseQuickAdapter<UpRankListBean, BaseViewHolder> {
    AgentIncomeRankActivity$addAdapter$1(int i) {
        super(i);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, UpRankListBean upRankListBean) {
        String str;
        String str2;
        String str3 = null;
        RoundedImageView roundedImageView = baseViewHolder != null ? (RoundedImageView) baseViewHolder.getView(R.id.image_head) : null;
        TextView textView = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.text_name) : null;
        TextView textView2 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.text_tot_num) : null;
        TextView textView3 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.text_number) : null;
        if (roundedImageView != null) {
            roundedImageView.setImageResource(R.drawable.default_img_head);
        }
        Context context = this.mContext;
        if (upRankListBean != null) {
            str3 = upRankListBean.getMemberAvatar();
        }
        ImageLoaderUtil.loadHeadImage(context, roundedImageView, new ImageBean(str3));
        if (textView != null) {
            if (upRankListBean == null || (str2 = upRankListBean.getMemberName()) == null) {
                str2 = "";
            }
            textView.setText(str2);
        }
        if (textView2 != null) {
            if (upRankListBean == null || (str = String.valueOf(upRankListBean.getTotalEarn())) == null) {
                str = "0.0";
            }
            textView2.setText(str);
        }
        if (textView3 != null) {
            textView3.setText(String.valueOf(getData().indexOf(upRankListBean) + 4));
        }
    }
}
