package co.tinode.tindroid.widgets;

import android.content.ClipboardManager;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.DialogFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUITemplateUtil;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.p041db.StoredMessage;

/* loaded from: classes2.dex */
public class DialogAlipayAccount extends DialogFragment {
    public ClipboardManager myClipboard;

    /* renamed from: sm */
    public StoredMessage f3932sm;
    public TextView tv_accoount;
    public TextView tv_copy_account;
    public TextView tv_copy_name;
    public TextView tv_downTitle;
    public TextView tv_help;
    public TextView tv_importantNote;
    public TextView tv_name;
    public TextView tv_open;
    public TextView tv_price;
    public TextView tv_sweetNote;
    public TextView tv_title;
    public View view;

    public StoredMessage getSm() {
        return this.f3932sm;
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
        layoutParams.width = -1;
        this.view.setLayoutParams(layoutParams);
        StoredMessage storedMessage = this.f3932sm;
        if (storedMessage != null) {
            String jsonString = storedMessage.getJsonString("title");
            TextView textView = this.tv_title;
            if (JCCoreHttpInterface.isNull(jsonString)) {
                jsonString = "当前使用支付宝账号付款";
            }
            textView.setText(jsonString);
            long jsonLong = this.f3932sm.getJsonLong("money");
            this.tv_price.setText(JCCoreInterface.integer2Money(jsonLong));
            this.tv_price.setVisibility((JCCoreInterface.getMoneyView() == 2 || jsonLong <= 0) ? 8 : 0);
            this.f3932sm.getJsonString("bank");
            final String jsonString2 = this.f3932sm.getJsonString("nickname");
            this.tv_name.setText(jsonString2);
            this.tv_copy_name.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogAlipayAccount.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ClipboardManager clipboardManager = DialogAlipayAccount.this.myClipboard;
                    clipboardManager.setText("" + jsonString2);
                    JCCoreApplication.showJcToast("复制成功");
                }
            });
            final String jsonString3 = this.f3932sm.getJsonString("num");
            this.tv_accoount.setText(jsonString3);
            this.tv_copy_account.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogAlipayAccount.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ClipboardManager clipboardManager = DialogAlipayAccount.this.myClipboard;
                    clipboardManager.setText("" + jsonString3);
                    JCCoreApplication.showJcToast("复制成功");
                }
            });
            this.tv_importantNote.setText(this.f3932sm.getJsonString("importantNote"));
            this.tv_sweetNote.setText(this.f3932sm.getJsonString("sweetNote"));
            this.tv_open.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogAlipayAccount.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (DialogUtil.checkAliPayInstalled(DialogAlipayAccount.this.getContext())) {
                        DialogUtil.openAlipay(DialogAlipayAccount.this.getContext());
                    } else {
                        JCCoreApplication.showJcToast("支付宝未安装");
                    }
                }
            });
            String jsonString4 = this.f3932sm.getJsonString("downTitle");
            TextView textView2 = this.tv_downTitle;
            textView2.setText("" + jsonString4);
        }
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, JCUITemplateUtil.getInstance().getTheme());
        this.myClipboard = (ClipboardManager) getActivity().getSystemService("clipboard");
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, @AbstractC0209ag ViewGroup viewGroup, @AbstractC0209ag Bundle bundle) {
        View inflate = layoutInflater.inflate(C1528R.C1532layout.ui_dialog_alipayaccount, (ViewGroup) null);
        this.view = inflate;
        inflate.findViewById(C1528R.C1531id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogAlipayAccount.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogAlipayAccount.this.dismiss();
            }
        });
        this.tv_title = (TextView) this.view.findViewById(C1528R.C1531id.tv_title);
        this.tv_price = (TextView) this.view.findViewById(C1528R.C1531id.tv_price);
        this.tv_name = (TextView) this.view.findViewById(C1528R.C1531id.tv_name);
        this.tv_copy_name = (TextView) this.view.findViewById(C1528R.C1531id.tv_copy_name);
        this.tv_accoount = (TextView) this.view.findViewById(C1528R.C1531id.tv_accoount);
        this.tv_copy_account = (TextView) this.view.findViewById(C1528R.C1531id.tv_copy_account);
        TextView textView = (TextView) this.view.findViewById(C1528R.C1531id.tv_help);
        this.tv_help = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogAlipayAccount.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogAlipayAccount.this.dismiss();
            }
        });
        this.tv_help.setTextColor(JCUITemplateUtil.getInstance().getThemeColor());
        this.tv_importantNote = (TextView) this.view.findViewById(C1528R.C1531id.tv_importantNote);
        this.tv_sweetNote = (TextView) this.view.findViewById(C1528R.C1531id.tv_sweetNote);
        this.tv_open = (TextView) this.view.findViewById(C1528R.C1531id.tv_open);
        this.tv_downTitle = (TextView) this.view.findViewById(C1528R.C1531id.tv_downTitle);
        return this.view;
    }

    public void setSm(StoredMessage storedMessage) {
        this.f3932sm = storedMessage;
    }
}
