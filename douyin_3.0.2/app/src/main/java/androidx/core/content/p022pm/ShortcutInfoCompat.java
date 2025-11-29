package androidx.core.content.p022pm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Drawable;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.Person;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: androidx.core.content.pm.c */
/* loaded from: classes.dex */
public class ShortcutInfoCompat {

    /* renamed from: m */
    private static final String f3307m = "extraPersonCount";

    /* renamed from: n */
    private static final String f3308n = "extraPerson_";

    /* renamed from: o */
    private static final String f3309o = "extraLongLived";

    /* renamed from: a */
    Context f3310a;

    /* renamed from: b */
    String f3311b;

    /* renamed from: c */
    Intent[] f3312c;

    /* renamed from: d */
    ComponentName f3313d;

    /* renamed from: e */
    CharSequence f3314e;

    /* renamed from: f */
    CharSequence f3315f;

    /* renamed from: g */
    CharSequence f3316g;

    /* renamed from: h */
    IconCompat f3317h;

    /* renamed from: i */
    boolean f3318i;

    /* renamed from: j */
    Person[] f3319j;

    /* renamed from: k */
    Set<String> f3320k;

    /* renamed from: l */
    boolean f3321l;

    ShortcutInfoCompat() {
    }

    @RequiresApi(25)
    /* renamed from: a */
    public ShortcutInfo m35910a() {
        ShortcutInfo.Builder intents = new ShortcutInfo.Builder(this.f3310a, this.f3311b).setShortLabel(this.f3314e).setIntents(this.f3312c);
        IconCompat iconCompat = this.f3317h;
        if (iconCompat != null) {
            intents.setIcon(iconCompat.m35694f());
        }
        if (!TextUtils.isEmpty(this.f3315f)) {
            intents.setLongLabel(this.f3315f);
        }
        if (!TextUtils.isEmpty(this.f3316g)) {
            intents.setDisabledMessage(this.f3316g);
        }
        ComponentName componentName = this.f3313d;
        if (componentName != null) {
            intents.setActivity(componentName);
        }
        Set<String> set = this.f3320k;
        if (set != null) {
            intents.setCategories(set);
        }
        intents.setExtras(m35897k());
        return intents.build();
    }

    @RequiresApi(22)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: k */
    private PersistableBundle m35897k() {
        PersistableBundle persistableBundle = new PersistableBundle();
        Person[] qVarArr = this.f3319j;
        if (qVarArr != null && qVarArr.length > 0) {
            persistableBundle.putInt(f3307m, qVarArr.length);
            int i = 0;
            while (i < this.f3319j.length) {
                StringBuilder sb = new StringBuilder();
                sb.append(f3308n);
                int i2 = i + 1;
                sb.append(i2);
                persistableBundle.putPersistableBundle(sb.toString(), this.f3319j[i].m36069b());
                i = i2;
            }
        }
        persistableBundle.putBoolean(f3309o, this.f3321l);
        return persistableBundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Intent m35909a(Intent intent) {
        Intent[] intentArr = this.f3312c;
        intent.putExtra("android.intent.extra.shortcut.INTENT", intentArr[intentArr.length - 1]).putExtra("android.intent.extra.shortcut.NAME", this.f3314e.toString());
        if (this.f3317h != null) {
            Drawable drawable = null;
            if (this.f3318i) {
                PackageManager packageManager = this.f3310a.getPackageManager();
                ComponentName componentName = this.f3313d;
                if (componentName != null) {
                    try {
                        drawable = packageManager.getActivityIcon(componentName);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                if (drawable == null) {
                    drawable = this.f3310a.getApplicationInfo().loadIcon(packageManager);
                }
            }
            this.f3317h.m35717a(intent, drawable, this.f3310a);
        }
        return intent;
    }

    @NonNull
    /* renamed from: b */
    public String m35907b() {
        return this.f3311b;
    }

    @Nullable
    /* renamed from: c */
    public ComponentName m35905c() {
        return this.f3313d;
    }

    @NonNull
    /* renamed from: d */
    public CharSequence m35904d() {
        return this.f3314e;
    }

    @Nullable
    /* renamed from: e */
    public CharSequence m35903e() {
        return this.f3315f;
    }

    @Nullable
    /* renamed from: f */
    public CharSequence m35902f() {
        return this.f3316g;
    }

    @NonNull
    /* renamed from: g */
    public Intent m35901g() {
        Intent[] intentArr = this.f3312c;
        return intentArr[intentArr.length - 1];
    }

    @NonNull
    /* renamed from: h */
    public Intent[] m35900h() {
        Intent[] intentArr = this.f3312c;
        return (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
    }

    @Nullable
    /* renamed from: i */
    public Set<String> m35899i() {
        return this.f3320k;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: j */
    public IconCompat m35898j() {
        return this.f3317h;
    }

    @VisibleForTesting
    @Nullable
    @RequiresApi(25)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    static Person[] m35908a(@NonNull PersistableBundle persistableBundle) {
        if (persistableBundle == null || !persistableBundle.containsKey(f3307m)) {
            return null;
        }
        int i = persistableBundle.getInt(f3307m);
        Person[] qVarArr = new Person[i];
        int i2 = 0;
        while (i2 < i) {
            StringBuilder sb = new StringBuilder();
            sb.append(f3308n);
            int i3 = i2 + 1;
            sb.append(i3);
            qVarArr[i2] = Person.m36070a(persistableBundle.getPersistableBundle(sb.toString()));
            i2 = i3;
        }
        return qVarArr;
    }

    @VisibleForTesting
    @Nullable
    @RequiresApi(25)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: b */
    static boolean m35906b(@NonNull PersistableBundle persistableBundle) {
        if (persistableBundle == null || !persistableBundle.containsKey(f3309o)) {
            return false;
        }
        return persistableBundle.getBoolean(f3309o);
    }

    /* compiled from: ShortcutInfoCompat.java */
    /* renamed from: androidx.core.content.pm.c$a */
    /* loaded from: classes.dex */
    public static class C0396a {

        /* renamed from: a */
        private final ShortcutInfoCompat f3322a = new ShortcutInfoCompat();

        public C0396a(@NonNull Context context, @NonNull String str) {
            ShortcutInfoCompat cVar = this.f3322a;
            cVar.f3310a = context;
            cVar.f3311b = str;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public C0396a(@NonNull ShortcutInfoCompat cVar) {
            this.f3322a.f3310a = cVar.f3310a;
            this.f3322a.f3311b = cVar.f3311b;
            this.f3322a.f3312c = (Intent[]) Arrays.copyOf(cVar.f3312c, cVar.f3312c.length);
            this.f3322a.f3313d = cVar.f3313d;
            this.f3322a.f3314e = cVar.f3314e;
            this.f3322a.f3315f = cVar.f3315f;
            this.f3322a.f3316g = cVar.f3316g;
            this.f3322a.f3317h = cVar.f3317h;
            this.f3322a.f3318i = cVar.f3318i;
            this.f3322a.f3321l = cVar.f3321l;
            if (cVar.f3319j != null) {
                this.f3322a.f3319j = (Person[]) Arrays.copyOf(cVar.f3319j, cVar.f3319j.length);
            }
            if (cVar.f3320k != null) {
                this.f3322a.f3320k = new HashSet(cVar.f3320k);
            }
        }

        @RequiresApi(25)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public C0396a(@NonNull Context context, @NonNull ShortcutInfo shortcutInfo) {
            ShortcutInfoCompat cVar = this.f3322a;
            cVar.f3310a = context;
            cVar.f3311b = shortcutInfo.getId();
            Intent[] intents = shortcutInfo.getIntents();
            this.f3322a.f3312c = (Intent[]) Arrays.copyOf(intents, intents.length);
            this.f3322a.f3313d = shortcutInfo.getActivity();
            this.f3322a.f3314e = shortcutInfo.getShortLabel();
            this.f3322a.f3315f = shortcutInfo.getLongLabel();
            this.f3322a.f3316g = shortcutInfo.getDisabledMessage();
            this.f3322a.f3320k = shortcutInfo.getCategories();
            this.f3322a.f3319j = ShortcutInfoCompat.m35908a(shortcutInfo.getExtras());
        }

        @NonNull
        /* renamed from: a */
        public C0396a m35891a(@NonNull CharSequence charSequence) {
            this.f3322a.f3314e = charSequence;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C0396a m35886b(@NonNull CharSequence charSequence) {
            this.f3322a.f3315f = charSequence;
            return this;
        }

        @NonNull
        /* renamed from: c */
        public C0396a m35884c(@NonNull CharSequence charSequence) {
            this.f3322a.f3316g = charSequence;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0396a m35894a(@NonNull Intent intent) {
            return m35889a(new Intent[]{intent});
        }

        @NonNull
        /* renamed from: a */
        public C0396a m35889a(@NonNull Intent[] intentArr) {
            this.f3322a.f3312c = intentArr;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0396a m35892a(IconCompat iconCompat) {
            this.f3322a.f3317h = iconCompat;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0396a m35895a(@NonNull ComponentName componentName) {
            this.f3322a.f3313d = componentName;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0396a m35896a() {
            this.f3322a.f3318i = true;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0396a m35893a(@NonNull Person qVar) {
            return m35888a(new Person[]{qVar});
        }

        @NonNull
        /* renamed from: a */
        public C0396a m35888a(@NonNull Person[] qVarArr) {
            this.f3322a.f3319j = qVarArr;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0396a m35890a(@NonNull Set<String> set) {
            this.f3322a.f3320k = set;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C0396a m35887b() {
            this.f3322a.f3321l = true;
            return this;
        }

        @NonNull
        /* renamed from: c */
        public ShortcutInfoCompat m35885c() {
            if (TextUtils.isEmpty(this.f3322a.f3314e)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            } else if (this.f3322a.f3312c != null && this.f3322a.f3312c.length != 0) {
                return this.f3322a;
            } else {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
        }
    }
}
