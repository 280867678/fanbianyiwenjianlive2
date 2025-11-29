package com.gen.mh.webapp_extensions.plugins;

import com.gen.mh.webapp_extensions.views.dialog.SelectDialog;
import com.gen.mh.webapp_extensions.views.dialog.SheetCallBack;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SheetPlugin extends Plugin {
    SelectDialog sheetDialog;

    public SheetPlugin() {
        super("actionsheet");
    }

    public void process(String str, final PluginCallback pluginCallback) {
        List list = (List) ((Map) new Gson().fromJson(str, Map.class)).get("itemList");
        if (list != null) {
            if (this.sheetDialog == null) {
                this.sheetDialog = new SelectDialog(getWebViewFragment().getContext());
                this.sheetDialog.setSheetCallBack(new SheetCallBack() {
                    public void onSelect(int i, String str) {
                        str = new HashMap();
                        str.put("success", Boolean.valueOf(true));
                        str.put("tapIndex", Integer.valueOf(i));
                        pluginCallback.response(str);
                    }

                    public void onCancel() {
                        Map hashMap = new HashMap();
                        Boolean valueOf = Boolean.valueOf(true);
                        hashMap.put("success", valueOf);
                        hashMap.put("cancel", valueOf);
                        pluginCallback.response(hashMap);
                    }
                });
            }
            this.sheetDialog.show();
            this.sheetDialog.refreshData(list);
            return;
        }
        pluginCallback.response(null);
    }
}
