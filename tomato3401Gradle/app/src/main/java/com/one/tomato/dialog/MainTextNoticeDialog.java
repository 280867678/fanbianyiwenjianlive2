package com.one.tomato.dialog;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.one.tomato.entity.MainNotifyBean;
import com.one.tomato.entity.db.AdPage;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.PreferencesUtil;
import com.one.tomato.utils.ad.AdUtil;

/* loaded from: classes3.dex */
public class MainTextNoticeDialog extends CustomAlertDialog {
    private ImageView iv_close;
    private TextView tv_action;
    private TextView tv_app_market;
    private TextView tv_content;
    private TextView tv_title_label;

    public MainTextNoticeDialog(Context context, final MainNotifyBean mainNotifyBean) {
        super(context);
        View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_main_notify, (ViewGroup) null);
        setContentView(inflate);
        setMiddleNeedPadding(false);
        bottomLayoutGone();
        this.tv_content = (TextView) inflate.findViewById(R.id.tv_content);
        this.tv_app_market = (TextView) inflate.findViewById(R.id.tv_app_market);
        this.tv_action = (TextView) inflate.findViewById(R.id.tv_action);
        this.iv_close = (ImageView) inflate.findViewById(R.id.iv_close);
        this.tv_title_label = (TextView) inflate.findViewById(R.id.tv_title_label);
        setBackground(null);
        if (!TextUtils.isEmpty(mainNotifyBean.getLinkUrl())) {
            PreferencesUtil.getInstance().putString("app_market", mainNotifyBean.getLinkUrl());
            this.tv_app_market.setVisibility(0);
        }
        if (!TextUtils.isEmpty(mainNotifyBean.getJumpTitle())) {
            this.tv_action.setVisibility(0);
            this.tv_action.setText(mainNotifyBean.getJumpTitle());
        }
        this.tv_content.setMovementMethod(new ScrollingMovementMethod());
        this.tv_content.setText(mainNotifyBean.getNoticeContent());
        this.tv_app_market.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.dialog.MainTextNoticeDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MainTextNoticeDialog.this.dismiss();
                AppUtil.startBrowseView(mainNotifyBean.getLinkUrl());
            }
        });
        this.tv_action.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.dialog.MainTextNoticeDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MainTextNoticeDialog.this.clickEvent(mainNotifyBean);
            }
        });
        this.iv_close.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.dialog.MainTextNoticeDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MainTextNoticeDialog.this.dismiss();
            }
        });
    }

    public void setTv_title_labelText(String str) {
        this.tv_title_label.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void clickEvent(MainNotifyBean mainNotifyBean) {
        char c;
        String str;
        String str2;
        String str3;
        dismiss();
        AdUtil adUtil = new AdUtil((Activity) this.context);
        int id = mainNotifyBean.getId();
        String jumpType = mainNotifyBean.getJumpType();
        int i = 2;
        int i2 = 0;
        switch (jumpType.hashCode()) {
            case 49:
                if (jumpType.equals("1")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (jumpType.equals("2")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (jumpType.equals("3")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        String str4 = "";
        if (c == 0) {
            i2 = mainNotifyBean.getOpenType();
            str3 = mainNotifyBean.getJumpLink();
        } else if (c != 1) {
            if (c != 2) {
                str = str4;
                str2 = str;
                i = 0;
            } else {
                String adJumpModule = mainNotifyBean.getAdJumpModule();
                str = mainNotifyBean.getAdJumpDetail();
                i = 1;
                str4 = adJumpModule;
                str2 = str4;
            }
            AdPage adPage = new AdPage();
            adPage.setAdId(id);
            adPage.setAdType(i);
            adPage.setAdJumpModule(str4);
            adPage.setAdJumpDetail(str);
            adPage.setOpenType(i2);
            adPage.setAdLink(str2);
            adUtil.clickAd(adPage);
        } else {
            i = 3;
            str3 = mainNotifyBean.getLittleAppStr();
        }
        str2 = str3;
        str = str4;
        AdPage adPage2 = new AdPage();
        adPage2.setAdId(id);
        adPage2.setAdType(i);
        adPage2.setAdJumpModule(str4);
        adPage2.setAdJumpDetail(str);
        adPage2.setOpenType(i2);
        adPage2.setAdLink(str2);
        adUtil.clickAd(adPage2);
    }
}
