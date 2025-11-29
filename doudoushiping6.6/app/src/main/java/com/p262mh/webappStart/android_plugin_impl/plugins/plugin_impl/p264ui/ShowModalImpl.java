package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.p264ui;

import android.graphics.Color;
import android.support.p022v7.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.beans.ShowDialogParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.ShowModalImpl */
/* loaded from: classes4.dex */
public class ShowModalImpl extends BasePluginImpl<ShowDialogParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, ShowDialogParamsBean showDialogParamsBean, final Plugin.AbstractC5681b bVar) {
        final HashMap hashMap = new HashMap();
        AlertDialog.Builder builder = new AlertDialog.Builder(iWebFragmentController.getContext());
        View inflate = LayoutInflater.from(iWebFragmentController.getContext()).inflate(C5201R.C5205layout.web_sdk_wx_modal, (ViewGroup) null);
        builder.setView(inflate);
        final AlertDialog create = builder.create();
        int i = 0;
        create.setCanceledOnTouchOutside(false);
        create.setCancelable(false);
        TextView textView = (TextView) inflate.findViewById(C5201R.C5204id.btn_no);
        TextView textView2 = (TextView) inflate.findViewById(C5201R.C5204id.btn_yes);
        View findViewById = inflate.findViewById(C5201R.C5204id.line_v);
        ((TextView) inflate.findViewById(C5201R.C5204id.tv_title)).setText(showDialogParamsBean.getTitle());
        ((TextView) inflate.findViewById(C5201R.C5204id.tv_msg)).setText(showDialogParamsBean.getContent());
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
                hashMap.put(C16398a.f51289W, true);
                ShowModalImpl.this.responseSuccess(bVar, hashMap);
            }
        });
        textView2.setText(showDialogParamsBean.getConfirmText());
        textView2.setTextColor(Color.parseColor(showDialogParamsBean.getConfirmColor()));
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.ShowModalImpl.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                create.dismiss();
                hashMap.put("confirm", true);
                ShowModalImpl.this.responseSuccess(bVar, hashMap);
            }
        });
        create.show();
    }
}
