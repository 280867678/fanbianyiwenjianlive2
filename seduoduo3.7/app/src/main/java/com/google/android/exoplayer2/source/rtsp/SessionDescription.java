package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SessionDescription {

    /* renamed from: a */
    public final ImmutableMap<String, String> f17836a;

    /* renamed from: b */
    public final ImmutableList<MediaDescription> f17837b;

    /* renamed from: c */
    public final String f17838c;

    /* renamed from: d */
    public final String f17839d;

    /* renamed from: e */
    public final String f17840e;

    /* renamed from: f */
    public final int f17841f;
    @Nullable

    /* renamed from: g */
    public final Uri f17842g;
    @Nullable

    /* renamed from: h */
    public final String f17843h;
    @Nullable

    /* renamed from: i */
    public final String f17844i;
    @Nullable

    /* renamed from: j */
    public final String f17845j;
    @Nullable

    /* renamed from: k */
    public final String f17846k;
    @Nullable

    /* renamed from: l */
    public final String f17847l;

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public final HashMap<String, String> f17848a = new HashMap<>();

        /* renamed from: b */
        public final ImmutableList.Builder<MediaDescription> f17849b = new ImmutableList.Builder<>();

        /* renamed from: c */
        public int f17850c = -1;
        @Nullable

        /* renamed from: d */
        public String f17851d;
        @Nullable

        /* renamed from: e */
        public String f17852e;
        @Nullable

        /* renamed from: f */
        public String f17853f;
        @Nullable

        /* renamed from: g */
        public Uri f17854g;
        @Nullable

        /* renamed from: h */
        public String f17855h;
        @Nullable

        /* renamed from: i */
        public String f17856i;
        @Nullable

        /* renamed from: j */
        public String f17857j;
        @Nullable

        /* renamed from: k */
        public String f17858k;
        @Nullable

        /* renamed from: l */
        public String f17859l;

        /* renamed from: a */
        public Builder m27101a(Uri uri) {
            this.f17854g = uri;
            return this;
        }

        /* renamed from: b */
        public Builder m27095b(String str) {
            this.f17858k = str;
            return this;
        }

        /* renamed from: c */
        public Builder m27093c(String str) {
            this.f17856i = str;
            return this;
        }

        /* renamed from: d */
        public Builder m27091d(String str) {
            this.f17852e = str;
            return this;
        }

        /* renamed from: e */
        public Builder m27089e(String str) {
            this.f17859l = str;
            return this;
        }

        /* renamed from: f */
        public Builder m27087f(String str) {
            this.f17857j = str;
            return this;
        }

        /* renamed from: g */
        public Builder m27085g(String str) {
            this.f17851d = str;
            return this;
        }

        /* renamed from: h */
        public Builder m27083h(String str) {
            this.f17853f = str;
            return this;
        }

        /* renamed from: a */
        public Builder m27098a(String str) {
            this.f17855h = str;
            return this;
        }

        /* renamed from: a */
        public Builder m27102a(int i) {
            this.f17850c = i;
            return this;
        }

        /* renamed from: a */
        public Builder m27097a(String str, String str2) {
            this.f17848a.put(str, str2);
            return this;
        }

        /* renamed from: a */
        public Builder m27100a(MediaDescription mediaDescription) {
            this.f17849b.mo18319a((ImmutableList.Builder<MediaDescription>) mediaDescription);
            return this;
        }

        /* renamed from: a */
        public SessionDescription m27103a() {
            if (this.f17851d != null && this.f17852e != null && this.f17853f != null) {
                return new SessionDescription(this);
            }
            throw new IllegalStateException("One of more mandatory SDP fields are not set.");
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SessionDescription.class != obj.getClass()) {
            return false;
        }
        SessionDescription sessionDescription = (SessionDescription) obj;
        return this.f17841f == sessionDescription.f17841f && this.f17836a.equals(sessionDescription.f17836a) && this.f17837b.equals(sessionDescription.f17837b) && this.f17839d.equals(sessionDescription.f17839d) && this.f17838c.equals(sessionDescription.f17838c) && this.f17840e.equals(sessionDescription.f17840e) && Util.m25334a((Object) this.f17847l, (Object) sessionDescription.f17847l) && Util.m25334a(this.f17842g, sessionDescription.f17842g) && Util.m25334a((Object) this.f17845j, (Object) sessionDescription.f17845j) && Util.m25334a((Object) this.f17846k, (Object) sessionDescription.f17846k) && Util.m25334a((Object) this.f17843h, (Object) sessionDescription.f17843h) && Util.m25334a((Object) this.f17844i, (Object) sessionDescription.f17844i);
    }

    public int hashCode() {
        int hashCode = (((((((((((TbsListener.ErrorCode.INCR_UPDATE_FAIL + this.f17836a.hashCode()) * 31) + this.f17837b.hashCode()) * 31) + this.f17839d.hashCode()) * 31) + this.f17838c.hashCode()) * 31) + this.f17840e.hashCode()) * 31) + this.f17841f) * 31;
        String str = this.f17847l;
        int i = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Uri uri = this.f17842g;
        int hashCode3 = (hashCode2 + (uri == null ? 0 : uri.hashCode())) * 31;
        String str2 = this.f17845j;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f17846k;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f17843h;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f17844i;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode6 + i;
    }

    public SessionDescription(Builder builder) {
        this.f17836a = ImmutableMap.m18400a(builder.f17848a);
        this.f17837b = builder.f17849b.m18411a();
        String str = builder.f17851d;
        Util.m25335a(str);
        this.f17838c = str;
        String str2 = builder.f17852e;
        Util.m25335a(str2);
        this.f17839d = str2;
        String str3 = builder.f17853f;
        Util.m25335a(str3);
        this.f17840e = str3;
        this.f17842g = builder.f17854g;
        this.f17843h = builder.f17855h;
        this.f17841f = builder.f17850c;
        this.f17844i = builder.f17856i;
        this.f17845j = builder.f17858k;
        this.f17846k = builder.f17859l;
        this.f17847l = builder.f17857j;
    }
}
