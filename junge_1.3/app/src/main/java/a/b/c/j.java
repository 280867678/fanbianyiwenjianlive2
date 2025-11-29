package a.b.c;

import a.b.c.c;
import a.b.h.a;
import a.b.i.c1;
import a.h.b.b;
import a.h.b.g;
import a.l.a.e;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class j extends e implements k, c.b {
    public l o;

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q().c(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        q().d(context);
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        a r = r();
        if (!getWindow().hasFeature(0)) {
            return;
        }
        if (r == null || !r.a()) {
            super.closeOptionsMenu();
        }
    }

    @Override // a.h.b.h, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        a r = r();
        if (keyCode != 82 || r == null || !r.j(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // a.b.c.k
    public void f(a aVar) {
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i) {
        return (T) q().e(i);
    }

    @Override // a.b.c.c.b
    public c.a g() {
        return q().f();
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return q().h();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        int i = c1.f328a;
        return super.getResources();
    }

    @Override // a.b.c.k
    public void i(a aVar) {
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        q().k();
    }

    @Override // a.b.c.k
    public a j(a.AbstractC0005a aVar) {
        return null;
    }

    @Override // a.l.a.e, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        q().l(configuration);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
    }

    @Override // a.l.a.e, androidx.activity.ComponentActivity, a.h.b.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        l q = q();
        q.j();
        q.m(bundle);
        super.onCreate(bundle);
    }

    @Override // a.l.a.e, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        q().n();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (v(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // a.l.a.e, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        Intent x;
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        a r = r();
        if (menuItem.getItemId() != 16908332 || r == null || (r.d() & 4) == 0 || (x = g.x(this)) == null) {
            return false;
        }
        if (shouldUpRecreateTask(x)) {
            ArrayList arrayList = new ArrayList();
            Intent s = s();
            if (s == null) {
                s = g.x(this);
            }
            if (s != null) {
                ComponentName component = s.getComponent();
                if (component == null) {
                    component = s.resolveActivity(getPackageManager());
                }
                int size = arrayList.size();
                while (true) {
                    try {
                        Intent y = g.y(this, component);
                        if (y == null) {
                            break;
                        }
                        arrayList.add(size, y);
                        component = y.getComponent();
                    } catch (PackageManager.NameNotFoundException e2) {
                        Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                        throw new IllegalArgumentException(e2);
                    }
                }
                arrayList.add(s);
            }
            u();
            if (!arrayList.isEmpty()) {
                Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
                intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                Object obj = a.h.c.a.f770a;
                startActivities(intentArr, null);
                try {
                    int i2 = b.f743b;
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
            navigateUpTo(x);
            return true;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    @Override // a.l.a.e, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        q().o(bundle);
    }

    @Override // a.l.a.e, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        q().p();
    }

    @Override // a.l.a.e, androidx.activity.ComponentActivity, a.h.b.h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        q().q(bundle);
    }

    @Override // a.l.a.e, android.app.Activity
    public void onStart() {
        super.onStart();
        q().r();
    }

    @Override // a.l.a.e, android.app.Activity
    public void onStop() {
        super.onStop();
        q().s();
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        q().A(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        a r = r();
        if (!getWindow().hasFeature(0)) {
            return;
        }
        if (r == null || !r.k()) {
            super.openOptionsMenu();
        }
    }

    @Override // a.l.a.e
    public void p() {
        q().k();
    }

    public l q() {
        if (this.o == null) {
            a.e.c<WeakReference<l>> cVar = l.f42b;
            this.o = new m(this, null, this, this);
        }
        return this.o;
    }

    public a r() {
        return q().i();
    }

    public Intent s() {
        return g.x(this);
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        q().v(i);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        q().w(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q().x(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        q().z(i);
    }

    public void t() {
    }

    public void u() {
    }

    public final boolean v(KeyEvent keyEvent) {
        Window window;
        return Build.VERSION.SDK_INT < 26 && !keyEvent.isCtrlPressed() && !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) && keyEvent.getRepeatCount() == 0 && !KeyEvent.isModifierKey(keyEvent.getKeyCode()) && (window = getWindow()) != null && window.getDecorView() != null && window.getDecorView().dispatchKeyShortcutEvent(keyEvent);
    }

    public void w(Toolbar toolbar) {
        q().y(toolbar);
    }
}
