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
import androidx.core.content.IntentCompat;
import androidx.core.p032h.Preconditions;
import com.alipay.sdk.util.C1705g;
import java.util.ArrayList;

/* renamed from: androidx.core.app.r */
/* loaded from: classes.dex */
public final class ShareCompat {

    /* renamed from: a */
    public static final String f4599a = "androidx.core.app.EXTRA_CALLING_PACKAGE";

    /* renamed from: b */
    public static final String f4600b = "android.support.v4.app.EXTRA_CALLING_PACKAGE";

    /* renamed from: c */
    public static final String f4601c = "androidx.core.app.EXTRA_CALLING_ACTIVITY";

    /* renamed from: d */
    public static final String f4602d = "android.support.v4.app.EXTRA_CALLING_ACTIVITY";

    /* renamed from: e */
    private static final String f4603e = ".sharecompat_";

    private ShareCompat() {
    }

    @Nullable
    /* renamed from: a */
    public static String m39854a(@NonNull Activity activity) {
        Intent intent = activity.getIntent();
        String callingPackage = activity.getCallingPackage();
        return (callingPackage != null || intent == null) ? callingPackage : m39853a(intent);
    }

    @Nullable
    /* renamed from: a */
    static String m39853a(@NonNull Intent intent) {
        String stringExtra = intent.getStringExtra(f4599a);
        return stringExtra == null ? intent.getStringExtra(f4600b) : stringExtra;
    }

    @Nullable
    /* renamed from: b */
    public static ComponentName m39850b(@NonNull Activity activity) {
        Intent intent = activity.getIntent();
        ComponentName callingActivity = activity.getCallingActivity();
        return callingActivity == null ? m39849b(intent) : callingActivity;
    }

    @Nullable
    /* renamed from: b */
    static ComponentName m39849b(@NonNull Intent intent) {
        ComponentName componentName = (ComponentName) intent.getParcelableExtra(f4601c);
        return componentName == null ? (ComponentName) intent.getParcelableExtra(f4602d) : componentName;
    }

    /* renamed from: a */
    public static void m39851a(@NonNull MenuItem menuItem, @NonNull C0498a aVar) {
        ShareActionProvider shareActionProvider;
        ActionProvider actionProvider = menuItem.getActionProvider();
        if (!(actionProvider instanceof ShareActionProvider)) {
            shareActionProvider = new ShareActionProvider(aVar.m39838b());
        } else {
            shareActionProvider = (ShareActionProvider) actionProvider;
        }
        shareActionProvider.setShareHistoryFileName(f4603e + aVar.m39838b().getClass().getName());
        shareActionProvider.setShareIntent(aVar.m39848a());
        menuItem.setActionProvider(shareActionProvider);
        if (Build.VERSION.SDK_INT < 16 && !menuItem.hasSubMenu()) {
            menuItem.setIntent(aVar.m39833c());
        }
    }

    /* renamed from: a */
    public static void m39852a(@NonNull Menu menu, @IdRes int i, @NonNull C0498a aVar) {
        MenuItem findItem = menu.findItem(i);
        if (findItem != null) {
            m39851a(findItem, aVar);
            return;
        }
        throw new IllegalArgumentException("Could not find menu item with id " + i + " in the supplied menu");
    }

    /* compiled from: ShareCompat.java */
    /* renamed from: androidx.core.app.r$a */
    /* loaded from: classes.dex */
    public static class C0498a {
        @NonNull

        /* renamed from: a */
        private final Context f4604a;
        @NonNull

        /* renamed from: b */
        private final Intent f4605b = new Intent().setAction("android.intent.action.SEND");
        @Nullable

        /* renamed from: c */
        private CharSequence f4606c;
        @Nullable

        /* renamed from: d */
        private ArrayList<String> f4607d;
        @Nullable

        /* renamed from: e */
        private ArrayList<String> f4608e;
        @Nullable

        /* renamed from: f */
        private ArrayList<String> f4609f;
        @Nullable

        /* renamed from: g */
        private ArrayList<Uri> f4610g;

        @NonNull
        /* renamed from: a */
        public static C0498a m39846a(@NonNull Activity activity) {
            return m39845a((Context) Preconditions.m39339a(activity), activity.getComponentName());
        }

        @NonNull
        /* renamed from: a */
        private static C0498a m39845a(@NonNull Context context, @Nullable ComponentName componentName) {
            return new C0498a(context, componentName);
        }

        private C0498a(@NonNull Context context, @Nullable ComponentName componentName) {
            this.f4604a = (Context) Preconditions.m39339a(context);
            this.f4605b.putExtra(ShareCompat.f4599a, context.getPackageName());
            this.f4605b.putExtra(ShareCompat.f4600b, context.getPackageName());
            this.f4605b.putExtra(ShareCompat.f4601c, componentName);
            this.f4605b.putExtra(ShareCompat.f4602d, componentName);
            this.f4605b.addFlags(524288);
        }

        @NonNull
        /* renamed from: a */
        public Intent m39848a() {
            ArrayList<String> arrayList = this.f4607d;
            if (arrayList != null) {
                m39841a("android.intent.extra.EMAIL", arrayList);
                this.f4607d = null;
            }
            ArrayList<String> arrayList2 = this.f4608e;
            if (arrayList2 != null) {
                m39841a("android.intent.extra.CC", arrayList2);
                this.f4608e = null;
            }
            ArrayList<String> arrayList3 = this.f4609f;
            if (arrayList3 != null) {
                m39841a("android.intent.extra.BCC", arrayList3);
                this.f4609f = null;
            }
            ArrayList<Uri> arrayList4 = this.f4610g;
            boolean z = true;
            if (arrayList4 == null || arrayList4.size() <= 1) {
                z = false;
            }
            boolean equals = "android.intent.action.SEND_MULTIPLE".equals(this.f4605b.getAction());
            if (!z && equals) {
                this.f4605b.setAction("android.intent.action.SEND");
                ArrayList<Uri> arrayList5 = this.f4610g;
                if (arrayList5 == null || arrayList5.isEmpty()) {
                    this.f4605b.removeExtra("android.intent.extra.STREAM");
                } else {
                    this.f4605b.putExtra("android.intent.extra.STREAM", this.f4610g.get(0));
                }
                this.f4610g = null;
            }
            if (z && !equals) {
                this.f4605b.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<Uri> arrayList6 = this.f4610g;
                if (arrayList6 == null || arrayList6.isEmpty()) {
                    this.f4605b.removeExtra("android.intent.extra.STREAM");
                } else {
                    this.f4605b.putParcelableArrayListExtra("android.intent.extra.STREAM", this.f4610g);
                }
            }
            return this.f4605b;
        }

        @NonNull
        /* renamed from: b */
        Context m39838b() {
            return this.f4604a;
        }

        /* renamed from: a */
        private void m39841a(String str, ArrayList<String> arrayList) {
            String[] stringArrayExtra = this.f4605b.getStringArrayExtra(str);
            int length = stringArrayExtra != null ? stringArrayExtra.length : 0;
            String[] strArr = new String[arrayList.size() + length];
            arrayList.toArray(strArr);
            if (stringArrayExtra != null) {
                System.arraycopy(stringArrayExtra, 0, strArr, arrayList.size(), length);
            }
            this.f4605b.putExtra(str, strArr);
        }

        /* renamed from: a */
        private void m39840a(@Nullable String str, @NonNull String[] strArr) {
            Intent a = m39848a();
            String[] stringArrayExtra = a.getStringArrayExtra(str);
            int length = stringArrayExtra != null ? stringArrayExtra.length : 0;
            String[] strArr2 = new String[strArr.length + length];
            if (stringArrayExtra != null) {
                System.arraycopy(stringArrayExtra, 0, strArr2, 0, length);
            }
            System.arraycopy(strArr, 0, strArr2, length, strArr.length);
            a.putExtra(str, strArr2);
        }

        @NonNull
        /* renamed from: c */
        public Intent m39833c() {
            return Intent.createChooser(m39848a(), this.f4606c);
        }

        /* renamed from: d */
        public void m39830d() {
            this.f4604a.startActivity(m39833c());
        }

        @NonNull
        /* renamed from: a */
        public C0498a m39843a(@Nullable CharSequence charSequence) {
            this.f4606c = charSequence;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0498a m39847a(@StringRes int i) {
            return m39843a(this.f4604a.getText(i));
        }

        @NonNull
        /* renamed from: a */
        public C0498a m39842a(@Nullable String str) {
            this.f4605b.setType(str);
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C0498a m39836b(@Nullable CharSequence charSequence) {
            this.f4605b.putExtra("android.intent.extra.TEXT", charSequence);
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C0498a m39835b(@Nullable String str) {
            this.f4605b.putExtra(IntentCompat.f4658a, str);
            if (!this.f4605b.hasExtra("android.intent.extra.TEXT")) {
                m39836b(Html.fromHtml(str));
            }
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0498a m39844a(@Nullable Uri uri) {
            if (!"android.intent.action.SEND".equals(this.f4605b.getAction())) {
                this.f4605b.setAction("android.intent.action.SEND");
            }
            this.f4610g = null;
            this.f4605b.putExtra("android.intent.extra.STREAM", uri);
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C0498a m39837b(@NonNull Uri uri) {
            Uri uri2 = (Uri) this.f4605b.getParcelableExtra("android.intent.extra.STREAM");
            if (this.f4610g == null && uri2 == null) {
                return m39844a(uri);
            }
            if (this.f4610g == null) {
                this.f4610g = new ArrayList<>();
            }
            if (uri2 != null) {
                this.f4605b.removeExtra("android.intent.extra.STREAM");
                this.f4610g.add(uri2);
            }
            this.f4610g.add(uri);
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0498a m39839a(@Nullable String[] strArr) {
            if (this.f4607d != null) {
                this.f4607d = null;
            }
            this.f4605b.putExtra("android.intent.extra.EMAIL", strArr);
            return this;
        }

        @NonNull
        /* renamed from: c */
        public C0498a m39832c(@NonNull String str) {
            if (this.f4607d == null) {
                this.f4607d = new ArrayList<>();
            }
            this.f4607d.add(str);
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C0498a m39834b(@NonNull String[] strArr) {
            m39840a("android.intent.extra.EMAIL", strArr);
            return this;
        }

        @NonNull
        /* renamed from: c */
        public C0498a m39831c(@Nullable String[] strArr) {
            this.f4605b.putExtra("android.intent.extra.CC", strArr);
            return this;
        }

        @NonNull
        /* renamed from: d */
        public C0498a m39829d(@NonNull String str) {
            if (this.f4608e == null) {
                this.f4608e = new ArrayList<>();
            }
            this.f4608e.add(str);
            return this;
        }

        @NonNull
        /* renamed from: d */
        public C0498a m39828d(@NonNull String[] strArr) {
            m39840a("android.intent.extra.CC", strArr);
            return this;
        }

        @NonNull
        /* renamed from: e */
        public C0498a m39826e(@Nullable String[] strArr) {
            this.f4605b.putExtra("android.intent.extra.BCC", strArr);
            return this;
        }

        @NonNull
        /* renamed from: e */
        public C0498a m39827e(@NonNull String str) {
            if (this.f4609f == null) {
                this.f4609f = new ArrayList<>();
            }
            this.f4609f.add(str);
            return this;
        }

        @NonNull
        /* renamed from: f */
        public C0498a m39824f(@NonNull String[] strArr) {
            m39840a("android.intent.extra.BCC", strArr);
            return this;
        }

        @NonNull
        /* renamed from: f */
        public C0498a m39825f(@Nullable String str) {
            this.f4605b.putExtra("android.intent.extra.SUBJECT", str);
            return this;
        }
    }

    /* compiled from: ShareCompat.java */
    /* renamed from: androidx.core.app.r$b */
    /* loaded from: classes.dex */
    public static class C0499b {

        /* renamed from: a */
        private static final String f4611a = "IntentReader";
        @NonNull

        /* renamed from: b */
        private final Context f4612b;
        @NonNull

        /* renamed from: c */
        private final Intent f4613c;
        @Nullable

        /* renamed from: d */
        private final String f4614d;
        @Nullable

        /* renamed from: e */
        private final ComponentName f4615e;
        @Nullable

        /* renamed from: f */
        private ArrayList<Uri> f4616f;

        @NonNull
        /* renamed from: a */
        public static C0499b m39821a(@NonNull Activity activity) {
            return m39820a((Context) Preconditions.m39339a(activity), activity.getIntent());
        }

        @NonNull
        /* renamed from: a */
        private static C0499b m39820a(@NonNull Context context, @NonNull Intent intent) {
            return new C0499b(context, intent);
        }

        private C0499b(@NonNull Context context, @NonNull Intent intent) {
            this.f4612b = (Context) Preconditions.m39339a(context);
            this.f4613c = (Intent) Preconditions.m39339a(intent);
            this.f4614d = ShareCompat.m39853a(intent);
            this.f4615e = ShareCompat.m39849b(intent);
        }

        /* renamed from: a */
        public boolean m39823a() {
            String action = this.f4613c.getAction();
            return "android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action);
        }

        /* renamed from: b */
        public boolean m39818b() {
            return "android.intent.action.SEND".equals(this.f4613c.getAction());
        }

        /* renamed from: c */
        public boolean m39817c() {
            return "android.intent.action.SEND_MULTIPLE".equals(this.f4613c.getAction());
        }

        @Nullable
        /* renamed from: d */
        public String m39816d() {
            return this.f4613c.getType();
        }

        @Nullable
        /* renamed from: e */
        public CharSequence m39815e() {
            return this.f4613c.getCharSequenceExtra("android.intent.extra.TEXT");
        }

        @Nullable
        /* renamed from: f */
        public String m39814f() {
            String stringExtra = this.f4613c.getStringExtra(IntentCompat.f4658a);
            if (stringExtra != null) {
                return stringExtra;
            }
            CharSequence e = m39815e();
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
            m39819a(sb, e, 0, e.length());
            return sb.toString();
        }

        /* renamed from: a */
        private static void m39819a(StringBuilder sb, CharSequence charSequence, int i, int i2) {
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
                    sb.append(C1705g.f11536b);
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
        /* renamed from: g */
        public Uri m39813g() {
            return (Uri) this.f4613c.getParcelableExtra("android.intent.extra.STREAM");
        }

        @Nullable
        /* renamed from: a */
        public Uri m39822a(int i) {
            if (this.f4616f == null && m39817c()) {
                this.f4616f = this.f4613c.getParcelableArrayListExtra("android.intent.extra.STREAM");
            }
            ArrayList<Uri> arrayList = this.f4616f;
            if (arrayList != null) {
                return arrayList.get(i);
            }
            if (i == 0) {
                return (Uri) this.f4613c.getParcelableExtra("android.intent.extra.STREAM");
            }
            throw new IndexOutOfBoundsException("Stream items available: " + m39812h() + " index requested: " + i);
        }

        /* renamed from: h */
        public int m39812h() {
            if (this.f4616f == null && m39817c()) {
                this.f4616f = this.f4613c.getParcelableArrayListExtra("android.intent.extra.STREAM");
            }
            ArrayList<Uri> arrayList = this.f4616f;
            if (arrayList != null) {
                return arrayList.size();
            }
            return this.f4613c.hasExtra("android.intent.extra.STREAM") ? 1 : 0;
        }

        @Nullable
        /* renamed from: i */
        public String[] m39811i() {
            return this.f4613c.getStringArrayExtra("android.intent.extra.EMAIL");
        }

        @Nullable
        /* renamed from: j */
        public String[] m39810j() {
            return this.f4613c.getStringArrayExtra("android.intent.extra.CC");
        }

        @Nullable
        /* renamed from: k */
        public String[] m39809k() {
            return this.f4613c.getStringArrayExtra("android.intent.extra.BCC");
        }

        @Nullable
        /* renamed from: l */
        public String m39808l() {
            return this.f4613c.getStringExtra("android.intent.extra.SUBJECT");
        }

        @Nullable
        /* renamed from: m */
        public String m39807m() {
            return this.f4614d;
        }

        @Nullable
        /* renamed from: n */
        public ComponentName m39806n() {
            return this.f4615e;
        }

        @Nullable
        /* renamed from: o */
        public Drawable m39805o() {
            if (this.f4615e == null) {
                return null;
            }
            try {
                return this.f4612b.getPackageManager().getActivityIcon(this.f4615e);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e(f4611a, "Could not retrieve icon for calling activity", e);
                return null;
            }
        }

        @Nullable
        /* renamed from: p */
        public Drawable m39804p() {
            if (this.f4614d == null) {
                return null;
            }
            try {
                return this.f4612b.getPackageManager().getApplicationIcon(this.f4614d);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e(f4611a, "Could not retrieve icon for calling application", e);
                return null;
            }
        }

        @Nullable
        /* renamed from: q */
        public CharSequence m39803q() {
            if (this.f4614d == null) {
                return null;
            }
            PackageManager packageManager = this.f4612b.getPackageManager();
            try {
                return packageManager.getApplicationLabel(packageManager.getApplicationInfo(this.f4614d, 0));
            } catch (PackageManager.NameNotFoundException e) {
                Log.e(f4611a, "Could not retrieve label for calling application", e);
                return null;
            }
        }
    }
}
