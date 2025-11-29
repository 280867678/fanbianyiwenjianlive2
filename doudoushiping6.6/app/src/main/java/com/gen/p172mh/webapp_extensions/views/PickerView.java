package com.gen.p172mh.webapp_extensions.views;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.gen.p172mh.webapp_extensions.views.wheelView.C5679a;
import com.gen.p172mh.webapp_extensions.views.wheelView.WheelPicker;
import com.gen.p172mh.webapps.pugins.NativeViewPlugin;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.Utils;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.views.PickerView */
/* loaded from: classes4.dex */
public class PickerView extends NativeViewPlugin.NativeView {

    /* renamed from: a */
    LinearLayout f16042a;

    public PickerView(Context context) {
        super(context);
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        Logger.m51440i("onInitialize", obj.toString());
        List<List> list = obj != null ? (List) ((Map) obj).get("columns") : null;
        this.f16042a = new LinearLayout(getContext());
        this.f16042a.setGravity(17);
        this.f16042a.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.f16042a);
        C5679a a = C5679a.m51647a().m51643b(true).m51641c(true).m51645a(true).m51642c(Utils.colorFromCSS("#b9b9b9")).m51644b(Utils.colorFromCSS("#000000")).m51646a(20);
        if (list != null) {
            for (List list2 : list) {
                WheelPicker wheelPicker = new WheelPicker(getContext());
                wheelPicker.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
                wheelPicker.m51661a(a);
                wheelPicker.setData(list2);
                this.f16042a.addView(wheelPicker);
            }
        }
    }
}
