package androidx.core.content.p025pm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Drawable;
import android.os.Build;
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

    /* renamed from: n */
    private static final String f4664n = "extraPersonCount";

    /* renamed from: o */
    private static final String f4665o = "extraPerson_";

    /* renamed from: p */
    private static final String f4666p = "extraLongLived";

    /* renamed from: a */
    Context f4667a;

    /* renamed from: b */
    String f4668b;

    /* renamed from: c */
    Intent[] f4669c;

    /* renamed from: d */
    ComponentName f4670d;

    /* renamed from: e */
    CharSequence f4671e;

    /* renamed from: f */
    CharSequence f4672f;

    /* renamed from: g */
    CharSequence f4673g;

    /* renamed from: h */
    IconCompat f4674h;

    /* renamed from: i */
    boolean f4675i;

    /* renamed from: j */
    Person[] f4676j;

    /* renamed from: k */
    Set<String> f4677k;

    /* renamed from: l */
    boolean f4678l;

    /* renamed from: m */
    int f4679m;

    ShortcutInfoCompat() {
    }

    @RequiresApi(25)
    /* renamed from: a */
    public ShortcutInfo m39706a() {
        ShortcutInfo.Builder intents = new ShortcutInfo.Builder(this.f4667a, this.f4668b).setShortLabel(this.f4671e).setIntents(this.f4669c);
        IconCompat iconCompat = this.f4674h;
        if (iconCompat != null) {
            intents.setIcon(iconCompat.m39525a(this.f4667a));
        }
        if (!TextUtils.isEmpty(this.f4672f)) {
            intents.setLongLabel(this.f4672f);
        }
        if (!TextUtils.isEmpty(this.f4673g)) {
            intents.setDisabledMessage(this.f4673g);
        }
        ComponentName componentName = this.f4670d;
        if (componentName != null) {
            intents.setActivity(componentName);
        }
        Set<String> set = this.f4677k;
        if (set != null) {
            intents.setCategories(set);
        }
        intents.setRank(this.f4679m);
        if (Build.VERSION.SDK_INT >= 29) {
            Person[] qVarArr = this.f4676j;
            if (qVarArr != null && qVarArr.length > 0) {
                android.app.Person[] personArr = new android.app.Person[qVarArr.length];
                for (int i = 0; i < personArr.length; i++) {
                    personArr[i] = this.f4676j[i].m39868d();
                }
                intents.setPersons(personArr);
            }
            intents.setLongLived(this.f4678l);
        } else {
            intents.setExtras(m39692l());
        }
        return intents.build();
    }

    @RequiresApi(22)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: l */
    private PersistableBundle m39692l() {
        PersistableBundle persistableBundle = new PersistableBundle();
        Person[] qVarArr = this.f4676j;
        if (qVarArr != null && qVarArr.length > 0) {
            persistableBundle.putInt(f4664n, qVarArr.length);
            int i = 0;
            while (i < this.f4676j.length) {
                StringBuilder sb = new StringBuilder();
                sb.append(f4665o);
                int i2 = i + 1;
                sb.append(i2);
                persistableBundle.putPersistableBundle(sb.toString(), this.f4676j[i].m39870b());
                i = i2;
            }
        }
        persistableBundle.putBoolean(f4666p, this.f4678l);
        return persistableBundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Intent m39705a(Intent intent) {
        Intent[] intentArr = this.f4669c;
        intent.putExtra("android.intent.extra.shortcut.INTENT", intentArr[intentArr.length - 1]).putExtra("android.intent.extra.shortcut.NAME", this.f4671e.toString());
        if (this.f4674h != null) {
            Drawable drawable = null;
            if (this.f4675i) {
                PackageManager packageManager = this.f4667a.getPackageManager();
                ComponentName componentName = this.f4670d;
                if (componentName != null) {
                    try {
                        drawable = packageManager.getActivityIcon(componentName);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                if (drawable == null) {
                    drawable = this.f4667a.getApplicationInfo().loadIcon(packageManager);
                }
            }
            this.f4674h.m39521a(intent, drawable, this.f4667a);
        }
        return intent;
    }

    @NonNull
    /* renamed from: b */
    public String m39703b() {
        return this.f4668b;
    }

    @Nullable
    /* renamed from: c */
    public ComponentName m39701c() {
        return this.f4670d;
    }

    @NonNull
    /* renamed from: d */
    public CharSequence m39700d() {
        return this.f4671e;
    }

    @Nullable
    /* renamed from: e */
    public CharSequence m39699e() {
        return this.f4672f;
    }

    @Nullable
    /* renamed from: f */
    public CharSequence m39698f() {
        return this.f4673g;
    }

    @NonNull
    /* renamed from: g */
    public Intent m39697g() {
        Intent[] intentArr = this.f4669c;
        return intentArr[intentArr.length - 1];
    }

    @NonNull
    /* renamed from: h */
    public Intent[] m39696h() {
        Intent[] intentArr = this.f4669c;
        return (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
    }

    @Nullable
    /* renamed from: i */
    public Set<String> m39695i() {
        return this.f4677k;
    }

    /* renamed from: j */
    public int m39694j() {
        return this.f4679m;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: k */
    public IconCompat m39693k() {
        return this.f4674h;
    }

    @VisibleForTesting
    @Nullable
    @RequiresApi(25)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    static Person[] m39704a(@NonNull PersistableBundle persistableBundle) {
        if (persistableBundle == null || !persistableBundle.containsKey(f4664n)) {
            return null;
        }
        int i = persistableBundle.getInt(f4664n);
        Person[] qVarArr = new Person[i];
        int i2 = 0;
        while (i2 < i) {
            StringBuilder sb = new StringBuilder();
            sb.append(f4665o);
            int i3 = i2 + 1;
            sb.append(i3);
            qVarArr[i2] = Person.m39871a(persistableBundle.getPersistableBundle(sb.toString()));
            i2 = i3;
        }
        return qVarArr;
    }

    @RequiresApi(25)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @VisibleForTesting
    /* renamed from: b */
    static boolean m39702b(@NonNull PersistableBundle persistableBundle) {
        if (persistableBundle == null || !persistableBundle.containsKey(f4666p)) {
            return false;
        }
        return persistableBundle.getBoolean(f4666p);
    }

    /* compiled from: ShortcutInfoCompat.java */
    /* renamed from: androidx.core.content.pm.c$a */
    /* loaded from: classes.dex */
    public static class C0512a {

        /* renamed from: a */
        private final ShortcutInfoCompat f4680a = new ShortcutInfoCompat();

        public C0512a(@NonNull Context context, @NonNull String str) {
            ShortcutInfoCompat cVar = this.f4680a;
            cVar.f4667a = context;
            cVar.f4668b = str;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public C0512a(@NonNull ShortcutInfoCompat cVar) {
            this.f4680a.f4667a = cVar.f4667a;
            this.f4680a.f4668b = cVar.f4668b;
            this.f4680a.f4669c = (Intent[]) Arrays.copyOf(cVar.f4669c, cVar.f4669c.length);
            this.f4680a.f4670d = cVar.f4670d;
            this.f4680a.f4671e = cVar.f4671e;
            this.f4680a.f4672f = cVar.f4672f;
            this.f4680a.f4673g = cVar.f4673g;
            this.f4680a.f4674h = cVar.f4674h;
            this.f4680a.f4675i = cVar.f4675i;
            this.f4680a.f4678l = cVar.f4678l;
            this.f4680a.f4679m = cVar.f4679m;
            if (cVar.f4676j != null) {
                this.f4680a.f4676j = (Person[]) Arrays.copyOf(cVar.f4676j, cVar.f4676j.length);
            }
            if (cVar.f4677k != null) {
                this.f4680a.f4677k = new HashSet(cVar.f4677k);
            }
        }

        @RequiresApi(25)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public C0512a(@NonNull Context context, @NonNull ShortcutInfo shortcutInfo) {
            ShortcutInfoCompat cVar = this.f4680a;
            cVar.f4667a = context;
            cVar.f4668b = shortcutInfo.getId();
            Intent[] intents = shortcutInfo.getIntents();
            this.f4680a.f4669c = (Intent[]) Arrays.copyOf(intents, intents.length);
            this.f4680a.f4670d = shortcutInfo.getActivity();
            this.f4680a.f4671e = shortcutInfo.getShortLabel();
            this.f4680a.f4672f = shortcutInfo.getLongLabel();
            this.f4680a.f4673g = shortcutInfo.getDisabledMessage();
            this.f4680a.f4677k = shortcutInfo.getCategories();
            this.f4680a.f4676j = ShortcutInfoCompat.m39704a(shortcutInfo.getExtras());
            this.f4680a.f4679m = shortcutInfo.getRank();
        }

        @NonNull
        /* renamed from: a */
        public C0512a m39685a(@NonNull CharSequence charSequence) {
            this.f4680a.f4671e = charSequence;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C0512a m39679b(@NonNull CharSequence charSequence) {
            this.f4680a.f4672f = charSequence;
            return this;
        }

        @NonNull
        /* renamed from: c */
        public C0512a m39677c(@NonNull CharSequence charSequence) {
            this.f4680a.f4673g = charSequence;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0512a m39688a(@NonNull Intent intent) {
            return m39682a(new Intent[]{intent});
        }

        @NonNull
        /* renamed from: a */
        public C0512a m39682a(@NonNull Intent[] intentArr) {
            this.f4680a.f4669c = intentArr;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0512a m39686a(IconCompat iconCompat) {
            this.f4680a.f4674h = iconCompat;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0512a m39689a(@NonNull ComponentName componentName) {
            this.f4680a.f4670d = componentName;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0512a m39691a() {
            this.f4680a.f4675i = true;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0512a m39687a(@NonNull Person qVar) {
            return m39681a(new Person[]{qVar});
        }

        @NonNull
        /* renamed from: a */
        public C0512a m39681a(@NonNull Person[] qVarArr) {
            this.f4680a.f4676j = qVarArr;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0512a m39684a(@NonNull Set<String> set) {
            this.f4680a.f4677k = set;
            return this;
        }

        @NonNull
        @Deprecated
        /* renamed from: b */
        public C0512a m39680b() {
            this.f4680a.f4678l = true;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0512a m39683a(boolean z) {
            this.f4680a.f4678l = z;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0512a m39690a(int i) {
            this.f4680a.f4679m = i;
            return this;
        }

        @NonNull
        /* renamed from: c */
        public ShortcutInfoCompat m39678c() {
            if (TextUtils.isEmpty(this.f4680a.f4671e)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            } else if (this.f4680a.f4669c != null && this.f4680a.f4669c.length != 0) {
                return this.f4680a;
            } else {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
        }
    }
}
