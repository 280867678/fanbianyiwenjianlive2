package com.google.android.datatransport.cct.p336a;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.p336a.zzn;
import com.shuyu.gsyvideoplayer.utils.NetInfoModule;

/* renamed from: com.google.android.datatransport.cct.a.zzt */
/* loaded from: classes.dex */
public abstract class zzt {

    /* renamed from: com.google.android.datatransport.cct.a.zzt$zza */
    /* loaded from: classes.dex */
    public static abstract class zza {
        @NonNull
        /* renamed from: a */
        public abstract zza mo31106a(@Nullable zzb zzbVar);

        @NonNull
        /* renamed from: a */
        public abstract zza mo31105a(@Nullable zzc zzcVar);

        @NonNull
        /* renamed from: a */
        public abstract zzt mo31107a();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* renamed from: com.google.android.datatransport.cct.a.zzt$zzb */
    /* loaded from: classes.dex */
    public static final class zzb extends Enum<zzb> {

        /* renamed from: a */
        public static final zzb f13377a = new zzb("UNKNOWN_MOBILE_SUBTYPE", 0, 0);

        /* renamed from: b */
        public static final zzb f13378b = new zzb("GPRS", 1, 1);

        /* renamed from: c */
        public static final zzb f13379c = new zzb("EDGE", 2, 2);

        /* renamed from: d */
        public static final zzb f13380d = new zzb("UMTS", 3, 3);

        /* renamed from: e */
        public static final zzb f13381e = new zzb("CDMA", 4, 4);

        /* renamed from: f */
        public static final zzb f13382f = new zzb("EVDO_0", 5, 5);

        /* renamed from: g */
        public static final zzb f13383g = new zzb("EVDO_A", 6, 6);

        /* renamed from: h */
        public static final zzb f13384h = new zzb("RTT", 7, 7);

        /* renamed from: i */
        public static final zzb f13385i = new zzb("HSDPA", 8, 8);

        /* renamed from: j */
        public static final zzb f13386j = new zzb("HSUPA", 9, 9);

        /* renamed from: k */
        public static final zzb f13387k = new zzb("HSPA", 10, 10);

        /* renamed from: l */
        public static final zzb f13388l = new zzb("IDEN", 11, 11);

        /* renamed from: m */
        public static final zzb f13389m = new zzb("EVDO_B", 12, 12);

        /* renamed from: n */
        public static final zzb f13390n = new zzb("LTE", 13, 13);

        /* renamed from: o */
        public static final zzb f13391o = new zzb("EHRPD", 14, 14);

        /* renamed from: p */
        public static final zzb f13392p = new zzb("HSPAP", 15, 15);

        /* renamed from: q */
        public static final zzb f13393q = new zzb("GSM", 16, 16);

        /* renamed from: r */
        public static final zzb f13394r = new zzb("TD_SCDMA", 17, 17);

        /* renamed from: s */
        public static final zzb f13395s = new zzb("IWLAN", 18, 18);

        /* renamed from: t */
        public static final zzb f13396t = new zzb("LTE_CA", 19, 19);

        /* renamed from: u */
        public static final zzb f13397u = new zzb("COMBINED", 20, 100);

        /* renamed from: v */
        public static final SparseArray<zzb> f13398v = new SparseArray<>();

        /* renamed from: w */
        public final int f13399w;

        static {
            zzb[] zzbVarArr = {f13377a, f13378b, f13379c, f13380d, f13381e, f13382f, f13383g, f13384h, f13385i, f13386j, f13387k, f13388l, f13389m, f13390n, f13391o, f13392p, f13393q, f13394r, f13395s, f13396t, f13397u};
            f13398v.put(0, f13377a);
            f13398v.put(1, f13378b);
            f13398v.put(2, f13379c);
            f13398v.put(3, f13380d);
            f13398v.put(4, f13381e);
            f13398v.put(5, f13382f);
            f13398v.put(6, f13383g);
            f13398v.put(7, f13384h);
            f13398v.put(8, f13385i);
            f13398v.put(9, f13386j);
            f13398v.put(10, f13387k);
            f13398v.put(11, f13388l);
            f13398v.put(12, f13389m);
            f13398v.put(13, f13390n);
            f13398v.put(14, f13391o);
            f13398v.put(15, f13392p);
            f13398v.put(16, f13393q);
            f13398v.put(17, f13394r);
            f13398v.put(18, f13395s);
            f13398v.put(19, f13396t);
        }

        public zzb(String str, int i, int i2) {
            this.f13399w = i2;
        }

        @Nullable
        /* renamed from: a */
        public static zzb m31104a(int i) {
            return f13398v.get(i);
        }

        /* renamed from: b */
        public int m31103b() {
            return this.f13399w;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* renamed from: com.google.android.datatransport.cct.a.zzt$zzc */
    /* loaded from: classes.dex */
    public static final class zzc extends Enum<zzc> {

        /* renamed from: a */
        public static final zzc f13400a = new zzc("MOBILE", 0, 0);

        /* renamed from: b */
        public static final zzc f13401b = new zzc("WIFI", 1, 1);

        /* renamed from: c */
        public static final zzc f13402c = new zzc("MOBILE_MMS", 2, 2);

        /* renamed from: d */
        public static final zzc f13403d = new zzc("MOBILE_SUPL", 3, 3);

        /* renamed from: e */
        public static final zzc f13404e = new zzc("MOBILE_DUN", 4, 4);

        /* renamed from: f */
        public static final zzc f13405f = new zzc("MOBILE_HIPRI", 5, 5);

        /* renamed from: g */
        public static final zzc f13406g = new zzc("WIMAX", 6, 6);

        /* renamed from: h */
        public static final zzc f13407h = new zzc("BLUETOOTH", 7, 7);

        /* renamed from: i */
        public static final zzc f13408i = new zzc("DUMMY", 8, 8);

        /* renamed from: j */
        public static final zzc f13409j = new zzc("ETHERNET", 9, 9);

        /* renamed from: k */
        public static final zzc f13410k = new zzc("MOBILE_FOTA", 10, 10);

        /* renamed from: l */
        public static final zzc f13411l = new zzc("MOBILE_IMS", 11, 11);

        /* renamed from: m */
        public static final zzc f13412m = new zzc("MOBILE_CBS", 12, 12);

        /* renamed from: n */
        public static final zzc f13413n = new zzc("WIFI_P2P", 13, 13);

        /* renamed from: o */
        public static final zzc f13414o = new zzc("MOBILE_IA", 14, 14);

        /* renamed from: p */
        public static final zzc f13415p = new zzc("MOBILE_EMERGENCY", 15, 15);

        /* renamed from: q */
        public static final zzc f13416q = new zzc("PROXY", 16, 16);

        /* renamed from: r */
        public static final zzc f13417r = new zzc("VPN", 17, 17);

        /* renamed from: s */
        public static final zzc f13418s = new zzc(NetInfoModule.CONNECTION_TYPE_NONE, 18, -1);

        /* renamed from: t */
        public static final SparseArray<zzc> f13419t = new SparseArray<>();

        /* renamed from: u */
        public final int f13420u;

        static {
            zzc[] zzcVarArr = {f13400a, f13401b, f13402c, f13403d, f13404e, f13405f, f13406g, f13407h, f13408i, f13409j, f13410k, f13411l, f13412m, f13413n, f13414o, f13415p, f13416q, f13417r, f13418s};
            f13419t.put(0, f13400a);
            f13419t.put(1, f13401b);
            f13419t.put(2, f13402c);
            f13419t.put(3, f13403d);
            f13419t.put(4, f13404e);
            f13419t.put(5, f13405f);
            f13419t.put(6, f13406g);
            f13419t.put(7, f13407h);
            f13419t.put(8, f13408i);
            f13419t.put(9, f13409j);
            f13419t.put(10, f13410k);
            f13419t.put(11, f13411l);
            f13419t.put(12, f13412m);
            f13419t.put(13, f13413n);
            f13419t.put(14, f13414o);
            f13419t.put(15, f13415p);
            f13419t.put(16, f13416q);
            f13419t.put(17, f13417r);
            f13419t.put(-1, f13418s);
        }

        public zzc(String str, int i, int i2) {
            this.f13420u = i2;
        }

        @Nullable
        /* renamed from: a */
        public static zzc m31102a(int i) {
            return f13419t.get(i);
        }

        /* renamed from: b */
        public int m31101b() {
            return this.f13420u;
        }
    }

    @NonNull
    /* renamed from: a */
    public static zza m31110a() {
        return new zzn.zza();
    }

    @Nullable
    /* renamed from: b */
    public abstract zzb mo31109b();

    @Nullable
    /* renamed from: c */
    public abstract zzc mo31108c();
}
