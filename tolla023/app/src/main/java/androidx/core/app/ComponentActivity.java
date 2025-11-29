package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.AbstractC0618e;
import androidx.lifecycle.AbstractC0623h;
import androidx.lifecycle.C0624i;
import androidx.lifecycle.FragmentC0633p;
import p006b.p020d.C0947g;
import p006b.p028g.p038l.C1120f;

/* loaded from: classes.dex */
public class ComponentActivity extends Activity implements AbstractC0623h, C1120f.AbstractC1121a {

    /* renamed from: a */
    private C0947g<Class<?>, ?> f2676a = new C0947g<>();

    /* renamed from: b */
    private C0624i f2677b = new C0624i(this);

    @Override // p006b.p028g.p038l.C1120f.AbstractC1121a
    /* renamed from: K */
    public boolean mo22802K(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !C1120f.m22805d(decorView, keyEvent)) {
            return C1120f.m22804e(this, decorView, this, keyEvent);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !C1120f.m22805d(decorView, keyEvent)) {
            return super.dispatchKeyShortcutEvent(keyEvent);
        }
        return true;
    }

    public AbstractC0618e getLifecycle() {
        return this.f2677b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    @SuppressLint({"RestrictedApi"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentC0633p.m24964f(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        this.f2677b.m24987k(AbstractC0618e.EnumC0620b.CREATED);
        super.onSaveInstanceState(bundle);
    }
}
