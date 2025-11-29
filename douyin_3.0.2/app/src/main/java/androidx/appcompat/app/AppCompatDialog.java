package androidx.appcompat.app;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;
import androidx.appcompat.view.ActionMode;
import androidx.core.view.KeyEventDispatcher;

/* renamed from: androidx.appcompat.app.e */
/* loaded from: classes.dex */
public class AppCompatDialog extends Dialog implements AppCompatCallback {

    /* renamed from: a */
    private AppCompatDelegate f345a;

    /* renamed from: b */
    private final KeyEventDispatcher.AbstractC0506a f346b;

    @Override // androidx.appcompat.app.AppCompatCallback
    public void onSupportActionModeFinished(ActionMode bVar) {
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    public void onSupportActionModeStarted(ActionMode bVar) {
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    @Nullable
    public ActionMode onWindowStartingSupportActionMode(ActionMode.AbstractC0137a aVar) {
        return null;
    }

    public AppCompatDialog(Context context) {
        this(context, 0);
    }

    public AppCompatDialog(Context context, int i) {
        super(context, m38660a(context, i));
        this.f346b = new KeyEventDispatcher.AbstractC0506a() { // from class: androidx.appcompat.app.e.1
            @Override // androidx.core.view.KeyEventDispatcher.AbstractC0506a
            public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return AppCompatDialog.this.m38659a(keyEvent);
            }
        };
        AppCompatDelegate c = m38657c();
        c.mo38838a(m38660a(context, i));
        c.mo38832a((Bundle) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AppCompatDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.f346b = new KeyEventDispatcher.AbstractC0506a() { // from class: androidx.appcompat.app.e.1
            @Override // androidx.core.view.KeyEventDispatcher.AbstractC0506a
            public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return AppCompatDialog.this.m38659a(keyEvent);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        m38657c().mo38786i();
        super.onCreate(bundle);
        m38657c().mo38832a(bundle);
    }

    /* renamed from: b */
    public ActionBar m38658b() {
        return m38657c().mo38839a();
    }

    @Override // android.app.Dialog
    public void setContentView(@LayoutRes int i) {
        m38657c().mo38803c(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        m38657c().mo38829a(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m38657c().mo38828a(view, layoutParams);
    }

    @Override // android.app.Dialog
    @Nullable
    public <T extends View> T findViewById(@IdRes int i) {
        return (T) m38657c().mo38813b(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m38657c().mo38816a(charSequence);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        m38657c().mo38816a(getContext().getString(i));
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m38657c().mo38809b(view, layoutParams);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        m38657c().mo38797d();
    }

    /* renamed from: e */
    public boolean m38656e(int i) {
        return m38657c().mo38796d(i);
    }

    @Override // android.app.Dialog
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void invalidateOptionsMenu() {
        m38657c().mo38791f();
    }

    /* renamed from: c */
    public AppCompatDelegate m38657c() {
        if (this.f345a == null) {
            this.f345a = AppCompatDelegate.m38859a(this, this);
        }
        return this.f345a;
    }

    /* renamed from: a */
    private static int m38660a(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C0060R.attr.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: a */
    boolean m38659a(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return KeyEventDispatcher.m34693a(this.f346b, getWindow().getDecorView(), this, keyEvent);
    }
}
