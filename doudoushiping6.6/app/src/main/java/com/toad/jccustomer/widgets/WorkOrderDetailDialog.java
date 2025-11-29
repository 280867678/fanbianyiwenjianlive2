package com.toad.jccustomer.widgets;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RatingBar;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.google.gson.Gson;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerInterface;
import com.toad.jccustomer.bean.EvaluationBean;
import com.toad.jccustomer.bean.OrderWorkBean;
import com.toad.jccustomer.presenter.MessagePresenterImpl;
import com.toad.jccustomer.util.JCCustomerUiUtils;
import com.toad.jccustomer.view.MessageActivity;
import com.toad.jccustomer.widgets.WorkOrderDetailDialog;
import com.toad.jccustomer.widgets.androidtagview.TagContainerLayout;
import com.toad.jccustomer.widgets.androidtagview.TagView;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p477jc.customer.p480b.C18819b;
import p477jc.customer.p481c.AbstractC18838i;

/* loaded from: classes5.dex */
public class WorkOrderDetailDialog extends Dialog {
    public Activity activity;
    public OrderWorkBean orderWorkBean;
    public RatingBar ratingBar;
    public TagContainerLayout tagcontainerLayout;
    public TextView tv_ratingBar;
    public TextView tv_submit;

    public WorkOrderDetailDialog(@AbstractC0208af Activity activity, OrderWorkBean orderWorkBean) {
        super(activity, C14030R.style.jccustomer_dialog);
        this.activity = activity;
        this.orderWorkBean = orderWorkBean;
    }

    public WorkOrderDetailDialog(@AbstractC0208af Context context, int i) {
        super(context, i);
    }

    public WorkOrderDetailDialog(@AbstractC0208af Context context, boolean z, @AbstractC0209ag DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
    }

    public void hideDialog() {
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C14030R.C14034layout.jccustomer_layout_orderdetaildialog);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        float f = displayMetrics.density;
        int i3 = displayMetrics.densityDpi;
        int i4 = (int) (i / f);
        JCCustomerUiUtils.ScreenProperty screenProperty = new JCCustomerUiUtils.ScreenProperty();
        screenProperty.screenWidth = i4;
        screenProperty.screenHeight = (int) (i2 / f);
        screenProperty.density = f;
        screenProperty.densityDpi = i3;
        attributes.width = (int) ((i4 * f) - (f * 50.0f));
        window.setAttributes(attributes);
        this.tagcontainerLayout = (TagContainerLayout) findViewById(C14030R.C14033id.tagcontainerLayout);
        this.ratingBar = (RatingBar) findViewById(C14030R.C14033id.ratingBar);
        this.tv_ratingBar = (TextView) findViewById(C14030R.C14033id.tv_ratingBar);
        this.tv_submit = (TextView) findViewById(C14030R.C14033id.tv_submit);
        if (this.orderWorkBean.getStar() > 0.0f) {
            this.ratingBar.setIsIndicator(true);
            this.ratingBar.setRating(this.orderWorkBean.getStar());
            TextView textView = this.tv_ratingBar;
            textView.setText("" + this.orderWorkBean.getStar());
            this.tagcontainerLayout.setIsTagViewSelectable(true);
            JSONObject parJson = JCCoreHttpInterface.parJson(this.orderWorkBean.getEvaluation());
            if (parJson == null || parJson.isNull("titleArray") || parJson.isNull("selectedArray")) {
                this.tagcontainerLayout.setVisibility(8);
            } else {
                try {
                    String string = parJson.getString("titleArray");
                    String string2 = parJson.getString("selectedArray");
                    if (JCCoreHttpInterface.isNull(string)) {
                        this.tagcontainerLayout.setVisibility(8);
                    } else {
                        List<String> asList = Arrays.asList(string.split("，"));
                        this.tagcontainerLayout.setTagsEvaluation(asList);
                        for (int i5 = 0; i5 < asList.size(); i5++) {
                            if (string2.contains(asList.get(i5))) {
                                this.tagcontainerLayout.selectTagView(i5);
                            }
                        }
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                this.tagcontainerLayout.setVisibility(0);
            }
            this.tagcontainerLayout.setIsTagViewSelectable(false);
            this.tv_submit.setEnabled(false);
            this.tv_submit.setText("已提交");
            return;
        }
        this.tagcontainerLayout.setTagsEvaluation(JCCustomerInterface.getInstance().getEvaluationConfigList());
        this.ratingBar.setRating(0.0f);
        this.ratingBar.setIsIndicator(false);
        this.tagcontainerLayout.setIsTagViewSelectable(true);
        this.tv_submit.setEnabled(false);
        this.tv_submit.setText("提交");
        this.tagcontainerLayout.setOnTagClickListener(new TagView.OnTagClickListener() { // from class: com.toad.jccustomer.widgets.WorkOrderDetailDialog.1
            @Override // com.toad.jccustomer.widgets.androidtagview.TagView.OnTagClickListener
            public void onSelectedTagDrag(int i6, String str) {
            }

            @Override // com.toad.jccustomer.widgets.androidtagview.TagView.OnTagClickListener
            public void onTagClick(int i6, String str) {
                if (WorkOrderDetailDialog.this.tagcontainerLayout.getTagView(i6).getIsViewSelected()) {
                    WorkOrderDetailDialog.this.tagcontainerLayout.deselectTagView(i6);
                    return;
                }
                WorkOrderDetailDialog.this.tagcontainerLayout.selectTagView(i6);
                if (i6 == 0) {
                    WorkOrderDetailDialog.this.tagcontainerLayout.deselectTagView(3);
                }
                if (i6 == 1) {
                    WorkOrderDetailDialog.this.tagcontainerLayout.deselectTagView(4);
                }
                if (i6 == 2) {
                    WorkOrderDetailDialog.this.tagcontainerLayout.deselectTagView(5);
                }
                if (i6 == 3) {
                    WorkOrderDetailDialog.this.tagcontainerLayout.deselectTagView(0);
                }
                if (i6 == 4) {
                    WorkOrderDetailDialog.this.tagcontainerLayout.deselectTagView(1);
                }
                if (i6 == 5) {
                    WorkOrderDetailDialog.this.tagcontainerLayout.deselectTagView(2);
                }
            }

            @Override // com.toad.jccustomer.widgets.androidtagview.TagView.OnTagClickListener
            public void onTagCrossClick(int i6) {
            }

            @Override // com.toad.jccustomer.widgets.androidtagview.TagView.OnTagClickListener
            public void onTagLongClick(int i6, String str) {
            }
        });
        this.ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() { // from class: com.toad.jccustomer.widgets.WorkOrderDetailDialog.2
            @Override // android.widget.RatingBar.OnRatingBarChangeListener
            public void onRatingChanged(RatingBar ratingBar, float f2, boolean z) {
                boolean z2;
                TextView textView2;
                TextView textView3 = WorkOrderDetailDialog.this.tv_ratingBar;
                textView3.setText("" + f2);
                if (f2 > 0.0f) {
                    textView2 = WorkOrderDetailDialog.this.tv_submit;
                    z2 = true;
                } else {
                    textView2 = WorkOrderDetailDialog.this.tv_submit;
                    z2 = false;
                }
                textView2.setEnabled(z2);
            }
        });
        this.tv_submit.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.widgets.WorkOrderDetailDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC18838i iVar;
                float rating = WorkOrderDetailDialog.this.ratingBar.getRating();
                List<String> selectedTagViewText = WorkOrderDetailDialog.this.tagcontainerLayout.getSelectedTagViewText();
                if (rating <= 0.0f) {
                    JCCoreApplication.showJcToast("请对客服评分!");
                    return;
                }
                MessageActivity messageActivity = MessageActivity.f48816C;
                if (!(messageActivity == null || messageActivity.isDestroyed() || MessageActivity.f48816C.isFinishing() || (iVar = MessageActivity.f48816C.f48836s) == null)) {
                    List<String> tags = WorkOrderDetailDialog.this.tagcontainerLayout.getTags();
                    final MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) iVar;
                    if (messagePresenterImpl.f48671g != null) {
                        String str = "";
                        String str2 = str;
                        for (int i6 = 0; i6 < selectedTagViewText.size(); i6++) {
                            if (i6 > 0) {
                                str2 = str2 + "，";
                            }
                            str2 = str2 + selectedTagViewText.get(i6);
                        }
                        for (int i7 = 0; i7 < tags.size(); i7++) {
                            if (i7 > 0) {
                                str = str + "，";
                            }
                            str = str + tags.get(i7);
                        }
                        EvaluationBean evaluationBean = new EvaluationBean();
                        evaluationBean.setTitleArray(str);
                        evaluationBean.setSelectedArray(str2);
                        ((C18819b) messagePresenterImpl.f48669e).m14678a(messagePresenterImpl.f48671g.getId(), rating, new Gson().toJson(evaluationBean), new RequestCallback() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.28
                            @Override // co.tinode.tinodesdk.http.RequestCallback
                            public void onFailure(int i8, String str3, ResponseBean responseBean) {
                                JCCoreApplication.showJcToast(str3);
                            }

                            @Override // co.tinode.tinodesdk.http.RequestCallback
                            public void onSuccess(ResponseBean responseBean) {
                                JCCoreApplication.showJcToast("评价成功");
                                final MessageActivity messageActivity2 = (MessageActivity) messagePresenterImpl.f48668d;
                                if (messageActivity2 != null) {
                                    messageActivity2.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.48
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            WorkOrderDetailDialog workOrderDetailDialog = messageActivity2.f48838u;
                                            if (workOrderDetailDialog != null) {
                                                workOrderDetailDialog.hideDialog();
                                            }
                                        }
                                    });
                                    return;
                                }
                                throw null;
                            }
                        });
                    }
                    WorkOrderDetailDialog.this.tv_submit.setEnabled(false);
                    WorkOrderDetailDialog.this.tv_submit.setText("已提交");
                    WorkOrderDetailDialog.this.ratingBar.setIsIndicator(true);
                    WorkOrderDetailDialog.this.tagcontainerLayout.setIsTagViewSelectable(false);
                }
            }
        });
    }

    public void showDialog() {
        show();
    }
}
