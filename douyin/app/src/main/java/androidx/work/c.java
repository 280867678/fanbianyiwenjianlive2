package androidx.work;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.HashSet;
import java.util.Set;

/* compiled from: ContentUriTriggers.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Set<a> f2180a = new HashSet();

    /* compiled from: ContentUriTriggers.java */
    /* loaded from: classes.dex */
    public static final class a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final Uri f2181a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f2182b;

        a(@NonNull Uri uri, boolean z) {
            this.f2181a = uri;
            this.f2182b = z;
        }

        @NonNull
        public Uri a() {
            return this.f2181a;
        }

        public boolean b() {
            return this.f2182b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f2182b == aVar.f2182b && this.f2181a.equals(aVar.f2181a);
        }

        public int hashCode() {
            return (this.f2181a.hashCode() * 31) + (this.f2182b ? 1 : 0);
        }
    }

    public void a(@NonNull Uri uri, boolean z) {
        this.f2180a.add(new a(uri, z));
    }

    public int b() {
        return this.f2180a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return this.f2180a.equals(((c) obj).f2180a);
    }

    public int hashCode() {
        return this.f2180a.hashCode();
    }

    @NonNull
    public Set<a> a() {
        return this.f2180a;
    }
}
