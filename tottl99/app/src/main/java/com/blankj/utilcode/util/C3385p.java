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
import androidx.core.content.C0453b;
import com.blankj.utilcode.util.C3347a0;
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
import p063c.p094e.p095a.p096c.C1468a;

/* renamed from: com.blankj.utilcode.util.p */
/* loaded from: classes.dex */
public final class C3385p {

    /* renamed from: a */
    private static C3385p f13764a;

    /* renamed from: b */
    private static AbstractC3396f f13765b;

    /* renamed from: c */
    private static AbstractC3396f f13766c;

    /* renamed from: d */
    private String[] f13767d;

    /* renamed from: e */
    private AbstractC3388c f13768e;

    /* renamed from: f */
    private AbstractC3390d f13769f;

    /* renamed from: g */
    private AbstractC3397g f13770g;

    /* renamed from: h */
    private AbstractC3396f f13771h;

    /* renamed from: i */
    private AbstractC3387b f13772i;

    /* renamed from: j */
    private AbstractC3398h f13773j;

    /* renamed from: k */
    private Set<String> f13774k;

    /* renamed from: l */
    private List<String> f13775l;

    /* renamed from: m */
    private List<String> f13776m;

    /* renamed from: n */
    private List<String> f13777n;

    /* renamed from: o */
    private List<String> f13778o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.p$a */
    /* loaded from: classes.dex */
    public class C3386a implements AbstractC3390d.AbstractC3391a {

        /* renamed from: a */
        final /* synthetic */ Runnable f13779a;

        /* renamed from: b */
        final /* synthetic */ UtilsTransActivity f13780b;

        C3386a(Runnable runnable, UtilsTransActivity utilsTransActivity) {
            this.f13779a = runnable;
            this.f13780b = utilsTransActivity;
        }
    }

    /* renamed from: com.blankj.utilcode.util.p$b */
    /* loaded from: classes.dex */
    public interface AbstractC3387b {
        /* renamed from: a */
        void mo12682a(List<String> list);

        /* renamed from: b */
        void mo12683b(List<String> list, List<String> list2);
    }

    /* renamed from: com.blankj.utilcode.util.p$c */
    /* loaded from: classes.dex */
    public interface AbstractC3388c {

        /* renamed from: com.blankj.utilcode.util.p$c$a */
        /* loaded from: classes.dex */
        public interface AbstractC3389a {
        }

        /* renamed from: a */
        void mo12684a(UtilsTransActivity utilsTransActivity, List<String> list, AbstractC3389a abstractC3389a);
    }

    /* renamed from: com.blankj.utilcode.util.p$d */
    /* loaded from: classes.dex */
    public interface AbstractC3390d {

        /* renamed from: com.blankj.utilcode.util.p$d$a */
        /* loaded from: classes.dex */
        public interface AbstractC3391a {
        }

        /* renamed from: a */
        void mo12685a(UtilsTransActivity utilsTransActivity, AbstractC3391a abstractC3391a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.p$e */
    /* loaded from: classes.dex */
    public static final class C3392e extends UtilsTransActivity.AbstractC3345a {

        /* renamed from: a */
        private static int f13782a = -1;

        /* renamed from: b */
        private static C3392e f13783b = new C3392e();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.blankj.utilcode.util.p$e$a */
        /* loaded from: classes.dex */
        public static class C3393a implements C3347a0.AbstractC3349b<Intent> {

            /* renamed from: a */
            final /* synthetic */ int f13784a;

            C3393a(int i) {
                this.f13784a = i;
            }

            @Override // com.blankj.utilcode.util.C3347a0.AbstractC3349b
            /* renamed from: b */
            public void mo12614a(Intent intent) {
                intent.putExtra("TYPE", this.f13784a);
            }
        }

        /* renamed from: com.blankj.utilcode.util.p$e$b */
        /* loaded from: classes.dex */
        class C3394b implements AbstractC3388c.AbstractC3389a {

            /* renamed from: a */
            final /* synthetic */ UtilsTransActivity f13785a;

            C3394b(UtilsTransActivity utilsTransActivity) {
                this.f13785a = utilsTransActivity;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.blankj.utilcode.util.p$e$c */
        /* loaded from: classes.dex */
        public class RunnableC3395c implements Runnable {

            /* renamed from: a */
            final /* synthetic */ UtilsTransActivity f13787a;

            RunnableC3395c(UtilsTransActivity utilsTransActivity) {
                this.f13787a = utilsTransActivity;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f13787a.requestPermissions((String[]) C3385p.f13764a.f13775l.toArray(new String[0]), 1);
            }
        }

        C3392e() {
        }

        /* renamed from: l */
        private void m15569l(int i) {
            if (i == 2) {
                if (C3385p.f13765b == null) {
                    return;
                }
                if (C3385p.m15558u()) {
                    C3385p.f13765b.mo12688a();
                } else {
                    C3385p.f13765b.mo12689b();
                }
                AbstractC3396f unused = C3385p.f13765b = null;
            } else if (i != 3 || C3385p.f13766c == null) {
            } else {
                if (C3385p.m15557t()) {
                    C3385p.f13766c.mo12688a();
                } else {
                    C3385p.f13766c.mo12689b();
                }
                AbstractC3396f unused2 = C3385p.f13766c = null;
            }
        }

        /* renamed from: m */
        private void m15570m(UtilsTransActivity utilsTransActivity) {
            if (C3385p.f13764a.m15535B(utilsTransActivity, new RunnableC3395c(utilsTransActivity))) {
                return;
            }
            utilsTransActivity.requestPermissions((String[]) C3385p.f13764a.f13775l.toArray(new String[0]), 1);
        }

        /* renamed from: n */
        public static void m15571n(int i) {
            UtilsTransActivity.m15334y0(new C3393a(i), f13783b);
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.AbstractC3345a
        /* renamed from: a */
        public boolean mo12597a(UtilsTransActivity utilsTransActivity, MotionEvent motionEvent) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            utilsTransActivity.finish();
            return true;
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.AbstractC3345a
        /* renamed from: b */
        public void mo12598b(UtilsTransActivity utilsTransActivity, int i, int i2, Intent intent) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            utilsTransActivity.finish();
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.AbstractC3345a
        /* renamed from: d */
        public void mo12600d(UtilsTransActivity utilsTransActivity, Bundle bundle) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            utilsTransActivity.getWindow().addFlags(262160);
            int intExtra = utilsTransActivity.getIntent().getIntExtra("TYPE", -1);
            if (intExtra != 1) {
                if (intExtra == 2) {
                    f13782a = 2;
                    C3385p.m15538E(utilsTransActivity, 2);
                } else if (intExtra == 3) {
                    f13782a = 3;
                    C3385p.m15536C(utilsTransActivity, 3);
                } else {
                    utilsTransActivity.finish();
                    Log.e("PermissionUtils", "type is wrong.");
                }
            } else if (C3385p.f13764a == null) {
                Log.e("PermissionUtils", "sInstance is null.");
                utilsTransActivity.finish();
            } else if (C3385p.f13764a.f13775l == null) {
                Log.e("PermissionUtils", "mPermissionsRequest is null.");
                utilsTransActivity.finish();
            } else if (C3385p.f13764a.f13775l.size() <= 0) {
                Log.e("PermissionUtils", "mPermissionsRequest's size is no more than 0.");
                utilsTransActivity.finish();
            } else {
                if (C3385p.f13764a.f13773j != null) {
                    C3385p.f13764a.f13773j.mo12691a(utilsTransActivity);
                }
                if (C3385p.f13764a.f13768e == null) {
                    m15570m(utilsTransActivity);
                    return;
                }
                C3385p.f13764a.f13768e.mo12684a(utilsTransActivity, C3385p.f13764a.f13775l, new C3394b(utilsTransActivity));
                C3385p.f13764a.f13768e = null;
            }
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.AbstractC3345a
        /* renamed from: e */
        public void mo12601e(UtilsTransActivity utilsTransActivity) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            int i = f13782a;
            if (i != -1) {
                m15569l(i);
                f13782a = -1;
            }
            super.mo12601e(utilsTransActivity);
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.AbstractC3345a
        /* renamed from: g */
        public void mo12603g(UtilsTransActivity utilsTransActivity, int i, String[] strArr, int[] iArr) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            Objects.requireNonNull(strArr, "Argument 'permissions' of type String[] (#2 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            Objects.requireNonNull(iArr, "Argument 'grantResults' of type int[] (#3 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            utilsTransActivity.finish();
            if (C3385p.f13764a == null || C3385p.f13764a.f13775l == null) {
                return;
            }
            C3385p.f13764a.m15560w(utilsTransActivity);
        }
    }

    /* renamed from: com.blankj.utilcode.util.p$f */
    /* loaded from: classes.dex */
    public interface AbstractC3396f {
        /* renamed from: a */
        void mo12688a();

        /* renamed from: b */
        void mo12689b();
    }

    /* renamed from: com.blankj.utilcode.util.p$g */
    /* loaded from: classes.dex */
    public interface AbstractC3397g {
        /* renamed from: a */
        void mo12690a(boolean z, List<String> list, List<String> list2, List<String> list3);
    }

    /* renamed from: com.blankj.utilcode.util.p$h */
    /* loaded from: classes.dex */
    public interface AbstractC3398h {
        /* renamed from: a */
        void mo12691a(Activity activity);
    }

    private C3385p(String... strArr) {
        this.f13767d = strArr;
        f13764a = this;
    }

    /* renamed from: A */
    private void m15534A() {
        AbstractC3397g abstractC3397g = this.f13770g;
        if (abstractC3397g != null) {
            abstractC3397g.mo12690a(this.f13777n.isEmpty(), this.f13776m, this.f13778o, this.f13777n);
            this.f13770g = null;
        }
        if (this.f13771h != null) {
            if (this.f13777n.isEmpty()) {
                this.f13771h.mo12688a();
            } else {
                this.f13771h.mo12689b();
            }
            this.f13771h = null;
        }
        if (this.f13772i != null) {
            if (this.f13775l.size() == 0 || this.f13776m.size() > 0) {
                this.f13772i.mo12682a(this.f13776m);
            }
            if (!this.f13777n.isEmpty()) {
                this.f13772i.mo12683b(this.f13778o, this.f13777n);
            }
            this.f13772i = null;
        }
        this.f13769f = null;
        this.f13773j = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public boolean m15535B(UtilsTransActivity utilsTransActivity, Runnable runnable) {
        boolean z = false;
        if (this.f13769f != null) {
            Iterator<String> it = this.f13775l.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (utilsTransActivity.shouldShowRequestPermissionRationale(it.next())) {
                        m15562y(utilsTransActivity, runnable);
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f13769f = null;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* renamed from: C */
    public static void m15536C(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + C3347a0.m15347a().getPackageName()));
        if (!C3358c0.m15422x(intent)) {
            m15559v();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* renamed from: D */
    private void m15537D() {
        C3392e.m15571n(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* renamed from: E */
    public static void m15538E(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + C3347a0.m15347a().getPackageName()));
        if (!C3358c0.m15422x(intent)) {
            m15559v();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* renamed from: o */
    public static List<String> m15552o() {
        return m15553p(C3347a0.m15347a().getPackageName());
    }

    /* renamed from: p */
    public static List<String> m15553p(String str) {
        try {
            String[] strArr = C3347a0.m15347a().getPackageManager().getPackageInfo(str, 4096).requestedPermissions;
            return strArr == null ? Collections.emptyList() : Arrays.asList(strArr);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    /* renamed from: q */
    private void m15554q(Activity activity) {
        List<String> list;
        for (String str : this.f13775l) {
            if (m15556s(str)) {
                list = this.f13776m;
            } else {
                this.f13777n.add(str);
                if (!activity.shouldShowRequestPermissionRationale(str)) {
                    list = this.f13778o;
                }
            }
            list.add(str);
        }
    }

    /* renamed from: r */
    private static Pair<List<String>, List<String>> m15555r(String... strArr) {
        String[] m7466a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<String> m15552o = m15552o();
        for (String str : strArr) {
            boolean z = false;
            for (String str2 : C1468a.m7466a(str)) {
                if (m15552o.contains(str2)) {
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
    private static boolean m15556s(String str) {
        return Build.VERSION.SDK_INT < 23 || C0453b.m2465a(C3347a0.m15347a(), str) == 0;
    }

    /* renamed from: t */
    public static boolean m15557t() {
        return Settings.canDrawOverlays(C3347a0.m15347a());
    }

    /* renamed from: u */
    public static boolean m15558u() {
        return Settings.System.canWrite(C3347a0.m15347a());
    }

    /* renamed from: v */
    public static void m15559v() {
        Intent m15413o = C3358c0.m15413o(C3347a0.m15347a().getPackageName(), true);
        if (!C3358c0.m15422x(m15413o)) {
            return;
        }
        C3347a0.m15347a().startActivity(m15413o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public void m15560w(Activity activity) {
        m15554q(activity);
        m15534A();
    }

    /* renamed from: x */
    public static C3385p m15561x(String... strArr) {
        return new C3385p(strArr);
    }

    /* renamed from: y */
    private void m15562y(UtilsTransActivity utilsTransActivity, Runnable runnable) {
        m15554q(utilsTransActivity);
        this.f13769f.mo12685a(utilsTransActivity, new C3386a(runnable, utilsTransActivity));
    }

    /* renamed from: n */
    public C3385p mo12680n(AbstractC3387b abstractC3387b) {
        this.f13772i = abstractC3387b;
        return this;
    }

    /* renamed from: z */
    public void mo12681z() {
        String[] strArr = this.f13767d;
        if (strArr == null || strArr.length <= 0) {
            Log.w("PermissionUtils", "No permissions to request.");
            return;
        }
        this.f13774k = new LinkedHashSet();
        this.f13775l = new ArrayList();
        this.f13776m = new ArrayList();
        this.f13777n = new ArrayList();
        this.f13778o = new ArrayList();
        Pair<List<String>, List<String>> m15555r = m15555r(this.f13767d);
        this.f13774k.addAll((Collection) m15555r.first);
        this.f13777n.addAll((Collection) m15555r.second);
        if (Build.VERSION.SDK_INT < 23) {
            this.f13776m.addAll(this.f13774k);
        } else {
            for (String str : this.f13774k) {
                (m15556s(str) ? this.f13776m : this.f13775l).add(str);
            }
            if (!this.f13775l.isEmpty()) {
                m15537D();
                return;
            }
        }
        m15534A();
    }
}
