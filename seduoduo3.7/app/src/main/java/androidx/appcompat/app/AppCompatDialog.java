package androidx.appcompat.app;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import androidx.appcompat.C0072R;
import androidx.appcompat.view.ActionMode;
import androidx.core.view.KeyEventDispatcher;

/* loaded from: classes.dex */
public class AppCompatDialog extends Dialog implements AppCompatCallback {

    /* renamed from: a */
    public AppCompatDelegate f324a;

    /* renamed from: b */
    public final KeyEventDispatcher.Component f325b = new KeyEventDispatcher.Component() { // from class: androidx.appcompat.app.AppCompatDialog.1
        @Override // androidx.core.view.KeyEventDispatcher.Component
        public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDialog.this.m42563a(keyEvent);
        }
    };

    public AppCompatDialog(Context context, int i) {
        super(context, m42564a(context, i));
        AppCompatDelegate a = m42566a();
        a.mo42615e(m42564a(context, i));
        a.mo42654a((Bundle) null);
    }

    /* renamed from: a */
    public boolean m42565a(int i) {
        return m42566a().mo42636b(i);
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m42566a().mo42650a(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        m42566a().mo42605j();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return KeyEventDispatcher.m39727a(this.f325b, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    @Nullable
    public <T extends View> T findViewById(@IdRes int i) {
        return (T) m42566a().mo42663a(i);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        m42566a().mo42607i();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        m42566a().mo42609h();
        super.onCreate(bundle);
        m42566a().mo42654a(bundle);
    }

    @Override // android.app.Dialog
    public void onStop() {
        super.onStop();
        m42566a().mo42600m();
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    public void onSupportActionModeFinished(ActionMode actionMode) {
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    public void onSupportActionModeStarted(ActionMode actionMode) {
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    @Nullable
    public ActionMode onWindowStartingSupportActionMode(ActionMode.Callback callback) {
        return null;
    }

    @Override // android.app.Dialog
    public void setContentView(@LayoutRes int i) {
        m42566a().mo42624c(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m42566a().mo42638a(charSequence);
    }

    /* renamed from: a */
    public AppCompatDelegate m42566a() {
        if (this.f324a == null) {
            this.f324a = AppCompatDelegate.m42678a(this, this);
        }
        return this.f324a;
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        m42566a().mo42651a(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m42566a().mo42630b(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        m42566a().mo42638a(getContext().getString(i));
    }

    /* renamed from: a */
    public static int m42564a(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C0072R.attr.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: a */
    public boolean m42563a(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }
}
