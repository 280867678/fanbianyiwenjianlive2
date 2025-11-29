package com.google.android.exoplayer2.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.RendererConfiguration;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public class DefaultTrackSelector extends MappingTrackSelector {

    /* renamed from: a */
    private static final float f17590a = 0.98f;

    /* renamed from: b */
    private static final int[] f17591b = new int[0];

    /* renamed from: c */
    private static final int f17592c = 1000;
    @Nullable

    /* renamed from: d */
    private final TrackSelection.AbstractC2438a f17593d;

    /* renamed from: e */
    private final AtomicReference<Parameters> f17594e;

    /* renamed from: b */
    private static int m20991b(int i, int i2) {
        if (i == -1) {
            return i2 == -1 ? 0 : -1;
        }
        if (i2 == -1) {
            return 1;
        }
        return i - i2;
    }

    /* renamed from: b */
    protected static boolean m20989b(int i, boolean z) {
        int i2 = i & 7;
        return i2 == 4 || (z && i2 == 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static int m20983c(int i, int i2) {
        if (i > i2) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    /* renamed from: com.google.android.exoplayer2.trackselection.DefaultTrackSelector$c */
    /* loaded from: classes.dex */
    public static final class C2431c {

        /* renamed from: a */
        private final SparseArray<Map<TrackGroupArray, SelectionOverride>> f17627a;

        /* renamed from: b */
        private final SparseBooleanArray f17628b;
        @Nullable

        /* renamed from: c */
        private String f17629c;
        @Nullable

        /* renamed from: d */
        private String f17630d;

        /* renamed from: e */
        private boolean f17631e;

        /* renamed from: f */
        private int f17632f;

        /* renamed from: g */
        private boolean f17633g;

        /* renamed from: h */
        private boolean f17634h;

        /* renamed from: i */
        private boolean f17635i;

        /* renamed from: j */
        private int f17636j;

        /* renamed from: k */
        private int f17637k;

        /* renamed from: l */
        private int f17638l;

        /* renamed from: m */
        private boolean f17639m;

        /* renamed from: n */
        private boolean f17640n;

        /* renamed from: o */
        private int f17641o;

        /* renamed from: p */
        private int f17642p;

        /* renamed from: q */
        private boolean f17643q;

        /* renamed from: r */
        private int f17644r;

        public C2431c() {
            this(Parameters.f17595a);
        }

        private C2431c(Parameters parameters) {
            this.f17627a = m20955a(parameters.f17612r);
            this.f17628b = parameters.f17613s.clone();
            this.f17629c = parameters.f17596b;
            this.f17630d = parameters.f17597c;
            this.f17631e = parameters.f17598d;
            this.f17632f = parameters.f17599e;
            this.f17633g = parameters.f17607m;
            this.f17634h = parameters.f17608n;
            this.f17635i = parameters.f17609o;
            this.f17636j = parameters.f17600f;
            this.f17637k = parameters.f17601g;
            this.f17638l = parameters.f17602h;
            this.f17639m = parameters.f17603i;
            this.f17640n = parameters.f17610p;
            this.f17641o = parameters.f17604j;
            this.f17642p = parameters.f17605k;
            this.f17643q = parameters.f17606l;
            this.f17644r = parameters.f17611q;
        }

        /* renamed from: a */
        public C2431c m20954a(String str) {
            this.f17629c = str;
            return this;
        }

        /* renamed from: b */
        public C2431c m20950b(String str) {
            this.f17630d = str;
            return this;
        }

        /* renamed from: a */
        public C2431c m20953a(boolean z) {
            this.f17631e = z;
            return this;
        }

        /* renamed from: a */
        public C2431c m20962a(int i) {
            this.f17632f = i;
            return this;
        }

        /* renamed from: b */
        public C2431c m20949b(boolean z) {
            this.f17633g = z;
            return this;
        }

        /* renamed from: c */
        public C2431c m20946c(boolean z) {
            this.f17634h = z;
            return this;
        }

        /* renamed from: d */
        public C2431c m20943d(boolean z) {
            this.f17635i = z;
            return this;
        }

        /* renamed from: a */
        public C2431c m20963a() {
            return m20961a(1279, 719);
        }

        /* renamed from: b */
        public C2431c m20952b() {
            return m20961a(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }

        /* renamed from: a */
        public C2431c m20961a(int i, int i2) {
            this.f17636j = i;
            this.f17637k = i2;
            return this;
        }

        /* renamed from: b */
        public C2431c m20951b(int i) {
            this.f17638l = i;
            return this;
        }

        /* renamed from: e */
        public C2431c m20941e(boolean z) {
            this.f17639m = z;
            return this;
        }

        /* renamed from: f */
        public C2431c m20940f(boolean z) {
            this.f17640n = z;
            return this;
        }

        /* renamed from: a */
        public C2431c m20956a(Context context, boolean z) {
            Point a = C2493ab.m20383a(context);
            return m20960a(a.x, a.y, z);
        }

        /* renamed from: c */
        public C2431c m20948c() {
            return m20960a(Integer.MAX_VALUE, Integer.MAX_VALUE, true);
        }

        /* renamed from: a */
        public C2431c m20960a(int i, int i2, boolean z) {
            this.f17641o = i;
            this.f17642p = i2;
            this.f17643q = z;
            return this;
        }

        /* renamed from: a */
        public final C2431c m20957a(int i, boolean z) {
            if (this.f17628b.get(i) == z) {
                return this;
            }
            if (z) {
                this.f17628b.put(i, true);
            } else {
                this.f17628b.delete(i);
            }
            return this;
        }

        /* renamed from: a */
        public final C2431c m20958a(int i, TrackGroupArray trackGroupArray, SelectionOverride selectionOverride) {
            Map<TrackGroupArray, SelectionOverride> map = this.f17627a.get(i);
            if (map == null) {
                map = new HashMap<>();
                this.f17627a.put(i, map);
            }
            if (map.containsKey(trackGroupArray) && C2493ab.m20370a(map.get(trackGroupArray), selectionOverride)) {
                return this;
            }
            map.put(trackGroupArray, selectionOverride);
            return this;
        }

        /* renamed from: a */
        public final C2431c m20959a(int i, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.f17627a.get(i);
            if (map == null || !map.containsKey(trackGroupArray)) {
                return this;
            }
            map.remove(trackGroupArray);
            if (map.isEmpty()) {
                this.f17627a.remove(i);
            }
            return this;
        }

        /* renamed from: c */
        public final C2431c m20947c(int i) {
            Map<TrackGroupArray, SelectionOverride> map = this.f17627a.get(i);
            if (map == null || map.isEmpty()) {
                return this;
            }
            this.f17627a.remove(i);
            return this;
        }

        /* renamed from: d */
        public final C2431c m20945d() {
            if (this.f17627a.size() == 0) {
                return this;
            }
            this.f17627a.clear();
            return this;
        }

        /* renamed from: d */
        public C2431c m20944d(int i) {
            if (this.f17644r == i) {
                return this;
            }
            this.f17644r = i;
            return this;
        }

        /* renamed from: e */
        public Parameters m20942e() {
            return new Parameters(this.f17627a, this.f17628b, this.f17629c, this.f17630d, this.f17631e, this.f17632f, this.f17633g, this.f17634h, this.f17635i, this.f17636j, this.f17637k, this.f17638l, this.f17639m, this.f17640n, this.f17641o, this.f17642p, this.f17643q, this.f17644r);
        }

        /* renamed from: a */
        private static SparseArray<Map<TrackGroupArray, SelectionOverride>> m20955a(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray) {
            SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray2 = new SparseArray<>();
            for (int i = 0; i < sparseArray.size(); i++) {
                sparseArray2.put(sparseArray.keyAt(i), new HashMap(sparseArray.valueAt(i)));
            }
            return sparseArray2;
        }
    }

    /* loaded from: classes.dex */
    public static final class Parameters implements Parcelable {
        @Nullable

        /* renamed from: b */
        public final String f17596b;
        @Nullable

        /* renamed from: c */
        public final String f17597c;

        /* renamed from: d */
        public final boolean f17598d;

        /* renamed from: e */
        public final int f17599e;

        /* renamed from: f */
        public final int f17600f;

        /* renamed from: g */
        public final int f17601g;

        /* renamed from: h */
        public final int f17602h;

        /* renamed from: i */
        public final boolean f17603i;

        /* renamed from: j */
        public final int f17604j;

        /* renamed from: k */
        public final int f17605k;

        /* renamed from: l */
        public final boolean f17606l;

        /* renamed from: m */
        public final boolean f17607m;

        /* renamed from: n */
        public final boolean f17608n;

        /* renamed from: o */
        public final boolean f17609o;

        /* renamed from: p */
        public final boolean f17610p;

        /* renamed from: q */
        public final int f17611q;

        /* renamed from: r */
        private final SparseArray<Map<TrackGroupArray, SelectionOverride>> f17612r;

        /* renamed from: s */
        private final SparseBooleanArray f17613s;

        /* renamed from: a */
        public static final Parameters f17595a = new Parameters();
        public static final Parcelable.Creator<Parameters> CREATOR = new Parcelable.Creator<Parameters>() { // from class: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.1
            /* renamed from: a */
            public Parameters createFromParcel(Parcel parcel) {
                return new Parameters(parcel);
            }

            /* renamed from: a */
            public Parameters[] newArray(int i) {
                return new Parameters[i];
            }
        };

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        private Parameters() {
            this(new SparseArray(), new SparseBooleanArray(), null, null, false, 0, false, false, true, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, true, true, Integer.MAX_VALUE, Integer.MAX_VALUE, true, 0);
        }

        Parameters(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray, SparseBooleanArray sparseBooleanArray, @Nullable String str, @Nullable String str2, boolean z, int i, boolean z2, boolean z3, boolean z4, int i2, int i3, int i4, boolean z5, boolean z6, int i5, int i6, boolean z7, int i7) {
            this.f17612r = sparseArray;
            this.f17613s = sparseBooleanArray;
            this.f17596b = C2493ab.m20342b(str);
            this.f17597c = C2493ab.m20342b(str2);
            this.f17598d = z;
            this.f17599e = i;
            this.f17607m = z2;
            this.f17608n = z3;
            this.f17609o = z4;
            this.f17600f = i2;
            this.f17601g = i3;
            this.f17602h = i4;
            this.f17603i = z5;
            this.f17610p = z6;
            this.f17604j = i5;
            this.f17605k = i6;
            this.f17606l = z7;
            this.f17611q = i7;
        }

        Parameters(Parcel parcel) {
            this.f17612r = m20977a(parcel);
            this.f17613s = parcel.readSparseBooleanArray();
            this.f17596b = parcel.readString();
            this.f17597c = parcel.readString();
            this.f17598d = C2493ab.m20377a(parcel);
            this.f17599e = parcel.readInt();
            this.f17607m = C2493ab.m20377a(parcel);
            this.f17608n = C2493ab.m20377a(parcel);
            this.f17609o = C2493ab.m20377a(parcel);
            this.f17600f = parcel.readInt();
            this.f17601g = parcel.readInt();
            this.f17602h = parcel.readInt();
            this.f17603i = C2493ab.m20377a(parcel);
            this.f17610p = C2493ab.m20377a(parcel);
            this.f17604j = parcel.readInt();
            this.f17605k = parcel.readInt();
            this.f17606l = C2493ab.m20377a(parcel);
            this.f17611q = parcel.readInt();
        }

        /* renamed from: a */
        public final boolean m20979a(int i) {
            return this.f17613s.get(i);
        }

        /* renamed from: a */
        public final boolean m20978a(int i, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.f17612r.get(i);
            return map != null && map.containsKey(trackGroupArray);
        }

        @Nullable
        /* renamed from: b */
        public final SelectionOverride m20971b(int i, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.f17612r.get(i);
            if (map != null) {
                return map.get(trackGroupArray);
            }
            return null;
        }

        /* renamed from: a */
        public C2431c m20980a() {
            return new C2431c(this);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Parameters parameters = (Parameters) obj;
            return this.f17598d == parameters.f17598d && this.f17599e == parameters.f17599e && this.f17607m == parameters.f17607m && this.f17608n == parameters.f17608n && this.f17609o == parameters.f17609o && this.f17600f == parameters.f17600f && this.f17601g == parameters.f17601g && this.f17603i == parameters.f17603i && this.f17610p == parameters.f17610p && this.f17606l == parameters.f17606l && this.f17604j == parameters.f17604j && this.f17605k == parameters.f17605k && this.f17602h == parameters.f17602h && this.f17611q == parameters.f17611q && TextUtils.equals(this.f17596b, parameters.f17596b) && TextUtils.equals(this.f17597c, parameters.f17597c) && m20974a(this.f17613s, parameters.f17613s) && m20975a(this.f17612r, parameters.f17612r);
        }

        public int hashCode() {
            int i = (((((((((((((((((((((((((((this.f17598d ? 1 : 0) * 31) + this.f17599e) * 31) + (this.f17607m ? 1 : 0)) * 31) + (this.f17608n ? 1 : 0)) * 31) + (this.f17609o ? 1 : 0)) * 31) + this.f17600f) * 31) + this.f17601g) * 31) + (this.f17603i ? 1 : 0)) * 31) + (this.f17610p ? 1 : 0)) * 31) + (this.f17606l ? 1 : 0)) * 31) + this.f17604j) * 31) + this.f17605k) * 31) + this.f17602h) * 31) + this.f17611q) * 31;
            String str = this.f17596b;
            int i2 = 0;
            int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f17597c;
            if (str2 != null) {
                i2 = str2.hashCode();
            }
            return hashCode + i2;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            m20976a(parcel, this.f17612r);
            parcel.writeSparseBooleanArray(this.f17613s);
            parcel.writeString(this.f17596b);
            parcel.writeString(this.f17597c);
            C2493ab.m20376a(parcel, this.f17598d);
            parcel.writeInt(this.f17599e);
            C2493ab.m20376a(parcel, this.f17607m);
            C2493ab.m20376a(parcel, this.f17608n);
            C2493ab.m20376a(parcel, this.f17609o);
            parcel.writeInt(this.f17600f);
            parcel.writeInt(this.f17601g);
            parcel.writeInt(this.f17602h);
            C2493ab.m20376a(parcel, this.f17603i);
            C2493ab.m20376a(parcel, this.f17610p);
            parcel.writeInt(this.f17604j);
            parcel.writeInt(this.f17605k);
            C2493ab.m20376a(parcel, this.f17606l);
            parcel.writeInt(this.f17611q);
        }

        /* renamed from: a */
        private static SparseArray<Map<TrackGroupArray, SelectionOverride>> m20977a(Parcel parcel) {
            int readInt = parcel.readInt();
            SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray = new SparseArray<>(readInt);
            for (int i = 0; i < readInt; i++) {
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                HashMap hashMap = new HashMap(readInt3);
                for (int i2 = 0; i2 < readInt3; i2++) {
                    hashMap.put((TrackGroupArray) parcel.readParcelable(TrackGroupArray.class.getClassLoader()), (SelectionOverride) parcel.readParcelable(SelectionOverride.class.getClassLoader()));
                }
                sparseArray.put(readInt2, hashMap);
            }
            return sparseArray;
        }

        /* renamed from: a */
        private static void m20976a(Parcel parcel, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray) {
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                int keyAt = sparseArray.keyAt(i);
                Map<TrackGroupArray, SelectionOverride> valueAt = sparseArray.valueAt(i);
                int size2 = valueAt.size();
                parcel.writeInt(keyAt);
                parcel.writeInt(size2);
                for (Map.Entry<TrackGroupArray, SelectionOverride> entry : valueAt.entrySet()) {
                    parcel.writeParcelable(entry.getKey(), 0);
                    parcel.writeParcelable(entry.getValue(), 0);
                }
            }
        }

        /* renamed from: a */
        private static boolean m20974a(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: a */
        private static boolean m20975a(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (indexOfKey < 0 || !m20972a(sparseArray.valueAt(i), sparseArray2.valueAt(indexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static boolean m20972a(java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride> r4, java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride> r5) {
            /*
                int r0 = r4.size()
                int r1 = r5.size()
                r2 = 0
                if (r1 == r0) goto L_0x000c
                return r2
            L_0x000c:
                java.util.Set r4 = r4.entrySet()
                java.util.Iterator r4 = r4.iterator()
            L_0x0014:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L_0x003b
                java.lang.Object r0 = r4.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r1 = r0.getKey()
                com.google.android.exoplayer2.source.TrackGroupArray r1 = (com.google.android.exoplayer2.source.TrackGroupArray) r1
                boolean r3 = r5.containsKey(r1)
                if (r3 == 0) goto L_0x003a
                java.lang.Object r0 = r0.getValue()
                java.lang.Object r1 = r5.get(r1)
                boolean r0 = com.google.android.exoplayer2.util.C2493ab.m20370a(r0, r1)
                if (r0 != 0) goto L_0x0014
            L_0x003a:
                return r2
            L_0x003b:
                r4 = 1
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.m20972a(java.util.Map, java.util.Map):boolean");
        }
    }

    /* loaded from: classes.dex */
    public static final class SelectionOverride implements Parcelable {
        public static final Parcelable.Creator<SelectionOverride> CREATOR = new Parcelable.Creator<SelectionOverride>() { // from class: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride.1
            /* renamed from: a */
            public SelectionOverride createFromParcel(Parcel parcel) {
                return new SelectionOverride(parcel);
            }

            /* renamed from: a */
            public SelectionOverride[] newArray(int i) {
                return new SelectionOverride[i];
            }
        };

        /* renamed from: a */
        public final int f17614a;

        /* renamed from: b */
        public final int[] f17615b;

        /* renamed from: c */
        public final int f17616c;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SelectionOverride(int i, int... iArr) {
            this.f17614a = i;
            this.f17615b = Arrays.copyOf(iArr, iArr.length);
            this.f17616c = iArr.length;
            Arrays.sort(this.f17615b);
        }

        SelectionOverride(Parcel parcel) {
            this.f17614a = parcel.readInt();
            this.f17616c = parcel.readByte();
            this.f17615b = new int[this.f17616c];
            parcel.readIntArray(this.f17615b);
        }

        /* renamed from: a */
        public boolean m20967a(int i) {
            for (int i2 : this.f17615b) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f17614a * 31) + Arrays.hashCode(this.f17615b);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            SelectionOverride selectionOverride = (SelectionOverride) obj;
            return this.f17614a == selectionOverride.f17614a && Arrays.equals(this.f17615b, selectionOverride.f17615b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f17614a);
            parcel.writeInt(this.f17615b.length);
            parcel.writeIntArray(this.f17615b);
        }
    }

    public DefaultTrackSelector() {
        this((TrackSelection.AbstractC2438a) null);
    }

    public DefaultTrackSelector(BandwidthMeter cVar) {
        this(new AdaptiveTrackSelection.C2432a(cVar));
    }

    public DefaultTrackSelector(@Nullable TrackSelection.AbstractC2438a aVar) {
        this.f17593d = aVar;
        this.f17594e = new AtomicReference<>(Parameters.f17595a);
    }

    /* renamed from: a */
    public void m20999a(Parameters parameters) {
        Assertions.m20406a(parameters);
        if (!this.f17594e.getAndSet(parameters).equals(parameters)) {
            m20892e();
        }
    }

    /* renamed from: a */
    public void m20998a(C2431c cVar) {
        m20999a(cVar.m20942e());
    }

    /* renamed from: a */
    public Parameters m21017a() {
        return this.f17594e.get();
    }

    /* renamed from: b */
    public C2431c m20993b() {
        return m21017a().m20980a();
    }

    @Deprecated
    /* renamed from: a */
    public final void m21011a(int i, boolean z) {
        m20998a(m20993b().m20957a(i, z));
    }

    @Deprecated
    /* renamed from: a */
    public final boolean m21016a(int i) {
        return m21017a().m20979a(i);
    }

    @Deprecated
    /* renamed from: a */
    public final void m21013a(int i, TrackGroupArray trackGroupArray, SelectionOverride selectionOverride) {
        m20998a(m20993b().m20958a(i, trackGroupArray, selectionOverride));
    }

    @Deprecated
    /* renamed from: a */
    public final boolean m21014a(int i, TrackGroupArray trackGroupArray) {
        return m21017a().m20978a(i, trackGroupArray);
    }

    @Nullable
    @Deprecated
    /* renamed from: b */
    public final SelectionOverride m20990b(int i, TrackGroupArray trackGroupArray) {
        return m21017a().m20971b(i, trackGroupArray);
    }

    @Deprecated
    /* renamed from: c */
    public final void m20982c(int i, TrackGroupArray trackGroupArray) {
        m20998a(m20993b().m20959a(i, trackGroupArray));
    }

    @Deprecated
    /* renamed from: b */
    public final void m20992b(int i) {
        m20998a(m20993b().m20947c(i));
    }

    @Deprecated
    /* renamed from: c */
    public final void m20985c() {
        m20998a(m20993b().m20945d());
    }

    @Deprecated
    /* renamed from: c */
    public void m20984c(int i) {
        m20998a(m20993b().m20944d(i));
    }

    @Override // com.google.android.exoplayer2.trackselection.MappingTrackSelector
    /* renamed from: a */
    protected final Pair<RendererConfiguration[], TrackSelection[]> mo20933a(MappingTrackSelector.C2436a aVar, int[][][] iArr, int[] iArr2) throws ExoPlaybackException {
        Parameters parameters = this.f17594e.get();
        int a = aVar.m20928a();
        TrackSelection[] a2 = m20997a(aVar, iArr, iArr2, parameters);
        for (int i = 0; i < a; i++) {
            if (parameters.m20979a(i)) {
                a2[i] = null;
            } else {
                TrackGroupArray b = aVar.m20922b(i);
                if (parameters.m20978a(i, b)) {
                    SelectionOverride b2 = parameters.m20971b(i, b);
                    if (b2 == null) {
                        a2[i] = null;
                    } else if (b2.f17616c == 1) {
                        a2[i] = new FixedTrackSelection(b.m22210a(b2.f17614a), b2.f17615b[0]);
                    } else {
                        a2[i] = ((TrackSelection.AbstractC2438a) Assertions.m20406a(this.f17593d)).mo20898b(b.m22210a(b2.f17614a), b2.f17615b);
                    }
                }
            }
        }
        RendererConfiguration[] yVarArr = new RendererConfiguration[a];
        for (int i2 = 0; i2 < a; i2++) {
            yVarArr[i2] = !parameters.m20979a(i2) && (aVar.m20927a(i2) == 5 || a2[i2] != null) ? RendererConfiguration.f18669a : null;
        }
        m20996a(aVar, iArr, yVarArr, a2, parameters.f17611q);
        return Pair.create(yVarArr, a2);
    }

    /* renamed from: a */
    protected TrackSelection[] m20997a(MappingTrackSelector.C2436a aVar, int[][][] iArr, int[] iArr2, Parameters parameters) throws ExoPlaybackException {
        int a = aVar.m20928a();
        TrackSelection[] fVarArr = new TrackSelection[a];
        boolean z = false;
        int i = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i >= a) {
                break;
            }
            if (2 == aVar.m20927a(i)) {
                if (!z) {
                    fVarArr[i] = m21001a(aVar.m20922b(i), iArr[i], iArr2[i], parameters, this.f17593d);
                    z = fVarArr[i] != null;
                }
                if (aVar.m20922b(i).f15755b <= 0) {
                    z3 = false;
                }
                z2 |= z3;
            }
            i++;
        }
        boolean z4 = false;
        boolean z5 = false;
        for (int i2 = 0; i2 < a; i2++) {
            int a2 = aVar.m20927a(i2);
            switch (a2) {
                case 1:
                    if (!z4) {
                        fVarArr[i2] = m20987b(aVar.m20922b(i2), iArr[i2], iArr2[i2], parameters, z2 ? null : this.f17593d);
                        if (fVarArr[i2] != null) {
                            z4 = true;
                            break;
                        } else {
                            z4 = false;
                            break;
                        }
                    } else {
                        break;
                    }
                case 2:
                    break;
                case 3:
                    if (!z5) {
                        fVarArr[i2] = m21000a(aVar.m20922b(i2), iArr[i2], parameters);
                        z5 = fVarArr[i2] != null;
                        break;
                    } else {
                        break;
                    }
                default:
                    fVarArr[i2] = m21012a(a2, aVar.m20922b(i2), iArr[i2], parameters);
                    break;
            }
        }
        return fVarArr;
    }

    @Nullable
    /* renamed from: a */
    protected TrackSelection m21001a(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, @Nullable TrackSelection.AbstractC2438a aVar) throws ExoPlaybackException {
        TrackSelection c = (parameters.f17607m || aVar == null) ? null : m20981c(trackGroupArray, iArr, i, parameters, aVar);
        return c == null ? m20986b(trackGroupArray, iArr, parameters) : c;
    }

    @Nullable
    /* renamed from: c */
    private static TrackSelection m20981c(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, TrackSelection.AbstractC2438a aVar) throws ExoPlaybackException {
        int i2 = parameters.f17609o ? 24 : 16;
        boolean z = parameters.f17608n && (i & i2) != 0;
        for (int i3 = 0; i3 < trackGroupArray.f15755b; i3++) {
            TrackGroup a = trackGroupArray.m22210a(i3);
            int[] a2 = m21002a(a, iArr[i3], z, i2, parameters.f17600f, parameters.f17601g, parameters.f17602h, parameters.f17604j, parameters.f17605k, parameters.f17606l);
            if (a2.length > 0) {
                return ((TrackSelection.AbstractC2438a) Assertions.m20406a(aVar)).mo20898b(a, a2);
            }
        }
        return null;
    }

    /* renamed from: a */
    private static int[] m21002a(TrackGroup trackGroup, int[] iArr, boolean z, int i, int i2, int i3, int i4, int i5, int i6, boolean z2) {
        String str;
        int a;
        if (trackGroup.f15751a < 2) {
            return f17591b;
        }
        List<Integer> a2 = m21006a(trackGroup, i5, i6, z2);
        if (a2.size() < 2) {
            return f17591b;
        }
        if (!z) {
            HashSet hashSet = new HashSet();
            String str2 = null;
            int i7 = 0;
            for (int i8 = 0; i8 < a2.size(); i8++) {
                String str3 = trackGroup.m22215a(a2.get(i8).intValue()).f13187h;
                if (hashSet.add(str3) && (a = m21005a(trackGroup, iArr, i, str3, i2, i3, i4, a2)) > i7) {
                    i7 = a;
                    str2 = str3;
                }
            }
            str = str2;
        } else {
            str = null;
        }
        m20988b(trackGroup, iArr, i, str, i2, i3, i4, a2);
        return a2.size() < 2 ? f17591b : C2493ab.m20363a(a2);
    }

    /* renamed from: a */
    private static int m21005a(TrackGroup trackGroup, int[] iArr, int i, @Nullable String str, int i2, int i3, int i4, List<Integer> list) {
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            int intValue = list.get(i6).intValue();
            if (m21007a(trackGroup.m22215a(intValue), str, iArr[intValue], i, i2, i3, i4)) {
                i5++;
            }
        }
        return i5;
    }

    /* renamed from: b */
    private static void m20988b(TrackGroup trackGroup, int[] iArr, int i, @Nullable String str, int i2, int i3, int i4, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int intValue = list.get(size).intValue();
            if (!m21007a(trackGroup.m22215a(intValue), str, iArr[intValue], i, i2, i3, i4)) {
                list.remove(size);
            }
        }
    }

    /* renamed from: a */
    private static boolean m21007a(Format format, @Nullable String str, int i, int i2, int i3, int i4, int i5) {
        if (!m20989b(i, false) || (i & i2) == 0) {
            return false;
        }
        if (str != null && !C2493ab.m20370a((Object) format.f13187h, (Object) str)) {
            return false;
        }
        if (format.f13192m != -1 && format.f13192m > i3) {
            return false;
        }
        if (format.f13193n == -1 || format.f13193n <= i4) {
            return format.f13183d == -1 || format.f13183d <= i5;
        }
        return false;
    }

    @Nullable
    /* renamed from: b */
    private static TrackSelection m20986b(TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) {
        int i;
        TrackGroupArray trackGroupArray2 = trackGroupArray;
        int i2 = -1;
        int i3 = 0;
        TrackGroup trackGroup = null;
        int i4 = 0;
        int i5 = 0;
        int i6 = -1;
        int i7 = -1;
        while (i3 < trackGroupArray2.f15755b) {
            TrackGroup a = trackGroupArray2.m22210a(i3);
            List<Integer> a2 = m21006a(a, parameters.f17604j, parameters.f17605k, parameters.f17606l);
            int[] iArr2 = iArr[i3];
            int i8 = i4;
            TrackGroup trackGroup2 = trackGroup;
            int i9 = 0;
            while (i9 < a.f15751a) {
                if (m20989b(iArr2[i9], parameters.f17610p)) {
                    Format a3 = a.m22215a(i9);
                    boolean z = a2.contains(Integer.valueOf(i9)) && (a3.f13192m == i2 || a3.f13192m <= parameters.f17600f) && ((a3.f13193n == i2 || a3.f13193n <= parameters.f17601g) && (a3.f13183d == i2 || a3.f13183d <= parameters.f17602h));
                    if (z || parameters.f17603i) {
                        int i10 = z ? 2 : 1;
                        boolean b = m20989b(iArr2[i9], false);
                        if (b) {
                            i10 += 1000;
                        }
                        boolean z2 = i10 > i5;
                        if (i10 == i5) {
                            if (parameters.f17607m) {
                                z2 = m20991b(a3.f13183d, i7) < 0;
                            } else {
                                int a4 = a3.m23796a();
                                if (a4 != i6) {
                                    i = m20991b(a4, i6);
                                } else {
                                    i = m20991b(a3.f13183d, i7);
                                }
                                z2 = !b || !z ? i < 0 : i > 0;
                            }
                        }
                        if (z2) {
                            i7 = a3.f13183d;
                            i6 = a3.m23796a();
                            i8 = i9;
                            trackGroup2 = a;
                            i5 = i10;
                        }
                    }
                }
                i9++;
                i2 = -1;
            }
            i3++;
            trackGroup = trackGroup2;
            i4 = i8;
            i5 = i5;
            i6 = i6;
            i7 = i7;
            trackGroupArray2 = trackGroupArray;
            i2 = -1;
        }
        if (trackGroup == null) {
            return null;
        }
        return new FixedTrackSelection(trackGroup, i4);
    }

    @Nullable
    /* renamed from: b */
    protected TrackSelection m20987b(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, @Nullable TrackSelection.AbstractC2438a aVar) throws ExoPlaybackException {
        C2430b bVar = null;
        int i2 = 0;
        int i3 = -1;
        int i4 = -1;
        while (i2 < trackGroupArray.f15755b) {
            TrackGroup a = trackGroupArray.m22210a(i2);
            int[] iArr2 = iArr[i2];
            int i5 = i4;
            int i6 = i3;
            for (int i7 = 0; i7 < a.f15751a; i7++) {
                if (m20989b(iArr2[i7], parameters.f17610p)) {
                    C2430b bVar2 = new C2430b(a.m22215a(i7), parameters, iArr2[i7]);
                    if (bVar == null || bVar2.compareTo(bVar) > 0) {
                        i6 = i2;
                        i5 = i7;
                        bVar = bVar2;
                    }
                }
            }
            i2++;
            i3 = i6;
            bVar = bVar;
            i4 = i5;
        }
        if (i3 == -1) {
            return null;
        }
        TrackGroup a2 = trackGroupArray.m22210a(i3);
        if (!parameters.f17607m && aVar != null) {
            int[] a3 = m21003a(a2, iArr[i3], parameters.f17608n);
            if (a3.length > 0) {
                return aVar.mo20898b(a2, a3);
            }
        }
        return new FixedTrackSelection(a2, i4);
    }

    /* renamed from: a */
    private static int[] m21003a(TrackGroup trackGroup, int[] iArr, boolean z) {
        int a;
        HashSet hashSet = new HashSet();
        C2429a aVar = null;
        int i = 0;
        for (int i2 = 0; i2 < trackGroup.f15751a; i2++) {
            Format a2 = trackGroup.m22215a(i2);
            C2429a aVar2 = new C2429a(a2.f13200u, a2.f13201v, z ? null : a2.f13187h);
            if (hashSet.add(aVar2) && (a = m21004a(trackGroup, iArr, aVar2)) > i) {
                i = a;
                aVar = aVar2;
            }
        }
        if (i <= 1) {
            return f17591b;
        }
        int[] iArr2 = new int[i];
        int i3 = 0;
        for (int i4 = 0; i4 < trackGroup.f15751a; i4++) {
            if (m21009a(trackGroup.m22215a(i4), iArr[i4], (C2429a) Assertions.m20406a(aVar))) {
                i3++;
                iArr2[i3] = i4;
            }
        }
        return iArr2;
    }

    /* renamed from: a */
    private static int m21004a(TrackGroup trackGroup, int[] iArr, C2429a aVar) {
        int i = 0;
        for (int i2 = 0; i2 < trackGroup.f15751a; i2++) {
            if (m21009a(trackGroup.m22215a(i2), iArr[i2], aVar)) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: a */
    private static boolean m21009a(Format format, int i, C2429a aVar) {
        if (m20989b(i, false) && format.f13200u == aVar.f17617a && format.f13201v == aVar.f17618b) {
            return aVar.f17619c == null || TextUtils.equals(aVar.f17619c, format.f13187h);
        }
        return false;
    }

    @Nullable
    /* renamed from: a */
    protected TrackSelection m21000a(TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) throws ExoPlaybackException {
        int i = 0;
        TrackGroup trackGroup = null;
        int i2 = 0;
        int i3 = 0;
        while (i < trackGroupArray.f15755b) {
            TrackGroup a = trackGroupArray.m22210a(i);
            int[] iArr2 = iArr[i];
            int i4 = i2;
            TrackGroup trackGroup2 = trackGroup;
            for (int i5 = 0; i5 < a.f15751a; i5++) {
                if (m20989b(iArr2[i5], parameters.f17610p)) {
                    Format a2 = a.m22215a(i5);
                    int i6 = a2.f13205z & (~parameters.f17599e);
                    int i7 = 1;
                    boolean z = (i6 & 1) != 0;
                    boolean z2 = (i6 & 2) != 0;
                    boolean a3 = m21008a(a2, parameters.f17597c);
                    if (a3 || (parameters.f17598d && m21010a(a2))) {
                        i7 = (z ? 8 : !z2 ? 6 : 4) + (a3 ? 1 : 0);
                    } else if (z) {
                        i7 = 3;
                    } else if (z2) {
                        if (m21008a(a2, parameters.f17596b)) {
                            i7 = 2;
                        }
                    }
                    if (m20989b(iArr2[i5], false)) {
                        i7 += 1000;
                    }
                    if (i7 > i3) {
                        i4 = i5;
                        trackGroup2 = a;
                        i3 = i7;
                    }
                }
            }
            i++;
            trackGroup = trackGroup2;
            i2 = i4;
            i3 = i3;
        }
        if (trackGroup == null) {
            return null;
        }
        return new FixedTrackSelection(trackGroup, i2);
    }

    @Nullable
    /* renamed from: a */
    protected TrackSelection m21012a(int i, TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) throws ExoPlaybackException {
        TrackGroup trackGroup = null;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < trackGroupArray.f15755b) {
            TrackGroup a = trackGroupArray.m22210a(i2);
            int[] iArr2 = iArr[i2];
            int i5 = i3;
            TrackGroup trackGroup2 = trackGroup;
            for (int i6 = 0; i6 < a.f15751a; i6++) {
                if (m20989b(iArr2[i6], parameters.f17610p)) {
                    int i7 = 1;
                    if ((a.m22215a(i6).f13205z & 1) != 0) {
                        i7 = 2;
                    }
                    if (m20989b(iArr2[i6], false)) {
                        i7 += 1000;
                    }
                    if (i7 > i4) {
                        i5 = i6;
                        trackGroup2 = a;
                        i4 = i7;
                    }
                }
            }
            i2++;
            trackGroup = trackGroup2;
            i3 = i5;
            i4 = i4;
        }
        if (trackGroup == null) {
            return null;
        }
        return new FixedTrackSelection(trackGroup, i3);
    }

    /* renamed from: a */
    private static void m20996a(MappingTrackSelector.C2436a aVar, int[][][] iArr, RendererConfiguration[] yVarArr, TrackSelection[] fVarArr, int i) {
        boolean z;
        if (i != 0) {
            boolean z2 = false;
            int i2 = 0;
            int i3 = -1;
            int i4 = -1;
            while (true) {
                if (i2 >= aVar.m20928a()) {
                    z = true;
                    break;
                }
                int a = aVar.m20927a(i2);
                TrackSelection fVar = fVarArr[i2];
                if ((a == 1 || a == 2) && fVar != null && m20994a(iArr[i2], aVar.m20922b(i2), fVar)) {
                    if (a == 1) {
                        if (i4 != -1) {
                            z = false;
                            break;
                        }
                        i4 = i2;
                    } else if (i3 != -1) {
                        z = false;
                        break;
                    } else {
                        i3 = i2;
                    }
                }
                i2++;
            }
            if (!(i4 == -1 || i3 == -1)) {
                z2 = true;
            }
            if (z && z2) {
                RendererConfiguration yVar = new RendererConfiguration(i);
                yVarArr[i4] = yVar;
                yVarArr[i3] = yVar;
            }
        }
    }

    /* renamed from: a */
    private static boolean m20994a(int[][] iArr, TrackGroupArray trackGroupArray, TrackSelection fVar) {
        if (fVar == null) {
            return false;
        }
        int a = trackGroupArray.m22209a(fVar.mo20902f());
        for (int i = 0; i < fVar.mo20901g(); i++) {
            if ((iArr[a][fVar.mo20907b(i)] & 32) != 32) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    protected static boolean m21010a(Format format) {
        return TextUtils.isEmpty(format.f13179A) || m21008a(format, C2061C.f13102ar);
    }

    /* renamed from: a */
    protected static boolean m21008a(Format format, @Nullable String str) {
        return str != null && TextUtils.equals(str, C2493ab.m20342b(format.f13179A));
    }

    /* renamed from: a */
    private static List<Integer> m21006a(TrackGroup trackGroup, int i, int i2, boolean z) {
        ArrayList arrayList = new ArrayList(trackGroup.f15751a);
        for (int i3 = 0; i3 < trackGroup.f15751a; i3++) {
            arrayList.add(Integer.valueOf(i3));
        }
        if (i == Integer.MAX_VALUE || i2 == Integer.MAX_VALUE) {
            return arrayList;
        }
        int i4 = Integer.MAX_VALUE;
        for (int i5 = 0; i5 < trackGroup.f15751a; i5++) {
            Format a = trackGroup.m22215a(i5);
            if (a.f13192m > 0 && a.f13193n > 0) {
                Point a2 = m20995a(z, i, i2, a.f13192m, a.f13193n);
                int i6 = a.f13192m * a.f13193n;
                if (a.f13192m >= ((int) (a2.x * f17590a)) && a.f13193n >= ((int) (a2.y * f17590a)) && i6 < i4) {
                    i4 = i6;
                }
            }
        }
        if (i4 != Integer.MAX_VALUE) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                int a3 = trackGroup.m22215a(((Integer) arrayList.get(size)).intValue()).m23796a();
                if (a3 == -1 || a3 > i4) {
                    arrayList.remove(size);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x000d, code lost:
        if (r1 != r3) goto L_0x0013;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Point m20995a(boolean r3, int r4, int r5, int r6, int r7) {
        /*
            if (r3 == 0) goto L_0x0010
            r3 = 1
            r0 = 0
            if (r6 <= r7) goto L_0x0008
            r1 = 1
            goto L_0x0009
        L_0x0008:
            r1 = 0
        L_0x0009:
            if (r4 <= r5) goto L_0x000c
            goto L_0x000d
        L_0x000c:
            r3 = 0
        L_0x000d:
            if (r1 == r3) goto L_0x0010
            goto L_0x0013
        L_0x0010:
            r2 = r5
            r5 = r4
            r4 = r2
        L_0x0013:
            int r3 = r6 * r4
            int r0 = r7 * r5
            if (r3 < r0) goto L_0x0023
            android.graphics.Point r3 = new android.graphics.Point
            int r4 = com.google.android.exoplayer2.util.C2493ab.m20390a(r0, r6)
            r3.<init>(r5, r4)
            return r3
        L_0x0023:
            android.graphics.Point r5 = new android.graphics.Point
            int r3 = com.google.android.exoplayer2.util.C2493ab.m20390a(r3, r7)
            r5.<init>(r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.m20995a(boolean, int, int, int, int):android.graphics.Point");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.trackselection.DefaultTrackSelector$b */
    /* loaded from: classes.dex */
    public static final class C2430b implements Comparable<C2430b> {

        /* renamed from: a */
        private final Parameters f17620a;

        /* renamed from: b */
        private final int f17621b;

        /* renamed from: c */
        private final int f17622c;

        /* renamed from: d */
        private final int f17623d;

        /* renamed from: e */
        private final int f17624e;

        /* renamed from: f */
        private final int f17625f;

        /* renamed from: g */
        private final int f17626g;

        public C2430b(Format format, Parameters parameters, int i) {
            this.f17620a = parameters;
            this.f17621b = DefaultTrackSelector.m20989b(i, false) ? 1 : 0;
            this.f17622c = DefaultTrackSelector.m21008a(format, parameters.f17596b) ? 1 : 0;
            this.f17623d = (format.f13205z & 1) == 0 ? 0 : 1;
            this.f17624e = format.f13200u;
            this.f17625f = format.f13201v;
            this.f17626g = format.f13183d;
        }

        /* renamed from: a */
        public int compareTo(C2430b bVar) {
            int i = this.f17621b;
            int i2 = bVar.f17621b;
            if (i != i2) {
                return DefaultTrackSelector.m20983c(i, i2);
            }
            int i3 = this.f17622c;
            int i4 = bVar.f17622c;
            if (i3 != i4) {
                return DefaultTrackSelector.m20983c(i3, i4);
            }
            int i5 = this.f17623d;
            int i6 = bVar.f17623d;
            if (i5 != i6) {
                return DefaultTrackSelector.m20983c(i5, i6);
            }
            if (this.f17620a.f17607m) {
                return DefaultTrackSelector.m20983c(bVar.f17626g, this.f17626g);
            }
            int i7 = 1;
            if (this.f17621b != 1) {
                i7 = -1;
            }
            int i8 = this.f17624e;
            int i9 = bVar.f17624e;
            if (i8 != i9) {
                return i7 * DefaultTrackSelector.m20983c(i8, i9);
            }
            int i10 = this.f17625f;
            int i11 = bVar.f17625f;
            return i10 != i11 ? i7 * DefaultTrackSelector.m20983c(i10, i11) : i7 * DefaultTrackSelector.m20983c(this.f17626g, bVar.f17626g);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2430b bVar = (C2430b) obj;
            return this.f17621b == bVar.f17621b && this.f17622c == bVar.f17622c && this.f17623d == bVar.f17623d && this.f17624e == bVar.f17624e && this.f17625f == bVar.f17625f && this.f17626g == bVar.f17626g;
        }

        public int hashCode() {
            return (((((((((this.f17621b * 31) + this.f17622c) * 31) + this.f17623d) * 31) + this.f17624e) * 31) + this.f17625f) * 31) + this.f17626g;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.trackselection.DefaultTrackSelector$a */
    /* loaded from: classes.dex */
    public static final class C2429a {

        /* renamed from: a */
        public final int f17617a;

        /* renamed from: b */
        public final int f17618b;
        @Nullable

        /* renamed from: c */
        public final String f17619c;

        public C2429a(int i, int i2, @Nullable String str) {
            this.f17617a = i;
            this.f17618b = i2;
            this.f17619c = str;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2429a aVar = (C2429a) obj;
            return this.f17617a == aVar.f17617a && this.f17618b == aVar.f17618b && TextUtils.equals(this.f17619c, aVar.f17619c);
        }

        public int hashCode() {
            int i = ((this.f17617a * 31) + this.f17618b) * 31;
            String str = this.f17619c;
            return i + (str != null ? str.hashCode() : 0);
        }
    }
}
