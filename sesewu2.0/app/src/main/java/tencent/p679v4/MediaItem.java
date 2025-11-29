package tencent.p679v4;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import tencent.p681v6.C5817h0;
import tencent.p773y5.StreamKey;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.v4.d1 */
/* loaded from: classes.dex */
public final class MediaItem {

    /* renamed from: a */
    public final String f21718a;

    /* renamed from: b */
    public final C5725g f21719b;

    /* renamed from: c */
    public final C5724f f21720c;

    /* renamed from: d */
    public final MediaMetadata f21721d;

    /* renamed from: e */
    public final C5722d f21722e;

    /* compiled from: MediaItem.java */
    /* renamed from: tencent.v4.d1$b */
    /* loaded from: classes.dex */
    public static final class C5720b {

        /* renamed from: a */
        public final Uri f21723a;

        /* renamed from: b */
        public final Object f21724b;

        public C5720b(Uri uri, Object obj, C5719a aVar) {
            this.f21723a = uri;
            this.f21724b = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C5720b)) {
                return false;
            }
            C5720b bVar = (C5720b) obj;
            return this.f21723a.equals(bVar.f21723a) && C6958m0.m628a(this.f21724b, bVar.f21724b);
        }

        public int hashCode() {
            int hashCode = this.f21723a.hashCode() * 31;
            Object obj = this.f21724b;
            return hashCode + (obj != null ? obj.hashCode() : 0);
        }
    }

    /* compiled from: MediaItem.java */
    /* renamed from: tencent.v4.d1$c */
    /* loaded from: classes.dex */
    public static final class C5721c {

        /* renamed from: a */
        public String f21726a;

        /* renamed from: b */
        public Uri f21727b;

        /* renamed from: c */
        public String f21728c;

        /* renamed from: d */
        public long f21729d;

        /* renamed from: e */
        public boolean f21730e;

        /* renamed from: f */
        public boolean f21731f;

        /* renamed from: g */
        public boolean f21732g;

        /* renamed from: h */
        public Uri f21733h;

        /* renamed from: j */
        public UUID f21735j;

        /* renamed from: k */
        public boolean f21736k;

        /* renamed from: l */
        public boolean f21737l;

        /* renamed from: m */
        public boolean f21738m;

        /* renamed from: o */
        public byte[] f21740o;

        /* renamed from: q */
        public String f21742q;

        /* renamed from: s */
        public Uri f21744s;

        /* renamed from: t */
        public Object f21745t;

        /* renamed from: u */
        public Object f21746u;

        /* renamed from: v */
        public MediaMetadata f21747v;

        /* renamed from: n */
        public List<Integer> f21739n = Collections.emptyList();

        /* renamed from: i */
        public Map<String, String> f21734i = Collections.emptyMap();

        /* renamed from: p */
        public List<StreamKey> f21741p = Collections.emptyList();

        /* renamed from: r */
        public List<Object> f21743r = Collections.emptyList();

        /* renamed from: w */
        public long f21748w = -9223372036854775807L;

        /* renamed from: x */
        public long f21749x = -9223372036854775807L;

        /* renamed from: y */
        public long f21750y = -9223372036854775807L;

        /* renamed from: z */
        public float f21751z = -3.4028235E38f;

        /* renamed from: A */
        public float f21725A = -3.4028235E38f;

        /* renamed from: a */
        public MediaItem m2844a() {
            C5725g gVar;
            C5817h0.m2426r(this.f21733h == null || this.f21735j != null);
            Uri uri = this.f21727b;
            if (uri != null) {
                String str = this.f21728c;
                UUID uuid = this.f21735j;
                C5723e eVar = uuid != null ? new C5723e(uuid, this.f21733h, this.f21734i, this.f21736k, this.f21738m, this.f21737l, this.f21739n, this.f21740o, null) : null;
                Uri uri2 = this.f21744s;
                gVar = new C5725g(uri, str, eVar, uri2 != null ? new C5720b(uri2, this.f21745t, null) : null, this.f21741p, this.f21742q, this.f21743r, this.f21746u, null);
            } else {
                gVar = null;
            }
            String str2 = this.f21726a;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            C5722d dVar = new C5722d(this.f21729d, Long.MIN_VALUE, this.f21730e, this.f21731f, this.f21732g, null);
            C5724f fVar = new C5724f(this.f21748w, this.f21749x, this.f21750y, this.f21751z, this.f21725A);
            MediaMetadata e1Var = this.f21747v;
            if (e1Var == null) {
                e1Var = MediaMetadata.f21783s;
            }
            return new MediaItem(str3, dVar, gVar, fVar, e1Var, null);
        }

        /* renamed from: b */
        public C5721c m2843b(List<StreamKey> list) {
            List<StreamKey> list2;
            if (list == null || list.isEmpty()) {
                list2 = Collections.emptyList();
            } else {
                list2 = Collections.unmodifiableList(new ArrayList(list));
            }
            this.f21741p = list2;
            return this;
        }
    }

    /* compiled from: MediaItem.java */
    /* renamed from: tencent.v4.d1$d */
    /* loaded from: classes.dex */
    public static final class C5722d {

        /* renamed from: a */
        public final long f21752a;

        /* renamed from: b */
        public final long f21753b;

        /* renamed from: c */
        public final boolean f21754c;

        /* renamed from: d */
        public final boolean f21755d;

        /* renamed from: e */
        public final boolean f21756e;

        public C5722d(long j, long j2, boolean z, boolean z2, boolean z3, C5719a aVar) {
            this.f21752a = j;
            this.f21753b = j2;
            this.f21754c = z;
            this.f21755d = z2;
            this.f21756e = z3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C5722d)) {
                return false;
            }
            C5722d dVar = (C5722d) obj;
            return this.f21752a == dVar.f21752a && this.f21753b == dVar.f21753b && this.f21754c == dVar.f21754c && this.f21755d == dVar.f21755d && this.f21756e == dVar.f21756e;
        }

        public int hashCode() {
            long j = this.f21752a;
            long j2 = this.f21753b;
            return (((((((((int) (j ^ (j >>> 32))) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.f21754c ? 1 : 0)) * 31) + (this.f21755d ? 1 : 0)) * 31) + (this.f21756e ? 1 : 0);
        }
    }

    /* compiled from: MediaItem.java */
    /* renamed from: tencent.v4.d1$e */
    /* loaded from: classes.dex */
    public static final class C5723e {

        /* renamed from: a */
        public final UUID f21757a;

        /* renamed from: b */
        public final Uri f21758b;

        /* renamed from: c */
        public final Map<String, String> f21759c;

        /* renamed from: d */
        public final boolean f21760d;

        /* renamed from: e */
        public final boolean f21761e;

        /* renamed from: f */
        public final boolean f21762f;

        /* renamed from: g */
        public final List<Integer> f21763g;

        /* renamed from: h */
        public final byte[] f21764h;

        public C5723e(UUID uuid, Uri uri, Map map, boolean z, boolean z2, boolean z3, List list, byte[] bArr, C5719a aVar) {
            C5817h0.m2460f(!z2 || uri != null);
            this.f21757a = uuid;
            this.f21758b = uri;
            this.f21759c = map;
            this.f21760d = z;
            this.f21762f = z2;
            this.f21761e = z3;
            this.f21763g = list;
            this.f21764h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C5723e)) {
                return false;
            }
            C5723e eVar = (C5723e) obj;
            return this.f21757a.equals(eVar.f21757a) && C6958m0.m628a(this.f21758b, eVar.f21758b) && C6958m0.m628a(this.f21759c, eVar.f21759c) && this.f21760d == eVar.f21760d && this.f21762f == eVar.f21762f && this.f21761e == eVar.f21761e && this.f21763g.equals(eVar.f21763g) && Arrays.equals(this.f21764h, eVar.f21764h);
        }

        public int hashCode() {
            int hashCode = this.f21757a.hashCode() * 31;
            Uri uri = this.f21758b;
            int hashCode2 = uri != null ? uri.hashCode() : 0;
            int hashCode3 = this.f21759c.hashCode();
            return Arrays.hashCode(this.f21764h) + ((this.f21763g.hashCode() + ((((((((hashCode3 + ((hashCode + hashCode2) * 31)) * 31) + (this.f21760d ? 1 : 0)) * 31) + (this.f21762f ? 1 : 0)) * 31) + (this.f21761e ? 1 : 0)) * 31)) * 31);
        }
    }

    /* compiled from: MediaItem.java */
    /* renamed from: tencent.v4.d1$f */
    /* loaded from: classes.dex */
    public static final class C5724f {

        /* renamed from: f */
        public static final C5724f f21765f = new C5724f(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f);

        /* renamed from: a */
        public final long f21766a;

        /* renamed from: b */
        public final long f21767b;

        /* renamed from: c */
        public final long f21768c;

        /* renamed from: d */
        public final float f21769d;

        /* renamed from: e */
        public final float f21770e;

        public C5724f(long j, long j2, long j3, float f, float f2) {
            this.f21766a = j;
            this.f21767b = j2;
            this.f21768c = j3;
            this.f21769d = f;
            this.f21770e = f2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C5724f)) {
                return false;
            }
            C5724f fVar = (C5724f) obj;
            return this.f21766a == fVar.f21766a && this.f21767b == fVar.f21767b && this.f21768c == fVar.f21768c && this.f21769d == fVar.f21769d && this.f21770e == fVar.f21770e;
        }

        public int hashCode() {
            long j = this.f21766a;
            long j2 = this.f21767b;
            long j3 = this.f21768c;
            int i = ((((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
            float f = this.f21769d;
            int i2 = 0;
            int floatToIntBits = (i + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
            float f2 = this.f21770e;
            if (f2 != 0.0f) {
                i2 = Float.floatToIntBits(f2);
            }
            return floatToIntBits + i2;
        }
    }

    /* compiled from: MediaItem.java */
    /* renamed from: tencent.v4.d1$g */
    /* loaded from: classes.dex */
    public static final class C5725g {

        /* renamed from: a */
        public final Uri f21771a;

        /* renamed from: b */
        public final String f21772b;

        /* renamed from: c */
        public final C5723e f21773c;

        /* renamed from: d */
        public final C5720b f21774d;

        /* renamed from: e */
        public final List<StreamKey> f21775e;

        /* renamed from: f */
        public final String f21776f;

        /* renamed from: g */
        public final List<Object> f21777g;

        /* renamed from: h */
        public final Object f21778h;

        public C5725g(Uri uri, String str, C5723e eVar, C5720b bVar, List list, String str2, List list2, Object obj, C5719a aVar) {
            this.f21771a = uri;
            this.f21772b = str;
            this.f21773c = eVar;
            this.f21774d = bVar;
            this.f21775e = list;
            this.f21776f = str2;
            this.f21777g = list2;
            this.f21778h = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C5725g)) {
                return false;
            }
            C5725g gVar = (C5725g) obj;
            return this.f21771a.equals(gVar.f21771a) && C6958m0.m628a(this.f21772b, gVar.f21772b) && C6958m0.m628a(this.f21773c, gVar.f21773c) && C6958m0.m628a(this.f21774d, gVar.f21774d) && this.f21775e.equals(gVar.f21775e) && C6958m0.m628a(this.f21776f, gVar.f21776f) && this.f21777g.equals(gVar.f21777g) && C6958m0.m628a(this.f21778h, gVar.f21778h);
        }

        public int hashCode() {
            int hashCode = this.f21771a.hashCode() * 31;
            String str = this.f21772b;
            int i = 0;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            C5723e eVar = this.f21773c;
            int hashCode3 = (hashCode2 + (eVar == null ? 0 : eVar.hashCode())) * 31;
            C5720b bVar = this.f21774d;
            int hashCode4 = (this.f21775e.hashCode() + ((hashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31)) * 31;
            String str2 = this.f21776f;
            int hashCode5 = (this.f21777g.hashCode() + ((hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            Object obj = this.f21778h;
            if (obj != null) {
                i = obj.hashCode();
            }
            return hashCode5 + i;
        }
    }

    public MediaItem(String str, C5722d dVar, C5725g gVar, C5724f fVar, MediaMetadata e1Var, C5719a aVar) {
        this.f21718a = str;
        this.f21719b = gVar;
        this.f21720c = fVar;
        this.f21721d = e1Var;
        this.f21722e = dVar;
    }

    /* renamed from: b */
    public static MediaItem m2845b(Uri uri) {
        C5721c cVar = new C5721c();
        cVar.f21727b = uri;
        return cVar.m2844a();
    }

    /* renamed from: a */
    public C5721c m2846a() {
        C5721c cVar = new C5721c();
        C5722d dVar = this.f21722e;
        long j = dVar.f21753b;
        cVar.f21730e = dVar.f21754c;
        cVar.f21731f = dVar.f21755d;
        cVar.f21729d = dVar.f21752a;
        cVar.f21732g = dVar.f21756e;
        cVar.f21726a = this.f21718a;
        cVar.f21747v = this.f21721d;
        C5724f fVar = this.f21720c;
        cVar.f21748w = fVar.f21766a;
        cVar.f21749x = fVar.f21767b;
        cVar.f21750y = fVar.f21768c;
        cVar.f21751z = fVar.f21769d;
        cVar.f21725A = fVar.f21770e;
        C5725g gVar = this.f21719b;
        if (gVar != null) {
            cVar.f21742q = gVar.f21776f;
            cVar.f21728c = gVar.f21772b;
            cVar.f21727b = gVar.f21771a;
            cVar.f21741p = gVar.f21775e;
            cVar.f21743r = gVar.f21777g;
            cVar.f21746u = gVar.f21778h;
            C5723e eVar = gVar.f21773c;
            if (eVar != null) {
                cVar.f21733h = eVar.f21758b;
                cVar.f21734i = eVar.f21759c;
                cVar.f21736k = eVar.f21760d;
                cVar.f21738m = eVar.f21762f;
                cVar.f21737l = eVar.f21761e;
                cVar.f21739n = eVar.f21763g;
                cVar.f21735j = eVar.f21757a;
                byte[] bArr = eVar.f21764h;
                cVar.f21740o = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
            }
            C5720b bVar = gVar.f21774d;
            if (bVar != null) {
                cVar.f21744s = bVar.f21723a;
                cVar.f21745t = bVar.f21724b;
            }
        }
        return cVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaItem)) {
            return false;
        }
        MediaItem d1Var = (MediaItem) obj;
        return C6958m0.m628a(this.f21718a, d1Var.f21718a) && this.f21722e.equals(d1Var.f21722e) && C6958m0.m628a(this.f21719b, d1Var.f21719b) && C6958m0.m628a(this.f21720c, d1Var.f21720c) && C6958m0.m628a(this.f21721d, d1Var.f21721d);
    }

    public int hashCode() {
        int hashCode = this.f21718a.hashCode() * 31;
        C5725g gVar = this.f21719b;
        int hashCode2 = gVar != null ? gVar.hashCode() : 0;
        int hashCode3 = this.f21720c.hashCode();
        return this.f21721d.hashCode() + ((this.f21722e.hashCode() + ((hashCode3 + ((hashCode + hashCode2) * 31)) * 31)) * 31);
    }
}
