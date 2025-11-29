package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui;

import android.app.Dialog;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog.Builder;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.ShowDialogParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import java.util.HashMap;
import java.util.Map;

public class ShowModalImpl extends BasePluginImpl<ShowDialogParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, ShowDialogParamsBean showDialogParamsBean, PluginCallback pluginCallback) {
        Map hashMap = new HashMap();
        Builder builder = new Builder(iWebFragmentController.getContext());
        iWebFragmentController = LayoutInflater.from(iWebFragmentController.getContext()).inflate(R.layout.web_sdk_wx_modal, null);
        builder.setView(iWebFragmentController);
        Dialog create = builder.create();
        int i = 0;
        create.setCanceledOnTouchOutside(false);
        create.setCancelable(false);
        TextView textView = (TextView) iWebFragmentController.findViewById(R.id.tv_title);
        TextView textView2 = (TextView) iWebFragmentController.findViewById(R.id.tv_msg);
        TextView textView3 = (TextView) iWebFragmentController.findViewById(R.id.btn_no);
        TextView textView4 = (TextView) iWebFragmentController.findViewById(R.id.btn_yes);
        iWebFragmentController = iWebFragmentController.findViewById(R.id.line_v);
        textView.setText(showDialogParamsBean.getTitle());
        textView2.setText(showDialogParamsBean.getContent());
        textView3.setText(showDialogParamsBean.getCancelText());
        textView3.setTextColor(Color.parseColor(showDialogParamsBean.getCancelColor()));
        textView3.setVisibility(showDialogParamsBean.getShowCancel().booleanValue() ? 0 : 8);
        if (!showDialogParamsBean.getShowCancel().booleanValue()) {
            i = 8;
        }
        iWebFragmentController.setVisibility(i);
        textView3.setOnClickListener(new ShowModalImpl$1(this, create, hashMap, pluginCallback));
        textView4.setText(showDialogParamsBean.getConfirmText());
        textView4.setTextColor(Color.parseColor(showDialogParamsBean.getConfirmColor()));
        textView4.setOnClickListener(new ShowModalImpl$2(this, create, hashMap, pluginCallback));
        create.show();
    }
}
