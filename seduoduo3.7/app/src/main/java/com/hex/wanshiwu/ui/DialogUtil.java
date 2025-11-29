package com.hex.wanshiwu.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.aiyouni.sdd67.R;

/* renamed from: com.hex.wanshiwu.ui.DialogUtil */
/* loaded from: classes2.dex */
public class DialogUtil {

    /* renamed from: com.hex.wanshiwu.ui.DialogUtil$OnEditDialogListener */
    /* loaded from: classes2.dex */
    public interface OnEditDialogListener {
        void cancle();

        void sure(String str);
    }

    /* renamed from: a */
    public static Dialog m14728a(Activity activity, int i, int i2, OnEditDialogListener onEditDialogListener) {
        return m14729a(activity, i, i2, 0, onEditDialogListener);
    }

    /* renamed from: a */
    public static Dialog m14729a(Activity activity, int i, int i2, int i3, final OnEditDialogListener onEditDialogListener) {
        if (activity == null) {
            return null;
        }
        final Dialog dialog = new Dialog(activity, R.style.baseDialogStyle);
        View a = m14726a(activity, R.layout.edit_dialog_layout);
        TextView textView = (TextView) a.findViewById(R.id.tv_content);
        textView.getPaint().setFakeBoldText(true);
        textView.setText(i);
        Button button = (Button) a.findViewById(R.id.btn_set);
        button.getPaint().setFakeBoldText(true);
        if (i3 <= 0) {
            button.setText(R.string.dialog_ok);
        } else {
            button.setText(i3);
        }
        Button button2 = (Button) a.findViewById(R.id.btn_cancel);
        button2.setText(R.string.cancle_text);
        final EditText editText = (EditText) a.findViewById(R.id.dialog_edit_text);
        editText.setHint(i2);
        button2.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.f.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogUtil.m14727a(dialog, onEditDialogListener, view);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.f.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                onEditDialogListener.sure(editText.getText().toString().trim());
            }
        });
        dialog.setContentView(a, new ViewGroup.LayoutParams(-1, -2));
        dialog.show();
        return dialog;
    }

    /* renamed from: a */
    public static /* synthetic */ void m14727a(Dialog dialog, OnEditDialogListener onEditDialogListener, View view) {
        dialog.dismiss();
        onEditDialogListener.cancle();
    }

    /* renamed from: a */
    public static View m14726a(Context context, int i) {
        return LayoutInflater.from(context).inflate(i, (ViewGroup) null);
    }
}
