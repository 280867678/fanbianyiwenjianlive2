package com.google.android.exoplayer2.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.C5952ab;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.AbstractC6683d;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.google.android.exoplayer2.upstream.AbstractC6751c;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public class DefaultTrackSelector extends AbstractC6683d {

    /* renamed from: a */
    private static final float f21733a = 0.98f;

    /* renamed from: b */
    private static final int[] f21734b = new int[0];

    /* renamed from: c */
    private static final int f21735c = 1000;
    @AbstractC0209ag

    /* renamed from: d */
    private final AbstractC6687f.AbstractC6688a f21736d;

    /* renamed from: e */
    private final AtomicReference<Parameters> f21737e;

    /* renamed from: b */
    private static int m48415b(int i, int i2) {
        if (i == -1) {
            return i2 == -1 ? 0 : -1;
        }
        if (i2 == -1) {
            return 1;
        }
        return i - i2;
    }

    /* renamed from: b */
    protected static boolean m48413b(int i, boolean z) {
        int i2 = i & 7;
        return i2 == 4 || (z && i2 == 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static int m48407c(int i, int i2) {
        if (i > i2) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    /* renamed from: com.google.android.exoplayer2.trackselection.DefaultTrackSelector$c */
    /* loaded from: classes4.dex */
    public static final class C6675c {

        /* renamed from: a */
        private final SparseArray<Map<TrackGroupArray, SelectionOverride>> f21770a;

        /* renamed from: b */
        private final SparseBooleanArray f21771b;
        @AbstractC0209ag

        /* renamed from: c */
        private String f21772c;
        @AbstractC0209ag

        /* renamed from: d */
        private String f21773d;

        /* renamed from: e */
        private boolean f21774e;

        /* renamed from: f */
        private int f21775f;

        /* renamed from: g */
        private boolean f21776g;

        /* renamed from: h */
        private boolean f21777h;

        /* renamed from: i */
        private boolean f21778i;

        /* renamed from: j */
        private int f21779j;

        /* renamed from: k */
        private int f21780k;

        /* renamed from: l */
        private int f21781l;

        /* renamed from: m */
        private boolean f21782m;

        /* renamed from: n */
        private boolean f21783n;

        /* renamed from: o */
        private int f21784o;

        /* renamed from: p */
        private int f21785p;

        /* renamed from: q */
        private boolean f21786q;

        /* renamed from: r */
        private int f21787r;

        public C6675c() {
            this(Parameters.f21738a);
        }

        private C6675c(Parameters parameters) {
            this.f21770a = m48379a(parameters.f21755r);
            this.f21771b = parameters.f21756s.clone();
            this.f21772c = parameters.f21739b;
            this.f21773d = parameters.f21740c;
            this.f21774e = parameters.f21741d;
            this.f21775f = parameters.f21742e;
            this.f21776g = parameters.f21750m;
            this.f21777h = parameters.f21751n;
            this.f21778i = parameters.f21752o;
            this.f21779j = parameters.f21743f;
            this.f21780k = parameters.f21744g;
            this.f21781l = parameters.f21745h;
            this.f21782m = parameters.f21746i;
            this.f21783n = parameters.f21753p;
            this.f21784o = parameters.f21747j;
            this.f21785p = parameters.f21748k;
            this.f21786q = parameters.f21749l;
            this.f21787r = parameters.f21754q;
        }

        /* renamed from: a */
        public C6675c m48378a(String str) {
            this.f21772c = str;
            return this;
        }

        /* renamed from: b */
        public C6675c m48374b(String str) {
            this.f21773d = str;
            return this;
        }

        /* renamed from: a */
        public C6675c m48377a(boolean z) {
            this.f21774e = z;
            return this;
        }

        /* renamed from: a */
        public C6675c m48386a(int i) {
            this.f21775f = i;
            return this;
        }

        /* renamed from: b */
        public C6675c m48373b(boolean z) {
            this.f21776g = z;
            return this;
        }

        /* renamed from: c */
        public C6675c m48370c(boolean z) {
            this.f21777h = z;
            return this;
        }

        /* renamed from: d */
        public C6675c m48367d(boolean z) {
            this.f21778i = z;
            return this;
        }

        /* renamed from: a */
        public C6675c m48387a() {
            return m48385a(1279, 719);
        }

        /* renamed from: b */
        public C6675c m48376b() {
            return m48385a(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }

        /* renamed from: a */
        public C6675c m48385a(int i, int i2) {
            this.f21779j = i;
            this.f21780k = i2;
            return this;
        }

        /* renamed from: b */
        public C6675c m48375b(int i) {
            this.f21781l = i;
            return this;
        }

        /* renamed from: e */
        public C6675c m48365e(boolean z) {
            this.f21782m = z;
            return this;
        }

        /* renamed from: f */
        public C6675c m48364f(boolean z) {
            this.f21783n = z;
            return this;
        }

        /* renamed from: a */
        public C6675c m48380a(Context context, boolean z) {
            Point a = C6812ad.m47791a(context);
            return m48384a(a.x, a.y, z);
        }

        /* renamed from: c */
        public C6675c m48372c() {
            return m48384a(Integer.MAX_VALUE, Integer.MAX_VALUE, true);
        }

        /* renamed from: a */
        public C6675c m48384a(int i, int i2, boolean z) {
            this.f21784o = i;
            this.f21785p = i2;
            this.f21786q = z;
            return this;
        }

        /* renamed from: a */
        public final C6675c m48381a(int i, boolean z) {
            if (this.f21771b.get(i) == z) {
                return this;
            }
            if (z) {
                this.f21771b.put(i, true);
            } else {
                this.f21771b.delete(i);
            }
            return this;
        }

        /* renamed from: a */
        public final C6675c m48382a(int i, TrackGroupArray trackGroupArray, SelectionOverride selectionOverride) {
            Map<TrackGroupArray, SelectionOverride> map = this.f21770a.get(i);
            if (map == null) {
                map = new HashMap<>();
                this.f21770a.put(i, map);
            }
            if (map.containsKey(trackGroupArray) && C6812ad.m47778a(map.get(trackGroupArray), selectionOverride)) {
                return this;
            }
            map.put(trackGroupArray, selectionOverride);
            return this;
        }

        /* renamed from: a */
        public final C6675c m48383a(int i, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.f21770a.get(i);
            if (map != null && map.containsKey(trackGroupArray)) {
                map.remove(trackGroupArray);
                if (map.isEmpty()) {
                    this.f21770a.remove(i);
                }
            }
            return this;
        }

        /* renamed from: c */
        public final C6675c m48371c(int i) {
            Map<TrackGroupArray, SelectionOverride> map = this.f21770a.get(i);
            if (map != null && !map.isEmpty()) {
                this.f21770a.remove(i);
            }
            return this;
        }

        /* renamed from: d */
        public final C6675c m48369d() {
            if (this.f21770a.size() == 0) {
                return this;
            }
            this.f21770a.clear();
            return this;
        }

        /* renamed from: d */
        public C6675c m48368d(int i) {
            if (this.f21787r != i) {
                this.f21787r = i;
            }
            return this;
        }

        /* renamed from: e */
        public Parameters m48366e() {
            return new Parameters(this.f21770a, this.f21771b, this.f21772c, this.f21773d, this.f21774e, this.f21775f, this.f21776g, this.f21777h, this.f21778i, this.f21779j, this.f21780k, this.f21781l, this.f21782m, this.f21783n, this.f21784o, this.f21785p, this.f21786q, this.f21787r);
        }

        /* renamed from: a */
        private static SparseArray<Map<TrackGroupArray, SelectionOverride>> m48379a(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray) {
            SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray2 = new SparseArray<>();
            for (int i = 0; i < sparseArray.size(); i++) {
                sparseArray2.put(sparseArray.keyAt(i), new HashMap(sparseArray.valueAt(i)));
            }
            return sparseArray2;
        }
    }

    /* loaded from: classes4.dex */
    public static final class Parameters implements Parcelable {
        @AbstractC0209ag

        /* renamed from: b */
        public final String f21739b;
        @AbstractC0209ag

        /* renamed from: c */
        public final String f21740c;

        /* renamed from: d */
        public final boolean f21741d;

        /* renamed from: e */
        public final int f21742e;

        /* renamed from: f */
        public final int f21743f;

        /* renamed from: g */
        public final int f21744g;

        /* renamed from: h */
        public final int f21745h;

        /* renamed from: i */
        public final boolean f21746i;

        /* renamed from: j */
        public final int f21747j;

        /* renamed from: k */
        public final int f21748k;

        /* renamed from: l */
        public final boolean f21749l;

        /* renamed from: m */
        public final boolean f21750m;

        /* renamed from: n */
        public final boolean f21751n;

        /* renamed from: o */
        public final boolean f21752o;

        /* renamed from: p */
        public final boolean f21753p;

        /* renamed from: q */
        public final int f21754q;

        /* renamed from: r */
        private final SparseArray<Map<TrackGroupArray, SelectionOverride>> f21755r;

        /* renamed from: s */
        private final SparseBooleanArray f21756s;

        /* renamed from: a */
        public static final Parameters f21738a = new Parameters();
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

        Parameters(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray, SparseBooleanArray sparseBooleanArray, @AbstractC0209ag String str, @AbstractC0209ag String str2, boolean z, int i, boolean z2, boolean z3, boolean z4, int i2, int i3, int i4, boolean z5, boolean z6, int i5, int i6, boolean z7, int i7) {
            this.f21755r = sparseArray;
            this.f21756s = sparseBooleanArray;
            this.f21739b = C6812ad.m47750b(str);
            this.f21740c = C6812ad.m47750b(str2);
            this.f21741d = z;
            this.f21742e = i;
            this.f21750m = z2;
            this.f21751n = z3;
            this.f21752o = z4;
            this.f21743f = i2;
            this.f21744g = i3;
            this.f21745h = i4;
            this.f21746i = z5;
            this.f21753p = z6;
            this.f21747j = i5;
            this.f21748k = i6;
            this.f21749l = z7;
            this.f21754q = i7;
        }

        Parameters(Parcel parcel) {
            this.f21755r = m48401a(parcel);
            this.f21756s = parcel.readSparseBooleanArray();
            this.f21739b = parcel.readString();
            this.f21740c = parcel.readString();
            this.f21741d = C6812ad.m47785a(parcel);
            this.f21742e = parcel.readInt();
            this.f21750m = C6812ad.m47785a(parcel);
            this.f21751n = C6812ad.m47785a(parcel);
            this.f21752o = C6812ad.m47785a(parcel);
            this.f21743f = parcel.readInt();
            this.f21744g = parcel.readInt();
            this.f21745h = parcel.readInt();
            this.f21746i = C6812ad.m47785a(parcel);
            this.f21753p = C6812ad.m47785a(parcel);
            this.f21747j = parcel.readInt();
            this.f21748k = parcel.readInt();
            this.f21749l = C6812ad.m47785a(parcel);
            this.f21754q = parcel.readInt();
        }

        /* renamed from: a */
        public final boolean m48403a(int i) {
            return this.f21756s.get(i);
        }

        /* renamed from: a */
        public final boolean m48402a(int i, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.f21755r.get(i);
            return map != null && map.containsKey(trackGroupArray);
        }

        @AbstractC0209ag
        /* renamed from: b */
        public final SelectionOverride m48395b(int i, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.f21755r.get(i);
            if (map != null) {
                return map.get(trackGroupArray);
            }
            return null;
        }

        /* renamed from: a */
        public C6675c m48404a() {
            return new C6675c(this);
        }

        public boolean equals(@AbstractC0209ag Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Parameters parameters = (Parameters) obj;
            return this.f21741d == parameters.f21741d && this.f21742e == parameters.f21742e && this.f21750m == parameters.f21750m && this.f21751n == parameters.f21751n && this.f21752o == parameters.f21752o && this.f21743f == parameters.f21743f && this.f21744g == parameters.f21744g && this.f21746i == parameters.f21746i && this.f21753p == parameters.f21753p && this.f21749l == parameters.f21749l && this.f21747j == parameters.f21747j && this.f21748k == parameters.f21748k && this.f21745h == parameters.f21745h && this.f21754q == parameters.f21754q && TextUtils.equals(this.f21739b, parameters.f21739b) && TextUtils.equals(this.f21740c, parameters.f21740c) && m48398a(this.f21756s, parameters.f21756s) && m48399a(this.f21755r, parameters.f21755r);
        }

        public int hashCode() {
            int i = (((((((((((((((((((((((((((this.f21741d ? 1 : 0) * 31) + this.f21742e) * 31) + (this.f21750m ? 1 : 0)) * 31) + (this.f21751n ? 1 : 0)) * 31) + (this.f21752o ? 1 : 0)) * 31) + this.f21743f) * 31) + this.f21744g) * 31) + (this.f21746i ? 1 : 0)) * 31) + (this.f21753p ? 1 : 0)) * 31) + (this.f21749l ? 1 : 0)) * 31) + this.f21747j) * 31) + this.f21748k) * 31) + this.f21745h) * 31) + this.f21754q) * 31;
            String str = this.f21739b;
            int i2 = 0;
            int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f21740c;
            if (str2 != null) {
                i2 = str2.hashCode();
            }
            return hashCode + i2;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            m48400a(parcel, this.f21755r);
            parcel.writeSparseBooleanArray(this.f21756s);
            parcel.writeString(this.f21739b);
            parcel.writeString(this.f21740c);
            C6812ad.m47784a(parcel, this.f21741d);
            parcel.writeInt(this.f21742e);
            C6812ad.m47784a(parcel, this.f21750m);
            C6812ad.m47784a(parcel, this.f21751n);
            C6812ad.m47784a(parcel, this.f21752o);
            parcel.writeInt(this.f21743f);
            parcel.writeInt(this.f21744g);
            parcel.writeInt(this.f21745h);
            C6812ad.m47784a(parcel, this.f21746i);
            C6812ad.m47784a(parcel, this.f21753p);
            parcel.writeInt(this.f21747j);
            parcel.writeInt(this.f21748k);
            C6812ad.m47784a(parcel, this.f21749l);
            parcel.writeInt(this.f21754q);
        }

        /* renamed from: a */
        private static SparseArray<Map<TrackGroupArray, SelectionOverride>> m48401a(Parcel parcel) {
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
        private static void m48400a(Parcel parcel, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray) {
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
        private static boolean m48398a(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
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
        private static boolean m48399a(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (indexOfKey < 0 || !m48396a(sparseArray.valueAt(i), sparseArray2.valueAt(indexOfKey))) {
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
        private static boolean m48396a(java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride> r4, java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride> r5) {
            /*
                int r0 = r4.size()
                int r1 = r5.size()
                r2 = 0
                if (r1 == r0) goto Lc
                return r2
            Lc:
                java.util.Set r4 = r4.entrySet()
                java.util.Iterator r4 = r4.iterator()
            L14:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L3b
                java.lang.Object r0 = r4.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r1 = r0.getKey()
                com.google.android.exoplayer2.source.TrackGroupArray r1 = (com.google.android.exoplayer2.source.TrackGroupArray) r1
                boolean r3 = r5.containsKey(r1)
                if (r3 == 0) goto L3a
                java.lang.Object r0 = r0.getValue()
                java.lang.Object r1 = r5.get(r1)
                boolean r0 = com.google.android.exoplayer2.util.C6812ad.m47778a(r0, r1)
                if (r0 != 0) goto L14
            L3a:
                return r2
            L3b:
                r4 = 1
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.m48396a(java.util.Map, java.util.Map):boolean");
        }
    }

    /* loaded from: classes4.dex */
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
        public final int f21757a;

        /* renamed from: b */
        public final int[] f21758b;

        /* renamed from: c */
        public final int f21759c;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SelectionOverride(int i, int... iArr) {
            this.f21757a = i;
            this.f21758b = Arrays.copyOf(iArr, iArr.length);
            this.f21759c = iArr.length;
            Arrays.sort(this.f21758b);
        }

        SelectionOverride(Parcel parcel) {
            this.f21757a = parcel.readInt();
            this.f21759c = parcel.readByte();
            this.f21758b = new int[this.f21759c];
            parcel.readIntArray(this.f21758b);
        }

        /* renamed from: a */
        public boolean m48391a(int i) {
            for (int i2 : this.f21758b) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f21757a * 31) + Arrays.hashCode(this.f21758b);
        }

        public boolean equals(@AbstractC0209ag Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            SelectionOverride selectionOverride = (SelectionOverride) obj;
            return this.f21757a == selectionOverride.f21757a && Arrays.equals(this.f21758b, selectionOverride.f21758b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f21757a);
            parcel.writeInt(this.f21758b.length);
            parcel.writeIntArray(this.f21758b);
        }
    }

    public DefaultTrackSelector() {
        this((AbstractC6687f.AbstractC6688a) null);
    }

    public DefaultTrackSelector(AbstractC6751c cVar) {
        this(new C6676a.C6677a(cVar));
    }

    public DefaultTrackSelector(@AbstractC0209ag AbstractC6687f.AbstractC6688a aVar) {
        this.f21736d = aVar;
        this.f21737e = new AtomicReference<>(Parameters.f21738a);
    }

    /* renamed from: a */
    public void m48423a(Parameters parameters) {
        C6808a.m47828a(parameters);
        if (!this.f21737e.getAndSet(parameters).equals(parameters)) {
            m48316e();
        }
    }

    /* renamed from: a */
    public void m48422a(C6675c cVar) {
        m48423a(cVar.m48366e());
    }

    /* renamed from: a */
    public Parameters m48441a() {
        return this.f21737e.get();
    }

    /* renamed from: b */
    public C6675c m48417b() {
        return m48441a().m48404a();
    }

    @Deprecated
    /* renamed from: a */
    public final void m48435a(int i, boolean z) {
        m48422a(m48417b().m48381a(i, z));
    }

    @Deprecated
    /* renamed from: a */
    public final boolean m48440a(int i) {
        return m48441a().m48403a(i);
    }

    @Deprecated
    /* renamed from: a */
    public final void m48437a(int i, TrackGroupArray trackGroupArray, SelectionOverride selectionOverride) {
        m48422a(m48417b().m48382a(i, trackGroupArray, selectionOverride));
    }

    @Deprecated
    /* renamed from: a */
    public final boolean m48438a(int i, TrackGroupArray trackGroupArray) {
        return m48441a().m48402a(i, trackGroupArray);
    }

    @AbstractC0209ag
    @Deprecated
    /* renamed from: b */
    public final SelectionOverride m48414b(int i, TrackGroupArray trackGroupArray) {
        return m48441a().m48395b(i, trackGroupArray);
    }

    @Deprecated
    /* renamed from: c */
    public final void m48406c(int i, TrackGroupArray trackGroupArray) {
        m48422a(m48417b().m48383a(i, trackGroupArray));
    }

    @Deprecated
    /* renamed from: b */
    public final void m48416b(int i) {
        m48422a(m48417b().m48371c(i));
    }

    @Deprecated
    /* renamed from: c */
    public final void m48409c() {
        m48422a(m48417b().m48369d());
    }

    @Deprecated
    /* renamed from: c */
    public void m48408c(int i) {
        m48422a(m48417b().m48368d(i));
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6683d
    /* renamed from: a */
    protected final Pair<C5952ab[], AbstractC6687f[]> mo48356a(AbstractC6683d.C6684a aVar, int[][][] iArr, int[] iArr2) throws ExoPlaybackException {
        Parameters parameters = this.f21737e.get();
        int a = aVar.m48352a();
        AbstractC6687f[] a2 = m48421a(aVar, iArr, iArr2, parameters);
        for (int i = 0; i < a; i++) {
            if (parameters.m48403a(i)) {
                a2[i] = null;
            } else {
                TrackGroupArray b = aVar.m48346b(i);
                if (parameters.m48402a(i, b)) {
                    SelectionOverride b2 = parameters.m48395b(i, b);
                    if (b2 == null) {
                        a2[i] = null;
                    } else if (b2.f21759c == 1) {
                        a2[i] = new C6681c(b.m49634a(b2.f21757a), b2.f21758b[0]);
                    } else {
                        a2[i] = ((AbstractC6687f.AbstractC6688a) C6808a.m47828a(this.f21736d)).mo48322b(b.m49634a(b2.f21757a), b2.f21758b);
                    }
                }
            }
        }
        C5952ab[] abVarArr = new C5952ab[a];
        for (int i2 = 0; i2 < a; i2++) {
            abVarArr[i2] = !parameters.m48403a(i2) && (aVar.m48351a(i2) == 5 || a2[i2] != null) ? C5952ab.f17260a : null;
        }
        m48420a(aVar, iArr, abVarArr, a2, parameters.f21754q);
        return Pair.create(abVarArr, a2);
    }

    /* renamed from: a */
    protected AbstractC6687f[] m48421a(AbstractC6683d.C6684a aVar, int[][][] iArr, int[] iArr2, Parameters parameters) throws ExoPlaybackException {
        int a = aVar.m48352a();
        AbstractC6687f[] fVarArr = new AbstractC6687f[a];
        boolean z = false;
        int i = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i >= a) {
                break;
            }
            if (2 == aVar.m48351a(i)) {
                if (!z) {
                    fVarArr[i] = m48425a(aVar.m48346b(i), iArr[i], iArr2[i], parameters, this.f21736d);
                    z = fVarArr[i] != null;
                }
                if (aVar.m48346b(i).f19904b <= 0) {
                    z3 = false;
                }
                z2 |= z3;
            }
            i++;
        }
        boolean z4 = false;
        boolean z5 = false;
        for (int i2 = 0; i2 < a; i2++) {
            int a2 = aVar.m48351a(i2);
            if (a2 != 1) {
                if (a2 != 2) {
                    if (a2 != 3) {
                        fVarArr[i2] = m48436a(a2, aVar.m48346b(i2), iArr[i2], parameters);
                    } else if (!z5) {
                        fVarArr[i2] = m48424a(aVar.m48346b(i2), iArr[i2], parameters);
                        z5 = fVarArr[i2] != null;
                    }
                }
            } else if (!z4) {
                fVarArr[i2] = m48411b(aVar.m48346b(i2), iArr[i2], iArr2[i2], parameters, z2 ? null : this.f21736d);
                z4 = fVarArr[i2] != null;
            }
        }
        return fVarArr;
    }

    @AbstractC0209ag
    /* renamed from: a */
    protected AbstractC6687f m48425a(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, @AbstractC0209ag AbstractC6687f.AbstractC6688a aVar) throws ExoPlaybackException {
        AbstractC6687f c = (parameters.f21750m || aVar == null) ? null : m48405c(trackGroupArray, iArr, i, parameters, aVar);
        return c == null ? m48410b(trackGroupArray, iArr, parameters) : c;
    }

    @AbstractC0209ag
    /* renamed from: c */
    private static AbstractC6687f m48405c(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, AbstractC6687f.AbstractC6688a aVar) throws ExoPlaybackException {
        int i2 = parameters.f21752o ? 24 : 16;
        boolean z = parameters.f21751n && (i & i2) != 0;
        for (int i3 = 0; i3 < trackGroupArray.f19904b; i3++) {
            TrackGroup a = trackGroupArray.m49634a(i3);
            int[] a2 = m48426a(a, iArr[i3], z, i2, parameters.f21743f, parameters.f21744g, parameters.f21745h, parameters.f21747j, parameters.f21748k, parameters.f21749l);
            if (a2.length > 0) {
                return ((AbstractC6687f.AbstractC6688a) C6808a.m47828a(aVar)).mo48322b(a, a2);
            }
        }
        return null;
    }

    /* renamed from: a */
    private static int[] m48426a(TrackGroup trackGroup, int[] iArr, boolean z, int i, int i2, int i3, int i4, int i5, int i6, boolean z2) {
        String str;
        int a;
        if (trackGroup.f19900a < 2) {
            return f21734b;
        }
        List<Integer> a2 = m48430a(trackGroup, i5, i6, z2);
        if (a2.size() < 2) {
            return f21734b;
        }
        if (!z) {
            HashSet hashSet = new HashSet();
            String str2 = null;
            int i7 = 0;
            for (int i8 = 0; i8 < a2.size(); i8++) {
                String str3 = trackGroup.m49639a(a2.get(i8).intValue()).f17199h;
                if (hashSet.add(str3) && (a = m48429a(trackGroup, iArr, i, str3, i2, i3, i4, a2)) > i7) {
                    i7 = a;
                    str2 = str3;
                }
            }
            str = str2;
        } else {
            str = null;
        }
        m48412b(trackGroup, iArr, i, str, i2, i3, i4, a2);
        return a2.size() < 2 ? f21734b : C6812ad.m47771a(a2);
    }

    /* renamed from: a */
    private static int m48429a(TrackGroup trackGroup, int[] iArr, int i, @AbstractC0209ag String str, int i2, int i3, int i4, List<Integer> list) {
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            int intValue = list.get(i6).intValue();
            if (m48431a(trackGroup.m49639a(intValue), str, iArr[intValue], i, i2, i3, i4)) {
                i5++;
            }
        }
        return i5;
    }

    /* renamed from: b */
    private static void m48412b(TrackGroup trackGroup, int[] iArr, int i, @AbstractC0209ag String str, int i2, int i3, int i4, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int intValue = list.get(size).intValue();
            if (!m48431a(trackGroup.m49639a(intValue), str, iArr[intValue], i, i2, i3, i4)) {
                list.remove(size);
            }
        }
    }

    /* renamed from: a */
    private static boolean m48431a(Format format, @AbstractC0209ag String str, int i, int i2, int i3, int i4, int i5) {
        if (!m48413b(i, false) || (i & i2) == 0) {
            return false;
        }
        if (str != null && !C6812ad.m47778a((Object) format.f17199h, (Object) str)) {
            return false;
        }
        if (format.f17204m != -1 && format.f17204m > i3) {
            return false;
        }
        if (format.f17205n == -1 || format.f17205n <= i4) {
            return format.f17195d == -1 || format.f17195d <= i5;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x008e, code lost:
        if (m48415b(r2.f17195d, r14) < 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0090, code lost:
        r18 = true;
     */
    @android.support.annotation.AbstractC0209ag
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.trackselection.AbstractC6687f m48410b(com.google.android.exoplayer2.source.TrackGroupArray r19, int[][] r20, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r21) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.m48410b(com.google.android.exoplayer2.source.TrackGroupArray, int[][], com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters):com.google.android.exoplayer2.trackselection.f");
    }

    @AbstractC0209ag
    /* renamed from: b */
    protected AbstractC6687f m48411b(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, @AbstractC0209ag AbstractC6687f.AbstractC6688a aVar) throws ExoPlaybackException {
        C6674b bVar = null;
        int i2 = 0;
        int i3 = -1;
        int i4 = -1;
        while (i2 < trackGroupArray.f19904b) {
            TrackGroup a = trackGroupArray.m49634a(i2);
            int[] iArr2 = iArr[i2];
            int i5 = i4;
            C6674b bVar2 = bVar;
            int i6 = i3;
            for (int i7 = 0; i7 < a.f19900a; i7++) {
                if (m48413b(iArr2[i7], parameters.f21753p)) {
                    C6674b bVar3 = new C6674b(a.m49639a(i7), parameters, iArr2[i7]);
                    if (bVar2 == null || bVar3.compareTo(bVar2) > 0) {
                        i6 = i2;
                        i5 = i7;
                        bVar2 = bVar3;
                    }
                }
            }
            i2++;
            i3 = i6;
            bVar = bVar2;
            i4 = i5;
        }
        if (i3 == -1) {
            return null;
        }
        TrackGroup a2 = trackGroupArray.m49634a(i3);
        if (!parameters.f21750m && aVar != null) {
            int[] a3 = m48427a(a2, iArr[i3], parameters.f21751n);
            if (a3.length > 0) {
                return aVar.mo48322b(a2, a3);
            }
        }
        return new C6681c(a2, i4);
    }

    /* renamed from: a */
    private static int[] m48427a(TrackGroup trackGroup, int[] iArr, boolean z) {
        int a;
        HashSet hashSet = new HashSet();
        C6673a aVar = null;
        int i = 0;
        for (int i2 = 0; i2 < trackGroup.f19900a; i2++) {
            Format a2 = trackGroup.m49639a(i2);
            C6673a aVar2 = new C6673a(a2.f17212u, a2.f17213v, z ? null : a2.f17199h);
            if (hashSet.add(aVar2) && (a = m48428a(trackGroup, iArr, aVar2)) > i) {
                i = a;
                aVar = aVar2;
            }
        }
        if (i <= 1) {
            return f21734b;
        }
        int[] iArr2 = new int[i];
        int i3 = 0;
        for (int i4 = 0; i4 < trackGroup.f19900a; i4++) {
            if (m48433a(trackGroup.m49639a(i4), iArr[i4], (C6673a) C6808a.m47828a(aVar))) {
                i3++;
                iArr2[i3] = i4;
            }
        }
        return iArr2;
    }

    /* renamed from: a */
    private static int m48428a(TrackGroup trackGroup, int[] iArr, C6673a aVar) {
        int i = 0;
        for (int i2 = 0; i2 < trackGroup.f19900a; i2++) {
            if (m48433a(trackGroup.m49639a(i2), iArr[i2], aVar)) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: a */
    private static boolean m48433a(Format format, int i, C6673a aVar) {
        if (m48413b(i, false) && format.f17212u == aVar.f21760a && format.f17213v == aVar.f21761b) {
            return aVar.f21762c == null || TextUtils.equals(aVar.f21762c, format.f17199h);
        }
        return false;
    }

    @AbstractC0209ag
    /* renamed from: a */
    protected AbstractC6687f m48424a(TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) throws ExoPlaybackException {
        int i = 0;
        TrackGroup trackGroup = null;
        int i2 = 0;
        int i3 = 0;
        while (i < trackGroupArray.f19904b) {
            TrackGroup a = trackGroupArray.m49634a(i);
            int[] iArr2 = iArr[i];
            int i4 = i3;
            int i5 = i2;
            TrackGroup trackGroup2 = trackGroup;
            for (int i6 = 0; i6 < a.f19900a; i6++) {
                if (m48413b(iArr2[i6], parameters.f21753p)) {
                    Format a2 = a.m49639a(i6);
                    int i7 = a2.f17217z & (parameters.f21742e ^ (-1));
                    int i8 = 1;
                    boolean z = (i7 & 1) != 0;
                    boolean z2 = (i7 & 2) != 0;
                    boolean a3 = m48432a(a2, parameters.f21740c);
                    if (a3 || (parameters.f21741d && m48434a(a2))) {
                        i8 = (z ? 8 : !z2 ? 6 : 4) + (a3 ? 1 : 0);
                    } else if (z) {
                        i8 = 3;
                    } else if (z2) {
                        if (m48432a(a2, parameters.f21739b)) {
                            i8 = 2;
                        }
                    }
                    if (m48413b(iArr2[i6], false)) {
                        i8 += 1000;
                    }
                    if (i8 > i4) {
                        i5 = i6;
                        trackGroup2 = a;
                        i4 = i8;
                    }
                }
            }
            i++;
            trackGroup = trackGroup2;
            i2 = i5;
            i3 = i4;
        }
        if (trackGroup == null) {
            return null;
        }
        return new C6681c(trackGroup, i2);
    }

    @AbstractC0209ag
    /* renamed from: a */
    protected AbstractC6687f m48436a(int i, TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) throws ExoPlaybackException {
        TrackGroup trackGroup = null;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < trackGroupArray.f19904b) {
            TrackGroup a = trackGroupArray.m49634a(i2);
            int[] iArr2 = iArr[i2];
            int i5 = i4;
            int i6 = i3;
            TrackGroup trackGroup2 = trackGroup;
            for (int i7 = 0; i7 < a.f19900a; i7++) {
                if (m48413b(iArr2[i7], parameters.f21753p)) {
                    int i8 = 1;
                    if ((a.m49639a(i7).f17217z & 1) != 0) {
                        i8 = 2;
                    }
                    if (m48413b(iArr2[i7], false)) {
                        i8 += 1000;
                    }
                    if (i8 > i5) {
                        i6 = i7;
                        trackGroup2 = a;
                        i5 = i8;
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
        return new C6681c(trackGroup, i3);
    }

    /* renamed from: a */
    private static void m48420a(AbstractC6683d.C6684a aVar, int[][][] iArr, C5952ab[] abVarArr, AbstractC6687f[] fVarArr, int i) {
        boolean z;
        if (i != 0) {
            boolean z2 = false;
            int i2 = -1;
            int i3 = -1;
            for (int i4 = 0; i4 < aVar.m48352a(); i4++) {
                int a = aVar.m48351a(i4);
                AbstractC6687f fVar = fVarArr[i4];
                if ((a == 1 || a == 2) && fVar != null && m48418a(iArr[i4], aVar.m48346b(i4), fVar)) {
                    if (a == 1) {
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
                C5952ab abVar = new C5952ab(i);
                abVarArr[i3] = abVar;
                abVarArr[i2] = abVar;
            }
        }
    }

    /* renamed from: a */
    private static boolean m48418a(int[][] iArr, TrackGroupArray trackGroupArray, AbstractC6687f fVar) {
        if (fVar == null) {
            return false;
        }
        int a = trackGroupArray.m49633a(fVar.mo48326f());
        for (int i = 0; i < fVar.mo48325g(); i++) {
            if ((iArr[a][fVar.mo48331b(i)] & 32) != 32) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    protected static boolean m48434a(Format format) {
        return TextUtils.isEmpty(format.f17191A) || m48432a(format, C6011c.f17734ar);
    }

    /* renamed from: a */
    protected static boolean m48432a(Format format, @AbstractC0209ag String str) {
        return str != null && TextUtils.equals(str, C6812ad.m47750b(format.f17191A));
    }

    /* renamed from: a */
    private static List<Integer> m48430a(TrackGroup trackGroup, int i, int i2, boolean z) {
        ArrayList arrayList = new ArrayList(trackGroup.f19900a);
        for (int i3 = 0; i3 < trackGroup.f19900a; i3++) {
            arrayList.add(Integer.valueOf(i3));
        }
        if (!(i == Integer.MAX_VALUE || i2 == Integer.MAX_VALUE)) {
            int i4 = Integer.MAX_VALUE;
            for (int i5 = 0; i5 < trackGroup.f19900a; i5++) {
                Format a = trackGroup.m49639a(i5);
                if (a.f17204m > 0 && a.f17205n > 0) {
                    Point a2 = m48419a(z, i, i2, a.f17204m, a.f17205n);
                    int i6 = a.f17204m * a.f17205n;
                    if (a.f17204m >= ((int) (a2.x * f21733a)) && a.f17205n >= ((int) (a2.y * f21733a)) && i6 < i4) {
                        i4 = i6;
                    }
                }
            }
            if (i4 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int a3 = trackGroup.m49639a(((Integer) arrayList.get(size)).intValue()).m51146a();
                    if (a3 == -1 || a3 > i4) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x000d, code lost:
        if (r1 != r3) goto L11;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Point m48419a(boolean r3, int r4, int r5, int r6, int r7) {
        /*
            if (r3 == 0) goto L10
            r3 = 1
            r0 = 0
            if (r6 <= r7) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            if (r4 <= r5) goto Lc
            goto Ld
        Lc:
            r3 = 0
        Ld:
            if (r1 == r3) goto L10
            goto L13
        L10:
            r2 = r5
            r5 = r4
            r4 = r2
        L13:
            int r3 = r6 * r4
            int r0 = r7 * r5
            if (r3 < r0) goto L23
            android.graphics.Point r3 = new android.graphics.Point
            int r4 = com.google.android.exoplayer2.util.C6812ad.m47798a(r0, r6)
            r3.<init>(r5, r4)
            return r3
        L23:
            android.graphics.Point r5 = new android.graphics.Point
            int r3 = com.google.android.exoplayer2.util.C6812ad.m47798a(r3, r7)
            r5.<init>(r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.m48419a(boolean, int, int, int, int):android.graphics.Point");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.trackselection.DefaultTrackSelector$b */
    /* loaded from: classes4.dex */
    public static final class C6674b implements Comparable<C6674b> {

        /* renamed from: a */
        private final Parameters f21763a;

        /* renamed from: b */
        private final int f21764b;

        /* renamed from: c */
        private final int f21765c;

        /* renamed from: d */
        private final int f21766d;

        /* renamed from: e */
        private final int f21767e;

        /* renamed from: f */
        private final int f21768f;

        /* renamed from: g */
        private final int f21769g;

        public C6674b(Format format, Parameters parameters, int i) {
            this.f21763a = parameters;
            this.f21764b = DefaultTrackSelector.m48413b(i, false) ? 1 : 0;
            this.f21765c = DefaultTrackSelector.m48432a(format, parameters.f21739b) ? 1 : 0;
            this.f21766d = (format.f17217z & 1) == 0 ? 0 : 1;
            this.f21767e = format.f17212u;
            this.f21768f = format.f17213v;
            this.f21769g = format.f17195d;
        }

        /* renamed from: a */
        public int compareTo(C6674b bVar) {
            int c;
            int i = this.f21764b;
            int i2 = bVar.f21764b;
            if (i != i2) {
                return DefaultTrackSelector.m48407c(i, i2);
            }
            int i3 = this.f21765c;
            int i4 = bVar.f21765c;
            if (i3 != i4) {
                return DefaultTrackSelector.m48407c(i3, i4);
            }
            int i5 = this.f21766d;
            int i6 = bVar.f21766d;
            if (i5 != i6) {
                return DefaultTrackSelector.m48407c(i5, i6);
            }
            if (this.f21763a.f21750m) {
                return DefaultTrackSelector.m48407c(bVar.f21769g, this.f21769g);
            }
            int i7 = 1;
            if (this.f21764b != 1) {
                i7 = -1;
            }
            int i8 = this.f21767e;
            int i9 = bVar.f21767e;
            if (i8 != i9) {
                c = DefaultTrackSelector.m48407c(i8, i9);
            } else {
                int i10 = this.f21768f;
                int i11 = bVar.f21768f;
                c = i10 != i11 ? DefaultTrackSelector.m48407c(i10, i11) : DefaultTrackSelector.m48407c(this.f21769g, bVar.f21769g);
            }
            return i7 * c;
        }

        public boolean equals(@AbstractC0209ag Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C6674b bVar = (C6674b) obj;
            return this.f21764b == bVar.f21764b && this.f21765c == bVar.f21765c && this.f21766d == bVar.f21766d && this.f21767e == bVar.f21767e && this.f21768f == bVar.f21768f && this.f21769g == bVar.f21769g;
        }

        public int hashCode() {
            return (((((((((this.f21764b * 31) + this.f21765c) * 31) + this.f21766d) * 31) + this.f21767e) * 31) + this.f21768f) * 31) + this.f21769g;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.trackselection.DefaultTrackSelector$a */
    /* loaded from: classes4.dex */
    public static final class C6673a {

        /* renamed from: a */
        public final int f21760a;

        /* renamed from: b */
        public final int f21761b;
        @AbstractC0209ag

        /* renamed from: c */
        public final String f21762c;

        public C6673a(int i, int i2, @AbstractC0209ag String str) {
            this.f21760a = i;
            this.f21761b = i2;
            this.f21762c = str;
        }

        public boolean equals(@AbstractC0209ag Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C6673a aVar = (C6673a) obj;
            return this.f21760a == aVar.f21760a && this.f21761b == aVar.f21761b && TextUtils.equals(this.f21762c, aVar.f21762c);
        }

        public int hashCode() {
            int i = ((this.f21760a * 31) + this.f21761b) * 31;
            String str = this.f21762c;
            return i + (str != null ? str.hashCode() : 0);
        }
    }
}
