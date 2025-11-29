package com.gen.mh.webapp_extensions.plugins;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.Context;
import com.gen.mh.webapp_extensions.views.dialog.SelectDialog;
import com.gen.mh.webapp_extensions.views.dialog.SheetCallBack;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.slzhibo.library.analytics.AopConstants;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PickerPlugin extends Plugin {
    SelectDialog sheetDialog;

    public PickerPlugin() {
        super("picker");
    }

    public void process(String str, PluginCallback pluginCallback) {
        Map map = (Map) new Gson().fromJson(str, Map.class);
        if (map != null) {
            String valueOf = String.valueOf(map.get("mode"));
            int i = -1;
            int hashCode = valueOf.hashCode();
            if (hashCode != 3076014) {
                if (hashCode != 3560141) {
                    if (hashCode == 1191572447) {
                        if (valueOf.equals("selector")) {
                            i = 0;
                        }
                    }
                } else if (valueOf.equals(AopConstants.TIME_KEY)) {
                    i = 1;
                }
            } else if (valueOf.equals("date")) {
                i = 2;
            }
            if (i != 0) {
                valueOf = TtmlNode.END;
                String str2 = TtmlNode.START;
                if (i == 1) {
                    initTime(map.get(str2), map.get(valueOf), pluginCallback);
                    return;
                } else if (i == 2) {
                    initDate(map.get(str2), map.get(valueOf), pluginCallback);
                    return;
                } else {
                    return;
                }
            }
            initSelector(map.get("items"), pluginCallback);
        }
    }

    private void initDate(Object obj, Object obj2, PluginCallback pluginCallback) {
        if (obj != null) {
            if (!obj.equals("")) {
                Date parse;
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                Date date = new Date();
                try {
                    parse = simpleDateFormat.parse(obj.toString());
                } catch (Object obj3) {
                    obj3.printStackTrace();
                    parse = date;
                }
                obj3 = Calendar.getInstance();
                obj3.setTime(parse);
                Context context = getWebViewFragment().getContext();
                PickerPlugin$1 pickerPlugin$1 = new PickerPlugin$1(this, simpleDateFormat, parse, obj2, pluginCallback);
                Dialog datePickerDialog = new DatePickerDialog(context, 0, pickerPlugin$1, obj3.get(1), obj3.get(2), obj3.get(5));
                datePickerDialog.setOnCancelListener(new PickerPlugin$2(this, pluginCallback));
                datePickerDialog.show();
                return;
            }
        }
        obj3 = new HashMap();
        obj3.put("success", Boolean.valueOf(null));
        pluginCallback.response(obj3);
    }

    private void initTime(Object obj, Object obj2, PluginCallback pluginCallback) {
        if (obj != null) {
            if (!obj.equals("")) {
                Date parse;
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm");
                Date date = new Date();
                try {
                    parse = simpleDateFormat.parse(obj.toString());
                } catch (Object obj3) {
                    obj3.printStackTrace();
                    parse = date;
                }
                Dialog timePickerDialog = new TimePickerDialog(getWebViewFragment().getContext(), 0, new PickerPlugin$3(this, simpleDateFormat, parse, obj2, pluginCallback), parse.getHours(), parse.getMinutes(), true);
                timePickerDialog.setOnCancelListener(new PickerPlugin$4(this, pluginCallback));
                timePickerDialog.show();
                return;
            }
        }
        obj3 = new HashMap();
        obj3.put("success", Boolean.valueOf(null));
        pluginCallback.response(obj3);
    }

    private void initSelector(Object obj, final PluginCallback pluginCallback) {
        if (obj != null) {
            List list = (List) obj;
            if (this.sheetDialog == null) {
                this.sheetDialog = new SelectDialog(getWebViewFragment().getContext());
                this.sheetDialog.setSheetCallBack(new SheetCallBack() {
                    public void onSelect(int i, String str) {
                        str = new HashMap();
                        str.put("type", "change");
                        str.put("value", Integer.valueOf(i));
                        i = new HashMap();
                        i.put("success", Boolean.valueOf(true));
                        i.put("data", str);
                        pluginCallback.response(i);
                    }

                    public void onCancel() {
                        Map hashMap = new HashMap();
                        hashMap.put("type", "cancel");
                        Map hashMap2 = new HashMap();
                        hashMap2.put("success", Boolean.valueOf(true));
                        hashMap2.put("data", hashMap);
                        pluginCallback.response(hashMap2);
                    }
                });
            }
            this.sheetDialog.show();
            this.sheetDialog.refreshData(list);
            return;
        }
        obj = new HashMap();
        obj.put("success", Boolean.valueOf(false));
        pluginCallback.response(obj);
    }
}
