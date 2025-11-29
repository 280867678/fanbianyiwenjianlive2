package com.one.tomato.mvp.p080ui.vip.p081ui;

import android.content.Context;
import android.support.p002v4.content.ContextCompat;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.RecommentActivity;
import com.one.tomato.entity.VipPackage;
import com.one.tomato.entity.p079db.UserInfo;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipActivity$initVipPackage$adapter$1 */
/* compiled from: VipActivity.kt */
public final class VipActivity$initVipPackage$adapter$1 extends BaseRecyclerViewAdapter<VipPackage> {
    final /* synthetic */ UserInfo $userInfo;
    final /* synthetic */ VipActivity this$0;

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onLoadMore() {
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VipActivity$initVipPackage$adapter$1(VipActivity vipActivity, UserInfo userInfo, ArrayList arrayList, Context context, int i, List list, RecyclerView recyclerView) {
        super(context, i, list, recyclerView);
        this.this$0 = vipActivity;
        this.$userInfo = userInfo;
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, VipPackage vipPackage) {
        String str;
        Intrinsics.checkParameterIsNotNull(baseViewHolder, "holder");
        Intrinsics.checkParameterIsNotNull(vipPackage, "itemData");
        super.convert(baseViewHolder, (Object) vipPackage);
        int indexOf = this.mData.indexOf(vipPackage);
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.cl_root);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_content);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_cur_price);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_origin_price);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_activity);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.iv_lf);
        ((TextView) baseViewHolder.getView(R.id.tv_title)).setText(vipPackage.name);
        textView2.setText(AppUtil.getString(R.string.vip_money_cur, Integer.valueOf(vipPackage.actualPrice / 100)));
        if (vipPackage.vipDay > 0) {
            if (textView != null) {
                textView.setVisibility(0);
            }
            textView.setText("赠送" + vipPackage.vipDay + (char) 22825);
        } else if (textView != null) {
            textView.setVisibility(8);
        }
        UserInfo userInfo = this.$userInfo;
        Intrinsics.checkExpressionValueIsNotNull(userInfo, "userInfo");
        if (userInfo.getVipType() == 1 && vipPackage.days == Integer.MAX_VALUE) {
            if (textView2 != null) {
                textView2.setTextColor(ContextCompat.getColor(this.mContext, R.color.color_F4BB00));
            }
            relativeLayout.setBackgroundResource(R.drawable.vip_choose_bg_yes);
        } else if (this.this$0.packageSelect == indexOf) {
            if (textView2 != null) {
                textView2.setTextColor(ContextCompat.getColor(this.mContext, R.color.color_F4BB00));
            }
            relativeLayout.setBackgroundResource(R.drawable.vip_choose_bg_yes);
        } else {
            if (textView2 != null) {
                textView2.setTextColor(ContextCompat.getColor(this.mContext, R.color.text_dark));
            }
            relativeLayout.setBackgroundResource(R.drawable.vip_choose_bg_no);
        }
        if (vipPackage.showActivityPic) {
            Intrinsics.checkExpressionValueIsNotNull(imageView, "iv_activity");
            imageView.setVisibility(0);
            Context context = this.mContext;
            RecommentActivity recommentActivity = this.this$0.recommentActivity;
            if (recommentActivity == null || (str = recommentActivity.picUrl) == null) {
                str = "";
            }
            ImageLoaderUtil.loadSecImage(context, imageView, new ImageBean(str), ImageLoaderUtil.getCenterInsideImageOption(imageView));
        } else {
            Intrinsics.checkExpressionValueIsNotNull(imageView, "iv_activity");
            imageView.setVisibility(8);
        }
        int i = vipPackage.vipType;
        int i2 = 4;
        if (i != 1) {
            if (i == 2) {
                i2 = 1;
            } else if (i == 3) {
                i2 = 2;
            } else if (i == 5) {
                i2 = 3;
            } else if (i != 4) {
                i2 = 0;
            }
        }
        if (vipPackage.vipType == 1) {
            Intrinsics.checkExpressionValueIsNotNull(textView4, "iv_lf");
            textView4.setVisibility(0);
            textView4.setText(AppUtil.getString(R.string.vip_foever_sale));
            if (textView != null) {
                textView.setVisibility(0);
            }
            textView.setText(AppUtil.getString(R.string.vip_power4));
        } else if (Intrinsics.compare(this.this$0.buildingGirlThreshold, i2) == 0 || Intrinsics.compare(this.this$0.buildingGirlThreshold, i2) == -1) {
            Intrinsics.checkExpressionValueIsNotNull(textView4, "iv_lf");
            textView4.setVisibility(0);
            textView4.setText(AppUtil.getString(R.string.vip_power4));
        } else {
            Intrinsics.checkExpressionValueIsNotNull(textView4, "iv_lf");
            textView4.setVisibility(8);
        }
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onEmptyRefresh(int i) {
        this.this$0.requestData();
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        super.onRecyclerItemClick(baseQuickAdapter, view, i);
        VipPackage vipPackage = (VipPackage) getItem(i);
        UserInfo userInfo = this.$userInfo;
        Intrinsics.checkExpressionValueIsNotNull(userInfo, "userInfo");
        if (userInfo.getVipType() == 1) {
            ToastUtil.showCenterToast((int) R.string.vip_open_vip_forever1);
            return;
        }
        this.this$0.vipPackage = this.mData.get(i);
        this.this$0.packageSelect = i;
        notifyDataSetChanged();
        VipActivity vipActivity = this.this$0;
        VipPackage vipPackage2 = vipActivity.vipPackage;
        vipActivity.updateSelectPackagePrice(vipPackage2 != null ? Integer.valueOf(vipPackage2.actualPrice) : null);
    }
}
