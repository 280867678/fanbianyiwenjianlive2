package tencent.p302j;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.qq.ssw6.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import tencent.p147e0.ActivityCompat;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p179f0.ContextCompat;
import tencent.p426n.ActionMode;
import tencent.p488p.VectorEnabledTintResources;
import tencent.p643u.C5537c;
import tencent.p768y0.ActivityC6903p;

/* compiled from: AppCompatActivity.java */
/* renamed from: tencent.j.f */
/* loaded from: classes.dex */
public class ActivityC2501f extends ActivityC6903p implements AppCompatCallback {

    /* renamed from: m */
    public AppCompatDelegate f11007m;

    public ActivityC2501f() {
        this.f43d.f11151b.m7956b("androidx:appcompat", new AppCompatActivity(this));
        m12550m(new C2500e(this));
    }

    /* renamed from: o */
    private void m8058o() {
        getWindow().getDecorView().setTag(R.id.view_tree_lifecycle_owner, this);
        getWindow().getDecorView().setTag(R.id.view_tree_view_model_store_owner, this);
        getWindow().getDecorView().setTag(R.id.view_tree_saved_state_registry_owner, this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m8058o();
        m8057u().mo8026c(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(m8057u().mo8025d(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        ActionBar v = m8056v();
        if (!getWindow().hasFeature(0)) {
            return;
        }
        if (v == null || !v.mo7982a()) {
            super.closeOptionsMenu();
        }
    }

    @Override // tencent.p302j.AppCompatCallback
    /* renamed from: d */
    public void mo7993d(ActionMode aVar) {
    }

    @Override // tencent.p147e0.ActivityC1683e, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ActionBar v = m8056v();
        if (keyCode != 82 || v == null || !v.mo7979k(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // tencent.p302j.AppCompatCallback
    /* renamed from: f */
    public void mo7992f(ActionMode aVar) {
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i) {
        return (T) m8057u().mo8024e(i);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return m8057u().mo8022g();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        int i = VectorEnabledTintResources.f16761a;
        return super.getResources();
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        m8057u().mo8019j();
    }

    @Override // tencent.p302j.AppCompatCallback
    /* renamed from: k */
    public ActionMode mo7991k(ActionMode.AbstractC3324a aVar) {
        return null;
    }

    @Override // tencent.p768y0.ActivityC6903p, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m8057u().mo8018k(configuration);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
    }

    @Override // tencent.p768y0.ActivityC6903p, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m8057u().mo8016m();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    @Override // tencent.p768y0.ActivityC6903p, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        Intent l;
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        ActionBar v = m8056v();
        if (!(menuItem.getItemId() != 16908332 || v == null || (v.mo7972d() & 4) == 0 || (l = AppOpsManagerCompat.m8996l(this)) == null)) {
            if (shouldUpRecreateTask(l)) {
                ArrayList arrayList = new ArrayList();
                Intent w = m8055w();
                if (w == null) {
                    w = AppOpsManagerCompat.m8996l(this);
                }
                if (w != null) {
                    ComponentName component = w.getComponent();
                    if (component == null) {
                        component = w.resolveActivity(getPackageManager());
                    }
                    int size = arrayList.size();
                    try {
                        Intent m = AppOpsManagerCompat.m8995m(this, component);
                        while (m != null) {
                            arrayList.add(size, m);
                            m = AppOpsManagerCompat.m8995m(this, m.getComponent());
                        }
                        arrayList.add(w);
                    } catch (PackageManager.NameNotFoundException e) {
                        Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                        throw new IllegalArgumentException(e);
                    }
                }
                m8053y();
                if (!arrayList.isEmpty()) {
                    Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
                    intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                    Object obj = ContextCompat.f8603a;
                    startActivities(intentArr, null);
                    try {
                        int i2 = ActivityCompat.f8110b;
                        finishAffinity();
                        return true;
                    } catch (IllegalStateException unused) {
                        finish();
                        return true;
                    }
                } else {
                    throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
                }
            } else {
                navigateUpTo(l);
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    @Override // tencent.p768y0.ActivityC6903p, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        m8057u().mo8015n(bundle);
    }

    @Override // tencent.p768y0.ActivityC6903p, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        m8057u().mo8014o();
    }

    @Override // tencent.p768y0.ActivityC6903p, android.app.Activity
    public void onStart() {
        super.onStart();
        m8057u().mo8012q();
    }

    @Override // tencent.p768y0.ActivityC6903p, android.app.Activity
    public void onStop() {
        super.onStop();
        m8057u().mo8011r();
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        m8057u().mo8004z(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        ActionBar v = m8056v();
        if (!getWindow().hasFeature(0)) {
            return;
        }
        if (v == null || !v.mo7978l()) {
            super.openOptionsMenu();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        m8058o();
        m8057u().mo8009u(i);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        m8057u().mo8005y(i);
    }

    @Override // tencent.p768y0.ActivityC6903p
    /* renamed from: t */
    public void mo889t() {
        m8057u().mo8019j();
    }

    /* renamed from: u */
    public AppCompatDelegate m8057u() {
        if (this.f11007m == null) {
            C5537c<WeakReference<AppCompatDelegate>> cVar = AppCompatDelegate.f11008a;
            this.f11007m = new AppCompatDelegateImpl(this, null, this, this);
        }
        return this.f11007m;
    }

    /* renamed from: v */
    public ActionBar m8056v() {
        return m8057u().mo8021h();
    }

    /* renamed from: w */
    public Intent m8055w() {
        return AppOpsManagerCompat.m8996l(this);
    }

    /* renamed from: x */
    public void m8054x() {
    }

    /* renamed from: y */
    public void m8053y() {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        m8058o();
        m8057u().mo8008v(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m8058o();
        m8057u().mo8007w(view, layoutParams);
    }
}
