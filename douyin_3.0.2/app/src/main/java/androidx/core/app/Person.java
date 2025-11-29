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
    private static final String f3224g = "name";

    /* renamed from: h */
    private static final String f3225h = "icon";

    /* renamed from: i */
    private static final String f3226i = "uri";

    /* renamed from: j */
    private static final String f3227j = "key";

    /* renamed from: k */
    private static final String f3228k = "isBot";

    /* renamed from: l */
    private static final String f3229l = "isImportant";
    @Nullable

    /* renamed from: a */
    CharSequence f3230a;
    @Nullable

    /* renamed from: b */
    IconCompat f3231b;
    @Nullable

    /* renamed from: c */
    String f3232c;
    @Nullable

    /* renamed from: d */
    String f3233d;

    /* renamed from: e */
    boolean f3234e;

    /* renamed from: f */
    boolean f3235f;

    @NonNull
    /* renamed from: a */
    public static Person m36071a(@NonNull Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f3225h);
        return new C0381a().m36058a(bundle.getCharSequence("name")).m36059a(bundle2 != null ? IconCompat.m35709a(bundle2) : null).m36057a(bundle.getString(f3226i)).m36055b(bundle.getString("key")).m36056a(bundle.getBoolean(f3228k)).m36054b(bundle.getBoolean(f3229l)).m36060a();
    }

    @NonNull
    @RequiresApi(22)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Person m36070a(@NonNull PersistableBundle persistableBundle) {
        return new C0381a().m36058a((CharSequence) persistableBundle.getString("name")).m36057a(persistableBundle.getString(f3226i)).m36055b(persistableBundle.getString("key")).m36056a(persistableBundle.getBoolean(f3228k)).m36054b(persistableBundle.getBoolean(f3229l)).m36060a();
    }

    @NonNull
    @RequiresApi(28)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Person m36072a(@NonNull android.app.Person person) {
        return new C0381a().m36058a(person.getName()).m36059a(person.getIcon() != null ? IconCompat.m35711a(person.getIcon()) : null).m36057a(person.getUri()).m36055b(person.getKey()).m36056a(person.isBot()).m36054b(person.isImportant()).m36060a();
    }

    Person(C0381a aVar) {
        this.f3230a = aVar.f3236a;
        this.f3231b = aVar.f3237b;
        this.f3232c = aVar.f3238c;
        this.f3233d = aVar.f3239d;
        this.f3234e = aVar.f3240e;
        this.f3235f = aVar.f3241f;
    }

    @NonNull
    /* renamed from: a */
    public Bundle m36073a() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f3230a);
        IconCompat iconCompat = this.f3231b;
        bundle.putBundle(f3225h, iconCompat != null ? iconCompat.m35693g() : null);
        bundle.putString(f3226i, this.f3232c);
        bundle.putString("key", this.f3233d);
        bundle.putBoolean(f3228k, this.f3234e);
        bundle.putBoolean(f3229l, this.f3235f);
        return bundle;
    }

    @NonNull
    @RequiresApi(22)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: b */
    public PersistableBundle m36069b() {
        PersistableBundle persistableBundle = new PersistableBundle();
        CharSequence charSequence = this.f3230a;
        persistableBundle.putString("name", charSequence != null ? charSequence.toString() : null);
        persistableBundle.putString(f3226i, this.f3232c);
        persistableBundle.putString("key", this.f3233d);
        persistableBundle.putBoolean(f3228k, this.f3234e);
        persistableBundle.putBoolean(f3229l, this.f3235f);
        return persistableBundle;
    }

    @NonNull
    /* renamed from: c */
    public C0381a m36068c() {
        return new C0381a(this);
    }

    @NonNull
    @RequiresApi(28)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: d */
    public android.app.Person m36067d() {
        return new Person.Builder().setName(m36066e()).setIcon(m36065f() != null ? m36065f().m35694f() : null).setUri(m36064g()).setKey(m36063h()).setBot(m36062i()).setImportant(m36061j()).build();
    }

    @Nullable
    /* renamed from: e */
    public CharSequence m36066e() {
        return this.f3230a;
    }

    @Nullable
    /* renamed from: f */
    public IconCompat m36065f() {
        return this.f3231b;
    }

    @Nullable
    /* renamed from: g */
    public String m36064g() {
        return this.f3232c;
    }

    @Nullable
    /* renamed from: h */
    public String m36063h() {
        return this.f3233d;
    }

    /* renamed from: i */
    public boolean m36062i() {
        return this.f3234e;
    }

    /* renamed from: j */
    public boolean m36061j() {
        return this.f3235f;
    }

    /* compiled from: Person.java */
    /* renamed from: androidx.core.app.q$a */
    /* loaded from: classes.dex */
    public static class C0381a {
        @Nullable

        /* renamed from: a */
        CharSequence f3236a;
        @Nullable

        /* renamed from: b */
        IconCompat f3237b;
        @Nullable

        /* renamed from: c */
        String f3238c;
        @Nullable

        /* renamed from: d */
        String f3239d;

        /* renamed from: e */
        boolean f3240e;

        /* renamed from: f */
        boolean f3241f;

        public C0381a() {
        }

        C0381a(Person qVar) {
            this.f3236a = qVar.f3230a;
            this.f3237b = qVar.f3231b;
            this.f3238c = qVar.f3232c;
            this.f3239d = qVar.f3233d;
            this.f3240e = qVar.f3234e;
            this.f3241f = qVar.f3235f;
        }

        @NonNull
        /* renamed from: a */
        public C0381a m36058a(@Nullable CharSequence charSequence) {
            this.f3236a = charSequence;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0381a m36059a(@Nullable IconCompat iconCompat) {
            this.f3237b = iconCompat;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0381a m36057a(@Nullable String str) {
            this.f3238c = str;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C0381a m36055b(@Nullable String str) {
            this.f3239d = str;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0381a m36056a(boolean z) {
            this.f3240e = z;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C0381a m36054b(boolean z) {
            this.f3241f = z;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Person m36060a() {
            return new Person(this);
        }
    }
}
