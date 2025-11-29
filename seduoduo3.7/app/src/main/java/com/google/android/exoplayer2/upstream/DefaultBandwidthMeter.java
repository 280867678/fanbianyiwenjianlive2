package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.os.Handler;
import android.support.p004v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.NetworkTypeObserver;
import com.google.android.exoplayer2.util.SlidingPercentile;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class DefaultBandwidthMeter implements BandwidthMeter, TransferListener {

    /* renamed from: a */
    public static final ImmutableListMultimap<String, Integer> f19135a = m25979d();

    /* renamed from: b */
    public static final ImmutableList<Long> f19136b = ImmutableList.m18423a(6200000L, 3900000L, 2300000L, 1300000L, 620000L);

    /* renamed from: c */
    public static final ImmutableList<Long> f19137c = ImmutableList.m18423a(248000L, 160000L, 142000L, 127000L, 113000L);

    /* renamed from: d */
    public static final ImmutableList<Long> f19138d = ImmutableList.m18423a(2200000L, 1300000L, 950000L, 760000L, 520000L);

    /* renamed from: e */
    public static final ImmutableList<Long> f19139e = ImmutableList.m18423a(4400000L, 2300000L, 1500000L, 1100000L, 640000L);

    /* renamed from: f */
    public static final ImmutableList<Long> f19140f = ImmutableList.m18423a(10000000L, 7200000L, 5000000L, 2700000L, 1600000L);

    /* renamed from: g */
    public static final ImmutableList<Long> f19141g = ImmutableList.m18423a(2600000L, 2200000L, 2000000L, 1500000L, 470000L);
    @Nullable

    /* renamed from: h */
    public static DefaultBandwidthMeter f19142h;

    /* renamed from: i */
    public final ImmutableMap<Integer, Long> f19143i;

    /* renamed from: j */
    public final BandwidthMeter.EventListener.EventDispatcher f19144j;

    /* renamed from: k */
    public final SlidingPercentile f19145k;

    /* renamed from: l */
    public final Clock f19146l;

    /* renamed from: m */
    public final boolean f19147m;

    /* renamed from: n */
    public int f19148n;

    /* renamed from: o */
    public long f19149o;

    /* renamed from: p */
    public long f19150p;

    /* renamed from: q */
    public int f19151q;

    /* renamed from: r */
    public long f19152r;

    /* renamed from: s */
    public long f19153s;

    /* renamed from: t */
    public long f19154t;

    /* renamed from: u */
    public long f19155u;

    /* renamed from: v */
    public boolean f19156v;

    /* renamed from: w */
    public int f19157w;

    /* loaded from: classes.dex */
    public static final class Builder {
        @Nullable

        /* renamed from: a */
        public final Context f19158a;

        /* renamed from: b */
        public Map<Integer, Long> f19159b;

        /* renamed from: c */
        public int f19160c;

        /* renamed from: d */
        public Clock f19161d;

        /* renamed from: e */
        public boolean f19162e;

        public Builder(Context context) {
            this.f19158a = context == null ? null : context.getApplicationContext();
            this.f19159b = m25976b(Util.m25356a(context));
            this.f19160c = GSYVideoView.CHANGE_DELAY_TIME;
            this.f19161d = Clock.f19436a;
            this.f19162e = true;
        }

        /* renamed from: b */
        public static Map<Integer, Long> m25976b(String str) {
            ImmutableList<Integer> a = m25977a(str);
            HashMap hashMap = new HashMap(8);
            hashMap.put(0, 1000000L);
            hashMap.put(2, DefaultBandwidthMeter.f19136b.get(a.get(0).intValue()));
            hashMap.put(3, DefaultBandwidthMeter.f19137c.get(a.get(1).intValue()));
            hashMap.put(4, DefaultBandwidthMeter.f19138d.get(a.get(2).intValue()));
            hashMap.put(5, DefaultBandwidthMeter.f19139e.get(a.get(3).intValue()));
            hashMap.put(10, DefaultBandwidthMeter.f19140f.get(a.get(4).intValue()));
            hashMap.put(9, DefaultBandwidthMeter.f19141g.get(a.get(5).intValue()));
            hashMap.put(7, DefaultBandwidthMeter.f19136b.get(a.get(0).intValue()));
            return hashMap;
        }

        /* renamed from: a */
        public DefaultBandwidthMeter m25978a() {
            return new DefaultBandwidthMeter(this.f19158a, this.f19159b, this.f19160c, this.f19161d, this.f19162e);
        }

        /* renamed from: a */
        public static ImmutableList<Integer> m25977a(String str) {
            ImmutableList<Integer> immutableList = DefaultBandwidthMeter.f19135a.get((ImmutableListMultimap<String, Integer>) str);
            return immutableList.isEmpty() ? ImmutableList.m18422a(2, 2, 2, 2, 2, 2) : immutableList;
        }
    }

    /* renamed from: a */
    public static synchronized DefaultBandwidthMeter m25986a(Context context) {
        DefaultBandwidthMeter defaultBandwidthMeter;
        synchronized (DefaultBandwidthMeter.class) {
            if (f19142h == null) {
                f19142h = new Builder(context).m25978a();
            }
            defaultBandwidthMeter = f19142h;
        }
        return defaultBandwidthMeter;
    }

    /* renamed from: d */
    public static ImmutableListMultimap<String, Integer> m25979d() {
        return ImmutableListMultimap.m18405l().mo18387a((ImmutableListMultimap.Builder) "AD", (Object[]) new Integer[]{1, 2, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "AE", (Object[]) new Integer[]{1, 4, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "AF", (Object[]) new Integer[]{4, 4, 3, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "AG", (Object[]) new Integer[]{4, 2, 1, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "AI", (Object[]) new Integer[]{1, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "AL", (Object[]) new Integer[]{1, 1, 1, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "AM", (Object[]) new Integer[]{2, 2, 1, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "AO", (Object[]) new Integer[]{3, 4, 3, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "AR", (Object[]) new Integer[]{2, 4, 2, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "AS", (Object[]) new Integer[]{2, 2, 3, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "AT", (Object[]) new Integer[]{0, 1, 0, 0, 0, 2}).mo18387a((ImmutableListMultimap.Builder) "AU", (Object[]) new Integer[]{0, 2, 0, 1, 1, 2}).mo18387a((ImmutableListMultimap.Builder) "AW", (Object[]) new Integer[]{1, 2, 0, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "AX", (Object[]) new Integer[]{0, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "AZ", (Object[]) new Integer[]{3, 3, 3, 4, 4, 2}).mo18387a((ImmutableListMultimap.Builder) "BA", (Object[]) new Integer[]{1, 1, 0, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BB", (Object[]) new Integer[]{0, 2, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BD", (Object[]) new Integer[]{2, 0, 3, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BE", (Object[]) new Integer[]{0, 0, 2, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BF", (Object[]) new Integer[]{4, 4, 4, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BG", (Object[]) new Integer[]{0, 1, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BH", (Object[]) new Integer[]{1, 0, 2, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BI", (Object[]) new Integer[]{4, 4, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BJ", (Object[]) new Integer[]{4, 4, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BL", (Object[]) new Integer[]{1, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BM", (Object[]) new Integer[]{0, 2, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BN", (Object[]) new Integer[]{3, 2, 1, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BO", (Object[]) new Integer[]{1, 2, 4, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BQ", (Object[]) new Integer[]{1, 2, 1, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BR", (Object[]) new Integer[]{2, 4, 3, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BS", (Object[]) new Integer[]{2, 2, 1, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BT", (Object[]) new Integer[]{3, 0, 3, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BW", (Object[]) new Integer[]{3, 4, 1, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BY", (Object[]) new Integer[]{1, 1, 1, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "BZ", (Object[]) new Integer[]{2, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "CA", (Object[]) new Integer[]{0, 3, 1, 2, 4, 2}).mo18387a((ImmutableListMultimap.Builder) "CD", (Object[]) new Integer[]{4, 2, 2, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "CF", (Object[]) new Integer[]{4, 2, 3, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "CG", (Object[]) new Integer[]{3, 4, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "CH", (Object[]) new Integer[]{0, 0, 0, 0, 1, 2}).mo18387a((ImmutableListMultimap.Builder) "CI", (Object[]) new Integer[]{3, 3, 3, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "CK", (Object[]) new Integer[]{2, 2, 3, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "CL", (Object[]) new Integer[]{1, 1, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "CM", (Object[]) new Integer[]{3, 4, 3, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "CN", (Object[]) new Integer[]{2, 2, 2, 1, 3, 2}).mo18387a((ImmutableListMultimap.Builder) "CO", (Object[]) new Integer[]{2, 3, 4, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "CR", (Object[]) new Integer[]{2, 3, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "CU", (Object[]) new Integer[]{4, 4, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "CV", (Object[]) new Integer[]{2, 3, 1, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "CW", (Object[]) new Integer[]{1, 2, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "CY", (Object[]) new Integer[]{1, 1, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "CZ", (Object[]) new Integer[]{0, 1, 0, 0, 1, 2}).mo18387a((ImmutableListMultimap.Builder) "DE", (Object[]) new Integer[]{0, 0, 1, 1, 0, 2}).mo18387a((ImmutableListMultimap.Builder) "DJ", (Object[]) new Integer[]{4, 0, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "DK", (Object[]) new Integer[]{0, 0, 1, 0, 0, 2}).mo18387a((ImmutableListMultimap.Builder) "DM", (Object[]) new Integer[]{1, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "DO", (Object[]) new Integer[]{3, 4, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "DZ", (Object[]) new Integer[]{3, 3, 4, 4, 2, 4}).mo18387a((ImmutableListMultimap.Builder) "EC", (Object[]) new Integer[]{2, 4, 3, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "EE", (Object[]) new Integer[]{0, 1, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "EG", (Object[]) new Integer[]{3, 4, 3, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "EH", (Object[]) new Integer[]{2, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "ER", (Object[]) new Integer[]{4, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "ES", (Object[]) new Integer[]{0, 1, 1, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "ET", (Object[]) new Integer[]{4, 4, 4, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "FI", (Object[]) new Integer[]{0, 0, 0, 0, 0, 2}).mo18387a((ImmutableListMultimap.Builder) "FJ", (Object[]) new Integer[]{3, 0, 2, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "FK", (Object[]) new Integer[]{4, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "FM", (Object[]) new Integer[]{3, 2, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "FO", (Object[]) new Integer[]{1, 2, 0, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "FR", (Object[]) new Integer[]{1, 1, 2, 0, 1, 2}).mo18387a((ImmutableListMultimap.Builder) "GA", (Object[]) new Integer[]{3, 4, 1, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "GB", (Object[]) new Integer[]{0, 0, 1, 1, 1, 2}).mo18387a((ImmutableListMultimap.Builder) "GD", (Object[]) new Integer[]{1, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "GE", (Object[]) new Integer[]{1, 1, 1, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "GF", (Object[]) new Integer[]{2, 2, 2, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "GG", (Object[]) new Integer[]{1, 2, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "GH", (Object[]) new Integer[]{3, 1, 3, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "GI", (Object[]) new Integer[]{0, 2, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "GL", (Object[]) new Integer[]{1, 2, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "GM", (Object[]) new Integer[]{4, 3, 2, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "GN", (Object[]) new Integer[]{4, 3, 4, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "GP", (Object[]) new Integer[]{2, 1, 2, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "GQ", (Object[]) new Integer[]{4, 2, 2, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "GR", (Object[]) new Integer[]{1, 2, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "GT", (Object[]) new Integer[]{3, 2, 3, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "GU", (Object[]) new Integer[]{1, 2, 3, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "GW", (Object[]) new Integer[]{4, 4, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "GY", (Object[]) new Integer[]{3, 3, 3, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "HK", (Object[]) new Integer[]{0, 1, 2, 3, 2, 0}).mo18387a((ImmutableListMultimap.Builder) "HN", (Object[]) new Integer[]{3, 1, 3, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "HR", (Object[]) new Integer[]{1, 1, 0, 0, 3, 2}).mo18387a((ImmutableListMultimap.Builder) "HT", (Object[]) new Integer[]{4, 4, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "HU", (Object[]) new Integer[]{0, 0, 0, 0, 0, 2}).mo18387a((ImmutableListMultimap.Builder) "ID", (Object[]) new Integer[]{3, 2, 3, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "IE", (Object[]) new Integer[]{0, 0, 1, 1, 3, 2}).mo18387a((ImmutableListMultimap.Builder) "IL", (Object[]) new Integer[]{1, 0, 2, 3, 4, 2}).mo18387a((ImmutableListMultimap.Builder) "IM", (Object[]) new Integer[]{0, 2, 0, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "IN", (Object[]) new Integer[]{2, 1, 3, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "IO", (Object[]) new Integer[]{4, 2, 2, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "IQ", (Object[]) new Integer[]{3, 3, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "IR", (Object[]) new Integer[]{3, 2, 3, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "IS", (Object[]) new Integer[]{0, 2, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "IT", (Object[]) new Integer[]{0, 4, 0, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "JE", (Object[]) new Integer[]{2, 2, 1, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "JM", (Object[]) new Integer[]{3, 3, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "JO", (Object[]) new Integer[]{2, 2, 1, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "JP", (Object[]) new Integer[]{0, 0, 0, 0, 2, 1}).mo18387a((ImmutableListMultimap.Builder) "KE", (Object[]) new Integer[]{3, 4, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "KG", (Object[]) new Integer[]{2, 0, 1, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "KH", (Object[]) new Integer[]{1, 0, 4, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "KI", (Object[]) new Integer[]{4, 2, 4, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "KM", (Object[]) new Integer[]{4, 3, 2, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "KN", (Object[]) new Integer[]{1, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "KP", (Object[]) new Integer[]{4, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "KR", (Object[]) new Integer[]{0, 0, 1, 3, 1, 2}).mo18387a((ImmutableListMultimap.Builder) "KW", (Object[]) new Integer[]{1, 3, 1, 1, 1, 2}).mo18387a((ImmutableListMultimap.Builder) "KY", (Object[]) new Integer[]{1, 2, 0, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "KZ", (Object[]) new Integer[]{2, 2, 2, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "LA", (Object[]) new Integer[]{1, 2, 1, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "LB", (Object[]) new Integer[]{3, 2, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "LC", (Object[]) new Integer[]{1, 2, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "LI", (Object[]) new Integer[]{0, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "LK", (Object[]) new Integer[]{2, 0, 2, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "LR", (Object[]) new Integer[]{3, 4, 4, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "LS", (Object[]) new Integer[]{3, 3, 2, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "LT", (Object[]) new Integer[]{0, 0, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "LU", (Object[]) new Integer[]{1, 0, 1, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "LV", (Object[]) new Integer[]{0, 0, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "LY", (Object[]) new Integer[]{4, 2, 4, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MA", (Object[]) new Integer[]{3, 2, 2, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MC", (Object[]) new Integer[]{0, 2, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MD", (Object[]) new Integer[]{1, 2, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "ME", (Object[]) new Integer[]{1, 2, 0, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MF", (Object[]) new Integer[]{2, 2, 1, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MG", (Object[]) new Integer[]{3, 4, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MH", (Object[]) new Integer[]{4, 2, 2, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MK", (Object[]) new Integer[]{1, 1, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "ML", (Object[]) new Integer[]{4, 4, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MM", (Object[]) new Integer[]{2, 3, 3, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MN", (Object[]) new Integer[]{2, 4, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MO", (Object[]) new Integer[]{0, 2, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MP", (Object[]) new Integer[]{0, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MQ", (Object[]) new Integer[]{2, 2, 2, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MR", (Object[]) new Integer[]{3, 0, 4, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MS", (Object[]) new Integer[]{1, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MT", (Object[]) new Integer[]{0, 2, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MU", (Object[]) new Integer[]{2, 1, 1, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MV", (Object[]) new Integer[]{4, 3, 2, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MW", (Object[]) new Integer[]{4, 2, 1, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MX", (Object[]) new Integer[]{2, 4, 4, 4, 4, 2}).mo18387a((ImmutableListMultimap.Builder) "MY", (Object[]) new Integer[]{1, 0, 3, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "MZ", (Object[]) new Integer[]{3, 3, 2, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "NA", (Object[]) new Integer[]{4, 3, 3, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "NC", (Object[]) new Integer[]{3, 0, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "NE", (Object[]) new Integer[]{4, 4, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "NF", (Object[]) new Integer[]{2, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "NG", (Object[]) new Integer[]{3, 3, 2, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "NI", (Object[]) new Integer[]{2, 1, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "NL", (Object[]) new Integer[]{0, 2, 3, 2, 0, 2}).mo18387a((ImmutableListMultimap.Builder) "NO", (Object[]) new Integer[]{0, 1, 2, 0, 0, 2}).mo18387a((ImmutableListMultimap.Builder) "NP", (Object[]) new Integer[]{2, 0, 4, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "NR", (Object[]) new Integer[]{3, 2, 3, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "NU", (Object[]) new Integer[]{4, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "NZ", (Object[]) new Integer[]{0, 2, 1, 2, 4, 2}).mo18387a((ImmutableListMultimap.Builder) "OM", (Object[]) new Integer[]{2, 2, 1, 3, 3, 2}).mo18387a((ImmutableListMultimap.Builder) "PA", (Object[]) new Integer[]{1, 3, 3, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "PE", (Object[]) new Integer[]{2, 3, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "PF", (Object[]) new Integer[]{2, 2, 2, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "PG", (Object[]) new Integer[]{4, 4, 3, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "PH", (Object[]) new Integer[]{2, 1, 3, 3, 3, 2}).mo18387a((ImmutableListMultimap.Builder) "PK", (Object[]) new Integer[]{3, 2, 3, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "PL", (Object[]) new Integer[]{1, 0, 1, 2, 3, 2}).mo18387a((ImmutableListMultimap.Builder) "PM", (Object[]) new Integer[]{0, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "PR", (Object[]) new Integer[]{2, 1, 2, 2, 4, 3}).mo18387a((ImmutableListMultimap.Builder) "PS", (Object[]) new Integer[]{3, 3, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "PT", (Object[]) new Integer[]{0, 1, 1, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "PW", (Object[]) new Integer[]{1, 2, 4, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "PY", (Object[]) new Integer[]{2, 0, 3, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "QA", (Object[]) new Integer[]{2, 3, 1, 2, 3, 2}).mo18387a((ImmutableListMultimap.Builder) "RE", (Object[]) new Integer[]{1, 0, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "RO", (Object[]) new Integer[]{0, 1, 0, 1, 0, 2}).mo18387a((ImmutableListMultimap.Builder) "RS", (Object[]) new Integer[]{1, 2, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "RU", (Object[]) new Integer[]{0, 1, 0, 1, 4, 2}).mo18387a((ImmutableListMultimap.Builder) "RW", (Object[]) new Integer[]{3, 3, 3, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "SA", (Object[]) new Integer[]{2, 2, 2, 1, 1, 2}).mo18387a((ImmutableListMultimap.Builder) "SB", (Object[]) new Integer[]{4, 2, 3, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "SC", (Object[]) new Integer[]{4, 2, 1, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "SD", (Object[]) new Integer[]{4, 4, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "SE", (Object[]) new Integer[]{0, 0, 0, 0, 0, 2}).mo18387a((ImmutableListMultimap.Builder) "SG", (Object[]) new Integer[]{1, 0, 1, 2, 3, 2}).mo18387a((ImmutableListMultimap.Builder) "SH", (Object[]) new Integer[]{4, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "SI", (Object[]) new Integer[]{0, 0, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "SJ", (Object[]) new Integer[]{2, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "SK", (Object[]) new Integer[]{0, 1, 0, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "SL", (Object[]) new Integer[]{4, 3, 4, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "SM", (Object[]) new Integer[]{0, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "SN", (Object[]) new Integer[]{4, 4, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "SO", (Object[]) new Integer[]{3, 3, 3, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "SR", (Object[]) new Integer[]{3, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "SS", (Object[]) new Integer[]{4, 4, 3, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "ST", (Object[]) new Integer[]{2, 2, 1, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "SV", (Object[]) new Integer[]{2, 1, 4, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "SX", (Object[]) new Integer[]{2, 2, 1, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "SY", (Object[]) new Integer[]{4, 3, 3, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "SZ", (Object[]) new Integer[]{3, 3, 2, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "TC", (Object[]) new Integer[]{2, 2, 2, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "TD", (Object[]) new Integer[]{4, 3, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "TG", (Object[]) new Integer[]{3, 2, 2, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "TH", (Object[]) new Integer[]{0, 3, 2, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "TJ", (Object[]) new Integer[]{4, 4, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "TL", (Object[]) new Integer[]{4, 0, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "TM", (Object[]) new Integer[]{4, 2, 4, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "TN", (Object[]) new Integer[]{2, 1, 1, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "TO", (Object[]) new Integer[]{3, 3, 4, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "TR", (Object[]) new Integer[]{1, 2, 1, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "TT", (Object[]) new Integer[]{1, 4, 0, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "TV", (Object[]) new Integer[]{3, 2, 2, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "TW", (Object[]) new Integer[]{0, 0, 0, 0, 1, 0}).mo18387a((ImmutableListMultimap.Builder) "TZ", (Object[]) new Integer[]{3, 3, 3, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "UA", (Object[]) new Integer[]{0, 3, 1, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "UG", (Object[]) new Integer[]{3, 2, 3, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "US", (Object[]) new Integer[]{1, 1, 2, 2, 4, 2}).mo18387a((ImmutableListMultimap.Builder) "UY", (Object[]) new Integer[]{2, 2, 1, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "UZ", (Object[]) new Integer[]{2, 1, 3, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "VC", (Object[]) new Integer[]{1, 2, 2, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "VE", (Object[]) new Integer[]{4, 4, 4, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "VG", (Object[]) new Integer[]{2, 2, 1, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "VI", (Object[]) new Integer[]{1, 2, 1, 2, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "VN", (Object[]) new Integer[]{0, 1, 3, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "VU", (Object[]) new Integer[]{4, 0, 3, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "WF", (Object[]) new Integer[]{4, 2, 2, 4, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "WS", (Object[]) new Integer[]{3, 1, 3, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "XK", (Object[]) new Integer[]{0, 1, 1, 0, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "YE", (Object[]) new Integer[]{4, 4, 4, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "YT", (Object[]) new Integer[]{4, 2, 2, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "ZA", (Object[]) new Integer[]{3, 3, 2, 1, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "ZM", (Object[]) new Integer[]{3, 2, 3, 3, 2, 2}).mo18387a((ImmutableListMultimap.Builder) "ZW", (Object[]) new Integer[]{3, 2, 4, 3, 2, 2}).mo18389a();
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    /* renamed from: a */
    public /* synthetic */ long mo25989a() {
        return p013c.p017b.p018a.p019a.p054o.BandwidthMeter.m35930a(this);
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    /* renamed from: b */
    public TransferListener mo25982b() {
        return this;
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    /* renamed from: b */
    public synchronized void mo25903b(DataSource dataSource, DataSpec dataSpec, boolean z) {
        if (m25983a(dataSpec, z)) {
            if (this.f19148n == 0) {
                this.f19149o = this.f19146l.mo25418a();
            }
            this.f19148n++;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    /* renamed from: c */
    public synchronized long mo25980c() {
        return this.f19154t;
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    /* renamed from: c */
    public void mo25902c(DataSource dataSource, DataSpec dataSpec, boolean z) {
    }

    @Deprecated
    public DefaultBandwidthMeter() {
        this(null, ImmutableMap.m18396j(), GSYVideoView.CHANGE_DELAY_TIME, Clock.f19436a, false);
    }

    public DefaultBandwidthMeter(@Nullable Context context, Map<Integer, Long> map, int i, Clock clock, boolean z) {
        this.f19143i = ImmutableMap.m18400a(map);
        this.f19144j = new BandwidthMeter.EventListener.EventDispatcher();
        this.f19145k = new SlidingPercentile(i);
        this.f19146l = clock;
        this.f19147m = z;
        if (context != null) {
            NetworkTypeObserver b = NetworkTypeObserver.m25544b(context);
            this.f19151q = b.m25551a();
            this.f19154t = m25988a(this.f19151q);
            b.m25543b(new NetworkTypeObserver.Listener() { // from class: c.b.a.a.o.d
                @Override // com.google.android.exoplayer2.util.NetworkTypeObserver.Listener
                /* renamed from: a */
                public final void mo25541a(int i2) {
                    DefaultBandwidthMeter.this.m25981b(i2);
                }
            });
            return;
        }
        this.f19151q = 0;
        this.f19154t = m25988a(0);
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    /* renamed from: a */
    public void mo25985a(Handler handler, BandwidthMeter.EventListener eventListener) {
        Assertions.m25717a(handler);
        Assertions.m25717a(eventListener);
        this.f19144j.m26025a(handler, eventListener);
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    /* renamed from: a */
    public void mo25984a(BandwidthMeter.EventListener eventListener) {
        this.f19144j.m26023a(eventListener);
    }

    /* renamed from: b */
    public final synchronized void m25981b(int i) {
        if (this.f19151q == 0 || this.f19147m) {
            if (this.f19156v) {
                i = this.f19157w;
            }
            if (this.f19151q != i) {
                this.f19151q = i;
                if (!(i == 1 || i == 0 || i == 8)) {
                    this.f19154t = m25988a(i);
                    long a = this.f19146l.mo25418a();
                    m25987a(this.f19148n > 0 ? (int) (a - this.f19149o) : 0, this.f19150p, this.f19154t);
                    this.f19149o = a;
                    this.f19150p = 0L;
                    this.f19153s = 0L;
                    this.f19152r = 0L;
                    this.f19145k.m25447c();
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    /* renamed from: a */
    public synchronized void mo25904a(DataSource dataSource, DataSpec dataSpec, boolean z, int i) {
        if (m25983a(dataSpec, z)) {
            this.f19150p += i;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    /* renamed from: a */
    public synchronized void mo25905a(DataSource dataSource, DataSpec dataSpec, boolean z) {
        if (m25983a(dataSpec, z)) {
            Assertions.m25710b(this.f19148n > 0);
            long a = this.f19146l.mo25418a();
            int i = (int) (a - this.f19149o);
            this.f19152r += i;
            this.f19153s += this.f19150p;
            if (i > 0) {
                this.f19145k.m25451a((int) Math.sqrt(this.f19150p), (((float) this.f19150p) * 8000.0f) / i);
                if (this.f19152r >= 2000 || this.f19153s >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                    this.f19154t = this.f19145k.m25452a(0.5f);
                }
                m25987a(i, this.f19150p, this.f19154t);
                this.f19149o = a;
                this.f19150p = 0L;
            }
            this.f19148n--;
        }
    }

    /* renamed from: a */
    public final void m25987a(int i, long j, long j2) {
        if (i != 0 || j != 0 || j2 != this.f19155u) {
            this.f19155u = j2;
            this.f19144j.m26026a(i, j, j2);
        }
    }

    /* renamed from: a */
    public final long m25988a(int i) {
        Long l = this.f19143i.get(Integer.valueOf(i));
        if (l == null) {
            l = this.f19143i.get(0);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    /* renamed from: a */
    public static boolean m25983a(DataSpec dataSpec, boolean z) {
        return z && !dataSpec.m26009b(8);
    }
}
