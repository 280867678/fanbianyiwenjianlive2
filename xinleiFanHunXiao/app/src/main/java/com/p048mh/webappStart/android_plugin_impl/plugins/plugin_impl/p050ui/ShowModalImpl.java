package com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.p050ui;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.gen.p031mh.webapp_extensions.C1990R;
import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.listener.IWebFragmentController;
import com.p048mh.webappStart.android_plugin_impl.beans.ShowDialogParamsBean;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.ShowModalImpl */
/* loaded from: classes8.dex */
public class ShowModalImpl extends BasePluginImpl<ShowDialogParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, ShowDialogParamsBean showDialogParamsBean, final Plugin.PluginCallback pluginCallback) {
        final HashMap hashMap = new HashMap();
        AlertDialog.Builder builder = new AlertDialog.Builder(iWebFragmentController.getContext());
        View inflate = LayoutInflater.from(iWebFragmentController.getContext()).inflate(C1990R.C1995layout.web_sdk_wx_modal, (ViewGroup) null);
        builder.setView(inflate);
        final AlertDialog create = builder.create();
        int i = 0;
        create.setCanceledOnTouchOutside(false);
        create.setCancelable(false);
        TextView textView = (TextView) inflate.findViewById(C1990R.C1994id.btn_no);
        TextView textView2 = (TextView) inflate.findViewById(C1990R.C1994id.btn_yes);
        View findViewById = inflate.findViewById(C1990R.C1994id.line_v);
        ((TextView) inflate.findViewById(C1990R.C1994id.tv_title)).setText(showDialogParamsBean.getTitle());
        ((TextView) inflate.findViewById(C1990R.C1994id.tv_msg)).setText(showDialogParamsBean.getContent());
        textView.setText(showDialogParamsBean.getCancelText());
        textView.setTextColor(Color.parseColor(showDialogParamsBean.getCancelColor()));
        textView.setVisibility(showDialogParamsBean.getShowCancel().booleanValue() ? 0 : 8);
        if (!showDialogParamsBean.getShowCancel().booleanValue()) {
            i = 8;
        }
        findViewById.setVisibility(i);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.ShowModalImpl.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                create.dismiss();
                hashMap.put("cancel", true);
                ShowModalImpl.this.responseSuccess(pluginCallback, hashMap);
            }
        });
        textView2.setText(showDialogParamsBean.getConfirmText());
        textView2.setTextColor(Color.parseColor(showDialogParamsBean.getConfirmColor()));
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.ShowModalImpl.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                create.dismiss();
                hashMap.put("confirm", true);
                ShowModalImpl.this.responseSuccess(pluginCallback, hashMap);
            }
        });
        create.show();
    }
}
