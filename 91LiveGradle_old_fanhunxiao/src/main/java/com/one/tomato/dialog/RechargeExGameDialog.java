package com.one.tomato.dialog;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.one.tomato.entity.RechargeAccount;
import com.one.tomato.entity.RechargeExGame;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.p083ui.recharge.RechargeActivity;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DisplayMetricsUtils;
import com.one.tomato.utils.FormatUtil;
import com.one.tomato.utils.RxUtils;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RechargeExGameDialog.kt */
public final class RechargeExGameDialog extends CustomAlertDialog {
    private int mExType = 2;
    private RechargeAccount mRechargeAccount;
    private RechargeExGame mRechargeExGame;
    private RechargeExGameListener rechargeExGameListener;

    /* compiled from: RechargeExGameDialog.kt */
    public interface RechargeExGameListener {
        void rechargeExGameFail();

        void rechargeExGameStart();

        void rechargeExGameSuccess(RechargeExGame rechargeExGame, int i, String str);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RechargeExGameDialog(final Context context, int i, final RechargeAccount rechargeAccount, RechargeExGame rechargeExGame, int i2, RechargeExGameListener rechargeExGameListener2) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(rechargeExGameListener2, "rechargeExGameListener");
        this.mRechargeAccount = rechargeAccount;
        this.mRechargeExGame = rechargeExGame;
        this.mExType = i2;
        this.rechargeExGameListener = rechargeExGameListener2;
        setWidth(17, (int) (((double) DisplayMetricsUtils.getWidth()) * 0.8d), 1.0f);
        Double d = null;
        View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_recharge_ex_game, (ViewGroup) null);
        setContentView(inflate);
        setMiddleNeedPadding(false);
        setCancelButtonBackgroundRes(R.drawable.common_shape_solid_corner5_disable);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_title);
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate.findViewById(R.id.cl_switch);
        TextView textView2 = (TextView) inflate.findViewById(R.id.tv_balance);
        TextView textView3 = (TextView) inflate.findViewById(R.id.tv_recharge);
        final EditText editText = (EditText) inflate.findViewById(R.id.et_input_balance);
        TextView textView4 = (TextView) inflate.findViewById(R.id.tv_ex_all);
        if (i == 1) {
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout, "cl_switch");
            constraintLayout.setVisibility(8);
        } else if (i == 2) {
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout, "cl_switch");
            constraintLayout.setVisibility(0);
        }
        int i3 = this.mExType;
        if (i3 == 1) {
            Object[] objArr = new Object[1];
            RechargeExGame rechargeExGame2 = this.mRechargeExGame;
            objArr[0] = rechargeExGame2 != null ? rechargeExGame2.name : null;
            textView.setText(AppUtil.getString(R.string.recharge_ex_out_title, objArr));
            Object[] objArr2 = new Object[1];
            RechargeExGame rechargeExGame3 = this.mRechargeExGame;
            objArr2[0] = FormatUtil.formatTwo(rechargeExGame3 != null ? Double.valueOf(rechargeExGame3.balance / ((double) 100)) : d);
            textView2.setText(AppUtil.getString(R.string.recharge_ex_game_balance, objArr2));
        } else if (i3 == 2) {
            Object[] objArr3 = new Object[1];
            RechargeExGame rechargeExGame4 = this.mRechargeExGame;
            objArr3[0] = rechargeExGame4 != null ? rechargeExGame4.name : null;
            textView.setText(AppUtil.getString(R.string.recharge_ex_in_title, objArr3));
            Object[] objArr4 = new Object[1];
            RechargeAccount rechargeAccount2 = this.mRechargeAccount;
            objArr4[0] = FormatUtil.formatTwo(rechargeAccount2 != null ? Double.valueOf(rechargeAccount2.balance / ((double) 10)) : d);
            textView2.setText(AppUtil.getString(R.string.recharge_ex_purse_balance, objArr4));
        }
        textView3.setOnClickListener(new View.OnClickListener(this) {
            /* class com.one.tomato.dialog.RechargeExGameDialog.View$OnClickListenerC23791 */
            final /* synthetic */ RechargeExGameDialog this$0;

            {
                this.this$0 = r1;
            }

            public final void onClick(View view) {
                this.this$0.dismiss();
                RechargeActivity.Companion.startActivity(context);
            }
        });
        textView4.setOnClickListener(new View.OnClickListener(this) {
            /* class com.one.tomato.dialog.RechargeExGameDialog.View$OnClickListenerC23802 */
            final /* synthetic */ RechargeExGameDialog this$0;

            {
                this.this$0 = r1;
            }

            public final void onClick(View view) {
                int i = this.this$0.mExType;
                Double d = null;
                if (i == 1) {
                    EditText editText = editText;
                    RechargeExGame rechargeExGame = this.this$0.mRechargeExGame;
                    if (rechargeExGame != null) {
                        d = Double.valueOf(rechargeExGame.balance / ((double) 100));
                    }
                    editText.setText(FormatUtil.formatTwo(d));
                } else if (i == 2 && rechargeAccount != null) {
                    EditText editText2 = editText;
                    RechargeAccount rechargeAccount = this.this$0.mRechargeAccount;
                    if (rechargeAccount != null) {
                        d = Double.valueOf(rechargeAccount.balance / ((double) 10));
                    }
                    editText2.setText(FormatUtil.formatTwo(d));
                }
            }
        });
        setCancelButtonListener();
        setConfirmButtonListener(new View.OnClickListener(this) {
            /* class com.one.tomato.dialog.RechargeExGameDialog.View$OnClickListenerC23813 */
            final /* synthetic */ RechargeExGameDialog this$0;

            {
                this.this$0 = r1;
            }

            public void onClick(View view) {
                RechargeExGameDialog rechargeExGameDialog = this.this$0;
                EditText editText = editText;
                Intrinsics.checkExpressionValueIsNotNull(editText, "et_input_balance");
                rechargeExGameDialog.exChange(editText.getText().toString());
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private final void exChange(String str) {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            double parseDouble = Double.parseDouble(str);
            int i = this.mExType;
            if (i == 1) {
                RechargeExGame rechargeExGame = this.mRechargeExGame;
                if (rechargeExGame == null) {
                    return;
                }
                if (rechargeExGame == null || rechargeExGame.balance != 0.0d) {
                    str2 = "/app/liveGame/reduceMoney";
                } else {
                    return;
                }
            } else if (i != 2) {
                str2 = "";
            } else {
                RechargeAccount rechargeAccount = this.mRechargeAccount;
                if (rechargeAccount == null) {
                    return;
                }
                if (rechargeAccount == null || rechargeAccount.balance != 0.0d) {
                    str2 = "/app/liveGame/addMoney";
                } else {
                    return;
                }
            }
            this.rechargeExGameListener.rechargeExGameStart();
            ApiImplService apiImplService = ApiImplService.Companion.getApiImplService();
            StringBuilder sb = new StringBuilder();
            DomainServer instance = DomainServer.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
            sb.append(instance.getServerUrl());
            sb.append(str2);
            String sb2 = sb.toString();
            String formatZero = FormatUtil.formatZero(Double.valueOf(parseDouble * ((double) 100)));
            Intrinsics.checkExpressionValueIsNotNull(formatZero, "FormatUtil.formatZero(inputDouble * 100)");
            RechargeExGame rechargeExGame2 = this.mRechargeExGame;
            if (rechargeExGame2 != null) {
                String str3 = rechargeExGame2.brandId;
                Intrinsics.checkExpressionValueIsNotNull(str3, "mRechargeExGame!!.brandId");
                apiImplService.requestEx(sb2, formatZero, str3).compose(RxUtils.schedulersTransformer()).subscribe(new RechargeExGameDialog$exChange$1(this, str));
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
