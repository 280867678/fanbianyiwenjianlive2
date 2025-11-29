package androidx.core.app;

import android.app.Person;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;

/* renamed from: androidx.core.app.q */
/* loaded from: classes.dex */
public class Person {

    /* renamed from: g */
    private static final String f4581g = "name";

    /* renamed from: h */
    private static final String f4582h = "icon";

    /* renamed from: i */
    private static final String f4583i = "uri";

    /* renamed from: j */
    private static final String f4584j = "key";

    /* renamed from: k */
    private static final String f4585k = "isBot";

    /* renamed from: l */
    private static final String f4586l = "isImportant";
    @Nullable

    /* renamed from: a */
    CharSequence f4587a;
    @Nullable

    /* renamed from: b */
    IconCompat f4588b;
    @Nullable

    /* renamed from: c */
    String f4589c;
    @Nullable

    /* renamed from: d */
    String f4590d;

    /* renamed from: e */
    boolean f4591e;

    /* renamed from: f */
    boolean f4592f;

    @NonNull
    /* renamed from: a */
    public static Person m39872a(@NonNull Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f4582h);
        return new C0497a().m39859a(bundle.getCharSequence("name")).m39860a(bundle2 != null ? IconCompat.m39513a(bundle2) : null).m39858a(bundle.getString(f4583i)).m39856b(bundle.getString("key")).m39857a(bundle.getBoolean(f4585k)).m39855b(bundle.getBoolean(f4586l)).m39861a();
    }

    @NonNull
    @RequiresApi(22)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Person m39871a(@NonNull PersistableBundle persistableBundle) {
        return new C0497a().m39859a((CharSequence) persistableBundle.getString("name")).m39858a(persistableBundle.getString(f4583i)).m39856b(persistableBundle.getString("key")).m39857a(persistableBundle.getBoolean(f4585k)).m39855b(persistableBundle.getBoolean(f4586l)).m39861a();
    }

    @NonNull
    @RequiresApi(28)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Person m39873a(@NonNull android.app.Person person) {
        return new C0497a().m39859a(person.getName()).m39860a(person.getIcon() != null ? IconCompat.m39515a(person.getIcon()) : null).m39858a(person.getUri()).m39856b(person.getKey()).m39857a(person.isBot()).m39855b(person.isImportant()).m39861a();
    }

    Person(C0497a aVar) {
        this.f4587a = aVar.f4593a;
        this.f4588b = aVar.f4594b;
        this.f4589c = aVar.f4595c;
        this.f4590d = aVar.f4596d;
        this.f4591e = aVar.f4597e;
        this.f4592f = aVar.f4598f;
    }

    @NonNull
    /* renamed from: a */
    public Bundle m39874a() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f4587a);
        IconCompat iconCompat = this.f4588b;
        bundle.putBundle(f4582h, iconCompat != null ? iconCompat.m39492g() : null);
        bundle.putString(f4583i, this.f4589c);
        bundle.putString("key", this.f4590d);
        bundle.putBoolean(f4585k, this.f4591e);
        bundle.putBoolean(f4586l, this.f4592f);
        return bundle;
    }

    @NonNull
    @RequiresApi(22)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: b */
    public PersistableBundle m39870b() {
        PersistableBundle persistableBundle = new PersistableBundle();
        CharSequence charSequence = this.f4587a;
        persistableBundle.putString("name", charSequence != null ? charSequence.toString() : null);
        persistableBundle.putString(f4583i, this.f4589c);
        persistableBundle.putString("key", this.f4590d);
        persistableBundle.putBoolean(f4585k, this.f4591e);
        persistableBundle.putBoolean(f4586l, this.f4592f);
        return persistableBundle;
    }

    @NonNull
    /* renamed from: c */
    public C0497a m39869c() {
        return new C0497a(this);
    }

    @NonNull
    @RequiresApi(28)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: d */
    public android.app.Person m39868d() {
        return new Person.Builder().setName(m39867e()).setIcon(m39866f() != null ? m39866f().m39494f() : null).setUri(m39865g()).setKey(m39864h()).setBot(m39863i()).setImportant(m39862j()).build();
    }

    @Nullable
    /* renamed from: e */
    public CharSequence m39867e() {
        return this.f4587a;
    }

    @Nullable
    /* renamed from: f */
    public IconCompat m39866f() {
        return this.f4588b;
    }

    @Nullable
    /* renamed from: g */
    public String m39865g() {
        return this.f4589c;
    }

    @Nullable
    /* renamed from: h */
    public String m39864h() {
        return this.f4590d;
    }

    /* renamed from: i */
    public boolean m39863i() {
        return this.f4591e;
    }

    /* renamed from: j */
    public boolean m39862j() {
        return this.f4592f;
    }

    /* compiled from: Person.java */
    /* renamed from: androidx.core.app.q$a */
    /* loaded from: classes.dex */
    public static class C0497a {
        @Nullable

        /* renamed from: a */
        CharSequence f4593a;
        @Nullable

        /* renamed from: b */
        IconCompat f4594b;
        @Nullable

        /* renamed from: c */
        String f4595c;
        @Nullable

        /* renamed from: d */
        String f4596d;

        /* renamed from: e */
        boolean f4597e;

        /* renamed from: f */
        boolean f4598f;

        public C0497a() {
        }

        C0497a(Person qVar) {
            this.f4593a = qVar.f4587a;
            this.f4594b = qVar.f4588b;
            this.f4595c = qVar.f4589c;
            this.f4596d = qVar.f4590d;
            this.f4597e = qVar.f4591e;
            this.f4598f = qVar.f4592f;
        }

        @NonNull
        /* renamed from: a */
        public C0497a m39859a(@Nullable CharSequence charSequence) {
            this.f4593a = charSequence;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0497a m39860a(@Nullable IconCompat iconCompat) {
            this.f4594b = iconCompat;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0497a m39858a(@Nullable String str) {
            this.f4595c = str;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C0497a m39856b(@Nullable String str) {
            this.f4596d = str;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0497a m39857a(boolean z) {
            this.f4597e = z;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C0497a m39855b(boolean z) {
            this.f4598f = z;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Person m39861a() {
            return new Person(this);
        }
    }
}
