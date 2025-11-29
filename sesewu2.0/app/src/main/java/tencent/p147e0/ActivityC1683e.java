package tencent.p147e0;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleOwner;
import tencent.p052b1.LifecycleRegistry;
import tencent.p052b1.ReportFragment;
import tencent.p458o0.KeyEventDispatcher;

/* compiled from: ComponentActivity.java */
/* renamed from: tencent.e0.e */
/* loaded from: classes.dex */
public class ActivityC1683e extends Activity implements LifecycleOwner, KeyEventDispatcher.AbstractC3599a {

    /* renamed from: a */
    public LifecycleRegistry f8130a = new LifecycleRegistry(this);

    @Override // tencent.p458o0.KeyEventDispatcher.AbstractC3599a
    /* renamed from: c */
    public boolean mo6562c(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !KeyEventDispatcher.m6564a(decorView, keyEvent)) {
            return KeyEventDispatcher.m6563b(this, decorView, this, keyEvent);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !KeyEventDispatcher.m6564a(decorView, keyEvent)) {
            return super.dispatchKeyShortcutEvent(keyEvent);
        }
        return true;
    }

    @Override // android.app.Activity
    @SuppressLint({"RestrictedApi"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ReportFragment.m9797c(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        LifecycleRegistry hVar = this.f8130a;
        Lifecycle.EnumC0984b bVar = Lifecycle.EnumC0984b.CREATED;
        hVar.m9809d("markState");
        hVar.m9809d("setCurrentState");
        hVar.m9806g(bVar);
        super.onSaveInstanceState(bundle);
    }
}
