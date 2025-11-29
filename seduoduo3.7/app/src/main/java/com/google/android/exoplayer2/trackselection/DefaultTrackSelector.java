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
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.RendererConfiguration;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import com.google.common.primitives.Ints;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p013c.p017b.p018a.p019a.RendererCapabilities;
import p013c.p017b.p018a.p019a.p051l.C0963b;
import p013c.p017b.p018a.p019a.p051l.C0964c;

/* loaded from: classes.dex */
public class DefaultTrackSelector extends MappingTrackSelector {

    /* renamed from: d */
    public static final int[] f18446d = new int[0];

    /* renamed from: e */
    public static final Ordering<Integer> f18447e = Ordering.m17846a(C0963b.f6885a);

    /* renamed from: f */
    public static final Ordering<Integer> f18448f = Ordering.m17846a(C0964c.f6886a);

    /* renamed from: g */
    public final ExoTrackSelection.Factory f18449g;

    /* renamed from: h */
    public final AtomicReference<Parameters> f18450h;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class AudioTrackScore implements Comparable<AudioTrackScore> {

        /* renamed from: a */
        public final boolean f18451a;
        @Nullable

        /* renamed from: b */
        public final String f18452b;

        /* renamed from: c */
        public final Parameters f18453c;

        /* renamed from: d */
        public final boolean f18454d;

        /* renamed from: e */
        public final int f18455e;

        /* renamed from: f */
        public final int f18456f;

        /* renamed from: g */
        public final int f18457g;

        /* renamed from: h */
        public final int f18458h;

        /* renamed from: i */
        public final int f18459i;

        /* renamed from: j */
        public final boolean f18460j;

        /* renamed from: k */
        public final int f18461k;

        /* renamed from: l */
        public final int f18462l;

        /* renamed from: m */
        public final int f18463m;

        /* renamed from: n */
        public final int f18464n;

        public AudioTrackScore(Format format, Parameters parameters, int i) {
            int i2;
            int i3;
            int i4;
            this.f18453c = parameters;
            this.f18452b = DefaultTrackSelector.m26576a(format.f13923c);
            int i5 = 0;
            this.f18454d = DefaultTrackSelector.m26593a(i, false);
            int i6 = 0;
            while (true) {
                if (i6 >= parameters.f18567c.size()) {
                    i6 = Integer.MAX_VALUE;
                    i2 = 0;
                    break;
                }
                i2 = DefaultTrackSelector.m26590a(format, parameters.f18567c.get(i6), false);
                if (i2 > 0) {
                    break;
                }
                i6++;
            }
            this.f18456f = i6;
            this.f18455e = i2;
            this.f18457g = Integer.bitCount(format.f13925e & parameters.f18568d);
            boolean z = true;
            this.f18460j = (format.f13924d & 1) != 0;
            this.f18461k = format.f13945y;
            this.f18462l = format.f13946z;
            int i7 = format.f13928h;
            this.f18463m = i7;
            if ((i7 != -1 && i7 > parameters.f18496z) || ((i4 = format.f13945y) != -1 && i4 > parameters.f18495y)) {
                z = false;
            }
            this.f18451a = z;
            String[] e = Util.m25273e();
            int i8 = 0;
            while (true) {
                if (i8 >= e.length) {
                    i8 = Integer.MAX_VALUE;
                    i3 = 0;
                    break;
                }
                i3 = DefaultTrackSelector.m26590a(format, e[i8], false);
                if (i3 > 0) {
                    break;
                }
                i8++;
            }
            this.f18458h = i8;
            this.f18459i = i3;
            while (true) {
                if (i5 >= parameters.f18472E.size()) {
                    i5 = Integer.MAX_VALUE;
                    break;
                }
                String str = format.f13932l;
                if (str != null && str.equals(parameters.f18472E.get(i5))) {
                    break;
                }
                i5++;
            }
            this.f18464n = i5;
        }

        /* renamed from: a */
        public int compareTo(AudioTrackScore audioTrackScore) {
            Ordering f = (!this.f18451a || !this.f18454d) ? DefaultTrackSelector.f18447e.mo17753f() : DefaultTrackSelector.f18447e;
            ComparisonChain a = ComparisonChain.m18597e().mo18591a(this.f18454d, audioTrackScore.f18454d).mo18592a(Integer.valueOf(this.f18456f), Integer.valueOf(audioTrackScore.f18456f), Ordering.m17845b().mo17753f()).mo18595a(this.f18455e, audioTrackScore.f18455e).mo18595a(this.f18457g, audioTrackScore.f18457g).mo18591a(this.f18451a, audioTrackScore.f18451a).mo18592a(Integer.valueOf(this.f18464n), Integer.valueOf(audioTrackScore.f18464n), Ordering.m17845b().mo17753f()).mo18592a(Integer.valueOf(this.f18463m), Integer.valueOf(audioTrackScore.f18463m), this.f18453c.f18473F ? DefaultTrackSelector.f18447e.mo17753f() : DefaultTrackSelector.f18448f).mo18591a(this.f18460j, audioTrackScore.f18460j).mo18592a(Integer.valueOf(this.f18458h), Integer.valueOf(audioTrackScore.f18458h), Ordering.m17845b().mo17753f()).mo18595a(this.f18459i, audioTrackScore.f18459i).mo18592a(Integer.valueOf(this.f18461k), Integer.valueOf(audioTrackScore.f18461k), f).mo18592a(Integer.valueOf(this.f18462l), Integer.valueOf(audioTrackScore.f18462l), f);
            Integer valueOf = Integer.valueOf(this.f18463m);
            Integer valueOf2 = Integer.valueOf(audioTrackScore.f18463m);
            if (!Util.m25334a((Object) this.f18452b, (Object) audioTrackScore.f18452b)) {
                f = DefaultTrackSelector.f18448f;
            }
            return a.mo18592a(valueOf, valueOf2, f).mo18589d();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class OtherTrackScore implements Comparable<OtherTrackScore> {

        /* renamed from: a */
        public final boolean f18465a;

        /* renamed from: b */
        public final boolean f18466b;

        public OtherTrackScore(Format format, int i) {
            this.f18465a = (format.f13924d & 1) == 0 ? false : true;
            this.f18466b = DefaultTrackSelector.m26593a(i, false);
        }

        /* renamed from: a */
        public int compareTo(OtherTrackScore otherTrackScore) {
            return ComparisonChain.m18597e().mo18591a(this.f18466b, otherTrackScore.f18466b).mo18591a(this.f18465a, otherTrackScore.f18465a).mo18589d();
        }
    }

    /* loaded from: classes.dex */
    public static final class Parameters extends TrackSelectionParameters {

        /* renamed from: A */
        public final boolean f18468A;

        /* renamed from: B */
        public final boolean f18469B;

        /* renamed from: C */
        public final boolean f18470C;

        /* renamed from: D */
        public final boolean f18471D;

        /* renamed from: E */
        public final ImmutableList<String> f18472E;

        /* renamed from: F */
        public final boolean f18473F;

        /* renamed from: G */
        public final boolean f18474G;

        /* renamed from: H */
        public final boolean f18475H;

        /* renamed from: I */
        public final boolean f18476I;

        /* renamed from: J */
        public final boolean f18477J;

        /* renamed from: K */
        public final SparseArray<Map<TrackGroupArray, SelectionOverride>> f18478K;

        /* renamed from: L */
        public final SparseBooleanArray f18479L;

        /* renamed from: j */
        public final int f18480j;

        /* renamed from: k */
        public final int f18481k;

        /* renamed from: l */
        public final int f18482l;

        /* renamed from: m */
        public final int f18483m;

        /* renamed from: n */
        public final int f18484n;

        /* renamed from: o */
        public final int f18485o;

        /* renamed from: p */
        public final int f18486p;

        /* renamed from: q */
        public final int f18487q;

        /* renamed from: r */
        public final boolean f18488r;

        /* renamed from: s */
        public final boolean f18489s;

        /* renamed from: t */
        public final boolean f18490t;

        /* renamed from: u */
        public final int f18491u;

        /* renamed from: v */
        public final int f18492v;

        /* renamed from: w */
        public final boolean f18493w;

        /* renamed from: x */
        public final ImmutableList<String> f18494x;

        /* renamed from: y */
        public final int f18495y;

        /* renamed from: z */
        public final int f18496z;

        /* renamed from: i */
        public static final Parameters f18467i = new ParametersBuilder().mo26505a();
        public static final Parcelable.Creator<Parameters> CREATOR = new Parcelable.Creator<Parameters>() { // from class: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.1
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
        };

        public Parameters(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2, boolean z3, int i9, int i10, boolean z4, ImmutableList<String> immutableList, ImmutableList<String> immutableList2, int i11, int i12, int i13, boolean z5, boolean z6, boolean z7, boolean z8, ImmutableList<String> immutableList3, ImmutableList<String> immutableList4, int i14, boolean z9, int i15, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray, SparseBooleanArray sparseBooleanArray) {
            super(immutableList2, i11, immutableList4, i14, z9, i15);
            this.f18480j = i;
            this.f18481k = i2;
            this.f18482l = i3;
            this.f18483m = i4;
            this.f18484n = i5;
            this.f18485o = i6;
            this.f18486p = i7;
            this.f18487q = i8;
            this.f18488r = z;
            this.f18489s = z2;
            this.f18490t = z3;
            this.f18491u = i9;
            this.f18492v = i10;
            this.f18493w = z4;
            this.f18494x = immutableList;
            this.f18495y = i12;
            this.f18496z = i13;
            this.f18468A = z5;
            this.f18469B = z6;
            this.f18470C = z7;
            this.f18471D = z8;
            this.f18472E = immutableList3;
            this.f18473F = z10;
            this.f18474G = z11;
            this.f18475H = z12;
            this.f18476I = z13;
            this.f18477J = z14;
            this.f18478K = sparseArray;
            this.f18479L = sparseBooleanArray;
        }

        /* renamed from: c */
        public static Parameters m26554c(Context context) {
            return new ParametersBuilder(context).mo26505a();
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Parameters.class != obj.getClass()) {
                return false;
            }
            Parameters parameters = (Parameters) obj;
            return super.equals(obj) && this.f18480j == parameters.f18480j && this.f18481k == parameters.f18481k && this.f18482l == parameters.f18482l && this.f18483m == parameters.f18483m && this.f18484n == parameters.f18484n && this.f18485o == parameters.f18485o && this.f18486p == parameters.f18486p && this.f18487q == parameters.f18487q && this.f18488r == parameters.f18488r && this.f18489s == parameters.f18489s && this.f18490t == parameters.f18490t && this.f18493w == parameters.f18493w && this.f18491u == parameters.f18491u && this.f18492v == parameters.f18492v && this.f18494x.equals(parameters.f18494x) && this.f18495y == parameters.f18495y && this.f18496z == parameters.f18496z && this.f18468A == parameters.f18468A && this.f18469B == parameters.f18469B && this.f18470C == parameters.f18470C && this.f18471D == parameters.f18471D && this.f18472E.equals(parameters.f18472E) && this.f18473F == parameters.f18473F && this.f18474G == parameters.f18474G && this.f18475H == parameters.f18475H && this.f18476I == parameters.f18476I && this.f18477J == parameters.f18477J && m26559a(this.f18479L, parameters.f18479L) && m26560a(this.f18478K, parameters.f18478K);
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
        public int hashCode() {
            return (((((((((((((((((((((((((((((((((((((((((((((((((((((super.hashCode() * 31) + this.f18480j) * 31) + this.f18481k) * 31) + this.f18482l) * 31) + this.f18483m) * 31) + this.f18484n) * 31) + this.f18485o) * 31) + this.f18486p) * 31) + this.f18487q) * 31) + (this.f18488r ? 1 : 0)) * 31) + (this.f18489s ? 1 : 0)) * 31) + (this.f18490t ? 1 : 0)) * 31) + (this.f18493w ? 1 : 0)) * 31) + this.f18491u) * 31) + this.f18492v) * 31) + this.f18494x.hashCode()) * 31) + this.f18495y) * 31) + this.f18496z) * 31) + (this.f18468A ? 1 : 0)) * 31) + (this.f18469B ? 1 : 0)) * 31) + (this.f18470C ? 1 : 0)) * 31) + (this.f18471D ? 1 : 0)) * 31) + this.f18472E.hashCode()) * 31) + (this.f18473F ? 1 : 0)) * 31) + (this.f18474G ? 1 : 0)) * 31) + (this.f18475H ? 1 : 0)) * 31) + (this.f18476I ? 1 : 0)) * 31) + (this.f18477J ? 1 : 0);
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f18480j);
            parcel.writeInt(this.f18481k);
            parcel.writeInt(this.f18482l);
            parcel.writeInt(this.f18483m);
            parcel.writeInt(this.f18484n);
            parcel.writeInt(this.f18485o);
            parcel.writeInt(this.f18486p);
            parcel.writeInt(this.f18487q);
            Util.m25344a(parcel, this.f18488r);
            Util.m25344a(parcel, this.f18489s);
            Util.m25344a(parcel, this.f18490t);
            parcel.writeInt(this.f18491u);
            parcel.writeInt(this.f18492v);
            Util.m25344a(parcel, this.f18493w);
            parcel.writeList(this.f18494x);
            parcel.writeInt(this.f18495y);
            parcel.writeInt(this.f18496z);
            Util.m25344a(parcel, this.f18468A);
            Util.m25344a(parcel, this.f18469B);
            Util.m25344a(parcel, this.f18470C);
            Util.m25344a(parcel, this.f18471D);
            parcel.writeList(this.f18472E);
            Util.m25344a(parcel, this.f18473F);
            Util.m25344a(parcel, this.f18474G);
            Util.m25344a(parcel, this.f18475H);
            Util.m25344a(parcel, this.f18476I);
            Util.m25344a(parcel, this.f18477J);
            m26561a(parcel, this.f18478K);
            parcel.writeSparseBooleanArray(this.f18479L);
        }

        /* renamed from: a */
        public final boolean m26564a(int i) {
            return this.f18479L.get(i);
        }

        /* renamed from: b */
        public final boolean m26556b(int i, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.f18478K.get(i);
            return map != null && map.containsKey(trackGroupArray);
        }

        @Nullable
        /* renamed from: a */
        public final SelectionOverride m26563a(int i, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.f18478K.get(i);
            if (map != null) {
                return map.get(trackGroupArray);
            }
            return null;
        }

        /* renamed from: a */
        public ParametersBuilder m26565a() {
            return new ParametersBuilder(this);
        }

        /* renamed from: a */
        public static SparseArray<Map<TrackGroupArray, SelectionOverride>> m26562a(Parcel parcel) {
            int readInt = parcel.readInt();
            SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray = new SparseArray<>(readInt);
            for (int i = 0; i < readInt; i++) {
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                HashMap hashMap = new HashMap(readInt3);
                for (int i2 = 0; i2 < readInt3; i2++) {
                    TrackGroupArray trackGroupArray = (TrackGroupArray) parcel.readParcelable(TrackGroupArray.class.getClassLoader());
                    Assertions.m25717a(trackGroupArray);
                    hashMap.put(trackGroupArray, (SelectionOverride) parcel.readParcelable(SelectionOverride.class.getClassLoader()));
                }
                sparseArray.put(readInt2, hashMap);
            }
            return sparseArray;
        }

        /* renamed from: a */
        public static void m26561a(Parcel parcel, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray) {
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
        public static boolean m26559a(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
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
        public static boolean m26560a(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (indexOfKey < 0 || !m26557a(sparseArray.valueAt(i), sparseArray2.valueAt(indexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        public Parameters(Parcel parcel) {
            super(parcel);
            this.f18480j = parcel.readInt();
            this.f18481k = parcel.readInt();
            this.f18482l = parcel.readInt();
            this.f18483m = parcel.readInt();
            this.f18484n = parcel.readInt();
            this.f18485o = parcel.readInt();
            this.f18486p = parcel.readInt();
            this.f18487q = parcel.readInt();
            this.f18488r = Util.m25345a(parcel);
            this.f18489s = Util.m25345a(parcel);
            this.f18490t = Util.m25345a(parcel);
            this.f18491u = parcel.readInt();
            this.f18492v = parcel.readInt();
            this.f18493w = Util.m25345a(parcel);
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, null);
            this.f18494x = ImmutableList.m18421a((Collection) arrayList);
            this.f18495y = parcel.readInt();
            this.f18496z = parcel.readInt();
            this.f18468A = Util.m25345a(parcel);
            this.f18469B = Util.m25345a(parcel);
            this.f18470C = Util.m25345a(parcel);
            this.f18471D = Util.m25345a(parcel);
            ArrayList arrayList2 = new ArrayList();
            parcel.readList(arrayList2, null);
            this.f18472E = ImmutableList.m18421a((Collection) arrayList2);
            this.f18473F = Util.m25345a(parcel);
            this.f18474G = Util.m25345a(parcel);
            this.f18475H = Util.m25345a(parcel);
            this.f18476I = Util.m25345a(parcel);
            this.f18477J = Util.m25345a(parcel);
            this.f18478K = m26562a(parcel);
            SparseBooleanArray readSparseBooleanArray = parcel.readSparseBooleanArray();
            Util.m25335a(readSparseBooleanArray);
            this.f18479L = readSparseBooleanArray;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static boolean m26557a(java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride> r4, java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride> r5) {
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
                boolean r0 = com.google.android.exoplayer2.util.Util.m25334a(r0, r1)
                if (r0 != 0) goto L14
            L3a:
                return r2
            L3b:
                r4 = 1
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.m26557a(java.util.Map, java.util.Map):boolean");
        }
    }

    /* loaded from: classes.dex */
    public static final class ParametersBuilder extends TrackSelectionParameters.Builder {

        /* renamed from: A */
        public boolean f18497A;

        /* renamed from: B */
        public ImmutableList<String> f18498B;

        /* renamed from: C */
        public boolean f18499C;

        /* renamed from: D */
        public boolean f18500D;

        /* renamed from: E */
        public boolean f18501E;

        /* renamed from: F */
        public boolean f18502F;

        /* renamed from: G */
        public boolean f18503G;

        /* renamed from: H */
        public final SparseArray<Map<TrackGroupArray, SelectionOverride>> f18504H;

        /* renamed from: I */
        public final SparseBooleanArray f18505I;

        /* renamed from: g */
        public int f18506g;

        /* renamed from: h */
        public int f18507h;

        /* renamed from: i */
        public int f18508i;

        /* renamed from: j */
        public int f18509j;

        /* renamed from: k */
        public int f18510k;

        /* renamed from: l */
        public int f18511l;

        /* renamed from: m */
        public int f18512m;

        /* renamed from: n */
        public int f18513n;

        /* renamed from: o */
        public boolean f18514o;

        /* renamed from: p */
        public boolean f18515p;

        /* renamed from: q */
        public boolean f18516q;

        /* renamed from: r */
        public int f18517r;

        /* renamed from: s */
        public int f18518s;

        /* renamed from: t */
        public boolean f18519t;

        /* renamed from: u */
        public ImmutableList<String> f18520u;

        /* renamed from: v */
        public int f18521v;

        /* renamed from: w */
        public int f18522w;

        /* renamed from: x */
        public boolean f18523x;

        /* renamed from: y */
        public boolean f18524y;

        /* renamed from: z */
        public boolean f18525z;

        /* renamed from: b */
        public final void m26546b() {
            this.f18506g = Integer.MAX_VALUE;
            this.f18507h = Integer.MAX_VALUE;
            this.f18508i = Integer.MAX_VALUE;
            this.f18509j = Integer.MAX_VALUE;
            this.f18514o = true;
            this.f18515p = false;
            this.f18516q = true;
            this.f18517r = Integer.MAX_VALUE;
            this.f18518s = Integer.MAX_VALUE;
            this.f18519t = true;
            this.f18520u = ImmutableList.m18412o();
            this.f18521v = Integer.MAX_VALUE;
            this.f18522w = Integer.MAX_VALUE;
            this.f18523x = true;
            this.f18524y = false;
            this.f18525z = false;
            this.f18497A = false;
            this.f18498B = ImmutableList.m18412o();
            this.f18499C = false;
            this.f18500D = false;
            this.f18501E = true;
            this.f18502F = false;
            this.f18503G = true;
        }

        @Deprecated
        public ParametersBuilder() {
            m26546b();
            this.f18504H = new SparseArray<>();
            this.f18505I = new SparseBooleanArray();
        }

        /* renamed from: a */
        public ParametersBuilder m26549a(Context context, boolean z) {
            Point b = Util.m25301b(context);
            return m26552a(b.x, b.y, z);
        }

        /* renamed from: a */
        public ParametersBuilder m26552a(int i, int i2, boolean z) {
            this.f18517r = i;
            this.f18518s = i2;
            this.f18519t = z;
            return this;
        }

        public ParametersBuilder(Context context) {
            super(context);
            m26546b();
            this.f18504H = new SparseArray<>();
            this.f18505I = new SparseBooleanArray();
            m26549a(context, true);
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        /* renamed from: a */
        public ParametersBuilder mo26504a(Context context) {
            super.mo26504a(context);
            return this;
        }

        /* renamed from: a */
        public ParametersBuilder m26547a(boolean z) {
            this.f18500D = z;
            return this;
        }

        /* renamed from: a */
        public final ParametersBuilder m26550a(int i, boolean z) {
            if (this.f18505I.get(i) == z) {
                return this;
            }
            if (z) {
                this.f18505I.put(i, true);
            } else {
                this.f18505I.delete(i);
            }
            return this;
        }

        public ParametersBuilder(Parameters parameters) {
            super(parameters);
            this.f18506g = parameters.f18480j;
            this.f18507h = parameters.f18481k;
            this.f18508i = parameters.f18482l;
            this.f18509j = parameters.f18483m;
            this.f18510k = parameters.f18484n;
            this.f18511l = parameters.f18485o;
            this.f18512m = parameters.f18486p;
            this.f18513n = parameters.f18487q;
            this.f18514o = parameters.f18488r;
            this.f18515p = parameters.f18489s;
            this.f18516q = parameters.f18490t;
            this.f18517r = parameters.f18491u;
            this.f18518s = parameters.f18492v;
            this.f18519t = parameters.f18493w;
            this.f18520u = parameters.f18494x;
            this.f18521v = parameters.f18495y;
            this.f18522w = parameters.f18496z;
            this.f18523x = parameters.f18468A;
            this.f18524y = parameters.f18469B;
            this.f18525z = parameters.f18470C;
            this.f18497A = parameters.f18471D;
            this.f18498B = parameters.f18472E;
            this.f18499C = parameters.f18473F;
            this.f18500D = parameters.f18474G;
            this.f18501E = parameters.f18475H;
            this.f18502F = parameters.f18476I;
            this.f18503G = parameters.f18477J;
            this.f18504H = m26548a(parameters.f18478K);
            this.f18505I = parameters.f18479L.clone();
        }

        /* renamed from: a */
        public final ParametersBuilder m26551a(int i, TrackGroupArray trackGroupArray, @Nullable SelectionOverride selectionOverride) {
            Map<TrackGroupArray, SelectionOverride> map = this.f18504H.get(i);
            if (map == null) {
                map = new HashMap<>();
                this.f18504H.put(i, map);
            }
            if (map.containsKey(trackGroupArray) && Util.m25334a(map.get(trackGroupArray), selectionOverride)) {
                return this;
            }
            map.put(trackGroupArray, selectionOverride);
            return this;
        }

        /* renamed from: a */
        public final ParametersBuilder m26553a(int i) {
            Map<TrackGroupArray, SelectionOverride> map = this.f18504H.get(i);
            if (map != null && !map.isEmpty()) {
                this.f18504H.remove(i);
            }
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        /* renamed from: a */
        public Parameters mo26505a() {
            return new Parameters(this.f18506g, this.f18507h, this.f18508i, this.f18509j, this.f18510k, this.f18511l, this.f18512m, this.f18513n, this.f18514o, this.f18515p, this.f18516q, this.f18517r, this.f18518s, this.f18519t, this.f18520u, this.f18573a, this.f18574b, this.f18521v, this.f18522w, this.f18523x, this.f18524y, this.f18525z, this.f18497A, this.f18498B, this.f18575c, this.f18576d, this.f18577e, this.f18578f, this.f18499C, this.f18500D, this.f18501E, this.f18502F, this.f18503G, this.f18504H, this.f18505I);
        }

        /* renamed from: a */
        public static SparseArray<Map<TrackGroupArray, SelectionOverride>> m26548a(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray) {
            SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray2 = new SparseArray<>();
            for (int i = 0; i < sparseArray.size(); i++) {
                sparseArray2.put(sparseArray.keyAt(i), new HashMap(sparseArray.valueAt(i)));
            }
            return sparseArray2;
        }
    }

    /* loaded from: classes.dex */
    public static final class SelectionOverride implements Parcelable {
        public static final Parcelable.Creator<SelectionOverride> CREATOR = new Parcelable.Creator<SelectionOverride>() { // from class: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride.1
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
        };

        /* renamed from: a */
        public final int f18526a;

        /* renamed from: b */
        public final int[] f18527b;

        /* renamed from: c */
        public final int f18528c;

        /* renamed from: d */
        public final int f18529d;

        public SelectionOverride(int i, int... iArr) {
            this(i, iArr, 0);
        }

        /* renamed from: a */
        public boolean m26545a(int i) {
            for (int i2 : this.f18527b) {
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
            return this.f18526a == selectionOverride.f18526a && Arrays.equals(this.f18527b, selectionOverride.f18527b) && this.f18529d == selectionOverride.f18529d;
        }

        public int hashCode() {
            return (((this.f18526a * 31) + Arrays.hashCode(this.f18527b)) * 31) + this.f18529d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f18526a);
            parcel.writeInt(this.f18527b.length);
            parcel.writeIntArray(this.f18527b);
            parcel.writeInt(this.f18529d);
        }

        public SelectionOverride(int i, int[] iArr, int i2) {
            this.f18526a = i;
            this.f18527b = Arrays.copyOf(iArr, iArr.length);
            this.f18528c = iArr.length;
            this.f18529d = i2;
            Arrays.sort(this.f18527b);
        }

        public SelectionOverride(Parcel parcel) {
            this.f18526a = parcel.readInt();
            this.f18528c = parcel.readByte();
            this.f18527b = new int[this.f18528c];
            parcel.readIntArray(this.f18527b);
            this.f18529d = parcel.readInt();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class TextTrackScore implements Comparable<TextTrackScore> {

        /* renamed from: a */
        public final boolean f18530a;

        /* renamed from: b */
        public final boolean f18531b;

        /* renamed from: c */
        public final boolean f18532c;

        /* renamed from: d */
        public final boolean f18533d;

        /* renamed from: e */
        public final int f18534e;

        /* renamed from: f */
        public final int f18535f;

        /* renamed from: g */
        public final int f18536g;

        /* renamed from: h */
        public final int f18537h;

        /* renamed from: i */
        public final boolean f18538i;

        public TextTrackScore(Format format, Parameters parameters, int i, @Nullable String str) {
            ImmutableList<String> immutableList;
            int i2;
            boolean z = false;
            this.f18531b = DefaultTrackSelector.m26593a(i, false);
            int i3 = format.f13924d & (~parameters.f18572h);
            this.f18532c = (i3 & 1) != 0;
            this.f18533d = (i3 & 2) != 0;
            int i4 = Integer.MAX_VALUE;
            if (parameters.f18569e.isEmpty()) {
                immutableList = ImmutableList.m18417b("");
            } else {
                immutableList = parameters.f18569e;
            }
            int i5 = 0;
            while (true) {
                if (i5 >= immutableList.size()) {
                    i2 = 0;
                    break;
                }
                i2 = DefaultTrackSelector.m26590a(format, immutableList.get(i5), parameters.f18571g);
                if (i2 > 0) {
                    i4 = i5;
                    break;
                }
                i5++;
            }
            this.f18534e = i4;
            this.f18535f = i2;
            this.f18536g = Integer.bitCount(format.f13925e & parameters.f18570f);
            this.f18538i = (format.f13925e & 1088) != 0;
            this.f18537h = DefaultTrackSelector.m26590a(format, str, DefaultTrackSelector.m26576a(str) == null);
            if (this.f18535f > 0 || ((parameters.f18569e.isEmpty() && this.f18536g > 0) || this.f18532c || (this.f18533d && this.f18537h > 0))) {
                z = true;
            }
            this.f18530a = z;
        }

        /* renamed from: a */
        public int compareTo(TextTrackScore textTrackScore) {
            ComparisonChain a = ComparisonChain.m18597e().mo18591a(this.f18531b, textTrackScore.f18531b).mo18592a(Integer.valueOf(this.f18534e), Integer.valueOf(textTrackScore.f18534e), Ordering.m17845b().mo17753f()).mo18595a(this.f18535f, textTrackScore.f18535f).mo18595a(this.f18536g, textTrackScore.f18536g).mo18591a(this.f18532c, textTrackScore.f18532c).mo18592a(Boolean.valueOf(this.f18533d), Boolean.valueOf(textTrackScore.f18533d), this.f18535f == 0 ? Ordering.m17845b() : Ordering.m17845b().mo17753f()).mo18595a(this.f18537h, textTrackScore.f18537h);
            if (this.f18536g == 0) {
                a = a.mo18590b(this.f18538i, textTrackScore.f18538i);
            }
            return a.mo18589d();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class VideoTrackScore implements Comparable<VideoTrackScore> {

        /* renamed from: a */
        public final boolean f18539a;

        /* renamed from: b */
        public final Parameters f18540b;

        /* renamed from: c */
        public final boolean f18541c;

        /* renamed from: d */
        public final boolean f18542d;

        /* renamed from: e */
        public final int f18543e;

        /* renamed from: f */
        public final int f18544f;

        /* renamed from: g */
        public final int f18545g;

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0053, code lost:
            if (r10 < r8.f18486p) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x005b, code lost:
            if (r10 < r8.f18487q) goto L40;
         */
        /* JADX WARN: Removed duplicated region for block: B:34:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0091 A[EDGE_INSN: B:52:0x0091->B:50:0x0091 ?: BREAK  , SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public VideoTrackScore(com.google.android.exoplayer2.Format r7, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r8, int r9, boolean r10) {
            /*
                r6 = this;
                r6.<init>()
                r6.f18540b = r8
                r0 = -1082130432(0xffffffffbf800000, float:-1.0)
                r1 = 1
                r2 = 0
                r3 = -1
                if (r10 == 0) goto L33
                int r4 = r7.f13937q
                if (r4 == r3) goto L14
                int r5 = r8.f18480j
                if (r4 > r5) goto L33
            L14:
                int r4 = r7.f13938r
                if (r4 == r3) goto L1c
                int r5 = r8.f18481k
                if (r4 > r5) goto L33
            L1c:
                float r4 = r7.f13939s
                int r5 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r5 == 0) goto L29
                int r5 = r8.f18482l
                float r5 = (float) r5
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 > 0) goto L33
            L29:
                int r4 = r7.f13928h
                if (r4 == r3) goto L31
                int r5 = r8.f18483m
                if (r4 > r5) goto L33
            L31:
                r4 = 1
                goto L34
            L33:
                r4 = 0
            L34:
                r6.f18539a = r4
                if (r10 == 0) goto L5e
                int r10 = r7.f13937q
                if (r10 == r3) goto L40
                int r4 = r8.f18484n
                if (r10 < r4) goto L5e
            L40:
                int r10 = r7.f13938r
                if (r10 == r3) goto L48
                int r4 = r8.f18485o
                if (r10 < r4) goto L5e
            L48:
                float r10 = r7.f13939s
                int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                if (r0 == 0) goto L55
                int r0 = r8.f18486p
                float r0 = (float) r0
                int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                if (r10 < 0) goto L5e
            L55:
                int r10 = r7.f13928h
                if (r10 == r3) goto L5f
                int r0 = r8.f18487q
                if (r10 < r0) goto L5e
                goto L5f
            L5e:
                r1 = 0
            L5f:
                r6.f18541c = r1
                boolean r9 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.m26593a(r9, r2)
                r6.f18542d = r9
                int r9 = r7.f13928h
                r6.f18543e = r9
                int r9 = r7.m30538b()
                r6.f18544f = r9
                r9 = 2147483647(0x7fffffff, float:NaN)
            L74:
                com.google.common.collect.ImmutableList<java.lang.String> r10 = r8.f18494x
                int r10 = r10.size()
                if (r2 >= r10) goto L91
                java.lang.String r10 = r7.f13932l
                if (r10 == 0) goto L8e
                com.google.common.collect.ImmutableList<java.lang.String> r0 = r8.f18494x
                java.lang.Object r0 = r0.get(r2)
                boolean r10 = r10.equals(r0)
                if (r10 == 0) goto L8e
                r9 = r2
                goto L91
            L8e:
                int r2 = r2 + 1
                goto L74
            L91:
                r6.f18545g = r9
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.VideoTrackScore.<init>(com.google.android.exoplayer2.Format, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters, int, boolean):void");
        }

        /* renamed from: a */
        public int compareTo(VideoTrackScore videoTrackScore) {
            Ordering f = (!this.f18539a || !this.f18542d) ? DefaultTrackSelector.f18447e.mo17753f() : DefaultTrackSelector.f18447e;
            return ComparisonChain.m18597e().mo18591a(this.f18542d, videoTrackScore.f18542d).mo18591a(this.f18539a, videoTrackScore.f18539a).mo18591a(this.f18541c, videoTrackScore.f18541c).mo18592a(Integer.valueOf(this.f18545g), Integer.valueOf(videoTrackScore.f18545g), Ordering.m17845b().mo17753f()).mo18592a(Integer.valueOf(this.f18543e), Integer.valueOf(videoTrackScore.f18543e), this.f18540b.f18473F ? DefaultTrackSelector.f18447e.mo17753f() : DefaultTrackSelector.f18448f).mo18592a(Integer.valueOf(this.f18544f), Integer.valueOf(videoTrackScore.f18544f), f).mo18592a(Integer.valueOf(this.f18543e), Integer.valueOf(videoTrackScore.f18543e), f).mo18589d();
        }
    }

    @Deprecated
    public DefaultTrackSelector() {
        this(Parameters.f18467i, new AdaptiveTrackSelection.Factory());
    }

    /* renamed from: a */
    public static /* synthetic */ int m26577a(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    /* renamed from: b */
    public static /* synthetic */ int m26571b(Integer num, Integer num2) {
        return 0;
    }

    @Nullable
    /* renamed from: b */
    public ExoTrackSelection.Definition m26572b(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, boolean z) throws ExoPlaybackException {
        ExoTrackSelection.Definition a = (parameters.f18474G || parameters.f18473F || !z) ? null : m26585a(trackGroupArray, iArr, i, parameters);
        return a == null ? m26583a(trackGroupArray, iArr, parameters) : a;
    }

    /* renamed from: f */
    public Parameters m26568f() {
        return this.f18450h.get();
    }

    public DefaultTrackSelector(Context context) {
        this(context, new AdaptiveTrackSelection.Factory());
    }

    public DefaultTrackSelector(Context context, ExoTrackSelection.Factory factory) {
        this(Parameters.m26554c(context), factory);
    }

    public DefaultTrackSelector(Parameters parameters, ExoTrackSelection.Factory factory) {
        this.f18449g = factory;
        this.f18450h = new AtomicReference<>(parameters);
    }

    /* renamed from: b */
    public static int m26573b(TrackGroup trackGroup, int[] iArr, int i, @Nullable String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, List<Integer> list) {
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            int intValue = list.get(i11).intValue();
            if (m26591a(trackGroup.m27966a(intValue), str, iArr[intValue], i, i2, i3, i4, i5, i6, i7, i8, i9)) {
                i10++;
            }
        }
        return i10;
    }

    /* renamed from: a */
    public void m26581a(Parameters parameters) {
        Assertions.m25717a(parameters);
        if (!this.f18450h.getAndSet(parameters).equals(parameters)) {
            m26495b();
        }
    }

    /* renamed from: a */
    public void m26580a(ParametersBuilder parametersBuilder) {
        m26581a(parametersBuilder.mo26505a());
    }

    @Override // com.google.android.exoplayer2.trackselection.MappingTrackSelector
    /* renamed from: a */
    public final Pair<RendererConfiguration[], ExoTrackSelection[]> mo26530a(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, int[] iArr2, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) throws ExoPlaybackException {
        Parameters parameters = this.f18450h.get();
        int a = mappedTrackInfo.m26526a();
        ExoTrackSelection.Definition[] a2 = m26579a(mappedTrackInfo, iArr, iArr2, parameters);
        int i = 0;
        while (true) {
            ExoTrackSelection.Definition definition = null;
            if (i >= a) {
                break;
            }
            if (parameters.m26564a(i)) {
                a2[i] = null;
            } else {
                TrackGroupArray c = mappedTrackInfo.m26519c(i);
                if (parameters.m26556b(i, c)) {
                    SelectionOverride a3 = parameters.m26563a(i, c);
                    if (a3 != null) {
                        definition = new ExoTrackSelection.Definition(c.m27960a(a3.f18526a), a3.f18527b, a3.f18529d);
                    }
                    a2[i] = definition;
                }
            }
            i++;
        }
        ExoTrackSelection[] a4 = this.f18449g.mo26513a(a2, m26499a(), mediaPeriodId, timeline);
        RendererConfiguration[] rendererConfigurationArr = new RendererConfiguration[a];
        for (int i2 = 0; i2 < a; i2++) {
            rendererConfigurationArr[i2] = !parameters.m26564a(i2) && (mappedTrackInfo.m26520b(i2) == 7 || a4[i2] != null) ? RendererConfiguration.f14229a : null;
        }
        if (parameters.f18476I) {
            m26578a(mappedTrackInfo, iArr, rendererConfigurationArr, a4);
        }
        return Pair.create(rendererConfigurationArr, a4);
    }

    /* renamed from: a */
    public ExoTrackSelection.Definition[] m26579a(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, int[] iArr2, Parameters parameters) throws ExoPlaybackException {
        int i;
        String str;
        int i2;
        String str2;
        AudioTrackScore audioTrackScore;
        int i3;
        int a = mappedTrackInfo.m26526a();
        ExoTrackSelection.Definition[] definitionArr = new ExoTrackSelection.Definition[a];
        int i4 = 0;
        boolean z = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 1;
            if (i5 >= a) {
                break;
            }
            if (2 == mappedTrackInfo.m26520b(i5)) {
                if (!z) {
                    definitionArr[i5] = m26572b(mappedTrackInfo.m26519c(i5), iArr[i5], iArr2[i5], parameters, true);
                    z = definitionArr[i5] != null;
                }
                if (mappedTrackInfo.m26519c(i5).f16881b <= 0) {
                    i = 0;
                }
                i6 |= i;
            }
            i5++;
        }
        AudioTrackScore audioTrackScore2 = null;
        String str3 = null;
        int i7 = -1;
        int i8 = 0;
        while (i8 < a) {
            if (i == mappedTrackInfo.m26520b(i8)) {
                i3 = i7;
                audioTrackScore = audioTrackScore2;
                str2 = str3;
                i2 = i8;
                Pair<ExoTrackSelection.Definition, AudioTrackScore> a2 = m26584a(mappedTrackInfo.m26519c(i8), iArr[i8], iArr2[i8], parameters, parameters.f18477J || i6 == 0);
                if (a2 != null && (audioTrackScore == null || ((AudioTrackScore) a2.second).compareTo(audioTrackScore) > 0)) {
                    if (i3 != -1) {
                        definitionArr[i3] = null;
                    }
                    ExoTrackSelection.Definition definition = (ExoTrackSelection.Definition) a2.first;
                    definitionArr[i2] = definition;
                    str3 = definition.f18546a.m27966a(definition.f18547b[0]).f13923c;
                    audioTrackScore2 = (AudioTrackScore) a2.second;
                    i7 = i2;
                    i8 = i2 + 1;
                    i = 1;
                }
            } else {
                i3 = i7;
                audioTrackScore = audioTrackScore2;
                str2 = str3;
                i2 = i8;
            }
            i7 = i3;
            audioTrackScore2 = audioTrackScore;
            str3 = str2;
            i8 = i2 + 1;
            i = 1;
        }
        String str4 = str3;
        TextTrackScore textTrackScore = null;
        int i9 = -1;
        while (i4 < a) {
            int b = mappedTrackInfo.m26520b(i4);
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        definitionArr[i4] = m26594a(b, mappedTrackInfo.m26519c(i4), iArr[i4], parameters);
                    } else {
                        str = str4;
                        Pair<ExoTrackSelection.Definition, TextTrackScore> a3 = m26582a(mappedTrackInfo.m26519c(i4), iArr[i4], parameters, str);
                        if (a3 != null && (textTrackScore == null || ((TextTrackScore) a3.second).compareTo(textTrackScore) > 0)) {
                            if (i9 != -1) {
                                definitionArr[i9] = null;
                            }
                            definitionArr[i4] = (ExoTrackSelection.Definition) a3.first;
                            textTrackScore = (TextTrackScore) a3.second;
                            i9 = i4;
                        }
                    }
                }
                str = str4;
            } else {
                str = str4;
            }
            i4++;
            str4 = str;
        }
        return definitionArr;
    }

    @Nullable
    /* renamed from: a */
    public static ExoTrackSelection.Definition m26585a(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters) {
        TrackGroupArray trackGroupArray2 = trackGroupArray;
        Parameters parameters2 = parameters;
        int i2 = parameters2.f18490t ? 24 : 16;
        boolean z = parameters2.f18489s && (i & i2) != 0;
        int i3 = 0;
        while (i3 < trackGroupArray2.f16881b) {
            TrackGroup a = trackGroupArray2.m27960a(i3);
            int i4 = i3;
            int[] a2 = m26586a(a, iArr[i3], z, i2, parameters2.f18480j, parameters2.f18481k, parameters2.f18482l, parameters2.f18483m, parameters2.f18484n, parameters2.f18485o, parameters2.f18486p, parameters2.f18487q, parameters2.f18491u, parameters2.f18492v, parameters2.f18493w);
            if (a2.length > 0) {
                return new ExoTrackSelection.Definition(a, a2);
            }
            i3 = i4 + 1;
            trackGroupArray2 = trackGroupArray;
            parameters2 = parameters;
        }
        return null;
    }

    /* renamed from: a */
    public static int[] m26586a(TrackGroup trackGroup, int[] iArr, boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, boolean z2) {
        String str;
        HashSet hashSet;
        int i12;
        int i13;
        if (trackGroup.f16877a < 2) {
            return f18446d;
        }
        List<Integer> a = m26589a(trackGroup, i10, i11, z2);
        if (a.size() < 2) {
            return f18446d;
        }
        if (!z) {
            HashSet hashSet2 = new HashSet();
            String str2 = null;
            int i14 = 0;
            int i15 = 0;
            while (i15 < a.size()) {
                String str3 = trackGroup.m27966a(a.get(i15).intValue()).f13932l;
                if (hashSet2.add(str3)) {
                    i13 = i14;
                    i12 = i15;
                    hashSet = hashSet2;
                    int b = m26573b(trackGroup, iArr, i, str3, i2, i3, i4, i5, i6, i7, i8, i9, a);
                    if (b > i13) {
                        i14 = b;
                        str2 = str3;
                        i15 = i12 + 1;
                        hashSet2 = hashSet;
                    }
                } else {
                    i13 = i14;
                    i12 = i15;
                    hashSet = hashSet2;
                }
                i14 = i13;
                i15 = i12 + 1;
                hashSet2 = hashSet;
            }
            str = str2;
        } else {
            str = null;
        }
        m26587a(trackGroup, iArr, i, str, i2, i3, i4, i5, i6, i7, i8, i9, a);
        return a.size() < 2 ? f18446d : Ints.m17128a(a);
    }

    /* renamed from: a */
    public static void m26587a(TrackGroup trackGroup, int[] iArr, int i, @Nullable String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int intValue = list.get(size).intValue();
            if (!m26591a(trackGroup.m27966a(intValue), str, iArr[intValue], i, i2, i3, i4, i5, i6, i7, i8, i9)) {
                list.remove(size);
            }
        }
    }

    /* renamed from: a */
    public static boolean m26591a(Format format, @Nullable String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        int i11;
        if ((format.f13925e & SKWinNTUtils.MEM_DECOMMIT) != 0 || !m26593a(i, false) || (i & i2) == 0) {
            return false;
        }
        if (str != null && !Util.m25334a((Object) format.f13932l, (Object) str)) {
            return false;
        }
        int i12 = format.f13937q;
        if (i12 != -1 && (i7 > i12 || i12 > i3)) {
            return false;
        }
        int i13 = format.f13938r;
        if (i13 != -1 && (i8 > i13 || i13 > i4)) {
            return false;
        }
        float f = format.f13939s;
        return (f == -1.0f || (((float) i9) <= f && f <= ((float) i5))) && (i11 = format.f13928h) != -1 && i10 <= i11 && i11 <= i6;
    }

    @Nullable
    /* renamed from: a */
    public static ExoTrackSelection.Definition m26583a(TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) {
        TrackGroup trackGroup = null;
        VideoTrackScore videoTrackScore = null;
        int i = 0;
        int i2 = -1;
        while (i < trackGroupArray.f16881b) {
            TrackGroup a = trackGroupArray.m27960a(i);
            List<Integer> a2 = m26589a(a, parameters.f18491u, parameters.f18492v, parameters.f18493w);
            int[] iArr2 = iArr[i];
            VideoTrackScore videoTrackScore2 = videoTrackScore;
            TrackGroup trackGroup2 = trackGroup;
            for (int i3 = 0; i3 < a.f16877a; i3++) {
                Format a3 = a.m27966a(i3);
                if ((a3.f13925e & SKWinNTUtils.MEM_DECOMMIT) == 0 && m26593a(iArr2[i3], parameters.f18475H)) {
                    VideoTrackScore videoTrackScore3 = new VideoTrackScore(a3, parameters, iArr2[i3], a2.contains(Integer.valueOf(i3)));
                    if ((videoTrackScore3.f18539a || parameters.f18488r) && (videoTrackScore2 == null || videoTrackScore3.compareTo(videoTrackScore2) > 0)) {
                        i2 = i3;
                        trackGroup2 = a;
                        videoTrackScore2 = videoTrackScore3;
                    }
                }
            }
            i++;
            trackGroup = trackGroup2;
            videoTrackScore = videoTrackScore2;
        }
        if (trackGroup == null) {
            return null;
        }
        return new ExoTrackSelection.Definition(trackGroup, i2);
    }

    @Nullable
    /* renamed from: a */
    public Pair<ExoTrackSelection.Definition, AudioTrackScore> m26584a(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, boolean z) throws ExoPlaybackException {
        ExoTrackSelection.Definition definition = null;
        AudioTrackScore audioTrackScore = null;
        int i2 = 0;
        int i3 = -1;
        int i4 = -1;
        while (i2 < trackGroupArray.f16881b) {
            TrackGroup a = trackGroupArray.m27960a(i2);
            int[] iArr2 = iArr[i2];
            int i5 = i3;
            for (int i6 = 0; i6 < a.f16877a; i6++) {
                if (m26593a(iArr2[i6], parameters.f18475H)) {
                    AudioTrackScore audioTrackScore2 = new AudioTrackScore(a.m27966a(i6), parameters, iArr2[i6]);
                    if ((audioTrackScore2.f18451a || parameters.f18468A) && (audioTrackScore == null || audioTrackScore2.compareTo(audioTrackScore) > 0)) {
                        i5 = i2;
                        i4 = i6;
                        audioTrackScore = audioTrackScore2;
                    }
                }
            }
            i2++;
            i3 = i5;
        }
        if (i3 == -1) {
            return null;
        }
        TrackGroup a2 = trackGroupArray.m27960a(i3);
        if (!parameters.f18474G && !parameters.f18473F && z) {
            int[] a3 = m26588a(a2, iArr[i3], i4, parameters.f18496z, parameters.f18469B, parameters.f18470C, parameters.f18471D);
            if (a3.length > 1) {
                definition = new ExoTrackSelection.Definition(a2, a3);
            }
        }
        if (definition == null) {
            definition = new ExoTrackSelection.Definition(a2, i4);
        }
        Assertions.m25717a(audioTrackScore);
        return Pair.create(definition, audioTrackScore);
    }

    /* renamed from: a */
    public static int[] m26588a(TrackGroup trackGroup, int[] iArr, int i, int i2, boolean z, boolean z2, boolean z3) {
        Format a = trackGroup.m27966a(i);
        int[] iArr2 = new int[trackGroup.f16877a];
        int i3 = 0;
        for (int i4 = 0; i4 < trackGroup.f16877a; i4++) {
            if (i4 == i || m26592a(trackGroup.m27966a(i4), iArr[i4], a, i2, z, z2, z3)) {
                i3++;
                iArr2[i3] = i4;
            }
        }
        return Arrays.copyOf(iArr2, i3);
    }

    /* renamed from: a */
    public static boolean m26592a(Format format, int i, Format format2, int i2, boolean z, boolean z2, boolean z3) {
        int i3;
        int i4;
        String str;
        int i5;
        if (!m26593a(i, false) || (i3 = format.f13928h) == -1 || i3 > i2) {
            return false;
        }
        if (!z3 && ((i5 = format.f13945y) == -1 || i5 != format2.f13945y)) {
            return false;
        }
        if (z || ((str = format.f13932l) != null && TextUtils.equals(str, format2.f13932l))) {
            return z2 || ((i4 = format.f13946z) != -1 && i4 == format2.f13946z);
        }
        return false;
    }

    @Nullable
    /* renamed from: a */
    public Pair<ExoTrackSelection.Definition, TextTrackScore> m26582a(TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters, @Nullable String str) throws ExoPlaybackException {
        TrackGroup trackGroup = null;
        TextTrackScore textTrackScore = null;
        int i = 0;
        int i2 = -1;
        while (i < trackGroupArray.f16881b) {
            TrackGroup a = trackGroupArray.m27960a(i);
            int[] iArr2 = iArr[i];
            TextTrackScore textTrackScore2 = textTrackScore;
            TrackGroup trackGroup2 = trackGroup;
            for (int i3 = 0; i3 < a.f16877a; i3++) {
                if (m26593a(iArr2[i3], parameters.f18475H)) {
                    TextTrackScore textTrackScore3 = new TextTrackScore(a.m27966a(i3), parameters, iArr2[i3], str);
                    if (textTrackScore3.f18530a && (textTrackScore2 == null || textTrackScore3.compareTo(textTrackScore2) > 0)) {
                        i2 = i3;
                        trackGroup2 = a;
                        textTrackScore2 = textTrackScore3;
                    }
                }
            }
            i++;
            trackGroup = trackGroup2;
            textTrackScore = textTrackScore2;
        }
        if (trackGroup == null) {
            return null;
        }
        ExoTrackSelection.Definition definition = new ExoTrackSelection.Definition(trackGroup, i2);
        Assertions.m25717a(textTrackScore);
        return Pair.create(definition, textTrackScore);
    }

    @Nullable
    /* renamed from: a */
    public ExoTrackSelection.Definition m26594a(int i, TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) throws ExoPlaybackException {
        TrackGroup trackGroup = null;
        OtherTrackScore otherTrackScore = null;
        int i2 = 0;
        int i3 = 0;
        while (i2 < trackGroupArray.f16881b) {
            TrackGroup a = trackGroupArray.m27960a(i2);
            int[] iArr2 = iArr[i2];
            OtherTrackScore otherTrackScore2 = otherTrackScore;
            TrackGroup trackGroup2 = trackGroup;
            for (int i4 = 0; i4 < a.f16877a; i4++) {
                if (m26593a(iArr2[i4], parameters.f18475H)) {
                    OtherTrackScore otherTrackScore3 = new OtherTrackScore(a.m27966a(i4), iArr2[i4]);
                    if (otherTrackScore2 == null || otherTrackScore3.compareTo(otherTrackScore2) > 0) {
                        i3 = i4;
                        trackGroup2 = a;
                        otherTrackScore2 = otherTrackScore3;
                    }
                }
            }
            i2++;
            trackGroup = trackGroup2;
            otherTrackScore = otherTrackScore2;
        }
        if (trackGroup == null) {
            return null;
        }
        return new ExoTrackSelection.Definition(trackGroup, i3);
    }

    /* renamed from: a */
    public static void m26578a(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, RendererConfiguration[] rendererConfigurationArr, ExoTrackSelection[] exoTrackSelectionArr) {
        boolean z;
        boolean z2 = false;
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < mappedTrackInfo.m26526a(); i3++) {
            int b = mappedTrackInfo.m26520b(i3);
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i3];
            if ((b == 1 || b == 2) && exoTrackSelection != null && m26574a(iArr[i3], mappedTrackInfo.m26519c(i3), exoTrackSelection)) {
                if (b == 1) {
                    if (i2 != -1) {
                        z = false;
                        break;
                    }
                    i2 = i3;
                } else if (i != -1) {
                    z = false;
                    break;
                } else {
                    i = i3;
                }
            }
        }
        z = true;
        if (!(i2 == -1 || i == -1)) {
            z2 = true;
        }
        if (z && z2) {
            RendererConfiguration rendererConfiguration = new RendererConfiguration(true);
            rendererConfigurationArr[i2] = rendererConfiguration;
            rendererConfigurationArr[i] = rendererConfiguration;
        }
    }

    /* renamed from: a */
    public static boolean m26574a(int[][] iArr, TrackGroupArray trackGroupArray, ExoTrackSelection exoTrackSelection) {
        if (exoTrackSelection == null) {
            return false;
        }
        int a = trackGroupArray.m27959a(exoTrackSelection.mo26508e());
        for (int i = 0; i < exoTrackSelection.length(); i++) {
            if (RendererCapabilities.m36051d(iArr[a][exoTrackSelection.mo26510b(i)]) != 32) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m26593a(int i, boolean z) {
        int c = RendererCapabilities.m36052c(i);
        return c == 4 || (z && c == 3);
    }

    @Nullable
    /* renamed from: a */
    public static String m26576a(@Nullable String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* renamed from: a */
    public static int m26590a(Format format, @Nullable String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(format.f13923c)) {
            return 4;
        }
        String a = m26576a(str);
        String a2 = m26576a(format.f13923c);
        if (a2 == null || a == null) {
            return (!z || a2 != null) ? 0 : 1;
        }
        if (a2.startsWith(a) || a.startsWith(a2)) {
            return 3;
        }
        return Util.m25294b(a2, "-")[0].equals(Util.m25294b(a, "-")[0]) ? 2 : 0;
    }

    /* renamed from: a */
    public static List<Integer> m26589a(TrackGroup trackGroup, int i, int i2, boolean z) {
        int i3;
        ArrayList arrayList = new ArrayList(trackGroup.f16877a);
        for (int i4 = 0; i4 < trackGroup.f16877a; i4++) {
            arrayList.add(Integer.valueOf(i4));
        }
        if (!(i == Integer.MAX_VALUE || i2 == Integer.MAX_VALUE)) {
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < trackGroup.f16877a; i6++) {
                Format a = trackGroup.m27966a(i6);
                int i7 = a.f13937q;
                if (i7 > 0 && (i3 = a.f13938r) > 0) {
                    Point a2 = m26575a(z, i, i2, i7, i3);
                    int i8 = a.f13937q;
                    int i9 = a.f13938r;
                    int i10 = i8 * i9;
                    if (i8 >= ((int) (a2.x * 0.98f)) && i9 >= ((int) (a2.y * 0.98f)) && i10 < i5) {
                        i5 = i10;
                    }
                }
            }
            if (i5 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int b = trackGroup.m27966a(((Integer) arrayList.get(size)).intValue()).m30538b();
                    if (b == -1 || b > i5) {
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
    public static android.graphics.Point m26575a(boolean r3, int r4, int r5, int r6, int r7) {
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
            int r4 = com.google.android.exoplayer2.util.Util.m25362a(r0, r6)
            r3.<init>(r5, r4)
            return r3
        L23:
            android.graphics.Point r5 = new android.graphics.Point
            int r3 = com.google.android.exoplayer2.util.Util.m25362a(r3, r7)
            r5.<init>(r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.m26575a(boolean, int, int, int, int):android.graphics.Point");
    }
}
