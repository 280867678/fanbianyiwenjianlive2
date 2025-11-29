package com.google.android.exoplayer2.trackselection;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.RendererConfiguration;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import p013c.p017b.p018a.p019a.RendererCapabilities;

/* loaded from: classes.dex */
public abstract class MappingTrackSelector extends TrackSelector {
    @Nullable

    /* renamed from: c */
    public MappedTrackInfo f18551c;

    /* loaded from: classes.dex */
    public static final class MappedTrackInfo {

        /* renamed from: a */
        public final int f18552a;

        /* renamed from: b */
        public final String[] f18553b;

        /* renamed from: c */
        public final int[] f18554c;

        /* renamed from: d */
        public final TrackGroupArray[] f18555d;

        /* renamed from: e */
        public final int[] f18556e;

        /* renamed from: f */
        public final int[][][] f18557f;

        /* renamed from: g */
        public final TrackGroupArray f18558g;

        public MappedTrackInfo(String[] strArr, int[] iArr, TrackGroupArray[] trackGroupArrayArr, int[] iArr2, int[][][] iArr3, TrackGroupArray trackGroupArray) {
            this.f18553b = strArr;
            this.f18554c = iArr;
            this.f18555d = trackGroupArrayArr;
            this.f18557f = iArr3;
            this.f18556e = iArr2;
            this.f18558g = trackGroupArray;
            this.f18552a = iArr.length;
        }

        /* renamed from: a */
        public int m26526a() {
            return this.f18552a;
        }

        /* renamed from: b */
        public int m26520b(int i) {
            return this.f18554c[i];
        }

        /* renamed from: c */
        public TrackGroupArray m26519c(int i) {
            return this.f18555d[i];
        }

        /* renamed from: a */
        public String m26525a(int i) {
            return this.f18553b[i];
        }

        /* renamed from: b */
        public TrackGroupArray m26521b() {
            return this.f18558g;
        }

        /* renamed from: a */
        public int m26524a(int i, int i2, int i3) {
            return RendererCapabilities.m36052c(this.f18557f[i][i2][i3]);
        }

        /* renamed from: a */
        public int m26523a(int i, int i2, boolean z) {
            int i3 = this.f18555d[i].m27960a(i2).f16877a;
            int[] iArr = new int[i3];
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                int a = m26524a(i, i2, i5);
                if (a == 4 || (z && a == 3)) {
                    i4++;
                    iArr[i4] = i5;
                }
            }
            return m26522a(i, i2, Arrays.copyOf(iArr, i4));
        }

        /* renamed from: a */
        public int m26522a(int i, int i2, int[] iArr) {
            String str = null;
            boolean z = false;
            int i3 = 0;
            int i4 = 16;
            for (int i5 = 0; i5 < iArr.length; i5++) {
                String str2 = this.f18555d[i].m27960a(i2).m27966a(iArr[i5]).f13932l;
                i3++;
                if (i3 == 0) {
                    str = str2;
                } else {
                    z |= !Util.m25334a((Object) str, (Object) str2);
                }
                i4 = Math.min(i4, RendererCapabilities.m36053b(this.f18557f[i][i2][i5]));
            }
            return z ? Math.min(i4, this.f18556e[i]) : i4;
        }
    }

    /* renamed from: a */
    public abstract Pair<RendererConfiguration[], ExoTrackSelection[]> mo26530a(MappedTrackInfo mappedTrackInfo, int[][][] iArr, int[] iArr2, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) throws ExoPlaybackException;

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector
    /* renamed from: a */
    public final void mo26497a(@Nullable Object obj) {
        this.f18551c = (MappedTrackInfo) obj;
    }

    @Nullable
    /* renamed from: c */
    public final MappedTrackInfo m26527c() {
        return this.f18551c;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector
    /* renamed from: a */
    public final TrackSelectorResult mo26496a(com.google.android.exoplayer2.RendererCapabilities[] rendererCapabilitiesArr, TrackGroupArray trackGroupArray, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) throws ExoPlaybackException {
        int[] iArr;
        int[] iArr2 = new int[rendererCapabilitiesArr.length + 1];
        TrackGroup[][] trackGroupArr = new TrackGroup[rendererCapabilitiesArr.length + 1];
        int[][][] iArr3 = new int[rendererCapabilitiesArr.length + 1][];
        for (int i = 0; i < trackGroupArr.length; i++) {
            int i2 = trackGroupArray.f16881b;
            trackGroupArr[i] = new TrackGroup[i2];
            iArr3[i] = new int[i2];
        }
        int[] a = m26529a(rendererCapabilitiesArr);
        for (int i3 = 0; i3 < trackGroupArray.f16881b; i3++) {
            TrackGroup a2 = trackGroupArray.m27960a(i3);
            int a3 = m26528a(rendererCapabilitiesArr, a2, iArr2, MimeTypes.m25571g(a2.m27966a(0).f13932l) == 5);
            if (a3 == rendererCapabilitiesArr.length) {
                iArr = new int[a2.f16877a];
            } else {
                iArr = m26531a(rendererCapabilitiesArr[a3], a2);
            }
            int i4 = iArr2[a3];
            trackGroupArr[a3][i4] = a2;
            iArr3[a3][i4] = iArr;
            iArr2[a3] = iArr2[a3] + 1;
        }
        TrackGroupArray[] trackGroupArrayArr = new TrackGroupArray[rendererCapabilitiesArr.length];
        String[] strArr = new String[rendererCapabilitiesArr.length];
        int[] iArr4 = new int[rendererCapabilitiesArr.length];
        for (int i5 = 0; i5 < rendererCapabilitiesArr.length; i5++) {
            int i6 = iArr2[i5];
            trackGroupArrayArr[i5] = new TrackGroupArray((TrackGroup[]) Util.m25312a(trackGroupArr[i5], i6));
            iArr3[i5] = (int[][]) Util.m25312a(iArr3[i5], i6);
            strArr[i5] = rendererCapabilitiesArr[i5].getName();
            iArr4[i5] = rendererCapabilitiesArr[i5].getTrackType();
        }
        MappedTrackInfo mappedTrackInfo = new MappedTrackInfo(strArr, iArr4, trackGroupArrayArr, a, iArr3, new TrackGroupArray((TrackGroup[]) Util.m25312a(trackGroupArr[rendererCapabilitiesArr.length], iArr2[rendererCapabilitiesArr.length])));
        Pair<RendererConfiguration[], ExoTrackSelection[]> a4 = mo26530a(mappedTrackInfo, iArr3, a, mediaPeriodId, timeline);
        return new TrackSelectorResult((RendererConfiguration[]) a4.first, (ExoTrackSelection[]) a4.second, mappedTrackInfo);
    }

    /* renamed from: a */
    public static int m26528a(com.google.android.exoplayer2.RendererCapabilities[] rendererCapabilitiesArr, TrackGroup trackGroup, int[] iArr, boolean z) throws ExoPlaybackException {
        int length = rendererCapabilitiesArr.length;
        int i = 0;
        boolean z2 = true;
        for (int i2 = 0; i2 < rendererCapabilitiesArr.length; i2++) {
            com.google.android.exoplayer2.RendererCapabilities rendererCapabilities = rendererCapabilitiesArr[i2];
            int i3 = 0;
            for (int i4 = 0; i4 < trackGroup.f16877a; i4++) {
                i3 = Math.max(i3, RendererCapabilities.m36052c(rendererCapabilities.mo25067a(trackGroup.m27966a(i4))));
            }
            boolean z3 = iArr[i2] == 0;
            if (i3 > i || (i3 == i && z && !z2 && z3)) {
                length = i2;
                z2 = z3;
                i = i3;
            }
        }
        return length;
    }

    /* renamed from: a */
    public static int[] m26531a(com.google.android.exoplayer2.RendererCapabilities rendererCapabilities, TrackGroup trackGroup) throws ExoPlaybackException {
        int[] iArr = new int[trackGroup.f16877a];
        for (int i = 0; i < trackGroup.f16877a; i++) {
            iArr[i] = rendererCapabilities.mo25067a(trackGroup.m27966a(i));
        }
        return iArr;
    }

    /* renamed from: a */
    public static int[] m26529a(com.google.android.exoplayer2.RendererCapabilities[] rendererCapabilitiesArr) throws ExoPlaybackException {
        int[] iArr = new int[rendererCapabilitiesArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = rendererCapabilitiesArr[i].mo28574n();
        }
        return iArr;
    }
}
