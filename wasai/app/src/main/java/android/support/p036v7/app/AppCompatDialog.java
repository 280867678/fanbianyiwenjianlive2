package android.support.p036v7.app;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.support.p025v4.view.KeyEventDispatcher;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.view.ActionMode;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: android.support.v7.app.g */
/* loaded from: classes.dex */
public class AppCompatDialog extends Dialog implements AppCompatCallback {

    /* renamed from: a */
    private AppCompatDelegate f2867a;

    /* renamed from: b */
    private final KeyEventDispatcher.AbstractC0485a f2868b = new KeyEventDispatcher.AbstractC0485a() { // from class: android.support.v7.app.g.1
        @Override // android.support.p025v4.view.KeyEventDispatcher.AbstractC0485a
        public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDialog.this.m23246a(keyEvent);
        }
    };

    @Override // android.support.p036v7.app.AppCompatCallback
    public void onSupportActionModeFinished(ActionMode bVar) {
    }

    @Override // android.support.p036v7.app.AppCompatCallback
    public void onSupportActionModeStarted(ActionMode bVar) {
    }

    @Override // android.support.p036v7.app.AppCompatCallback
    public ActionMode onWindowStartingSupportActionMode(ActionMode.AbstractC0592a aVar) {
        return null;
    }

    public AppCompatDialog(Context context, int i) {
        super(context, m23247a(context, i));
        m23245b().mo23323a((Bundle) null);
        m23245b().mo23279j();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        m23245b().mo23281i();
        super.onCreate(bundle);
        m23245b().mo23323a(bundle);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        m23245b().mo23306b(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        m23245b().mo23313a(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m23245b().mo23312a(view, layoutParams);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i) {
        return (T) m23245b().mo23328a(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m23245b().mo23308a(charSequence);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        m23245b().mo23308a(getContext().getString(i));
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m23245b().mo23299b(view, layoutParams);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        m23245b().mo23293d();
    }

    /* renamed from: a */
    public boolean m23248a(int i) {
        return m23245b().mo23297c(i);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        m23245b().mo23287f();
    }

    /* renamed from: b */
    public AppCompatDelegate m23245b() {
        if (this.f2867a == null) {
            this.f2867a = AppCompatDelegate.m23333a(this, this);
        }
        return this.f2867a;
    }

    /* renamed from: a */
    private static int m23247a(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C0512a.C0513a.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: a */
    boolean m23246a(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return KeyEventDispatcher.m23747a(this.f2868b, getWindow().getDecorView(), this, keyEvent);
    }
}
