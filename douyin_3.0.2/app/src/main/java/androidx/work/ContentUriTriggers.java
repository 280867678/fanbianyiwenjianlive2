package androidx.work;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.HashSet;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.c */
/* loaded from: classes.dex */
public final class ContentUriTriggers {

    /* renamed from: a */
    private final Set<C1115a> f8082a = new HashSet();

    /* renamed from: a */
    public void m30943a(@NonNull Uri uri, boolean z) {
        this.f8082a.add(new C1115a(uri, z));
    }

    @NonNull
    /* renamed from: a */
    public Set<C1115a> m30944a() {
        return this.f8082a;
    }

    /* renamed from: b */
    public int m30942b() {
        return this.f8082a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f8082a.equals(((ContentUriTriggers) obj).f8082a);
    }

    public int hashCode() {
        return this.f8082a.hashCode();
    }

    /* compiled from: ContentUriTriggers.java */
    /* renamed from: androidx.work.c$a */
    /* loaded from: classes.dex */
    public static final class C1115a {
        @NonNull

        /* renamed from: a */
        private final Uri f8083a;

        /* renamed from: b */
        private final boolean f8084b;

        C1115a(@NonNull Uri uri, boolean z) {
            this.f8083a = uri;
            this.f8084b = z;
        }

        @NonNull
        /* renamed from: a */
        public Uri m30941a() {
            return this.f8083a;
        }

        /* renamed from: b */
        public boolean m30940b() {
            return this.f8084b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C1115a aVar = (C1115a) obj;
            return this.f8084b == aVar.f8084b && this.f8083a.equals(aVar.f8083a);
        }

        public int hashCode() {
            return (this.f8083a.hashCode() * 31) + (this.f8084b ? 1 : 0);
        }
    }
}
