package com.google.android.exoplayer2.trackselection;

import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.RendererConfiguration;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelection.Factory;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class DefaultTrackSelector extends MappingTrackSelector {
    private static final float FRACTION_TO_CONSIDER_FULLSCREEN = 0.98f;
    private static final int[] NO_TRACKS = new int[0];
    private static final int WITHIN_RENDERER_CAPABILITIES_BONUS = 1000;
    @Nullable
    private final Factory adaptiveTrackSelectionFactory;
    private final AtomicReference<DefaultTrackSelector$Parameters> parametersReference;

    private static int compareFormatValues(int i, int i2) {
        return i == -1 ? i2 == -1 ? 0 : -1 : i2 == -1 ? 1 : i - i2;
    }

    private static int compareInts(int i, int i2) {
        return i > i2 ? 1 : i2 > i ? -1 : 0;
    }

    protected static boolean isSupported(int i, boolean z) {
        i &= 7;
        if (i != 4) {
            if (!z || i != 3) {
                return false;
            }
        }
        return true;
    }

    public DefaultTrackSelector() {
        this(null);
    }

    public DefaultTrackSelector(BandwidthMeter bandwidthMeter) {
        this(new AdaptiveTrackSelection.Factory(bandwidthMeter));
    }

    public DefaultTrackSelector(@Nullable Factory factory) {
        this.adaptiveTrackSelectionFactory = factory;
        this.parametersReference = new AtomicReference(DefaultTrackSelector$Parameters.DEFAULT);
    }

    public void setParameters(DefaultTrackSelector$Parameters defaultTrackSelector$Parameters) {
        Assertions.checkNotNull(defaultTrackSelector$Parameters);
        if (((DefaultTrackSelector$Parameters) this.parametersReference.getAndSet(defaultTrackSelector$Parameters)).equals(defaultTrackSelector$Parameters) == null) {
            invalidate();
        }
    }

    public void setParameters(DefaultTrackSelector$ParametersBuilder defaultTrackSelector$ParametersBuilder) {
        setParameters(defaultTrackSelector$ParametersBuilder.build());
    }

    public DefaultTrackSelector$Parameters getParameters() {
        return (DefaultTrackSelector$Parameters) this.parametersReference.get();
    }

    public DefaultTrackSelector$ParametersBuilder buildUponParameters() {
        return getParameters().buildUpon();
    }

    @Deprecated
    public final void setRendererDisabled(int i, boolean z) {
        setParameters(buildUponParameters().setRendererDisabled(i, z));
    }

    @Deprecated
    public final boolean getRendererDisabled(int i) {
        return getParameters().getRendererDisabled(i);
    }

    @Deprecated
    public final void setSelectionOverride(int i, TrackGroupArray trackGroupArray, DefaultTrackSelector$SelectionOverride defaultTrackSelector$SelectionOverride) {
        setParameters(buildUponParameters().setSelectionOverride(i, trackGroupArray, defaultTrackSelector$SelectionOverride));
    }

    @Deprecated
    public final boolean hasSelectionOverride(int i, TrackGroupArray trackGroupArray) {
        return getParameters().hasSelectionOverride(i, trackGroupArray);
    }

    @Deprecated
    @Nullable
    public final DefaultTrackSelector$SelectionOverride getSelectionOverride(int i, TrackGroupArray trackGroupArray) {
        return getParameters().getSelectionOverride(i, trackGroupArray);
    }

    @Deprecated
    public final void clearSelectionOverride(int i, TrackGroupArray trackGroupArray) {
        setParameters(buildUponParameters().clearSelectionOverride(i, trackGroupArray));
    }

    @Deprecated
    public final void clearSelectionOverrides(int i) {
        setParameters(buildUponParameters().clearSelectionOverrides(i));
    }

    @Deprecated
    public final void clearSelectionOverrides() {
        setParameters(buildUponParameters().clearSelectionOverrides());
    }

    @Deprecated
    public void setTunnelingAudioSessionId(int i) {
        setParameters(buildUponParameters().setTunnelingAudioSessionId(i));
    }

    protected final Pair<RendererConfiguration[], TrackSelection[]> selectTracks(MappingTrackSelector$MappedTrackInfo mappingTrackSelector$MappedTrackInfo, int[][][] iArr, int[] iArr2) throws ExoPlaybackException {
        DefaultTrackSelector$Parameters defaultTrackSelector$Parameters = (DefaultTrackSelector$Parameters) this.parametersReference.get();
        int rendererCount = mappingTrackSelector$MappedTrackInfo.getRendererCount();
        iArr2 = selectAllTracks(mappingTrackSelector$MappedTrackInfo, iArr, iArr2, defaultTrackSelector$Parameters);
        for (int i = 0; i < rendererCount; i++) {
            if (defaultTrackSelector$Parameters.getRendererDisabled(i)) {
                iArr2[i] = 0;
            } else {
                TrackGroupArray trackGroups = mappingTrackSelector$MappedTrackInfo.getTrackGroups(i);
                if (defaultTrackSelector$Parameters.hasSelectionOverride(i, trackGroups)) {
                    DefaultTrackSelector$SelectionOverride selectionOverride = defaultTrackSelector$Parameters.getSelectionOverride(i, trackGroups);
                    if (selectionOverride == null) {
                        iArr2[i] = 0;
                    } else if (selectionOverride.length == 1) {
                        iArr2[i] = new FixedTrackSelection(trackGroups.get(selectionOverride.groupIndex), selectionOverride.tracks[0]);
                    } else {
                        iArr2[i] = ((Factory) Assertions.checkNotNull(this.adaptiveTrackSelectionFactory)).createTrackSelection(trackGroups.get(selectionOverride.groupIndex), selectionOverride.tracks);
                    }
                }
            }
        }
        Object obj = new RendererConfiguration[rendererCount];
        for (int i2 = 0; i2 < rendererCount; i2++) {
            Object obj2 = (defaultTrackSelector$Parameters.getRendererDisabled(i2) || (mappingTrackSelector$MappedTrackInfo.getRendererType(i2) != 5 && iArr2[i2] == null)) ? null : 1;
            obj[i2] = obj2 != null ? RendererConfiguration.DEFAULT : null;
        }
        maybeConfigureRenderersForTunneling(mappingTrackSelector$MappedTrackInfo, iArr, obj, iArr2, defaultTrackSelector$Parameters.tunnelingAudioSessionId);
        return Pair.create(obj, iArr2);
    }

    protected TrackSelection[] selectAllTracks(MappingTrackSelector$MappedTrackInfo mappingTrackSelector$MappedTrackInfo, int[][][] iArr, int[] iArr2, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters) throws ExoPlaybackException {
        DefaultTrackSelector defaultTrackSelector = this;
        MappingTrackSelector$MappedTrackInfo mappingTrackSelector$MappedTrackInfo2 = mappingTrackSelector$MappedTrackInfo;
        DefaultTrackSelector$Parameters defaultTrackSelector$Parameters2 = defaultTrackSelector$Parameters;
        int rendererCount = mappingTrackSelector$MappedTrackInfo.getRendererCount();
        TrackSelection[] trackSelectionArr = new TrackSelection[rendererCount];
        Object obj = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = 1;
            if (i >= rendererCount) {
                break;
            }
            if (2 == mappingTrackSelector$MappedTrackInfo2.getRendererType(i)) {
                if (obj == null) {
                    trackSelectionArr[i] = selectVideoTrack(mappingTrackSelector$MappedTrackInfo2.getTrackGroups(i), iArr[i], iArr2[i], defaultTrackSelector$Parameters, defaultTrackSelector.adaptiveTrackSelectionFactory);
                    obj = trackSelectionArr[i] != null ? 1 : null;
                }
                if (mappingTrackSelector$MappedTrackInfo2.getTrackGroups(i).length <= 0) {
                    i3 = 0;
                }
                i2 |= i3;
            }
            i++;
        }
        obj = null;
        Object obj2 = null;
        for (i = 0; i < rendererCount; i++) {
            int rendererType = mappingTrackSelector$MappedTrackInfo2.getRendererType(i);
            if (rendererType != 1) {
                if (rendererType != 2) {
                    if (rendererType != 3) {
                        trackSelectionArr[i] = selectOtherTrack(rendererType, mappingTrackSelector$MappedTrackInfo2.getTrackGroups(i), iArr[i], defaultTrackSelector$Parameters2);
                    } else if (obj2 == null) {
                        trackSelectionArr[i] = selectTextTrack(mappingTrackSelector$MappedTrackInfo2.getTrackGroups(i), iArr[i], defaultTrackSelector$Parameters2);
                        obj2 = trackSelectionArr[i] != null ? 1 : null;
                    }
                }
            } else if (obj == null) {
                trackSelectionArr[i] = selectAudioTrack(mappingTrackSelector$MappedTrackInfo2.getTrackGroups(i), iArr[i], iArr2[i], defaultTrackSelector$Parameters, i2 != 0 ? null : defaultTrackSelector.adaptiveTrackSelectionFactory);
                obj = trackSelectionArr[i] != null ? 1 : null;
            }
        }
        return trackSelectionArr;
    }

    @Nullable
    protected TrackSelection selectVideoTrack(TrackGroupArray trackGroupArray, int[][] iArr, int i, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters, @Nullable Factory factory) throws ExoPlaybackException {
        i = (defaultTrackSelector$Parameters.forceLowestBitrate || factory == null) ? 0 : selectAdaptiveVideoTrack(trackGroupArray, iArr, i, defaultTrackSelector$Parameters, factory);
        return i == 0 ? selectFixedVideoTrack(trackGroupArray, iArr, defaultTrackSelector$Parameters) : i;
    }

    @Nullable
    private static TrackSelection selectAdaptiveVideoTrack(TrackGroupArray trackGroupArray, int[][] iArr, int i, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters, Factory factory) throws ExoPlaybackException {
        TrackGroupArray trackGroupArray2 = trackGroupArray;
        DefaultTrackSelector$Parameters defaultTrackSelector$Parameters2 = defaultTrackSelector$Parameters;
        int i2 = defaultTrackSelector$Parameters2.allowNonSeamlessAdaptiveness ? 24 : 16;
        boolean z = defaultTrackSelector$Parameters2.allowMixedMimeAdaptiveness && (i & i2) != 0;
        for (int i3 = 0; i3 < trackGroupArray2.length; i3++) {
            TrackGroup trackGroup = trackGroupArray2.get(i3);
            int[] adaptiveVideoTracksForGroup = getAdaptiveVideoTracksForGroup(trackGroup, iArr[i3], z, i2, defaultTrackSelector$Parameters2.maxVideoWidth, defaultTrackSelector$Parameters2.maxVideoHeight, defaultTrackSelector$Parameters2.maxVideoBitrate, defaultTrackSelector$Parameters2.viewportWidth, defaultTrackSelector$Parameters2.viewportHeight, defaultTrackSelector$Parameters2.viewportOrientationMayChange);
            if (adaptiveVideoTracksForGroup.length > 0) {
                return ((Factory) Assertions.checkNotNull(factory)).createTrackSelection(trackGroup, adaptiveVideoTracksForGroup);
            }
        }
        return null;
    }

    private static int[] getAdaptiveVideoTracksForGroup(TrackGroup trackGroup, int[] iArr, boolean z, int i, int i2, int i3, int i4, int i5, int i6, boolean z2) {
        TrackGroup trackGroup2 = trackGroup;
        if (trackGroup2.length < 2) {
            return NO_TRACKS;
        }
        List viewportFilteredTrackIndices = getViewportFilteredTrackIndices(trackGroup2, i5, i6, z2);
        if (viewportFilteredTrackIndices.size() < 2) {
            return NO_TRACKS;
        }
        String str;
        if (z) {
            str = null;
        } else {
            HashSet hashSet = new HashSet();
            String str2 = null;
            int i7 = 0;
            for (int i8 = 0; i8 < viewportFilteredTrackIndices.size(); i8++) {
                String str3 = trackGroup2.getFormat(((Integer) viewportFilteredTrackIndices.get(i8)).intValue()).sampleMimeType;
                if (hashSet.add(str3)) {
                    int adaptiveVideoTrackCountForMimeType = getAdaptiveVideoTrackCountForMimeType(trackGroup, iArr, i, str3, i2, i3, i4, viewportFilteredTrackIndices);
                    if (adaptiveVideoTrackCountForMimeType > i7) {
                        i7 = adaptiveVideoTrackCountForMimeType;
                        str2 = str3;
                    }
                }
            }
            str = str2;
        }
        filterAdaptiveVideoTrackCountForMimeType(trackGroup, iArr, i, str, i2, i3, i4, viewportFilteredTrackIndices);
        return viewportFilteredTrackIndices.size() < 2 ? NO_TRACKS : Util.toArray(viewportFilteredTrackIndices);
    }

    private static int getAdaptiveVideoTrackCountForMimeType(TrackGroup trackGroup, int[] iArr, int i, @Nullable String str, int i2, int i3, int i4, List<Integer> list) {
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            int intValue = ((Integer) list.get(i6)).intValue();
            TrackGroup trackGroup2 = trackGroup;
            if (isSupportedAdaptiveVideoTrack(trackGroup.getFormat(intValue), str, iArr[intValue], i, i2, i3, i4)) {
                i5++;
            }
        }
        return i5;
    }

    private static void filterAdaptiveVideoTrackCountForMimeType(TrackGroup trackGroup, int[] iArr, int i, @Nullable String str, int i2, int i3, int i4, List<Integer> list) {
        List<Integer> list2 = list;
        for (int size = list.size() - 1; size >= 0; size--) {
            int intValue = ((Integer) list2.get(size)).intValue();
            TrackGroup trackGroup2 = trackGroup;
            if (!isSupportedAdaptiveVideoTrack(trackGroup.getFormat(intValue), str, iArr[intValue], i, i2, i3, i4)) {
                list2.remove(size);
            }
        }
    }

    private static boolean isSupportedAdaptiveVideoTrack(Format format, @Nullable String str, int i, int i2, int i3, int i4, int i5) {
        if (!isSupported(i, false) || (i & i2) == 0) {
            return false;
        }
        if (str != null && Util.areEqual(format.sampleMimeType, str) == null) {
            return false;
        }
        str = format.width;
        if (str != -1 && str > i3) {
            return false;
        }
        str = format.height;
        if (str != -1 && str > i4) {
            return false;
        }
        format = format.bitrate;
        if (format == -1 || format <= i5) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @androidx.annotation.Nullable
    private static com.google.android.exoplayer2.trackselection.TrackSelection selectFixedVideoTrack(com.google.android.exoplayer2.source.TrackGroupArray r19, int[][] r20, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r21) {
        /*
        r0 = r19;
        r1 = r21;
        r3 = -1;
        r5 = 0;
        r6 = 0;
        r7 = 0;
        r8 = 0;
        r9 = -1;
        r10 = -1;
    L_0x000b:
        r11 = r0.length;
        if (r5 >= r11) goto L_0x00c9;
    L_0x000f:
        r11 = r0.get(r5);
        r12 = r1.viewportWidth;
        r13 = r1.viewportHeight;
        r14 = r1.viewportOrientationMayChange;
        r12 = getViewportFilteredTrackIndices(r11, r12, r13, r14);
        r13 = r20[r5];
        r14 = r10;
        r10 = r9;
        r9 = r8;
        r8 = r7;
        r7 = r6;
        r6 = 0;
    L_0x0025:
        r15 = r11.length;
        if (r6 >= r15) goto L_0x00bd;
    L_0x0029:
        r15 = r13[r6];
        r2 = r1.exceedRendererCapabilitiesIfNecessary;
        r2 = isSupported(r15, r2);
        if (r2 == 0) goto L_0x00b6;
    L_0x0033:
        r2 = r11.getFormat(r6);
        r15 = java.lang.Integer.valueOf(r6);
        r15 = r12.contains(r15);
        r17 = 1;
        if (r15 == 0) goto L_0x005d;
    L_0x0043:
        r15 = r2.width;
        if (r15 == r3) goto L_0x004b;
    L_0x0047:
        r4 = r1.maxVideoWidth;
        if (r15 > r4) goto L_0x005d;
    L_0x004b:
        r4 = r2.height;
        if (r4 == r3) goto L_0x0053;
    L_0x004f:
        r15 = r1.maxVideoHeight;
        if (r4 > r15) goto L_0x005d;
    L_0x0053:
        r4 = r2.bitrate;
        if (r4 == r3) goto L_0x005b;
    L_0x0057:
        r15 = r1.maxVideoBitrate;
        if (r4 > r15) goto L_0x005d;
    L_0x005b:
        r4 = 1;
        goto L_0x005e;
    L_0x005d:
        r4 = 0;
    L_0x005e:
        if (r4 != 0) goto L_0x0065;
    L_0x0060:
        r15 = r1.exceedVideoConstraintsIfNecessary;
        if (r15 != 0) goto L_0x0065;
    L_0x0064:
        goto L_0x00b6;
    L_0x0065:
        if (r4 == 0) goto L_0x0069;
    L_0x0067:
        r15 = 2;
        goto L_0x006a;
    L_0x0069:
        r15 = 1;
    L_0x006a:
        r3 = r13[r6];
        r0 = 0;
        r3 = isSupported(r3, r0);
        if (r3 == 0) goto L_0x0075;
    L_0x0073:
        r15 = r15 + 1000;
    L_0x0075:
        if (r15 <= r9) goto L_0x007a;
    L_0x0077:
        r18 = 1;
        goto L_0x007c;
    L_0x007a:
        r18 = 0;
    L_0x007c:
        if (r15 != r9) goto L_0x00ab;
    L_0x007e:
        r0 = r1.forceLowestBitrate;
        if (r0 == 0) goto L_0x0090;
    L_0x0082:
        r0 = r2.bitrate;
        r0 = compareFormatValues(r0, r14);
        if (r0 >= 0) goto L_0x008d;
    L_0x008a:
        r18 = 1;
        goto L_0x00ab;
    L_0x008d:
        r18 = 0;
        goto L_0x00ab;
    L_0x0090:
        r0 = r2.getPixelCount();
        if (r0 == r10) goto L_0x009b;
    L_0x0096:
        r0 = compareFormatValues(r0, r10);
        goto L_0x00a1;
    L_0x009b:
        r0 = r2.bitrate;
        r0 = compareFormatValues(r0, r14);
    L_0x00a1:
        if (r3 == 0) goto L_0x00a8;
    L_0x00a3:
        if (r4 == 0) goto L_0x00a8;
    L_0x00a5:
        if (r0 <= 0) goto L_0x008d;
    L_0x00a7:
        goto L_0x008a;
    L_0x00a8:
        if (r0 >= 0) goto L_0x008d;
    L_0x00aa:
        goto L_0x008a;
    L_0x00ab:
        if (r18 == 0) goto L_0x00b6;
    L_0x00ad:
        r14 = r2.bitrate;
        r10 = r2.getPixelCount();
        r8 = r6;
        r7 = r11;
        r9 = r15;
    L_0x00b6:
        r6 = r6 + 1;
        r3 = -1;
        r0 = r19;
        goto L_0x0025;
    L_0x00bd:
        r5 = r5 + 1;
        r3 = -1;
        r0 = r19;
        r6 = r7;
        r7 = r8;
        r8 = r9;
        r9 = r10;
        r10 = r14;
        goto L_0x000b;
    L_0x00c9:
        if (r6 != 0) goto L_0x00ce;
    L_0x00cb:
        r16 = 0;
        goto L_0x00d5;
    L_0x00ce:
        r2 = new com.google.android.exoplayer2.trackselection.FixedTrackSelection;
        r2.<init>(r6, r7);
        r16 = r2;
    L_0x00d5:
        return r16;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.selectFixedVideoTrack(com.google.android.exoplayer2.source.TrackGroupArray, int[][], com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters):com.google.android.exoplayer2.trackselection.TrackSelection");
    }

    @Nullable
    protected TrackSelection selectAudioTrack(TrackGroupArray trackGroupArray, int[][] iArr, int i, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters, @Nullable Factory factory) throws ExoPlaybackException {
        TrackGroupArray trackGroupArray2 = trackGroupArray;
        DefaultTrackSelector$Parameters defaultTrackSelector$Parameters2 = defaultTrackSelector$Parameters;
        Factory factory2 = factory;
        TrackSelection trackSelection = null;
        int i2 = 0;
        int i3 = -1;
        int i4 = -1;
        while (i2 < trackGroupArray2.length) {
            TrackGroup trackGroup = trackGroupArray2.get(i2);
            int[] iArr2 = iArr[i2];
            int i5 = i4;
            DefaultTrackSelector$AudioTrackScore defaultTrackSelector$AudioTrackScore = trackSelection;
            int i6 = i3;
            for (i3 = 0; i3 < trackGroup.length; i3++) {
                if (isSupported(iArr2[i3], defaultTrackSelector$Parameters2.exceedRendererCapabilitiesIfNecessary)) {
                    DefaultTrackSelector$AudioTrackScore defaultTrackSelector$AudioTrackScore2 = new DefaultTrackSelector$AudioTrackScore(trackGroup.getFormat(i3), defaultTrackSelector$Parameters2, iArr2[i3]);
                    if (defaultTrackSelector$AudioTrackScore == null || defaultTrackSelector$AudioTrackScore2.compareTo(defaultTrackSelector$AudioTrackScore) > 0) {
                        i6 = i2;
                        i5 = i3;
                        defaultTrackSelector$AudioTrackScore = defaultTrackSelector$AudioTrackScore2;
                    }
                }
            }
            i2++;
            i3 = i6;
            Object obj = defaultTrackSelector$AudioTrackScore;
            i4 = i5;
        }
        if (i3 == -1) {
            return null;
        }
        TrackGroup trackGroup2 = trackGroupArray2.get(i3);
        if (!(defaultTrackSelector$Parameters2.forceLowestBitrate || factory2 == null)) {
            int[] adaptiveAudioTracks = getAdaptiveAudioTracks(trackGroup2, iArr[i3], defaultTrackSelector$Parameters2.allowMixedMimeAdaptiveness);
            if (adaptiveAudioTracks.length > 0) {
                return factory2.createTrackSelection(trackGroup2, adaptiveAudioTracks);
            }
        }
        return new FixedTrackSelection(trackGroup2, i4);
    }

    private static int[] getAdaptiveAudioTracks(TrackGroup trackGroup, int[] iArr, boolean z) {
        HashSet hashSet = new HashSet();
        Object obj = null;
        boolean z2 = false;
        for (int i = 0; i < trackGroup.length; i++) {
            Format format = trackGroup.getFormat(i);
            DefaultTrackSelector$AudioConfigurationTuple defaultTrackSelector$AudioConfigurationTuple = new DefaultTrackSelector$AudioConfigurationTuple(format.channelCount, format.sampleRate, z ? null : format.sampleMimeType);
            if (hashSet.add(defaultTrackSelector$AudioConfigurationTuple)) {
                boolean adaptiveAudioTrackCount = getAdaptiveAudioTrackCount(trackGroup, iArr, defaultTrackSelector$AudioConfigurationTuple);
                if (adaptiveAudioTrackCount > z2) {
                    z2 = adaptiveAudioTrackCount;
                    obj = defaultTrackSelector$AudioConfigurationTuple;
                }
            }
        }
        if (z2 <= true) {
            return NO_TRACKS;
        }
        z = new int[z2];
        int i2 = 0;
        for (int i3 = 0; i3 < trackGroup.length; i3++) {
            if (isSupportedAdaptiveAudioTrack(trackGroup.getFormat(i3), iArr[i3], (DefaultTrackSelector$AudioConfigurationTuple) Assertions.checkNotNull(obj))) {
                int i4 = i2 + 1;
                z[i2] = i3;
                i2 = i4;
            }
        }
        return z;
    }

    private static int getAdaptiveAudioTrackCount(TrackGroup trackGroup, int[] iArr, DefaultTrackSelector$AudioConfigurationTuple defaultTrackSelector$AudioConfigurationTuple) {
        int i = 0;
        for (int i2 = 0; i2 < trackGroup.length; i2++) {
            if (isSupportedAdaptiveAudioTrack(trackGroup.getFormat(i2), iArr[i2], defaultTrackSelector$AudioConfigurationTuple)) {
                i++;
            }
        }
        return i;
    }

    private static boolean isSupportedAdaptiveAudioTrack(Format format, int i, DefaultTrackSelector$AudioConfigurationTuple defaultTrackSelector$AudioConfigurationTuple) {
        if (isSupported(i, false) == 0 || format.channelCount != defaultTrackSelector$AudioConfigurationTuple.channelCount || format.sampleRate != defaultTrackSelector$AudioConfigurationTuple.sampleRate) {
            return false;
        }
        i = defaultTrackSelector$AudioConfigurationTuple.mimeType;
        if (i == 0 || TextUtils.equals(i, format.sampleMimeType) != null) {
            return true;
        }
        return false;
    }

    @Nullable
    protected TrackSelection selectTextTrack(TrackGroupArray trackGroupArray, int[][] iArr, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters) throws ExoPlaybackException {
        TrackGroupArray trackGroupArray2 = trackGroupArray;
        DefaultTrackSelector$Parameters defaultTrackSelector$Parameters2 = defaultTrackSelector$Parameters;
        int i = 0;
        TrackGroup trackGroup = null;
        int i2 = 0;
        int i3 = 0;
        while (i < trackGroupArray2.length) {
            TrackGroup trackGroup2 = trackGroupArray2.get(i);
            int[] iArr2 = iArr[i];
            int i4 = i3;
            i3 = i2;
            TrackGroup trackGroup3 = trackGroup;
            for (int i5 = 0; i5 < trackGroup2.length; i5++) {
                if (isSupported(iArr2[i5], defaultTrackSelector$Parameters2.exceedRendererCapabilitiesIfNecessary)) {
                    Format format = trackGroup2.getFormat(i5);
                    int i6 = format.selectionFlags & (defaultTrackSelector$Parameters2.disabledTextTrackSelectionFlags ^ -1);
                    int i7 = 1;
                    Object obj = (i6 & 1) != 0 ? 1 : null;
                    Object obj2 = (i6 & 2) != 0 ? 1 : null;
                    boolean formatHasLanguage = formatHasLanguage(format, defaultTrackSelector$Parameters2.preferredTextLanguage);
                    if (!formatHasLanguage) {
                        if (!defaultTrackSelector$Parameters2.selectUndeterminedTextLanguage || !formatHasNoLanguage(format)) {
                            if (obj != null) {
                                i7 = 3;
                            } else if (obj2 != null) {
                                if (formatHasLanguage(format, defaultTrackSelector$Parameters2.preferredAudioLanguage)) {
                                    i7 = 2;
                                }
                            }
                            if (isSupported(iArr2[i5], false)) {
                                i7 += 1000;
                            }
                            if (i7 > i4) {
                                i3 = i5;
                                trackGroup3 = trackGroup2;
                                i4 = i7;
                            }
                        }
                    }
                    int i8 = obj != null ? 8 : obj2 == null ? 6 : 4;
                    i7 = i8 + formatHasLanguage;
                    if (isSupported(iArr2[i5], false)) {
                        i7 += 1000;
                    }
                    if (i7 > i4) {
                        i3 = i5;
                        trackGroup3 = trackGroup2;
                        i4 = i7;
                    }
                }
            }
            i++;
            trackGroup = trackGroup3;
            i2 = i3;
            i3 = i4;
        }
        return trackGroup == null ? null : new FixedTrackSelection(trackGroup, i2);
    }

    @Nullable
    protected TrackSelection selectOtherTrack(int i, TrackGroupArray trackGroupArray, int[][] iArr, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters) throws ExoPlaybackException {
        TrackGroup trackGroup = null;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < trackGroupArray.length) {
            TrackGroup trackGroup2 = trackGroupArray.get(i2);
            int[] iArr2 = iArr[i2];
            int i5 = i4;
            i4 = i3;
            TrackGroup trackGroup3 = trackGroup;
            for (int i6 = 0; i6 < trackGroup2.length; i6++) {
                if (isSupported(iArr2[i6], defaultTrackSelector$Parameters.exceedRendererCapabilitiesIfNecessary)) {
                    int i7 = 1;
                    if (((trackGroup2.getFormat(i6).selectionFlags & 1) != 0 ? 1 : null) != null) {
                        i7 = 2;
                    }
                    if (isSupported(iArr2[i6], false)) {
                        i7 += 1000;
                    }
                    if (i7 > i5) {
                        i4 = i6;
                        trackGroup3 = trackGroup2;
                        i5 = i7;
                    }
                }
            }
            i2++;
            trackGroup = trackGroup3;
            i3 = i4;
            i4 = i5;
        }
        if (trackGroup == null) {
            return null;
        }
        return new FixedTrackSelection(trackGroup, i3);
    }

    private static void maybeConfigureRenderersForTunneling(MappingTrackSelector$MappedTrackInfo mappingTrackSelector$MappedTrackInfo, int[][][] iArr, RendererConfiguration[] rendererConfigurationArr, TrackSelection[] trackSelectionArr, int i) {
        if (i != 0) {
            int i2 = 0;
            int i3 = 0;
            int i4 = -1;
            int i5 = -1;
            while (i3 < mappingTrackSelector$MappedTrackInfo.getRendererCount()) {
                int rendererType = mappingTrackSelector$MappedTrackInfo.getRendererType(i3);
                TrackSelection trackSelection = trackSelectionArr[i3];
                if ((rendererType == 1 || rendererType == 2) && trackSelection != null && rendererSupportsTunneling(iArr[i3], mappingTrackSelector$MappedTrackInfo.getTrackGroups(i3), trackSelection)) {
                    if (rendererType == 1) {
                        if (i5 == -1) {
                            i5 = i3;
                        }
                    } else if (i4 == -1) {
                        i4 = i3;
                    }
                    mappingTrackSelector$MappedTrackInfo = null;
                    break;
                }
                i3++;
            }
            mappingTrackSelector$MappedTrackInfo = true;
            if (!(i5 == -1 || i4 == -1)) {
                i2 = 1;
            }
            if ((mappingTrackSelector$MappedTrackInfo & i2) != null) {
                mappingTrackSelector$MappedTrackInfo = new RendererConfiguration(i);
                rendererConfigurationArr[i5] = mappingTrackSelector$MappedTrackInfo;
                rendererConfigurationArr[i4] = mappingTrackSelector$MappedTrackInfo;
            }
        }
    }

    private static boolean rendererSupportsTunneling(int[][] iArr, TrackGroupArray trackGroupArray, TrackSelection trackSelection) {
        if (trackSelection == null) {
            return false;
        }
        trackGroupArray = trackGroupArray.indexOf(trackSelection.getTrackGroup());
        for (int i = 0; i < trackSelection.length(); i++) {
            if ((iArr[trackGroupArray][trackSelection.getIndexInTrackGroup(i)] & 32) != 32) {
                return false;
            }
        }
        return 1;
    }

    protected static boolean formatHasNoLanguage(Format format) {
        if (!TextUtils.isEmpty(format.language)) {
            if (formatHasLanguage(format, C.LANGUAGE_UNDETERMINED) == null) {
                return null;
            }
        }
        return true;
    }

    protected static boolean formatHasLanguage(Format format, @Nullable String str) {
        return (str == null || TextUtils.equals(str, Util.normalizeLanguageCode(format.language)) == null) ? null : true;
    }

    private static List<Integer> getViewportFilteredTrackIndices(TrackGroup trackGroup, int i, int i2, boolean z) {
        List arrayList = new ArrayList(trackGroup.length);
        for (int i3 = 0; i3 < trackGroup.length; i3++) {
            arrayList.add(Integer.valueOf(i3));
        }
        if (i != Integer.MAX_VALUE) {
            if (i2 != Integer.MAX_VALUE) {
                boolean z2 = true;
                for (int i4 = 0; i4 < trackGroup.length; i4++) {
                    Format format = trackGroup.getFormat(i4);
                    int i5 = format.width;
                    if (i5 > 0) {
                        int i6 = format.height;
                        if (i6 > 0) {
                            Point maxVideoSizeInViewport = getMaxVideoSizeInViewport(z, i, i2, i5, i6);
                            i6 = format.width;
                            int i7 = format.height;
                            boolean z3 = i6 * i7;
                            if (i6 >= ((int) (((float) maxVideoSizeInViewport.x) * FRACTION_TO_CONSIDER_FULLSCREEN)) && i7 >= ((int) (((float) maxVideoSizeInViewport.y) * FRACTION_TO_CONSIDER_FULLSCREEN)) && z3 < z2) {
                                z2 = z3;
                            }
                        }
                    }
                }
                if (!z2) {
                    for (i = arrayList.size() - 1; i >= 0; i--) {
                        boolean pixelCount = trackGroup.getFormat(((Integer) arrayList.get(i)).intValue()).getPixelCount();
                        if (pixelCount || pixelCount > z2) {
                            arrayList.remove(i);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private static Point getMaxVideoSizeInViewport(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        if (z) {
            z = true;
            boolean z3 = i3 > i4;
            if (i <= i2) {
                z = false;
            }
            if (z3 != z) {
                z = i3 * i;
                z2 = i4 * i2;
                if (z < z2) {
                    return new Point(i2, Util.ceilDivide(z2, i3));
                }
                return new Point(Util.ceilDivide(z, i4), i);
            }
        }
        int i5 = i2;
        i2 = i;
        i = i5;
        z = i3 * i;
        z2 = i4 * i2;
        if (z < z2) {
            return new Point(Util.ceilDivide(z, i4), i);
        }
        return new Point(i2, Util.ceilDivide(z2, i3));
    }
}
