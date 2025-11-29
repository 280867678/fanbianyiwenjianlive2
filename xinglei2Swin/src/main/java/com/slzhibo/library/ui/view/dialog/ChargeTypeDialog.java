package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.RelationLastLiveEntity;
import com.slzhibo.library.model.StartLiveVerifyEntity;
import com.slzhibo.library.ui.interfaces.OnPayLiveCallback;
import com.slzhibo.library.ui.view.dialog.SpinnerDialog.OnSpinnerItemClickListener;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.math.BigDecimal;
import java.util.Arrays;

public class ChargeTypeDialog extends BaseDialogFragment {
    private String chargeType;
    private SpinnerDialog chargeTypePop;
    private EditText etTicketsPrice;
    private String isAllowTicket;
    private String isRelation;
    private LinearLayout llRelationBg;
    private LinearLayout llTicketsPriceBg;
    private LinearLayout llUsePropsBg;
    private OnPayLiveCallback onSubmitListener;
    private RelationLastLiveEntity relationLastLiveEntity;
    private SpinnerDialog relationLivePop;
    private String ticketPrice;
    private TextView tvCancel;
    private TextView tvChargeType;
    private TextView tvPriceTimes;
    private TextView tvQueryTips;
    private TextView tvRelationLive;
    private TextView tvSubmit;
    private TextView tvUseProps;
    private SpinnerDialog usePropsPop;
    private StartLiveVerifyEntity verifyEntity;

    public double getWidthScale() {
        return 0.72d;
    }

    public ChargeTypeDialog() {
        String str = "0";
        this.chargeType = str;
        this.isAllowTicket = str;
        this.isRelation = str;
    }

    public static ChargeTypeDialog newInstance(StartLiveVerifyEntity startLiveVerifyEntity, OnPayLiveCallback onPayLiveCallback) {
        Bundle bundle = new Bundle();
        Fragment chargeTypeDialog = new ChargeTypeDialog();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, startLiveVerifyEntity);
        chargeTypeDialog.setArguments(bundle);
        chargeTypeDialog.setOnSubmitListener(onPayLiveCallback);
        return chargeTypeDialog;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.verifyEntity = (StartLiveVerifyEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_pay_charge_type;
    }

    protected void initView(View view) {
        this.llTicketsPriceBg = (LinearLayout) view.findViewById(R.id.ll_tickets_price_bg);
        this.llUsePropsBg = (LinearLayout) view.findViewById(R.id.ll_use_props_bg);
        this.llRelationBg = (LinearLayout) view.findViewById(R.id.ll_last_live_bg);
        this.tvChargeType = (TextView) view.findViewById(R.id.tv_charge_type);
        this.tvUseProps = (TextView) view.findViewById(R.id.tv_use_props);
        this.tvRelationLive = (TextView) view.findViewById(R.id.tv_relation_live);
        this.tvQueryTips = (TextView) view.findViewById(R.id.tv_query_tips);
        this.tvCancel = (TextView) view.findViewById(R.id.tv_cancel);
        this.tvSubmit = (TextView) view.findViewById(R.id.tv_submit);
        this.tvPriceTimes = (TextView) view.findViewById(R.id.tv_price_times);
        this.etTicketsPrice = (EditText) view.findViewById(R.id.et_tickets_price);
        view = this.verifyEntity;
        if (view != null && TextUtils.isEmpty(view.getTicketPriceIntervalTips()) == null) {
            this.etTicketsPrice.setHint(this.mContext.getString(R.string.fq_pay_tickets_price_interval_tips, new Object[]{this.verifyEntity.getTicketPriceIntervalTips()}));
        }
        this.tvPriceTimes.setText(this.mContext.getString(R.string.fq_pay_ticket_price, new Object[]{r2.getString(R.string.fq_sl_money_str)}));
        initDefaultData();
    }

    private void initDefaultData() {
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.fq_charge_type_menu);
        String[] stringArray2 = this.mContext.getResources().getStringArray(R.array.fq_allow_type_menu);
        String[] stringArray3 = this.mContext.getResources().getStringArray(R.array.fq_relation_type_menu);
        this.chargeTypePop = new SpinnerDialog((Fragment) this, Arrays.asList(stringArray));
        this.chargeTypePop.setBackground(0);
        this.usePropsPop = new SpinnerDialog((Fragment) this, Arrays.asList(stringArray2));
        this.usePropsPop.setBackground(0);
        this.relationLivePop = new SpinnerDialog((Fragment) this, Arrays.asList(stringArray3));
        this.relationLivePop.setBackground(0);
        this.tvChargeType.setText(stringArray[0]);
        this.tvUseProps.setText(stringArray2[0]);
        this.tvRelationLive.setText(stringArray3[0]);
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.tvChargeType.post(new Runnable() {
            public void run() {
                ChargeTypeDialog.this.chargeTypePop.setWidth(ChargeTypeDialog.this.tvChargeType.getMeasuredWidth());
            }
        });
        this.tvUseProps.post(new Runnable() {
            public void run() {
                ChargeTypeDialog.this.usePropsPop.setWidth(ChargeTypeDialog.this.tvUseProps.getMeasuredWidth());
            }
        });
        this.tvRelationLive.post(new Runnable() {
            public void run() {
                ChargeTypeDialog.this.relationLivePop.setWidth(ChargeTypeDialog.this.tvRelationLive.getMeasuredWidth());
            }
        });
        this.tvChargeType.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                ChargeTypeDialog.this.chargeTypePop.showPopupWindow(view);
            }
        });
        this.tvUseProps.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                ChargeTypeDialog.this.usePropsPop.showPopupWindow(view);
            }
        });
        this.tvRelationLive.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                ChargeTypeDialog.this.relationLivePop.showPopupWindow(view);
            }
        });
        this.chargeTypePop.setOnSpinnerItemClickListener(new OnSpinnerItemClickListener() {
            public void onItemClick(String str, int i) {
                ChargeTypeDialog.this.tvChargeType.setText(str);
                ChargeTypeDialog.this.chargeType = i == 0 ? "0" : "1";
                str = ChargeTypeDialog.this;
                boolean z = true;
                if (i != 1) {
                    z = false;
                }
                str.initContentView(z);
            }
        });
        this.usePropsPop.setOnSpinnerItemClickListener(new OnSpinnerItemClickListener() {
            public void onItemClick(String str, int i) {
                ChargeTypeDialog.this.tvUseProps.setText(str);
                ChargeTypeDialog.this.isAllowTicket = i == 1 ? "1" : "0";
            }
        });
        this.relationLivePop.setOnSpinnerItemClickListener(new OnSpinnerItemClickListener() {
            public void onItemClick(String str, int i) {
                ChargeTypeDialog.this.tvRelationLive.setText(str);
                if (i == 1) {
                    ChargeTypeDialog.this.isRelation = "1";
                    ChargeTypeDialog.this.sendRelationRequest();
                    return;
                }
                ChargeTypeDialog.this.isRelation = "0";
                ChargeTypeDialog.this.tvQueryTips.setVisibility(4);
            }
        });
        this.tvCancel.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                ChargeTypeDialog.this.dismiss();
            }
        });
        this.tvSubmit.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                String str = "0";
                if (TextUtils.equals(ChargeTypeDialog.this.chargeType, str) != null) {
                    if (ChargeTypeDialog.this.onSubmitListener != null) {
                        ChargeTypeDialog.this.dismiss();
                        ChargeTypeDialog.this.onSubmitListener.onPayLiveInfoSubmit("0", "", ChargeTypeDialog.this.isAllowTicket, ChargeTypeDialog.this.isRelation, null);
                    }
                    return;
                }
                view = ChargeTypeDialog.this;
                view.ticketPrice = view.etTicketsPrice.getText().toString().trim();
                if (TextUtils.isEmpty(ChargeTypeDialog.this.ticketPrice) != null) {
                    ChargeTypeDialog.this.showToast(R.string.fq_pay_tickets_price_empty_tips);
                    return;
                }
                if (ChargeTypeDialog.this.ticketPrice.startsWith(str) == null) {
                    if (ChargeTypeDialog.this.ticketPrice.startsWith(".") == null) {
                        double string2Double = NumberUtils.string2Double(ChargeTypeDialog.this.ticketPrice);
                        if (SysConfigInfoManager.getInstance().isEnableExchangeProportion() != null) {
                            string2Double = NumberUtils.mul(string2Double, 100.0d);
                        } else {
                            string2Double = BigDecimal.valueOf(NumberUtils.mul(string2Double, 100.0d)).divide(new BigDecimal(10)).doubleValue();
                        }
                        if (ChargeTypeDialog.this.onSubmitListener != null) {
                            if (ChargeTypeDialog.this.relationLastLiveEntity == null) {
                                ChargeTypeDialog.this.isRelation = str;
                            }
                            ChargeTypeDialog.this.onSubmitListener.onPayLiveInfoSubmit(ChargeTypeDialog.this.chargeType, String.valueOf(new Double(string2Double).longValue()), ChargeTypeDialog.this.isAllowTicket, ChargeTypeDialog.this.isRelation, ChargeTypeDialog.this.relationLastLiveEntity);
                            ChargeTypeDialog.this.resetData();
                            ChargeTypeDialog.this.dismiss();
                        }
                        return;
                    }
                }
                ChargeTypeDialog.this.showToast(R.string.fq_pay_live_price_error);
            }
        });
    }

    public void setOnSubmitListener(OnPayLiveCallback onPayLiveCallback) {
        this.onSubmitListener = onPayLiveCallback;
    }

    private void initContentView(boolean z) {
        int i = 0;
        this.llTicketsPriceBg.setVisibility(z ? 0 : 4);
        this.llUsePropsBg.setVisibility(z ? 0 : 4);
        this.llRelationBg.setVisibility(z ? 0 : 4);
        TextView textView = this.tvQueryTips;
        if (!z) {
            i = 4;
        }
        textView.setVisibility(i);
    }

    private void sendRelationRequest() {
        ApiRetrofit.getInstance().getApiService().getRecentlyTicketRoomService(new RequestParams().getStartPayLiveVerifyParams()).map(new ServerResultFunction<RelationLastLiveEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<RelationLastLiveEntity>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                ChargeTypeDialog.this.tvQueryTips.setVisibility(0);
                ChargeTypeDialog.this.tvQueryTips.setText(R.string.fq_pay_relation_live_times_loading);
            }

            public void accept(RelationLastLiveEntity relationLastLiveEntity) {
                if (relationLastLiveEntity != null) {
                    if (!TextUtils.isEmpty(relationLastLiveEntity.relationStartLiveId)) {
                        ChargeTypeDialog.this.relationLastLiveEntity = relationLastLiveEntity;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(relationLastLiveEntity.getCreateTime());
                        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                        stringBuilder.append(relationLastLiveEntity.relationStartLiveTopic);
                        ChargeTypeDialog.this.tvQueryTips.setText(ChargeTypeDialog.this.mContext.getString(R.string.fq_pay_relation_live_times, new Object[]{stringBuilder.toString()}));
                        return;
                    }
                }
                ChargeTypeDialog.this.setDefaultRelation();
            }

            public void onError(Throwable th) {
                super.onError(th);
                ChargeTypeDialog.this.setDefaultRelation();
            }
        });
    }

    private void setDefaultRelation() {
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.fq_relation_type_menu);
        this.isRelation = "0";
        this.relationLivePop.setSpinnerItemSelected(0);
        this.tvRelationLive.setText(stringArray[0]);
        this.tvQueryTips.setText(R.string.fq_pay_relation_live_times_empty);
        this.tvQueryTips.postDelayed(new Runnable() {
            public void run() {
                ChargeTypeDialog.this.tvQueryTips.setVisibility(4);
            }
        }, 1000);
    }

    private void resetData() {
        String str = "0";
        this.chargeType = str;
        this.tvChargeType.setText(this.chargeTypePop.getDefaultItemMenu());
        this.chargeTypePop.setSpinnerItemSelected(0);
        this.isAllowTicket = str;
        this.tvUseProps.setText(this.usePropsPop.getDefaultItemMenu());
        this.usePropsPop.setSpinnerItemSelected(0);
        this.isRelation = str;
        this.tvRelationLive.setText(this.relationLivePop.getDefaultItemMenu());
        this.relationLivePop.setSpinnerItemSelected(0);
        CharSequence charSequence = "";
        this.tvQueryTips.setText(charSequence);
        this.tvQueryTips.setVisibility(4);
        this.ticketPrice = charSequence;
        this.etTicketsPrice.setText(charSequence);
        initContentView(false);
        this.relationLastLiveEntity = null;
    }
}
