package androidx.core.app;

import android.app.Person;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: Person.java */
/* loaded from: classes.dex */
public class q {
    private static final String g = "name";
    private static final String h = "icon";
    private static final String i = "uri";
    private static final String j = "key";
    private static final String k = "isBot";
    private static final String l = "isImportant";
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    CharSequence f791a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    IconCompat f792b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    String f793c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    String f794d;
    boolean e;
    boolean f;

    /* compiled from: Person.java */
    /* loaded from: classes.dex */
    public static class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        CharSequence f795a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        IconCompat f796b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        String f797c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        String f798d;
        boolean e;
        boolean f;

        public a() {
        }

        @NonNull
        public a a(@Nullable CharSequence charSequence) {
            this.f795a = charSequence;
            return this;
        }

        @NonNull
        public a b(@Nullable String str) {
            this.f797c = str;
            return this;
        }

        a(q qVar) {
            this.f795a = qVar.f791a;
            this.f796b = qVar.f792b;
            this.f797c = qVar.f793c;
            this.f798d = qVar.f794d;
            this.e = qVar.e;
            this.f = qVar.f;
        }

        @NonNull
        public a a(@Nullable IconCompat iconCompat) {
            this.f796b = iconCompat;
            return this;
        }

        @NonNull
        public a b(boolean z) {
            this.f = z;
            return this;
        }

        @NonNull
        public a a(@Nullable String str) {
            this.f798d = str;
            return this;
        }

        @NonNull
        public a a(boolean z) {
            this.e = z;
            return this;
        }

        @NonNull
        public q a() {
            return new q(this);
        }
    }

    q(a aVar) {
        this.f791a = aVar.f795a;
        this.f792b = aVar.f796b;
        this.f793c = aVar.f797c;
        this.f794d = aVar.f798d;
        this.e = aVar.e;
        this.f = aVar.f;
    }

    @NonNull
    public static q a(@NonNull Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(h);
        return new a().a(bundle.getCharSequence("name")).a(bundle2 != null ? IconCompat.a(bundle2) : null).b(bundle.getString(i)).a(bundle.getString("key")).a(bundle.getBoolean(k)).b(bundle.getBoolean(l)).a();
    }

    @Nullable
    public String b() {
        return this.f794d;
    }

    @Nullable
    public CharSequence c() {
        return this.f791a;
    }

    @Nullable
    public String d() {
        return this.f793c;
    }

    public boolean e() {
        return this.e;
    }

    public boolean f() {
        return this.f;
    }

    @NonNull
    @RequiresApi(28)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public Person g() {
        return new Person.Builder().setName(c()).setIcon(a() != null ? a().n() : null).setUri(d()).setKey(b()).setBot(e()).setImportant(f()).build();
    }

    @NonNull
    public a h() {
        return new a(this);
    }

    @NonNull
    public Bundle i() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f791a);
        IconCompat iconCompat = this.f792b;
        bundle.putBundle(h, iconCompat != null ? iconCompat.a() : null);
        bundle.putString(i, this.f793c);
        bundle.putString("key", this.f794d);
        bundle.putBoolean(k, this.e);
        bundle.putBoolean(l, this.f);
        return bundle;
    }

    @NonNull
    @RequiresApi(22)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public PersistableBundle j() {
        PersistableBundle persistableBundle = new PersistableBundle();
        CharSequence charSequence = this.f791a;
        persistableBundle.putString("name", charSequence != null ? charSequence.toString() : null);
        persistableBundle.putString(i, this.f793c);
        persistableBundle.putString("key", this.f794d);
        persistableBundle.putBoolean(k, this.e);
        persistableBundle.putBoolean(l, this.f);
        return persistableBundle;
    }

    @NonNull
    @RequiresApi(22)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static q a(@NonNull PersistableBundle persistableBundle) {
        return new a().a((CharSequence) persistableBundle.getString("name")).b(persistableBundle.getString(i)).a(persistableBundle.getString("key")).a(persistableBundle.getBoolean(k)).b(persistableBundle.getBoolean(l)).a();
    }

    @NonNull
    @RequiresApi(28)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static q a(@NonNull Person person) {
        return new a().a(person.getName()).a(person.getIcon() != null ? IconCompat.a(person.getIcon()) : null).b(person.getUri()).a(person.getKey()).a(person.isBot()).b(person.isImportant()).a();
    }

    @Nullable
    public IconCompat a() {
        return this.f792b;
    }
}
