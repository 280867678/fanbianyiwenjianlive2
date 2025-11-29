package androidx.core.app;

import android.app.RemoteInput;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class RemoteInput {

    /* renamed from: a */
    public static final String f4426a = "android.remoteinput.results";

    /* renamed from: b */
    public static final String f4427b = "android.remoteinput.resultsData";

    /* renamed from: c */
    public static final int f4428c = 0;

    /* renamed from: d */
    public static final int f4429d = 1;

    /* renamed from: e */
    public static final int f4430e = 0;

    /* renamed from: f */
    public static final int f4431f = 1;

    /* renamed from: g */
    public static final int f4432g = 2;

    /* renamed from: h */
    private static final String f4433h = "RemoteInput";

    /* renamed from: i */
    private static final String f4434i = "android.remoteinput.dataTypeResultsData";

    /* renamed from: j */
    private static final String f4435j = "android.remoteinput.resultsSource";

    /* renamed from: k */
    private final String f4436k;

    /* renamed from: l */
    private final CharSequence f4437l;

    /* renamed from: m */
    private final CharSequence[] f4438m;

    /* renamed from: n */
    private final boolean f4439n;

    /* renamed from: o */
    private final int f4440o;

    /* renamed from: p */
    private final Bundle f4441p;

    /* renamed from: q */
    private final Set<String> f4442q;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface EditChoicesBeforeSending {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface Source {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RemoteInput(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z, int i, Bundle bundle, Set<String> set) {
        this.f4436k = str;
        this.f4437l = charSequence;
        this.f4438m = charSequenceArr;
        this.f4439n = z;
        this.f4440o = i;
        this.f4441p = bundle;
        this.f4442q = set;
        if (m40008g() == 2 && !m40009f()) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    /* renamed from: a */
    public String m40024a() {
        return this.f4436k;
    }

    /* renamed from: b */
    public CharSequence m40015b() {
        return this.f4437l;
    }

    /* renamed from: c */
    public CharSequence[] m40013c() {
        return this.f4438m;
    }

    /* renamed from: d */
    public Set<String> m40011d() {
        return this.f4442q;
    }

    /* renamed from: e */
    public boolean m40010e() {
        return !m40009f() && (m40013c() == null || m40013c().length == 0) && m40011d() != null && !m40011d().isEmpty();
    }

    /* renamed from: f */
    public boolean m40009f() {
        return this.f4439n;
    }

    /* renamed from: g */
    public int m40008g() {
        return this.f4440o;
    }

    /* renamed from: h */
    public Bundle m40007h() {
        return this.f4441p;
    }

    /* renamed from: androidx.core.app.RemoteInput$a */
    /* loaded from: classes.dex */
    public static final class C0478a {

        /* renamed from: a */
        private final String f4443a;

        /* renamed from: d */
        private CharSequence f4446d;

        /* renamed from: e */
        private CharSequence[] f4447e;

        /* renamed from: b */
        private final Set<String> f4444b = new HashSet();

        /* renamed from: c */
        private final Bundle f4445c = new Bundle();

        /* renamed from: f */
        private boolean f4448f = true;

        /* renamed from: g */
        private int f4449g = 0;

        public C0478a(@NonNull String str) {
            if (str != null) {
                this.f4443a = str;
                return;
            }
            throw new IllegalArgumentException("Result key can't be null");
        }

        @NonNull
        /* renamed from: a */
        public C0478a m40003a(@Nullable CharSequence charSequence) {
            this.f4446d = charSequence;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0478a m40000a(@Nullable CharSequence[] charSequenceArr) {
            this.f4447e = charSequenceArr;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0478a m40002a(@NonNull String str, boolean z) {
            if (z) {
                this.f4444b.add(str);
            } else {
                this.f4444b.remove(str);
            }
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0478a m40001a(boolean z) {
            this.f4448f = z;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0478a m40005a(int i) {
            this.f4449g = i;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0478a m40004a(@NonNull Bundle bundle) {
            if (bundle != null) {
                this.f4445c.putAll(bundle);
            }
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Bundle m40006a() {
            return this.f4445c;
        }

        @NonNull
        /* renamed from: b */
        public RemoteInput m39999b() {
            return new RemoteInput(this.f4443a, this.f4446d, this.f4447e, this.f4448f, this.f4449g, this.f4445c, this.f4444b);
        }
    }

    /* renamed from: a */
    public static Map<String, Uri> m40021a(Intent intent, String str) {
        Intent c;
        String string;
        if (Build.VERSION.SDK_INT >= 26) {
            return android.app.RemoteInput.getDataResultsFromIntent(intent, str);
        }
        if (Build.VERSION.SDK_INT < 16 || (c = m40012c(intent)) == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (String str2 : c.getExtras().keySet()) {
            if (str2.startsWith(f4434i)) {
                String substring = str2.substring(39);
                if (!substring.isEmpty() && (string = c.getBundleExtra(str2).getString(str)) != null && !string.isEmpty()) {
                    hashMap.put(substring, Uri.parse(string));
                }
            }
        }
        if (hashMap.isEmpty()) {
            return null;
        }
        return hashMap;
    }

    /* renamed from: a */
    public static Bundle m40023a(Intent intent) {
        Intent c;
        if (Build.VERSION.SDK_INT >= 20) {
            return android.app.RemoteInput.getResultsFromIntent(intent);
        }
        if (Build.VERSION.SDK_INT < 16 || (c = m40012c(intent)) == null) {
            return null;
        }
        return (Bundle) c.getExtras().getParcelable(f4427b);
    }

    /* renamed from: a */
    public static void m40016a(RemoteInput[] remoteInputArr, Intent intent, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 26) {
            android.app.RemoteInput.addResultsToIntent(m40017a(remoteInputArr), intent, bundle);
            return;
        }
        if (Build.VERSION.SDK_INT >= 20) {
            Bundle a = m40023a(intent);
            int b = m40014b(intent);
            if (a != null) {
                a.putAll(bundle);
                bundle = a;
            }
            for (RemoteInput remoteInput : remoteInputArr) {
                Map<String, Uri> a2 = m40021a(intent, remoteInput.m40024a());
                android.app.RemoteInput.addResultsToIntent(m40017a(new RemoteInput[]{remoteInput}), intent, bundle);
                if (a2 != null) {
                    m40019a(remoteInput, intent, a2);
                }
            }
            m40022a(intent, b);
        } else if (Build.VERSION.SDK_INT >= 16) {
            Intent c = m40012c(intent);
            if (c == null) {
                c = new Intent();
            }
            Bundle bundleExtra = c.getBundleExtra(f4427b);
            if (bundleExtra == null) {
                bundleExtra = new Bundle();
            }
            for (RemoteInput remoteInput2 : remoteInputArr) {
                Object obj = bundle.get(remoteInput2.m40024a());
                if (obj instanceof CharSequence) {
                    bundleExtra.putCharSequence(remoteInput2.m40024a(), (CharSequence) obj);
                }
            }
            c.putExtra(f4427b, bundleExtra);
            intent.setClipData(ClipData.newIntent(f4426a, c));
        }
    }

    /* renamed from: a */
    public static void m40019a(RemoteInput remoteInput, Intent intent, Map<String, Uri> map) {
        if (Build.VERSION.SDK_INT >= 26) {
            android.app.RemoteInput.addDataResultToIntent(m40020a(remoteInput), intent, map);
        } else if (Build.VERSION.SDK_INT >= 16) {
            Intent c = m40012c(intent);
            if (c == null) {
                c = new Intent();
            }
            for (Map.Entry<String, Uri> entry : map.entrySet()) {
                String key = entry.getKey();
                Uri value = entry.getValue();
                if (key != null) {
                    Bundle bundleExtra = c.getBundleExtra(m40018a(key));
                    if (bundleExtra == null) {
                        bundleExtra = new Bundle();
                    }
                    bundleExtra.putString(remoteInput.m40024a(), value.toString());
                    c.putExtra(m40018a(key), bundleExtra);
                }
            }
            intent.setClipData(ClipData.newIntent(f4426a, c));
        }
    }

    /* renamed from: a */
    public static void m40022a(@NonNull Intent intent, int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            android.app.RemoteInput.setResultsSource(intent, i);
        } else if (Build.VERSION.SDK_INT >= 16) {
            Intent c = m40012c(intent);
            if (c == null) {
                c = new Intent();
            }
            c.putExtra(f4435j, i);
            intent.setClipData(ClipData.newIntent(f4426a, c));
        }
    }

    /* renamed from: b */
    public static int m40014b(@NonNull Intent intent) {
        Intent c;
        if (Build.VERSION.SDK_INT >= 28) {
            return android.app.RemoteInput.getResultsSource(intent);
        }
        if (Build.VERSION.SDK_INT < 16 || (c = m40012c(intent)) == null) {
            return 0;
        }
        return c.getExtras().getInt(f4435j, 0);
    }

    /* renamed from: a */
    private static String m40018a(String str) {
        return f4434i + str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresApi(20)
    /* renamed from: a */
    public static android.app.RemoteInput[] m40017a(RemoteInput[] remoteInputArr) {
        if (remoteInputArr == null) {
            return null;
        }
        android.app.RemoteInput[] remoteInputArr2 = new android.app.RemoteInput[remoteInputArr.length];
        for (int i = 0; i < remoteInputArr.length; i++) {
            remoteInputArr2[i] = m40020a(remoteInputArr[i]);
        }
        return remoteInputArr2;
    }

    @RequiresApi(20)
    /* renamed from: a */
    static android.app.RemoteInput m40020a(RemoteInput remoteInput) {
        RemoteInput.Builder addExtras = new RemoteInput.Builder(remoteInput.m40024a()).setLabel(remoteInput.m40015b()).setChoices(remoteInput.m40013c()).setAllowFreeFormInput(remoteInput.m40009f()).addExtras(remoteInput.m40007h());
        if (Build.VERSION.SDK_INT >= 29) {
            addExtras.setEditChoicesBeforeSending(remoteInput.m40008g());
        }
        return addExtras.build();
    }

    @RequiresApi(16)
    /* renamed from: c */
    private static Intent m40012c(Intent intent) {
        ClipData clipData = intent.getClipData();
        if (clipData == null) {
            return null;
        }
        ClipDescription description = clipData.getDescription();
        if (description.hasMimeType("text/vnd.android.intent") && description.getLabel().toString().contentEquals(f4426a)) {
            return clipData.getItemAt(0).getIntent();
        }
        return null;
    }
}
