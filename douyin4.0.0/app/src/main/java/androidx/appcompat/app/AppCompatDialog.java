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
    private AppCompatDelegate f342a;

    /* renamed from: b */
    private final KeyEventDispatcher.AbstractC0640a f343b;

    @Override // androidx.appcompat.app.AppCompatCallback
    public void onSupportActionModeFinished(ActionMode bVar) {
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    public void onSupportActionModeStarted(ActionMode bVar) {
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    @Nullable
    public ActionMode onWindowStartingSupportActionMode(ActionMode.AbstractC0141a aVar) {
        return null;
    }

    public AppCompatDialog(Context context) {
        this(context, 0);
    }

    public AppCompatDialog(Context context, int i) {
        super(context, m43585a(context, i));
        this.f343b = new KeyEventDispatcher.AbstractC0640a() { // from class: androidx.appcompat.app.e.1
            @Override // androidx.core.view.KeyEventDispatcher.AbstractC0640a
            public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return AppCompatDialog.this.m43584a(keyEvent);
            }
        };
        AppCompatDelegate c = m43582c();
        c.mo43771a(m43585a(context, i));
        c.mo43762a((Bundle) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AppCompatDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.f343b = new KeyEventDispatcher.AbstractC0640a() { // from class: androidx.appcompat.app.e.1
            @Override // androidx.core.view.KeyEventDispatcher.AbstractC0640a
            public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return AppCompatDialog.this.m43584a(keyEvent);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        m43582c().mo43712i();
        super.onCreate(bundle);
        m43582c().mo43762a(bundle);
    }

    /* renamed from: b */
    public ActionBar m43583b() {
        return m43582c().mo43772a();
    }

    @Override // android.app.Dialog
    public void setContentView(@LayoutRes int i) {
        m43582c().mo43731c(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        m43582c().mo43759a(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m43582c().mo43758a(view, layoutParams);
    }

    @Override // android.app.Dialog
    @Nullable
    public <T extends View> T findViewById(@IdRes int i) {
        return (T) m43582c().mo43743b(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m43582c().mo43746a(charSequence);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        m43582c().mo43746a(getContext().getString(i));
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m43582c().mo43737b(view, layoutParams);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        m43582c().mo43725d();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        m43582c().mo43715g();
    }

    /* renamed from: e */
    public boolean m43581e(int i) {
        return m43582c().mo43724d(i);
    }

    @Override // android.app.Dialog
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void invalidateOptionsMenu() {
        m43582c().mo43717f();
    }

    /* renamed from: c */
    public AppCompatDelegate m43582c() {
        if (this.f342a == null) {
            this.f342a = AppCompatDelegate.m43792a(this, this);
        }
        return this.f342a;
    }

    /* renamed from: a */
    private static int m43585a(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C0060R.attr.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: a */
    boolean m43584a(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return KeyEventDispatcher.m38397a(this.f343b, getWindow().getDecorView(), this, keyEvent);
    }
}
