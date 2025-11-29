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
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.a;
import com.google.android.exoplayer2.trackselection.d;
import com.google.android.exoplayer2.trackselection.f;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public class DefaultTrackSelector extends com.google.android.exoplayer2.trackselection.d {
    private static final float e = 0.98f;
    private static final int[] f = new int[0];
    private static final int g = 1000;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final f.a f5439c;

    /* renamed from: d  reason: collision with root package name */
    private final AtomicReference<Parameters> f5440d;

    /* loaded from: classes.dex */
    public static final class Parameters implements Parcelable {
        public final boolean A0;
        public final boolean B0;
        public final boolean C0;
        public final boolean D0;
        public final boolean E0;
        public final int F0;
        private final SparseArray<Map<TrackGroupArray, SelectionOverride>> o0;
        private final SparseBooleanArray p0;
        @Nullable
        public final String q0;
        @Nullable
        public final String r0;
        public final boolean s0;
        public final int t0;
        public final int u0;
        public final int v0;
        public final int w0;
        public final boolean x0;
        public final int y0;
        public final int z0;
        public static final Parameters G0 = new Parameters();
        public static final Parcelable.Creator<Parameters> CREATOR = new a();

        /* loaded from: classes.dex */
        static class a implements Parcelable.Creator<Parameters> {
            a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Parameters createFromParcel(Parcel parcel) {
                return new Parameters(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Parameters[] newArray(int i) {
                return new Parameters[i];
            }
        }

        private Parameters() {
            this(new SparseArray(), new SparseBooleanArray(), null, null, false, 0, false, false, true, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, true, true, Integer.MAX_VALUE, Integer.MAX_VALUE, true, 0);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Parameters.class != obj.getClass()) {
                return false;
            }
            Parameters parameters = (Parameters) obj;
            return this.s0 == parameters.s0 && this.t0 == parameters.t0 && this.B0 == parameters.B0 && this.C0 == parameters.C0 && this.D0 == parameters.D0 && this.u0 == parameters.u0 && this.v0 == parameters.v0 && this.x0 == parameters.x0 && this.E0 == parameters.E0 && this.A0 == parameters.A0 && this.y0 == parameters.y0 && this.z0 == parameters.z0 && this.w0 == parameters.w0 && this.F0 == parameters.F0 && TextUtils.equals(this.q0, parameters.q0) && TextUtils.equals(this.r0, parameters.r0) && a(this.p0, parameters.p0) && a(this.o0, parameters.o0);
        }

        public int hashCode() {
            int i = (((((((((((((((((((((((((((this.s0 ? 1 : 0) * 31) + this.t0) * 31) + (this.B0 ? 1 : 0)) * 31) + (this.C0 ? 1 : 0)) * 31) + (this.D0 ? 1 : 0)) * 31) + this.u0) * 31) + this.v0) * 31) + (this.x0 ? 1 : 0)) * 31) + (this.E0 ? 1 : 0)) * 31) + (this.A0 ? 1 : 0)) * 31) + this.y0) * 31) + this.z0) * 31) + this.w0) * 31) + this.F0) * 31;
            String str = this.q0;
            int i2 = 0;
            int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.r0;
            if (str2 != null) {
                i2 = str2.hashCode();
            }
            return hashCode + i2;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            a(parcel, this.o0);
            parcel.writeSparseBooleanArray(this.p0);
            parcel.writeString(this.q0);
            parcel.writeString(this.r0);
            b0.a(parcel, this.s0);
            parcel.writeInt(this.t0);
            b0.a(parcel, this.B0);
            b0.a(parcel, this.C0);
            b0.a(parcel, this.D0);
            parcel.writeInt(this.u0);
            parcel.writeInt(this.v0);
            parcel.writeInt(this.w0);
            b0.a(parcel, this.x0);
            b0.a(parcel, this.E0);
            parcel.writeInt(this.y0);
            parcel.writeInt(this.z0);
            b0.a(parcel, this.A0);
            parcel.writeInt(this.F0);
        }

        Parameters(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray, SparseBooleanArray sparseBooleanArray, @Nullable String str, @Nullable String str2, boolean z, int i, boolean z2, boolean z3, boolean z4, int i2, int i3, int i4, boolean z5, boolean z6, int i5, int i6, boolean z7, int i7) {
            this.o0 = sparseArray;
            this.p0 = sparseBooleanArray;
            this.q0 = b0.h(str);
            this.r0 = b0.h(str2);
            this.s0 = z;
            this.t0 = i;
            this.B0 = z2;
            this.C0 = z3;
            this.D0 = z4;
            this.u0 = i2;
            this.v0 = i3;
            this.w0 = i4;
            this.x0 = z5;
            this.E0 = z6;
            this.y0 = i5;
            this.z0 = i6;
            this.A0 = z7;
            this.F0 = i7;
        }

        public final boolean a(int i) {
            return this.p0.get(i);
        }

        public final boolean b(int i, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.o0.get(i);
            return map != null && map.containsKey(trackGroupArray);
        }

        @Nullable
        public final SelectionOverride a(int i, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.o0.get(i);
            if (map != null) {
                return map.get(trackGroupArray);
            }
            return null;
        }

        public d a() {
            return new d(this);
        }

        private static SparseArray<Map<TrackGroupArray, SelectionOverride>> a(Parcel parcel) {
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

        private static void a(Parcel parcel, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray) {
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

        Parameters(Parcel parcel) {
            this.o0 = a(parcel);
            this.p0 = parcel.readSparseBooleanArray();
            this.q0 = parcel.readString();
            this.r0 = parcel.readString();
            this.s0 = b0.a(parcel);
            this.t0 = parcel.readInt();
            this.B0 = b0.a(parcel);
            this.C0 = b0.a(parcel);
            this.D0 = b0.a(parcel);
            this.u0 = parcel.readInt();
            this.v0 = parcel.readInt();
            this.w0 = parcel.readInt();
            this.x0 = b0.a(parcel);
            this.E0 = b0.a(parcel);
            this.y0 = parcel.readInt();
            this.z0 = parcel.readInt();
            this.A0 = b0.a(parcel);
            this.F0 = parcel.readInt();
        }

        private static boolean a(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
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

        private static boolean a(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (indexOfKey < 0 || !a(sparseArray.valueAt(i), sparseArray2.valueAt(indexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static boolean a(java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride> r4, java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride> r5) {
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
                boolean r0 = com.google.android.exoplayer2.util.b0.a(r0, r1)
                if (r0 != 0) goto L_0x0014
            L_0x003a:
                return r2
            L_0x003b:
                r4 = 1
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.a(java.util.Map, java.util.Map):boolean");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f5441a;

        /* renamed from: b  reason: collision with root package name */
        public final int f5442b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        public final String f5443c;

        public b(int i, int i2, @Nullable String str) {
            this.f5441a = i;
            this.f5442b = i2;
            this.f5443c = str;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.f5441a == bVar.f5441a && this.f5442b == bVar.f5442b && TextUtils.equals(this.f5443c, bVar.f5443c);
        }

        public int hashCode() {
            int i = ((this.f5441a * 31) + this.f5442b) * 31;
            String str = this.f5443c;
            return i + (str != null ? str.hashCode() : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c implements Comparable<c> {
        private final Parameters o0;
        private final int p0;
        private final int q0;
        private final int r0;
        private final int s0;
        private final int t0;
        private final int u0;

        public c(Format format, Parameters parameters, int i) {
            this.o0 = parameters;
            this.p0 = DefaultTrackSelector.b(i, false) ? 1 : 0;
            this.q0 = DefaultTrackSelector.a(format, parameters.q0) ? 1 : 0;
            this.r0 = (format.L0 & 1) == 0 ? 0 : 1;
            this.s0 = format.G0;
            this.t0 = format.H0;
            this.u0 = format.p0;
        }

        /* renamed from: a */
        public int compareTo(c cVar) {
            int c2;
            int i = this.p0;
            int i2 = cVar.p0;
            if (i != i2) {
                return DefaultTrackSelector.c(i, i2);
            }
            int i3 = this.q0;
            int i4 = cVar.q0;
            if (i3 != i4) {
                return DefaultTrackSelector.c(i3, i4);
            }
            int i5 = this.r0;
            int i6 = cVar.r0;
            if (i5 != i6) {
                return DefaultTrackSelector.c(i5, i6);
            }
            if (this.o0.B0) {
                return DefaultTrackSelector.c(cVar.u0, this.u0);
            }
            int i7 = 1;
            if (i != 1) {
                i7 = -1;
            }
            int i8 = this.s0;
            int i9 = cVar.s0;
            if (i8 != i9) {
                c2 = DefaultTrackSelector.c(i8, i9);
            } else {
                int i10 = this.t0;
                int i11 = cVar.t0;
                c2 = i10 != i11 ? DefaultTrackSelector.c(i10, i11) : DefaultTrackSelector.c(this.u0, cVar.u0);
            }
            return i7 * c2;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            return this.p0 == cVar.p0 && this.q0 == cVar.q0 && this.r0 == cVar.r0 && this.s0 == cVar.s0 && this.t0 == cVar.t0 && this.u0 == cVar.u0;
        }

        public int hashCode() {
            return (((((((((this.p0 * 31) + this.q0) * 31) + this.r0) * 31) + this.s0) * 31) + this.t0) * 31) + this.u0;
        }
    }

    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final SparseArray<Map<TrackGroupArray, SelectionOverride>> f5444a;

        /* renamed from: b  reason: collision with root package name */
        private final SparseBooleanArray f5445b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private String f5446c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private String f5447d;
        private boolean e;
        private int f;
        private boolean g;
        private boolean h;
        private boolean i;
        private int j;
        private int k;
        private int l;
        private boolean m;
        private boolean n;
        private int o;
        private int p;
        private boolean q;
        private int r;

        public d a(String str) {
            this.f5446c = str;
            return this;
        }

        public d b(String str) {
            this.f5447d = str;
            return this;
        }

        public d c() {
            return a(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }

        public d d(boolean z) {
            this.m = z;
            return this;
        }

        public d e(boolean z) {
            this.g = z;
            return this;
        }

        public d f(boolean z) {
            this.e = z;
            return this;
        }

        public d() {
            this(Parameters.G0);
        }

        public d a(boolean z) {
            this.h = z;
            return this;
        }

        public d b(int i) {
            this.f = i;
            return this;
        }

        public d c(int i) {
            this.l = i;
            return this;
        }

        public d d() {
            return a(Integer.MAX_VALUE, Integer.MAX_VALUE, true);
        }

        public d e() {
            return a(1279, 719);
        }

        private d(Parameters parameters) {
            this.f5444a = a(parameters.o0);
            this.f5445b = parameters.p0.clone();
            this.f5446c = parameters.q0;
            this.f5447d = parameters.r0;
            this.e = parameters.s0;
            this.f = parameters.t0;
            this.g = parameters.B0;
            this.h = parameters.C0;
            this.i = parameters.D0;
            this.j = parameters.u0;
            this.k = parameters.v0;
            this.l = parameters.w0;
            this.m = parameters.x0;
            this.n = parameters.E0;
            this.o = parameters.y0;
            this.p = parameters.z0;
            this.q = parameters.A0;
            this.r = parameters.F0;
        }

        public d a(int i, int i2) {
            this.j = i;
            this.k = i2;
            return this;
        }

        public d b(boolean z) {
            this.i = z;
            return this;
        }

        public d c(boolean z) {
            this.n = z;
            return this;
        }

        public d d(int i) {
            if (this.r != i) {
                this.r = i;
            }
            return this;
        }

        public final d b() {
            if (this.f5444a.size() == 0) {
                return this;
            }
            this.f5444a.clear();
            return this;
        }

        public d a(Context context, boolean z) {
            Point a2 = b0.a(context);
            return a(a2.x, a2.y, z);
        }

        public d a(int i, int i2, boolean z) {
            this.o = i;
            this.p = i2;
            this.q = z;
            return this;
        }

        public final d a(int i, boolean z) {
            if (this.f5445b.get(i) == z) {
                return this;
            }
            if (z) {
                this.f5445b.put(i, true);
            } else {
                this.f5445b.delete(i);
            }
            return this;
        }

        public final d a(int i, TrackGroupArray trackGroupArray, SelectionOverride selectionOverride) {
            Map<TrackGroupArray, SelectionOverride> map = this.f5444a.get(i);
            if (map == null) {
                map = new HashMap<>();
                this.f5444a.put(i, map);
            }
            if (map.containsKey(trackGroupArray) && b0.a(map.get(trackGroupArray), selectionOverride)) {
                return this;
            }
            map.put(trackGroupArray, selectionOverride);
            return this;
        }

        public final d a(int i, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.f5444a.get(i);
            if (map != null && map.containsKey(trackGroupArray)) {
                map.remove(trackGroupArray);
                if (map.isEmpty()) {
                    this.f5444a.remove(i);
                }
            }
            return this;
        }

        public final d a(int i) {
            Map<TrackGroupArray, SelectionOverride> map = this.f5444a.get(i);
            if (map != null && !map.isEmpty()) {
                this.f5444a.remove(i);
            }
            return this;
        }

        public Parameters a() {
            return new Parameters(this.f5444a, this.f5445b, this.f5446c, this.f5447d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r);
        }

        private static SparseArray<Map<TrackGroupArray, SelectionOverride>> a(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray) {
            SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray2 = new SparseArray<>();
            for (int i = 0; i < sparseArray.size(); i++) {
                sparseArray2.put(sparseArray.keyAt(i), new HashMap(sparseArray.valueAt(i)));
            }
            return sparseArray2;
        }
    }

    public DefaultTrackSelector() {
        this((f.a) null);
    }

    private static int b(int i, int i2) {
        if (i == -1) {
            return i2 == -1 ? 0 : -1;
        }
        if (i2 == -1) {
            return 1;
        }
        return i - i2;
    }

    protected static boolean b(int i, boolean z) {
        int i2 = i & 7;
        return i2 == 4 || (z && i2 == 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int c(int i, int i2) {
        if (i > i2) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    @Deprecated
    public final boolean b(int i) {
        return e().a(i);
    }

    public d c() {
        return e().a();
    }

    @Deprecated
    public final void d() {
        a(c().b());
    }

    public Parameters e() {
        return this.f5440d.get();
    }

    public DefaultTrackSelector(com.google.android.exoplayer2.upstream.c cVar) {
        this(new a.C0208a(cVar));
    }

    public void a(Parameters parameters) {
        com.google.android.exoplayer2.util.a.a(parameters);
        if (!this.f5440d.getAndSet(parameters).equals(parameters)) {
            a();
        }
    }

    @Nullable
    @Deprecated
    public final SelectionOverride b(int i, TrackGroupArray trackGroupArray) {
        return e().a(i, trackGroupArray);
    }

    @Deprecated
    public final boolean c(int i, TrackGroupArray trackGroupArray) {
        return e().b(i, trackGroupArray);
    }

    public DefaultTrackSelector(@Nullable f.a aVar) {
        this.f5439c = aVar;
        this.f5440d = new AtomicReference<>(Parameters.G0);
    }

    @Nullable
    protected f b(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, @Nullable f.a aVar) throws ExoPlaybackException {
        f c2 = (parameters.B0 || aVar == null) ? null : c(trackGroupArray, iArr, i, parameters, aVar);
        return c2 == null ? b(trackGroupArray, iArr, parameters) : c2;
    }

    @Deprecated
    public void c(int i) {
        a(c().d(i));
    }

    @Nullable
    private static f c(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, f.a aVar) throws ExoPlaybackException {
        int i2 = parameters.D0 ? 24 : 16;
        boolean z = parameters.C0 && (i & i2) != 0;
        for (int i3 = 0; i3 < trackGroupArray.o0; i3++) {
            TrackGroup a2 = trackGroupArray.a(i3);
            int[] a3 = a(a2, iArr[i3], z, i2, parameters.u0, parameters.v0, parameters.w0, parameters.y0, parameters.z0, parameters.A0);
            if (a3.length > 0) {
                return ((f.a) com.google.android.exoplayer2.util.a.a(aVar)).a(a2, a3);
            }
        }
        return null;
    }

    /* loaded from: classes.dex */
    public static final class SelectionOverride implements Parcelable {
        public static final Parcelable.Creator<SelectionOverride> CREATOR = new a();
        public final int o0;
        public final int[] p0;
        public final int q0;

        /* loaded from: classes.dex */
        static class a implements Parcelable.Creator<SelectionOverride> {
            a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SelectionOverride createFromParcel(Parcel parcel) {
                return new SelectionOverride(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SelectionOverride[] newArray(int i) {
                return new SelectionOverride[i];
            }
        }

        public SelectionOverride(int i, int... iArr) {
            this.o0 = i;
            this.p0 = Arrays.copyOf(iArr, iArr.length);
            this.q0 = iArr.length;
            Arrays.sort(this.p0);
        }

        public boolean a(int i) {
            for (int i2 : this.p0) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || SelectionOverride.class != obj.getClass()) {
                return false;
            }
            SelectionOverride selectionOverride = (SelectionOverride) obj;
            return this.o0 == selectionOverride.o0 && Arrays.equals(this.p0, selectionOverride.p0);
        }

        public int hashCode() {
            return (this.o0 * 31) + Arrays.hashCode(this.p0);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.o0);
            parcel.writeInt(this.p0.length);
            parcel.writeIntArray(this.p0);
        }

        SelectionOverride(Parcel parcel) {
            this.o0 = parcel.readInt();
            this.q0 = parcel.readByte();
            this.p0 = new int[this.q0];
            parcel.readIntArray(this.p0);
        }
    }

    public void a(d dVar) {
        a(dVar.a());
    }

    private static int b(TrackGroup trackGroup, int[] iArr, int i, @Nullable String str, int i2, int i3, int i4, List<Integer> list) {
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            int intValue = list.get(i6).intValue();
            if (a(trackGroup.a(intValue), str, iArr[intValue], i, i2, i3, i4)) {
                i5++;
            }
        }
        return i5;
    }

    @Deprecated
    public final void a(int i, boolean z) {
        a(c().a(i, z));
    }

    @Deprecated
    public final void a(int i, TrackGroupArray trackGroupArray, SelectionOverride selectionOverride) {
        a(c().a(i, trackGroupArray, selectionOverride));
    }

    @Deprecated
    public final void a(int i, TrackGroupArray trackGroupArray) {
        a(c().a(i, trackGroupArray));
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0088, code lost:
        if (b(r2.p0, r14) < 0) goto L_0x008a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008a, code lost:
        r18 = true;
     */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.trackselection.f b(com.google.android.exoplayer2.source.TrackGroupArray r19, int[][] r20, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r21) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.b(com.google.android.exoplayer2.source.TrackGroupArray, int[][], com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters):com.google.android.exoplayer2.trackselection.f");
    }

    @Deprecated
    public final void a(int i) {
        a(c().a(i));
    }

    @Override // com.google.android.exoplayer2.trackselection.d
    protected final Pair<w[], f[]> a(d.a aVar, int[][][] iArr, int[] iArr2) throws ExoPlaybackException {
        Parameters parameters = this.f5440d.get();
        int a2 = aVar.a();
        f[] a3 = a(aVar, iArr, iArr2, parameters);
        for (int i = 0; i < a2; i++) {
            if (parameters.a(i)) {
                a3[i] = null;
            } else {
                TrackGroupArray c2 = aVar.c(i);
                if (parameters.b(i, c2)) {
                    SelectionOverride a4 = parameters.a(i, c2);
                    if (a4 == null) {
                        a3[i] = null;
                    } else if (a4.q0 == 1) {
                        a3[i] = new com.google.android.exoplayer2.trackselection.c(c2.a(a4.o0), a4.p0[0]);
                    } else {
                        a3[i] = ((f.a) com.google.android.exoplayer2.util.a.a(this.f5439c)).a(c2.a(a4.o0), a4.p0);
                    }
                }
            }
        }
        w[] wVarArr = new w[a2];
        for (int i2 = 0; i2 < a2; i2++) {
            wVarArr[i2] = !parameters.a(i2) && (aVar.b(i2) == 5 || a3[i2] != null) ? w.f5720b : null;
        }
        a(aVar, iArr, wVarArr, a3, parameters.F0);
        return Pair.create(wVarArr, a3);
    }

    protected f[] a(d.a aVar, int[][][] iArr, int[] iArr2, Parameters parameters) throws ExoPlaybackException {
        int a2 = aVar.a();
        f[] fVarArr = new f[a2];
        boolean z = false;
        int i = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i >= a2) {
                break;
            }
            if (2 == aVar.b(i)) {
                if (!z) {
                    fVarArr[i] = b(aVar.c(i), iArr[i], iArr2[i], parameters, this.f5439c);
                    z = fVarArr[i] != null;
                }
                if (aVar.c(i).o0 <= 0) {
                    z3 = false;
                }
                z2 |= z3;
            }
            i++;
        }
        boolean z4 = false;
        boolean z5 = false;
        for (int i2 = 0; i2 < a2; i2++) {
            int b2 = aVar.b(i2);
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        fVarArr[i2] = a(b2, aVar.c(i2), iArr[i2], parameters);
                    } else if (!z5) {
                        fVarArr[i2] = a(aVar.c(i2), iArr[i2], parameters);
                        z5 = fVarArr[i2] != null;
                    }
                }
            } else if (!z4) {
                fVarArr[i2] = a(aVar.c(i2), iArr[i2], iArr2[i2], parameters, z2 ? null : this.f5439c);
                z4 = fVarArr[i2] != null;
            }
        }
        return fVarArr;
    }

    private static int[] a(TrackGroup trackGroup, int[] iArr, boolean z, int i, int i2, int i3, int i4, int i5, int i6, boolean z2) {
        String str;
        int b2;
        if (trackGroup.o0 < 2) {
            return f;
        }
        List<Integer> a2 = a(trackGroup, i5, i6, z2);
        if (a2.size() < 2) {
            return f;
        }
        if (!z) {
            HashSet hashSet = new HashSet();
            String str2 = null;
            int i7 = 0;
            for (int i8 = 0; i8 < a2.size(); i8++) {
                String str3 = trackGroup.a(a2.get(i8).intValue()).t0;
                if (hashSet.add(str3) && (b2 = b(trackGroup, iArr, i, str3, i2, i3, i4, a2)) > i7) {
                    i7 = b2;
                    str2 = str3;
                }
            }
            str = str2;
        } else {
            str = null;
        }
        a(trackGroup, iArr, i, str, i2, i3, i4, a2);
        return a2.size() < 2 ? f : b0.a(a2);
    }

    private static void a(TrackGroup trackGroup, int[] iArr, int i, @Nullable String str, int i2, int i3, int i4, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int intValue = list.get(size).intValue();
            if (!a(trackGroup.a(intValue), str, iArr[intValue], i, i2, i3, i4)) {
                list.remove(size);
            }
        }
    }

    private static boolean a(Format format, @Nullable String str, int i, int i2, int i3, int i4, int i5) {
        if (!b(i, false) || (i & i2) == 0) {
            return false;
        }
        if (str != null && !b0.a((Object) format.t0, (Object) str)) {
            return false;
        }
        int i6 = format.y0;
        if (i6 != -1 && i6 > i3) {
            return false;
        }
        int i7 = format.z0;
        if (i7 != -1 && i7 > i4) {
            return false;
        }
        int i8 = format.p0;
        return i8 == -1 || i8 <= i5;
    }

    @Nullable
    protected f a(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, @Nullable f.a aVar) throws ExoPlaybackException {
        c cVar = null;
        int i2 = 0;
        int i3 = -1;
        int i4 = -1;
        while (i2 < trackGroupArray.o0) {
            TrackGroup a2 = trackGroupArray.a(i2);
            int[] iArr2 = iArr[i2];
            int i5 = i4;
            int i6 = i3;
            for (int i7 = 0; i7 < a2.o0; i7++) {
                if (b(iArr2[i7], parameters.E0)) {
                    c cVar2 = new c(a2.a(i7), parameters, iArr2[i7]);
                    if (cVar == null || cVar2.compareTo(cVar) > 0) {
                        i6 = i2;
                        i5 = i7;
                        cVar = cVar2;
                    }
                }
            }
            i2++;
            i3 = i6;
            cVar = cVar;
            i4 = i5;
        }
        if (i3 == -1) {
            return null;
        }
        TrackGroup a3 = trackGroupArray.a(i3);
        if (!parameters.B0 && aVar != null) {
            int[] a4 = a(a3, iArr[i3], parameters.C0);
            if (a4.length > 0) {
                return aVar.a(a3, a4);
            }
        }
        return new com.google.android.exoplayer2.trackselection.c(a3, i4);
    }

    private static int[] a(TrackGroup trackGroup, int[] iArr, boolean z) {
        int a2;
        HashSet hashSet = new HashSet();
        b bVar = null;
        int i = 0;
        for (int i2 = 0; i2 < trackGroup.o0; i2++) {
            Format a3 = trackGroup.a(i2);
            b bVar2 = new b(a3.G0, a3.H0, z ? null : a3.t0);
            if (hashSet.add(bVar2) && (a2 = a(trackGroup, iArr, bVar2)) > i) {
                i = a2;
                bVar = bVar2;
            }
        }
        if (i <= 1) {
            return f;
        }
        int[] iArr2 = new int[i];
        int i3 = 0;
        for (int i4 = 0; i4 < trackGroup.o0; i4++) {
            if (a(trackGroup.a(i4), iArr[i4], (b) com.google.android.exoplayer2.util.a.a(bVar))) {
                i3++;
                iArr2[i3] = i4;
            }
        }
        return iArr2;
    }

    private static int a(TrackGroup trackGroup, int[] iArr, b bVar) {
        int i = 0;
        for (int i2 = 0; i2 < trackGroup.o0; i2++) {
            if (a(trackGroup.a(i2), iArr[i2], bVar)) {
                i++;
            }
        }
        return i;
    }

    private static boolean a(Format format, int i, b bVar) {
        if (!b(i, false) || format.G0 != bVar.f5441a || format.H0 != bVar.f5442b) {
            return false;
        }
        String str = bVar.f5443c;
        return str == null || TextUtils.equals(str, format.t0);
    }

    @Nullable
    protected f a(TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) throws ExoPlaybackException {
        int i = 0;
        TrackGroup trackGroup = null;
        int i2 = 0;
        int i3 = 0;
        while (i < trackGroupArray.o0) {
            TrackGroup a2 = trackGroupArray.a(i);
            int[] iArr2 = iArr[i];
            int i4 = i2;
            TrackGroup trackGroup2 = trackGroup;
            for (int i5 = 0; i5 < a2.o0; i5++) {
                if (b(iArr2[i5], parameters.E0)) {
                    Format a3 = a2.a(i5);
                    int i6 = a3.L0 & (~parameters.t0);
                    int i7 = 1;
                    boolean z = (i6 & 1) != 0;
                    boolean z2 = (i6 & 2) != 0;
                    boolean a4 = a(a3, parameters.r0);
                    if (a4 || (parameters.s0 && a(a3))) {
                        i7 = (z ? 8 : !z2 ? 6 : 4) + (a4 ? 1 : 0);
                    } else if (z) {
                        i7 = 3;
                    } else if (z2) {
                        if (a(a3, parameters.q0)) {
                            i7 = 2;
                        }
                    }
                    if (b(iArr2[i5], false)) {
                        i7 += 1000;
                    }
                    if (i7 > i3) {
                        i4 = i5;
                        trackGroup2 = a2;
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
        return new com.google.android.exoplayer2.trackselection.c(trackGroup, i2);
    }

    @Nullable
    protected f a(int i, TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) throws ExoPlaybackException {
        TrackGroup trackGroup = null;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < trackGroupArray.o0) {
            TrackGroup a2 = trackGroupArray.a(i2);
            int[] iArr2 = iArr[i2];
            int i5 = i3;
            TrackGroup trackGroup2 = trackGroup;
            for (int i6 = 0; i6 < a2.o0; i6++) {
                if (b(iArr2[i6], parameters.E0)) {
                    int i7 = 1;
                    if ((a2.a(i6).L0 & 1) != 0) {
                        i7 = 2;
                    }
                    if (b(iArr2[i6], false)) {
                        i7 += 1000;
                    }
                    if (i7 > i4) {
                        i5 = i6;
                        trackGroup2 = a2;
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
        return new com.google.android.exoplayer2.trackselection.c(trackGroup, i3);
    }

    private static void a(d.a aVar, int[][][] iArr, w[] wVarArr, f[] fVarArr, int i) {
        boolean z;
        if (i != 0) {
            boolean z2 = false;
            int i2 = -1;
            int i3 = -1;
            for (int i4 = 0; i4 < aVar.a(); i4++) {
                int b2 = aVar.b(i4);
                f fVar = fVarArr[i4];
                if ((b2 == 1 || b2 == 2) && fVar != null && a(iArr[i4], aVar.c(i4), fVar)) {
                    if (b2 == 1) {
                        if (i3 != -1) {
                            z = false;
                            break;
                        }
                        i3 = i4;
                    } else if (i2 != -1) {
                        z = false;
                        break;
                    } else {
                        i2 = i4;
                    }
                }
            }
            z = true;
            if (!(i3 == -1 || i2 == -1)) {
                z2 = true;
            }
            if (z && z2) {
                w wVar = new w(i);
                wVarArr[i3] = wVar;
                wVarArr[i2] = wVar;
            }
        }
    }

    private static boolean a(int[][] iArr, TrackGroupArray trackGroupArray, f fVar) {
        if (fVar == null) {
            return false;
        }
        int a2 = trackGroupArray.a(fVar.a());
        for (int i = 0; i < fVar.length(); i++) {
            if ((iArr[a2][fVar.b(i)] & 32) != 32) {
                return false;
            }
        }
        return true;
    }

    protected static boolean a(Format format) {
        return TextUtils.isEmpty(format.M0) || a(format, C.r0);
    }

    protected static boolean a(Format format, @Nullable String str) {
        return str != null && TextUtils.equals(str, b0.h(format.M0));
    }

    private static List<Integer> a(TrackGroup trackGroup, int i, int i2, boolean z) {
        int i3;
        ArrayList arrayList = new ArrayList(trackGroup.o0);
        for (int i4 = 0; i4 < trackGroup.o0; i4++) {
            arrayList.add(Integer.valueOf(i4));
        }
        if (!(i == Integer.MAX_VALUE || i2 == Integer.MAX_VALUE)) {
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < trackGroup.o0; i6++) {
                Format a2 = trackGroup.a(i6);
                int i7 = a2.y0;
                if (i7 > 0 && (i3 = a2.z0) > 0) {
                    Point a3 = a(z, i, i2, i7, i3);
                    int i8 = a2.y0;
                    int i9 = a2.z0;
                    int i10 = i8 * i9;
                    if (i8 >= ((int) (a3.x * e)) && i9 >= ((int) (a3.y * e)) && i10 < i5) {
                        i5 = i10;
                    }
                }
            }
            if (i5 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int a4 = trackGroup.a(((Integer) arrayList.get(size)).intValue()).a();
                    if (a4 == -1 || a4 > i5) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x000d, code lost:
        if (r1 != r3) goto L_0x0013;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Point a(boolean r3, int r4, int r5, int r6, int r7) {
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
            int r4 = com.google.android.exoplayer2.util.b0.a(r0, r6)
            r3.<init>(r5, r4)
            return r3
        L_0x0023:
            android.graphics.Point r5 = new android.graphics.Point
            int r3 = com.google.android.exoplayer2.util.b0.a(r3, r7)
            r5.<init>(r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.a(boolean, int, int, int, int):android.graphics.Point");
    }
}
