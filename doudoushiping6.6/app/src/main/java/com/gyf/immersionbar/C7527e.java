package com.gyf.immersionbar;

import android.app.Application;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.gyf.immersionbar.e */
/* loaded from: classes4.dex */
final class C7527e extends ContentObserver {

    /* renamed from: a */
    private ArrayList<AbstractC7535i> f25182a;

    /* renamed from: b */
    private Application f25183b;

    /* renamed from: c */
    private Boolean f25184c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C7527e m44827a() {
        return C7529a.f25185a;
    }

    private C7527e() {
        super(new Handler(Looper.getMainLooper()));
        this.f25184c = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m44826a(Application application) {
        Application application2;
        Uri uriFor;
        this.f25183b = application;
        if (Build.VERSION.SDK_INT >= 17 && (application2 = this.f25183b) != null && application2.getContentResolver() != null && !this.f25184c.booleanValue() && (uriFor = Settings.System.getUriFor("navigationbar_is_min")) != null) {
            this.f25183b.getContentResolver().registerContentObserver(uriFor, true, this);
            this.f25184c = true;
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Application application;
        ArrayList<AbstractC7535i> arrayList;
        super.onChange(z);
        if (Build.VERSION.SDK_INT >= 17 && (application = this.f25183b) != null && application.getContentResolver() != null && (arrayList = this.f25182a) != null && !arrayList.isEmpty()) {
            int i = Settings.System.getInt(this.f25183b.getContentResolver(), "navigationbar_is_min", 0);
            Iterator<AbstractC7535i> it2 = this.f25182a.iterator();
            while (it2.hasNext()) {
                AbstractC7535i next = it2.next();
                boolean z2 = true;
                if (i == 1) {
                    z2 = false;
                }
                next.mo44618n(z2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m44825a(AbstractC7535i iVar) {
        if (iVar != null) {
            if (this.f25182a == null) {
                this.f25182a = new ArrayList<>();
            }
            if (!this.f25182a.contains(iVar)) {
                this.f25182a.add(iVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m44824b(AbstractC7535i iVar) {
        ArrayList<AbstractC7535i> arrayList;
        if (iVar != null && (arrayList = this.f25182a) != null) {
            arrayList.remove(iVar);
        }
    }

    /* renamed from: com.gyf.immersionbar.e$a */
    /* loaded from: classes4.dex */
    private static class C7529a {

        /* renamed from: a */
        private static final C7527e f25185a = new C7527e();

        private C7529a() {
        }
    }
}
