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
import com.blankj.utilcode.util.C3365a0;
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
import p063c.p094e.p095a.p096c.C1486a;

/* renamed from: com.blankj.utilcode.util.p */
/* loaded from: classes.dex */
public final class C3403p {

    /* renamed from: a */
    private static C3403p f13770a;

    /* renamed from: b */
    private static AbstractC3414f f13771b;

    /* renamed from: c */
    private static AbstractC3414f f13772c;

    /* renamed from: d */
    private String[] f13773d;

    /* renamed from: e */
    private AbstractC3406c f13774e;

    /* renamed from: f */
    private AbstractC3408d f13775f;

    /* renamed from: g */
    private AbstractC3415g f13776g;

    /* renamed from: h */
    private AbstractC3414f f13777h;

    /* renamed from: i */
    private AbstractC3405b f13778i;

    /* renamed from: j */
    private AbstractC3416h f13779j;

    /* renamed from: k */
    private Set<String> f13780k;

    /* renamed from: l */
    private List<String> f13781l;

    /* renamed from: m */
    private List<String> f13782m;

    /* renamed from: n */
    private List<String> f13783n;

    /* renamed from: o */
    private List<String> f13784o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.p$a */
    /* loaded from: classes.dex */
    public class C3404a implements AbstractC3408d.AbstractC3409a {

        /* renamed from: a */
        final /* synthetic */ Runnable f13785a;

        /* renamed from: b */
        final /* synthetic */ UtilsTransActivity f13786b;

        C3404a(Runnable runnable, UtilsTransActivity utilsTransActivity) {
            this.f13785a = runnable;
            this.f13786b = utilsTransActivity;
        }
    }

    /* renamed from: com.blankj.utilcode.util.p$b */
    /* loaded from: classes.dex */
    public interface AbstractC3405b {
        /* renamed from: a */
        void mo5806a(List<String> list);

        /* renamed from: b */
        void mo5805b(List<String> list, List<String> list2);
    }

    /* renamed from: com.blankj.utilcode.util.p$c */
    /* loaded from: classes.dex */
    public interface AbstractC3406c {

        /* renamed from: com.blankj.utilcode.util.p$c$a */
        /* loaded from: classes.dex */
        public interface AbstractC3407a {
        }

        /* renamed from: a */
        void m14259a(UtilsTransActivity utilsTransActivity, List<String> list, AbstractC3407a abstractC3407a);
    }

    /* renamed from: com.blankj.utilcode.util.p$d */
    /* loaded from: classes.dex */
    public interface AbstractC3408d {

        /* renamed from: com.blankj.utilcode.util.p$d$a */
        /* loaded from: classes.dex */
        public interface AbstractC3409a {
        }

        /* renamed from: a */
        void m14258a(UtilsTransActivity utilsTransActivity, AbstractC3409a abstractC3409a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.p$e */
    /* loaded from: classes.dex */
    public static final class C3410e extends UtilsTransActivity.AbstractC3363a {

        /* renamed from: a */
        private static int f13788a = -1;

        /* renamed from: b */
        private static C3410e f13789b = new C3410e();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.blankj.utilcode.util.p$e$a */
        /* loaded from: classes.dex */
        public static class C3411a implements C3365a0.AbstractC3367b<Intent> {

            /* renamed from: a */
            final /* synthetic */ int f13790a;

            C3411a(int i) {
                this.f13790a = i;
            }

            @Override // com.blankj.utilcode.util.C3365a0.AbstractC3367b
            /* renamed from: b */
            public void mo14249a(Intent intent) {
                intent.putExtra("TYPE", this.f13790a);
            }
        }

        /* renamed from: com.blankj.utilcode.util.p$e$b */
        /* loaded from: classes.dex */
        class C3412b implements AbstractC3406c.AbstractC3407a {

            /* renamed from: a */
            final /* synthetic */ UtilsTransActivity f13791a;

            C3412b(UtilsTransActivity utilsTransActivity) {
                this.f13791a = utilsTransActivity;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.blankj.utilcode.util.p$e$c */
        /* loaded from: classes.dex */
        public class RunnableC3413c implements Runnable {

            /* renamed from: a */
            final /* synthetic */ UtilsTransActivity f13793a;

            RunnableC3413c(UtilsTransActivity utilsTransActivity) {
                this.f13793a = utilsTransActivity;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f13793a.requestPermissions((String[]) C3403p.f13770a.f13781l.toArray(new String[0]), 1);
            }
        }

        C3410e() {
        }

        /* renamed from: l */
        private void m14252l(int i) {
            if (i == 2) {
                if (C3403p.f13771b == null) {
                    return;
                }
                if (C3403p.m14265u()) {
                    C3403p.f13771b.m14247a();
                } else {
                    C3403p.f13771b.m14246b();
                }
                AbstractC3414f unused = C3403p.f13771b = null;
            } else if (i != 3 || C3403p.f13772c == null) {
            } else {
                if (C3403p.m14266t()) {
                    C3403p.f13772c.m14247a();
                } else {
                    C3403p.f13772c.m14246b();
                }
                AbstractC3414f unused2 = C3403p.f13772c = null;
            }
        }

        /* renamed from: m */
        private void m14251m(UtilsTransActivity utilsTransActivity) {
            if (C3403p.f13770a.m14289B(utilsTransActivity, new RunnableC3413c(utilsTransActivity))) {
                return;
            }
            utilsTransActivity.requestPermissions((String[]) C3403p.f13770a.f13781l.toArray(new String[0]), 1);
        }

        /* renamed from: n */
        public static void m14250n(int i) {
            UtilsTransActivity.m14484y0(new C3411a(i), f13789b);
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.AbstractC3363a
        /* renamed from: a */
        public boolean mo14257a(UtilsTransActivity utilsTransActivity, MotionEvent motionEvent) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            utilsTransActivity.finish();
            return true;
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.AbstractC3363a
        /* renamed from: b */
        public void mo14256b(UtilsTransActivity utilsTransActivity, int i, int i2, Intent intent) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            utilsTransActivity.finish();
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.AbstractC3363a
        /* renamed from: d */
        public void mo14255d(UtilsTransActivity utilsTransActivity, Bundle bundle) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            utilsTransActivity.getWindow().addFlags(262160);
            int intExtra = utilsTransActivity.getIntent().getIntExtra("TYPE", -1);
            if (intExtra != 1) {
                if (intExtra == 2) {
                    f13788a = 2;
                    C3403p.m14286E(utilsTransActivity, 2);
                } else if (intExtra == 3) {
                    f13788a = 3;
                    C3403p.m14288C(utilsTransActivity, 3);
                } else {
                    utilsTransActivity.finish();
                    Log.e("PermissionUtils", "type is wrong.");
                }
            } else if (C3403p.f13770a == null) {
                Log.e("PermissionUtils", "sInstance is null.");
                utilsTransActivity.finish();
            } else if (C3403p.f13770a.f13781l == null) {
                Log.e("PermissionUtils", "mPermissionsRequest is null.");
                utilsTransActivity.finish();
            } else if (C3403p.f13770a.f13781l.size() <= 0) {
                Log.e("PermissionUtils", "mPermissionsRequest's size is no more than 0.");
                utilsTransActivity.finish();
            } else {
                if (C3403p.f13770a.f13779j != null) {
                    C3403p.f13770a.f13779j.m14244a(utilsTransActivity);
                }
                if (C3403p.f13770a.f13774e == null) {
                    m14251m(utilsTransActivity);
                    return;
                }
                C3403p.f13770a.f13774e.m14259a(utilsTransActivity, C3403p.f13770a.f13781l, new C3412b(utilsTransActivity));
                C3403p.f13770a.f13774e = null;
            }
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.AbstractC3363a
        /* renamed from: e */
        public void mo14254e(UtilsTransActivity utilsTransActivity) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            int i = f13788a;
            if (i != -1) {
                m14252l(i);
                f13788a = -1;
            }
            super.mo14254e(utilsTransActivity);
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.AbstractC3363a
        /* renamed from: g */
        public void mo14253g(UtilsTransActivity utilsTransActivity, int i, String[] strArr, int[] iArr) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            Objects.requireNonNull(strArr, "Argument 'permissions' of type String[] (#2 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            Objects.requireNonNull(iArr, "Argument 'grantResults' of type int[] (#3 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            utilsTransActivity.finish();
            if (C3403p.f13770a == null || C3403p.f13770a.f13781l == null) {
                return;
            }
            C3403p.f13770a.m14263w(utilsTransActivity);
        }
    }

    /* renamed from: com.blankj.utilcode.util.p$f */
    /* loaded from: classes.dex */
    public interface AbstractC3414f {
        /* renamed from: a */
        void m14247a();

        /* renamed from: b */
        void m14246b();
    }

    /* renamed from: com.blankj.utilcode.util.p$g */
    /* loaded from: classes.dex */
    public interface AbstractC3415g {
        /* renamed from: a */
        void m14245a(boolean z, List<String> list, List<String> list2, List<String> list3);
    }

    /* renamed from: com.blankj.utilcode.util.p$h */
    /* loaded from: classes.dex */
    public interface AbstractC3416h {
        /* renamed from: a */
        void m14244a(Activity activity);
    }

    private C3403p(String... strArr) {
        this.f13773d = strArr;
        f13770a = this;
    }

    /* renamed from: A */
    private void m14290A() {
        AbstractC3415g abstractC3415g = this.f13776g;
        if (abstractC3415g != null) {
            abstractC3415g.m14245a(this.f13783n.isEmpty(), this.f13782m, this.f13784o, this.f13783n);
            this.f13776g = null;
        }
        if (this.f13777h != null) {
            if (this.f13783n.isEmpty()) {
                this.f13777h.m14247a();
            } else {
                this.f13777h.m14246b();
            }
            this.f13777h = null;
        }
        if (this.f13778i != null) {
            if (this.f13781l.size() == 0 || this.f13782m.size() > 0) {
                this.f13778i.mo5806a(this.f13782m);
            }
            if (!this.f13783n.isEmpty()) {
                this.f13778i.mo5805b(this.f13784o, this.f13783n);
            }
            this.f13778i = null;
        }
        this.f13775f = null;
        this.f13779j = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public boolean m14289B(UtilsTransActivity utilsTransActivity, Runnable runnable) {
        boolean z = false;
        if (this.f13775f != null) {
            Iterator<String> it = this.f13781l.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (utilsTransActivity.shouldShowRequestPermissionRationale(it.next())) {
                        m14261y(utilsTransActivity, runnable);
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f13775f = null;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* renamed from: C */
    public static void m14288C(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + C3365a0.m14476a().getPackageName()));
        if (!C3376c0.m14402x(intent)) {
            m14264v();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* renamed from: D */
    private void m14287D() {
        C3410e.m14250n(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* renamed from: E */
    public static void m14286E(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + C3365a0.m14476a().getPackageName()));
        if (!C3376c0.m14402x(intent)) {
            m14264v();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* renamed from: o */
    public static List<String> m14271o() {
        return m14270p(C3365a0.m14476a().getPackageName());
    }

    /* renamed from: p */
    public static List<String> m14270p(String str) {
        try {
            String[] strArr = C3365a0.m14476a().getPackageManager().getPackageInfo(str, 4096).requestedPermissions;
            return strArr == null ? Collections.emptyList() : Arrays.asList(strArr);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    /* renamed from: q */
    private void m14269q(Activity activity) {
        List<String> list;
        for (String str : this.f13781l) {
            if (m14267s(str)) {
                list = this.f13782m;
            } else {
                this.f13783n.add(str);
                if (!activity.shouldShowRequestPermissionRationale(str)) {
                    list = this.f13784o;
                }
            }
            list.add(str);
        }
    }

    /* renamed from: r */
    private static Pair<List<String>, List<String>> m14268r(String... strArr) {
        String[] m20579a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<String> m14271o = m14271o();
        for (String str : strArr) {
            boolean z = false;
            for (String str2 : C1486a.m20579a(str)) {
                if (m14271o.contains(str2)) {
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
    private static boolean m14267s(String str) {
        return Build.VERSION.SDK_INT < 23 || C0464b.m24648a(C3365a0.m14476a(), str) == 0;
    }

    /* renamed from: t */
    public static boolean m14266t() {
        return Settings.canDrawOverlays(C3365a0.m14476a());
    }

    /* renamed from: u */
    public static boolean m14265u() {
        return Settings.System.canWrite(C3365a0.m14476a());
    }

    /* renamed from: v */
    public static void m14264v() {
        Intent m14411o = C3376c0.m14411o(C3365a0.m14476a().getPackageName(), true);
        if (!C3376c0.m14402x(m14411o)) {
            return;
        }
        C3365a0.m14476a().startActivity(m14411o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public void m14263w(Activity activity) {
        m14269q(activity);
        m14290A();
    }

    /* renamed from: x */
    public static C3403p m14262x(String... strArr) {
        return new C3403p(strArr);
    }

    /* renamed from: y */
    private void m14261y(UtilsTransActivity utilsTransActivity, Runnable runnable) {
        m14269q(utilsTransActivity);
        this.f13775f.m14258a(utilsTransActivity, new C3404a(runnable, utilsTransActivity));
    }

    /* renamed from: n */
    public C3403p m14272n(AbstractC3405b abstractC3405b) {
        this.f13778i = abstractC3405b;
        return this;
    }

    /* renamed from: z */
    public void m14260z() {
        String[] strArr = this.f13773d;
        if (strArr == null || strArr.length <= 0) {
            Log.w("PermissionUtils", "No permissions to request.");
            return;
        }
        this.f13780k = new LinkedHashSet();
        this.f13781l = new ArrayList();
        this.f13782m = new ArrayList();
        this.f13783n = new ArrayList();
        this.f13784o = new ArrayList();
        Pair<List<String>, List<String>> m14268r = m14268r(this.f13773d);
        this.f13780k.addAll((Collection) m14268r.first);
        this.f13783n.addAll((Collection) m14268r.second);
        if (Build.VERSION.SDK_INT < 23) {
            this.f13782m.addAll(this.f13780k);
        } else {
            for (String str : this.f13780k) {
                (m14267s(str) ? this.f13782m : this.f13781l).add(str);
            }
            if (!this.f13781l.isEmpty()) {
                m14287D();
                return;
            }
        }
        m14290A();
    }
}
