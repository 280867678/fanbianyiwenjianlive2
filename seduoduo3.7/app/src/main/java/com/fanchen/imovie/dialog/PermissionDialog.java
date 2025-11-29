package com.fanchen.imovie.dialog;

import android.app.AlertDialog;
import android.content.Context;
import android.view.View;
import com.aiyouni.sdd67.R;

/* loaded from: classes.dex */
public class PermissionDialog extends AlertDialog implements View.OnClickListener {

    /* renamed from: a */
    public View f12805a;

    /* renamed from: b */
    public View.OnClickListener f12806b;

    public PermissionDialog(Context context) {
        super(context);
        m31582a(context);
    }

    /* renamed from: a */
    public final void m31582a(Context context) {
        this.f12805a = View.inflate(context, R.layout.dialog_permission_guide, null);
        setView(this.f12805a, 0, 0, 0, 0);
        this.f12805a.findViewById(R.id.tv_open).setOnClickListener(this);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        dismiss();
        View.OnClickListener onClickListener = this.f12806b;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    /* renamed from: a */
    public PermissionDialog m31581a(View.OnClickListener onClickListener) {
        this.f12806b = onClickListener;
        return this;
    }
}
