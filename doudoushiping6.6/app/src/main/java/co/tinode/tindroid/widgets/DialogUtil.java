package co.tinode.tindroid.widgets;

import android.annotation.SuppressLint;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.graphics.Color;
import android.net.Uri;
import android.support.p019v4.app.DialogFragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p022v7.app.AlertDialog;
import android.text.SpannableString;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.JCUITemplateUtil;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.FreeNumberPicker;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.basic.MyGridView;
import co.tinode.tinodesdk.model.JCMallData;
import co.tinode.tinodesdk.model.JCMyOrderData;
import co.tinode.tinodesdk.model.JCPayTypeData;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.one.cucumber.p290i.C9025c;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p477jc.mall.p483a.C18970d;

/* loaded from: classes2.dex */
public class DialogUtil {
    public static AlertDialog alertDialog;
    public static DialogFragment dialogFragment;

    /* loaded from: classes2.dex */
    public interface PaywayListListener {
        void onSelectListener(String str);
    }

    public static boolean checkAliPayInstalled(Context context) {
        return new Intent("android.intent.action.VIEW", Uri.parse("alipays://platformapi/startApp")).resolveActivity(context.getPackageManager()) != null;
    }

    public static boolean checkWechatInstalled(Context context) {
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
        if (installedPackages != null) {
            for (int i = 0; i < installedPackages.size(); i++) {
                if (installedPackages.get(i).packageName.equals("com.tencent.mm")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void configDialog(Context context, AlertDialog alertDialog2) {
        DisplayMetrics screenRelatedInformation;
        Window window;
        if (alertDialog2 != null && context != null && (screenRelatedInformation = JCUtil.getScreenRelatedInformation(context)) != null && (window = alertDialog2.getWindow()) != null) {
            window.setBackgroundDrawableResource(C1528R.C1530drawable.ui_shape_dialog_bg);
            window.setLayout((int) (screenRelatedInformation.widthPixels - JCUtil.dp2px(context, 78.0f)), -2);
        }
    }

    public static void displayAlipayAccountDialog(FragmentManager fragmentManager, StoredMessage storedMessage) {
        DialogFragment dialogFragment2 = dialogFragment;
        if (dialogFragment2 != null) {
            try {
                dialogFragment2.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
            dialogFragment = null;
        }
        DialogAlipayAccount dialogAlipayAccount = new DialogAlipayAccount();
        dialogAlipayAccount.setSm(storedMessage);
        dialogAlipayAccount.show(fragmentManager, "" + fragmentManager.toString());
        dialogFragment = dialogAlipayAccount;
    }

    public static void displayAlipayewmDialog(FragmentManager fragmentManager, StoredMessage storedMessage) {
        DialogFragment dialogFragment2 = dialogFragment;
        if (dialogFragment2 != null) {
            try {
                dialogFragment2.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
            dialogFragment = null;
        }
        DialogAlipayewm dialogAlipayewm = new DialogAlipayewm();
        dialogAlipayewm.setSm(storedMessage);
        dialogAlipayewm.show(fragmentManager, "" + fragmentManager.toString());
        dialogFragment = dialogAlipayewm;
    }

    public static void displayBankcardDialog(FragmentManager fragmentManager, StoredMessage storedMessage) {
        DialogFragment dialogFragment2 = dialogFragment;
        if (dialogFragment2 != null) {
            try {
                dialogFragment2.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
            dialogFragment = null;
        }
        DialogBankcard dialogBankcard = new DialogBankcard();
        dialogBankcard.setSm(storedMessage);
        dialogBankcard.show(fragmentManager, "" + fragmentManager.toString());
        dialogFragment = dialogBankcard;
    }

    public static void displayCreditcardDialog(FragmentManager fragmentManager, StoredMessage storedMessage) {
        DialogFragment dialogFragment2 = dialogFragment;
        if (dialogFragment2 != null) {
            try {
                dialogFragment2.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
            dialogFragment = null;
        }
        DialogCreditCard dialogCreditCard = new DialogCreditCard();
        dialogCreditCard.setSm(storedMessage);
        dialogCreditCard.show(fragmentManager, "" + fragmentManager.toString());
        dialogFragment = dialogCreditCard;
    }

    public static void displayHuabeiDialog(FragmentManager fragmentManager, StoredMessage storedMessage) {
        DialogFragment dialogFragment2 = dialogFragment;
        if (dialogFragment2 != null) {
            try {
                dialogFragment2.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
            dialogFragment = null;
        }
        DialogHuabei dialogHuabei = new DialogHuabei();
        dialogHuabei.setSm(storedMessage);
        dialogHuabei.show(fragmentManager, "" + fragmentManager.toString());
        dialogFragment = dialogHuabei;
    }

    public static void displayPayTypeList(Context context, JSONArray jSONArray, long j, boolean z, final PaywayListListener paywayListListener) {
        String str;
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        if (JCCoreInterface.getMoneyView() != 2) {
            String str2 = "支付金额  " + JCCoreInterface.integer2Money(j);
            SpannableString spannableString = new SpannableString(str2);
            JCUIInterface.getInstance().richTextSub(spannableString, str2, "支付金额", Color.parseColor("#232323"));
            JCUIInterface.getInstance().richTextSub(spannableString, str2, "" + JCCoreInterface.integer2Money(j), Color.parseColor("#FF5224"));
            builder.setTitle(spannableString);
        }
        builder.setView(C1528R.C1532layout.ui_layout_grid_paytype);
        builder.setPositiveButton("关闭", (DialogInterface.OnClickListener) null);
        AlertDialog show = builder.show();
        alertDialog = show;
        TextView textView = (TextView) show.findViewById(C1528R.C1531id.tv_title);
        String paymentWelcome = JCCoreInterface.getInstance().getJcCoreUserData().getPaymentWelcome();
        if (JCCoreHttpInterface.isNull(paymentWelcome)) {
            str = "欢迎使用官方代理充值～\n请选择您的充值方式：";
        } else {
            str = paymentWelcome + "\n请选择您的充值方式：";
        }
        textView.setText(str);
        MyGridView myGridView = (MyGridView) alertDialog.findViewById(C1528R.C1531id.gridview_list);
        myGridView.setAdapter((ListAdapter) new C18970d(jSONArray, context, z, 2));
        myGridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: co.tinode.tindroid.widgets.DialogUtil.12
            /* JADX WARN: Type inference failed for: r1v2, types: [android.widget.Adapter] */
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j2) {
                try {
                    if (!JCCoreApplication.isFastClick()) {
                        Object item = adapterView.getAdapter().getItem(i);
                        if (item instanceof JSONObject) {
                            JSONObject jSONObject = (JSONObject) item;
                            JCPayTypeData payTypeByPayWayName = JCUIInterface.getPayTypeByPayWayName(jSONObject.isNull("benefitWayName") ? "" : jSONObject.getString("benefitWayName"));
                            if (PaywayListListener.this != null) {
                                PaywayListListener.this.onSelectListener(payTypeByPayWayName.getName());
                            }
                            if (DialogUtil.alertDialog != null) {
                                DialogUtil.alertDialog.dismiss();
                                AlertDialog unused = DialogUtil.alertDialog = null;
                            }
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        });
        configDialog(context, alertDialog);
    }

    public static void displayPayTypeListFast(Context context, JSONArray jSONArray, long j, boolean z, final PaywayListListener paywayListListener) {
        String str;
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setView(C1528R.C1532layout.ui_layout_grid_paytype);
        builder.setPositiveButton("关闭", (DialogInterface.OnClickListener) null);
        AlertDialog show = builder.show();
        alertDialog = show;
        TextView textView = (TextView) show.findViewById(C1528R.C1531id.tv_title);
        String paymentWelcome = JCCoreInterface.getInstance().getJcCoreUserData().getPaymentWelcome();
        if (JCCoreHttpInterface.isNull(paymentWelcome)) {
            str = "欢迎使用官方代理充值～\n请选择您的充值方式：";
        } else {
            str = paymentWelcome + "\n请选择您的充值方式：";
        }
        textView.setText(str);
        MyGridView myGridView = (MyGridView) alertDialog.findViewById(C1528R.C1531id.gridview_list);
        myGridView.setAdapter((ListAdapter) new C18970d(jSONArray, context, z, 2));
        myGridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: co.tinode.tindroid.widgets.DialogUtil.11
            /* JADX WARN: Type inference failed for: r1v2, types: [android.widget.Adapter] */
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j2) {
                try {
                    if (!JCCoreApplication.isFastClick()) {
                        Object item = adapterView.getAdapter().getItem(i);
                        if (item instanceof JSONObject) {
                            JSONObject jSONObject = (JSONObject) item;
                            JCPayTypeData payTypeByPayWayName = JCUIInterface.getPayTypeByPayWayName(jSONObject.isNull("benefitWayName") ? "" : jSONObject.getString("benefitWayName"));
                            if (PaywayListListener.this != null) {
                                PaywayListListener.this.onSelectListener(payTypeByPayWayName.getName());
                            }
                            if (DialogUtil.alertDialog != null) {
                                DialogUtil.alertDialog.dismiss();
                                AlertDialog unused = DialogUtil.alertDialog = null;
                            }
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        });
        configDialog(context, alertDialog);
    }

    public static void displayQuickCloundDialog(FragmentManager fragmentManager, StoredMessage storedMessage) {
        DialogFragment dialogFragment2 = dialogFragment;
        if (dialogFragment2 != null) {
            try {
                dialogFragment2.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
            dialogFragment = null;
        }
        DialogQuickClound dialogQuickClound = new DialogQuickClound();
        dialogQuickClound.setSm(storedMessage);
        dialogQuickClound.show(fragmentManager, "" + fragmentManager.toString());
        dialogFragment = dialogQuickClound;
    }

    public static void displayWechatewmDialog(FragmentManager fragmentManager, StoredMessage storedMessage) {
        DialogFragment dialogFragment2 = dialogFragment;
        if (dialogFragment2 != null) {
            try {
                dialogFragment2.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
            dialogFragment = null;
        }
        DialogWechatewm dialogWechatewm = new DialogWechatewm();
        dialogWechatewm.setSm(storedMessage);
        dialogWechatewm.show(fragmentManager, "" + fragmentManager.toString());
        dialogFragment = dialogWechatewm;
    }

    public static SpannableString getGrayText(String str) {
        SpannableString spannableString = new SpannableString(str);
        JCUIInterface.getInstance().richTextSub(spannableString, str, str, Color.parseColor("#999999"));
        return spannableString;
    }

    public static SpannableString getTitle(String str) {
        SpannableString spannableString = new SpannableString(str);
        JCUIInterface.getInstance().richTextSub(spannableString, str, str, Color.parseColor("#232323"));
        return spannableString;
    }

    public static void openAlipay(Context context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("alipayqr://platformapi/startapp?saId=10000007"));
        intent.setFlags(268468224);
        context.startActivity(intent);
    }

    @SuppressLint({"WrongConstant"})
    public static void openWechat(Context context) {
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.tencent.mm", "com.tencent.mm.ui.LauncherUI"));
            intent.putExtra("LauncherUI.From.Scaner.Shortcut", true);
            intent.setFlags(335544320);
            intent.setAction("android.intent.action.VIEW");
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showBankCarddialog(Context context, StoredMessage storedMessage) {
        SpannableString spannableString;
        final ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        JCPayTypeData payTypeByPayWayName = JCUIInterface.getPayTypeByPayWayName(storedMessage.getJsonString("payWay"));
        String str = payTypeByPayWayName.getName() + "支付";
        if (JCCoreInterface.getMoneyView() != 2) {
            String integer2Money = JCCoreInterface.integer2Money(storedMessage.getJsonLong("money"));
            String str2 = str + ConstantUtils.PLACEHOLDER_STR_TWO + integer2Money;
            spannableString = new SpannableString(str2);
            JCUIInterface.getInstance().richTextSub(spannableString, str2, "" + integer2Money, Color.parseColor("#FF5224"));
        } else {
            spannableString = new SpannableString(str);
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(spannableString);
        builder.setView(C1528R.C1532layout.ui_layout_bankcarddialog);
        builder.setPositiveButton("关闭", (DialogInterface.OnClickListener) null);
        try {
            alertDialog = builder.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
        ((TextView) alertDialog.findViewById(C1528R.C1531id.tv_name)).setText("" + storedMessage.getJsonString("bank"));
        ((TextView) alertDialog.findViewById(C1528R.C1531id.tv_subname)).setText("" + storedMessage.getJsonString("subBank"));
        final TextView textView = (TextView) alertDialog.findViewById(C1528R.C1531id.tv_personname);
        textView.setText("" + storedMessage.getJsonString("name"));
        ((TextView) alertDialog.findViewById(C1528R.C1531id.tv_copy_personname)).setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogUtil.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ClipboardManager clipboardManager2 = clipboardManager;
                clipboardManager2.setText("" + textView.getText().toString());
                JCCoreApplication.showJcToast("复制成功");
            }
        });
        final TextView textView2 = (TextView) alertDialog.findViewById(C1528R.C1531id.tv_cardno);
        textView2.setText("" + storedMessage.getJsonString("num"));
        ((TextView) alertDialog.findViewById(C1528R.C1531id.tv_copy_cardno)).setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogUtil.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ClipboardManager clipboardManager2 = clipboardManager;
                clipboardManager2.setText("" + textView2.getText().toString());
                JCCoreApplication.showJcToast("复制成功");
            }
        });
    }

    public static void showBuyCountDialog(Context context, String str, final JCMallData jCMallData, final DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        jCMallData.setBuyNum(1L);
        jCMallData.setBuyTotalPrice(JCUIInterface.getInstance().getPriceByCount(1L, jCMallData.getList()));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getTitle(str));
        builder.setView(C1528R.C1532layout.ui_item_buycount);
        builder.setNegativeButton(getGrayText("取消"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton("确定", (DialogInterface.OnClickListener) null);
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            show.setCanceledOnTouchOutside(false);
            TextView textView = (TextView) alertDialog.findViewById(C1528R.C1531id.tv_title);
            final TextView textView2 = (TextView) alertDialog.findViewById(C1528R.C1531id.tv_price);
            final FreeNumberPicker freeNumberPicker = (FreeNumberPicker) alertDialog.findViewById(C1528R.C1531id.numperPicker);
            freeNumberPicker.setBtnTextColor(JCUITemplateUtil.getInstance().getThemeColor());
            freeNumberPicker.reset();
            freeNumberPicker.setOnNumberChangeListener(new FreeNumberPicker.OnNumberChangeListener() { // from class: co.tinode.tindroid.widgets.DialogUtil.1
                @Override // co.tinode.tinodesdk.basic.FreeNumberPicker.OnNumberChangeListener
                public void onNumberChanged(int i) {
                    long j = i;
                    JCMallData.this.setBuyNum(j);
                    JCMallData.this.setBuyTotalPrice(JCUIInterface.getInstance().getPriceByCount(j, JCMallData.this.getList()));
                    textView2.setText("" + JCCoreInterface.integer2Money(JCMallData.this.getBuyTotalPrice()));
                }

                @Override // co.tinode.tinodesdk.basic.FreeNumberPicker.OnNumberChangeListener
                public void onNumberClick() {
                }
            });
            textView.setText(JCCoreHttpInterface.isNull(jCMallData.getName()) ? "/" : jCMallData.getName());
            textView2.setText("" + JCCoreInterface.integer2Money(jCMallData.getBuyTotalPrice()));
            alertDialog.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogUtil.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (FreeNumberPicker.this.getNumber() == 0) {
                        JCCoreApplication.showJcToast("请输入购买数量！");
                        return;
                    }
                    DialogInterface.OnClickListener onClickListener2 = onClickListener;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(null, 0);
                    }
                    if (DialogUtil.alertDialog != null) {
                        DialogUtil.alertDialog.hide();
                        AlertDialog unused = DialogUtil.alertDialog = null;
                    }
                }
            });
            configDialog(context, alertDialog);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showBuyCountFiexdDialog(Context context, String str, final JCMallData jCMallData, final DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        jCMallData.setBuyNum(1L);
        jCMallData.setBuyTotalPrice(jCMallData.getMoney());
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getTitle(str));
        builder.setView(C1528R.C1532layout.ui_item_buycount);
        builder.setNegativeButton(getGrayText("取消"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton("确定", (DialogInterface.OnClickListener) null);
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            show.setCanceledOnTouchOutside(false);
            TextView textView = (TextView) alertDialog.findViewById(C1528R.C1531id.tv_title);
            final TextView textView2 = (TextView) alertDialog.findViewById(C1528R.C1531id.tv_price);
            final FreeNumberPicker freeNumberPicker = (FreeNumberPicker) alertDialog.findViewById(C1528R.C1531id.numperPicker);
            freeNumberPicker.setBtnTextColor(JCUITemplateUtil.getInstance().getThemeColor());
            freeNumberPicker.reset();
            freeNumberPicker.setOnNumberChangeListener(new FreeNumberPicker.OnNumberChangeListener() { // from class: co.tinode.tindroid.widgets.DialogUtil.3
                @Override // co.tinode.tinodesdk.basic.FreeNumberPicker.OnNumberChangeListener
                public void onNumberChanged(int i) {
                    Log.e("TAG", "" + i);
                    long j = (long) i;
                    JCMallData.this.setBuyNum(j);
                    JCMallData jCMallData2 = JCMallData.this;
                    jCMallData2.setBuyTotalPrice(j * jCMallData2.getMoney());
                    TextView textView3 = textView2;
                    textView3.setText("" + JCCoreInterface.integer2Money(JCMallData.this.getBuyTotalPrice()));
                }

                @Override // co.tinode.tinodesdk.basic.FreeNumberPicker.OnNumberChangeListener
                public void onNumberClick() {
                }
            });
            textView.setText(JCCoreHttpInterface.isNull(jCMallData.getName()) ? "/" : jCMallData.getName());
            textView2.setText("" + JCCoreInterface.integer2Money(jCMallData.getBuyTotalPrice()));
            alertDialog.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogUtil.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (FreeNumberPicker.this.getNumber() == 0) {
                        JCCoreApplication.showJcToast("请输入购买数量！");
                        return;
                    }
                    DialogInterface.OnClickListener onClickListener2 = onClickListener;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(null, 0);
                    }
                    if (DialogUtil.alertDialog != null) {
                        DialogUtil.alertDialog.hide();
                        AlertDialog unused = DialogUtil.alertDialog = null;
                    }
                }
            });
            configDialog(context, alertDialog);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showBuyDialog(Context context, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener) {
        String str4;
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (JCCoreInterface.getMoneyView() != 2) {
            str4 = str2 + ConstantUtils.PLACEHOLDER_STR_TWO + str3;
        } else {
            str4 = str2;
        }
        SpannableString spannableString = new SpannableString(str4);
        JCUIInterface.getInstance().richTextSub(spannableString, str4, str2, Color.parseColor("#727272"));
        JCUIInterface.getInstance().richTextSub(spannableString, str4, str3, JCUITemplateUtil.getInstance().getThemeColor());
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getTitle(str));
        builder.setMessage(spannableString);
        builder.setNegativeButton(getGrayText("取消"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton("确定", onClickListener);
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            configDialog(context, show);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showCancleOrderDialog(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        SpannableString spannableString = new SpannableString("确定取消这笔订单吗？");
        JCUIInterface.getInstance().richTextSub(spannableString, "确定取消这笔订单吗？", "确定取消这笔订单吗？", Color.parseColor("#727272"));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getTitle("取消订单"));
        builder.setMessage(spannableString);
        builder.setNegativeButton(getGrayText("取消"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton("确定", onClickListener);
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            configDialog(context, show);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showCancleWaitDialog(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        SpannableString spannableString = new SpannableString("离开此页将会自动取消排队");
        JCUIInterface.getInstance().richTextSub(spannableString, "离开此页将会自动取消排队", "离开此页将会自动取消排队", Color.parseColor("#727272"));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getTitle("确定离开吗？"));
        builder.setMessage(spannableString);
        builder.setNegativeButton(getGrayText("关闭"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton("确定", onClickListener);
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            configDialog(context, show);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showDeleteConversationDialog(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        SpannableString spannableString = new SpannableString("删除会话");
        JCUIInterface.getInstance().richTextSub(spannableString, "删除会话", "删除会话", Color.parseColor("#333333"));
        SpannableString spannableString2 = new SpannableString("将删除此会话及所有聊天记录");
        JCUIInterface.getInstance().richTextSub(spannableString2, "将删除此会话及所有聊天记录", "将删除此会话及所有聊天记录", Color.parseColor("#727272"));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(spannableString);
        builder.setMessage(spannableString2);
        builder.setNegativeButton(getGrayText("取消"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton("确定", onClickListener);
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            show.setCanceledOnTouchOutside(false);
            configDialog(context, alertDialog);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showDialog(Context context, String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        if (!JCCoreHttpInterface.isNull(str)) {
            builder.setTitle(getTitle(str));
        }
        if (!JCCoreHttpInterface.isNull(str2)) {
            SpannableString spannableString = new SpannableString(str2);
            JCUIInterface.getInstance().richTextSub(spannableString, str2, str2, Color.parseColor("#727272"));
            builder.setMessage(spannableString);
        }
        if (!JCCoreHttpInterface.isNull(str3)) {
            builder.setNegativeButton(getGrayText(str3), onClickListener);
        }
        if (!JCCoreHttpInterface.isNull(str4)) {
            builder.setPositiveButton(str4, onClickListener2);
        }
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            configDialog(context, show);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showFinishDialog(Context context, String str, String str2, DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        SpannableString spannableString = new SpannableString(str2);
        JCUIInterface.getInstance().richTextSub(spannableString, str2, str2, Color.parseColor("#727272"));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getTitle(str));
        builder.setMessage(spannableString);
        builder.setNegativeButton(getGrayText("取消"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton("确定", onClickListener);
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            configDialog(context, show);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showHasOrderDialog(Context context, String str, long j, DialogInterface.OnClickListener onClickListener) {
        SpannableString spannableString;
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (JCCoreInterface.getMoneyView() == 2 || j < 1) {
            spannableString = new SpannableString("");
        } else {
            String integer2Money = JCCoreInterface.integer2Money(j);
            String str2 = "" + ConstantUtils.PLACEHOLDER_STR_TWO + str + ConstantUtils.PLACEHOLDER_STR_TWO + integer2Money;
            SpannableString spannableString2 = new SpannableString(str2);
            JCUIInterface.getInstance().richTextSub(spannableString2, str2, str, Color.parseColor("#333333"));
            JCUIInterface.getInstance().richTextSub(spannableString2, str2, integer2Money, JCUITemplateUtil.getInstance().getThemeColor());
            spannableString = spannableString2;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getTitle("当前还有未完成订单"));
        builder.setMessage(spannableString);
        builder.setNegativeButton(getGrayText("取消"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton("确定", onClickListener);
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            configDialog(context, show);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showLimitDialog(Context context, String str) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getTitle("下单数量已达上限"));
        if (JCCoreHttpInterface.isNull(str)) {
            SpannableString spannableString = new SpannableString(str);
            JCUIInterface.getInstance().richTextSub(spannableString, str, str, Color.parseColor("#727272"));
            builder.setMessage(spannableString);
        }
        builder.setPositiveButton("确定", (DialogInterface.OnClickListener) null);
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            configDialog(context, show);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showMuchOrderDialog(Context context, String str, DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        SpannableString spannableString = new SpannableString(str);
        JCUIInterface.getInstance().richTextSub(spannableString, str, str, Color.parseColor("#727272"));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(spannableString);
        builder.setNegativeButton(getGrayText("取消"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton("继续", onClickListener);
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            configDialog(context, show);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showNoAgentDialog(Context context) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getTitle("抱歉，当前没有代理值班～"));
        builder.setPositiveButton("确定", (DialogInterface.OnClickListener) null);
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            configDialog(context, show);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showNotpassDialog(Context context) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getTitle("抱歉，审核不通过"));
        builder.setNegativeButton(getGrayText("关闭"), (DialogInterface.OnClickListener) null);
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            configDialog(context, show);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showOrderCloseDialog(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        SpannableString spannableString = new SpannableString("订单被代理关闭了");
        JCUIInterface.getInstance().richTextSub(spannableString, "订单被代理关闭了", "订单被代理关闭了", Color.parseColor("#727272"));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getTitle("订单已关闭"));
        builder.setMessage(spannableString);
        builder.setNegativeButton(getGrayText("关闭"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(C9025c.C9102z.C9119q.f30228h, onClickListener);
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            configDialog(context, show);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showOrderOKDialog(Context context, JCMyOrderData jCMyOrderData, DialogInterface.OnClickListener onClickListener, final View.OnClickListener onClickListener2, final View.OnClickListener onClickListener3) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getTitle("订单已完成"));
        builder.setView(C1528R.C1532layout.ui_layout_orderdetaildialog_fragment);
        builder.setNegativeButton(getGrayText("关闭"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(C9025c.C9102z.C9119q.f30228h, onClickListener);
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            final LinearLayout linearLayout = (LinearLayout) show.findViewById(C1528R.C1531id.layout_pingjia);
            final LinearLayout linearLayout2 = (LinearLayout) alertDialog.findViewById(C1528R.C1531id.layout_zanresult);
            final LinearLayout linearLayout3 = (LinearLayout) alertDialog.findViewById(C1528R.C1531id.layout_cairesult);
            ImageView imageView = (ImageView) alertDialog.findViewById(C1528R.C1531id.iv_zan);
            ImageView imageView2 = (ImageView) alertDialog.findViewById(C1528R.C1531id.iv_cai);
            if (!(linearLayout == null || linearLayout2 == null || linearLayout3 == null || imageView == null || imageView2 == null)) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogUtil.9
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        View.OnClickListener onClickListener4 = onClickListener2;
                        if (onClickListener4 != null) {
                            onClickListener4.onClick(view);
                            linearLayout.setVisibility(8);
                            linearLayout2.setVisibility(0);
                        }
                    }
                });
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogUtil.10
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        View.OnClickListener onClickListener4 = onClickListener3;
                        if (onClickListener4 != null) {
                            onClickListener4.onClick(view);
                            linearLayout.setVisibility(8);
                            linearLayout3.setVisibility(0);
                        }
                    }
                });
                if (jCMyOrderData.getUserComment() != 0) {
                    if (jCMyOrderData.getUserComment() == 1) {
                        linearLayout2.setVisibility(0);
                    } else if (jCMyOrderData.getUserComment() == 2) {
                        linearLayout3.setVisibility(0);
                    }
                    configDialog(context, alertDialog);
                }
                linearLayout.setVisibility(0);
                configDialog(context, alertDialog);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showOrderTimeoutDialog(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        SpannableString spannableString = new SpannableString("订单已超过交易时长");
        JCUIInterface.getInstance().richTextSub(spannableString, "订单已超过交易时长", "订单已超过交易时长", Color.parseColor("#727272"));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getTitle("订单已超时"));
        builder.setMessage(spannableString);
        builder.setNegativeButton(getGrayText("关闭"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(C9025c.C9102z.C9119q.f30228h, onClickListener);
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            configDialog(context, show);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showOrdercancleDialog(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        SpannableString spannableString = new SpannableString("你取消了订单");
        JCUIInterface.getInstance().richTextSub(spannableString, "你取消了订单", "你取消了订单", Color.parseColor("#727272"));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getTitle("订单已取消"));
        builder.setMessage(spannableString);
        builder.setNegativeButton(getGrayText("关闭"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(C9025c.C9102z.C9119q.f30228h, onClickListener);
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            configDialog(context, show);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showPriceChangeDialog(Context context, long j, DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        String integer2Money = JCCoreInterface.integer2Money(j);
        String str = "订单金额现为：" + integer2Money;
        SpannableString spannableString = new SpannableString(str);
        JCUIInterface.getInstance().richTextSub(spannableString, str, "订单金额现为：", Color.parseColor("#727272"));
        JCUIInterface.getInstance().richTextSub(spannableString, str, integer2Money, Color.parseColor("#727272"));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getTitle("商品单价刚已变更"));
        builder.setMessage(spannableString);
        builder.setNegativeButton(getGrayText("放弃下单"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton("继续下单", onClickListener);
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            configDialog(context, show);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e5 A[Catch: Exception -> 0x0110, TRY_ENTER, TryCatch #0 {Exception -> 0x0110, blocks: (B:25:0x00a0, B:28:0x00c7, B:29:0x00cb, B:32:0x00d4, B:35:0x00e5, B:36:0x00e9), top: B:40:0x00a0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void showQrCodeDialog(final android.content.Context r11, final co.tinode.tinodesdk.p041db.StoredMessage r12) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.widgets.DialogUtil.showQrCodeDialog(android.content.Context, co.tinode.tinodesdk.db.StoredMessage):void");
    }
}
