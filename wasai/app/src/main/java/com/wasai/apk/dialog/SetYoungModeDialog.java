package com.wasai.apk.dialog;

import android.app.Dialog;
import android.content.Intent;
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
import com.wasai.apk.activity.YoungModeActivity;

/* loaded from: classes2.dex */
public class SetYoungModeDialog extends DialogFragment {
    @Override // android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.dialog_set_yound_mode_layout, viewGroup, false);
    }

    @Override // android.support.p025v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((TextView) view.findViewById(R.id.i_know_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.SetYoungModeDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                SetYoungModeDialog.this.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.set_mode_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.SetYoungModeDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (SetYoungModeDialog.this.getActivity() != null) {
                    SetYoungModeDialog.this.getActivity().startActivity(new Intent(SetYoungModeDialog.this.getActivity(), YoungModeActivity.class));
                }
                SetYoungModeDialog.this.dismiss();
            }
        });
    }

    @Override // android.support.p025v4.app.DialogFragment, android.support.p025v4.app.Fragment
    public void onStart() {
        Window window;
        WindowManager windowManager;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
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
