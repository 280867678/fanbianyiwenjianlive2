package com.seven.movie.pay.mvp.p097ui.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.PagerAdapter;
import cn.droidlover.xrichtext.XRichText;
import com.common.use.util.StringUtils;
import com.common.use.util.TimerHandler;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonres.widget.MiddleLineTextView;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.pay.C5080R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.seven.movie.pay.mvp.ui.adapter.VipBuyPagerAdapter */
/* loaded from: classes2.dex */
public class VipBuyPagerAdapter extends PagerAdapter {
    public static final int HALF_YEAR_ID = 700;
    public static final int MONTH_ID = 600;
    public static final int PROMOTION_ID = 900;
    public static final int QUARTER_ID = 650;
    public static final int SVIP_HALF_YEAR_ID = 810;
    public static final int SVIP_YEAR_ID = 820;
    public static final int YEAR_ID = 800;
    FrameLayout flDiscountPrice;
    ImageView ivFirstCharge;
    ImageView ivSvip;
    LinearLayout llBg;
    private List<VIPInfop> mDatas = new ArrayList();
    private List<View> mViews = new ArrayList();
    private TimerHandler oneMinuteTimerHandler;
    XRichText tvActivity;
    TextView tvDiscountPrice;
    TextView tvName;
    MiddleLineTextView tvOldPrice;
    TextView tvPrice;
    TextView tvTime;
    TextView tvVipName;

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        return view == obj;
    }

    public void addCardItem(List<VIPInfop> list) {
        if (!(list == null || list.size() == 0)) {
            for (int i = 0; i < list.size(); i++) {
                this.mViews.add(null);
            }
            this.mDatas = list;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.mViews.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C5080R.C5087layout.item_vip_buy_new, viewGroup, false);
        viewGroup.addView(inflate);
        initId(inflate);
        bind(this.mDatas.get(i), i);
        this.mViews.set(i, inflate);
        return inflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        viewGroup.removeView((View) obj);
        this.mViews.set(i, null);
    }

    public void bind(VIPInfop vIPInfop, int i) {
        this.tvName.setText(StringUtils.emptyString(vIPInfop.getName()));
        this.tvVipName.setText(StringUtils.emptyString(vIPInfop.getVipRemark()));
        setActivity(StringUtils.emptyString(vIPInfop.getSubtitle()));
        TextView textView = this.tvPrice;
        textView.setText(vIPInfop.getBuyPrice() + "");
        MiddleLineTextView middleLineTextView = this.tvOldPrice;
        middleLineTextView.setText(vIPInfop.getSalePrice() + "");
        this.tvOldPrice.setColor(ContextCompat.getColor(AppManager.getAppManager().getTopActivity(), C5080R.C5083color.white_transparent_50));
        this.ivSvip.setImageResource(getResId(vIPInfop));
        this.llBg.setBackgroundResource(svipResId(vIPInfop));
        if (vIPInfop.getRate() == 0 || (vIPInfop.getSalePrice() * vIPInfop.getRate()) / 100 == 0) {
            this.flDiscountPrice.setVisibility(8);
        } else {
            this.flDiscountPrice.setVisibility(0);
            TextView textView2 = this.tvDiscountPrice;
            textView2.setText("返" + ((vIPInfop.getBuyPrice() * vIPInfop.getRate()) / 100));
        }
        int countdownTime = vIPInfop.getCountdownTime() - ((int) SessionManager.getDefault().getDiffServerTime());
        if ((i != 0 || countdownTime <= 0) && !vIPInfop.isSSvip()) {
            this.tvTime.setVisibility(8);
            return;
        }
        this.tvTime.setVisibility(0);
        oneMinuteTimerHandler(this.tvTime, countdownTime);
        this.oneMinuteTimerHandler.startTime();
    }

    public void setActivity(String str) {
        if (!TextUtils.isEmpty(str)) {
            String replace = str.replace("<br />", "").replace("<p>", "").replace("</p>", "<br />");
            if (replace.endsWith("<br />")) {
                replace = replace.substring(0, replace.length() - 6);
            }
            this.tvActivity.text(StringUtils.emptyString(replace));
        }
    }

    public int svipResId(VIPInfop vIPInfop) {
        int vipStatus = vIPInfop.getVipStatus();
        if (vipStatus == 2) {
            return C5080R.mipmap.rchg_vip_card_bg_svip;
        }
        if (vipStatus == 3) {
            return C5080R.mipmap.rchg_vip_card_bg_ssvip;
        }
        if (vipStatus == 4 || vipStatus == 5 || vipStatus == 6 || vipStatus == 600) {
            return C5080R.mipmap.rchg_vip_card_bg_vip;
        }
        return C5080R.mipmap.rchg_vip_card_bg_vip;
    }

    public void initId(View view) {
        this.tvName = (TextView) view.findViewById(C5080R.C5085id.tv_name);
        this.ivFirstCharge = (ImageView) view.findViewById(C5080R.C5085id.iv_first_charge);
        this.tvVipName = (TextView) view.findViewById(C5080R.C5085id.tv_vip_name);
        this.tvActivity = (XRichText) view.findViewById(C5080R.C5085id.tv_activity);
        this.llBg = (LinearLayout) view.findViewById(C5080R.C5085id.ll_bg);
        this.ivSvip = (ImageView) view.findViewById(C5080R.C5085id.iv_svip);
        this.tvPrice = (TextView) view.findViewById(C5080R.C5085id.tv_price);
        this.tvOldPrice = (MiddleLineTextView) view.findViewById(C5080R.C5085id.tv_old_price);
        this.tvTime = (TextView) view.findViewById(C5080R.C5085id.tv_time);
        this.flDiscountPrice = (FrameLayout) view.findViewById(C5080R.C5085id.fl_discount_price);
        this.tvDiscountPrice = (TextView) view.findViewById(C5080R.C5085id.tv_discount_price);
    }

    public void oneMinuteTimerHandler(final TextView textView, final int i) {
        this.oneMinuteTimerHandler = new TimerHandler(i, 1000L);
        this.oneMinuteTimerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.pay.mvp.ui.adapter.VipBuyPagerAdapter.1
            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void execInterval(int i2) {
                TextView textView2 = textView;
                textView2.setText("倒计时：" + TimesUtils.getMiniteToTime(i - i2));
            }

            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void autoFinish() {
                textView.setVisibility(8);
            }
        });
    }

    public void destoryTimer() {
        TimerHandler timerHandler = this.oneMinuteTimerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
        }
    }

    public int getResId(VIPInfop vIPInfop) {
        int vipStatus = vIPInfop.getVipStatus();
        if (vipStatus == 2) {
            return C5080R.mipmap.rchg_vip_tag_svip;
        }
        if (vipStatus == 3) {
            return C5080R.mipmap.rchg_vip_tag_ssvip;
        }
        if (vipStatus == 4 || vipStatus == 5 || vipStatus == 6 || vipStatus == 600) {
            return C5080R.mipmap.rchg_vip_tag_vip;
        }
        return C5080R.mipmap.rchg_vip_tag_vip;
    }
}
