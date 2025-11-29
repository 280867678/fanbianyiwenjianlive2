package co.tinode.tindroid.widgets;

import android.content.ClipboardManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.DialogFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.JCUITemplateUtil;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.tencent.rtmp.TXLivePushConfig;
import java.io.ByteArrayOutputStream;
import p477jc.glide.Glide;

/* loaded from: classes2.dex */
public class DialogAlipayewm extends DialogFragment {
    public ImageView iv_qrcode;
    public ClipboardManager myClipboard;

    /* renamed from: sm */
    public StoredMessage f3933sm;
    public TextView tv_downTitle;
    public TextView tv_help;
    public TextView tv_importantNote;
    public TextView tv_name;
    public TextView tv_open;
    public TextView tv_price;
    public TextView tv_save;
    public TextView tv_sweetNote;
    public TextView tv_title;
    public View view;

    public StoredMessage getSm() {
        return this.f3933sm;
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
        layoutParams.width = -1;
        this.view.setLayoutParams(layoutParams);
        StoredMessage storedMessage = this.f3933sm;
        if (storedMessage != null) {
            String jsonString = storedMessage.getJsonString("title");
            TextView textView = this.tv_title;
            if (JCCoreHttpInterface.isNull(jsonString)) {
                jsonString = "当前支付宝二维码付款";
            }
            textView.setText(jsonString);
            long jsonLong = this.f3933sm.getJsonLong("money");
            this.tv_price.setText(JCCoreInterface.integer2Money(jsonLong));
            this.tv_price.setVisibility((JCCoreInterface.getMoneyView() == 2 || jsonLong <= 0) ? 8 : 0);
            Bitmap createQRImage = JCUIInterface.getInstance().createQRImage(JCCoreHttpInterface.isNull(this.f3933sm.getJsonString("qrCode")) ? "error" : this.f3933sm.getJsonString("qrCode"), TXLivePushConfig.DEFAULT_MAX_VIDEO_BITRATE, TXLivePushConfig.DEFAULT_MAX_VIDEO_BITRATE);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            createQRImage.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            Glide.with(getContext()).load(byteArrayOutputStream.toByteArray()).into(this.iv_qrcode);
            this.tv_save.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogAlipayewm.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    JCCoreInterface.saveBitmap(DialogAlipayewm.this.getContext(), JCUIInterface.getInstance().createQRImage(JCCoreHttpInterface.isNull(DialogAlipayewm.this.f3933sm.getJsonString("qrCode")) ? "error" : DialogAlipayewm.this.f3933sm.getJsonString("qrCode"), TXLivePushConfig.DEFAULT_MAX_VIDEO_BITRATE, TXLivePushConfig.DEFAULT_MAX_VIDEO_BITRATE));
                }
            });
            TextView textView2 = this.tv_name;
            StringBuilder sb = new StringBuilder();
            sb.append("支付宝昵称：");
            sb.append(JCCoreHttpInterface.isNull(this.f3933sm.getJsonString("nickname")) ? "/" : this.f3933sm.getJsonString("nickname"));
            textView2.setText(sb.toString());
            this.tv_importantNote.setText(this.f3933sm.getJsonString("importantNote"));
            this.tv_sweetNote.setText(this.f3933sm.getJsonString("sweetNote"));
            this.tv_open.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogAlipayewm.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (DialogUtil.checkAliPayInstalled(DialogAlipayewm.this.getContext())) {
                        DialogUtil.openAlipay(DialogAlipayewm.this.getContext());
                    } else {
                        JCCoreApplication.showJcToast("支付宝未安装");
                    }
                }
            });
            String jsonString2 = this.f3933sm.getJsonString("downTitle");
            TextView textView3 = this.tv_downTitle;
            textView3.setText("" + jsonString2);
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
        View inflate = layoutInflater.inflate(C1528R.C1532layout.ui_dialog_alipayewm, (ViewGroup) null);
        this.view = inflate;
        inflate.findViewById(C1528R.C1531id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogAlipayewm.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogAlipayewm.this.dismiss();
            }
        });
        this.tv_title = (TextView) this.view.findViewById(C1528R.C1531id.tv_title);
        this.tv_price = (TextView) this.view.findViewById(C1528R.C1531id.tv_price);
        TextView textView = (TextView) this.view.findViewById(C1528R.C1531id.tv_help);
        this.tv_help = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.DialogAlipayewm.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogAlipayewm.this.dismiss();
            }
        });
        this.tv_help.setTextColor(JCUITemplateUtil.getInstance().getThemeColor());
        this.iv_qrcode = (ImageView) this.view.findViewById(C1528R.C1531id.iv_qrcode);
        this.tv_save = (TextView) this.view.findViewById(C1528R.C1531id.tv_save);
        this.tv_name = (TextView) this.view.findViewById(C1528R.C1531id.tv_name);
        this.tv_importantNote = (TextView) this.view.findViewById(C1528R.C1531id.tv_importantNote);
        this.tv_sweetNote = (TextView) this.view.findViewById(C1528R.C1531id.tv_sweetNote);
        this.tv_open = (TextView) this.view.findViewById(C1528R.C1531id.tv_open);
        this.tv_downTitle = (TextView) this.view.findViewById(C1528R.C1531id.tv_downTitle);
        return this.view;
    }

    public void setSm(StoredMessage storedMessage) {
        this.f3933sm = storedMessage;
    }
}
