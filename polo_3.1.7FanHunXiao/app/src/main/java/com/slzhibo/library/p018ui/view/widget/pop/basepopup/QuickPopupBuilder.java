package com.slzhibo.library.p018ui.view.widget.pop.basepopup;

import android.app.Activity;
import android.app.Dialog;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.OnLifecycleEvent;
import android.content.Context;
import android.support.p001v4.app.Fragment;
import android.view.View;
import com.slzhibo.library.p018ui.view.widget.pop.widget.QuickPopup;
import java.lang.ref.WeakReference;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.QuickPopupConfig;

/* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.QuickPopupBuilder */
/* loaded from: classes.dex */
public class QuickPopupBuilder implements LifecycleObserver {

    /* renamed from: c */
    public WeakReference<Object> f9130c;

    /* renamed from: d */
    public int f9131d = 0;

    /* renamed from: e */
    public int f9132e = 0;

    /* renamed from: b */
    public QuickPopupConfig f9129b = QuickPopupConfig.m1771A();

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.QuickPopupBuilder$a */
    /* loaded from: classes2.dex */
    public class View$OnAttachStateChangeListenerC2954a implements View.OnAttachStateChangeListener {
        public View$OnAttachStateChangeListenerC2954a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            QuickPopupBuilder.this.onDestroy();
        }
    }

    public QuickPopupBuilder(Object obj) {
        this.f9130c = new WeakReference<>(obj);
        Activity a = BasePopupHelper.m13649a(obj, false);
        if (a instanceof LifecycleOwner) {
            ((LifecycleOwner) a).getLifecycle().addObserver(this);
        } else if (a != null) {
            a.getWindow().getDecorView().addOnAttachStateChangeListener(new View$OnAttachStateChangeListenerC2954a());
        }
    }

    /* renamed from: a */
    public static QuickPopupBuilder m13518a(Fragment fragment) {
        return new QuickPopupBuilder(fragment);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.f9130c = null;
    }

    /* renamed from: a */
    public QuickPopupBuilder m13519a(int i) {
        this.f9129b.m1769a(i);
        return this;
    }

    /* renamed from: a */
    public QuickPopupBuilder m13516a(QuickPopupConfig kVar) {
        if (kVar == null) {
            return this;
        }
        QuickPopupConfig kVar2 = this.f9129b;
        if (kVar != kVar2) {
            kVar.m1769a(kVar2.f19946b);
        }
        this.f9129b = kVar;
        return this;
    }

    /* renamed from: a */
    public QuickPopup m13520a() {
        WeakReference<Object> weakReference = this.f9130c;
        Object obj = weakReference == null ? null : weakReference.get();
        if (obj instanceof Context) {
            return new QuickPopup((Context) obj, this.f9131d, this.f9132e, this.f9129b);
        }
        if (obj instanceof Fragment) {
            return new QuickPopup((Fragment) obj, this.f9131d, this.f9132e, this.f9129b);
        }
        if (obj instanceof Dialog) {
            return new QuickPopup((Dialog) obj, this.f9131d, this.f9132e, this.f9129b);
        }
        throw new NullPointerException("宿主已经被销毁");
    }

    /* renamed from: a */
    public QuickPopup m13517a(View view) {
        QuickPopup a = m13520a();
        a.m13558d(view);
        return a;
    }
}
