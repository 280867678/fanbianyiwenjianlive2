package com.google.android.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Objects;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.List;
import p013c.p017b.p018a.p019a.C0852d;

/* loaded from: classes.dex */
public final class MediaMetadata implements Bundleable {

    /* renamed from: a */
    public static final MediaMetadata f14056a = new Builder().m30434a();

    /* renamed from: b */
    public static final Bundleable.Creator<MediaMetadata> f14057b = C0852d.f6726a;
    @Nullable

    /* renamed from: c */
    public final CharSequence f14058c;
    @Nullable

    /* renamed from: d */
    public final CharSequence f14059d;
    @Nullable

    /* renamed from: e */
    public final CharSequence f14060e;
    @Nullable

    /* renamed from: f */
    public final CharSequence f14061f;
    @Nullable

    /* renamed from: g */
    public final CharSequence f14062g;
    @Nullable

    /* renamed from: h */
    public final CharSequence f14063h;
    @Nullable

    /* renamed from: i */
    public final CharSequence f14064i;
    @Nullable

    /* renamed from: j */
    public final Uri f14065j;
    @Nullable

    /* renamed from: k */
    public final Rating f14066k;
    @Nullable

    /* renamed from: l */
    public final Rating f14067l;
    @Nullable

    /* renamed from: m */
    public final byte[] f14068m;
    @Nullable

    /* renamed from: n */
    public final Uri f14069n;
    @Nullable

    /* renamed from: o */
    public final Integer f14070o;
    @Nullable

    /* renamed from: p */
    public final Integer f14071p;
    @Nullable

    /* renamed from: q */
    public final Integer f14072q;
    @Nullable

    /* renamed from: r */
    public final Boolean f14073r;
    @Nullable

    /* renamed from: s */
    public final Integer f14074s;
    @Nullable

    /* renamed from: t */
    public final Bundle f14075t;

    /* loaded from: classes.dex */
    public static final class Builder {
        @Nullable

        /* renamed from: a */
        public CharSequence f14076a;
        @Nullable

        /* renamed from: b */
        public CharSequence f14077b;
        @Nullable

        /* renamed from: c */
        public CharSequence f14078c;
        @Nullable

        /* renamed from: d */
        public CharSequence f14079d;
        @Nullable

        /* renamed from: e */
        public CharSequence f14080e;
        @Nullable

        /* renamed from: f */
        public CharSequence f14081f;
        @Nullable

        /* renamed from: g */
        public CharSequence f14082g;
        @Nullable

        /* renamed from: h */
        public Uri f14083h;
        @Nullable

        /* renamed from: i */
        public Rating f14084i;
        @Nullable

        /* renamed from: j */
        public Rating f14085j;
        @Nullable

        /* renamed from: k */
        public byte[] f14086k;
        @Nullable

        /* renamed from: l */
        public Uri f14087l;
        @Nullable

        /* renamed from: m */
        public Integer f14088m;
        @Nullable

        /* renamed from: n */
        public Integer f14089n;
        @Nullable

        /* renamed from: o */
        public Integer f14090o;
        @Nullable

        /* renamed from: p */
        public Boolean f14091p;
        @Nullable

        /* renamed from: q */
        public Integer f14092q;
        @Nullable

        /* renamed from: r */
        public Bundle f14093r;

        public Builder() {
        }

        /* renamed from: a */
        public Builder m30431a(@Nullable CharSequence charSequence) {
            this.f14079d = charSequence;
            return this;
        }

        /* renamed from: b */
        public Builder m30426b(@Nullable CharSequence charSequence) {
            this.f14078c = charSequence;
            return this;
        }

        /* renamed from: c */
        public Builder m30423c(@Nullable CharSequence charSequence) {
            this.f14077b = charSequence;
            return this;
        }

        /* renamed from: d */
        public Builder m30420d(@Nullable CharSequence charSequence) {
            this.f14076a = charSequence;
            return this;
        }

        public Builder(MediaMetadata mediaMetadata) {
            this.f14076a = mediaMetadata.f14058c;
            this.f14077b = mediaMetadata.f14059d;
            this.f14078c = mediaMetadata.f14060e;
            this.f14079d = mediaMetadata.f14061f;
            this.f14080e = mediaMetadata.f14062g;
            this.f14081f = mediaMetadata.f14063h;
            this.f14082g = mediaMetadata.f14064i;
            this.f14083h = mediaMetadata.f14065j;
            this.f14084i = mediaMetadata.f14066k;
            this.f14085j = mediaMetadata.f14067l;
            this.f14086k = mediaMetadata.f14068m;
            this.f14087l = mediaMetadata.f14069n;
            this.f14088m = mediaMetadata.f14070o;
            this.f14089n = mediaMetadata.f14071p;
            this.f14090o = mediaMetadata.f14072q;
            this.f14091p = mediaMetadata.f14073r;
            this.f14092q = mediaMetadata.f14074s;
            this.f14093r = mediaMetadata.f14075t;
        }

        /* renamed from: a */
        public Builder m30428a(@Nullable byte[] bArr) {
            this.f14086k = bArr == null ? null : (byte[]) bArr.clone();
            return this;
        }

        /* renamed from: b */
        public Builder m30425b(@Nullable Integer num) {
            this.f14088m = num;
            return this;
        }

        /* renamed from: c */
        public Builder m30422c(@Nullable Integer num) {
            this.f14092q = num;
            return this;
        }

        /* renamed from: a */
        public Builder m30430a(@Nullable Integer num) {
            this.f14089n = num;
            return this;
        }

        /* renamed from: a */
        public Builder m30432a(Metadata metadata) {
            for (int i = 0; i < metadata.m28504a(); i++) {
                metadata.m28503a(i).mo27481a(this);
            }
            return this;
        }

        /* renamed from: a */
        public Builder m30429a(List<Metadata> list) {
            for (int i = 0; i < list.size(); i++) {
                Metadata metadata = list.get(i);
                for (int i2 = 0; i2 < metadata.m28504a(); i2++) {
                    metadata.m28503a(i2).mo27481a(this);
                }
            }
            return this;
        }

        /* renamed from: a */
        public MediaMetadata m30434a() {
            return new MediaMetadata(this);
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FolderType {
    }

    /* renamed from: a */
    public Builder m30435a() {
        return new Builder();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MediaMetadata.class != obj.getClass()) {
            return false;
        }
        MediaMetadata mediaMetadata = (MediaMetadata) obj;
        return Util.m25334a(this.f14058c, mediaMetadata.f14058c) && Util.m25334a(this.f14059d, mediaMetadata.f14059d) && Util.m25334a(this.f14060e, mediaMetadata.f14060e) && Util.m25334a(this.f14061f, mediaMetadata.f14061f) && Util.m25334a(this.f14062g, mediaMetadata.f14062g) && Util.m25334a(this.f14063h, mediaMetadata.f14063h) && Util.m25334a(this.f14064i, mediaMetadata.f14064i) && Util.m25334a(this.f14065j, mediaMetadata.f14065j) && Util.m25334a(this.f14066k, mediaMetadata.f14066k) && Util.m25334a(this.f14067l, mediaMetadata.f14067l) && Arrays.equals(this.f14068m, mediaMetadata.f14068m) && Util.m25334a(this.f14069n, mediaMetadata.f14069n) && Util.m25334a(this.f14070o, mediaMetadata.f14070o) && Util.m25334a(this.f14071p, mediaMetadata.f14071p) && Util.m25334a(this.f14072q, mediaMetadata.f14072q) && Util.m25334a(this.f14073r, mediaMetadata.f14073r) && Util.m25334a(this.f14074s, mediaMetadata.f14074s);
    }

    public int hashCode() {
        return Objects.m19051a(this.f14058c, this.f14059d, this.f14060e, this.f14061f, this.f14062g, this.f14063h, this.f14064i, this.f14065j, this.f14066k, this.f14067l, Integer.valueOf(Arrays.hashCode(this.f14068m)), this.f14069n, this.f14070o, this.f14071p, this.f14072q, this.f14073r, this.f14074s);
    }

    public MediaMetadata(Builder builder) {
        this.f14058c = builder.f14076a;
        this.f14059d = builder.f14077b;
        this.f14060e = builder.f14078c;
        this.f14061f = builder.f14079d;
        this.f14062g = builder.f14080e;
        this.f14063h = builder.f14081f;
        this.f14064i = builder.f14082g;
        this.f14065j = builder.f14083h;
        this.f14066k = builder.f14084i;
        this.f14067l = builder.f14085j;
        this.f14068m = builder.f14086k;
        this.f14069n = builder.f14087l;
        this.f14070o = builder.f14088m;
        this.f14071p = builder.f14089n;
        this.f14072q = builder.f14090o;
        this.f14073r = builder.f14091p;
        this.f14074s = builder.f14092q;
        this.f14075t = builder.f14093r;
    }
}
