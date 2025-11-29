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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p067e.p170j.p171a.p172a.RendererConfiguration;
import p067e.p170j.p171a.p172a.p214t0.AbstractC4604f;
import p067e.p170j.p171a.p172a.p214t0.AdaptiveTrackSelection;
import p067e.p170j.p171a.p172a.p214t0.FixedTrackSelection;
import p067e.p170j.p171a.p172a.p214t0.MappingTrackSelector;
import p067e.p170j.p171a.p172a.p217v0.BandwidthMeter;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* loaded from: classes.dex */
public class DefaultTrackSelector extends MappingTrackSelector {

    /* renamed from: e */
    public static final int[] f3553e = new int[0];

    /* renamed from: c */
    public final AbstractC4604f.AbstractC4605a f3554c;

    /* renamed from: d */
    public final AtomicReference<Parameters> f3555d;

    /* loaded from: classes.dex */
    public static final class Parameters implements Parcelable {

        /* renamed from: b */
        public final SparseArray<Map<TrackGroupArray, SelectionOverride>> f3557b;

        /* renamed from: c */
        public final SparseBooleanArray f3558c;
        @Nullable

        /* renamed from: d */
        public final String f3559d;
        @Nullable

        /* renamed from: e */
        public final String f3560e;

        /* renamed from: f */
        public final boolean f3561f;

        /* renamed from: g */
        public final int f3562g;

        /* renamed from: h */
        public final int f3563h;

        /* renamed from: i */
        public final int f3564i;

        /* renamed from: j */
        public final int f3565j;

        /* renamed from: k */
        public final int f3566k;

        /* renamed from: l */
        public final boolean f3567l;

        /* renamed from: m */
        public final int f3568m;

        /* renamed from: n */
        public final int f3569n;

        /* renamed from: o */
        public final boolean f3570o;

        /* renamed from: p */
        public final boolean f3571p;

        /* renamed from: q */
        public final boolean f3572q;

        /* renamed from: r */
        public final boolean f3573r;

        /* renamed from: s */
        public final boolean f3574s;

        /* renamed from: t */
        public final boolean f3575t;

        /* renamed from: u */
        public final int f3576u;

        /* renamed from: v */
        public static final Parameters f3556v = new Parameters();
        public static final Parcelable.Creator<Parameters> CREATOR = new C1486a();

        /* renamed from: com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters$a */
        /* loaded from: classes.dex */
        public static class C1486a implements Parcelable.Creator<Parameters> {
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

        public Parameters() {
            this(new SparseArray(), new SparseBooleanArray(), null, null, false, 0, false, false, false, true, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, true, true, Integer.MAX_VALUE, Integer.MAX_VALUE, true, 0);
        }

        /* renamed from: a */
        public final boolean m19043a(int i) {
            return this.f3558c.get(i);
        }

        /* renamed from: b */
        public final boolean m19036b(int i, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.f3557b.get(i);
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
            return this.f3561f == parameters.f3561f && this.f3562g == parameters.f3562g && this.f3571p == parameters.f3571p && this.f3572q == parameters.f3572q && this.f3573r == parameters.f3573r && this.f3574s == parameters.f3574s && this.f3563h == parameters.f3563h && this.f3564i == parameters.f3564i && this.f3565j == parameters.f3565j && this.f3567l == parameters.f3567l && this.f3575t == parameters.f3575t && this.f3570o == parameters.f3570o && this.f3568m == parameters.f3568m && this.f3569n == parameters.f3569n && this.f3566k == parameters.f3566k && this.f3576u == parameters.f3576u && TextUtils.equals(this.f3559d, parameters.f3559d) && TextUtils.equals(this.f3560e, parameters.f3560e) && m19038a(this.f3558c, parameters.f3558c) && m19039a(this.f3557b, parameters.f3557b);
        }

        public int hashCode() {
            int i = (((((((((((((((((((((((((((((((this.f3561f ? 1 : 0) * 31) + this.f3562g) * 31) + (this.f3571p ? 1 : 0)) * 31) + (this.f3572q ? 1 : 0)) * 31) + (this.f3573r ? 1 : 0)) * 31) + (this.f3574s ? 1 : 0)) * 31) + this.f3563h) * 31) + this.f3564i) * 31) + this.f3565j) * 31) + (this.f3567l ? 1 : 0)) * 31) + (this.f3575t ? 1 : 0)) * 31) + (this.f3570o ? 1 : 0)) * 31) + this.f3568m) * 31) + this.f3569n) * 31) + this.f3566k) * 31) + this.f3576u) * 31;
            String str = this.f3559d;
            int i2 = 0;
            int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f3560e;
            if (str2 != null) {
                i2 = str2.hashCode();
            }
            return hashCode + i2;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            m19040a(parcel, this.f3557b);
            parcel.writeSparseBooleanArray(this.f3558c);
            parcel.writeString(this.f3559d);
            parcel.writeString(this.f3560e);
            C4643i0.m6269a(parcel, this.f3561f);
            parcel.writeInt(this.f3562g);
            C4643i0.m6269a(parcel, this.f3571p);
            C4643i0.m6269a(parcel, this.f3572q);
            C4643i0.m6269a(parcel, this.f3573r);
            C4643i0.m6269a(parcel, this.f3574s);
            parcel.writeInt(this.f3563h);
            parcel.writeInt(this.f3564i);
            parcel.writeInt(this.f3565j);
            parcel.writeInt(this.f3566k);
            C4643i0.m6269a(parcel, this.f3567l);
            C4643i0.m6269a(parcel, this.f3575t);
            parcel.writeInt(this.f3568m);
            parcel.writeInt(this.f3569n);
            C4643i0.m6269a(parcel, this.f3570o);
            parcel.writeInt(this.f3576u);
        }

        public Parameters(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray, SparseBooleanArray sparseBooleanArray, @Nullable String str, @Nullable String str2, boolean z, int i, boolean z2, boolean z3, boolean z4, boolean z5, int i2, int i3, int i4, int i5, boolean z6, boolean z7, int i6, int i7, boolean z8, int i8) {
            this.f3557b = sparseArray;
            this.f3558c = sparseBooleanArray;
            this.f3559d = C4643i0.m6224f(str);
            this.f3560e = C4643i0.m6224f(str2);
            this.f3561f = z;
            this.f3562g = i;
            this.f3571p = z2;
            this.f3572q = z3;
            this.f3573r = z4;
            this.f3574s = z5;
            this.f3563h = i2;
            this.f3564i = i3;
            this.f3565j = i4;
            this.f3566k = i5;
            this.f3567l = z6;
            this.f3575t = z7;
            this.f3568m = i6;
            this.f3569n = i7;
            this.f3570o = z8;
            this.f3576u = i8;
        }

        @Nullable
        /* renamed from: a */
        public final SelectionOverride m19042a(int i, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.f3557b.get(i);
            if (map != null) {
                return map.get(trackGroupArray);
            }
            return null;
        }

        /* renamed from: a */
        public static SparseArray<Map<TrackGroupArray, SelectionOverride>> m19041a(Parcel parcel) {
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
        public static void m19040a(Parcel parcel, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray) {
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

        public Parameters(Parcel parcel) {
            this.f3557b = m19041a(parcel);
            this.f3558c = parcel.readSparseBooleanArray();
            this.f3559d = parcel.readString();
            this.f3560e = parcel.readString();
            this.f3561f = C4643i0.m6270a(parcel);
            this.f3562g = parcel.readInt();
            this.f3571p = C4643i0.m6270a(parcel);
            this.f3572q = C4643i0.m6270a(parcel);
            this.f3573r = C4643i0.m6270a(parcel);
            this.f3574s = C4643i0.m6270a(parcel);
            this.f3563h = parcel.readInt();
            this.f3564i = parcel.readInt();
            this.f3565j = parcel.readInt();
            this.f3566k = parcel.readInt();
            this.f3567l = C4643i0.m6270a(parcel);
            this.f3575t = C4643i0.m6270a(parcel);
            this.f3568m = parcel.readInt();
            this.f3569n = parcel.readInt();
            this.f3570o = C4643i0.m6270a(parcel);
            this.f3576u = parcel.readInt();
        }

        /* renamed from: a */
        public static boolean m19038a(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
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
        public static boolean m19039a(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (indexOfKey < 0 || !m19037a(sparseArray.valueAt(i), sparseArray2.valueAt(indexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static boolean m19037a(Map<TrackGroupArray, SelectionOverride> map, Map<TrackGroupArray, SelectionOverride> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<TrackGroupArray, SelectionOverride> entry : map.entrySet()) {
                TrackGroupArray key = entry.getKey();
                if (!map2.containsKey(key) || !C4643i0.m6264a(entry.getValue(), map2.get(key))) {
                    return false;
                }
                while (r4.hasNext()) {
                }
            }
            return true;
        }
    }

    /* renamed from: com.google.android.exoplayer2.trackselection.DefaultTrackSelector$a */
    /* loaded from: classes.dex */
    public static final class C1488a {

        /* renamed from: a */
        public final int f3580a;

        /* renamed from: b */
        public final int f3581b;
        @Nullable

        /* renamed from: c */
        public final String f3582c;

        public C1488a(int i, int i2, @Nullable String str) {
            this.f3580a = i;
            this.f3581b = i2;
            this.f3582c = str;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C1488a.class != obj.getClass()) {
                return false;
            }
            C1488a aVar = (C1488a) obj;
            return this.f3580a == aVar.f3580a && this.f3581b == aVar.f3581b && TextUtils.equals(this.f3582c, aVar.f3582c);
        }

        public int hashCode() {
            int i = ((this.f3580a * 31) + this.f3581b) * 31;
            String str = this.f3582c;
            return i + (str != null ? str.hashCode() : 0);
        }
    }

    /* renamed from: com.google.android.exoplayer2.trackselection.DefaultTrackSelector$b */
    /* loaded from: classes.dex */
    public static final class C1489b implements Comparable<C1489b> {

        /* renamed from: b */
        public final Parameters f3583b;

        /* renamed from: c */
        public final int f3584c;

        /* renamed from: d */
        public final int f3585d;

        /* renamed from: e */
        public final int f3586e;

        /* renamed from: f */
        public final int f3587f;

        /* renamed from: g */
        public final int f3588g;

        /* renamed from: h */
        public final int f3589h;

        public C1489b(Format format, Parameters parameters, int i) {
            this.f3583b = parameters;
            this.f3584c = DefaultTrackSelector.m19066a(i, false) ? 1 : 0;
            this.f3585d = DefaultTrackSelector.m19063a(format, parameters.f3559d) ? 1 : 0;
            this.f3586e = (format.f3268z & 1) == 0 ? 0 : 1;
            this.f3587f = format.f3263u;
            this.f3588g = format.f3264v;
            this.f3589h = format.f3246d;
        }

        /* renamed from: a */
        public int compareTo(@NonNull C1489b bVar) {
            int c;
            int i = this.f3584c;
            int i2 = bVar.f3584c;
            if (i != i2) {
                return DefaultTrackSelector.m19044c(i, i2);
            }
            int i3 = this.f3585d;
            int i4 = bVar.f3585d;
            if (i3 != i4) {
                return DefaultTrackSelector.m19044c(i3, i4);
            }
            int i5 = this.f3586e;
            int i6 = bVar.f3586e;
            if (i5 != i6) {
                return DefaultTrackSelector.m19044c(i5, i6);
            }
            if (this.f3583b.f3571p) {
                return DefaultTrackSelector.m19044c(bVar.f3589h, this.f3589h);
            }
            int i7 = 1;
            if (i != 1) {
                i7 = -1;
            }
            int i8 = this.f3587f;
            int i9 = bVar.f3587f;
            if (i8 != i9) {
                c = DefaultTrackSelector.m19044c(i8, i9);
            } else {
                int i10 = this.f3588g;
                int i11 = bVar.f3588g;
                c = i10 != i11 ? DefaultTrackSelector.m19044c(i10, i11) : DefaultTrackSelector.m19044c(this.f3589h, bVar.f3589h);
            }
            return i7 * c;
        }
    }

    public DefaultTrackSelector() {
        this(new AdaptiveTrackSelection.C4600a());
    }

    /* renamed from: a */
    public static boolean m19066a(int i, boolean z) {
        int i2 = i & 7;
        return i2 == 4 || (z && i2 == 3);
    }

    /* renamed from: b */
    public static int m19049b(int i, int i2) {
        if (i == -1) {
            return i2 == -1 ? 0 : -1;
        }
        if (i2 == -1) {
            return 1;
        }
        return i - i2;
    }

    /* renamed from: c */
    public static int m19044c(int i, int i2) {
        if (i > i2) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    @Nullable
    /* renamed from: b */
    public AbstractC4604f m19047b(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, @Nullable AbstractC4604f.AbstractC4605a aVar) throws ExoPlaybackException {
        AbstractC4604f a = (parameters.f3572q || parameters.f3571p || aVar == null) ? null : m19055a(trackGroupArray, iArr, i, parameters, aVar, m6634a());
        return a == null ? m19046b(trackGroupArray, iArr, parameters) : a;
    }

    /* renamed from: c */
    public Parameters m19045c() {
        return this.f3555d.get();
    }

    public DefaultTrackSelector(AbstractC4604f.AbstractC4605a aVar) {
        this.f3554c = aVar;
        this.f3555d = new AtomicReference<>(Parameters.f3556v);
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.MappingTrackSelector
    /* renamed from: a */
    public final Pair<RendererConfiguration[], AbstractC4604f[]> mo6669a(MappingTrackSelector.C4603a aVar, int[][][] iArr, int[] iArr2) throws ExoPlaybackException {
        Parameters parameters = this.f3555d.get();
        int a = aVar.m6665a();
        AbstractC4604f[] a2 = m19053a(aVar, iArr, iArr2, parameters);
        for (int i = 0; i < a; i++) {
            if (parameters.m19043a(i)) {
                a2[i] = null;
            } else {
                TrackGroupArray b = aVar.m6659b(i);
                if (parameters.m19036b(i, b)) {
                    SelectionOverride a3 = parameters.m19042a(i, b);
                    if (a3 == null) {
                        a2[i] = null;
                    } else if (a3.f3579d == 1) {
                        a2[i] = new FixedTrackSelection(b.m19093a(a3.f3577b), a3.f3578c[0]);
                    } else {
                        AbstractC4604f.AbstractC4605a aVar2 = this.f3554c;
                        Assertions.m6345a(aVar2);
                        a2[i] = aVar2.mo6637a(b.m19093a(a3.f3577b), m6634a(), a3.f3578c);
                    }
                }
            }
        }
        RendererConfiguration[] c0VarArr = new RendererConfiguration[a];
        for (int i2 = 0; i2 < a; i2++) {
            c0VarArr[i2] = !parameters.m19043a(i2) && (aVar.m6664a(i2) == 6 || a2[i2] != null) ? RendererConfiguration.f13358b : null;
        }
        m19052a(aVar, iArr, c0VarArr, a2, parameters.f3576u);
        return Pair.create(c0VarArr, a2);
    }

    /* loaded from: classes.dex */
    public static final class SelectionOverride implements Parcelable {
        public static final Parcelable.Creator<SelectionOverride> CREATOR = new C1487a();

        /* renamed from: b */
        public final int f3577b;

        /* renamed from: c */
        public final int[] f3578c;

        /* renamed from: d */
        public final int f3579d;

        /* renamed from: com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride$a */
        /* loaded from: classes.dex */
        public static class C1487a implements Parcelable.Creator<SelectionOverride> {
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
            this.f3577b = i;
            this.f3578c = Arrays.copyOf(iArr, iArr.length);
            this.f3579d = iArr.length;
            Arrays.sort(this.f3578c);
        }

        /* renamed from: a */
        public boolean m19035a(int i) {
            for (int i2 : this.f3578c) {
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
            return this.f3577b == selectionOverride.f3577b && Arrays.equals(this.f3578c, selectionOverride.f3578c);
        }

        public int hashCode() {
            return (this.f3577b * 31) + Arrays.hashCode(this.f3578c);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f3577b);
            parcel.writeInt(this.f3578c.length);
            parcel.writeIntArray(this.f3578c);
        }

        public SelectionOverride(Parcel parcel) {
            this.f3577b = parcel.readInt();
            this.f3579d = parcel.readByte();
            this.f3578c = new int[this.f3579d];
            parcel.readIntArray(this.f3578c);
        }
    }

    /* renamed from: b */
    public static int m19048b(TrackGroup trackGroup, int[] iArr, int i, @Nullable String str, int i2, int i3, int i4, int i5, List<Integer> list) {
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            int intValue = list.get(i7).intValue();
            if (m19062a(trackGroup.m19095a(intValue), str, iArr[intValue], i, i2, i3, i4, i5)) {
                i6++;
            }
        }
        return i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0097, code lost:
        if (m19049b(r2.f3246d, r14) < 0) goto L_0x0099;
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
    @Nullable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC4604f m19046b(TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) {
        boolean z;
        int i;
        boolean a;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        TrackGroupArray trackGroupArray2 = trackGroupArray;
        int i6 = -1;
        int i7 = 0;
        TrackGroup trackGroup = null;
        int i8 = 0;
        int i9 = 0;
        int i10 = -1;
        int i11 = -1;
        while (i7 < trackGroupArray2.f3518b) {
            TrackGroup a2 = trackGroupArray2.m19093a(i7);
            List<Integer> a3 = m19061a(a2, parameters.f3568m, parameters.f3569n, parameters.f3570o);
            int[] iArr2 = iArr[i7];
            int i12 = i8;
            TrackGroup trackGroup2 = trackGroup;
            int i13 = 0;
            while (i13 < a2.f3514b) {
                if (m19066a(iArr2[i13], parameters.f3575t)) {
                    Format a4 = a2.m19095a(i13);
                    if (a3.contains(Integer.valueOf(i13)) && (((i3 = a4.f3255m) == i6 || i3 <= parameters.f3563h) && ((i4 = a4.f3256n) == i6 || i4 <= parameters.f3564i))) {
                        float f = a4.f3257o;
                        if ((f == -1.0f || f <= parameters.f3565j) && ((i5 = a4.f3246d) == i6 || i5 <= parameters.f3566k)) {
                            z = true;
                            if (!z || parameters.f3567l) {
                                i = !z ? 2 : 1;
                                a = m19066a(iArr2[i13], false);
                                if (a) {
                                    i += 1000;
                                }
                                z2 = i <= i9;
                                if (i == i9) {
                                    if (!parameters.f3571p) {
                                        int n = a4.m19248n();
                                        if (n != i10) {
                                            i2 = m19049b(n, i10);
                                        } else {
                                            i2 = m19049b(a4.f3246d, i11);
                                        }
                                        if (a) {
                                        }
                                        z2 = false;
                                    }
                                }
                                if (!z2) {
                                    i11 = a4.f3246d;
                                    i10 = a4.m19248n();
                                    i12 = i13;
                                    trackGroup2 = a2;
                                    i9 = i;
                                }
                            }
                        }
                    }
                    z = false;
                    if (!z) {
                    }
                    if (!z) {
                    }
                    a = m19066a(iArr2[i13], false);
                    if (a) {
                    }
                    if (i <= i9) {
                    }
                    if (i == i9) {
                    }
                    if (!z2) {
                    }
                }
                i13++;
                i6 = -1;
            }
            i7++;
            i6 = -1;
            trackGroupArray2 = trackGroupArray;
            trackGroup = trackGroup2;
            i8 = i12;
            i9 = i9;
            i10 = i10;
            i11 = i11;
        }
        if (trackGroup == null) {
            return null;
        }
        return new FixedTrackSelection(trackGroup, i8);
    }

    /* renamed from: a */
    public AbstractC4604f[] m19053a(MappingTrackSelector.C4603a aVar, int[][][] iArr, int[] iArr2, Parameters parameters) throws ExoPlaybackException {
        int i;
        int i2;
        int a = aVar.m6665a();
        AbstractC4604f[] fVarArr = new AbstractC4604f[a];
        int i3 = 0;
        boolean z = false;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i = 2;
            i2 = 1;
            if (i4 >= a) {
                break;
            }
            if (2 == aVar.m6664a(i4)) {
                if (!z) {
                    fVarArr[i4] = m19047b(aVar.m6659b(i4), iArr[i4], iArr2[i4], parameters, this.f3554c);
                    z = fVarArr[i4] != null;
                }
                if (aVar.m6659b(i4).f3518b <= 0) {
                    i2 = 0;
                }
                i5 |= i2;
            }
            i4++;
        }
        C1489b bVar = null;
        int i6 = -1;
        int i7 = -1;
        int i8 = Integer.MIN_VALUE;
        while (i3 < a) {
            int a2 = aVar.m6664a(i3);
            if (a2 != i2) {
                if (a2 != i) {
                    if (a2 != 3) {
                        fVarArr[i3] = m19067a(a2, aVar.m6659b(i3), iArr[i3], parameters);
                    } else {
                        Pair<AbstractC4604f, Integer> a3 = m19054a(aVar.m6659b(i3), iArr[i3], parameters);
                        if (a3 != null && ((Integer) a3.second).intValue() > i8) {
                            if (i7 != -1) {
                                fVarArr[i7] = null;
                            }
                            fVarArr[i3] = (AbstractC4604f) a3.first;
                            i8 = ((Integer) a3.second).intValue();
                            i7 = i3;
                            i3++;
                            i = 2;
                            i2 = 1;
                        }
                    }
                }
                i6 = i6;
                bVar = bVar;
                i7 = i7;
                i8 = i8;
            } else {
                i6 = i6;
                bVar = bVar;
                i7 = i7;
                i8 = i8;
                Pair<AbstractC4604f, C1489b> a4 = m19056a(aVar.m6659b(i3), iArr[i3], iArr2[i3], parameters, i5 != 0 ? null : this.f3554c);
                if (a4 != null && (bVar == null || ((C1489b) a4.second).compareTo(bVar) > 0)) {
                    if (i6 != -1) {
                        fVarArr[i6] = null;
                    }
                    fVarArr[i3] = (AbstractC4604f) a4.first;
                    bVar = (C1489b) a4.second;
                    i6 = i3;
                    i3++;
                    i = 2;
                    i2 = 1;
                }
            }
            i3++;
            i = 2;
            i2 = 1;
        }
        return fVarArr;
    }

    @Nullable
    /* renamed from: a */
    public static AbstractC4604f m19055a(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, AbstractC4604f.AbstractC4605a aVar, BandwidthMeter eVar) throws ExoPlaybackException {
        TrackGroupArray trackGroupArray2 = trackGroupArray;
        int i2 = parameters.f3574s ? 24 : 16;
        boolean z = parameters.f3573r && (i & i2) != 0;
        int i3 = 0;
        while (i3 < trackGroupArray2.f3518b) {
            TrackGroup a = trackGroupArray2.m19093a(i3);
            int[] a2 = m19057a(a, iArr[i3], z, i2, parameters.f3563h, parameters.f3564i, parameters.f3565j, parameters.f3566k, parameters.f3568m, parameters.f3569n, parameters.f3570o);
            if (a2.length > 0) {
                Assertions.m6345a(aVar);
                return aVar.mo6637a(a, eVar, a2);
            }
            i3++;
            trackGroupArray2 = trackGroupArray;
        }
        return null;
    }

    /* renamed from: a */
    public static int[] m19057a(TrackGroup trackGroup, int[] iArr, boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z2) {
        String str;
        int b;
        if (trackGroup.f3514b < 2) {
            return f3553e;
        }
        List<Integer> a = m19061a(trackGroup, i6, i7, z2);
        if (a.size() < 2) {
            return f3553e;
        }
        if (!z) {
            HashSet hashSet = new HashSet();
            String str2 = null;
            int i8 = 0;
            for (int i9 = 0; i9 < a.size(); i9++) {
                String str3 = trackGroup.m19095a(a.get(i9).intValue()).f3250h;
                if (hashSet.add(str3) && (b = m19048b(trackGroup, iArr, i, str3, i2, i3, i4, i5, a)) > i8) {
                    i8 = b;
                    str2 = str3;
                }
            }
            str = str2;
        } else {
            str = null;
        }
        m19060a(trackGroup, iArr, i, str, i2, i3, i4, i5, a);
        return a.size() < 2 ? f3553e : C4643i0.m6256a(a);
    }

    /* renamed from: a */
    public static void m19060a(TrackGroup trackGroup, int[] iArr, int i, @Nullable String str, int i2, int i3, int i4, int i5, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int intValue = list.get(size).intValue();
            if (!m19062a(trackGroup.m19095a(intValue), str, iArr[intValue], i, i2, i3, i4, i5)) {
                list.remove(size);
            }
        }
    }

    /* renamed from: a */
    public static boolean m19062a(Format format, @Nullable String str, int i, int i2, int i3, int i4, int i5, int i6) {
        if (!m19066a(i, false) || (i & i2) == 0) {
            return false;
        }
        if (str != null && !C4643i0.m6264a((Object) format.f3250h, (Object) str)) {
            return false;
        }
        int i7 = format.f3255m;
        if (i7 != -1 && i7 > i3) {
            return false;
        }
        int i8 = format.f3256n;
        if (i8 != -1 && i8 > i4) {
            return false;
        }
        float f = format.f3257o;
        if (f != -1.0f && f > i5) {
            return false;
        }
        int i9 = format.f3246d;
        return i9 == -1 || i9 <= i6;
    }

    @Nullable
    /* renamed from: a */
    public Pair<AbstractC4604f, C1489b> m19056a(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, @Nullable AbstractC4604f.AbstractC4605a aVar) throws ExoPlaybackException {
        AbstractC4604f fVar = null;
        C1489b bVar = null;
        int i2 = 0;
        int i3 = -1;
        int i4 = -1;
        while (i2 < trackGroupArray.f3518b) {
            TrackGroup a = trackGroupArray.m19093a(i2);
            int[] iArr2 = iArr[i2];
            int i5 = i4;
            C1489b bVar2 = bVar;
            int i6 = i3;
            for (int i7 = 0; i7 < a.f3514b; i7++) {
                if (m19066a(iArr2[i7], parameters.f3575t)) {
                    C1489b bVar3 = new C1489b(a.m19095a(i7), parameters, iArr2[i7]);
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
        TrackGroup a2 = trackGroupArray.m19093a(i3);
        if (!parameters.f3572q && !parameters.f3571p && aVar != null) {
            int[] a3 = m19058a(a2, iArr[i3], parameters.f3573r);
            if (a3.length > 0) {
                fVar = aVar.mo6637a(a2, m6634a(), a3);
            }
        }
        if (fVar == null) {
            fVar = new FixedTrackSelection(a2, i4);
        }
        Assertions.m6345a(bVar);
        return Pair.create(fVar, bVar);
    }

    /* renamed from: a */
    public static int[] m19058a(TrackGroup trackGroup, int[] iArr, boolean z) {
        int a;
        HashSet hashSet = new HashSet();
        C1488a aVar = null;
        int i = 0;
        for (int i2 = 0; i2 < trackGroup.f3514b; i2++) {
            Format a2 = trackGroup.m19095a(i2);
            C1488a aVar2 = new C1488a(a2.f3263u, a2.f3264v, z ? null : a2.f3250h);
            if (hashSet.add(aVar2) && (a = m19059a(trackGroup, iArr, aVar2)) > i) {
                i = a;
                aVar = aVar2;
            }
        }
        if (i <= 1) {
            return f3553e;
        }
        int[] iArr2 = new int[i];
        int i3 = 0;
        for (int i4 = 0; i4 < trackGroup.f3514b; i4++) {
            Format a3 = trackGroup.m19095a(i4);
            int i5 = iArr[i4];
            Assertions.m6345a(aVar);
            if (m19064a(a3, i5, aVar)) {
                i3++;
                iArr2[i3] = i4;
            }
        }
        return iArr2;
    }

    /* renamed from: a */
    public static int m19059a(TrackGroup trackGroup, int[] iArr, C1488a aVar) {
        int i = 0;
        for (int i2 = 0; i2 < trackGroup.f3514b; i2++) {
            if (m19064a(trackGroup.m19095a(i2), iArr[i2], aVar)) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: a */
    public static boolean m19064a(Format format, int i, C1488a aVar) {
        if (!m19066a(i, false) || format.f3263u != aVar.f3580a || format.f3264v != aVar.f3581b) {
            return false;
        }
        String str = aVar.f3582c;
        return str == null || TextUtils.equals(str, format.f3250h);
    }

    @Nullable
    /* renamed from: a */
    public Pair<AbstractC4604f, Integer> m19054a(TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) throws ExoPlaybackException {
        int i = 0;
        TrackGroup trackGroup = null;
        int i2 = 0;
        int i3 = 0;
        while (i < trackGroupArray.f3518b) {
            TrackGroup a = trackGroupArray.m19093a(i);
            int[] iArr2 = iArr[i];
            int i4 = i3;
            int i5 = i2;
            TrackGroup trackGroup2 = trackGroup;
            for (int i6 = 0; i6 < a.f3514b; i6++) {
                if (m19066a(iArr2[i6], parameters.f3575t)) {
                    Format a2 = a.m19095a(i6);
                    int i7 = a2.f3268z & (parameters.f3562g ^ (-1));
                    int i8 = 1;
                    boolean z = (i7 & 1) != 0;
                    boolean z2 = (i7 & 2) != 0;
                    boolean a3 = m19063a(a2, parameters.f3560e);
                    if (a3 || (parameters.f3561f && m19065a(a2))) {
                        i8 = (z ? 8 : !z2 ? 6 : 4) + (a3 ? 1 : 0);
                    } else if (z) {
                        i8 = 3;
                    } else if (z2) {
                        if (m19063a(a2, parameters.f3559d)) {
                            i8 = 2;
                        }
                    }
                    if (m19066a(iArr2[i6], false)) {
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
        return Pair.create(new FixedTrackSelection(trackGroup, i2), Integer.valueOf(i3));
    }

    @Nullable
    /* renamed from: a */
    public AbstractC4604f m19067a(int i, TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) throws ExoPlaybackException {
        TrackGroup trackGroup = null;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < trackGroupArray.f3518b) {
            TrackGroup a = trackGroupArray.m19093a(i2);
            int[] iArr2 = iArr[i2];
            int i5 = i3;
            TrackGroup trackGroup2 = trackGroup;
            for (int i6 = 0; i6 < a.f3514b; i6++) {
                if (m19066a(iArr2[i6], parameters.f3575t)) {
                    int i7 = 1;
                    if ((a.m19095a(i6).f3268z & 1) != 0) {
                        i7 = 2;
                    }
                    if (m19066a(iArr2[i6], false)) {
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
    public static void m19052a(MappingTrackSelector.C4603a aVar, int[][][] iArr, RendererConfiguration[] c0VarArr, AbstractC4604f[] fVarArr, int i) {
        boolean z;
        if (i != 0) {
            boolean z2 = false;
            int i2 = -1;
            int i3 = -1;
            for (int i4 = 0; i4 < aVar.m6665a(); i4++) {
                int a = aVar.m6664a(i4);
                AbstractC4604f fVar = fVarArr[i4];
                if ((a == 1 || a == 2) && fVar != null && m19050a(iArr[i4], aVar.m6659b(i4), fVar)) {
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
                RendererConfiguration c0Var = new RendererConfiguration(i);
                c0VarArr[i3] = c0Var;
                c0VarArr[i2] = c0Var;
            }
        }
    }

    /* renamed from: a */
    public static boolean m19050a(int[][] iArr, TrackGroupArray trackGroupArray, AbstractC4604f fVar) {
        if (fVar == null) {
            return false;
        }
        int a = trackGroupArray.m19092a(fVar.mo6654a());
        for (int i = 0; i < fVar.length(); i++) {
            if ((iArr[a][fVar.mo6645b(i)] & 32) != 32) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m19065a(Format format) {
        return TextUtils.isEmpty(format.f3241A) || m19063a(format, "und");
    }

    /* renamed from: a */
    public static boolean m19063a(Format format, @Nullable String str) {
        return str != null && TextUtils.equals(str, C4643i0.m6224f(format.f3241A));
    }

    /* renamed from: a */
    public static List<Integer> m19061a(TrackGroup trackGroup, int i, int i2, boolean z) {
        int i3;
        ArrayList arrayList = new ArrayList(trackGroup.f3514b);
        for (int i4 = 0; i4 < trackGroup.f3514b; i4++) {
            arrayList.add(Integer.valueOf(i4));
        }
        if (!(i == Integer.MAX_VALUE || i2 == Integer.MAX_VALUE)) {
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < trackGroup.f3514b; i6++) {
                Format a = trackGroup.m19095a(i6);
                int i7 = a.f3255m;
                if (i7 > 0 && (i3 = a.f3256n) > 0) {
                    Point a2 = m19051a(z, i, i2, i7, i3);
                    int i8 = a.f3255m;
                    int i9 = a.f3256n;
                    int i10 = i8 * i9;
                    if (i8 >= ((int) (a2.x * 0.98f)) && i9 >= ((int) (a2.y * 0.98f)) && i10 < i5) {
                        i5 = i10;
                    }
                }
            }
            if (i5 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int n = trackGroup.m19095a(((Integer) arrayList.get(size)).intValue()).m19248n();
                    if (n == -1 || n > i5) {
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Point m19051a(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            boolean z2 = true;
            boolean z3 = i3 > i4;
            if (i <= i2) {
                z2 = false;
            }
        }
        i2 = i;
        i = i2;
        int i5 = i3 * i;
        int i6 = i4 * i2;
        if (i5 >= i6) {
            return new Point(i2, C4643i0.m6284a(i6, i3));
        }
        return new Point(C4643i0.m6284a(i5, i4), i);
    }
}
