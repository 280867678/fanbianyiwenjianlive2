package i.b.a.q;

import android.annotation.TargetApi;
import android.app.Fragment;
import android.os.Bundle;
import i.b.a.q.d;

/* compiled from: ErrorDialogFragmentFactory.java */
/* loaded from: classes.dex */
public abstract class c<T> {

    /* renamed from: a  reason: collision with root package name */
    protected final i.b.a.q.b f12696a;

    /* compiled from: ErrorDialogFragmentFactory.java */
    @TargetApi(11)
    /* loaded from: classes.dex */
    public static class a extends c<Fragment> {
        public a(i.b.a.q.b bVar) {
            super(bVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // i.b.a.q.c
        public Fragment a(h hVar, Bundle bundle) {
            d.a aVar = new d.a();
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    /* compiled from: ErrorDialogFragmentFactory.java */
    /* loaded from: classes.dex */
    public static class b extends c<android.support.v4.app.Fragment> {
        public b(i.b.a.q.b bVar) {
            super(bVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // i.b.a.q.c
        public android.support.v4.app.Fragment a(h hVar, Bundle bundle) {
            d.b bVar = new d.b();
            bVar.m(bundle);
            return bVar;
        }
    }

    protected c(i.b.a.q.b bVar) {
        this.f12696a = bVar;
    }

    protected abstract T a(h hVar, Bundle bundle);

    /* JADX INFO: Access modifiers changed from: protected */
    public T a(h hVar, boolean z, Bundle bundle) {
        Bundle bundle2;
        int i2;
        Class<?> cls;
        if (hVar.c()) {
            return null;
        }
        if (bundle != null) {
            bundle2 = (Bundle) bundle.clone();
        } else {
            bundle2 = new Bundle();
        }
        if (!bundle2.containsKey(e.KEY_TITLE)) {
            bundle2.putString(e.KEY_TITLE, c(hVar, bundle2));
        }
        if (!bundle2.containsKey(e.KEY_MESSAGE)) {
            bundle2.putString(e.KEY_MESSAGE, b(hVar, bundle2));
        }
        if (!bundle2.containsKey(e.KEY_FINISH_AFTER_DIALOG)) {
            bundle2.putBoolean(e.KEY_FINISH_AFTER_DIALOG, z);
        }
        if (!bundle2.containsKey(e.KEY_EVENT_TYPE_ON_CLOSE) && (cls = this.f12696a.f12695i) != null) {
            bundle2.putSerializable(e.KEY_EVENT_TYPE_ON_CLOSE, cls);
        }
        if (!bundle2.containsKey(e.KEY_ICON_ID) && (i2 = this.f12696a.f12694h) != 0) {
            bundle2.putInt(e.KEY_ICON_ID, i2);
        }
        return a(hVar, bundle2);
    }

    protected String b(h hVar, Bundle bundle) {
        return this.f12696a.f12687a.getString(this.f12696a.a(hVar.f12704a));
    }

    protected String c(h hVar, Bundle bundle) {
        i.b.a.q.b bVar = this.f12696a;
        return bVar.f12687a.getString(bVar.f12688b);
    }
}
