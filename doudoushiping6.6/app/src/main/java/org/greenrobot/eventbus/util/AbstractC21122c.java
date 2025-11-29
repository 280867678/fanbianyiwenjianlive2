package org.greenrobot.eventbus.util;

import android.annotation.TargetApi;
import android.os.Bundle;
import android.support.p019v4.app.Fragment;
import org.greenrobot.eventbus.util.ErrorDialogFragments;

/* renamed from: org.greenrobot.eventbus.util.c */
/* loaded from: classes.dex */
public abstract class AbstractC21122c<T> {

    /* renamed from: a */
    protected final C21121b f65612a;

    /* renamed from: a */
    protected abstract T mo2794a(C21127f fVar, Bundle bundle);

    protected AbstractC21122c(C21121b bVar) {
        this.f65612a = bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public T m2798a(C21127f fVar, boolean z, Bundle bundle) {
        Bundle bundle2;
        if (fVar.m2786c()) {
            return null;
        }
        if (bundle != null) {
            bundle2 = (Bundle) bundle.clone();
        } else {
            bundle2 = new Bundle();
        }
        if (!bundle2.containsKey("de.greenrobot.eventbus.errordialog.title")) {
            bundle2.putString("de.greenrobot.eventbus.errordialog.title", m2797b(fVar, bundle2));
        }
        if (!bundle2.containsKey("de.greenrobot.eventbus.errordialog.message")) {
            bundle2.putString("de.greenrobot.eventbus.errordialog.message", m2796c(fVar, bundle2));
        }
        if (!bundle2.containsKey("de.greenrobot.eventbus.errordialog.finish_after_dialog")) {
            bundle2.putBoolean("de.greenrobot.eventbus.errordialog.finish_after_dialog", z);
        }
        if (!bundle2.containsKey("de.greenrobot.eventbus.errordialog.event_type_on_close") && this.f65612a.f65611i != null) {
            bundle2.putSerializable("de.greenrobot.eventbus.errordialog.event_type_on_close", this.f65612a.f65611i);
        }
        if (!bundle2.containsKey("de.greenrobot.eventbus.errordialog.icon_id") && this.f65612a.f65610h != 0) {
            bundle2.putInt("de.greenrobot.eventbus.errordialog.icon_id", this.f65612a.f65610h);
        }
        return mo2794a(fVar, bundle2);
    }

    /* renamed from: b */
    protected String m2797b(C21127f fVar, Bundle bundle) {
        return this.f65612a.f65603a.getString(this.f65612a.f65604b);
    }

    /* renamed from: c */
    protected String m2796c(C21127f fVar, Bundle bundle) {
        return this.f65612a.f65603a.getString(this.f65612a.m2801a(fVar.f65614a));
    }

    /* renamed from: org.greenrobot.eventbus.util.c$b */
    /* loaded from: classes.dex */
    public static class C21124b extends AbstractC21122c<Fragment> {
        public C21124b(C21121b bVar) {
            super(bVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: d */
        public Fragment mo2794a(C21127f fVar, Bundle bundle) {
            ErrorDialogFragments.Support support = new ErrorDialogFragments.Support();
            support.setArguments(bundle);
            return support;
        }
    }

    @TargetApi(11)
    /* renamed from: org.greenrobot.eventbus.util.c$a */
    /* loaded from: classes.dex */
    public static class C21123a extends AbstractC21122c<android.app.Fragment> {
        public C21123a(C21121b bVar) {
            super(bVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: d */
        public android.app.Fragment mo2794a(C21127f fVar, Bundle bundle) {
            ErrorDialogFragments.Honeycomb honeycomb = new ErrorDialogFragments.Honeycomb();
            honeycomb.setArguments(bundle);
            return honeycomb;
        }
    }
}
