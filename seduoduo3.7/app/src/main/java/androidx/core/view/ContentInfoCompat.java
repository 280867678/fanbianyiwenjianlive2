package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class ContentInfoCompat {
    @NonNull

    /* renamed from: a */
    public final ClipData f3540a;

    /* renamed from: b */
    public final int f3541b;

    /* renamed from: c */
    public final int f3542c;
    @Nullable

    /* renamed from: d */
    public final Uri f3543d;
    @Nullable

    /* renamed from: e */
    public final Bundle f3544e;

    /* loaded from: classes.dex */
    public static final class Builder {
        @NonNull

        /* renamed from: a */
        public ClipData f3545a;

        /* renamed from: b */
        public int f3546b;

        /* renamed from: c */
        public int f3547c;
        @Nullable

        /* renamed from: d */
        public Uri f3548d;
        @Nullable

        /* renamed from: e */
        public Bundle f3549e;

        public Builder(@NonNull ClipData clipData, int i) {
            this.f3545a = clipData;
            this.f3546b = i;
        }

        @NonNull
        /* renamed from: a */
        public Builder m39752a(int i) {
            this.f3547c = i;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Builder m39751a(@Nullable Uri uri) {
            this.f3548d = uri;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Builder m39750a(@Nullable Bundle bundle) {
            this.f3549e = bundle;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public ContentInfoCompat m39753a() {
            return new ContentInfoCompat(this);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Source {
    }

    public ContentInfoCompat(Builder builder) {
        ClipData clipData = builder.f3545a;
        Preconditions.m39784a(clipData);
        this.f3540a = clipData;
        int i = builder.f3546b;
        Preconditions.m39785a(i, 0, 3, "source");
        this.f3541b = i;
        int i2 = builder.f3547c;
        Preconditions.m39786a(i2, 1);
        this.f3542c = i2;
        this.f3543d = builder.f3548d;
        this.f3544e = builder.f3549e;
    }

    @NonNull
    /* renamed from: a */
    public static String m39757a(int i) {
        return (i & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i);
    }

    @NonNull
    /* renamed from: b */
    public static String m39755b(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? String.valueOf(i) : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    /* renamed from: c */
    public int m39754c() {
        return this.f3541b;
    }

    @NonNull
    public String toString() {
        return "ContentInfoCompat{clip=" + this.f3540a + ", source=" + m39755b(this.f3541b) + ", flags=" + m39757a(this.f3542c) + ", linkUri=" + this.f3543d + ", extras=" + this.f3544e + "}";
    }

    @NonNull
    /* renamed from: a */
    public ClipData m39758a() {
        return this.f3540a;
    }

    /* renamed from: b */
    public int m39756b() {
        return this.f3542c;
    }
}
