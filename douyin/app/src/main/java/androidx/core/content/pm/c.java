package androidx.core.content.pm;

import android.app.Person;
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
import androidx.core.app.q;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: ShortcutInfoCompat.java */
/* loaded from: classes.dex */
public class c {
    private static final String n = "extraPersonCount";
    private static final String o = "extraPerson_";
    private static final String p = "extraLongLived";

    /* renamed from: a  reason: collision with root package name */
    Context f839a;

    /* renamed from: b  reason: collision with root package name */
    String f840b;

    /* renamed from: c  reason: collision with root package name */
    Intent[] f841c;

    /* renamed from: d  reason: collision with root package name */
    ComponentName f842d;
    CharSequence e;
    CharSequence f;
    CharSequence g;
    IconCompat h;
    boolean i;
    q[] j;
    Set<String> k;
    boolean l;
    int m;

    /* compiled from: ShortcutInfoCompat.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final c f843a = new c();

        public a(@NonNull Context context, @NonNull String str) {
            c cVar = this.f843a;
            cVar.f839a = context;
            cVar.f840b = str;
        }

        @NonNull
        public a a(@NonNull CharSequence charSequence) {
            this.f843a.g = charSequence;
            return this;
        }

        @NonNull
        public a b(@NonNull CharSequence charSequence) {
            this.f843a.f = charSequence;
            return this;
        }

        @NonNull
        public a c(@NonNull CharSequence charSequence) {
            this.f843a.e = charSequence;
            return this;
        }

        @NonNull
        public a a(@NonNull Intent intent) {
            return a(new Intent[]{intent});
        }

        @NonNull
        public a b() {
            this.f843a.i = true;
            return this;
        }

        @NonNull
        @Deprecated
        public a c() {
            this.f843a.l = true;
            return this;
        }

        @NonNull
        public a a(@NonNull Intent[] intentArr) {
            this.f843a.f841c = intentArr;
            return this;
        }

        @NonNull
        public a a(IconCompat iconCompat) {
            this.f843a.h = iconCompat;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public a(@NonNull c cVar) {
            c cVar2 = this.f843a;
            cVar2.f839a = cVar.f839a;
            cVar2.f840b = cVar.f840b;
            Intent[] intentArr = cVar.f841c;
            cVar2.f841c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            c cVar3 = this.f843a;
            cVar3.f842d = cVar.f842d;
            cVar3.e = cVar.e;
            cVar3.f = cVar.f;
            cVar3.g = cVar.g;
            cVar3.h = cVar.h;
            cVar3.i = cVar.i;
            cVar3.l = cVar.l;
            cVar3.m = cVar.m;
            q[] qVarArr = cVar.j;
            if (qVarArr != null) {
                cVar3.j = (q[]) Arrays.copyOf(qVarArr, qVarArr.length);
            }
            Set<String> set = cVar.k;
            if (set != null) {
                this.f843a.k = new HashSet(set);
            }
        }

        @NonNull
        public a a(@NonNull ComponentName componentName) {
            this.f843a.f842d = componentName;
            return this;
        }

        @NonNull
        public a a(@NonNull q qVar) {
            return a(new q[]{qVar});
        }

        @NonNull
        public a a(@NonNull q[] qVarArr) {
            this.f843a.j = qVarArr;
            return this;
        }

        @NonNull
        public a a(@NonNull Set<String> set) {
            this.f843a.k = set;
            return this;
        }

        @NonNull
        public a a(boolean z) {
            this.f843a.l = z;
            return this;
        }

        @NonNull
        public a a(int i) {
            this.f843a.m = i;
            return this;
        }

        @NonNull
        public c a() {
            if (!TextUtils.isEmpty(this.f843a.e)) {
                c cVar = this.f843a;
                Intent[] intentArr = cVar.f841c;
                if (intentArr != null && intentArr.length != 0) {
                    return cVar;
                }
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            throw new IllegalArgumentException("Shortcut must have a non-empty label");
        }

        @RequiresApi(25)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public a(@NonNull Context context, @NonNull ShortcutInfo shortcutInfo) {
            c cVar = this.f843a;
            cVar.f839a = context;
            cVar.f840b = shortcutInfo.getId();
            Intent[] intents = shortcutInfo.getIntents();
            this.f843a.f841c = (Intent[]) Arrays.copyOf(intents, intents.length);
            this.f843a.f842d = shortcutInfo.getActivity();
            this.f843a.e = shortcutInfo.getShortLabel();
            this.f843a.f = shortcutInfo.getLongLabel();
            this.f843a.g = shortcutInfo.getDisabledMessage();
            this.f843a.k = shortcutInfo.getCategories();
            this.f843a.j = c.b(shortcutInfo.getExtras());
            this.f843a.m = shortcutInfo.getRank();
        }
    }

    c() {
    }

    @RequiresApi(22)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    private PersistableBundle l() {
        PersistableBundle persistableBundle = new PersistableBundle();
        q[] qVarArr = this.j;
        if (qVarArr != null && qVarArr.length > 0) {
            persistableBundle.putInt(n, qVarArr.length);
            int i = 0;
            while (i < this.j.length) {
                StringBuilder sb = new StringBuilder();
                sb.append(o);
                int i2 = i + 1;
                sb.append(i2);
                persistableBundle.putPersistableBundle(sb.toString(), this.j[i].j());
                i = i2;
            }
        }
        persistableBundle.putBoolean(p, this.l);
        return persistableBundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Intent a(Intent intent) {
        Intent[] intentArr = this.f841c;
        intent.putExtra("android.intent.extra.shortcut.INTENT", intentArr[intentArr.length - 1]).putExtra("android.intent.extra.shortcut.NAME", this.e.toString());
        if (this.h != null) {
            Drawable drawable = null;
            if (this.i) {
                PackageManager packageManager = this.f839a.getPackageManager();
                ComponentName componentName = this.f842d;
                if (componentName != null) {
                    try {
                        drawable = packageManager.getActivityIcon(componentName);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                if (drawable == null) {
                    drawable = this.f839a.getApplicationInfo().loadIcon(packageManager);
                }
            }
            this.h.a(intent, drawable, this.f839a);
        }
        return intent;
    }

    @Nullable
    public Set<String> b() {
        return this.k;
    }

    @Nullable
    public CharSequence c() {
        return this.g;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public IconCompat d() {
        return this.h;
    }

    @NonNull
    public String e() {
        return this.f840b;
    }

    @NonNull
    public Intent f() {
        Intent[] intentArr = this.f841c;
        return intentArr[intentArr.length - 1];
    }

    @NonNull
    public Intent[] g() {
        Intent[] intentArr = this.f841c;
        return (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
    }

    @Nullable
    public CharSequence h() {
        return this.f;
    }

    public int i() {
        return this.m;
    }

    @NonNull
    public CharSequence j() {
        return this.e;
    }

    @RequiresApi(25)
    public ShortcutInfo k() {
        ShortcutInfo.Builder intents = new ShortcutInfo.Builder(this.f839a, this.f840b).setShortLabel(this.e).setIntents(this.f841c);
        IconCompat iconCompat = this.h;
        if (iconCompat != null) {
            intents.setIcon(iconCompat.c(this.f839a));
        }
        if (!TextUtils.isEmpty(this.f)) {
            intents.setLongLabel(this.f);
        }
        if (!TextUtils.isEmpty(this.g)) {
            intents.setDisabledMessage(this.g);
        }
        ComponentName componentName = this.f842d;
        if (componentName != null) {
            intents.setActivity(componentName);
        }
        Set<String> set = this.k;
        if (set != null) {
            intents.setCategories(set);
        }
        intents.setRank(this.m);
        if (Build.VERSION.SDK_INT >= 29) {
            q[] qVarArr = this.j;
            if (qVarArr != null && qVarArr.length > 0) {
                Person[] personArr = new Person[qVarArr.length];
                for (int i = 0; i < personArr.length; i++) {
                    personArr[i] = this.j[i].g();
                }
                intents.setPersons(personArr);
            }
            intents.setLongLived(this.l);
        } else {
            intents.setExtras(l());
        }
        return intents.build();
    }

    @VisibleForTesting
    @Nullable
    @RequiresApi(25)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    static q[] b(@NonNull PersistableBundle persistableBundle) {
        if (persistableBundle == null || !persistableBundle.containsKey(n)) {
            return null;
        }
        int i = persistableBundle.getInt(n);
        q[] qVarArr = new q[i];
        int i2 = 0;
        while (i2 < i) {
            StringBuilder sb = new StringBuilder();
            sb.append(o);
            int i3 = i2 + 1;
            sb.append(i3);
            qVarArr[i2] = q.a(persistableBundle.getPersistableBundle(sb.toString()));
            i2 = i3;
        }
        return qVarArr;
    }

    @Nullable
    public ComponentName a() {
        return this.f842d;
    }

    @RequiresApi(25)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @VisibleForTesting
    static boolean a(@NonNull PersistableBundle persistableBundle) {
        if (persistableBundle == null || !persistableBundle.containsKey(p)) {
            return false;
        }
        return persistableBundle.getBoolean(p);
    }
}
