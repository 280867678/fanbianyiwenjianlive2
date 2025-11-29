package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.util.Log;
import android.view.ActionProvider;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ShareActionProvider;
import androidx.annotation.StringRes;
import androidx.core.content.IntentCompat;
import com.alipay.sdk.util.C1493g;
import java.util.ArrayList;

/* renamed from: androidx.core.app.r */
/* loaded from: classes.dex */
public final class ShareCompat {

    /* renamed from: a */
    public static final String f3242a = "androidx.core.app.EXTRA_CALLING_PACKAGE";

    /* renamed from: b */
    public static final String f3243b = "android.support.v4.app.EXTRA_CALLING_PACKAGE";

    /* renamed from: c */
    public static final String f3244c = "androidx.core.app.EXTRA_CALLING_ACTIVITY";

    /* renamed from: d */
    public static final String f3245d = "android.support.v4.app.EXTRA_CALLING_ACTIVITY";

    /* renamed from: e */
    private static final String f3246e = ".sharecompat_";

    private ShareCompat() {
    }

    /* renamed from: a */
    public static String m36053a(Activity activity) {
        String callingPackage = activity.getCallingPackage();
        if (callingPackage != null) {
            return callingPackage;
        }
        String stringExtra = activity.getIntent().getStringExtra(f3242a);
        return stringExtra == null ? activity.getIntent().getStringExtra(f3243b) : stringExtra;
    }

    /* renamed from: b */
    public static ComponentName m36050b(Activity activity) {
        ComponentName callingActivity = activity.getCallingActivity();
        if (callingActivity != null) {
            return callingActivity;
        }
        ComponentName componentName = (ComponentName) activity.getIntent().getParcelableExtra(f3244c);
        return componentName == null ? (ComponentName) activity.getIntent().getParcelableExtra(f3245d) : componentName;
    }

    /* renamed from: a */
    public static void m36051a(MenuItem menuItem, C0382a aVar) {
        ShareActionProvider shareActionProvider;
        ActionProvider actionProvider = menuItem.getActionProvider();
        if (!(actionProvider instanceof ShareActionProvider)) {
            shareActionProvider = new ShareActionProvider(aVar.m36040b());
        } else {
            shareActionProvider = (ShareActionProvider) actionProvider;
        }
        shareActionProvider.setShareHistoryFileName(f3246e + aVar.m36040b().getClass().getName());
        shareActionProvider.setShareIntent(aVar.m36049a());
        menuItem.setActionProvider(shareActionProvider);
        if (Build.VERSION.SDK_INT < 16 && !menuItem.hasSubMenu()) {
            menuItem.setIntent(aVar.m36035c());
        }
    }

    /* renamed from: a */
    public static void m36052a(Menu menu, int i, C0382a aVar) {
        MenuItem findItem = menu.findItem(i);
        if (findItem != null) {
            m36051a(findItem, aVar);
            return;
        }
        throw new IllegalArgumentException("Could not find menu item with id " + i + " in the supplied menu");
    }

    /* compiled from: ShareCompat.java */
    /* renamed from: androidx.core.app.r$a */
    /* loaded from: classes.dex */
    public static class C0382a {

        /* renamed from: a */
        private Activity f3247a;

        /* renamed from: b */
        private Intent f3248b = new Intent().setAction("android.intent.action.SEND");

        /* renamed from: c */
        private CharSequence f3249c;

        /* renamed from: d */
        private ArrayList<String> f3250d;

        /* renamed from: e */
        private ArrayList<String> f3251e;

        /* renamed from: f */
        private ArrayList<String> f3252f;

        /* renamed from: g */
        private ArrayList<Uri> f3253g;

        /* renamed from: a */
        public static C0382a m36047a(Activity activity) {
            return new C0382a(activity);
        }

        private C0382a(Activity activity) {
            this.f3247a = activity;
            this.f3248b.putExtra(ShareCompat.f3242a, activity.getPackageName());
            this.f3248b.putExtra(ShareCompat.f3243b, activity.getPackageName());
            this.f3248b.putExtra(ShareCompat.f3244c, activity.getComponentName());
            this.f3248b.putExtra(ShareCompat.f3245d, activity.getComponentName());
            this.f3248b.addFlags(524288);
        }

        /* renamed from: a */
        public Intent m36049a() {
            ArrayList<String> arrayList = this.f3250d;
            if (arrayList != null) {
                m36043a("android.intent.extra.EMAIL", arrayList);
                this.f3250d = null;
            }
            ArrayList<String> arrayList2 = this.f3251e;
            if (arrayList2 != null) {
                m36043a("android.intent.extra.CC", arrayList2);
                this.f3251e = null;
            }
            ArrayList<String> arrayList3 = this.f3252f;
            if (arrayList3 != null) {
                m36043a("android.intent.extra.BCC", arrayList3);
                this.f3252f = null;
            }
            ArrayList<Uri> arrayList4 = this.f3253g;
            boolean z = true;
            if (arrayList4 == null || arrayList4.size() <= 1) {
                z = false;
            }
            boolean equals = this.f3248b.getAction().equals("android.intent.action.SEND_MULTIPLE");
            if (!z && equals) {
                this.f3248b.setAction("android.intent.action.SEND");
                ArrayList<Uri> arrayList5 = this.f3253g;
                if (arrayList5 == null || arrayList5.isEmpty()) {
                    this.f3248b.removeExtra("android.intent.extra.STREAM");
                } else {
                    this.f3248b.putExtra("android.intent.extra.STREAM", this.f3253g.get(0));
                }
                this.f3253g = null;
            }
            if (z && !equals) {
                this.f3248b.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<Uri> arrayList6 = this.f3253g;
                if (arrayList6 == null || arrayList6.isEmpty()) {
                    this.f3248b.removeExtra("android.intent.extra.STREAM");
                } else {
                    this.f3248b.putParcelableArrayListExtra("android.intent.extra.STREAM", this.f3253g);
                }
            }
            return this.f3248b;
        }

        /* renamed from: b */
        Activity m36040b() {
            return this.f3247a;
        }

        /* renamed from: a */
        private void m36043a(String str, ArrayList<String> arrayList) {
            String[] stringArrayExtra = this.f3248b.getStringArrayExtra(str);
            int length = stringArrayExtra != null ? stringArrayExtra.length : 0;
            String[] strArr = new String[arrayList.size() + length];
            arrayList.toArray(strArr);
            if (stringArrayExtra != null) {
                System.arraycopy(stringArrayExtra, 0, strArr, arrayList.size(), length);
            }
            this.f3248b.putExtra(str, strArr);
        }

        /* renamed from: a */
        private void m36042a(String str, String[] strArr) {
            Intent a = m36049a();
            String[] stringArrayExtra = a.getStringArrayExtra(str);
            int length = stringArrayExtra != null ? stringArrayExtra.length : 0;
            String[] strArr2 = new String[strArr.length + length];
            if (stringArrayExtra != null) {
                System.arraycopy(stringArrayExtra, 0, strArr2, 0, length);
            }
            System.arraycopy(strArr, 0, strArr2, length, strArr.length);
            a.putExtra(str, strArr2);
        }

        /* renamed from: c */
        public Intent m36035c() {
            return Intent.createChooser(m36049a(), this.f3249c);
        }

        /* renamed from: d */
        public void m36032d() {
            this.f3247a.startActivity(m36035c());
        }

        /* renamed from: a */
        public C0382a m36045a(CharSequence charSequence) {
            this.f3249c = charSequence;
            return this;
        }

        /* renamed from: a */
        public C0382a m36048a(@StringRes int i) {
            return m36045a(this.f3247a.getText(i));
        }

        /* renamed from: a */
        public C0382a m36044a(String str) {
            this.f3248b.setType(str);
            return this;
        }

        /* renamed from: b */
        public C0382a m36038b(CharSequence charSequence) {
            this.f3248b.putExtra("android.intent.extra.TEXT", charSequence);
            return this;
        }

        /* renamed from: b */
        public C0382a m36037b(String str) {
            this.f3248b.putExtra(IntentCompat.f3301a, str);
            if (!this.f3248b.hasExtra("android.intent.extra.TEXT")) {
                m36038b(Html.fromHtml(str));
            }
            return this;
        }

        /* renamed from: a */
        public C0382a m36046a(Uri uri) {
            if (!this.f3248b.getAction().equals("android.intent.action.SEND")) {
                this.f3248b.setAction("android.intent.action.SEND");
            }
            this.f3253g = null;
            this.f3248b.putExtra("android.intent.extra.STREAM", uri);
            return this;
        }

        /* renamed from: b */
        public C0382a m36039b(Uri uri) {
            Uri uri2 = (Uri) this.f3248b.getParcelableExtra("android.intent.extra.STREAM");
            if (this.f3253g == null && uri2 == null) {
                return m36046a(uri);
            }
            if (this.f3253g == null) {
                this.f3253g = new ArrayList<>();
            }
            if (uri2 != null) {
                this.f3248b.removeExtra("android.intent.extra.STREAM");
                this.f3253g.add(uri2);
            }
            this.f3253g.add(uri);
            return this;
        }

        /* renamed from: a */
        public C0382a m36041a(String[] strArr) {
            if (this.f3250d != null) {
                this.f3250d = null;
            }
            this.f3248b.putExtra("android.intent.extra.EMAIL", strArr);
            return this;
        }

        /* renamed from: c */
        public C0382a m36034c(String str) {
            if (this.f3250d == null) {
                this.f3250d = new ArrayList<>();
            }
            this.f3250d.add(str);
            return this;
        }

        /* renamed from: b */
        public C0382a m36036b(String[] strArr) {
            m36042a("android.intent.extra.EMAIL", strArr);
            return this;
        }

        /* renamed from: c */
        public C0382a m36033c(String[] strArr) {
            this.f3248b.putExtra("android.intent.extra.CC", strArr);
            return this;
        }

        /* renamed from: d */
        public C0382a m36031d(String str) {
            if (this.f3251e == null) {
                this.f3251e = new ArrayList<>();
            }
            this.f3251e.add(str);
            return this;
        }

        /* renamed from: d */
        public C0382a m36030d(String[] strArr) {
            m36042a("android.intent.extra.CC", strArr);
            return this;
        }

        /* renamed from: e */
        public C0382a m36028e(String[] strArr) {
            this.f3248b.putExtra("android.intent.extra.BCC", strArr);
            return this;
        }

        /* renamed from: e */
        public C0382a m36029e(String str) {
            if (this.f3252f == null) {
                this.f3252f = new ArrayList<>();
            }
            this.f3252f.add(str);
            return this;
        }

        /* renamed from: f */
        public C0382a m36026f(String[] strArr) {
            m36042a("android.intent.extra.BCC", strArr);
            return this;
        }

        /* renamed from: f */
        public C0382a m36027f(String str) {
            this.f3248b.putExtra("android.intent.extra.SUBJECT", str);
            return this;
        }
    }

    /* compiled from: ShareCompat.java */
    /* renamed from: androidx.core.app.r$b */
    /* loaded from: classes.dex */
    public static class C0383b {

        /* renamed from: a */
        private static final String f3254a = "IntentReader";

        /* renamed from: b */
        private Activity f3255b;

        /* renamed from: c */
        private Intent f3256c;

        /* renamed from: d */
        private String f3257d;

        /* renamed from: e */
        private ComponentName f3258e;

        /* renamed from: f */
        private ArrayList<Uri> f3259f;

        /* renamed from: a */
        public static C0383b m36023a(Activity activity) {
            return new C0383b(activity);
        }

        private C0383b(Activity activity) {
            this.f3255b = activity;
            this.f3256c = activity.getIntent();
            this.f3257d = ShareCompat.m36053a(activity);
            this.f3258e = ShareCompat.m36050b(activity);
        }

        /* renamed from: a */
        public boolean m36025a() {
            String action = this.f3256c.getAction();
            return "android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action);
        }

        /* renamed from: b */
        public boolean m36021b() {
            return "android.intent.action.SEND".equals(this.f3256c.getAction());
        }

        /* renamed from: c */
        public boolean m36020c() {
            return "android.intent.action.SEND_MULTIPLE".equals(this.f3256c.getAction());
        }

        /* renamed from: d */
        public String m36019d() {
            return this.f3256c.getType();
        }

        /* renamed from: e */
        public CharSequence m36018e() {
            return this.f3256c.getCharSequenceExtra("android.intent.extra.TEXT");
        }

        /* renamed from: f */
        public String m36017f() {
            String stringExtra = this.f3256c.getStringExtra(IntentCompat.f3301a);
            if (stringExtra != null) {
                return stringExtra;
            }
            CharSequence e = m36018e();
            if (e instanceof Spanned) {
                return Html.toHtml((Spanned) e);
            }
            if (e == null) {
                return stringExtra;
            }
            if (Build.VERSION.SDK_INT >= 16) {
                return Html.escapeHtml(e);
            }
            StringBuilder sb = new StringBuilder();
            m36022a(sb, e, 0, e.length());
            return sb.toString();
        }

        /* renamed from: a */
        private static void m36022a(StringBuilder sb, CharSequence charSequence, int i, int i2) {
            while (i < i2) {
                char charAt = charSequence.charAt(i);
                if (charAt == '<') {
                    sb.append("&lt;");
                } else if (charAt == '>') {
                    sb.append("&gt;");
                } else if (charAt == '&') {
                    sb.append("&amp;");
                } else if (charAt > '~' || charAt < ' ') {
                    sb.append("&#" + ((int) charAt) + C1493g.f10006b);
                } else if (charAt == ' ') {
                    while (true) {
                        int i3 = i + 1;
                        if (i3 >= i2 || charSequence.charAt(i3) != ' ') {
                            break;
                        }
                        sb.append("&nbsp;");
                        i = i3;
                    }
                    sb.append(' ');
                } else {
                    sb.append(charAt);
                }
                i++;
            }
        }

        /* renamed from: g */
        public Uri m36016g() {
            return (Uri) this.f3256c.getParcelableExtra("android.intent.extra.STREAM");
        }

        /* renamed from: a */
        public Uri m36024a(int i) {
            if (this.f3259f == null && m36020c()) {
                this.f3259f = this.f3256c.getParcelableArrayListExtra("android.intent.extra.STREAM");
            }
            ArrayList<Uri> arrayList = this.f3259f;
            if (arrayList != null) {
                return arrayList.get(i);
            }
            if (i == 0) {
                return (Uri) this.f3256c.getParcelableExtra("android.intent.extra.STREAM");
            }
            throw new IndexOutOfBoundsException("Stream items available: " + m36015h() + " index requested: " + i);
        }

        /* renamed from: h */
        public int m36015h() {
            if (this.f3259f == null && m36020c()) {
                this.f3259f = this.f3256c.getParcelableArrayListExtra("android.intent.extra.STREAM");
            }
            ArrayList<Uri> arrayList = this.f3259f;
            if (arrayList != null) {
                return arrayList.size();
            }
            return this.f3256c.hasExtra("android.intent.extra.STREAM") ? 1 : 0;
        }

        /* renamed from: i */
        public String[] m36014i() {
            return this.f3256c.getStringArrayExtra("android.intent.extra.EMAIL");
        }

        /* renamed from: j */
        public String[] m36013j() {
            return this.f3256c.getStringArrayExtra("android.intent.extra.CC");
        }

        /* renamed from: k */
        public String[] m36012k() {
            return this.f3256c.getStringArrayExtra("android.intent.extra.BCC");
        }

        /* renamed from: l */
        public String m36011l() {
            return this.f3256c.getStringExtra("android.intent.extra.SUBJECT");
        }

        /* renamed from: m */
        public String m36010m() {
            return this.f3257d;
        }

        /* renamed from: n */
        public ComponentName m36009n() {
            return this.f3258e;
        }

        /* renamed from: o */
        public Drawable m36008o() {
            if (this.f3258e == null) {
                return null;
            }
            try {
                return this.f3255b.getPackageManager().getActivityIcon(this.f3258e);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e(f3254a, "Could not retrieve icon for calling activity", e);
                return null;
            }
        }

        /* renamed from: p */
        public Drawable m36007p() {
            if (this.f3257d == null) {
                return null;
            }
            try {
                return this.f3255b.getPackageManager().getApplicationIcon(this.f3257d);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e(f3254a, "Could not retrieve icon for calling application", e);
                return null;
            }
        }

        /* renamed from: q */
        public CharSequence m36006q() {
            if (this.f3257d == null) {
                return null;
            }
            PackageManager packageManager = this.f3255b.getPackageManager();
            try {
                return packageManager.getApplicationLabel(packageManager.getApplicationInfo(this.f3257d, 0));
            } catch (PackageManager.NameNotFoundException e) {
                Log.e(f3254a, "Could not retrieve label for calling application", e);
                return null;
            }
        }
    }
}
