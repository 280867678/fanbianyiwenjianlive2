package co.tinode.tindroid;

import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.app.Fragment;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import co.tinode.tindroid.MessageActivity;
import co.tinode.tindroid.presenter.MessagePresenterImpl;
import co.tinode.tindroid.widgets.DialogUtil;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.basic.network.NetUtil;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.model.JCMyOrderData;
import com.one.cucumber.p290i.C9025c;
import p477jc.glide.Glide;
import p477jc.glide.RequestManager;
import p477jc.glide.request.RequestOptions;
import p477jc.mall.p487e.AbstractC18987d;

/* loaded from: classes2.dex */
public class OrderDetailFragment extends Fragment {

    /* renamed from: a */
    public RoundedImageView f3789a;

    /* renamed from: b */
    public TextView f3790b;

    /* renamed from: c */
    public TextView f3791c;

    /* renamed from: d */
    public TextView f3792d;

    /* renamed from: e */
    public TextView f3793e;

    /* renamed from: f */
    public TextView f3794f;

    /* renamed from: g */
    public TextView f3795g;

    /* renamed from: h */
    public TextView f3796h;

    /* renamed from: i */
    public TextView f3797i;

    /* renamed from: j */
    public TextView f3798j;

    /* renamed from: k */
    public TextView f3799k;

    /* renamed from: l */
    public TextView f3800l;

    /* renamed from: m */
    public TextView f3801m;

    /* renamed from: n */
    public TextView f3802n;

    /* renamed from: o */
    public TextView f3803o;

    /* renamed from: p */
    public TextView f3804p;

    /* renamed from: q */
    public TextView f3805q;

    /* renamed from: r */
    public Button f3806r;

    /* renamed from: s */
    public ClipboardManager f3807s;

    /* renamed from: t */
    public View.OnClickListener f3808t = new View.OnClickListener() { // from class: co.tinode.tindroid.OrderDetailFragment.3
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogUtil.showCancleOrderDialog(OrderDetailFragment.this.getContext(), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.OrderDetailFragment.3.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    AbstractC18987d dVar;
                    if (!NetUtil.isNetConnect()) {
                        JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                        return;
                    }
                    MessageActivity messageActivity = (MessageActivity) OrderDetailFragment.this.getActivity();
                    if (messageActivity != null && !messageActivity.isDestroyed() && (dVar = messageActivity.f3704d) != null) {
                        final MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) dVar;
                        if (messagePresenterImpl.f3907i != null) {
                            ((MessageActivity) messagePresenterImpl.f3901c).showWaitDialog();
                            JCCoreHttpInterface.getInstance().orderCancel(messagePresenterImpl.f3907i.getId(), 3, new RequestCallback() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.9
                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                public void onFailure(int i2, String str, ResponseBean responseBean) {
                                    if ("当前订单状态不能被取消".equals("" + str)) {
                                        ((MessageActivity) messagePresenterImpl.f3901c).hideWwatDialog();
                                        messagePresenterImpl.m68484e();
                                        return;
                                    }
                                    ((MessageActivity) messagePresenterImpl.f3901c).hideWwatDialog();
                                    JCCoreApplication.showJcToast(str);
                                }

                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                public void onSuccess(ResponseBean responseBean) {
                                    ((MessageActivity) messagePresenterImpl.f3901c).hideWwatDialog();
                                    messagePresenterImpl.m68484e();
                                }
                            });
                        }
                    }
                }
            });
        }
    };

    /* renamed from: u */
    public DialogInterface.OnClickListener f3809u = new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.OrderDetailFragment.4
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            AbstractC18987d dVar;
            if (!NetUtil.isNetConnect()) {
                JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                return;
            }
            MessageActivity messageActivity = (MessageActivity) OrderDetailFragment.this.getActivity();
            if (messageActivity != null && !messageActivity.isDestroyed() && (dVar = messageActivity.f3704d) != null) {
                final MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) dVar;
                if (messagePresenterImpl.f3907i != null) {
                    ((MessageActivity) messagePresenterImpl.f3901c).showWaitDialog();
                    JCCoreHttpInterface.getInstance().orderFinish(messagePresenterImpl.f3907i.getId(), new RequestCallback() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.10
                        @Override // co.tinode.tinodesdk.http.RequestCallback
                        public void onFailure(int i2, String str, ResponseBean responseBean) {
                            ((MessageActivity) messagePresenterImpl.f3901c).hideWwatDialog();
                            JCCoreApplication.showJcToast(str);
                        }

                        @Override // co.tinode.tinodesdk.http.RequestCallback
                        public void onSuccess(ResponseBean responseBean) {
                            ((MessageActivity) messagePresenterImpl.f3901c).hideWwatDialog();
                            messagePresenterImpl.f3914p = true;
                            messagePresenterImpl.m68484e();
                            JCCoreApplication.showJcToast("订单已完成");
                        }
                    });
                }
            }
        }
    };

    /* renamed from: v */
    public View.OnClickListener f3810v = new View.OnClickListener() { // from class: co.tinode.tindroid.OrderDetailFragment.5
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractC18987d dVar;
            if (!NetUtil.isNetConnect()) {
                JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                return;
            }
            MessageActivity messageActivity = (MessageActivity) OrderDetailFragment.this.getActivity();
            if (messageActivity != null && !messageActivity.isDestroyed() && (dVar = messageActivity.f3704d) != null) {
                ((MessagePresenterImpl) dVar).m68501a();
            }
        }
    };

    /* renamed from: w */
    public View.OnClickListener f3811w = new View.OnClickListener() { // from class: co.tinode.tindroid.OrderDetailFragment.6
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!NetUtil.isNetConnect()) {
                JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                return;
            }
            MessageActivity messageActivity = (MessageActivity) OrderDetailFragment.this.getActivity();
            if (messageActivity != null && !messageActivity.isDestroyed() && messageActivity.f3704d != null) {
                messageActivity.m68564a();
            }
        }
    };

    /* renamed from: a */
    public void m68525a() {
        MessageActivity messageActivity;
        AbstractC18987d dVar;
        JCMyOrderData jCMyOrderData;
        int i;
        TextView textView;
        int i2;
        TextView textView2;
        TextView textView3;
        int parseColor;
        int i3;
        TextView textView4;
        int i4;
        TextView textView5;
        int i5;
        TextView textView6;
        int i6;
        TextView textView7;
        int i7;
        TextView textView8;
        int i8;
        TextView textView9;
        int i9;
        TextView textView10;
        TextView textView11;
        Button button;
        View.OnClickListener onClickListener;
        TextView textView12;
        int parseColor2;
        TextView textView13;
        String str;
        if (isVisible() && (messageActivity = (MessageActivity) getActivity()) != null && !messageActivity.isDestroyed() && (dVar = messageActivity.f3704d) != null && (jCMyOrderData = ((MessagePresenterImpl) dVar).f3907i) != null) {
            RequestManager with = Glide.with(getContext());
            with.load("" + jCMyOrderData.getLogo()).apply(new RequestOptions().placeholder(C1528R.C1530drawable.ui_bg_pictureloading_small).error(C1528R.C1530drawable.ui_bg_pictureloading_small)).into(this.f3789a);
            this.f3790b.setText(JCCoreHttpInterface.isNull(jCMyOrderData.getSkuName()) ? "/" : jCMyOrderData.getSkuName());
            TextView textView14 = this.f3791c;
            textView14.setText("" + jCMyOrderData.getId());
            this.f3792d.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.OrderDetailFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ClipboardManager clipboardManager = OrderDetailFragment.this.f3807s;
                    clipboardManager.setText("" + OrderDetailFragment.this.f3791c.getText().toString());
                    JCCoreApplication.showJcToast("复制成功");
                }
            });
            this.f3793e.setText(JCUIInterface.Time2TimeFTimeZone(jCMyOrderData.getCreateTime()));
            String str2 = "#999999";
            if (JCCoreHttpInterface.isNull(jCMyOrderData.getEndTime())) {
                this.f3794f.setText("/");
                textView = this.f3794f;
                i = Color.parseColor(str2);
            } else {
                this.f3794f.setText(JCUIInterface.Time2TimeFTimeZone(jCMyOrderData.getEndTime()));
                textView = this.f3794f;
                i = Color.parseColor("#333333");
            }
            textView.setTextColor(i);
            if (jCMyOrderData.getDuration() == 0) {
                this.f3795g.setText("/");
                textView2 = this.f3795g;
                i2 = Color.parseColor(str2);
            } else {
                this.f3795g.setText(JCUIInterface.second2Time(jCMyOrderData.getDuration()));
                textView2 = this.f3795g;
                i2 = Color.parseColor("#333333");
            }
            textView2.setTextColor(i2);
            if (JCCoreHttpInterface.isNull(jCMyOrderData.getSkuName())) {
                this.f3796h.setText("/");
                textView3 = this.f3796h;
                parseColor = Color.parseColor(str2);
            } else {
                this.f3796h.setText(JCCoreHttpInterface.isNull(jCMyOrderData.getSkuName()) ? "" : jCMyOrderData.getSkuName());
                textView3 = this.f3796h;
                parseColor = Color.parseColor("#333333");
            }
            textView3.setTextColor(parseColor);
            if (JCCoreInterface.getMoneyView() == 2 || jCMyOrderData.getSinglePrice() == -1) {
                this.f3797i.setText("/");
                textView4 = this.f3797i;
                i3 = Color.parseColor(str2);
            } else {
                TextView textView15 = this.f3797i;
                textView15.setText("" + JCCoreInterface.integer2Money(jCMyOrderData.getSinglePrice()));
                textView4 = this.f3797i;
                i3 = Color.parseColor("#333333");
            }
            textView4.setTextColor(i3);
            if (jCMyOrderData.getBuyNum() == -1) {
                this.f3798j.setText("/");
                textView5 = this.f3798j;
                i4 = Color.parseColor(str2);
            } else {
                TextView textView16 = this.f3798j;
                textView16.setText("" + jCMyOrderData.getBuyNum());
                textView5 = this.f3798j;
                i4 = Color.parseColor("#333333");
            }
            textView5.setTextColor(i4);
            if (JCCoreInterface.getMoneyView() == 2 || jCMyOrderData.getAmount() == -1) {
                this.f3804p.setText("/");
                textView6 = this.f3804p;
                i5 = Color.parseColor(str2);
            } else {
                this.f3804p.setText(JCCoreInterface.integer2Money(jCMyOrderData.getAmount()));
                textView6 = this.f3804p;
                i5 = Color.parseColor("#333333");
            }
            textView6.setTextColor(i5);
            if (JCCoreInterface.getMoneyView() == 2 || jCMyOrderData.getShouldAmount() == -1) {
                this.f3803o.setText("/");
                textView7 = this.f3803o;
                i6 = Color.parseColor(str2);
            } else {
                this.f3803o.setText(JCCoreInterface.integer2Money(jCMyOrderData.getShouldAmount()));
                textView7 = this.f3803o;
                i6 = Color.parseColor("#333333");
            }
            textView7.setTextColor(i6);
            if (jCMyOrderData.getRechargeMoney() == -1 || jCMyOrderData.getRechargeMoney() == 0) {
                this.f3802n.setText("/");
                textView8 = this.f3802n;
                i7 = Color.parseColor(str2);
            } else {
                this.f3802n.setText(JCCoreInterface.integer2Money(jCMyOrderData.getRechargeMoney()));
                textView8 = this.f3802n;
                i7 = Color.parseColor("#333333");
            }
            textView8.setTextColor(i7);
            if (JCCoreHttpInterface.isNull(jCMyOrderData.getReachValue())) {
                this.f3801m.setText("/");
                textView9 = this.f3801m;
                i8 = Color.parseColor(str2);
            } else {
                TextView textView17 = this.f3801m;
                textView17.setText("" + jCMyOrderData.getReachValue());
                textView9 = this.f3801m;
                i8 = Color.parseColor("#333333");
            }
            textView9.setTextColor(i8);
            if (jCMyOrderData.getStatus() != 2 || jCMyOrderData.getUserComment() >= 1) {
                this.f3805q.setOnClickListener(null);
                if (jCMyOrderData.getUserComment() == 1) {
                    textView13 = this.f3805q;
                    str = "赞";
                } else if (jCMyOrderData.getUserComment() == 2) {
                    textView13 = this.f3805q;
                    str = "踩";
                } else {
                    this.f3805q.setText("/");
                    textView12 = this.f3805q;
                    parseColor2 = Color.parseColor(str2);
                    textView12.setTextColor(parseColor2);
                }
                textView13.setText(str);
                textView12 = this.f3805q;
                parseColor2 = Color.parseColor("#333333");
                textView12.setTextColor(parseColor2);
            } else {
                this.f3805q.setTextColor(Color.parseColor("#F7A24D"));
                SpannableString spannableString = new SpannableString("去评价");
                spannableString.setSpan(new UnderlineSpan(), 0, 3, 17);
                this.f3805q.setText(spannableString);
                this.f3805q.setOnClickListener(this.f3811w);
            }
            String Int2Payway = JCUIInterface.Int2Payway(jCMyOrderData.getPayWay());
            TextView textView18 = this.f3799k;
            textView18.setText("" + Int2Payway);
            if ("未选择".equals(Int2Payway)) {
                textView10 = this.f3799k;
                i9 = Color.parseColor(str2);
            } else {
                textView10 = this.f3799k;
                i9 = Color.parseColor("#333333");
            }
            textView10.setTextColor(i9);
            if (jCMyOrderData.getPayAmount() == null || jCMyOrderData.getPayAmount().longValue() == -1) {
                this.f3800l.setText("/");
                textView11 = this.f3800l;
            } else {
                this.f3800l.setText(JCCoreInterface.integer2Money(jCMyOrderData.getPayAmount().longValue()));
                textView11 = this.f3800l;
                str2 = "#FFFE5223";
            }
            textView11.setTextColor(Color.parseColor(str2));
            if (jCMyOrderData.getStatus() == 1) {
                this.f3806r.setText("取消订单");
                button = this.f3806r;
                onClickListener = this.f3808t;
            } else if (jCMyOrderData.getStatus() == 8) {
                this.f3806r.setText("完成订单");
                button = this.f3806r;
                onClickListener = new View.OnClickListener() { // from class: co.tinode.tindroid.OrderDetailFragment.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        DialogUtil.showFinishDialog(OrderDetailFragment.this.getActivity(), "完成订单", "确定完成这笔订单吗？", OrderDetailFragment.this.f3809u);
                    }
                };
            } else {
                this.f3806r.setText(C9025c.C9102z.C9119q.f30228h);
                button = this.f3806r;
                onClickListener = this.f3810v;
            }
            button.setOnClickListener(onClickListener);
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f3807s = (ClipboardManager) getContext().getSystemService("clipboard");
    }

    @Override // android.support.p019v4.app.Fragment
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(C1528R.C1532layout.ui_orderdetail, viewGroup, false);
        this.f3789a = (RoundedImageView) inflate.findViewById(C1528R.C1531id.iv_logo);
        this.f3790b = (TextView) inflate.findViewById(C1528R.C1531id.tv_title);
        this.f3791c = (TextView) inflate.findViewById(C1528R.C1531id.tv_orderId);
        this.f3793e = (TextView) inflate.findViewById(C1528R.C1531id.tv_createTime);
        this.f3794f = (TextView) inflate.findViewById(C1528R.C1531id.tv_endTime);
        this.f3795g = (TextView) inflate.findViewById(C1528R.C1531id.tv_tradeTime);
        this.f3796h = (TextView) inflate.findViewById(C1528R.C1531id.tv_name);
        this.f3792d = (TextView) inflate.findViewById(C1528R.C1531id.tv_copy);
        this.f3797i = (TextView) inflate.findViewById(C1528R.C1531id.tv_singlePrice);
        this.f3798j = (TextView) inflate.findViewById(C1528R.C1531id.tv_buyNum);
        this.f3799k = (TextView) inflate.findViewById(C1528R.C1531id.tv_payWay);
        this.f3800l = (TextView) inflate.findViewById(C1528R.C1531id.tv_payAmount);
        this.f3801m = (TextView) inflate.findViewById(C1528R.C1531id.tv_reachValue);
        this.f3802n = (TextView) inflate.findViewById(C1528R.C1531id.tv_rechargeMoney);
        this.f3803o = (TextView) inflate.findViewById(C1528R.C1531id.tv_shouldAmount);
        this.f3804p = (TextView) inflate.findViewById(C1528R.C1531id.tv_amount);
        this.f3805q = (TextView) inflate.findViewById(C1528R.C1531id.tv_pingjia);
        Button button = (Button) inflate.findViewById(C1528R.C1531id.tv_cancle);
        this.f3806r = button;
        if (Build.VERSION.SDK_INT < 21) {
            button.setBackgroundResource(JCUITemplateUtil.getInstance().getThemeButtonBg());
            ViewGroup.LayoutParams layoutParams = this.f3806r.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (int) JCUtil.dp2px(getContext(), 44.0f);
            }
        }
        return inflate;
    }

    @Override // android.support.p019v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            m68525a();
        }
    }
}
