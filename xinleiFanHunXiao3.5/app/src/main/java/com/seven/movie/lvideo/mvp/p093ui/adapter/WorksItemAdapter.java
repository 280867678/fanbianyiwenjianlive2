package com.seven.movie.lvideo.mvp.p093ui.adapter;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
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
import com.seven.movie.lvideo.C4717R;

/* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.WorksItemAdapter */
/* loaded from: classes14.dex */
public class WorksItemAdapter extends HLWBaseAdapter<HEditBean<PublicVideoPage>, HLWBaseViewHolder> {
    private OnClickCallBack clickCallBack;
    private HEditHelper hEditHelper;
    private boolean isTop = false;
    private int type;
    private int videoType;

    /* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.WorksItemAdapter$OnClickCallBack */
    /* loaded from: classes14.dex */
    public interface OnClickCallBack {
        void OnPlay(int i);

        void reason(String str);

        void setTop(int i, boolean z, int i2);

        void share(int i, int i2, String str);
    }

    public WorksItemAdapter(int i) {
        super(C4717R.C4724layout.adapter_works_item);
        this.type = i;
    }

    public WorksItemAdapter(int i, int i2) {
        super(C4717R.C4724layout.adapter_works_item);
        this.type = i;
        this.videoType = i2;
    }

    public void sethEditHelper(HEditHelper hEditHelper) {
        this.hEditHelper = hEditHelper;
    }

    public void setClickCallBack(OnClickCallBack onClickCallBack) {
        this.clickCallBack = onClickCallBack;
    }

    public void setTop(boolean z) {
        this.isTop = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(final HLWBaseViewHolder hLWBaseViewHolder, final HEditBean<PublicVideoPage> hEditBean) {
        final PublicVideoPage data = hEditBean.getData();
        if (this.hEditHelper != null) {
            final ImageView imageView = (ImageView) hLWBaseViewHolder.getView(C4717R.C4722id.img_edit);
            this.hEditHelper.bindItemView(imageView, hEditBean);
            hLWBaseViewHolder.getView(C4717R.C4722id.ll_view).setOnClickListener(new HOnClickListener(100) { // from class: com.seven.movie.lvideo.mvp.ui.adapter.WorksItemAdapter.1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    if (!WorksItemAdapter.this.isTop) {
                        if (WorksItemAdapter.this.hEditHelper.isEdit()) {
                            WorksItemAdapter.this.hEditHelper.onEditOnClick(imageView, hEditBean);
                        } else {
                            WorksItemAdapter.this.onClickPlay(hLWBaseViewHolder, data);
                        }
                    }
                }
            });
        }
        hLWBaseViewHolder.getmHImageConfig().providerMyGreyColorBg();
        int i = 8;
        if (data.getShowState() == 0) {
            hLWBaseViewHolder.getView(C4717R.C4722id.rl_normal).setVisibility(8);
            hLWBaseViewHolder.getView(C4717R.C4722id.layout_del).setVisibility(0);
            hLWBaseViewHolder.setText(C4717R.C4722id.tv_name, "此视频已删除");
            return;
        }
        hLWBaseViewHolder.setImageUrl(C4717R.C4722id.iv_video, data.getImgUrl(this.videoType));
        hLWBaseViewHolder.setText(C4717R.C4722id.tv_like_num, data.getPublicLikeCount(this.videoType));
        hLWBaseViewHolder.setText(C4717R.C4722id.tv_name, data.getTitleName(this.videoType));
        hLWBaseViewHolder.setText(C4717R.C4722id.tv_down, data.getCanDownload() == 0 ? "不开放下载" : "开放下载");
        int i2 = C4717R.C4722id.tv_price;
        hLWBaseViewHolder.setText(i2, "¥ " + MoneyUtils.getRealMoneyCent(data.getPrice()) + "元");
        TextView textView = (TextView) hLWBaseViewHolder.getView(C4717R.C4722id.tv_state);
        hLWBaseViewHolder.setText(C4717R.C4722id.tv_state, data.getState());
        textView.setSelected(data.getShowState() == 1 || data.getShowState() == 3);
        int i3 = C4717R.C4722id.tv_total_income;
        hLWBaseViewHolder.setText(i3, "总收益：" + MoneyUtils.getRealMoneyCent(data.getBuyIncomeTotal()) + "元");
        int i4 = C4717R.C4722id.tv_buy_num;
        hLWBaseViewHolder.setText(i4, "购买人数：" + data.getBuyPeopleTotal() + "人");
        setImageView(hLWBaseViewHolder, data);
        TextView textView2 = (TextView) hLWBaseViewHolder.getView(C4717R.C4722id.tv_reason);
        hLWBaseViewHolder.setGone(C4717R.C4722id.iv_top, data.isTop());
        if (this.type != 0) {
            hLWBaseViewHolder.setGone(C4717R.C4722id.iv_share, false);
            textView2.setPaintFlags(8);
            textView2.getPaint().setAntiAlias(true);
            if (!TextUtils.isEmpty(data.getAuditFailedReason())) {
                i = 0;
            }
            textView2.setVisibility(i);
            textView2.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.adapter.WorksItemAdapter.2
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    if (WorksItemAdapter.this.clickCallBack != null && !WorksItemAdapter.this.isTop && !WorksItemAdapter.this.hEditHelper.isEdit()) {
                        WorksItemAdapter.this.clickCallBack.reason(StringUtils.emptyString(data.getAuditFailedReason()));
                    }
                }
            });
            hLWBaseViewHolder.setGone(C4717R.C4722id.tv_top, false);
        } else {
            textView2.setVisibility(8);
            hLWBaseViewHolder.setGone(C4717R.C4722id.tv_state, false);
            hLWBaseViewHolder.setGone(C4717R.C4722id.iv_share, true);
            ((ImageView) hLWBaseViewHolder.getView(C4717R.C4722id.iv_share)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.adapter.WorksItemAdapter.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    WorksItemAdapter.this.clickCallBack.share(data.getId(), WorksItemAdapter.this.videoType, data.getTitleName(WorksItemAdapter.this.videoType));
                }
            });
            hLWBaseViewHolder.setGone(C4717R.C4722id.tv_top, this.isTop);
            if (this.isTop) {
                hLWBaseViewHolder.setBackgroundColor(C4717R.C4722id.tv_top, ContextCompat.getColor(this.mContext, data.isTop() ? C4717R.C4720color.color_aaa : C4717R.C4720color.color_system1));
                hLWBaseViewHolder.setText(C4717R.C4722id.tv_top, data.isTop() ? "取消\n置顶" : "置顶");
                ((TextView) hLWBaseViewHolder.getView(C4717R.C4722id.tv_top)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.adapter.WorksItemAdapter.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        WorksItemAdapter.this.clickCallBack.setTop(data.getId(), data.isTop(), hLWBaseViewHolder.getLayoutPosition());
                    }
                });
            }
        }
        HEditHelper hEditHelper = this.hEditHelper;
        if (hEditHelper == null) {
            return;
        }
        if (hEditHelper.isEdit() || this.isTop) {
            hLWBaseViewHolder.setGone(C4717R.C4722id.iv_share, false);
        }
    }

    public void setImageView(HLWBaseViewHolder hLWBaseViewHolder, PublicVideoPage publicVideoPage) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ((CardView) hLWBaseViewHolder.getView(C4717R.C4722id.cv_normal)).getLayoutParams();
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) ((LinearLayout) hLWBaseViewHolder.getView(C4717R.C4722id.ll_view)).getLayoutParams();
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((LinearLayout) hLWBaseViewHolder.getView(C4717R.C4722id.ll_layout)).getLayoutParams();
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) ((LinearLayout) hLWBaseViewHolder.getView(C4717R.C4722id.ll_money)).getLayoutParams();
        RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) ((ImageView) hLWBaseViewHolder.getView(C4717R.C4722id.iv_top)).getLayoutParams();
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) ((TextView) hLWBaseViewHolder.getView(C4717R.C4722id.tv_top)).getLayoutParams();
        int dpToPixel = (int) DeviceUtils.dpToPixel(this.mContext, 8.0f);
        int dpToPixel2 = (int) DeviceUtils.dpToPixel(this.mContext, 4.0f);
        if (this.videoType == 1) {
            layoutParams.height = (int) DeviceUtils.dpToPixel(this.mContext, 100.0f);
            layoutParams.width = (int) DeviceUtils.dpToPixel(this.mContext, 150.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) DeviceUtils.dpToPixel(this.mContext, 120.0f);
            layoutParams3.setMargins((int) DeviceUtils.dpToPixel(this.mContext, 10.0f), (int) DeviceUtils.dpToPixel(this.mContext, 9.0f), (int) DeviceUtils.dpToPixel(this.mContext, 16.0f), (int) DeviceUtils.dpToPixel(this.mContext, 9.0f));
            layoutParams4.setMargins(0, 0, 0, 0);
            hLWBaseViewHolder.setGone(C4717R.C4722id.tv_time, true);
            hLWBaseViewHolder.setText(C4717R.C4722id.tv_time, publicVideoPage.getFilmTime());
            layoutParams5.setMargins(dpToPixel, dpToPixel, 0, 0);
            layoutParams6.height = (int) DeviceUtils.dpToPixel(this.mContext, 100.0f);
            return;
        }
        layoutParams.height = (int) DeviceUtils.dpToPixel(this.mContext, 128.0f);
        layoutParams.width = (int) DeviceUtils.dpToPixel(this.mContext, 96.0f);
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) DeviceUtils.dpToPixel(this.mContext, 148.0f);
        layoutParams3.setMargins((int) DeviceUtils.dpToPixel(this.mContext, 10.0f), (int) DeviceUtils.dpToPixel(this.mContext, 16.0f), (int) DeviceUtils.dpToPixel(this.mContext, 16.0f), (int) DeviceUtils.dpToPixel(this.mContext, 16.0f));
        layoutParams4.setMargins(0, (int) DeviceUtils.dpToPixel(this.mContext, 6.0f), 0, 0);
        hLWBaseViewHolder.setGone(C4717R.C4722id.tv_time, false);
        layoutParams5.setMargins(dpToPixel2, dpToPixel, 0, 0);
        layoutParams6.height = (int) DeviceUtils.dpToPixel(this.mContext, 128.0f);
    }

    public void onClickPlay(HLWBaseViewHolder hLWBaseViewHolder, PublicVideoPage publicVideoPage) {
        if (publicVideoPage.getShowState() == 0) {
            ToastUtils.showShort("此视频已删除");
            return;
        }
        OnClickCallBack onClickCallBack = this.clickCallBack;
        if (onClickCallBack != null) {
            onClickCallBack.OnPlay(hLWBaseViewHolder.getAdapterPosition());
        }
    }
}
