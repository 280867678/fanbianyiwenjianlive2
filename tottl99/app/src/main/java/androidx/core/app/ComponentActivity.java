package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.AbstractC0605e;
import androidx.lifecycle.AbstractC0610h;
import androidx.lifecycle.C0611i;
import androidx.lifecycle.FragmentC0620p;
import p006b.p020d.C0921g;
import p006b.p028g.p038l.C1094f;

/* loaded from: classes.dex */
public class ComponentActivity extends Activity implements AbstractC0610h, C1094f.AbstractC1095a {

    /* renamed from: a */
    private C0921g<Class<?>, ?> f2676a = new C0921g<>();

    /* renamed from: b */
    private C0611i f2677b = new C0611i(this);

    @Override // p006b.p028g.p038l.C1094f.AbstractC1095a
    /* renamed from: D */
    public boolean mo382D(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !C1094f.m6083d(decorView, keyEvent)) {
            return C1094f.m6084e(this, decorView, this, keyEvent);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !C1094f.m6083d(decorView, keyEvent)) {
            return super.dispatchKeyShortcutEvent(keyEvent);
        }
        return true;
    }

    public AbstractC0605e getLifecycle() {
        return this.f2677b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    @SuppressLint({"RestrictedApi"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentC0620p.m3308f(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        this.f2677b.mo3583k(AbstractC0605e.EnumC0607b.CREATED);
        super.onSaveInstanceState(bundle);
    }
}
