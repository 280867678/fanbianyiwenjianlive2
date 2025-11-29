package com.seven.movie.commonres.utils;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
public class HLWToast {
    private Toast mToast;
    private TextView textView;

    private HLWToast(Context context, CharSequence charSequence, int i) {
        View inflate = LayoutInflater.from(context).inflate(C4053R.C4060layout.toast_layout, (ViewGroup) null);
        this.textView = (TextView) inflate.findViewById(C4053R.C4058id.tv_toast);
        this.textView.setText(charSequence);
        this.mToast = new Toast(context);
        this.mToast.setDuration(i);
        this.mToast.setView(inflate);
    }

    public static HLWToast makeText(Context context, CharSequence charSequence, int i) {
        return new HLWToast(context, charSequence, i);
    }

    public void show() {
        Toast toast = this.mToast;
        if (toast != null) {
            toast.show();
        }
    }

    public void setGravity(int i, int i2, int i3) {
        Toast toast = this.mToast;
        if (toast != null) {
            toast.setGravity(i, i2, i3);
        }
    }

    public void setText(String str) {
        this.textView.setText(str);
    }
}
