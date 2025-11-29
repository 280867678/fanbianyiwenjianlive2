package com.blankj.utilcode.util;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.util.Pair;
import android.view.MotionEvent;
import androidx.core.content.C0464b;
import com.blankj.utilcode.util.C3438a0;
import com.blankj.utilcode.util.UtilsTransActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import p063c.p094e.p095a.p096c.C1501a;

/* renamed from: com.blankj.utilcode.util.p */
/* loaded from: classes.dex */
public final class C3476p {

    /* renamed from: a */
    private static C3476p f13943a;

    /* renamed from: b */
    private static AbstractC3487f f13944b;

    /* renamed from: c */
    private static AbstractC3487f f13945c;

    /* renamed from: d */
    private String[] f13946d;

    /* renamed from: e */
    private AbstractC3479c f13947e;

    /* renamed from: f */
    private AbstractC3481d f13948f;

    /* renamed from: g */
    private AbstractC3488g f13949g;

    /* renamed from: h */
    private AbstractC3487f f13950h;

    /* renamed from: i */
    private AbstractC3478b f13951i;

    /* renamed from: j */
    private AbstractC3489h f13952j;

    /* renamed from: k */
    private Set<String> f13953k;

    /* renamed from: l */
    private List<String> f13954l;

    /* renamed from: m */
    private List<String> f13955m;

    /* renamed from: n */
    private List<String> f13956n;

    /* renamed from: o */
    private List<String> f13957o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.p$a */
    /* loaded from: classes.dex */
    public class C3477a implements AbstractC3481d.AbstractC3482a {

        /* renamed from: a */
        final /* synthetic */ Runnable f13958a;

        /* renamed from: b */
        final /* synthetic */ UtilsTransActivity f13959b;

        C3477a(Runnable runnable, UtilsTransActivity utilsTransActivity) {
            this.f13958a = runnable;
            this.f13959b = utilsTransActivity;
        }
    }

    /* renamed from: com.blankj.utilcode.util.p$b */
    /* loaded from: classes.dex */
    public interface AbstractC3478b {
        /* renamed from: a */
        void mo5629a(List<String> list);

        /* renamed from: b */
        void mo5628b(List<String> list, List<String> list2);
    }

    /* renamed from: com.blankj.utilcode.util.p$c */
    /* loaded from: classes.dex */
    public interface AbstractC3479c {

        /* renamed from: com.blankj.utilcode.util.p$c$a */
        /* loaded from: classes.dex */
        public interface AbstractC3480a {
        }

        /* renamed from: a */
        void m15170a(UtilsTransActivity utilsTransActivity, List<String> list, AbstractC3480a abstractC3480a);
    }

    /* renamed from: com.blankj.utilcode.util.p$d */
    /* loaded from: classes.dex */
    public interface AbstractC3481d {

        /* renamed from: com.blankj.utilcode.util.p$d$a */
        /* loaded from: classes.dex */
        public interface AbstractC3482a {
        }

        /* renamed from: a */
        void m15169a(UtilsTransActivity utilsTransActivity, AbstractC3482a abstractC3482a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.p$e */
    /* loaded from: classes.dex */
    public static final class C3483e extends UtilsTransActivity.AbstractC3436a {

        /* renamed from: a */
        private static int f13961a = -1;

        /* renamed from: b */
        private static C3483e f13962b = new C3483e();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.blankj.utilcode.util.p$e$a */
        /* loaded from: classes.dex */
        public static class C3484a implements C3438a0.AbstractC3440b<Intent> {

            /* renamed from: a */
            final /* synthetic */ int f13963a;

            C3484a(int i) {
                this.f13963a = i;
            }

            @Override // com.blankj.utilcode.util.C3438a0.AbstractC3440b
            /* renamed from: b */
            public void mo15160a(Intent intent) {
                intent.putExtra("TYPE", this.f13963a);
            }
        }

        /* renamed from: com.blankj.utilcode.util.p$e$b */
        /* loaded from: classes.dex */
        class C3485b implements AbstractC3479c.AbstractC3480a {

            /* renamed from: a */
            final /* synthetic */ UtilsTransActivity f13964a;

            C3485b(UtilsTransActivity utilsTransActivity) {
                this.f13964a = utilsTransActivity;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.blankj.utilcode.util.p$e$c */
        /* loaded from: classes.dex */
        public class RunnableC3486c implements Runnable {

            /* renamed from: a */
            final /* synthetic */ UtilsTransActivity f13966a;

            RunnableC3486c(UtilsTransActivity utilsTransActivity) {
                this.f13966a = utilsTransActivity;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f13966a.requestPermissions((String[]) C3476p.f13943a.f13954l.toArray(new String[0]), 1);
            }
        }

        C3483e() {
        }

        /* renamed from: l */
        private void m15163l(int i) {
            if (i == 2) {
                if (C3476p.f13944b == null) {
                    return;
                }
                if (C3476p.m15176u()) {
                    C3476p.f13944b.m15158a();
                } else {
                    C3476p.f13944b.m15157b();
                }
                AbstractC3487f unused = C3476p.f13944b = null;
            } else if (i != 3 || C3476p.f13945c == null) {
            } else {
                if (C3476p.m15177t()) {
                    C3476p.f13945c.m15158a();
                } else {
                    C3476p.f13945c.m15157b();
                }
                AbstractC3487f unused2 = C3476p.f13945c = null;
            }
        }

        /* renamed from: m */
        private void m15162m(UtilsTransActivity utilsTransActivity) {
            if (C3476p.f13943a.m15200B(utilsTransActivity, new RunnableC3486c(utilsTransActivity))) {
                return;
            }
            utilsTransActivity.requestPermissions((String[]) C3476p.f13943a.f13954l.toArray(new String[0]), 1);
        }

        /* renamed from: n */
        public static void m15161n(int i) {
            UtilsTransActivity.m15394I0(new C3484a(i), f13962b);
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.AbstractC3436a
        /* renamed from: a */
        public boolean mo15168a(UtilsTransActivity utilsTransActivity, MotionEvent motionEvent) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            utilsTransActivity.finish();
            return true;
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.AbstractC3436a
        /* renamed from: b */
        public void mo15167b(UtilsTransActivity utilsTransActivity, int i, int i2, Intent intent) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            utilsTransActivity.finish();
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.AbstractC3436a
        /* renamed from: d */
        public void mo15166d(UtilsTransActivity utilsTransActivity, Bundle bundle) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            utilsTransActivity.getWindow().addFlags(262160);
            int intExtra = utilsTransActivity.getIntent().getIntExtra("TYPE", -1);
            if (intExtra != 1) {
                if (intExtra == 2) {
                    f13961a = 2;
                    C3476p.m15197E(utilsTransActivity, 2);
                } else if (intExtra == 3) {
                    f13961a = 3;
                    C3476p.m15199C(utilsTransActivity, 3);
                } else {
                    utilsTransActivity.finish();
                    Log.e("PermissionUtils", "type is wrong.");
                }
            } else if (C3476p.f13943a == null) {
                Log.e("PermissionUtils", "sInstance is null.");
                utilsTransActivity.finish();
            } else if (C3476p.f13943a.f13954l == null) {
                Log.e("PermissionUtils", "mPermissionsRequest is null.");
                utilsTransActivity.finish();
            } else if (C3476p.f13943a.f13954l.size() <= 0) {
                Log.e("PermissionUtils", "mPermissionsRequest's size is no more than 0.");
                utilsTransActivity.finish();
            } else {
                if (C3476p.f13943a.f13952j != null) {
                    C3476p.f13943a.f13952j.m15155a(utilsTransActivity);
                }
                if (C3476p.f13943a.f13947e == null) {
                    m15162m(utilsTransActivity);
                    return;
                }
                C3476p.f13943a.f13947e.m15170a(utilsTransActivity, C3476p.f13943a.f13954l, new C3485b(utilsTransActivity));
                C3476p.f13943a.f13947e = null;
            }
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.AbstractC3436a
        /* renamed from: e */
        public void mo15165e(UtilsTransActivity utilsTransActivity) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            int i = f13961a;
            if (i != -1) {
                m15163l(i);
                f13961a = -1;
            }
            super.mo15165e(utilsTransActivity);
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.AbstractC3436a
        /* renamed from: g */
        public void mo15164g(UtilsTransActivity utilsTransActivity, int i, String[] strArr, int[] iArr) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            Objects.requireNonNull(strArr, "Argument 'permissions' of type String[] (#2 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            Objects.requireNonNull(iArr, "Argument 'grantResults' of type int[] (#3 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            utilsTransActivity.finish();
            if (C3476p.f13943a == null || C3476p.f13943a.f13954l == null) {
                return;
            }
            C3476p.f13943a.m15174w(utilsTransActivity);
        }
    }

    /* renamed from: com.blankj.utilcode.util.p$f */
    /* loaded from: classes.dex */
    public interface AbstractC3487f {
        /* renamed from: a */
        void m15158a();

        /* renamed from: b */
        void m15157b();
    }

    /* renamed from: com.blankj.utilcode.util.p$g */
    /* loaded from: classes.dex */
    public interface AbstractC3488g {
        /* renamed from: a */
        void m15156a(boolean z, List<String> list, List<String> list2, List<String> list3);
    }

    /* renamed from: com.blankj.utilcode.util.p$h */
    /* loaded from: classes.dex */
    public interface AbstractC3489h {
        /* renamed from: a */
        void m15155a(Activity activity);
    }

    private C3476p(String... strArr) {
        this.f13946d = strArr;
        f13943a = this;
    }

    /* renamed from: A */
    private void m15201A() {
        AbstractC3488g abstractC3488g = this.f13949g;
        if (abstractC3488g != null) {
            abstractC3488g.m15156a(this.f13956n.isEmpty(), this.f13955m, this.f13957o, this.f13956n);
            this.f13949g = null;
        }
        if (this.f13950h != null) {
            if (this.f13956n.isEmpty()) {
                this.f13950h.m15158a();
            } else {
                this.f13950h.m15157b();
            }
            this.f13950h = null;
        }
        if (this.f13951i != null) {
            if (this.f13954l.size() == 0 || this.f13955m.size() > 0) {
                this.f13951i.mo5629a(this.f13955m);
            }
            if (!this.f13956n.isEmpty()) {
                this.f13951i.mo5628b(this.f13957o, this.f13956n);
            }
            this.f13951i = null;
        }
        this.f13948f = null;
        this.f13952j = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public boolean m15200B(UtilsTransActivity utilsTransActivity, Runnable runnable) {
        boolean z = false;
        if (this.f13948f != null) {
            Iterator<String> it = this.f13954l.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (utilsTransActivity.shouldShowRequestPermissionRationale(it.next())) {
                        m15172y(utilsTransActivity, runnable);
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f13948f = null;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* renamed from: C */
    public static void m15199C(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + C3438a0.m15386a().getPackageName()));
        if (!C3449c0.m15310y(intent)) {
            m15175v();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* renamed from: D */
    private void m15198D() {
        C3483e.m15161n(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* renamed from: E */
    public static void m15197E(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + C3438a0.m15386a().getPackageName()));
        if (!C3449c0.m15310y(intent)) {
            m15175v();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* renamed from: o */
    public static List<String> m15182o() {
        return m15181p(C3438a0.m15386a().getPackageName());
    }

    /* renamed from: p */
    public static List<String> m15181p(String str) {
        try {
            String[] strArr = C3438a0.m15386a().getPackageManager().getPackageInfo(str, 4096).requestedPermissions;
            return strArr == null ? Collections.emptyList() : Arrays.asList(strArr);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    /* renamed from: q */
    private void m15180q(Activity activity) {
        List<String> list;
        for (String str : this.f13954l) {
            if (m15178s(str)) {
                list = this.f13955m;
            } else {
                this.f13956n.add(str);
                if (!activity.shouldShowRequestPermissionRationale(str)) {
                    list = this.f13957o;
                }
            }
            list.add(str);
        }
    }

    /* renamed from: r */
    private static Pair<List<String>, List<String>> m15179r(String... strArr) {
        String[] m21609a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<String> m15182o = m15182o();
        for (String str : strArr) {
            boolean z = false;
            for (String str2 : C1501a.m21609a(str)) {
                if (m15182o.contains(str2)) {
                    arrayList.add(str2);
                    z = true;
                }
            }
            if (!z) {
                arrayList2.add(str);
                Log.e("PermissionUtils", "U should add the permission of " + str + " in manifest.");
            }
        }
        return Pair.create(arrayList, arrayList2);
    }

    /* renamed from: s */
    private static boolean m15178s(String str) {
        return Build.VERSION.SDK_INT < 23 || C0464b.m25683a(C3438a0.m15386a(), str) == 0;
    }

    /* renamed from: t */
    public static boolean m15177t() {
        return Settings.canDrawOverlays(C3438a0.m15386a());
    }

    /* renamed from: u */
    public static boolean m15176u() {
        return Settings.System.canWrite(C3438a0.m15386a());
    }

    /* renamed from: v */
    public static void m15175v() {
        Intent m15320o = C3449c0.m15320o(C3438a0.m15386a().getPackageName(), true);
        if (!C3449c0.m15310y(m15320o)) {
            return;
        }
        C3438a0.m15386a().startActivity(m15320o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public void m15174w(Activity activity) {
        m15180q(activity);
        m15201A();
    }

    /* renamed from: x */
    public static C3476p m15173x(String... strArr) {
        return new C3476p(strArr);
    }

    /* renamed from: y */
    private void m15172y(UtilsTransActivity utilsTransActivity, Runnable runnable) {
        m15180q(utilsTransActivity);
        this.f13948f.m15169a(utilsTransActivity, new C3477a(runnable, utilsTransActivity));
    }

    /* renamed from: n */
    public C3476p m15183n(AbstractC3478b abstractC3478b) {
        this.f13951i = abstractC3478b;
        return this;
    }

    /* renamed from: z */
    public void m15171z() {
        String[] strArr = this.f13946d;
        if (strArr == null || strArr.length <= 0) {
            Log.w("PermissionUtils", "No permissions to request.");
            return;
        }
        this.f13953k = new LinkedHashSet();
        this.f13954l = new ArrayList();
        this.f13955m = new ArrayList();
        this.f13956n = new ArrayList();
        this.f13957o = new ArrayList();
        Pair<List<String>, List<String>> m15179r = m15179r(this.f13946d);
        this.f13953k.addAll((Collection) m15179r.first);
        this.f13956n.addAll((Collection) m15179r.second);
        if (Build.VERSION.SDK_INT < 23) {
            this.f13955m.addAll(this.f13953k);
        } else {
            for (String str : this.f13953k) {
                (m15178s(str) ? this.f13955m : this.f13954l).add(str);
            }
            if (!this.f13954l.isEmpty()) {
                m15198D();
                return;
            }
        }
        m15201A();
    }
}
