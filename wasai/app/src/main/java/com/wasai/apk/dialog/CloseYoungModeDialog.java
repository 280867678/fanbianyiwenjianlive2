package com.wasai.apk.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.p025v4.app.DialogFragment;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.PhoneVerifyActivity;
import com.wasai.apk.activity.YoungModePasswordActivity;
import com.wasai.apk.base.BaseActivity;

/* loaded from: classes2.dex */
public class CloseYoungModeDialog extends DialogFragment {

    /* renamed from: a */
    private BaseActivity f22124a;

    @Override // android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f22124a = (BaseActivity) getActivity();
        return layoutInflater.inflate(R.layout.dialog_close_yound_mode_layout, viewGroup, false);
    }

    @Override // android.support.p025v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((TextView) view.findViewById(R.id.close_mode_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.CloseYoungModeDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (CloseYoungModeDialog.this.getActivity() != null) {
                    YoungModePasswordActivity.startYoungPasswordActivity(CloseYoungModeDialog.this.getActivity(), true);
                }
            }
        });
        ((TextView) view.findViewById(R.id.forget_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.CloseYoungModeDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (CloseYoungModeDialog.this.getActivity() != null) {
                    PhoneVerifyActivity.startPhoneVerifyActivity(CloseYoungModeDialog.this.getActivity(), 2);
                }
            }
        });
    }

    @Override // android.support.p025v4.app.DialogFragment, android.support.p025v4.app.Fragment
    public void onStart() {
        WindowManager windowManager;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
            dialog.setCancelable(false);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.transparent)));
                DisplayMetrics displayMetrics = new DisplayMetrics();
                if (getActivity() != null && (windowManager = getActivity().getWindowManager()) != null) {
                    windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.gravity = 17;
                    attributes.width = -1;
                    window.setAttributes(attributes);
                }
            }
        }
    }
}
