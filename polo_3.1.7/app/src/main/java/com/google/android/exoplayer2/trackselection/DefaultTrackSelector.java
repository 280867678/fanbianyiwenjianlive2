package com.google.android.exoplayer2.trackselection;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import e.j.a.a.c0;
import e.j.a.a.t0.a;
import e.j.a.a.t0.c;
import e.j.a.a.t0.d;
import e.j.a.a.t0.f;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public class DefaultTrackSelector extends d {

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f2544e = new int[0];

    /* renamed from: c  reason: collision with root package name */
    public final f.a f2545c;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicReference<Parameters> f2546d;

    /* loaded from: classes.dex */
    public static final class Parameters implements Parcelable {

        /* renamed from: b  reason: collision with root package name */
        public final SparseArray<Map<TrackGroupArray, SelectionOverride>> f2547b;

        /* renamed from: c  reason: collision with root package name */
        public final SparseBooleanArray f2548c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        public final String f2549d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        public final String f2550e;

        /* renamed from: f  reason: collision with root package name */
        public final boolean f2551f;

        /* renamed from: g  reason: collision with root package name */
        public final int f2552g;

        /* renamed from: h  reason: collision with root package name */
        public final int f2553h;

        /* renamed from: i  reason: collision with root package name */
        public final int f2554i;
        public final int j;
        public final int k;
        public final boolean l;
        public final int m;
        public final int n;
        public final boolean o;
        public final boolean p;
        public final boolean q;
        public final boolean r;
        public final boolean s;
        public final boolean t;
        public final int u;
        public static final Parameters v = new Parameters();
        public static final Parcelable.Creator<Parameters> CREATOR = new a();

        /* loaded from: classes.dex */
        public static class a implements Parcelable.Creator<Parameters> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Parameters createFromParcel(Parcel parcel) {
                return new Parameters(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Parameters[] newArray(int i2) {
                return new Parameters[i2];
            }
        }

        public Parameters() {
            this(new SparseArray(), new SparseBooleanArray(), null, null, false, 0, false, false, false, true, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, true, true, Integer.MAX_VALUE, Integer.MAX_VALUE, true, 0);
        }

        public final boolean a(int i2) {
            return this.f2548c.get(i2);
        }

        public final boolean b(int i2, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.f2547b.get(i2);
            return map != null && map.containsKey(trackGroupArray);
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
            return this.f2551f == parameters.f2551f && this.f2552g == parameters.f2552g && this.p == parameters.p && this.q == parameters.q && this.r == parameters.r && this.s == parameters.s && this.f2553h == parameters.f2553h && this.f2554i == parameters.f2554i && this.j == parameters.j && this.l == parameters.l && this.t == parameters.t && this.o == parameters.o && this.m == parameters.m && this.n == parameters.n && this.k == parameters.k && this.u == parameters.u && TextUtils.equals(this.f2549d, parameters.f2549d) && TextUtils.equals(this.f2550e, parameters.f2550e) && a(this.f2548c, parameters.f2548c) && a(this.f2547b, parameters.f2547b);
        }

        public int hashCode() {
            int i2 = (((((((((((((((((((((((((((((((this.f2551f ? 1 : 0) * 31) + this.f2552g) * 31) + (this.p ? 1 : 0)) * 31) + (this.q ? 1 : 0)) * 31) + (this.r ? 1 : 0)) * 31) + (this.s ? 1 : 0)) * 31) + this.f2553h) * 31) + this.f2554i) * 31) + this.j) * 31) + (this.l ? 1 : 0)) * 31) + (this.t ? 1 : 0)) * 31) + (this.o ? 1 : 0)) * 31) + this.m) * 31) + this.n) * 31) + this.k) * 31) + this.u) * 31;
            String str = this.f2549d;
            int i3 = 0;
            int hashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f2550e;
            if (str2 != null) {
                i3 = str2.hashCode();
            }
            return hashCode + i3;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            a(parcel, this.f2547b);
            parcel.writeSparseBooleanArray(this.f2548c);
            parcel.writeString(this.f2549d);
            parcel.writeString(this.f2550e);
            i0.a(parcel, this.f2551f);
            parcel.writeInt(this.f2552g);
            i0.a(parcel, this.p);
            i0.a(parcel, this.q);
            i0.a(parcel, this.r);
            i0.a(parcel, this.s);
            parcel.writeInt(this.f2553h);
            parcel.writeInt(this.f2554i);
            parcel.writeInt(this.j);
            parcel.writeInt(this.k);
            i0.a(parcel, this.l);
            i0.a(parcel, this.t);
            parcel.writeInt(this.m);
            parcel.writeInt(this.n);
            i0.a(parcel, this.o);
            parcel.writeInt(this.u);
        }

        public Parameters(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray, SparseBooleanArray sparseBooleanArray, @Nullable String str, @Nullable String str2, boolean z, int i2, boolean z2, boolean z3, boolean z4, boolean z5, int i3, int i4, int i5, int i6, boolean z6, boolean z7, int i7, int i8, boolean z8, int i9) {
            this.f2547b = sparseArray;
            this.f2548c = sparseBooleanArray;
            this.f2549d = i0.f(str);
            this.f2550e = i0.f(str2);
            this.f2551f = z;
            this.f2552g = i2;
            this.p = z2;
            this.q = z3;
            this.r = z4;
            this.s = z5;
            this.f2553h = i3;
            this.f2554i = i4;
            this.j = i5;
            this.k = i6;
            this.l = z6;
            this.t = z7;
            this.m = i7;
            this.n = i8;
            this.o = z8;
            this.u = i9;
        }

        @Nullable
        public final SelectionOverride a(int i2, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.f2547b.get(i2);
            if (map != null) {
                return map.get(trackGroupArray);
            }
            return null;
        }

        public static SparseArray<Map<TrackGroupArray, SelectionOverride>> a(Parcel parcel) {
            int readInt = parcel.readInt();
            SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray = new SparseArray<>(readInt);
            for (int i2 = 0; i2 < readInt; i2++) {
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                HashMap hashMap = new HashMap(readInt3);
                for (int i3 = 0; i3 < readInt3; i3++) {
                    hashMap.put((TrackGroupArray) parcel.readParcelable(TrackGroupArray.class.getClassLoader()), (SelectionOverride) parcel.readParcelable(SelectionOverride.class.getClassLoader()));
                }
                sparseArray.put(readInt2, hashMap);
            }
            return sparseArray;
        }

        public static void a(Parcel parcel, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray) {
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                int keyAt = sparseArray.keyAt(i2);
                Map<TrackGroupArray, SelectionOverride> valueAt = sparseArray.valueAt(i2);
                int size2 = valueAt.size();
                parcel.writeInt(keyAt);
                parcel.writeInt(size2);
                for (Map.Entry<TrackGroupArray, SelectionOverride> entry : valueAt.entrySet()) {
                    parcel.writeParcelable(entry.getKey(), 0);
                    parcel.writeParcelable(entry.getValue(), 0);
                }
            }
        }

        public Parameters(Parcel parcel) {
            this.f2547b = a(parcel);
            this.f2548c = parcel.readSparseBooleanArray();
            this.f2549d = parcel.readString();
            this.f2550e = parcel.readString();
            this.f2551f = i0.a(parcel);
            this.f2552g = parcel.readInt();
            this.p = i0.a(parcel);
            this.q = i0.a(parcel);
            this.r = i0.a(parcel);
            this.s = i0.a(parcel);
            this.f2553h = parcel.readInt();
            this.f2554i = parcel.readInt();
            this.j = parcel.readInt();
            this.k = parcel.readInt();
            this.l = i0.a(parcel);
            this.t = i0.a(parcel);
            this.m = parcel.readInt();
            this.n = parcel.readInt();
            this.o = i0.a(parcel);
            this.u = parcel.readInt();
        }

        public static boolean a(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i2 = 0; i2 < size; i2++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i2)) < 0) {
                    return false;
                }
            }
            return true;
        }

        public static boolean a(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i2 = 0; i2 < size; i2++) {
                int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i2));
                if (indexOfKey < 0 || !a(sparseArray.valueAt(i2), sparseArray2.valueAt(indexOfKey))) {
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
        public static boolean a(java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride> r4, java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride> r5) {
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
                boolean r0 = e.j.a.a.w0.i0.a(r0, r1)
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

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f2558a;

        /* renamed from: b  reason: collision with root package name */
        public final int f2559b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        public final String f2560c;

        public a(int i2, int i3, @Nullable String str) {
            this.f2558a = i2;
            this.f2559b = i3;
            this.f2560c = str;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f2558a == aVar.f2558a && this.f2559b == aVar.f2559b && TextUtils.equals(this.f2560c, aVar.f2560c);
        }

        public int hashCode() {
            int i2 = ((this.f2558a * 31) + this.f2559b) * 31;
            String str = this.f2560c;
            return i2 + (str != null ? str.hashCode() : 0);
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements Comparable<b> {

        /* renamed from: b  reason: collision with root package name */
        public final Parameters f2561b;

        /* renamed from: c  reason: collision with root package name */
        public final int f2562c;

        /* renamed from: d  reason: collision with root package name */
        public final int f2563d;

        /* renamed from: e  reason: collision with root package name */
        public final int f2564e;

        /* renamed from: f  reason: collision with root package name */
        public final int f2565f;

        /* renamed from: g  reason: collision with root package name */
        public final int f2566g;

        /* renamed from: h  reason: collision with root package name */
        public final int f2567h;

        public b(Format format, Parameters parameters, int i2) {
            this.f2561b = parameters;
            this.f2562c = DefaultTrackSelector.a(i2, false) ? 1 : 0;
            this.f2563d = DefaultTrackSelector.a(format, parameters.f2549d) ? 1 : 0;
            this.f2564e = (format.z & 1) == 0 ? 0 : 1;
            this.f2565f = format.u;
            this.f2566g = format.v;
            this.f2567h = format.f2375d;
        }

        /* renamed from: a */
        public int compareTo(@NonNull b bVar) {
            int c2;
            int i2 = this.f2562c;
            int i3 = bVar.f2562c;
            if (i2 != i3) {
                return DefaultTrackSelector.c(i2, i3);
            }
            int i4 = this.f2563d;
            int i5 = bVar.f2563d;
            if (i4 != i5) {
                return DefaultTrackSelector.c(i4, i5);
            }
            int i6 = this.f2564e;
            int i7 = bVar.f2564e;
            if (i6 != i7) {
                return DefaultTrackSelector.c(i6, i7);
            }
            if (this.f2561b.p) {
                return DefaultTrackSelector.c(bVar.f2567h, this.f2567h);
            }
            int i8 = 1;
            if (i2 != 1) {
                i8 = -1;
            }
            int i9 = this.f2565f;
            int i10 = bVar.f2565f;
            if (i9 != i10) {
                c2 = DefaultTrackSelector.c(i9, i10);
            } else {
                int i11 = this.f2566g;
                int i12 = bVar.f2566g;
                c2 = i11 != i12 ? DefaultTrackSelector.c(i11, i12) : DefaultTrackSelector.c(this.f2567h, bVar.f2567h);
            }
            return i8 * c2;
        }
    }

    public DefaultTrackSelector() {
        this(new a.C0108a());
    }

    public static boolean a(int i2, boolean z) {
        int i3 = i2 & 7;
        return i3 == 4 || (z && i3 == 3);
    }

    public static int b(int i2, int i3) {
        if (i2 == -1) {
            return i3 == -1 ? 0 : -1;
        }
        if (i3 == -1) {
            return 1;
        }
        return i2 - i3;
    }

    public static int c(int i2, int i3) {
        if (i2 > i3) {
            return 1;
        }
        return i3 > i2 ? -1 : 0;
    }

    @Nullable
    public f b(TrackGroupArray trackGroupArray, int[][] iArr, int i2, Parameters parameters, @Nullable f.a aVar) throws ExoPlaybackException {
        f a2 = (parameters.q || parameters.p || aVar == null) ? null : a(trackGroupArray, iArr, i2, parameters, aVar, a());
        return a2 == null ? b(trackGroupArray, iArr, parameters) : a2;
    }

    public Parameters c() {
        return this.f2546d.get();
    }

    public DefaultTrackSelector(f.a aVar) {
        this.f2545c = aVar;
        this.f2546d = new AtomicReference<>(Parameters.v);
    }

    @Override // e.j.a.a.t0.d
    public final Pair<c0[], f[]> a(d.a aVar, int[][][] iArr, int[] iArr2) throws ExoPlaybackException {
        Parameters parameters = this.f2546d.get();
        int a2 = aVar.a();
        f[] a3 = a(aVar, iArr, iArr2, parameters);
        for (int i2 = 0; i2 < a2; i2++) {
            if (parameters.a(i2)) {
                a3[i2] = null;
            } else {
                TrackGroupArray b2 = aVar.b(i2);
                if (parameters.b(i2, b2)) {
                    SelectionOverride a4 = parameters.a(i2, b2);
                    if (a4 == null) {
                        a3[i2] = null;
                    } else if (a4.f2557d == 1) {
                        a3[i2] = new c(b2.a(a4.f2555b), a4.f2556c[0]);
                    } else {
                        f.a aVar2 = this.f2545c;
                        e.a(aVar2);
                        a3[i2] = aVar2.a(b2.a(a4.f2555b), a(), a4.f2556c);
                    }
                }
            }
        }
        c0[] c0VarArr = new c0[a2];
        for (int i3 = 0; i3 < a2; i3++) {
            c0VarArr[i3] = !parameters.a(i3) && (aVar.a(i3) == 6 || a3[i3] != null) ? c0.f8876b : null;
        }
        a(aVar, iArr, c0VarArr, a3, parameters.u);
        return Pair.create(c0VarArr, a3);
    }

    /* loaded from: classes.dex */
    public static final class SelectionOverride implements Parcelable {
        public static final Parcelable.Creator<SelectionOverride> CREATOR = new a();

        /* renamed from: b  reason: collision with root package name */
        public final int f2555b;

        /* renamed from: c  reason: collision with root package name */
        public final int[] f2556c;

        /* renamed from: d  reason: collision with root package name */
        public final int f2557d;

        /* loaded from: classes.dex */
        public static class a implements Parcelable.Creator<SelectionOverride> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SelectionOverride createFromParcel(Parcel parcel) {
                return new SelectionOverride(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SelectionOverride[] newArray(int i2) {
                return new SelectionOverride[i2];
            }
        }

        public SelectionOverride(int i2, int... iArr) {
            this.f2555b = i2;
            this.f2556c = Arrays.copyOf(iArr, iArr.length);
            this.f2557d = iArr.length;
            Arrays.sort(this.f2556c);
        }

        public boolean a(int i2) {
            for (int i3 : this.f2556c) {
                if (i3 == i2) {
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
            return this.f2555b == selectionOverride.f2555b && Arrays.equals(this.f2556c, selectionOverride.f2556c);
        }

        public int hashCode() {
            return (this.f2555b * 31) + Arrays.hashCode(this.f2556c);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.f2555b);
            parcel.writeInt(this.f2556c.length);
            parcel.writeIntArray(this.f2556c);
        }

        public SelectionOverride(Parcel parcel) {
            this.f2555b = parcel.readInt();
            this.f2557d = parcel.readByte();
            this.f2556c = new int[this.f2557d];
            parcel.readIntArray(this.f2556c);
        }
    }

    public static int b(TrackGroup trackGroup, int[] iArr, int i2, @Nullable String str, int i3, int i4, int i5, int i6, List<Integer> list) {
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            int intValue = list.get(i8).intValue();
            if (a(trackGroup.a(intValue), str, iArr[intValue], i2, i3, i4, i5, i6)) {
                i7++;
            }
        }
        return i7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0097, code lost:
        if (b(r2.f2375d, r14) < 0) goto L_0x0099;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0099, code lost:
        r18 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5 A[SYNTHETIC] */
    @android.support.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static e.j.a.a.t0.f b(com.google.android.exoplayer2.source.TrackGroupArray r19, int[][] r20, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r21) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.b(com.google.android.exoplayer2.source.TrackGroupArray, int[][], com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters):e.j.a.a.t0.f");
    }

    public f[] a(d.a aVar, int[][][] iArr, int[] iArr2, Parameters parameters) throws ExoPlaybackException {
        int i2;
        int i3;
        int a2 = aVar.a();
        f[] fVarArr = new f[a2];
        int i4 = 0;
        boolean z = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i2 = 2;
            i3 = 1;
            if (i5 >= a2) {
                break;
            }
            if (2 == aVar.a(i5)) {
                if (!z) {
                    fVarArr[i5] = b(aVar.b(i5), iArr[i5], iArr2[i5], parameters, this.f2545c);
                    z = fVarArr[i5] != null;
                }
                if (aVar.b(i5).f2522b <= 0) {
                    i3 = 0;
                }
                i6 |= i3;
            }
            i5++;
        }
        b bVar = null;
        int i7 = -1;
        int i8 = -1;
        int i9 = Integer.MIN_VALUE;
        while (i4 < a2) {
            int a3 = aVar.a(i4);
            if (a3 != i3) {
                if (a3 != i2) {
                    if (a3 != 3) {
                        fVarArr[i4] = a(a3, aVar.b(i4), iArr[i4], parameters);
                    } else {
                        Pair<f, Integer> a4 = a(aVar.b(i4), iArr[i4], parameters);
                        if (a4 != null && ((Integer) a4.second).intValue() > i9) {
                            if (i8 != -1) {
                                fVarArr[i8] = null;
                            }
                            fVarArr[i4] = (f) a4.first;
                            i9 = ((Integer) a4.second).intValue();
                            i8 = i4;
                            i4++;
                            i2 = 2;
                            i3 = 1;
                        }
                    }
                }
                i7 = i7;
                bVar = bVar;
                i8 = i8;
                i9 = i9;
            } else {
                i7 = i7;
                bVar = bVar;
                i8 = i8;
                i9 = i9;
                Pair<f, b> a5 = a(aVar.b(i4), iArr[i4], iArr2[i4], parameters, i6 != 0 ? null : this.f2545c);
                if (a5 != null && (bVar == null || ((b) a5.second).compareTo(bVar) > 0)) {
                    if (i7 != -1) {
                        fVarArr[i7] = null;
                    }
                    fVarArr[i4] = (f) a5.first;
                    bVar = (b) a5.second;
                    i7 = i4;
                    i4++;
                    i2 = 2;
                    i3 = 1;
                }
            }
            i4++;
            i2 = 2;
            i3 = 1;
        }
        return fVarArr;
    }

    @Nullable
    public static f a(TrackGroupArray trackGroupArray, int[][] iArr, int i2, Parameters parameters, f.a aVar, e.j.a.a.v0.e eVar) throws ExoPlaybackException {
        TrackGroupArray trackGroupArray2 = trackGroupArray;
        int i3 = parameters.s ? 24 : 16;
        boolean z = parameters.r && (i2 & i3) != 0;
        int i4 = 0;
        while (i4 < trackGroupArray2.f2522b) {
            TrackGroup a2 = trackGroupArray2.a(i4);
            int[] a3 = a(a2, iArr[i4], z, i3, parameters.f2553h, parameters.f2554i, parameters.j, parameters.k, parameters.m, parameters.n, parameters.o);
            if (a3.length > 0) {
                e.a(aVar);
                return aVar.a(a2, eVar, a3);
            }
            i4++;
            trackGroupArray2 = trackGroupArray;
        }
        return null;
    }

    public static int[] a(TrackGroup trackGroup, int[] iArr, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z2) {
        String str;
        int b2;
        if (trackGroup.f2518b < 2) {
            return f2544e;
        }
        List<Integer> a2 = a(trackGroup, i7, i8, z2);
        if (a2.size() < 2) {
            return f2544e;
        }
        if (!z) {
            HashSet hashSet = new HashSet();
            String str2 = null;
            int i9 = 0;
            for (int i10 = 0; i10 < a2.size(); i10++) {
                String str3 = trackGroup.a(a2.get(i10).intValue()).f2379h;
                if (hashSet.add(str3) && (b2 = b(trackGroup, iArr, i2, str3, i3, i4, i5, i6, a2)) > i9) {
                    i9 = b2;
                    str2 = str3;
                }
            }
            str = str2;
        } else {
            str = null;
        }
        a(trackGroup, iArr, i2, str, i3, i4, i5, i6, a2);
        return a2.size() < 2 ? f2544e : i0.a(a2);
    }

    public static void a(TrackGroup trackGroup, int[] iArr, int i2, @Nullable String str, int i3, int i4, int i5, int i6, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int intValue = list.get(size).intValue();
            if (!a(trackGroup.a(intValue), str, iArr[intValue], i2, i3, i4, i5, i6)) {
                list.remove(size);
            }
        }
    }

    public static boolean a(Format format, @Nullable String str, int i2, int i3, int i4, int i5, int i6, int i7) {
        if (!a(i2, false) || (i2 & i3) == 0) {
            return false;
        }
        if (str != null && !i0.a((Object) format.f2379h, (Object) str)) {
            return false;
        }
        int i8 = format.m;
        if (i8 != -1 && i8 > i4) {
            return false;
        }
        int i9 = format.n;
        if (i9 != -1 && i9 > i5) {
            return false;
        }
        float f2 = format.o;
        if (f2 != -1.0f && f2 > i6) {
            return false;
        }
        int i10 = format.f2375d;
        return i10 == -1 || i10 <= i7;
    }

    @Nullable
    public Pair<f, b> a(TrackGroupArray trackGroupArray, int[][] iArr, int i2, Parameters parameters, @Nullable f.a aVar) throws ExoPlaybackException {
        f fVar = null;
        b bVar = null;
        int i3 = 0;
        int i4 = -1;
        int i5 = -1;
        while (i3 < trackGroupArray.f2522b) {
            TrackGroup a2 = trackGroupArray.a(i3);
            int[] iArr2 = iArr[i3];
            int i6 = i5;
            b bVar2 = bVar;
            int i7 = i4;
            for (int i8 = 0; i8 < a2.f2518b; i8++) {
                if (a(iArr2[i8], parameters.t)) {
                    b bVar3 = new b(a2.a(i8), parameters, iArr2[i8]);
                    if (bVar2 == null || bVar3.compareTo(bVar2) > 0) {
                        i7 = i3;
                        i6 = i8;
                        bVar2 = bVar3;
                    }
                }
            }
            i3++;
            i4 = i7;
            bVar = bVar2;
            i5 = i6;
        }
        if (i4 == -1) {
            return null;
        }
        TrackGroup a3 = trackGroupArray.a(i4);
        if (!parameters.q && !parameters.p && aVar != null) {
            int[] a4 = a(a3, iArr[i4], parameters.r);
            if (a4.length > 0) {
                fVar = aVar.a(a3, a(), a4);
            }
        }
        if (fVar == null) {
            fVar = new c(a3, i5);
        }
        e.a(bVar);
        return Pair.create(fVar, bVar);
    }

    public static int[] a(TrackGroup trackGroup, int[] iArr, boolean z) {
        int a2;
        HashSet hashSet = new HashSet();
        a aVar = null;
        int i2 = 0;
        for (int i3 = 0; i3 < trackGroup.f2518b; i3++) {
            Format a3 = trackGroup.a(i3);
            a aVar2 = new a(a3.u, a3.v, z ? null : a3.f2379h);
            if (hashSet.add(aVar2) && (a2 = a(trackGroup, iArr, aVar2)) > i2) {
                i2 = a2;
                aVar = aVar2;
            }
        }
        if (i2 <= 1) {
            return f2544e;
        }
        int[] iArr2 = new int[i2];
        int i4 = 0;
        for (int i5 = 0; i5 < trackGroup.f2518b; i5++) {
            Format a4 = trackGroup.a(i5);
            int i6 = iArr[i5];
            e.a(aVar);
            if (a(a4, i6, aVar)) {
                i4++;
                iArr2[i4] = i5;
            }
        }
        return iArr2;
    }

    public static int a(TrackGroup trackGroup, int[] iArr, a aVar) {
        int i2 = 0;
        for (int i3 = 0; i3 < trackGroup.f2518b; i3++) {
            if (a(trackGroup.a(i3), iArr[i3], aVar)) {
                i2++;
            }
        }
        return i2;
    }

    public static boolean a(Format format, int i2, a aVar) {
        if (!a(i2, false) || format.u != aVar.f2558a || format.v != aVar.f2559b) {
            return false;
        }
        String str = aVar.f2560c;
        return str == null || TextUtils.equals(str, format.f2379h);
    }

    @Nullable
    public Pair<f, Integer> a(TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) throws ExoPlaybackException {
        int i2 = 0;
        TrackGroup trackGroup = null;
        int i3 = 0;
        int i4 = 0;
        while (i2 < trackGroupArray.f2522b) {
            TrackGroup a2 = trackGroupArray.a(i2);
            int[] iArr2 = iArr[i2];
            int i5 = i4;
            int i6 = i3;
            TrackGroup trackGroup2 = trackGroup;
            for (int i7 = 0; i7 < a2.f2518b; i7++) {
                if (a(iArr2[i7], parameters.t)) {
                    Format a3 = a2.a(i7);
                    int i8 = a3.z & (parameters.f2552g ^ (-1));
                    int i9 = 1;
                    boolean z = (i8 & 1) != 0;
                    boolean z2 = (i8 & 2) != 0;
                    boolean a4 = a(a3, parameters.f2550e);
                    if (a4 || (parameters.f2551f && a(a3))) {
                        i9 = (z ? 8 : !z2 ? 6 : 4) + (a4 ? 1 : 0);
                    } else if (z) {
                        i9 = 3;
                    } else if (z2) {
                        if (a(a3, parameters.f2549d)) {
                            i9 = 2;
                        }
                    }
                    if (a(iArr2[i7], false)) {
                        i9 += 1000;
                    }
                    if (i9 > i5) {
                        i6 = i7;
                        trackGroup2 = a2;
                        i5 = i9;
                    }
                }
            }
            i2++;
            trackGroup = trackGroup2;
            i3 = i6;
            i4 = i5;
        }
        if (trackGroup == null) {
            return null;
        }
        return Pair.create(new c(trackGroup, i3), Integer.valueOf(i4));
    }

    @Nullable
    public f a(int i2, TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) throws ExoPlaybackException {
        TrackGroup trackGroup = null;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < trackGroupArray.f2522b) {
            TrackGroup a2 = trackGroupArray.a(i3);
            int[] iArr2 = iArr[i3];
            int i6 = i4;
            TrackGroup trackGroup2 = trackGroup;
            for (int i7 = 0; i7 < a2.f2518b; i7++) {
                if (a(iArr2[i7], parameters.t)) {
                    int i8 = 1;
                    if ((a2.a(i7).z & 1) != 0) {
                        i8 = 2;
                    }
                    if (a(iArr2[i7], false)) {
                        i8 += 1000;
                    }
                    if (i8 > i5) {
                        i6 = i7;
                        trackGroup2 = a2;
                        i5 = i8;
                    }
                }
            }
            i3++;
            trackGroup = trackGroup2;
            i4 = i6;
            i5 = i5;
        }
        if (trackGroup == null) {
            return null;
        }
        return new c(trackGroup, i4);
    }

    public static void a(d.a aVar, int[][][] iArr, c0[] c0VarArr, f[] fVarArr, int i2) {
        boolean z;
        if (i2 != 0) {
            boolean z2 = false;
            int i3 = -1;
            int i4 = -1;
            for (int i5 = 0; i5 < aVar.a(); i5++) {
                int a2 = aVar.a(i5);
                f fVar = fVarArr[i5];
                if ((a2 == 1 || a2 == 2) && fVar != null && a(iArr[i5], aVar.b(i5), fVar)) {
                    if (a2 == 1) {
                        if (i4 != -1) {
                            z = false;
                            break;
                        }
                        i4 = i5;
                    } else if (i3 != -1) {
                        z = false;
                        break;
                    } else {
                        i3 = i5;
                    }
                }
            }
            z = true;
            if (!(i4 == -1 || i3 == -1)) {
                z2 = true;
            }
            if (z && z2) {
                c0 c0Var = new c0(i2);
                c0VarArr[i4] = c0Var;
                c0VarArr[i3] = c0Var;
            }
        }
    }

    public static boolean a(int[][] iArr, TrackGroupArray trackGroupArray, f fVar) {
        if (fVar == null) {
            return false;
        }
        int a2 = trackGroupArray.a(fVar.a());
        for (int i2 = 0; i2 < fVar.length(); i2++) {
            if ((iArr[a2][fVar.b(i2)] & 32) != 32) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(Format format) {
        return TextUtils.isEmpty(format.A) || a(format, "und");
    }

    public static boolean a(Format format, @Nullable String str) {
        return str != null && TextUtils.equals(str, i0.f(format.A));
    }

    public static List<Integer> a(TrackGroup trackGroup, int i2, int i3, boolean z) {
        int i4;
        ArrayList arrayList = new ArrayList(trackGroup.f2518b);
        for (int i5 = 0; i5 < trackGroup.f2518b; i5++) {
            arrayList.add(Integer.valueOf(i5));
        }
        if (!(i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE)) {
            int i6 = Integer.MAX_VALUE;
            for (int i7 = 0; i7 < trackGroup.f2518b; i7++) {
                Format a2 = trackGroup.a(i7);
                int i8 = a2.m;
                if (i8 > 0 && (i4 = a2.n) > 0) {
                    Point a3 = a(z, i2, i3, i8, i4);
                    int i9 = a2.m;
                    int i10 = a2.n;
                    int i11 = i9 * i10;
                    if (i9 >= ((int) (a3.x * 0.98f)) && i10 >= ((int) (a3.y * 0.98f)) && i11 < i6) {
                        i6 = i11;
                    }
                }
            }
            if (i6 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int n = trackGroup.a(((Integer) arrayList.get(size)).intValue()).n();
                    if (n == -1 || n > i6) {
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
    public static android.graphics.Point a(boolean r3, int r4, int r5, int r6, int r7) {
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
            int r4 = e.j.a.a.w0.i0.a(r0, r6)
            r3.<init>(r5, r4)
            return r3
        L_0x0023:
            android.graphics.Point r5 = new android.graphics.Point
            int r3 = e.j.a.a.w0.i0.a(r3, r7)
            r5.<init>(r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.a(boolean, int, int, int, int):android.graphics.Point");
    }
}
