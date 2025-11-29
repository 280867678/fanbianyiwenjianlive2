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
import com.google.android.exoplayer2.C2423C;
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
import com.google.android.exoplayer2.util.C2855ab;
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
    private static final float f19616a = 0.98f;

    /* renamed from: b */
    private static final int[] f19617b = new int[0];

    /* renamed from: c */
    private static final int f19618c = 1000;
    @Nullable

    /* renamed from: d */
    private final TrackSelection.AbstractC2800a f19619d;

    /* renamed from: e */
    private final AtomicReference<Parameters> f19620e;

    /* renamed from: b */
    private static int m23576b(int i, int i2) {
        if (i == -1) {
            return i2 == -1 ? 0 : -1;
        }
        if (i2 == -1) {
            return 1;
        }
        return i - i2;
    }

    /* renamed from: b */
    protected static boolean m23574b(int i, boolean z) {
        int i2 = i & 7;
        return i2 == 4 || (z && i2 == 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static int m23568c(int i, int i2) {
        if (i > i2) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    /* renamed from: com.google.android.exoplayer2.trackselection.DefaultTrackSelector$c */
    /* loaded from: classes.dex */
    public static final class C2793c {

        /* renamed from: a */
        private final SparseArray<Map<TrackGroupArray, SelectionOverride>> f19653a;

        /* renamed from: b */
        private final SparseBooleanArray f19654b;
        @Nullable

        /* renamed from: c */
        private String f19655c;
        @Nullable

        /* renamed from: d */
        private String f19656d;

        /* renamed from: e */
        private boolean f19657e;

        /* renamed from: f */
        private int f19658f;

        /* renamed from: g */
        private boolean f19659g;

        /* renamed from: h */
        private boolean f19660h;

        /* renamed from: i */
        private boolean f19661i;

        /* renamed from: j */
        private int f19662j;

        /* renamed from: k */
        private int f19663k;

        /* renamed from: l */
        private int f19664l;

        /* renamed from: m */
        private boolean f19665m;

        /* renamed from: n */
        private boolean f19666n;

        /* renamed from: o */
        private int f19667o;

        /* renamed from: p */
        private int f19668p;

        /* renamed from: q */
        private boolean f19669q;

        /* renamed from: r */
        private int f19670r;

        public C2793c() {
            this(Parameters.f19621a);
        }

        private C2793c(Parameters parameters) {
            this.f19653a = m23540a(parameters.f19638r);
            this.f19654b = parameters.f19639s.clone();
            this.f19655c = parameters.f19622b;
            this.f19656d = parameters.f19623c;
            this.f19657e = parameters.f19624d;
            this.f19658f = parameters.f19625e;
            this.f19659g = parameters.f19633m;
            this.f19660h = parameters.f19634n;
            this.f19661i = parameters.f19635o;
            this.f19662j = parameters.f19626f;
            this.f19663k = parameters.f19627g;
            this.f19664l = parameters.f19628h;
            this.f19665m = parameters.f19629i;
            this.f19666n = parameters.f19636p;
            this.f19667o = parameters.f19630j;
            this.f19668p = parameters.f19631k;
            this.f19669q = parameters.f19632l;
            this.f19670r = parameters.f19637q;
        }

        /* renamed from: a */
        public C2793c m23539a(String str) {
            this.f19655c = str;
            return this;
        }

        /* renamed from: b */
        public C2793c m23535b(String str) {
            this.f19656d = str;
            return this;
        }

        /* renamed from: a */
        public C2793c m23538a(boolean z) {
            this.f19657e = z;
            return this;
        }

        /* renamed from: a */
        public C2793c m23547a(int i) {
            this.f19658f = i;
            return this;
        }

        /* renamed from: b */
        public C2793c m23534b(boolean z) {
            this.f19659g = z;
            return this;
        }

        /* renamed from: c */
        public C2793c m23531c(boolean z) {
            this.f19660h = z;
            return this;
        }

        /* renamed from: d */
        public C2793c m23528d(boolean z) {
            this.f19661i = z;
            return this;
        }

        /* renamed from: a */
        public C2793c m23548a() {
            return m23546a(1279, 719);
        }

        /* renamed from: b */
        public C2793c m23537b() {
            return m23546a(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }

        /* renamed from: a */
        public C2793c m23546a(int i, int i2) {
            this.f19662j = i;
            this.f19663k = i2;
            return this;
        }

        /* renamed from: b */
        public C2793c m23536b(int i) {
            this.f19664l = i;
            return this;
        }

        /* renamed from: e */
        public C2793c m23526e(boolean z) {
            this.f19665m = z;
            return this;
        }

        /* renamed from: f */
        public C2793c m23525f(boolean z) {
            this.f19666n = z;
            return this;
        }

        /* renamed from: a */
        public C2793c m23541a(Context context, boolean z) {
            Point a = C2855ab.m22968a(context);
            return m23545a(a.x, a.y, z);
        }

        /* renamed from: c */
        public C2793c m23533c() {
            return m23545a(Integer.MAX_VALUE, Integer.MAX_VALUE, true);
        }

        /* renamed from: a */
        public C2793c m23545a(int i, int i2, boolean z) {
            this.f19667o = i;
            this.f19668p = i2;
            this.f19669q = z;
            return this;
        }

        /* renamed from: a */
        public final C2793c m23542a(int i, boolean z) {
            if (this.f19654b.get(i) == z) {
                return this;
            }
            if (z) {
                this.f19654b.put(i, true);
            } else {
                this.f19654b.delete(i);
            }
            return this;
        }

        /* renamed from: a */
        public final C2793c m23543a(int i, TrackGroupArray trackGroupArray, SelectionOverride selectionOverride) {
            Map<TrackGroupArray, SelectionOverride> map = this.f19653a.get(i);
            if (map == null) {
                map = new HashMap<>();
                this.f19653a.put(i, map);
            }
            if (map.containsKey(trackGroupArray) && C2855ab.m22955a(map.get(trackGroupArray), selectionOverride)) {
                return this;
            }
            map.put(trackGroupArray, selectionOverride);
            return this;
        }

        /* renamed from: a */
        public final C2793c m23544a(int i, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.f19653a.get(i);
            if (map == null || !map.containsKey(trackGroupArray)) {
                return this;
            }
            map.remove(trackGroupArray);
            if (map.isEmpty()) {
                this.f19653a.remove(i);
            }
            return this;
        }

        /* renamed from: c */
        public final C2793c m23532c(int i) {
            Map<TrackGroupArray, SelectionOverride> map = this.f19653a.get(i);
            if (map == null || map.isEmpty()) {
                return this;
            }
            this.f19653a.remove(i);
            return this;
        }

        /* renamed from: d */
        public final C2793c m23530d() {
            if (this.f19653a.size() == 0) {
                return this;
            }
            this.f19653a.clear();
            return this;
        }

        /* renamed from: d */
        public C2793c m23529d(int i) {
            if (this.f19670r == i) {
                return this;
            }
            this.f19670r = i;
            return this;
        }

        /* renamed from: e */
        public Parameters m23527e() {
            return new Parameters(this.f19653a, this.f19654b, this.f19655c, this.f19656d, this.f19657e, this.f19658f, this.f19659g, this.f19660h, this.f19661i, this.f19662j, this.f19663k, this.f19664l, this.f19665m, this.f19666n, this.f19667o, this.f19668p, this.f19669q, this.f19670r);
        }

        /* renamed from: a */
        private static SparseArray<Map<TrackGroupArray, SelectionOverride>> m23540a(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray) {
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
        public final String f19622b;
        @Nullable

        /* renamed from: c */
        public final String f19623c;

        /* renamed from: d */
        public final boolean f19624d;

        /* renamed from: e */
        public final int f19625e;

        /* renamed from: f */
        public final int f19626f;

        /* renamed from: g */
        public final int f19627g;

        /* renamed from: h */
        public final int f19628h;

        /* renamed from: i */
        public final boolean f19629i;

        /* renamed from: j */
        public final int f19630j;

        /* renamed from: k */
        public final int f19631k;

        /* renamed from: l */
        public final boolean f19632l;

        /* renamed from: m */
        public final boolean f19633m;

        /* renamed from: n */
        public final boolean f19634n;

        /* renamed from: o */
        public final boolean f19635o;

        /* renamed from: p */
        public final boolean f19636p;

        /* renamed from: q */
        public final int f19637q;

        /* renamed from: r */
        private final SparseArray<Map<TrackGroupArray, SelectionOverride>> f19638r;

        /* renamed from: s */
        private final SparseBooleanArray f19639s;

        /* renamed from: a */
        public static final Parameters f19621a = new Parameters();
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
            this.f19638r = sparseArray;
            this.f19639s = sparseBooleanArray;
            this.f19622b = C2855ab.m22927b(str);
            this.f19623c = C2855ab.m22927b(str2);
            this.f19624d = z;
            this.f19625e = i;
            this.f19633m = z2;
            this.f19634n = z3;
            this.f19635o = z4;
            this.f19626f = i2;
            this.f19627g = i3;
            this.f19628h = i4;
            this.f19629i = z5;
            this.f19636p = z6;
            this.f19630j = i5;
            this.f19631k = i6;
            this.f19632l = z7;
            this.f19637q = i7;
        }

        Parameters(Parcel parcel) {
            this.f19638r = m23562a(parcel);
            this.f19639s = parcel.readSparseBooleanArray();
            this.f19622b = parcel.readString();
            this.f19623c = parcel.readString();
            this.f19624d = C2855ab.m22962a(parcel);
            this.f19625e = parcel.readInt();
            this.f19633m = C2855ab.m22962a(parcel);
            this.f19634n = C2855ab.m22962a(parcel);
            this.f19635o = C2855ab.m22962a(parcel);
            this.f19626f = parcel.readInt();
            this.f19627g = parcel.readInt();
            this.f19628h = parcel.readInt();
            this.f19629i = C2855ab.m22962a(parcel);
            this.f19636p = C2855ab.m22962a(parcel);
            this.f19630j = parcel.readInt();
            this.f19631k = parcel.readInt();
            this.f19632l = C2855ab.m22962a(parcel);
            this.f19637q = parcel.readInt();
        }

        /* renamed from: a */
        public final boolean m23564a(int i) {
            return this.f19639s.get(i);
        }

        /* renamed from: a */
        public final boolean m23563a(int i, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.f19638r.get(i);
            return map != null && map.containsKey(trackGroupArray);
        }

        @Nullable
        /* renamed from: b */
        public final SelectionOverride m23556b(int i, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.f19638r.get(i);
            if (map != null) {
                return map.get(trackGroupArray);
            }
            return null;
        }

        /* renamed from: a */
        public C2793c m23565a() {
            return new C2793c(this);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Parameters parameters = (Parameters) obj;
            return this.f19624d == parameters.f19624d && this.f19625e == parameters.f19625e && this.f19633m == parameters.f19633m && this.f19634n == parameters.f19634n && this.f19635o == parameters.f19635o && this.f19626f == parameters.f19626f && this.f19627g == parameters.f19627g && this.f19629i == parameters.f19629i && this.f19636p == parameters.f19636p && this.f19632l == parameters.f19632l && this.f19630j == parameters.f19630j && this.f19631k == parameters.f19631k && this.f19628h == parameters.f19628h && this.f19637q == parameters.f19637q && TextUtils.equals(this.f19622b, parameters.f19622b) && TextUtils.equals(this.f19623c, parameters.f19623c) && m23559a(this.f19639s, parameters.f19639s) && m23560a(this.f19638r, parameters.f19638r);
        }

        public int hashCode() {
            int i = (((((((((((((((((((((((((((this.f19624d ? 1 : 0) * 31) + this.f19625e) * 31) + (this.f19633m ? 1 : 0)) * 31) + (this.f19634n ? 1 : 0)) * 31) + (this.f19635o ? 1 : 0)) * 31) + this.f19626f) * 31) + this.f19627g) * 31) + (this.f19629i ? 1 : 0)) * 31) + (this.f19636p ? 1 : 0)) * 31) + (this.f19632l ? 1 : 0)) * 31) + this.f19630j) * 31) + this.f19631k) * 31) + this.f19628h) * 31) + this.f19637q) * 31;
            String str = this.f19622b;
            int i2 = 0;
            int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f19623c;
            if (str2 != null) {
                i2 = str2.hashCode();
            }
            return hashCode + i2;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            m23561a(parcel, this.f19638r);
            parcel.writeSparseBooleanArray(this.f19639s);
            parcel.writeString(this.f19622b);
            parcel.writeString(this.f19623c);
            C2855ab.m22961a(parcel, this.f19624d);
            parcel.writeInt(this.f19625e);
            C2855ab.m22961a(parcel, this.f19633m);
            C2855ab.m22961a(parcel, this.f19634n);
            C2855ab.m22961a(parcel, this.f19635o);
            parcel.writeInt(this.f19626f);
            parcel.writeInt(this.f19627g);
            parcel.writeInt(this.f19628h);
            C2855ab.m22961a(parcel, this.f19629i);
            C2855ab.m22961a(parcel, this.f19636p);
            parcel.writeInt(this.f19630j);
            parcel.writeInt(this.f19631k);
            C2855ab.m22961a(parcel, this.f19632l);
            parcel.writeInt(this.f19637q);
        }

        /* renamed from: a */
        private static SparseArray<Map<TrackGroupArray, SelectionOverride>> m23562a(Parcel parcel) {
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
        private static void m23561a(Parcel parcel, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray) {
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
        private static boolean m23559a(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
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
        private static boolean m23560a(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (indexOfKey < 0 || !m23557a(sparseArray.valueAt(i), sparseArray2.valueAt(indexOfKey))) {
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
        private static boolean m23557a(java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride> r4, java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride> r5) {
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
                boolean r0 = com.google.android.exoplayer2.util.C2855ab.m22955a(r0, r1)
                if (r0 != 0) goto L_0x0014
            L_0x003a:
                return r2
            L_0x003b:
                r4 = 1
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.m23557a(java.util.Map, java.util.Map):boolean");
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
        public final int f19640a;

        /* renamed from: b */
        public final int[] f19641b;

        /* renamed from: c */
        public final int f19642c;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SelectionOverride(int i, int... iArr) {
            this.f19640a = i;
            this.f19641b = Arrays.copyOf(iArr, iArr.length);
            this.f19642c = iArr.length;
            Arrays.sort(this.f19641b);
        }

        SelectionOverride(Parcel parcel) {
            this.f19640a = parcel.readInt();
            this.f19642c = parcel.readByte();
            this.f19641b = new int[this.f19642c];
            parcel.readIntArray(this.f19641b);
        }

        /* renamed from: a */
        public boolean m23552a(int i) {
            for (int i2 : this.f19641b) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f19640a * 31) + Arrays.hashCode(this.f19641b);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            SelectionOverride selectionOverride = (SelectionOverride) obj;
            return this.f19640a == selectionOverride.f19640a && Arrays.equals(this.f19641b, selectionOverride.f19641b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f19640a);
            parcel.writeInt(this.f19641b.length);
            parcel.writeIntArray(this.f19641b);
        }
    }

    public DefaultTrackSelector() {
        this((TrackSelection.AbstractC2800a) null);
    }

    public DefaultTrackSelector(BandwidthMeter cVar) {
        this(new AdaptiveTrackSelection.C2794a(cVar));
    }

    public DefaultTrackSelector(@Nullable TrackSelection.AbstractC2800a aVar) {
        this.f19619d = aVar;
        this.f19620e = new AtomicReference<>(Parameters.f19621a);
    }

    /* renamed from: a */
    public void m23584a(Parameters parameters) {
        Assertions.m22991a(parameters);
        if (!this.f19620e.getAndSet(parameters).equals(parameters)) {
            m23477e();
        }
    }

    /* renamed from: a */
    public void m23583a(C2793c cVar) {
        m23584a(cVar.m23527e());
    }

    /* renamed from: a */
    public Parameters m23602a() {
        return this.f19620e.get();
    }

    /* renamed from: b */
    public C2793c m23578b() {
        return m23602a().m23565a();
    }

    @Deprecated
    /* renamed from: a */
    public final void m23596a(int i, boolean z) {
        m23583a(m23578b().m23542a(i, z));
    }

    @Deprecated
    /* renamed from: a */
    public final boolean m23601a(int i) {
        return m23602a().m23564a(i);
    }

    @Deprecated
    /* renamed from: a */
    public final void m23598a(int i, TrackGroupArray trackGroupArray, SelectionOverride selectionOverride) {
        m23583a(m23578b().m23543a(i, trackGroupArray, selectionOverride));
    }

    @Deprecated
    /* renamed from: a */
    public final boolean m23599a(int i, TrackGroupArray trackGroupArray) {
        return m23602a().m23563a(i, trackGroupArray);
    }

    @Nullable
    @Deprecated
    /* renamed from: b */
    public final SelectionOverride m23575b(int i, TrackGroupArray trackGroupArray) {
        return m23602a().m23556b(i, trackGroupArray);
    }

    @Deprecated
    /* renamed from: c */
    public final void m23567c(int i, TrackGroupArray trackGroupArray) {
        m23583a(m23578b().m23544a(i, trackGroupArray));
    }

    @Deprecated
    /* renamed from: b */
    public final void m23577b(int i) {
        m23583a(m23578b().m23532c(i));
    }

    @Deprecated
    /* renamed from: c */
    public final void m23570c() {
        m23583a(m23578b().m23530d());
    }

    @Deprecated
    /* renamed from: c */
    public void m23569c(int i) {
        m23583a(m23578b().m23529d(i));
    }

    @Override // com.google.android.exoplayer2.trackselection.MappingTrackSelector
    /* renamed from: a */
    protected final Pair<RendererConfiguration[], TrackSelection[]> mo23518a(MappingTrackSelector.C2798a aVar, int[][][] iArr, int[] iArr2) throws ExoPlaybackException {
        Parameters parameters = this.f19620e.get();
        int a = aVar.m23513a();
        TrackSelection[] a2 = m23582a(aVar, iArr, iArr2, parameters);
        for (int i = 0; i < a; i++) {
            if (parameters.m23564a(i)) {
                a2[i] = null;
            } else {
                TrackGroupArray b = aVar.m23507b(i);
                if (parameters.m23563a(i, b)) {
                    SelectionOverride b2 = parameters.m23556b(i, b);
                    if (b2 == null) {
                        a2[i] = null;
                    } else if (b2.f19642c == 1) {
                        a2[i] = new FixedTrackSelection(b.m24795a(b2.f19640a), b2.f19641b[0]);
                    } else {
                        a2[i] = ((TrackSelection.AbstractC2800a) Assertions.m22991a(this.f19619d)).mo23483b(b.m24795a(b2.f19640a), b2.f19641b);
                    }
                }
            }
        }
        RendererConfiguration[] yVarArr = new RendererConfiguration[a];
        for (int i2 = 0; i2 < a; i2++) {
            yVarArr[i2] = !parameters.m23564a(i2) && (aVar.m23512a(i2) == 5 || a2[i2] != null) ? RendererConfiguration.f20695a : null;
        }
        m23581a(aVar, iArr, yVarArr, a2, parameters.f19637q);
        return Pair.create(yVarArr, a2);
    }

    /* renamed from: a */
    protected TrackSelection[] m23582a(MappingTrackSelector.C2798a aVar, int[][][] iArr, int[] iArr2, Parameters parameters) throws ExoPlaybackException {
        int a = aVar.m23513a();
        TrackSelection[] fVarArr = new TrackSelection[a];
        boolean z = false;
        int i = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i >= a) {
                break;
            }
            if (2 == aVar.m23512a(i)) {
                if (!z) {
                    fVarArr[i] = m23586a(aVar.m23507b(i), iArr[i], iArr2[i], parameters, this.f19619d);
                    z = fVarArr[i] != null;
                }
                if (aVar.m23507b(i).f17781b <= 0) {
                    z3 = false;
                }
                z2 |= z3;
            }
            i++;
        }
        boolean z4 = false;
        boolean z5 = false;
        for (int i2 = 0; i2 < a; i2++) {
            int a2 = aVar.m23512a(i2);
            switch (a2) {
                case 1:
                    if (!z4) {
                        fVarArr[i2] = m23572b(aVar.m23507b(i2), iArr[i2], iArr2[i2], parameters, z2 ? null : this.f19619d);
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
                        fVarArr[i2] = m23585a(aVar.m23507b(i2), iArr[i2], parameters);
                        z5 = fVarArr[i2] != null;
                        break;
                    } else {
                        break;
                    }
                default:
                    fVarArr[i2] = m23597a(a2, aVar.m23507b(i2), iArr[i2], parameters);
                    break;
            }
        }
        return fVarArr;
    }

    @Nullable
    /* renamed from: a */
    protected TrackSelection m23586a(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, @Nullable TrackSelection.AbstractC2800a aVar) throws ExoPlaybackException {
        TrackSelection c = (parameters.f19633m || aVar == null) ? null : m23566c(trackGroupArray, iArr, i, parameters, aVar);
        return c == null ? m23571b(trackGroupArray, iArr, parameters) : c;
    }

    @Nullable
    /* renamed from: c */
    private static TrackSelection m23566c(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, TrackSelection.AbstractC2800a aVar) throws ExoPlaybackException {
        int i2 = parameters.f19635o ? 24 : 16;
        boolean z = parameters.f19634n && (i & i2) != 0;
        for (int i3 = 0; i3 < trackGroupArray.f17781b; i3++) {
            TrackGroup a = trackGroupArray.m24795a(i3);
            int[] a2 = m23587a(a, iArr[i3], z, i2, parameters.f19626f, parameters.f19627g, parameters.f19628h, parameters.f19630j, parameters.f19631k, parameters.f19632l);
            if (a2.length > 0) {
                return ((TrackSelection.AbstractC2800a) Assertions.m22991a(aVar)).mo23483b(a, a2);
            }
        }
        return null;
    }

    /* renamed from: a */
    private static int[] m23587a(TrackGroup trackGroup, int[] iArr, boolean z, int i, int i2, int i3, int i4, int i5, int i6, boolean z2) {
        String str;
        int a;
        if (trackGroup.f17777a < 2) {
            return f19617b;
        }
        List<Integer> a2 = m23591a(trackGroup, i5, i6, z2);
        if (a2.size() < 2) {
            return f19617b;
        }
        if (!z) {
            HashSet hashSet = new HashSet();
            String str2 = null;
            int i7 = 0;
            for (int i8 = 0; i8 < a2.size(); i8++) {
                String str3 = trackGroup.m24800a(a2.get(i8).intValue()).f15213h;
                if (hashSet.add(str3) && (a = m23590a(trackGroup, iArr, i, str3, i2, i3, i4, a2)) > i7) {
                    i7 = a;
                    str2 = str3;
                }
            }
            str = str2;
        } else {
            str = null;
        }
        m23573b(trackGroup, iArr, i, str, i2, i3, i4, a2);
        return a2.size() < 2 ? f19617b : C2855ab.m22948a(a2);
    }

    /* renamed from: a */
    private static int m23590a(TrackGroup trackGroup, int[] iArr, int i, @Nullable String str, int i2, int i3, int i4, List<Integer> list) {
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            int intValue = list.get(i6).intValue();
            if (m23592a(trackGroup.m24800a(intValue), str, iArr[intValue], i, i2, i3, i4)) {
                i5++;
            }
        }
        return i5;
    }

    /* renamed from: b */
    private static void m23573b(TrackGroup trackGroup, int[] iArr, int i, @Nullable String str, int i2, int i3, int i4, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int intValue = list.get(size).intValue();
            if (!m23592a(trackGroup.m24800a(intValue), str, iArr[intValue], i, i2, i3, i4)) {
                list.remove(size);
            }
        }
    }

    /* renamed from: a */
    private static boolean m23592a(Format format, @Nullable String str, int i, int i2, int i3, int i4, int i5) {
        if (!m23574b(i, false) || (i & i2) == 0) {
            return false;
        }
        if (str != null && !C2855ab.m22955a((Object) format.f15213h, (Object) str)) {
            return false;
        }
        if (format.f15218m != -1 && format.f15218m > i3) {
            return false;
        }
        if (format.f15219n == -1 || format.f15219n <= i4) {
            return format.f15209d == -1 || format.f15209d <= i5;
        }
        return false;
    }

    @Nullable
    /* renamed from: b */
    private static TrackSelection m23571b(TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) {
        int i;
        TrackGroupArray trackGroupArray2 = trackGroupArray;
        int i2 = -1;
        int i3 = 0;
        TrackGroup trackGroup = null;
        int i4 = 0;
        int i5 = 0;
        int i6 = -1;
        int i7 = -1;
        while (i3 < trackGroupArray2.f17781b) {
            TrackGroup a = trackGroupArray2.m24795a(i3);
            List<Integer> a2 = m23591a(a, parameters.f19630j, parameters.f19631k, parameters.f19632l);
            int[] iArr2 = iArr[i3];
            int i8 = i4;
            TrackGroup trackGroup2 = trackGroup;
            int i9 = 0;
            while (i9 < a.f17777a) {
                if (m23574b(iArr2[i9], parameters.f19636p)) {
                    Format a3 = a.m24800a(i9);
                    boolean z = a2.contains(Integer.valueOf(i9)) && (a3.f15218m == i2 || a3.f15218m <= parameters.f19626f) && ((a3.f15219n == i2 || a3.f15219n <= parameters.f19627g) && (a3.f15209d == i2 || a3.f15209d <= parameters.f19628h));
                    if (z || parameters.f19629i) {
                        int i10 = z ? 2 : 1;
                        boolean b = m23574b(iArr2[i9], false);
                        if (b) {
                            i10 += 1000;
                        }
                        boolean z2 = i10 > i5;
                        if (i10 == i5) {
                            if (parameters.f19633m) {
                                z2 = m23576b(a3.f15209d, i7) < 0;
                            } else {
                                int a4 = a3.m26381a();
                                if (a4 != i6) {
                                    i = m23576b(a4, i6);
                                } else {
                                    i = m23576b(a3.f15209d, i7);
                                }
                                z2 = !b || !z ? i < 0 : i > 0;
                            }
                        }
                        if (z2) {
                            i7 = a3.f15209d;
                            i6 = a3.m26381a();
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
    protected TrackSelection m23572b(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, @Nullable TrackSelection.AbstractC2800a aVar) throws ExoPlaybackException {
        C2792b bVar = null;
        int i2 = 0;
        int i3 = -1;
        int i4 = -1;
        while (i2 < trackGroupArray.f17781b) {
            TrackGroup a = trackGroupArray.m24795a(i2);
            int[] iArr2 = iArr[i2];
            int i5 = i4;
            int i6 = i3;
            for (int i7 = 0; i7 < a.f17777a; i7++) {
                if (m23574b(iArr2[i7], parameters.f19636p)) {
                    C2792b bVar2 = new C2792b(a.m24800a(i7), parameters, iArr2[i7]);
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
        TrackGroup a2 = trackGroupArray.m24795a(i3);
        if (!parameters.f19633m && aVar != null) {
            int[] a3 = m23588a(a2, iArr[i3], parameters.f19634n);
            if (a3.length > 0) {
                return aVar.mo23483b(a2, a3);
            }
        }
        return new FixedTrackSelection(a2, i4);
    }

    /* renamed from: a */
    private static int[] m23588a(TrackGroup trackGroup, int[] iArr, boolean z) {
        int a;
        HashSet hashSet = new HashSet();
        C2791a aVar = null;
        int i = 0;
        for (int i2 = 0; i2 < trackGroup.f17777a; i2++) {
            Format a2 = trackGroup.m24800a(i2);
            C2791a aVar2 = new C2791a(a2.f15226u, a2.f15227v, z ? null : a2.f15213h);
            if (hashSet.add(aVar2) && (a = m23589a(trackGroup, iArr, aVar2)) > i) {
                i = a;
                aVar = aVar2;
            }
        }
        if (i <= 1) {
            return f19617b;
        }
        int[] iArr2 = new int[i];
        int i3 = 0;
        for (int i4 = 0; i4 < trackGroup.f17777a; i4++) {
            if (m23594a(trackGroup.m24800a(i4), iArr[i4], (C2791a) Assertions.m22991a(aVar))) {
                i3++;
                iArr2[i3] = i4;
            }
        }
        return iArr2;
    }

    /* renamed from: a */
    private static int m23589a(TrackGroup trackGroup, int[] iArr, C2791a aVar) {
        int i = 0;
        for (int i2 = 0; i2 < trackGroup.f17777a; i2++) {
            if (m23594a(trackGroup.m24800a(i2), iArr[i2], aVar)) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: a */
    private static boolean m23594a(Format format, int i, C2791a aVar) {
        if (m23574b(i, false) && format.f15226u == aVar.f19643a && format.f15227v == aVar.f19644b) {
            return aVar.f19645c == null || TextUtils.equals(aVar.f19645c, format.f15213h);
        }
        return false;
    }

    @Nullable
    /* renamed from: a */
    protected TrackSelection m23585a(TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) throws ExoPlaybackException {
        int i = 0;
        TrackGroup trackGroup = null;
        int i2 = 0;
        int i3 = 0;
        while (i < trackGroupArray.f17781b) {
            TrackGroup a = trackGroupArray.m24795a(i);
            int[] iArr2 = iArr[i];
            int i4 = i2;
            TrackGroup trackGroup2 = trackGroup;
            for (int i5 = 0; i5 < a.f17777a; i5++) {
                if (m23574b(iArr2[i5], parameters.f19636p)) {
                    Format a2 = a.m24800a(i5);
                    int i6 = a2.f15231z & (~parameters.f19625e);
                    int i7 = 1;
                    boolean z = (i6 & 1) != 0;
                    boolean z2 = (i6 & 2) != 0;
                    boolean a3 = m23593a(a2, parameters.f19623c);
                    if (a3 || (parameters.f19624d && m23595a(a2))) {
                        i7 = (z ? 8 : !z2 ? 6 : 4) + (a3 ? 1 : 0);
                    } else if (z) {
                        i7 = 3;
                    } else if (z2) {
                        if (m23593a(a2, parameters.f19622b)) {
                            i7 = 2;
                        }
                    }
                    if (m23574b(iArr2[i5], false)) {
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
    protected TrackSelection m23597a(int i, TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) throws ExoPlaybackException {
        TrackGroup trackGroup = null;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < trackGroupArray.f17781b) {
            TrackGroup a = trackGroupArray.m24795a(i2);
            int[] iArr2 = iArr[i2];
            int i5 = i3;
            TrackGroup trackGroup2 = trackGroup;
            for (int i6 = 0; i6 < a.f17777a; i6++) {
                if (m23574b(iArr2[i6], parameters.f19636p)) {
                    int i7 = 1;
                    if ((a.m24800a(i6).f15231z & 1) != 0) {
                        i7 = 2;
                    }
                    if (m23574b(iArr2[i6], false)) {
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
    private static void m23581a(MappingTrackSelector.C2798a aVar, int[][][] iArr, RendererConfiguration[] yVarArr, TrackSelection[] fVarArr, int i) {
        boolean z;
        if (i != 0) {
            boolean z2 = false;
            int i2 = 0;
            int i3 = -1;
            int i4 = -1;
            while (true) {
                if (i2 >= aVar.m23513a()) {
                    z = true;
                    break;
                }
                int a = aVar.m23512a(i2);
                TrackSelection fVar = fVarArr[i2];
                if ((a == 1 || a == 2) && fVar != null && m23579a(iArr[i2], aVar.m23507b(i2), fVar)) {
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
    private static boolean m23579a(int[][] iArr, TrackGroupArray trackGroupArray, TrackSelection fVar) {
        if (fVar == null) {
            return false;
        }
        int a = trackGroupArray.m24794a(fVar.mo23487f());
        for (int i = 0; i < fVar.mo23486g(); i++) {
            if ((iArr[a][fVar.mo23492b(i)] & 32) != 32) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    protected static boolean m23595a(Format format) {
        return TextUtils.isEmpty(format.f15205A) || m23593a(format, C2423C.f15128ar);
    }

    /* renamed from: a */
    protected static boolean m23593a(Format format, @Nullable String str) {
        return str != null && TextUtils.equals(str, C2855ab.m22927b(format.f15205A));
    }

    /* renamed from: a */
    private static List<Integer> m23591a(TrackGroup trackGroup, int i, int i2, boolean z) {
        ArrayList arrayList = new ArrayList(trackGroup.f17777a);
        for (int i3 = 0; i3 < trackGroup.f17777a; i3++) {
            arrayList.add(Integer.valueOf(i3));
        }
        if (i == Integer.MAX_VALUE || i2 == Integer.MAX_VALUE) {
            return arrayList;
        }
        int i4 = Integer.MAX_VALUE;
        for (int i5 = 0; i5 < trackGroup.f17777a; i5++) {
            Format a = trackGroup.m24800a(i5);
            if (a.f15218m > 0 && a.f15219n > 0) {
                Point a2 = m23580a(z, i, i2, a.f15218m, a.f15219n);
                int i6 = a.f15218m * a.f15219n;
                if (a.f15218m >= ((int) (a2.x * f19616a)) && a.f15219n >= ((int) (a2.y * f19616a)) && i6 < i4) {
                    i4 = i6;
                }
            }
        }
        if (i4 != Integer.MAX_VALUE) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                int a3 = trackGroup.m24800a(((Integer) arrayList.get(size)).intValue()).m26381a();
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
    private static android.graphics.Point m23580a(boolean r3, int r4, int r5, int r6, int r7) {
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
            int r4 = com.google.android.exoplayer2.util.C2855ab.m22975a(r0, r6)
            r3.<init>(r5, r4)
            return r3
        L_0x0023:
            android.graphics.Point r5 = new android.graphics.Point
            int r3 = com.google.android.exoplayer2.util.C2855ab.m22975a(r3, r7)
            r5.<init>(r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.m23580a(boolean, int, int, int, int):android.graphics.Point");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.trackselection.DefaultTrackSelector$b */
    /* loaded from: classes.dex */
    public static final class C2792b implements Comparable<C2792b> {

        /* renamed from: a */
        private final Parameters f19646a;

        /* renamed from: b */
        private final int f19647b;

        /* renamed from: c */
        private final int f19648c;

        /* renamed from: d */
        private final int f19649d;

        /* renamed from: e */
        private final int f19650e;

        /* renamed from: f */
        private final int f19651f;

        /* renamed from: g */
        private final int f19652g;

        public C2792b(Format format, Parameters parameters, int i) {
            this.f19646a = parameters;
            this.f19647b = DefaultTrackSelector.m23574b(i, false) ? 1 : 0;
            this.f19648c = DefaultTrackSelector.m23593a(format, parameters.f19622b) ? 1 : 0;
            this.f19649d = (format.f15231z & 1) == 0 ? 0 : 1;
            this.f19650e = format.f15226u;
            this.f19651f = format.f15227v;
            this.f19652g = format.f15209d;
        }

        /* renamed from: a */
        public int compareTo(C2792b bVar) {
            int i = this.f19647b;
            int i2 = bVar.f19647b;
            if (i != i2) {
                return DefaultTrackSelector.m23568c(i, i2);
            }
            int i3 = this.f19648c;
            int i4 = bVar.f19648c;
            if (i3 != i4) {
                return DefaultTrackSelector.m23568c(i3, i4);
            }
            int i5 = this.f19649d;
            int i6 = bVar.f19649d;
            if (i5 != i6) {
                return DefaultTrackSelector.m23568c(i5, i6);
            }
            if (this.f19646a.f19633m) {
                return DefaultTrackSelector.m23568c(bVar.f19652g, this.f19652g);
            }
            int i7 = 1;
            if (this.f19647b != 1) {
                i7 = -1;
            }
            int i8 = this.f19650e;
            int i9 = bVar.f19650e;
            if (i8 != i9) {
                return i7 * DefaultTrackSelector.m23568c(i8, i9);
            }
            int i10 = this.f19651f;
            int i11 = bVar.f19651f;
            return i10 != i11 ? i7 * DefaultTrackSelector.m23568c(i10, i11) : i7 * DefaultTrackSelector.m23568c(this.f19652g, bVar.f19652g);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2792b bVar = (C2792b) obj;
            return this.f19647b == bVar.f19647b && this.f19648c == bVar.f19648c && this.f19649d == bVar.f19649d && this.f19650e == bVar.f19650e && this.f19651f == bVar.f19651f && this.f19652g == bVar.f19652g;
        }

        public int hashCode() {
            return (((((((((this.f19647b * 31) + this.f19648c) * 31) + this.f19649d) * 31) + this.f19650e) * 31) + this.f19651f) * 31) + this.f19652g;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.trackselection.DefaultTrackSelector$a */
    /* loaded from: classes.dex */
    public static final class C2791a {

        /* renamed from: a */
        public final int f19643a;

        /* renamed from: b */
        public final int f19644b;
        @Nullable

        /* renamed from: c */
        public final String f19645c;

        public C2791a(int i, int i2, @Nullable String str) {
            this.f19643a = i;
            this.f19644b = i2;
            this.f19645c = str;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2791a aVar = (C2791a) obj;
            return this.f19643a == aVar.f19643a && this.f19644b == aVar.f19644b && TextUtils.equals(this.f19645c, aVar.f19645c);
        }

        public int hashCode() {
            int i = ((this.f19643a * 31) + this.f19644b) * 31;
            String str = this.f19645c;
            return i + (str != null ? str.hashCode() : 0);
        }
    }
}
