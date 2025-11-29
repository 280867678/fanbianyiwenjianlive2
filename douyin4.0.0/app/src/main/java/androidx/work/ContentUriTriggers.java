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
    private final Set<C1299a> f9480a = new HashSet();

    /* renamed from: a */
    public void m34915a(@NonNull Uri uri, boolean z) {
        this.f9480a.add(new C1299a(uri, z));
    }

    @NonNull
    /* renamed from: a */
    public Set<C1299a> m34916a() {
        return this.f9480a;
    }

    /* renamed from: b */
    public int m34914b() {
        return this.f9480a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f9480a.equals(((ContentUriTriggers) obj).f9480a);
    }

    public int hashCode() {
        return this.f9480a.hashCode();
    }

    /* compiled from: ContentUriTriggers.java */
    /* renamed from: androidx.work.c$a */
    /* loaded from: classes.dex */
    public static final class C1299a {
        @NonNull

        /* renamed from: a */
        private final Uri f9481a;

        /* renamed from: b */
        private final boolean f9482b;

        C1299a(@NonNull Uri uri, boolean z) {
            this.f9481a = uri;
            this.f9482b = z;
        }

        @NonNull
        /* renamed from: a */
        public Uri m34913a() {
            return this.f9481a;
        }

        /* renamed from: b */
        public boolean m34912b() {
            return this.f9482b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C1299a aVar = (C1299a) obj;
            return this.f9482b == aVar.f9482b && this.f9481a.equals(aVar.f9481a);
        }

        public int hashCode() {
            return (this.f9481a.hashCode() * 31) + (this.f9482b ? 1 : 0);
        }
    }
}
