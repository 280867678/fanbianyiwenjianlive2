package com.seven.movie.pay.mvp.ui.adapter;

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
import com.common.use.util.TimerHandler.ExecTimerListener;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonres.widget.MiddleLineTextView;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.pay.R;
import java.util.ArrayList;
import java.util.List;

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

    public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        return view == obj;
    }

    public void addCardItem(List<VIPInfop> list) {
        if (list == null) {
            return;
        }
        if (list.size() != 0) {
            for (int i = 0; i < list.size(); i++) {
                this.mViews.add(null);
            }
            this.mDatas = list;
        }
    }

    public int getCount() {
        return this.mViews.size();
    }

    @NonNull
    public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_vip_buy_new, viewGroup, false);
        viewGroup.addView(inflate);
        initId(inflate);
        bind((VIPInfop) this.mDatas.get(i), i);
        this.mViews.set(i, inflate);
        return inflate;
    }

    public void destroyItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        viewGroup.removeView((View) obj);
        this.mViews.set(i, null);
    }

    public void bind(VIPInfop vIPInfop, int i) {
        int countdownTime;
        this.tvName.setText(StringUtils.emptyString(vIPInfop.getName()));
        this.tvVipName.setText(StringUtils.emptyString(vIPInfop.getVipRemark()));
        setActivity(StringUtils.emptyString(vIPInfop.getSubtitle()));
        TextView textView = this.tvPrice;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(vIPInfop.getBuyPrice());
        String str = "";
        stringBuilder.append(str);
        textView.setText(stringBuilder.toString());
        textView = this.tvOldPrice;
        stringBuilder = new StringBuilder();
        stringBuilder.append(vIPInfop.getSalePrice());
        stringBuilder.append(str);
        textView.setText(stringBuilder.toString());
        this.tvOldPrice.setColor(ContextCompat.getColor(AppManager.getAppManager().getTopActivity(), R.color.white_transparent_50));
        this.ivSvip.setImageResource(getResId(vIPInfop));
        this.llBg.setBackgroundResource(svipResId(vIPInfop));
        if (vIPInfop.getRate() != 0) {
            if ((vIPInfop.getSalePrice() * vIPInfop.getRate()) / 100 != 0) {
                this.flDiscountPrice.setVisibility(0);
                textView = this.tvDiscountPrice;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("返");
                stringBuilder2.append((vIPInfop.getBuyPrice() * vIPInfop.getRate()) / 100);
                textView.setText(stringBuilder2.toString());
                countdownTime = vIPInfop.getCountdownTime() - ((int) SessionManager.getDefault().getDiffServerTime());
                if ((i == 0 || countdownTime <= 0) && vIPInfop.isSSvip() == null) {
                    this.tvTime.setVisibility(8);
                }
                this.tvTime.setVisibility(0);
                oneMinuteTimerHandler(this.tvTime, countdownTime);
                this.oneMinuteTimerHandler.startTime();
                return;
            }
        }
        this.flDiscountPrice.setVisibility(8);
        countdownTime = vIPInfop.getCountdownTime() - ((int) SessionManager.getDefault().getDiffServerTime());
        if (i == 0) {
        }
        this.tvTime.setVisibility(8);
    }

    public void setActivity(String str) {
        if (!TextUtils.isEmpty(str)) {
            CharSequence charSequence = "";
            Object obj = "<br />";
            str = str.replace(obj, charSequence).replace("<p>", charSequence).replace("</p>", obj);
            if (str.endsWith(obj)) {
                str = str.substring(0, str.length() - 6);
            }
            this.tvActivity.text(StringUtils.emptyString(str));
        }
    }

    public int svipResId(VIPInfop vIPInfop) {
        vIPInfop = vIPInfop.getVipStatus();
        if (vIPInfop == 2) {
            return R.mipmap.rchg_vip_card_bg_svip;
        }
        if (vIPInfop == 3) {
            return R.mipmap.rchg_vip_card_bg_ssvip;
        }
        if (vIPInfop == 4 || vIPInfop == 5 || vIPInfop == 6 || vIPInfop == 600) {
            return R.mipmap.rchg_vip_card_bg_vip;
        }
        return R.mipmap.rchg_vip_card_bg_vip;
    }

    public void initId(View view) {
        this.tvName = (TextView) view.findViewById(R.id.tv_name);
        this.ivFirstCharge = (ImageView) view.findViewById(R.id.iv_first_charge);
        this.tvVipName = (TextView) view.findViewById(R.id.tv_vip_name);
        this.tvActivity = (XRichText) view.findViewById(R.id.tv_activity);
        this.llBg = (LinearLayout) view.findViewById(R.id.ll_bg);
        this.ivSvip = (ImageView) view.findViewById(R.id.iv_svip);
        this.tvPrice = (TextView) view.findViewById(R.id.tv_price);
        this.tvOldPrice = (MiddleLineTextView) view.findViewById(R.id.tv_old_price);
        this.tvTime = (TextView) view.findViewById(R.id.tv_time);
        this.flDiscountPrice = (FrameLayout) view.findViewById(R.id.fl_discount_price);
        this.tvDiscountPrice = (TextView) view.findViewById(R.id.tv_discount_price);
    }

    public void oneMinuteTimerHandler(final TextView textView, final int i) {
        this.oneMinuteTimerHandler = new TimerHandler(i, 1000);
        this.oneMinuteTimerHandler.setExecTimerListener(new ExecTimerListener() {
            public void execInterval(int i) {
                TextView textView = textView;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("倒计时：");
                stringBuilder.append(TimesUtils.getMiniteToTime((long) (i - i)));
                textView.setText(stringBuilder.toString());
            }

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
        vIPInfop = vIPInfop.getVipStatus();
        if (vIPInfop == 2) {
            return R.mipmap.rchg_vip_tag_svip;
        }
        if (vIPInfop == 3) {
            return R.mipmap.rchg_vip_tag_ssvip;
        }
        if (vIPInfop == 4 || vIPInfop == 5 || vIPInfop == 6 || vIPInfop == 600) {
            return R.mipmap.rchg_vip_tag_vip;
        }
        return R.mipmap.rchg_vip_tag_vip;
    }
}
