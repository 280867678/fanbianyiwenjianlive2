package com.wasai.apk.dialog;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.p025v4.app.DialogFragment;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.wasai.apk.R;

/* loaded from: classes2.dex */
public class InputDialogFragment extends DialogFragment {

    /* renamed from: a */
    private AbstractC5626a f22130a;

    /* renamed from: com.wasai.apk.dialog.InputDialogFragment$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5626a {
        /* renamed from: a */
        void mo4304a(String str);
    }

    @Override // android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.dialog_input_fragment, viewGroup, false);
    }

    @Override // android.support.p025v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        final EditText editText = (EditText) view.findViewById(R.id.input_et);
        ((TextView) view.findViewById(R.id.btn_send)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.InputDialogFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (InputDialogFragment.this.f22130a != null) {
                    InputDialogFragment.this.f22130a.mo4304a(editText.getText().toString().trim());
                }
            }
        });
        editText.setOnKeyListener(new View.OnKeyListener() { // from class: com.wasai.apk.dialog.InputDialogFragment.2
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view2, int i, KeyEvent keyEvent) {
                if (i != 66 || keyEvent.getAction() != 0) {
                    return false;
                }
                if (InputDialogFragment.this.f22130a == null) {
                    return true;
                }
                InputDialogFragment.this.f22130a.mo4304a(editText.getText().toString().trim());
                return true;
            }
        });
        view.postDelayed(new Runnable() { // from class: com.wasai.apk.dialog.InputDialogFragment.3
            @Override // java.lang.Runnable
            public void run() {
                InputMethodManager inputMethodManager;
                if (editText.requestFocus() && InputDialogFragment.this.getContext() != null && (inputMethodManager = (InputMethodManager) InputDialogFragment.this.getContext().getApplicationContext().getSystemService("input_method")) != null) {
                    inputMethodManager.showSoftInput(editText, 1);
                }
            }
        }, 200L);
    }

    @Override // android.support.p025v4.app.DialogFragment, android.support.p025v4.app.Fragment
    public void onStart() {
        WindowManager windowManager;
        super.onStart();
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.transparent)));
            DisplayMetrics displayMetrics = new DisplayMetrics();
            if (getActivity() != null && (windowManager = getActivity().getWindowManager()) != null) {
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.gravity = 80;
                attributes.width = -1;
                window.setAttributes(attributes);
            }
        }
    }

    /* renamed from: a */
    public void m4306a(AbstractC5626a aVar) {
        this.f22130a = aVar;
    }
}
