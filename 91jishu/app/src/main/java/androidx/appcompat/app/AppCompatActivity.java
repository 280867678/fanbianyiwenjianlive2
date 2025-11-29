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
import p006b.p007a.p014o.AbstractC0894b;

/* loaded from: classes.dex */
public class AppCompatActivity extends FragmentActivity implements AbstractC0067c, C0459m.AbstractC0460a {

    /* renamed from: r */
    private AbstractC0068d f224r;

    /* renamed from: s */
    private Resources f225s;

    /* renamed from: t0 */
    private boolean m26442t0(KeyEvent keyEvent) {
        Window window;
        return Build.VERSION.SDK_INT < 26 && !keyEvent.isCtrlPressed() && !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) && keyEvent.getRepeatCount() == 0 && !KeyEvent.isModifierKey(keyEvent.getKeyCode()) && (window = getWindow()) != null && window.getDecorView() != null && window.getDecorView().dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m26449m0().mo26367d(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(m26449m0().mo26364f(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        AbstractC0061a m26448n0 = m26448n0();
        if (getWindow().hasFeature(0)) {
            if (m26448n0 != null && m26448n0.mo26280g()) {
                return;
            }
            super.closeOptionsMenu();
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC0061a m26448n0 = m26448n0();
        if (keyCode != 82 || m26448n0 == null || !m26448n0.mo26277q(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i) {
        return (T) m26449m0().mo26360i(i);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return m26449m0().mo26355l();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f225s == null && C0256l0.m25647b()) {
            this.f225s = new C0256l0(this, super.getResources());
        }
        Resources resources = this.f225s;
        return resources == null ? super.getResources() : resources;
    }

    @Override // androidx.appcompat.app.AbstractC0067c
    /* renamed from: h */
    public void mo26307h(AbstractC0894b abstractC0894b) {
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        m26449m0().mo26349o();
    }

    @Override // androidx.appcompat.app.AbstractC0067c
    /* renamed from: j */
    public void mo26306j(AbstractC0894b abstractC0894b) {
    }

    @Override // androidx.fragment.app.FragmentActivity
    /* renamed from: l0 */
    public void mo24326l0() {
        m26449m0().mo26349o();
    }

    /* renamed from: m0 */
    public AbstractC0068d m26449m0() {
        if (this.f224r == null) {
            this.f224r = AbstractC0068d.m26415g(this, this);
        }
        return this.f224r;
    }

    /* renamed from: n0 */
    public AbstractC0061a m26448n0() {
        return m26449m0().mo26353m();
    }

    /* renamed from: o0 */
    public void m26447o0(C0459m c0459m) {
        c0459m.m24658c(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f225s != null) {
            this.f225s.updateConfiguration(configuration, super.getResources().getDisplayMetrics());
        }
        m26449m0().mo26347p(configuration);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        m26444r0();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        AbstractC0068d m26449m0 = m26449m0();
        m26449m0.mo26351n();
        m26449m0.mo26345q(bundle);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m26449m0().mo26343r();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (m26442t0(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        AbstractC0061a m26448n0 = m26448n0();
        if (menuItem.getItemId() == 16908332 && m26448n0 != null && (m26448n0.mo26247j() & 4) != 0) {
            return m26443s0();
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
        m26449m0().mo26341s(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        m26449m0().mo26339t();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        m26449m0().mo26337u(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        m26449m0().mo26335v();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        m26449m0().mo26333w();
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        m26449m0().mo26400F(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        AbstractC0061a m26448n0 = m26448n0();
        if (getWindow().hasFeature(0)) {
            if (m26448n0 != null && m26448n0.mo26276r()) {
                return;
            }
            super.openOptionsMenu();
        }
    }

    /* renamed from: p0 */
    public void m26446p0(int i) {
    }

    /* renamed from: q0 */
    public void m26445q0(C0459m c0459m) {
    }

    @Deprecated
    /* renamed from: r0 */
    public void m26444r0() {
    }

    /* renamed from: s0 */
    public boolean m26443s0() {
        Intent mo24653t = mo24653t();
        if (mo24653t != null) {
            if (!m26439w0(mo24653t)) {
                m26440v0(mo24653t);
                return true;
            }
            C0459m m24656e = C0459m.m24656e(this);
            m26447o0(m24656e);
            m26445q0(m24656e);
            m24656e.m24655f();
            try {
                C0433a.m24732k(this);
                return true;
            } catch (IllegalStateException unused) {
                finish();
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        m26449m0().mo26410A(i);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        m26449m0().mo26408B(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m26449m0().mo26406C(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        m26449m0().mo26402E(i);
    }

    @Override // androidx.core.app.C0459m.AbstractC0460a
    /* renamed from: t */
    public Intent mo24653t() {
        return C0448f.m24709a(this);
    }

    /* renamed from: u0 */
    public void m26441u0(Toolbar toolbar) {
        m26449m0().mo26404D(toolbar);
    }

    /* renamed from: v0 */
    public void m26440v0(Intent intent) {
        C0448f.m24705e(this, intent);
    }

    /* renamed from: w0 */
    public boolean m26439w0(Intent intent) {
        return C0448f.m24704f(this, intent);
    }

    @Override // androidx.appcompat.app.AbstractC0067c
    /* renamed from: y */
    public AbstractC0894b mo26305y(AbstractC0894b.AbstractC0895a abstractC0895a) {
        return null;
    }
}
