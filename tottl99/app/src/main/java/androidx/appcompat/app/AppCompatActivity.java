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
import androidx.appcompat.widget.C0245l0;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.C0422a;
import androidx.core.app.C0437f;
import androidx.core.app.C0448m;
import androidx.fragment.app.FragmentActivity;
import p006b.p007a.p014o.AbstractC0876b;

/* loaded from: classes.dex */
public class AppCompatActivity extends FragmentActivity implements AbstractC0057c, C0448m.AbstractC0449a {

    /* renamed from: r */
    private AbstractC0058d f224r;

    /* renamed from: s */
    private Resources f225s;

    /* renamed from: t0 */
    private boolean m143t0(KeyEvent keyEvent) {
        Window window;
        return Build.VERSION.SDK_INT < 26 && !keyEvent.isCtrlPressed() && !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) && keyEvent.getRepeatCount() == 0 && !KeyEvent.isModifierKey(keyEvent.getKeyCode()) && (window = getWindow()) != null && window.getDecorView() != null && window.getDecorView().dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        mo194m0().mo279d(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(mo194m0().mo281f(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        AbstractC0051a mo195n0 = mo195n0();
        if (getWindow().hasFeature(0)) {
            if (mo195n0 != null && mo195n0.mo225g()) {
                return;
            }
            super.closeOptionsMenu();
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC0051a mo195n0 = mo195n0();
        if (keyCode != 82 || mo195n0 == null || !mo195n0.mo235q(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i) {
        return (T) mo194m0().mo282i(i);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return mo194m0().mo284l();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f225s == null && C0245l0.m1293b()) {
            this.f225s = new C0245l0(this, super.getResources());
        }
        Resources resources = this.f225s;
        return resources == null ? super.getResources() : resources;
    }

    @Override // androidx.appcompat.app.AbstractC0057c
    /* renamed from: h */
    public void mo190h(AbstractC0876b abstractC0876b) {
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        mo194m0().mo287o();
    }

    @Override // androidx.appcompat.app.AbstractC0057c
    /* renamed from: j */
    public void mo192j(AbstractC0876b abstractC0876b) {
    }

    @Override // androidx.fragment.app.FragmentActivity
    /* renamed from: l0 */
    public void mo193l0() {
        mo194m0().mo287o();
    }

    /* renamed from: m0 */
    public AbstractC0058d mo194m0() {
        if (this.f224r == null) {
            this.f224r = AbstractC0058d.m202g(this, this);
        }
        return this.f224r;
    }

    /* renamed from: n0 */
    public AbstractC0051a mo195n0() {
        return mo194m0().mo285m();
    }

    /* renamed from: o0 */
    public void mo196o0(C0448m c0448m) {
        c0448m.mo2663c(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f225s != null) {
            this.f225s.updateConfiguration(configuration, super.getResources().getDisplayMetrics());
        }
        mo194m0().mo288p(configuration);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        mo212r0();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        AbstractC0058d mo194m0 = mo194m0();
        mo194m0.mo286n();
        mo194m0.mo289q(bundle);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        mo194m0().mo290r();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (m143t0(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        AbstractC0051a mo195n0 = mo195n0();
        if (menuItem.getItemId() == 16908332 && mo195n0 != null && (mo195n0.mo228j() & 4) != 0) {
            return mo213s0();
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
        mo194m0().mo291s(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        mo194m0().mo292t();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        mo194m0().mo293u(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        mo194m0().mo294v();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        mo194m0().mo295w();
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        mo194m0().mo278F(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        AbstractC0051a mo195n0 = mo195n0();
        if (getWindow().hasFeature(0)) {
            if (mo195n0 != null && mo195n0.mo236r()) {
                return;
            }
            super.openOptionsMenu();
        }
    }

    /* renamed from: p0 */
    public void mo210p0(int i) {
    }

    /* renamed from: q0 */
    public void mo211q0(C0448m c0448m) {
    }

    @Deprecated
    /* renamed from: r0 */
    public void mo212r0() {
    }

    /* renamed from: s0 */
    public boolean mo213s0() {
        Intent mo218t = mo218t();
        if (mo218t != null) {
            if (!mo221w0(mo218t)) {
                mo220v0(mo218t);
                return true;
            }
            C0448m m2452e = C0448m.m2452e(this);
            mo196o0(m2452e);
            mo211q0(m2452e);
            m2452e.mo2665f();
            try {
                C0422a.m2378k(this);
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
        mo194m0().mo273A(i);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        mo194m0().mo274B(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        mo194m0().mo275C(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        mo194m0().mo277E(i);
    }

    @Override // androidx.core.app.C0448m.AbstractC0449a
    /* renamed from: t */
    public Intent mo218t() {
        return C0437f.m2402a(this);
    }

    /* renamed from: u0 */
    public void mo219u0(Toolbar toolbar) {
        mo194m0().mo276D(toolbar);
    }

    /* renamed from: v0 */
    public void mo220v0(Intent intent) {
        C0437f.m2406e(this, intent);
    }

    /* renamed from: w0 */
    public boolean mo221w0(Intent intent) {
        return C0437f.m2407f(this, intent);
    }

    @Override // androidx.appcompat.app.AbstractC0057c
    /* renamed from: y */
    public AbstractC0876b mo222y(AbstractC0876b.AbstractC0877a abstractC0877a) {
        return null;
    }
}
