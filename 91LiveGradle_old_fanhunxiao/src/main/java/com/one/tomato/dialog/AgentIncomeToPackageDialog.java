package com.one.tomato.dialog;

import android.content.Context;
import android.support.p002v4.content.ContextCompat;
import android.text.Editable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.one.tomato.entity.AgentPerformanceBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.ToastUtil;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AgentIncomeToPackageDialog.kt */
public final class AgentIncomeToPackageDialog extends CustomAlertDialog {
    public AgentIncomeToPackageDialog(Context context, final AgentPerformanceBean agentPerformanceBean) {
        super(context);
        TextView textView;
        TextView textView2;
        TextView textView3;
        View inflate = LayoutInflater.from(context).inflate(R.layout.agent_income_to_pacge_dialog, (ViewGroup) null);
        setContentView(inflate);
        bottomButtonVisiblity(3);
        setBottomHorizontalLineVisible(false);
        setBottomVerticalLineVisible(false);
        setCanceledOnTouchOutside(true);
        final EditText editText = inflate != null ? (EditText) inflate.findViewById(R.id.et_input_balance) : null;
        TextView textView4 = inflate != null ? (TextView) inflate.findViewById(R.id.agent_to_package_tip) : null;
        if (!(inflate == null || (textView3 = (TextView) inflate.findViewById(R.id.agent_cancel)) == null)) {
            textView3.setOnClickListener(new View.OnClickListener(this) {
                /* class com.one.tomato.dialog.AgentIncomeToPackageDialog.View$OnClickListenerC23551 */
                final /* synthetic */ AgentIncomeToPackageDialog this$0;

                {
                    this.this$0 = r1;
                }

                public final void onClick(View view) {
                    this.this$0.dismiss();
                }
            });
        }
        if (!(inflate == null || (textView2 = (TextView) inflate.findViewById(R.id.agent_confirm)) == null)) {
            textView2.setOnClickListener(new View.OnClickListener(this) {
                /* class com.one.tomato.dialog.AgentIncomeToPackageDialog.View$OnClickListenerC23562 */
                final /* synthetic */ AgentIncomeToPackageDialog this$0;

                {
                    this.this$0 = r1;
                }

                public final void onClick(View view) {
                    Editable text;
                    String obj;
                    EditText editText = editText;
                    double parseDouble = (editText == null || (text = editText.getText()) == null || (obj = text.toString()) == null) ? 0.0d : Double.parseDouble(obj);
                    if (parseDouble == 0.0d) {
                        ToastUtil.showCenterToast("请输入金额");
                    } else {
                        ApiImplService.Companion.getApiImplService().requestExAgentToWallet(DBUtil.getMemberId(), (int) (parseDouble * ((double) 100))).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<Object>(this) {
                            /* class com.one.tomato.dialog.AgentIncomeToPackageDialog.View$OnClickListenerC23562.C23571 */
                            final /* synthetic */ View$OnClickListenerC23562 this$0;

                            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
                            public void onResultError(ResponseThrowable responseThrowable) {
                                Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
                            }

                            /* JADX WARN: Incorrect args count in method signature: ()V */
                            {
                                this.this$0 = r1;
                            }

                            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
                            public void onResult(Object obj) {
                                this.this$0.this$0.dismiss();
                                ToastUtil.showCenterToast("转入成功，请刷新当前页面！");
                            }
                        });
                    }
                }
            });
        }
        if (!(inflate == null || (textView = (TextView) inflate.findViewById(R.id.tv_ex_all)) == null)) {
            textView.setOnClickListener(new View.OnClickListener() {
                /* class com.one.tomato.dialog.AgentIncomeToPackageDialog.View$OnClickListenerC23583 */

                public final void onClick(View view) {
                    EditText editText = editText;
                    if (editText != null) {
                        AgentPerformanceBean agentPerformanceBean = agentPerformanceBean;
                        editText.setText(String.valueOf(agentPerformanceBean != null ? Double.valueOf(agentPerformanceBean.getTotalEarn()) : null));
                    }
                }
            });
        }
        SpannableString spannableString = new SpannableString(AppUtil.getString(R.string.agent_to_packge_tip));
        if (context != null) {
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, R.color.color_FC4C7B)), 8, 12, 18);
            if (textView4 != null) {
                textView4.setText(spannableString);
            }
            show();
            return;
        }
        Intrinsics.throwNpe();
        throw null;
    }
}
