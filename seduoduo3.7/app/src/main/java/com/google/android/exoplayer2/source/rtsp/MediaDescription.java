package com.google.android.exoplayer2.source.rtsp;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableMap;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class MediaDescription {

    /* renamed from: a */
    public final String f17639a;

    /* renamed from: b */
    public final int f17640b;

    /* renamed from: c */
    public final String f17641c;

    /* renamed from: d */
    public final int f17642d;

    /* renamed from: e */
    public final int f17643e;
    @Nullable

    /* renamed from: f */
    public final String f17644f;
    @Nullable

    /* renamed from: g */
    public final String f17645g;
    @Nullable

    /* renamed from: h */
    public final String f17646h;

    /* renamed from: i */
    public final ImmutableMap<String, String> f17647i;

    /* renamed from: j */
    public final RtpMapAttribute f17648j;

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public final String f17649a;

        /* renamed from: b */
        public final int f17650b;

        /* renamed from: c */
        public final String f17651c;

        /* renamed from: d */
        public final int f17652d;

        /* renamed from: e */
        public final HashMap<String, String> f17653e = new HashMap<>();

        /* renamed from: f */
        public int f17654f = -1;
        @Nullable

        /* renamed from: g */
        public String f17655g;
        @Nullable

        /* renamed from: h */
        public String f17656h;
        @Nullable

        /* renamed from: i */
        public String f17657i;

        public Builder(String str, int i, String str2, int i2) {
            this.f17649a = str;
            this.f17650b = i;
            this.f17651c = str2;
            this.f17652d = i2;
        }

        /* renamed from: a */
        public Builder m27338a(String str) {
            this.f17656h = str;
            return this;
        }

        /* renamed from: b */
        public Builder m27335b(String str) {
            this.f17657i = str;
            return this;
        }

        /* renamed from: c */
        public Builder m27333c(String str) {
            this.f17655g = str;
            return this;
        }

        /* renamed from: a */
        public Builder m27340a(int i) {
            this.f17654f = i;
            return this;
        }

        /* renamed from: a */
        public Builder m27337a(String str, String str2) {
            this.f17653e.put(str, str2);
            return this;
        }

        /* renamed from: a */
        public MediaDescription m27341a() {
            try {
                Assertions.m25710b(this.f17653e.containsKey("rtpmap"));
                String str = this.f17653e.get("rtpmap");
                Util.m25335a(str);
                return new MediaDescription(this, ImmutableMap.m18400a(this.f17653e), RtpMapAttribute.m27327a(str));
            } catch (ParserException e) {
                throw new IllegalStateException(e);
            }
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface MediaType {
    }

    /* loaded from: classes.dex */
    public static final class RtpMapAttribute {

        /* renamed from: a */
        public final int f17658a;

        /* renamed from: b */
        public final String f17659b;

        /* renamed from: c */
        public final int f17660c;

        /* renamed from: d */
        public final int f17661d;

        public RtpMapAttribute(int i, String str, int i2, int i3) {
            this.f17658a = i;
            this.f17659b = str;
            this.f17660c = i2;
            this.f17661d = i3;
        }

        /* renamed from: a */
        public static RtpMapAttribute m27327a(String str) throws ParserException {
            String[] a = Util.m25330a(str, " ");
            Assertions.m25714a(a.length == 2);
            int d = RtspMessageUtil.m27114d(a[0]);
            String[] a2 = Util.m25330a(a[1], "/");
            Assertions.m25714a(a2.length >= 2);
            int d2 = RtspMessageUtil.m27114d(a2[1]);
            int i = -1;
            if (a2.length == 3) {
                i = RtspMessageUtil.m27114d(a2[2]);
            }
            return new RtpMapAttribute(d, a2[0], d2, i);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || RtpMapAttribute.class != obj.getClass()) {
                return false;
            }
            RtpMapAttribute rtpMapAttribute = (RtpMapAttribute) obj;
            return this.f17658a == rtpMapAttribute.f17658a && this.f17659b.equals(rtpMapAttribute.f17659b) && this.f17660c == rtpMapAttribute.f17660c && this.f17661d == rtpMapAttribute.f17661d;
        }

        public int hashCode() {
            return ((((((TbsListener.ErrorCode.INCR_UPDATE_FAIL + this.f17658a) * 31) + this.f17659b.hashCode()) * 31) + this.f17660c) * 31) + this.f17661d;
        }
    }

    /* renamed from: a */
    public ImmutableMap<String, String> m27342a() {
        String str = this.f17647i.get("fmtp");
        if (str == null) {
            return ImmutableMap.m18396j();
        }
        String[] b = Util.m25294b(str, " ");
        Assertions.m25713a(b.length == 2, str);
        String[] a = Util.m25330a(b[1], ";\\s?");
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        for (String str2 : a) {
            String[] b2 = Util.m25294b(str2, "=");
            builder.mo18335a(b2[0], b2[1]);
        }
        return builder.mo18338a();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MediaDescription.class != obj.getClass()) {
            return false;
        }
        MediaDescription mediaDescription = (MediaDescription) obj;
        return this.f17639a.equals(mediaDescription.f17639a) && this.f17640b == mediaDescription.f17640b && this.f17641c.equals(mediaDescription.f17641c) && this.f17642d == mediaDescription.f17642d && this.f17643e == mediaDescription.f17643e && this.f17647i.equals(mediaDescription.f17647i) && this.f17648j.equals(mediaDescription.f17648j) && Util.m25334a((Object) this.f17644f, (Object) mediaDescription.f17644f) && Util.m25334a((Object) this.f17645g, (Object) mediaDescription.f17645g) && Util.m25334a((Object) this.f17646h, (Object) mediaDescription.f17646h);
    }

    public int hashCode() {
        int hashCode = (((((((((((((TbsListener.ErrorCode.INCR_UPDATE_FAIL + this.f17639a.hashCode()) * 31) + this.f17640b) * 31) + this.f17641c.hashCode()) * 31) + this.f17642d) * 31) + this.f17643e) * 31) + this.f17647i.hashCode()) * 31) + this.f17648j.hashCode()) * 31;
        String str = this.f17644f;
        int i = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f17645g;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f17646h;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode3 + i;
    }

    public MediaDescription(Builder builder, ImmutableMap<String, String> immutableMap, RtpMapAttribute rtpMapAttribute) {
        this.f17639a = builder.f17649a;
        this.f17640b = builder.f17650b;
        this.f17641c = builder.f17651c;
        this.f17642d = builder.f17652d;
        this.f17644f = builder.f17655g;
        this.f17645g = builder.f17656h;
        this.f17643e = builder.f17654f;
        this.f17646h = builder.f17657i;
        this.f17647i = immutableMap;
        this.f17648j = rtpMapAttribute;
    }
}
