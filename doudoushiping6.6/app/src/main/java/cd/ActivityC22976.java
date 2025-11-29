package cd;

import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.support.p019v4.app.ActivityCompat;
import android.support.p019v4.app.FragmentActivity;
import android.support.p019v4.app.NavUtils;
import android.support.p019v4.app.TaskStackBuilder;
import android.support.p022v7.app.ActionBar;
import android.support.p022v7.widget.Toolbar;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

/* renamed from: cd.̗̙̗̙̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class ActivityC22976 extends FragmentActivity implements TaskStackBuilder.SupportParentable, AbstractC22946, AbstractC22982 {
    private Resources mResources;

    /* renamed from: ̖̗̖̖̗̗  reason: not valid java name and contains not printable characters */
    private int f69694 = 0;

    /* renamed from: ̙̗̖̖̙̗  reason: not valid java name and contains not printable characters */
    private AbstractC22981 f69695;

    @Override // cd.AbstractC22982
    @AbstractC22926
    /* renamed from: ̖ */
    public AbstractC22849 mo68724(@AbstractC22905 AbstractC22848 r1) {
        return null;
    }

    /* renamed from: ̖ */
    public void m68766(@AbstractC22905 TaskStackBuilder taskStackBuilder) {
    }

    @Override // cd.AbstractC22982
    @AbstractC22416
    /* renamed from: ̖ */
    public void mo68723(@AbstractC22905 AbstractC22849 r1) {
    }

    @Override // cd.AbstractC22982
    @AbstractC22416
    /* renamed from: ̗ */
    public void mo68722(@AbstractC22905 AbstractC22849 r1) {
    }

    @Deprecated
    /* renamed from: ̗̙̖  reason: not valid java name and contains not printable characters */
    public void m73424(boolean z) {
    }

    @Deprecated
    /* renamed from: ̗̙̗  reason: not valid java name and contains not printable characters */
    public void m73425(boolean z) {
    }

    @Deprecated
    /* renamed from: ̗̙̙  reason: not valid java name and contains not printable characters */
    public void m73426(boolean z) {
    }

    @Deprecated
    /* renamed from: ̙̖̙̗  reason: not valid java name and contains not printable characters */
    public void m73427(int i) {
    }

    @Deprecated
    /* renamed from: ̙̙̖̖̖  reason: not valid java name and contains not printable characters */
    public void m73428() {
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC22926 Bundle bundle) {
        AbstractC22981 r0 = m73420();
        r0.m73447();
        r0.onCreate(bundle);
        if (r0.mo73383() && this.f69694 != 0) {
            if (Build.VERSION.SDK_INT >= 23) {
                onApplyThemeResource(getTheme(), this.f69694, false);
            } else {
                setTheme(this.f69694);
            }
        }
        super.onCreate(bundle);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(@AbstractC22958 int i) {
        super.setTheme(i);
        this.f69694 = i;
    }

    @Override // android.app.Activity
    protected void onPostCreate(@AbstractC22926 Bundle bundle) {
        super.onPostCreate(bundle);
        m73420().onPostCreate(bundle);
    }

    @AbstractC22926
    /* renamed from: ̖̙̙̖̖  reason: not valid java name and contains not printable characters */
    public ActionBar m73422() {
        return m73420().mo73384();
    }

    /* renamed from: ̗ */
    public void m68762(@AbstractC22926 Toolbar toolbar) {
        m73420().m68727(toolbar);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return m73420().getMenuInflater();
    }

    @Override // android.app.Activity
    public void setContentView(@AbstractC22650 int i) {
        m73420().setContentView(i);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        m73420().setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m73420().setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m73420().addContentView(view, layoutParams);
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m73420().onConfigurationChanged(configuration);
        if (this.mResources != null) {
            this.mResources.updateConfiguration(configuration, super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        m73420().onPostResume();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        m73420().onStart();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        m73420().onStop();
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(@AbstractC22559 int i) {
        return (T) m73420().findViewById(i);
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        ActionBar actionBar = m73422();
        if (menuItem.getItemId() != 16908332 || actionBar == null || (actionBar.getDisplayOptions() & 4) == 0) {
            return false;
        }
        return m73421();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m73420().onDestroy();
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        m73420().setTitle(charSequence);
    }

    /* renamed from: ̖̙̙̙  reason: not valid java name and contains not printable characters */
    public boolean m73423(int i) {
        return m73420().requestWindowFeature(i);
    }

    @Override // android.support.p019v4.app.FragmentActivity
    public void supportInvalidateOptionsMenu() {
        m73420().invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        m73420().invalidateOptionsMenu();
    }

    @AbstractC22926
    /* renamed from: ̗̙ */
    public AbstractC22849 m68761(@AbstractC22905 AbstractC22848 r2) {
        return m73420().m68725(r2);
    }

    /* renamed from: ̗ */
    public void m68763(@AbstractC22905 TaskStackBuilder taskStackBuilder) {
        taskStackBuilder.addParentStack(this);
    }

    /* renamed from: ̖̙̗̙̖  reason: not valid java name and contains not printable characters */
    public boolean m73421() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            return false;
        }
        if (m68764(supportParentActivityIntent)) {
            TaskStackBuilder create = TaskStackBuilder.create(this);
            m68763(create);
            m68766(create);
            create.startActivities();
            try {
                ActivityCompat.finishAffinity(this);
                return true;
            } catch (IllegalStateException unused) {
                finish();
                return true;
            }
        } else {
            m68767(supportParentActivityIntent);
            return true;
        }
    }

    @Override // android.support.p019v4.app.TaskStackBuilder.SupportParentable
    @AbstractC22926
    public Intent getSupportParentActivityIntent() {
        return NavUtils.getParentActivityIntent(this);
    }

    /* renamed from: ̗ */
    public boolean m68764(@AbstractC22905 Intent intent) {
        return NavUtils.shouldUpRecreateTask(this, intent);
    }

    /* renamed from: ̖ */
    public void m68767(@AbstractC22905 Intent intent) {
        NavUtils.navigateUpTo(this, intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        m73428();
    }

    @Override // cd.AbstractC22946
    @AbstractC22926
    /* renamed from: ̙̖̖̙̖ */
    public AbstractC22947 mo73417() {
        return m73420().mo73386();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        m73420().onSaveInstanceState(bundle);
    }

    @AbstractC22905
    /* renamed from: ̖̖̙̙̖  reason: not valid java name and contains not printable characters */
    public AbstractC22981 m73420() {
        if (this.f69695 == null) {
            this.f69695 = AbstractC22981.m68730(this, this);
        }
        return this.f69695;
    }

    @Override // android.support.p019v4.app.SupportActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ActionBar actionBar = m73422();
        if (keyCode != 82 || actionBar == null || !actionBar.̗(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.mResources == null && C22579.m72959()) {
            this.mResources = new C22579(this, super.getResources());
        }
        Resources resources = this.mResources;
        return resources == null ? super.getResources() : resources;
    }

    /* renamed from: ̗ */
    private boolean m68765(int i, KeyEvent keyEvent) {
        Window window;
        return Build.VERSION.SDK_INT < 26 && !keyEvent.isCtrlPressed() && !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) && keyEvent.getRepeatCount() == 0 && !KeyEvent.isModifierKey(keyEvent.getKeyCode()) && (window = getWindow()) != null && window.getDecorView() != null && window.getDecorView().dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (m68765(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        ActionBar actionBar = m73422();
        if (!getWindow().hasFeature(0)) {
            return;
        }
        if (actionBar == null || !actionBar.̖̙̖̗̖()) {
            super.openOptionsMenu();
        }
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        ActionBar actionBar = m73422();
        if (!getWindow().hasFeature(0)) {
            return;
        }
        if (actionBar == null || !actionBar.̙̙̖̖̙()) {
            super.closeOptionsMenu();
        }
    }
}
