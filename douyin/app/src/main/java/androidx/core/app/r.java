package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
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
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.content.d;
import androidx.core.i.i;
import com.alipay.sdk.util.g;
import java.util.ArrayList;

/* compiled from: ShareCompat.java */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    public static final String f799a = "androidx.core.app.EXTRA_CALLING_PACKAGE";

    /* renamed from: b  reason: collision with root package name */
    public static final String f800b = "android.support.v4.app.EXTRA_CALLING_PACKAGE";

    /* renamed from: c  reason: collision with root package name */
    public static final String f801c = "androidx.core.app.EXTRA_CALLING_ACTIVITY";

    /* renamed from: d  reason: collision with root package name */
    public static final String f802d = "android.support.v4.app.EXTRA_CALLING_ACTIVITY";
    private static final String e = ".sharecompat_";

    /* compiled from: ShareCompat.java */
    /* loaded from: classes.dex */
    public static class a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final Context f803a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final Intent f804b = new Intent().setAction("android.intent.action.SEND");
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private CharSequence f805c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private ArrayList<String> f806d;
        @Nullable
        private ArrayList<String> e;
        @Nullable
        private ArrayList<String> f;
        @Nullable
        private ArrayList<Uri> g;

        private a(@NonNull Context context, @Nullable ComponentName componentName) {
            this.f803a = (Context) i.a(context);
            this.f804b.putExtra(r.f799a, context.getPackageName());
            this.f804b.putExtra(r.f800b, context.getPackageName());
            this.f804b.putExtra(r.f801c, componentName);
            this.f804b.putExtra(r.f802d, componentName);
            this.f804b.addFlags(524288);
        }

        @NonNull
        public static a a(@NonNull Activity activity) {
            return a((Context) i.a(activity), activity.getComponentName());
        }

        @NonNull
        Context b() {
            return this.f803a;
        }

        @NonNull
        public Intent c() {
            ArrayList<String> arrayList = this.f806d;
            if (arrayList != null) {
                a("android.intent.extra.EMAIL", arrayList);
                this.f806d = null;
            }
            ArrayList<String> arrayList2 = this.e;
            if (arrayList2 != null) {
                a("android.intent.extra.CC", arrayList2);
                this.e = null;
            }
            ArrayList<String> arrayList3 = this.f;
            if (arrayList3 != null) {
                a("android.intent.extra.BCC", arrayList3);
                this.f = null;
            }
            ArrayList<Uri> arrayList4 = this.g;
            boolean z = true;
            if (arrayList4 == null || arrayList4.size() <= 1) {
                z = false;
            }
            boolean equals = "android.intent.action.SEND_MULTIPLE".equals(this.f804b.getAction());
            if (!z && equals) {
                this.f804b.setAction("android.intent.action.SEND");
                ArrayList<Uri> arrayList5 = this.g;
                if (arrayList5 == null || arrayList5.isEmpty()) {
                    this.f804b.removeExtra("android.intent.extra.STREAM");
                } else {
                    this.f804b.putExtra("android.intent.extra.STREAM", this.g.get(0));
                }
                this.g = null;
            }
            if (z && !equals) {
                this.f804b.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<Uri> arrayList6 = this.g;
                if (arrayList6 == null || arrayList6.isEmpty()) {
                    this.f804b.removeExtra("android.intent.extra.STREAM");
                } else {
                    this.f804b.putParcelableArrayListExtra("android.intent.extra.STREAM", this.g);
                }
            }
            return this.f804b;
        }

        public void d() {
            this.f803a.startActivity(a());
        }

        @NonNull
        public a e(@Nullable String[] strArr) {
            this.f804b.putExtra("android.intent.extra.CC", strArr);
            return this;
        }

        @NonNull
        public a f(@Nullable String str) {
            this.f804b.setType(str);
            return this;
        }

        @NonNull
        private static a a(@NonNull Context context, @Nullable ComponentName componentName) {
            return new a(context, componentName);
        }

        @NonNull
        public a b(@Nullable CharSequence charSequence) {
            this.f804b.putExtra("android.intent.extra.TEXT", charSequence);
            return this;
        }

        @NonNull
        public a d(@Nullable String str) {
            this.f804b.putExtra(d.f833a, str);
            if (!this.f804b.hasExtra("android.intent.extra.TEXT")) {
                b(Html.fromHtml(str));
            }
            return this;
        }

        @NonNull
        public a e(@Nullable String str) {
            this.f804b.putExtra("android.intent.extra.SUBJECT", str);
            return this;
        }

        @NonNull
        public a f(@Nullable String[] strArr) {
            if (this.f806d != null) {
                this.f806d = null;
            }
            this.f804b.putExtra("android.intent.extra.EMAIL", strArr);
            return this;
        }

        private void a(String str, ArrayList<String> arrayList) {
            String[] stringArrayExtra = this.f804b.getStringArrayExtra(str);
            int length = stringArrayExtra != null ? stringArrayExtra.length : 0;
            String[] strArr = new String[arrayList.size() + length];
            arrayList.toArray(strArr);
            if (stringArrayExtra != null) {
                System.arraycopy(stringArrayExtra, 0, strArr, arrayList.size(), length);
            }
            this.f804b.putExtra(str, strArr);
        }

        @NonNull
        public a b(@Nullable Uri uri) {
            if (!"android.intent.action.SEND".equals(this.f804b.getAction())) {
                this.f804b.setAction("android.intent.action.SEND");
            }
            this.g = null;
            this.f804b.putExtra("android.intent.extra.STREAM", uri);
            return this;
        }

        @NonNull
        public a d(@Nullable String[] strArr) {
            this.f804b.putExtra("android.intent.extra.BCC", strArr);
            return this;
        }

        @NonNull
        public a b(@NonNull String str) {
            if (this.e == null) {
                this.e = new ArrayList<>();
            }
            this.e.add(str);
            return this;
        }

        private void a(@Nullable String str, @NonNull String[] strArr) {
            Intent c2 = c();
            String[] stringArrayExtra = c2.getStringArrayExtra(str);
            int length = stringArrayExtra != null ? stringArrayExtra.length : 0;
            String[] strArr2 = new String[strArr.length + length];
            if (stringArrayExtra != null) {
                System.arraycopy(stringArrayExtra, 0, strArr2, 0, length);
            }
            System.arraycopy(strArr, 0, strArr2, length, strArr.length);
            c2.putExtra(str, strArr2);
        }

        @NonNull
        public a b(@NonNull String[] strArr) {
            a("android.intent.extra.CC", strArr);
            return this;
        }

        @NonNull
        public Intent a() {
            return Intent.createChooser(c(), this.f805c);
        }

        @NonNull
        public a a(@Nullable CharSequence charSequence) {
            this.f805c = charSequence;
            return this;
        }

        @NonNull
        public a a(@StringRes int i) {
            return a(this.f803a.getText(i));
        }

        @NonNull
        public a a(@NonNull Uri uri) {
            Uri uri2 = (Uri) this.f804b.getParcelableExtra("android.intent.extra.STREAM");
            if (this.g == null && uri2 == null) {
                return b(uri);
            }
            if (this.g == null) {
                this.g = new ArrayList<>();
            }
            if (uri2 != null) {
                this.f804b.removeExtra("android.intent.extra.STREAM");
                this.g.add(uri2);
            }
            this.g.add(uri);
            return this;
        }

        @NonNull
        public a c(@NonNull String str) {
            if (this.f806d == null) {
                this.f806d = new ArrayList<>();
            }
            this.f806d.add(str);
            return this;
        }

        @NonNull
        public a c(@NonNull String[] strArr) {
            a("android.intent.extra.EMAIL", strArr);
            return this;
        }

        @NonNull
        public a a(@NonNull String str) {
            if (this.f == null) {
                this.f = new ArrayList<>();
            }
            this.f.add(str);
            return this;
        }

        @NonNull
        public a a(@NonNull String[] strArr) {
            a("android.intent.extra.BCC", strArr);
            return this;
        }
    }

    /* compiled from: ShareCompat.java */
    /* loaded from: classes.dex */
    public static class b {
        private static final String f = "IntentReader";
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final Context f807a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final Intent f808b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final String f809c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private final ComponentName f810d;
        @Nullable
        private ArrayList<Uri> e;

        private b(@NonNull Context context, @NonNull Intent intent) {
            this.f807a = (Context) i.a(context);
            this.f808b = (Intent) i.a(intent);
            this.f809c = r.b(intent);
            this.f810d = r.a(intent);
        }

        @NonNull
        public static b a(@NonNull Activity activity) {
            return a((Context) i.a(activity), activity.getIntent());
        }

        @Nullable
        public Drawable b() {
            if (this.f810d == null) {
                return null;
            }
            try {
                return this.f807a.getPackageManager().getActivityIcon(this.f810d);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e(f, "Could not retrieve icon for calling activity", e);
                return null;
            }
        }

        @Nullable
        public Drawable c() {
            if (this.f809c == null) {
                return null;
            }
            try {
                return this.f807a.getPackageManager().getApplicationIcon(this.f809c);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e(f, "Could not retrieve icon for calling application", e);
                return null;
            }
        }

        @Nullable
        public CharSequence d() {
            if (this.f809c == null) {
                return null;
            }
            PackageManager packageManager = this.f807a.getPackageManager();
            try {
                return packageManager.getApplicationLabel(packageManager.getApplicationInfo(this.f809c, 0));
            } catch (PackageManager.NameNotFoundException e) {
                Log.e(f, "Could not retrieve label for calling application", e);
                return null;
            }
        }

        @Nullable
        public String e() {
            return this.f809c;
        }

        @Nullable
        public String[] f() {
            return this.f808b.getStringArrayExtra("android.intent.extra.BCC");
        }

        @Nullable
        public String[] g() {
            return this.f808b.getStringArrayExtra("android.intent.extra.CC");
        }

        @Nullable
        public String[] h() {
            return this.f808b.getStringArrayExtra("android.intent.extra.EMAIL");
        }

        @Nullable
        public String i() {
            String stringExtra = this.f808b.getStringExtra(d.f833a);
            if (stringExtra != null) {
                return stringExtra;
            }
            CharSequence m = m();
            if (m instanceof Spanned) {
                return Html.toHtml((Spanned) m);
            }
            if (m == null) {
                return stringExtra;
            }
            if (Build.VERSION.SDK_INT >= 16) {
                return Html.escapeHtml(m);
            }
            StringBuilder sb = new StringBuilder();
            a(sb, m, 0, m.length());
            return sb.toString();
        }

        @Nullable
        public Uri j() {
            return (Uri) this.f808b.getParcelableExtra("android.intent.extra.STREAM");
        }

        public int k() {
            if (this.e == null && o()) {
                this.e = this.f808b.getParcelableArrayListExtra("android.intent.extra.STREAM");
            }
            ArrayList<Uri> arrayList = this.e;
            if (arrayList != null) {
                return arrayList.size();
            }
            return this.f808b.hasExtra("android.intent.extra.STREAM") ? 1 : 0;
        }

        @Nullable
        public String l() {
            return this.f808b.getStringExtra("android.intent.extra.SUBJECT");
        }

        @Nullable
        public CharSequence m() {
            return this.f808b.getCharSequenceExtra("android.intent.extra.TEXT");
        }

        @Nullable
        public String n() {
            return this.f808b.getType();
        }

        public boolean o() {
            return "android.intent.action.SEND_MULTIPLE".equals(this.f808b.getAction());
        }

        public boolean p() {
            String action = this.f808b.getAction();
            return "android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action);
        }

        public boolean q() {
            return "android.intent.action.SEND".equals(this.f808b.getAction());
        }

        @NonNull
        private static b a(@NonNull Context context, @NonNull Intent intent) {
            return new b(context, intent);
        }

        private static void a(StringBuilder sb, CharSequence charSequence, int i, int i2) {
            while (i < i2) {
                char charAt = charSequence.charAt(i);
                if (charAt == '<') {
                    sb.append("&lt;");
                } else if (charAt == '>') {
                    sb.append("&gt;");
                } else if (charAt == '&') {
                    sb.append("&amp;");
                } else if (charAt > '~' || charAt < ' ') {
                    sb.append("&#");
                    sb.append((int) charAt);
                    sb.append(g.f3193b);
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

        @Nullable
        public Uri a(int i) {
            if (this.e == null && o()) {
                this.e = this.f808b.getParcelableArrayListExtra("android.intent.extra.STREAM");
            }
            ArrayList<Uri> arrayList = this.e;
            if (arrayList != null) {
                return arrayList.get(i);
            }
            if (i == 0) {
                return (Uri) this.f808b.getParcelableExtra("android.intent.extra.STREAM");
            }
            throw new IndexOutOfBoundsException("Stream items available: " + k() + " index requested: " + i);
        }

        @Nullable
        public ComponentName a() {
            return this.f810d;
        }
    }

    private r() {
    }

    @Nullable
    public static ComponentName a(@NonNull Activity activity) {
        Intent intent = activity.getIntent();
        ComponentName callingActivity = activity.getCallingActivity();
        return callingActivity == null ? a(intent) : callingActivity;
    }

    @Nullable
    public static String b(@NonNull Activity activity) {
        Intent intent = activity.getIntent();
        String callingPackage = activity.getCallingPackage();
        return (callingPackage != null || intent == null) ? callingPackage : b(intent);
    }

    @Nullable
    static ComponentName a(@NonNull Intent intent) {
        ComponentName componentName = (ComponentName) intent.getParcelableExtra(f801c);
        return componentName == null ? (ComponentName) intent.getParcelableExtra(f802d) : componentName;
    }

    @Nullable
    static String b(@NonNull Intent intent) {
        String stringExtra = intent.getStringExtra(f799a);
        return stringExtra == null ? intent.getStringExtra(f800b) : stringExtra;
    }

    public static void a(@NonNull MenuItem menuItem, @NonNull a aVar) {
        ShareActionProvider shareActionProvider;
        ActionProvider actionProvider = menuItem.getActionProvider();
        if (!(actionProvider instanceof ShareActionProvider)) {
            shareActionProvider = new ShareActionProvider(aVar.b());
        } else {
            shareActionProvider = (ShareActionProvider) actionProvider;
        }
        shareActionProvider.setShareHistoryFileName(e + aVar.b().getClass().getName());
        shareActionProvider.setShareIntent(aVar.c());
        menuItem.setActionProvider(shareActionProvider);
        if (Build.VERSION.SDK_INT < 16 && !menuItem.hasSubMenu()) {
            menuItem.setIntent(aVar.a());
        }
    }

    public static void a(@NonNull Menu menu, @IdRes int i, @NonNull a aVar) {
        MenuItem findItem = menu.findItem(i);
        if (findItem != null) {
            a(findItem, aVar);
            return;
        }
        throw new IllegalArgumentException("Could not find menu item with id " + i + " in the supplied menu");
    }
}
