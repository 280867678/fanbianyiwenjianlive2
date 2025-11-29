package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.C0256l0;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.C0433a;
import androidx.core.app.C0448f;
import androidx.core.app.C0459m;
import androidx.fragment.app.FragmentActivity;
import p006b.p007a.p014o.AbstractC0902b;

/* loaded from: classes.dex */
public class AppCompatActivity extends FragmentActivity implements AbstractC0067c, C0459m.AbstractC0460a {

    /* renamed from: r */
    private AbstractC0068d f224r;

    /* renamed from: s */
    private Resources f225s;

    /* renamed from: D0 */
    private boolean m27481D0(KeyEvent keyEvent) {
        Window window;
        return Build.VERSION.SDK_INT < 26 && !keyEvent.isCtrlPressed() && !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) && keyEvent.getRepeatCount() == 0 && !KeyEvent.isModifierKey(keyEvent.getKeyCode()) && (window = getWindow()) != null && window.getDecorView() != null && window.getDecorView().dispatchKeyShortcutEvent(keyEvent);
    }

    /* renamed from: A0 */
    public void m27484A0(C0459m c0459m) {
    }

    @Deprecated
    /* renamed from: B0 */
    public void m27483B0() {
    }

    /* renamed from: C0 */
    public boolean m27482C0() {
        Intent mo25688x = mo25688x();
        if (mo25688x != null) {
            if (!m27478G0(mo25688x)) {
                m27479F0(mo25688x);
                return true;
            }
            C0459m m25691e = C0459m.m25691e(this);
            m27475y0(m25691e);
            m27484A0(m25691e);
            m25691e.m25690f();
            try {
                C0433a.m25767k(this);
                return true;
            } catch (IllegalStateException unused) {
                finish();
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC0067c
    /* renamed from: E */
    public AbstractC0902b mo27346E(AbstractC0902b.AbstractC0903a abstractC0903a) {
        return null;
    }

    /* renamed from: E0 */
    public void m27480E0(Toolbar toolbar) {
        m27477w0().mo27439D(toolbar);
    }

    /* renamed from: F0 */
    public void m27479F0(Intent intent) {
        C0448f.m25740e(this, intent);
    }

    /* renamed from: G0 */
    public boolean m27478G0(Intent intent) {
        return C0448f.m25739f(this, intent);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m27477w0().mo27402d(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(m27477w0().mo27399f(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        AbstractC0061a m27476x0 = m27476x0();
        if (getWindow().hasFeature(0)) {
            if (m27476x0 != null && m27476x0.mo27315g()) {
                return;
            }
            super.closeOptionsMenu();
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC0061a m27476x0 = m27476x0();
        if (keyCode != 82 || m27476x0 == null || !m27476x0.mo27312q(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i) {
        return (T) m27477w0().mo27395i(i);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return m27477w0().mo27390l();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f225s == null && C0256l0.m26682b()) {
            this.f225s = new C0256l0(this, super.getResources());
        }
        Resources resources = this.f225s;
        return resources == null ? super.getResources() : resources;
    }

    @Override // androidx.appcompat.app.AbstractC0067c
    /* renamed from: i */
    public void mo27341i(AbstractC0902b abstractC0902b) {
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        m27477w0().mo27384o();
    }

    @Override // androidx.appcompat.app.AbstractC0067c
    /* renamed from: k */
    public void mo27340k(AbstractC0902b abstractC0902b) {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f225s != null) {
            this.f225s.updateConfiguration(configuration, super.getResources().getDisplayMetrics());
        }
        m27477w0().mo27382p(configuration);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        m27483B0();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        AbstractC0068d m27477w0 = m27477w0();
        m27477w0.mo27386n();
        m27477w0.mo27380q(bundle);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m27477w0().mo27378r();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (m27481D0(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        AbstractC0061a m27476x0 = m27476x0();
        if (menuItem.getItemId() == 16908332 && m27476x0 != null && (m27476x0.mo27282j() & 4) != 0) {
            return m27482C0();
        }
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        m27477w0().mo27376s(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        m27477w0().mo27374t();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        m27477w0().mo27372u(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        m27477w0().mo27370v();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        m27477w0().mo27368w();
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        m27477w0().mo27435F(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        AbstractC0061a m27476x0 = m27476x0();
        if (getWindow().hasFeature(0)) {
            if (m27476x0 != null && m27476x0.mo27311r()) {
                return;
            }
            super.openOptionsMenu();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        m27477w0().mo27445A(i);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        m27477w0().mo27443B(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m27477w0().mo27441C(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        m27477w0().mo27437E(i);
    }

    @Override // androidx.fragment.app.FragmentActivity
    /* renamed from: v0 */
    public void mo25361v0() {
        m27477w0().mo27384o();
    }

    /* renamed from: w0 */
    public AbstractC0068d m27477w0() {
        if (this.f224r == null) {
            this.f224r = AbstractC0068d.m27450g(this, this);
        }
        return this.f224r;
    }

    @Override // androidx.core.app.C0459m.AbstractC0460a
    /* renamed from: x */
    public Intent mo25688x() {
        return C0448f.m25744a(this);
    }

    /* renamed from: x0 */
    public AbstractC0061a m27476x0() {
        return m27477w0().mo27388m();
    }

    /* renamed from: y0 */
    public void m27475y0(C0459m c0459m) {
        c0459m.m25693c(this);
    }

    /* renamed from: z0 */
    public void m27474z0(int i) {
    }
}
