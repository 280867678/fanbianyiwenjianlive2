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
public class DialogBankcard extends DialogFragment {
    public ClipboardManager myClipboard;

    /* renamed from: sm */
    public StoredMessage f3934sm;
    public TextView tv_accoount;
    public TextView tv_bankname;
    public TextView tv_copy_account;
    public TextView tv_copy_bankname;
    public TextView tv_copy_name;
    public TextView tv_copy_sub;
    public TextView tv_downTitle;
    public TextView tv_help;
    public TextView tv_importantNote;
    public TextView tv_name;
    public TextView tv_price;
    public TextView tv_sub;
    public TextView tv_sweetNote;
    public TextView tv_title;
    public View view;

    public StoredMessage getSm() {
        return this.f3934sm;
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
        layoutParams.width = -1;
        this.view.setLayoutParams(layoutParams);
        StoredMessage storedMessage = this.f3934sm;
        if (storedMessage != null) {
            String jsonString = storedMessage.getJsonString("title");
            TextView textView = this.tv_title;
            if (JCCoreHttpInterface.isNull(jsonString)) {
                jsonString = "当前使用银行卡付款";
            }
            textView.setText(jsonString);
            long jsonLong = this.f3934sm.getJsonLong("money");
            this.tv_price.setText(JCCoreInterface.integer2Money(jsonLong));
            this.tv_price.setVisibility((JCCoreInterface.getMoneyView() == 2 || jsonLong <= 0) ? 8 : 0);
            final String jsonString2 = this.f3934sm.getJsonString("bank");
            this.tv_bankname.setText(jsonString2);
            this.tv_copy_bankname.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogBankcard.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ClipboardManager clipboardManager = DialogBankcard.this.myClipboard;
                    clipboardManager.setText("" + jsonString2);
                    JCCoreApplication.showJcToast("复制成功");
                }
            });
            final String jsonString3 = this.f3934sm.getJsonString("name");
            this.tv_name.setText(jsonString3);
            this.tv_copy_name.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogBankcard.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ClipboardManager clipboardManager = DialogBankcard.this.myClipboard;
                    clipboardManager.setText("" + jsonString3);
                    JCCoreApplication.showJcToast("复制成功");
                }
            });
            final String jsonString4 = this.f3934sm.getJsonString("num");
            this.tv_accoount.setText(jsonString4);
            this.tv_copy_account.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogBankcard.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ClipboardManager clipboardManager = DialogBankcard.this.myClipboard;
                    clipboardManager.setText("" + jsonString4);
                    JCCoreApplication.showJcToast("复制成功");
                }
            });
            final String jsonString5 = this.f3934sm.getJsonString("subBank");
            this.tv_sub.setText(jsonString5);
            this.tv_copy_sub.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogBankcard.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ClipboardManager clipboardManager = DialogBankcard.this.myClipboard;
                    clipboardManager.setText("" + jsonString5);
                    JCCoreApplication.showJcToast("复制成功");
                }
            });
            this.tv_importantNote.setText(this.f3934sm.getJsonString("importantNote"));
            this.tv_sweetNote.setText(this.f3934sm.getJsonString("sweetNote"));
            String jsonString6 = this.f3934sm.getJsonString("downTitle");
            TextView textView2 = this.tv_downTitle;
            textView2.setText("" + jsonString6);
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
        View inflate = layoutInflater.inflate(C1528R.C1532layout.ui_dialog_bankcard, (ViewGroup) null);
        this.view = inflate;
        inflate.findViewById(C1528R.C1531id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogBankcard.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogBankcard.this.dismiss();
            }
        });
        this.tv_title = (TextView) this.view.findViewById(C1528R.C1531id.tv_title);
        this.tv_price = (TextView) this.view.findViewById(C1528R.C1531id.tv_price);
        this.tv_bankname = (TextView) this.view.findViewById(C1528R.C1531id.tv_bankname);
        this.tv_copy_bankname = (TextView) this.view.findViewById(C1528R.C1531id.tv_copy_bankname);
        this.tv_name = (TextView) this.view.findViewById(C1528R.C1531id.tv_name);
        this.tv_copy_name = (TextView) this.view.findViewById(C1528R.C1531id.tv_copy_name);
        this.tv_accoount = (TextView) this.view.findViewById(C1528R.C1531id.tv_accoount);
        this.tv_copy_account = (TextView) this.view.findViewById(C1528R.C1531id.tv_copy_account);
        TextView textView = (TextView) this.view.findViewById(C1528R.C1531id.tv_help);
        this.tv_help = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogBankcard.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogBankcard.this.dismiss();
            }
        });
        this.tv_help.setTextColor(JCUITemplateUtil.getInstance().getThemeColor());
        this.tv_sub = (TextView) this.view.findViewById(C1528R.C1531id.tv_sub);
        this.tv_copy_sub = (TextView) this.view.findViewById(C1528R.C1531id.tv_copy_sub);
        this.tv_importantNote = (TextView) this.view.findViewById(C1528R.C1531id.tv_importantNote);
        this.tv_sweetNote = (TextView) this.view.findViewById(C1528R.C1531id.tv_sweetNote);
        this.tv_downTitle = (TextView) this.view.findViewById(C1528R.C1531id.tv_downTitle);
        return this.view;
    }

    public void setSm(StoredMessage storedMessage) {
        this.f3934sm = storedMessage;
    }
}
