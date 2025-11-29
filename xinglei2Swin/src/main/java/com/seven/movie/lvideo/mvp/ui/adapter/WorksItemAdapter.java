package com.seven.movie.lvideo.mvp.ui.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.content.bean.PublicVideoPage;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.lvideo.R;

public class WorksItemAdapter extends HLWBaseAdapter<HEditBean<PublicVideoPage>, HLWBaseViewHolder> {
    private WorksItemAdapter$OnClickCallBack clickCallBack;
    private HEditHelper hEditHelper;
    private boolean isTop = false;
    private int type;
    private int videoType;

    public WorksItemAdapter(int i) {
        super(R.layout.adapter_works_item);
        this.type = i;
    }

    public WorksItemAdapter(int i, int i2) {
        super(R.layout.adapter_works_item);
        this.type = i;
        this.videoType = i2;
    }

    public void sethEditHelper(HEditHelper hEditHelper) {
        this.hEditHelper = hEditHelper;
    }

    public void setClickCallBack(WorksItemAdapter$OnClickCallBack worksItemAdapter$OnClickCallBack) {
        this.clickCallBack = worksItemAdapter$OnClickCallBack;
    }

    public void setTop(boolean z) {
        this.isTop = z;
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, HEditBean<PublicVideoPage> hEditBean) {
        final PublicVideoPage publicVideoPage = (PublicVideoPage) hEditBean.getData();
        if (this.hEditHelper != null) {
            final ImageView imageView = (ImageView) hLWBaseViewHolder.getView(R.id.img_edit);
            this.hEditHelper.bindItemView(imageView, hEditBean);
            final HEditBean<PublicVideoPage> hEditBean2 = hEditBean;
            final HLWBaseViewHolder hLWBaseViewHolder2 = hLWBaseViewHolder;
            final PublicVideoPage publicVideoPage2 = publicVideoPage;
            hLWBaseViewHolder.getView(R.id.ll_view).setOnClickListener(new HOnClickListener(100) {
                public void onMultiClick(View view) {
                    if (WorksItemAdapter.this.isTop == null) {
                        if (WorksItemAdapter.this.hEditHelper.isEdit() != null) {
                            WorksItemAdapter.this.hEditHelper.onEditOnClick(imageView, hEditBean2);
                        } else {
                            WorksItemAdapter.this.onClickPlay(hLWBaseViewHolder2, publicVideoPage2);
                        }
                    }
                }
            });
        }
        hLWBaseViewHolder.getmHImageConfig().providerMyGreyColorBg();
        int i = 8;
        if (publicVideoPage.getShowState() == null) {
            hLWBaseViewHolder.getView(R.id.rl_normal).setVisibility(8);
            hLWBaseViewHolder.getView(R.id.layout_del).setVisibility(0);
            hLWBaseViewHolder.setText(R.id.tv_name, "此视频已删除");
            return;
        }
        boolean z;
        hLWBaseViewHolder.setImageUrl(R.id.iv_video, publicVideoPage.getImgUrl(this.videoType));
        hLWBaseViewHolder.setText(R.id.tv_like_num, publicVideoPage.getPublicLikeCount(this.videoType));
        hLWBaseViewHolder.setText(R.id.tv_name, publicVideoPage.getTitleName(this.videoType));
        hLWBaseViewHolder.setText(R.id.tv_down, publicVideoPage.getCanDownload() == 0 ? "不开放下载" : "开放下载");
        hEditBean = R.id.tv_price;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("¥ ");
        stringBuilder.append(MoneyUtils.getRealMoneyCent((long) publicVideoPage.getPrice()));
        String str = "元";
        stringBuilder.append(str);
        hLWBaseViewHolder.setText(hEditBean, stringBuilder.toString());
        TextView textView = (TextView) hLWBaseViewHolder.getView(R.id.tv_state);
        hLWBaseViewHolder.setText(R.id.tv_state, publicVideoPage.getState());
        if (publicVideoPage.getShowState() != 1) {
            if (publicVideoPage.getShowState() != 3) {
                z = false;
                textView.setSelected(z);
                hEditBean = R.id.tv_total_income;
                stringBuilder = new StringBuilder();
                stringBuilder.append("总收益：");
                stringBuilder.append(MoneyUtils.getRealMoneyCent((long) publicVideoPage.getBuyIncomeTotal()));
                stringBuilder.append(str);
                hLWBaseViewHolder.setText(hEditBean, stringBuilder.toString());
                hEditBean = R.id.tv_buy_num;
                stringBuilder = new StringBuilder();
                stringBuilder.append("购买人数：");
                stringBuilder.append(publicVideoPage.getBuyPeopleTotal());
                stringBuilder.append("人");
                hLWBaseViewHolder.setText(hEditBean, stringBuilder.toString());
                setImageView(hLWBaseViewHolder, publicVideoPage);
                textView = (TextView) hLWBaseViewHolder.getView(R.id.tv_reason);
                hLWBaseViewHolder.setGone(R.id.iv_top, publicVideoPage.isTop());
                if (this.type == 0) {
                    hLWBaseViewHolder.setGone(R.id.iv_share, false);
                    textView.setPaintFlags(8);
                    textView.getPaint().setAntiAlias(true);
                    if (!TextUtils.isEmpty(publicVideoPage.getAuditFailedReason())) {
                        i = 0;
                    }
                    textView.setVisibility(i);
                    textView.setOnClickListener(new HOnClickListener() {
                        public void onMultiClick(View view) {
                            if (WorksItemAdapter.this.clickCallBack != null && WorksItemAdapter.this.isTop == null && WorksItemAdapter.this.hEditHelper.isEdit() == null) {
                                WorksItemAdapter.this.clickCallBack.reason(StringUtils.emptyString(publicVideoPage.getAuditFailedReason()));
                            }
                        }
                    });
                    hLWBaseViewHolder.setGone(R.id.tv_top, false);
                } else {
                    textView.setVisibility(8);
                    hLWBaseViewHolder.setGone(R.id.tv_state, false);
                    hLWBaseViewHolder.setGone(R.id.iv_share, true);
                    ((ImageView) hLWBaseViewHolder.getView(R.id.iv_share)).setOnClickListener(new WorksItemAdapter$3(this, publicVideoPage));
                    hLWBaseViewHolder.setGone(R.id.tv_top, this.isTop);
                    if (this.isTop != null) {
                        hLWBaseViewHolder.setBackgroundColor(R.id.tv_top, ContextCompat.getColor(this.mContext, publicVideoPage.isTop() ? R.color.color_aaa : R.color.color_system1));
                        hLWBaseViewHolder.setText(R.id.tv_top, publicVideoPage.isTop() ? "取消\n置顶" : "置顶");
                        ((TextView) hLWBaseViewHolder.getView(R.id.tv_top)).setOnClickListener(new WorksItemAdapter$4(this, publicVideoPage, hLWBaseViewHolder));
                    }
                }
                hEditBean = this.hEditHelper;
                if (!(hEditBean == null || (hEditBean.isEdit() == null && this.isTop == null))) {
                    hLWBaseViewHolder.setGone(R.id.iv_share, false);
                }
            }
        }
        z = true;
        textView.setSelected(z);
        hEditBean = R.id.tv_total_income;
        stringBuilder = new StringBuilder();
        stringBuilder.append("总收益：");
        stringBuilder.append(MoneyUtils.getRealMoneyCent((long) publicVideoPage.getBuyIncomeTotal()));
        stringBuilder.append(str);
        hLWBaseViewHolder.setText(hEditBean, stringBuilder.toString());
        hEditBean = R.id.tv_buy_num;
        stringBuilder = new StringBuilder();
        stringBuilder.append("购买人数：");
        stringBuilder.append(publicVideoPage.getBuyPeopleTotal());
        stringBuilder.append("人");
        hLWBaseViewHolder.setText(hEditBean, stringBuilder.toString());
        setImageView(hLWBaseViewHolder, publicVideoPage);
        textView = (TextView) hLWBaseViewHolder.getView(R.id.tv_reason);
        hLWBaseViewHolder.setGone(R.id.iv_top, publicVideoPage.isTop());
        if (this.type == 0) {
            textView.setVisibility(8);
            hLWBaseViewHolder.setGone(R.id.tv_state, false);
            hLWBaseViewHolder.setGone(R.id.iv_share, true);
            ((ImageView) hLWBaseViewHolder.getView(R.id.iv_share)).setOnClickListener(new WorksItemAdapter$3(this, publicVideoPage));
            hLWBaseViewHolder.setGone(R.id.tv_top, this.isTop);
            if (this.isTop != null) {
                if (publicVideoPage.isTop()) {
                }
                hLWBaseViewHolder.setBackgroundColor(R.id.tv_top, ContextCompat.getColor(this.mContext, publicVideoPage.isTop() ? R.color.color_aaa : R.color.color_system1));
                if (publicVideoPage.isTop()) {
                }
                hLWBaseViewHolder.setText(R.id.tv_top, publicVideoPage.isTop() ? "取消\n置顶" : "置顶");
                ((TextView) hLWBaseViewHolder.getView(R.id.tv_top)).setOnClickListener(new WorksItemAdapter$4(this, publicVideoPage, hLWBaseViewHolder));
            }
        } else {
            hLWBaseViewHolder.setGone(R.id.iv_share, false);
            textView.setPaintFlags(8);
            textView.getPaint().setAntiAlias(true);
            if (TextUtils.isEmpty(publicVideoPage.getAuditFailedReason())) {
                i = 0;
            }
            textView.setVisibility(i);
            textView.setOnClickListener(/* anonymous class already generated */);
            hLWBaseViewHolder.setGone(R.id.tv_top, false);
        }
        hEditBean = this.hEditHelper;
        hLWBaseViewHolder.setGone(R.id.iv_share, false);
    }

    public void setImageView(HLWBaseViewHolder hLWBaseViewHolder, PublicVideoPage publicVideoPage) {
        BaseViewHolder baseViewHolder = hLWBaseViewHolder;
        LayoutParams layoutParams = (LayoutParams) ((CardView) baseViewHolder.getView(R.id.cv_normal)).getLayoutParams();
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) ((LinearLayout) baseViewHolder.getView(R.id.ll_view)).getLayoutParams();
        LayoutParams layoutParams3 = (LayoutParams) ((LinearLayout) baseViewHolder.getView(R.id.ll_layout)).getLayoutParams();
        LayoutParams layoutParams4 = (LayoutParams) ((LinearLayout) baseViewHolder.getView(R.id.ll_money)).getLayoutParams();
        RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) ((ImageView) baseViewHolder.getView(R.id.iv_top)).getLayoutParams();
        LayoutParams layoutParams6 = (LayoutParams) ((TextView) baseViewHolder.getView(R.id.tv_top)).getLayoutParams();
        int dpToPixel = (int) DeviceUtils.dpToPixel(this.mContext, 8.0f);
        int dpToPixel2 = (int) DeviceUtils.dpToPixel(this.mContext, 4.0f);
        if (this.videoType == 1) {
            layoutParams.height = (int) DeviceUtils.dpToPixel(r0.mContext, 100.0f);
            layoutParams.width = (int) DeviceUtils.dpToPixel(r0.mContext, 150.0f);
            layoutParams2.height = (int) DeviceUtils.dpToPixel(r0.mContext, 120.0f);
            layoutParams3.setMargins((int) DeviceUtils.dpToPixel(r0.mContext, 10.0f), (int) DeviceUtils.dpToPixel(r0.mContext, 9.0f), (int) DeviceUtils.dpToPixel(r0.mContext, 16.0f), (int) DeviceUtils.dpToPixel(r0.mContext, 9.0f));
            layoutParams4.setMargins(0, 0, 0, 0);
            baseViewHolder.setGone(R.id.tv_time, true);
            baseViewHolder.setText(R.id.tv_time, publicVideoPage.getFilmTime());
            layoutParams5.setMargins(dpToPixel, dpToPixel, 0, 0);
            layoutParams6.height = (int) DeviceUtils.dpToPixel(r0.mContext, 100.0f);
            return;
        }
        layoutParams.height = (int) DeviceUtils.dpToPixel(r0.mContext, 128.0f);
        layoutParams.width = (int) DeviceUtils.dpToPixel(r0.mContext, 96.0f);
        layoutParams2.height = (int) DeviceUtils.dpToPixel(r0.mContext, 148.0f);
        layoutParams3.setMargins((int) DeviceUtils.dpToPixel(r0.mContext, 10.0f), (int) DeviceUtils.dpToPixel(r0.mContext, 16.0f), (int) DeviceUtils.dpToPixel(r0.mContext, 16.0f), (int) DeviceUtils.dpToPixel(r0.mContext, 16.0f));
        layoutParams4.setMargins(0, (int) DeviceUtils.dpToPixel(r0.mContext, 6.0f), 0, 0);
        baseViewHolder.setGone(R.id.tv_time, false);
        layoutParams5.setMargins(dpToPixel2, dpToPixel, 0, 0);
        layoutParams6.height = (int) DeviceUtils.dpToPixel(r0.mContext, 128.0f);
    }

    public void onClickPlay(HLWBaseViewHolder hLWBaseViewHolder, PublicVideoPage publicVideoPage) {
        if (publicVideoPage.getShowState() == null) {
            ToastUtils.showShort("此视频已删除");
            return;
        }
        publicVideoPage = this.clickCallBack;
        if (publicVideoPage != null) {
            publicVideoPage.OnPlay(hLWBaseViewHolder.getAdapterPosition());
        }
    }
}
