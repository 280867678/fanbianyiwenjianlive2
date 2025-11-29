package d.e.d.a1;

import a.b.a.h0;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.v4.app.k;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import com.duoduo.dj.App;
import com.shoujiduoduo.dj.R;

/* compiled from: BaseCailingDialog.java */
/* loaded from: classes.dex */
public class a extends k implements DialogInterface.OnKeyListener, View.OnClickListener {
    public static final String KEY_SONG = "SONG";
    protected Button s0;

    protected void D0() {
        E0();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    public void E0() {
        InputMethodManager inputMethodManager = (InputMethodManager) App.d().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.s0.getWindowToken(), 0);
        }
        x0();
    }

    protected int F0() {
        return 0;
    }

    @h0
    public View a(LayoutInflater layoutInflater, @h0 ViewGroup viewGroup, @h0 Bundle bundle) {
        a.super.c(bundle);
        if (!(z0() == null || z0().getWindow() == null)) {
            z0().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        return layoutInflater.inflate(F0(), viewGroup, false);
    }

    public void g0() {
        a.super.g0();
        z0().setOnKeyListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.negativeButton) {
            E0();
        }
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        if (i2 != 0) {
            return false;
        }
        E0();
        return true;
    }

    public void a(View view, @h0 Bundle bundle) {
        a.super.a(view, bundle);
        view.findViewById(R.id.negativeButton).setOnClickListener(this);
    }
}
