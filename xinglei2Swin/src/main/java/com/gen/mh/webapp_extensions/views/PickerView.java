package com.gen.mh.webapp_extensions.views;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout.LayoutParams;
import com.gen.mh.webapp_extensions.views.wheelView.Builder;
import com.gen.mh.webapp_extensions.views.wheelView.WheelPicker;
import com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.Utils;
import java.util.List;
import java.util.Map;

public class PickerView extends NativeView {
    LinearLayout linearLayout;

    public PickerView(Context context) {
        super(context);
    }

    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        Logger.i("onInitialize", obj.toString());
        Object<List> obj2 = obj != null ? (List) ((Map) obj).get("columns") : null;
        this.linearLayout = new LinearLayout(getContext());
        this.linearLayout.setGravity(17);
        this.linearLayout.setLayoutParams(new LayoutParams(-1, -1));
        addView(this.linearLayout);
        Builder builder = Builder.createBuilder().setHasAtmospheric(true).setCurved(true).setCyclic(true).setmItemTextColor(Utils.colorFromCSS("#b9b9b9")).setmSelectedItemTextColor(Utils.colorFromCSS("#000000")).setmItemTextSizeDp(20);
        if (obj2 != null) {
            for (List list : obj2) {
                View wheelPicker = new WheelPicker(getContext());
                wheelPicker.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
                wheelPicker.initBuild(builder);
                wheelPicker.setData(list);
                this.linearLayout.addView(wheelPicker);
            }
        }
    }
}
