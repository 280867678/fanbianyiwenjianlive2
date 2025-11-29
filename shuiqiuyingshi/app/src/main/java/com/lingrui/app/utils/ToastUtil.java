package com.lingrui.app.utils;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.lingrui.app.base.BaseApplication;
import com.shuiqiuyingshi.pvod.R;

/* loaded from: classes6.dex */
public class ToastUtil {
    public static void show(CharSequence charSequence, int i) {
        Toast toast = new Toast(BaseApplication.context);
        View inflate = ((LayoutInflater) BaseApplication.context.getSystemService("layout_inflater")).inflate(R.layout.toask_item, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.message)).setText(charSequence);
        toast.setView(inflate);
        toast.setGravity(16, 0, 0);
        toast.setDuration(i);
        toast.show();
    }

    public static void show(CharSequence charSequence) {
        Toast toast = new Toast(BaseApplication.context);
        View inflate = ((LayoutInflater) BaseApplication.context.getSystemService("layout_inflater")).inflate(R.layout.toask_item, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.message)).setText(charSequence);
        toast.setView(inflate);
        toast.setGravity(16, 0, 0);
        toast.setDuration(100);
        toast.show();
    }
}
