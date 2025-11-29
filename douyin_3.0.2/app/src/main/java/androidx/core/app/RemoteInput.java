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
    public static final String f3074a = "android.remoteinput.results";

    /* renamed from: b */
    public static final String f3075b = "android.remoteinput.resultsData";

    /* renamed from: c */
    public static final int f3076c = 0;

    /* renamed from: d */
    public static final int f3077d = 1;

    /* renamed from: e */
    private static final String f3078e = "RemoteInput";

    /* renamed from: f */
    private static final String f3079f = "android.remoteinput.dataTypeResultsData";

    /* renamed from: g */
    private static final String f3080g = "android.remoteinput.resultsSource";

    /* renamed from: h */
    private final String f3081h;

    /* renamed from: i */
    private final CharSequence f3082i;

    /* renamed from: j */
    private final CharSequence[] f3083j;

    /* renamed from: k */
    private final boolean f3084k;

    /* renamed from: l */
    private final Bundle f3085l;

    /* renamed from: m */
    private final Set<String> f3086m;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface Source {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RemoteInput(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z, Bundle bundle, Set<String> set) {
        this.f3081h = str;
        this.f3082i = charSequence;
        this.f3083j = charSequenceArr;
        this.f3084k = z;
        this.f3085l = bundle;
        this.f3086m = set;
    }

    /* renamed from: a */
    public String m36221a() {
        return this.f3081h;
    }

    /* renamed from: b */
    public CharSequence m36212b() {
        return this.f3082i;
    }

    /* renamed from: c */
    public CharSequence[] m36210c() {
        return this.f3083j;
    }

    /* renamed from: d */
    public Set<String> m36208d() {
        return this.f3086m;
    }

    /* renamed from: e */
    public boolean m36207e() {
        return !m36206f() && (m36210c() == null || m36210c().length == 0) && m36208d() != null && !m36208d().isEmpty();
    }

    /* renamed from: f */
    public boolean m36206f() {
        return this.f3084k;
    }

    /* renamed from: g */
    public Bundle m36205g() {
        return this.f3085l;
    }

    /* renamed from: androidx.core.app.RemoteInput$a */
    /* loaded from: classes.dex */
    public static final class C0362a {

        /* renamed from: a */
        private final String f3087a;

        /* renamed from: d */
        private CharSequence f3090d;

        /* renamed from: e */
        private CharSequence[] f3091e;

        /* renamed from: b */
        private final Set<String> f3088b = new HashSet();

        /* renamed from: c */
        private final Bundle f3089c = new Bundle();

        /* renamed from: f */
        private boolean f3092f = true;

        public C0362a(@NonNull String str) {
            if (str != null) {
                this.f3087a = str;
                return;
            }
            throw new IllegalArgumentException("Result key can't be null");
        }

        @NonNull
        /* renamed from: a */
        public C0362a m36202a(@Nullable CharSequence charSequence) {
            this.f3090d = charSequence;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0362a m36199a(@Nullable CharSequence[] charSequenceArr) {
            this.f3091e = charSequenceArr;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0362a m36201a(@NonNull String str, boolean z) {
            if (z) {
                this.f3088b.add(str);
            } else {
                this.f3088b.remove(str);
            }
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0362a m36200a(boolean z) {
            this.f3092f = z;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0362a m36203a(@NonNull Bundle bundle) {
            if (bundle != null) {
                this.f3089c.putAll(bundle);
            }
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Bundle m36204a() {
            return this.f3089c;
        }

        @NonNull
        /* renamed from: b */
        public RemoteInput m36198b() {
            return new RemoteInput(this.f3087a, this.f3090d, this.f3091e, this.f3092f, this.f3089c, this.f3088b);
        }
    }

    /* renamed from: a */
    public static Map<String, Uri> m36218a(Intent intent, String str) {
        Intent c;
        String string;
        if (Build.VERSION.SDK_INT >= 26) {
            return android.app.RemoteInput.getDataResultsFromIntent(intent, str);
        }
        if (Build.VERSION.SDK_INT < 16 || (c = m36209c(intent)) == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (String str2 : c.getExtras().keySet()) {
            if (str2.startsWith(f3079f)) {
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
    public static Bundle m36220a(Intent intent) {
        Intent c;
        if (Build.VERSION.SDK_INT >= 20) {
            return android.app.RemoteInput.getResultsFromIntent(intent);
        }
        if (Build.VERSION.SDK_INT < 16 || (c = m36209c(intent)) == null) {
            return null;
        }
        return (Bundle) c.getExtras().getParcelable(f3075b);
    }

    /* renamed from: a */
    public static void m36213a(RemoteInput[] remoteInputArr, Intent intent, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 26) {
            android.app.RemoteInput.addResultsToIntent(m36214a(remoteInputArr), intent, bundle);
            return;
        }
        if (Build.VERSION.SDK_INT >= 20) {
            Bundle a = m36220a(intent);
            int b = m36211b(intent);
            if (a != null) {
                a.putAll(bundle);
                bundle = a;
            }
            for (RemoteInput remoteInput : remoteInputArr) {
                Map<String, Uri> a2 = m36218a(intent, remoteInput.m36221a());
                android.app.RemoteInput.addResultsToIntent(m36214a(new RemoteInput[]{remoteInput}), intent, bundle);
                if (a2 != null) {
                    m36216a(remoteInput, intent, a2);
                }
            }
            m36219a(intent, b);
        } else if (Build.VERSION.SDK_INT >= 16) {
            Intent c = m36209c(intent);
            if (c == null) {
                c = new Intent();
            }
            Bundle bundleExtra = c.getBundleExtra(f3075b);
            if (bundleExtra == null) {
                bundleExtra = new Bundle();
            }
            for (RemoteInput remoteInput2 : remoteInputArr) {
                Object obj = bundle.get(remoteInput2.m36221a());
                if (obj instanceof CharSequence) {
                    bundleExtra.putCharSequence(remoteInput2.m36221a(), (CharSequence) obj);
                }
            }
            c.putExtra(f3075b, bundleExtra);
            intent.setClipData(ClipData.newIntent(f3074a, c));
        }
    }

    /* renamed from: a */
    public static void m36216a(RemoteInput remoteInput, Intent intent, Map<String, Uri> map) {
        if (Build.VERSION.SDK_INT >= 26) {
            android.app.RemoteInput.addDataResultToIntent(m36217a(remoteInput), intent, map);
        } else if (Build.VERSION.SDK_INT >= 16) {
            Intent c = m36209c(intent);
            if (c == null) {
                c = new Intent();
            }
            for (Map.Entry<String, Uri> entry : map.entrySet()) {
                String key = entry.getKey();
                Uri value = entry.getValue();
                if (key != null) {
                    Bundle bundleExtra = c.getBundleExtra(m36215a(key));
                    if (bundleExtra == null) {
                        bundleExtra = new Bundle();
                    }
                    bundleExtra.putString(remoteInput.m36221a(), value.toString());
                    c.putExtra(m36215a(key), bundleExtra);
                }
            }
            intent.setClipData(ClipData.newIntent(f3074a, c));
        }
    }

    /* renamed from: a */
    public static void m36219a(@NonNull Intent intent, int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            android.app.RemoteInput.setResultsSource(intent, i);
        } else if (Build.VERSION.SDK_INT >= 16) {
            Intent c = m36209c(intent);
            if (c == null) {
                c = new Intent();
            }
            c.putExtra(f3080g, i);
            intent.setClipData(ClipData.newIntent(f3074a, c));
        }
    }

    /* renamed from: b */
    public static int m36211b(@NonNull Intent intent) {
        Intent c;
        if (Build.VERSION.SDK_INT >= 28) {
            return android.app.RemoteInput.getResultsSource(intent);
        }
        if (Build.VERSION.SDK_INT < 16 || (c = m36209c(intent)) == null) {
            return 0;
        }
        return c.getExtras().getInt(f3080g, 0);
    }

    /* renamed from: a */
    private static String m36215a(String str) {
        return f3079f + str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresApi(20)
    /* renamed from: a */
    public static android.app.RemoteInput[] m36214a(RemoteInput[] remoteInputArr) {
        if (remoteInputArr == null) {
            return null;
        }
        android.app.RemoteInput[] remoteInputArr2 = new android.app.RemoteInput[remoteInputArr.length];
        for (int i = 0; i < remoteInputArr.length; i++) {
            remoteInputArr2[i] = m36217a(remoteInputArr[i]);
        }
        return remoteInputArr2;
    }

    @RequiresApi(20)
    /* renamed from: a */
    static android.app.RemoteInput m36217a(RemoteInput remoteInput) {
        return new RemoteInput.Builder(remoteInput.m36221a()).setLabel(remoteInput.m36212b()).setChoices(remoteInput.m36210c()).setAllowFreeFormInput(remoteInput.m36206f()).addExtras(remoteInput.m36205g()).build();
    }

    @RequiresApi(16)
    /* renamed from: c */
    private static Intent m36209c(Intent intent) {
        ClipData clipData = intent.getClipData();
        if (clipData == null) {
            return null;
        }
        ClipDescription description = clipData.getDescription();
        if (description.hasMimeType("text/vnd.android.intent") && description.getLabel().equals(f3074a)) {
            return clipData.getItemAt(0).getIntent();
        }
        return null;
    }
}
