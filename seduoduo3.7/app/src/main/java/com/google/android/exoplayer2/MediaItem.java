package com.google.android.exoplayer2;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p013c.p017b.p018a.p019a.C0764F;
import p013c.p017b.p018a.p019a.C0765G;
import p013c.p017b.p018a.p019a.C0775Q;

/* loaded from: classes.dex */
public final class MediaItem implements Bundleable {

    /* renamed from: a */
    public static final Bundleable.Creator<MediaItem> f13985a = C0775Q.f6559a;

    /* renamed from: b */
    public final String f13986b;
    @Nullable

    /* renamed from: c */
    public final PlaybackProperties f13987c;

    /* renamed from: d */
    public final LiveConfiguration f13988d;

    /* renamed from: e */
    public final MediaMetadata f13989e;

    /* renamed from: f */
    public final ClippingProperties f13990f;

    /* loaded from: classes.dex */
    public static final class AdsConfiguration {

        /* renamed from: a */
        public final Uri f13991a;
        @Nullable

        /* renamed from: b */
        public final Object f13992b;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AdsConfiguration)) {
                return false;
            }
            AdsConfiguration adsConfiguration = (AdsConfiguration) obj;
            return this.f13991a.equals(adsConfiguration.f13991a) && Util.m25334a(this.f13992b, adsConfiguration.f13992b);
        }

        public int hashCode() {
            int hashCode = this.f13991a.hashCode() * 31;
            Object obj = this.f13992b;
            return hashCode + (obj != null ? obj.hashCode() : 0);
        }

        public AdsConfiguration(Uri uri, @Nullable Object obj) {
            this.f13991a = uri;
            this.f13992b = obj;
        }
    }

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: A */
        public float f13993A;

        /* renamed from: B */
        public float f13994B;
        @Nullable

        /* renamed from: a */
        public String f13995a;
        @Nullable

        /* renamed from: b */
        public Uri f13996b;
        @Nullable

        /* renamed from: c */
        public String f13997c;

        /* renamed from: d */
        public long f13998d;

        /* renamed from: e */
        public long f13999e;

        /* renamed from: f */
        public boolean f14000f;

        /* renamed from: g */
        public boolean f14001g;

        /* renamed from: h */
        public boolean f14002h;
        @Nullable

        /* renamed from: i */
        public Uri f14003i;

        /* renamed from: j */
        public Map<String, String> f14004j;
        @Nullable

        /* renamed from: k */
        public UUID f14005k;

        /* renamed from: l */
        public boolean f14006l;

        /* renamed from: m */
        public boolean f14007m;

        /* renamed from: n */
        public boolean f14008n;

        /* renamed from: o */
        public List<Integer> f14009o;
        @Nullable

        /* renamed from: p */
        public byte[] f14010p;

        /* renamed from: q */
        public List<StreamKey> f14011q;
        @Nullable

        /* renamed from: r */
        public String f14012r;

        /* renamed from: s */
        public List<Subtitle> f14013s;
        @Nullable

        /* renamed from: t */
        public Uri f14014t;
        @Nullable

        /* renamed from: u */
        public Object f14015u;
        @Nullable

        /* renamed from: v */
        public Object f14016v;
        @Nullable

        /* renamed from: w */
        public MediaMetadata f14017w;

        /* renamed from: x */
        public long f14018x;

        /* renamed from: y */
        public long f14019y;

        /* renamed from: z */
        public long f14020z;

        /* renamed from: a */
        public Builder m30454a(@Nullable Uri uri) {
            this.f14003i = uri;
            return this;
        }

        /* renamed from: b */
        public Builder m30443b(String str) {
            Assertions.m25717a(str);
            this.f13995a = str;
            return this;
        }

        /* renamed from: c */
        public Builder m30439c(@Nullable String str) {
            this.f13997c = str;
            return this;
        }

        public Builder() {
            this.f13999e = Long.MIN_VALUE;
            this.f14009o = Collections.emptyList();
            this.f14004j = Collections.emptyMap();
            this.f14011q = Collections.emptyList();
            this.f14013s = Collections.emptyList();
            this.f14018x = -9223372036854775807L;
            this.f14019y = -9223372036854775807L;
            this.f14020z = -9223372036854775807L;
            this.f13993A = -3.4028235E38f;
            this.f13994B = -3.4028235E38f;
        }

        /* renamed from: a */
        public Builder m30450a(@Nullable Map<String, String> map) {
            Map<String, String> map2;
            if (map == null || map.isEmpty()) {
                map2 = Collections.emptyMap();
            } else {
                map2 = Collections.unmodifiableMap(new HashMap(map));
            }
            this.f14004j = map2;
            return this;
        }

        /* renamed from: b */
        public Builder m30444b(@Nullable Uri uri) {
            this.f13996b = uri;
            return this;
        }

        /* renamed from: c */
        public Builder m30437c(boolean z) {
            this.f14007m = z;
            return this;
        }

        /* renamed from: b */
        public Builder m30441b(boolean z) {
            this.f14006l = z;
            return this;
        }

        /* renamed from: c */
        public Builder m30438c(@Nullable List<Subtitle> list) {
            List<Subtitle> list2;
            if (list == null || list.isEmpty()) {
                list2 = Collections.emptyList();
            } else {
                list2 = Collections.unmodifiableList(new ArrayList(list));
            }
            this.f14013s = list2;
            return this;
        }

        /* renamed from: b */
        public Builder m30442b(@Nullable List<StreamKey> list) {
            List<StreamKey> list2;
            if (list == null || list.isEmpty()) {
                list2 = Collections.emptyList();
            } else {
                list2 = Collections.unmodifiableList(new ArrayList(list));
            }
            this.f14011q = list2;
            return this;
        }

        /* renamed from: a */
        public Builder m30449a(@Nullable UUID uuid) {
            this.f14005k = uuid;
            return this;
        }

        /* renamed from: a */
        public Builder m30448a(boolean z) {
            this.f14008n = z;
            return this;
        }

        /* renamed from: c */
        public Builder m30440c(long j) {
            this.f14018x = j;
            return this;
        }

        /* renamed from: a */
        public Builder m30451a(@Nullable List<Integer> list) {
            List<Integer> list2;
            if (list == null || list.isEmpty()) {
                list2 = Collections.emptyList();
            } else {
                list2 = Collections.unmodifiableList(new ArrayList(list));
            }
            this.f14009o = list2;
            return this;
        }

        /* renamed from: b */
        public Builder m30445b(long j) {
            this.f14019y = j;
            return this;
        }

        /* renamed from: b */
        public Builder m30446b(float f) {
            this.f13993A = f;
            return this;
        }

        /* renamed from: a */
        public Builder m30447a(@Nullable byte[] bArr) {
            this.f14010p = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
            return this;
        }

        /* renamed from: a */
        public Builder m30452a(@Nullable String str) {
            this.f14012r = str;
            return this;
        }

        /* renamed from: a */
        public Builder m30455a(long j) {
            this.f14020z = j;
            return this;
        }

        public Builder(MediaItem mediaItem) {
            this();
            ClippingProperties clippingProperties = mediaItem.f13990f;
            this.f13999e = clippingProperties.f14023c;
            this.f14000f = clippingProperties.f14024d;
            this.f14001g = clippingProperties.f14025e;
            this.f13998d = clippingProperties.f14022b;
            this.f14002h = clippingProperties.f14026f;
            this.f13995a = mediaItem.f13986b;
            this.f14017w = mediaItem.f13989e;
            LiveConfiguration liveConfiguration = mediaItem.f13988d;
            this.f14018x = liveConfiguration.f14037c;
            this.f14019y = liveConfiguration.f14038d;
            this.f14020z = liveConfiguration.f14039e;
            this.f13993A = liveConfiguration.f14040f;
            this.f13994B = liveConfiguration.f14041g;
            PlaybackProperties playbackProperties = mediaItem.f13987c;
            if (playbackProperties != null) {
                this.f14012r = playbackProperties.f14047f;
                this.f13997c = playbackProperties.f14043b;
                this.f13996b = playbackProperties.f14042a;
                this.f14011q = playbackProperties.f14046e;
                this.f14013s = playbackProperties.f14048g;
                this.f14016v = playbackProperties.f14049h;
                DrmConfiguration drmConfiguration = playbackProperties.f14044c;
                if (drmConfiguration != null) {
                    this.f14003i = drmConfiguration.f14028b;
                    this.f14004j = drmConfiguration.f14029c;
                    this.f14006l = drmConfiguration.f14030d;
                    this.f14008n = drmConfiguration.f14032f;
                    this.f14007m = drmConfiguration.f14031e;
                    this.f14009o = drmConfiguration.f14033g;
                    this.f14005k = drmConfiguration.f14027a;
                    this.f14010p = drmConfiguration.m30436a();
                }
                AdsConfiguration adsConfiguration = playbackProperties.f14045d;
                if (adsConfiguration != null) {
                    this.f14014t = adsConfiguration.f13991a;
                    this.f14015u = adsConfiguration.f13992b;
                }
            }
        }

        /* renamed from: a */
        public Builder m30456a(float f) {
            this.f13994B = f;
            return this;
        }

        /* renamed from: a */
        public Builder m30453a(@Nullable Object obj) {
            this.f14016v = obj;
            return this;
        }

        /* renamed from: a */
        public MediaItem m30457a() {
            PlaybackProperties playbackProperties;
            Assertions.m25710b(this.f14003i == null || this.f14005k != null);
            Uri uri = this.f13996b;
            if (uri != null) {
                String str = this.f13997c;
                UUID uuid = this.f14005k;
                DrmConfiguration drmConfiguration = uuid != null ? new DrmConfiguration(uuid, this.f14003i, this.f14004j, this.f14006l, this.f14008n, this.f14007m, this.f14009o, this.f14010p) : null;
                Uri uri2 = this.f14014t;
                playbackProperties = new PlaybackProperties(uri, str, drmConfiguration, uri2 != null ? new AdsConfiguration(uri2, this.f14015u) : null, this.f14011q, this.f14012r, this.f14013s, this.f14016v);
            } else {
                playbackProperties = null;
            }
            String str2 = this.f13995a;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            ClippingProperties clippingProperties = new ClippingProperties(this.f13998d, this.f13999e, this.f14000f, this.f14001g, this.f14002h);
            LiveConfiguration liveConfiguration = new LiveConfiguration(this.f14018x, this.f14019y, this.f14020z, this.f13993A, this.f13994B);
            MediaMetadata mediaMetadata = this.f14017w;
            if (mediaMetadata == null) {
                mediaMetadata = MediaMetadata.f14056a;
            }
            return new MediaItem(str3, clippingProperties, playbackProperties, liveConfiguration, mediaMetadata);
        }
    }

    /* loaded from: classes.dex */
    public static final class ClippingProperties implements Bundleable {

        /* renamed from: a */
        public static final Bundleable.Creator<ClippingProperties> f14021a = C0764F.f6546a;

        /* renamed from: b */
        public final long f14022b;

        /* renamed from: c */
        public final long f14023c;

        /* renamed from: d */
        public final boolean f14024d;

        /* renamed from: e */
        public final boolean f14025e;

        /* renamed from: f */
        public final boolean f14026f;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClippingProperties)) {
                return false;
            }
            ClippingProperties clippingProperties = (ClippingProperties) obj;
            return this.f14022b == clippingProperties.f14022b && this.f14023c == clippingProperties.f14023c && this.f14024d == clippingProperties.f14024d && this.f14025e == clippingProperties.f14025e && this.f14026f == clippingProperties.f14026f;
        }

        public int hashCode() {
            long j = this.f14022b;
            long j2 = this.f14023c;
            return (((((((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f14024d ? 1 : 0)) * 31) + (this.f14025e ? 1 : 0)) * 31) + (this.f14026f ? 1 : 0);
        }

        public ClippingProperties(long j, long j2, boolean z, boolean z2, boolean z3) {
            this.f14022b = j;
            this.f14023c = j2;
            this.f14024d = z;
            this.f14025e = z2;
            this.f14026f = z3;
        }
    }

    /* loaded from: classes.dex */
    public static final class DrmConfiguration {

        /* renamed from: a */
        public final UUID f14027a;
        @Nullable

        /* renamed from: b */
        public final Uri f14028b;

        /* renamed from: c */
        public final Map<String, String> f14029c;

        /* renamed from: d */
        public final boolean f14030d;

        /* renamed from: e */
        public final boolean f14031e;

        /* renamed from: f */
        public final boolean f14032f;

        /* renamed from: g */
        public final List<Integer> f14033g;
        @Nullable

        /* renamed from: h */
        public final byte[] f14034h;

        @Nullable
        /* renamed from: a */
        public byte[] m30436a() {
            byte[] bArr = this.f14034h;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DrmConfiguration)) {
                return false;
            }
            DrmConfiguration drmConfiguration = (DrmConfiguration) obj;
            return this.f14027a.equals(drmConfiguration.f14027a) && Util.m25334a(this.f14028b, drmConfiguration.f14028b) && Util.m25334a(this.f14029c, drmConfiguration.f14029c) && this.f14030d == drmConfiguration.f14030d && this.f14032f == drmConfiguration.f14032f && this.f14031e == drmConfiguration.f14031e && this.f14033g.equals(drmConfiguration.f14033g) && Arrays.equals(this.f14034h, drmConfiguration.f14034h);
        }

        public int hashCode() {
            int hashCode = this.f14027a.hashCode() * 31;
            Uri uri = this.f14028b;
            return ((((((((((((hashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f14029c.hashCode()) * 31) + (this.f14030d ? 1 : 0)) * 31) + (this.f14032f ? 1 : 0)) * 31) + (this.f14031e ? 1 : 0)) * 31) + this.f14033g.hashCode()) * 31) + Arrays.hashCode(this.f14034h);
        }

        public DrmConfiguration(UUID uuid, @Nullable Uri uri, Map<String, String> map, boolean z, boolean z2, boolean z3, List<Integer> list, @Nullable byte[] bArr) {
            Assertions.m25714a(!z2 || uri != null);
            this.f14027a = uuid;
            this.f14028b = uri;
            this.f14029c = map;
            this.f14030d = z;
            this.f14032f = z2;
            this.f14031e = z3;
            this.f14033g = list;
            this.f14034h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        }
    }

    /* loaded from: classes.dex */
    public static final class LiveConfiguration implements Bundleable {

        /* renamed from: a */
        public static final LiveConfiguration f14035a = new LiveConfiguration(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f);

        /* renamed from: b */
        public static final Bundleable.Creator<LiveConfiguration> f14036b = C0765G.f6547a;

        /* renamed from: c */
        public final long f14037c;

        /* renamed from: d */
        public final long f14038d;

        /* renamed from: e */
        public final long f14039e;

        /* renamed from: f */
        public final float f14040f;

        /* renamed from: g */
        public final float f14041g;

        public LiveConfiguration(long j, long j2, long j3, float f, float f2) {
            this.f14037c = j;
            this.f14038d = j2;
            this.f14039e = j3;
            this.f14040f = f;
            this.f14041g = f2;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LiveConfiguration)) {
                return false;
            }
            LiveConfiguration liveConfiguration = (LiveConfiguration) obj;
            return this.f14037c == liveConfiguration.f14037c && this.f14038d == liveConfiguration.f14038d && this.f14039e == liveConfiguration.f14039e && this.f14040f == liveConfiguration.f14040f && this.f14041g == liveConfiguration.f14041g;
        }

        public int hashCode() {
            long j = this.f14037c;
            long j2 = this.f14038d;
            long j3 = this.f14039e;
            int i = ((((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            float f = this.f14040f;
            int i2 = 0;
            int floatToIntBits = (i + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
            float f2 = this.f14041g;
            if (f2 != 0.0f) {
                i2 = Float.floatToIntBits(f2);
            }
            return floatToIntBits + i2;
        }
    }

    /* loaded from: classes.dex */
    public static final class PlaybackProperties {

        /* renamed from: a */
        public final Uri f14042a;
        @Nullable

        /* renamed from: b */
        public final String f14043b;
        @Nullable

        /* renamed from: c */
        public final DrmConfiguration f14044c;
        @Nullable

        /* renamed from: d */
        public final AdsConfiguration f14045d;

        /* renamed from: e */
        public final List<StreamKey> f14046e;
        @Nullable

        /* renamed from: f */
        public final String f14047f;

        /* renamed from: g */
        public final List<Subtitle> f14048g;
        @Nullable

        /* renamed from: h */
        public final Object f14049h;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlaybackProperties)) {
                return false;
            }
            PlaybackProperties playbackProperties = (PlaybackProperties) obj;
            return this.f14042a.equals(playbackProperties.f14042a) && Util.m25334a((Object) this.f14043b, (Object) playbackProperties.f14043b) && Util.m25334a(this.f14044c, playbackProperties.f14044c) && Util.m25334a(this.f14045d, playbackProperties.f14045d) && this.f14046e.equals(playbackProperties.f14046e) && Util.m25334a((Object) this.f14047f, (Object) playbackProperties.f14047f) && this.f14048g.equals(playbackProperties.f14048g) && Util.m25334a(this.f14049h, playbackProperties.f14049h);
        }

        public int hashCode() {
            int hashCode = this.f14042a.hashCode() * 31;
            String str = this.f14043b;
            int i = 0;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            DrmConfiguration drmConfiguration = this.f14044c;
            int hashCode3 = (hashCode2 + (drmConfiguration == null ? 0 : drmConfiguration.hashCode())) * 31;
            AdsConfiguration adsConfiguration = this.f14045d;
            int hashCode4 = (((hashCode3 + (adsConfiguration == null ? 0 : adsConfiguration.hashCode())) * 31) + this.f14046e.hashCode()) * 31;
            String str2 = this.f14047f;
            int hashCode5 = (((hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f14048g.hashCode()) * 31;
            Object obj = this.f14049h;
            if (obj != null) {
                i = obj.hashCode();
            }
            return hashCode5 + i;
        }

        public PlaybackProperties(Uri uri, @Nullable String str, @Nullable DrmConfiguration drmConfiguration, @Nullable AdsConfiguration adsConfiguration, List<StreamKey> list, @Nullable String str2, List<Subtitle> list2, @Nullable Object obj) {
            this.f14042a = uri;
            this.f14043b = str;
            this.f14044c = drmConfiguration;
            this.f14045d = adsConfiguration;
            this.f14046e = list;
            this.f14047f = str2;
            this.f14048g = list2;
            this.f14049h = obj;
        }
    }

    /* loaded from: classes.dex */
    public static final class Subtitle {

        /* renamed from: a */
        public final Uri f14050a;

        /* renamed from: b */
        public final String f14051b;
        @Nullable

        /* renamed from: c */
        public final String f14052c;

        /* renamed from: d */
        public final int f14053d;

        /* renamed from: e */
        public final int f14054e;
        @Nullable

        /* renamed from: f */
        public final String f14055f;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Subtitle)) {
                return false;
            }
            Subtitle subtitle = (Subtitle) obj;
            return this.f14050a.equals(subtitle.f14050a) && this.f14051b.equals(subtitle.f14051b) && Util.m25334a((Object) this.f14052c, (Object) subtitle.f14052c) && this.f14053d == subtitle.f14053d && this.f14054e == subtitle.f14054e && Util.m25334a((Object) this.f14055f, (Object) subtitle.f14055f);
        }

        public int hashCode() {
            int hashCode = ((this.f14050a.hashCode() * 31) + this.f14051b.hashCode()) * 31;
            String str = this.f14052c;
            int i = 0;
            int hashCode2 = (((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f14053d) * 31) + this.f14054e) * 31;
            String str2 = this.f14055f;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return hashCode2 + i;
        }
    }

    /* renamed from: a */
    public static MediaItem m30458a(Uri uri) {
        return new Builder().m30444b(uri).m30457a();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaItem)) {
            return false;
        }
        MediaItem mediaItem = (MediaItem) obj;
        return Util.m25334a((Object) this.f13986b, (Object) mediaItem.f13986b) && this.f13990f.equals(mediaItem.f13990f) && Util.m25334a(this.f13987c, mediaItem.f13987c) && Util.m25334a(this.f13988d, mediaItem.f13988d) && Util.m25334a(this.f13989e, mediaItem.f13989e);
    }

    public int hashCode() {
        int hashCode = this.f13986b.hashCode() * 31;
        PlaybackProperties playbackProperties = this.f13987c;
        return ((((((hashCode + (playbackProperties != null ? playbackProperties.hashCode() : 0)) * 31) + this.f13988d.hashCode()) * 31) + this.f13990f.hashCode()) * 31) + this.f13989e.hashCode();
    }

    public MediaItem(String str, ClippingProperties clippingProperties, @Nullable PlaybackProperties playbackProperties, LiveConfiguration liveConfiguration, MediaMetadata mediaMetadata) {
        this.f13986b = str;
        this.f13987c = playbackProperties;
        this.f13988d = liveConfiguration;
        this.f13989e = mediaMetadata;
        this.f13990f = clippingProperties;
    }

    /* renamed from: a */
    public Builder m30459a() {
        return new Builder();
    }
}
