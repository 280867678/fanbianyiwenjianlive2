package com.googlecode.mp4parser.authoring.builder;

import com.coremedia.iso.boxes.OriginalFormatBox;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.coremedia.iso.boxes.sampleentry.VisualSampleEntry;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.util.Math;
import com.googlecode.mp4parser.util.Path;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Logger;

public class SyncSampleIntersectFinderImpl implements FragmentIntersectionFinder {
    private static Logger LOG = Logger.getLogger(SyncSampleIntersectFinderImpl.class.getName());
    private final int minFragmentDurationSeconds;
    private Movie movie;
    private Track referenceTrack;

    public SyncSampleIntersectFinderImpl(Movie movie, Track track, int i) {
        this.movie = movie;
        this.referenceTrack = track;
        this.minFragmentDurationSeconds = i;
    }

    static String getFormat(Track track) {
        track = track.getSampleDescriptionBox().getSampleEntry();
        String type = track.getType();
        String str = VisualSampleEntry.TYPE_ENCRYPTED;
        return (type.equals(str) || type.equals(AudioSampleEntry.TYPE_ENCRYPTED) || type.equals(str)) ? ((OriginalFormatBox) Path.getPath(track, "sinf/frma")).getDataFormat() : type;
    }

    public long[] sampleNumbers(Track track) {
        SyncSampleIntersectFinderImpl syncSampleIntersectFinderImpl = this;
        Track track2 = track;
        String str = "vide";
        if (!str.equals(track.getHandler())) {
            String str2 = "There was absolutely no Track with sync samples. I can't work with that!";
            long j = 1;
            int i = 0;
            long[] sampleNumbers;
            long[] jArr;
            double d;
            double d2;
            if ("soun".equals(track.getHandler())) {
                if (syncSampleIntersectFinderImpl.referenceTrack == null) {
                    for (Track track3 : syncSampleIntersectFinderImpl.movie.getTracks()) {
                        if (track3.getSyncSamples() != null && str.equals(track3.getHandler()) && track3.getSyncSamples().length > 0) {
                            syncSampleIntersectFinderImpl.referenceTrack = track3;
                        }
                    }
                }
                Track track4 = syncSampleIntersectFinderImpl.referenceTrack;
                if (track4 != null) {
                    double size;
                    AudioSampleEntry audioSampleEntry;
                    double sampleRate;
                    double d3;
                    sampleNumbers = sampleNumbers(track4);
                    int size2 = syncSampleIntersectFinderImpl.referenceTrack.getSamples().size();
                    jArr = new long[sampleNumbers.length];
                    long j2 = 192000;
                    for (Track track5 : syncSampleIntersectFinderImpl.movie.getTracks()) {
                        if (getFormat(track).equals(getFormat(track5))) {
                            AudioSampleEntry audioSampleEntry2 = (AudioSampleEntry) track5.getSampleDescriptionBox().getSampleEntry();
                            if (audioSampleEntry2.getSampleRate() < 192000) {
                                j2 = audioSampleEntry2.getSampleRate();
                                size = (double) ((long) track5.getSamples().size());
                                double d4 = (double) size2;
                                Double.isNaN(size);
                                Double.isNaN(d4);
                                size /= d4;
                                long j3 = track5.getSampleDurations()[0];
                                size2 = 0;
                                while (size2 < jArr.length) {
                                    d4 = (double) (sampleNumbers[size2] - j);
                                    Double.isNaN(d4);
                                    d4 *= size;
                                    d = (double) j3;
                                    Double.isNaN(d);
                                    jArr[size2] = (long) Math.ceil(d4 * d);
                                    size2++;
                                    j = 1;
                                }
                                audioSampleEntry = (AudioSampleEntry) track.getSampleDescriptionBox().getSampleEntry();
                                j = track.getSampleDurations()[0];
                                sampleRate = (double) audioSampleEntry.getSampleRate();
                                d2 = (double) j2;
                                Double.isNaN(sampleRate);
                                Double.isNaN(d2);
                                sampleRate /= d2;
                                if (sampleRate != Math.rint(sampleRate)) {
                                    while (i < jArr.length) {
                                        d3 = (double) jArr[i];
                                        Double.isNaN(d3);
                                        d3 *= sampleRate;
                                        size = (double) j;
                                        Double.isNaN(size);
                                        jArr[i] = (long) ((d3 / size) + 1.0d);
                                        i++;
                                    }
                                    return jArr;
                                }
                                throw new RuntimeException("Sample rates must be a multiple of the lowest sample rate to create a correct file!");
                            }
                        }
                        j = 1;
                    }
                    audioSampleEntry = (AudioSampleEntry) track.getSampleDescriptionBox().getSampleEntry();
                    j = track.getSampleDurations()[0];
                    sampleRate = (double) audioSampleEntry.getSampleRate();
                    d2 = (double) j2;
                    Double.isNaN(sampleRate);
                    Double.isNaN(d2);
                    sampleRate /= d2;
                    if (sampleRate != Math.rint(sampleRate)) {
                        throw new RuntimeException("Sample rates must be a multiple of the lowest sample rate to create a correct file!");
                    }
                    while (i < jArr.length) {
                        d3 = (double) jArr[i];
                        Double.isNaN(d3);
                        d3 *= sampleRate;
                        size = (double) j;
                        Double.isNaN(size);
                        jArr[i] = (long) ((d3 / size) + 1.0d);
                        i++;
                    }
                    return jArr;
                }
                throw new RuntimeException(str2);
            }
            for (Track track6 : syncSampleIntersectFinderImpl.movie.getTracks()) {
                if (track6.getSyncSamples() != null && track6.getSyncSamples().length > 0) {
                    sampleNumbers = sampleNumbers(track6);
                    jArr = new long[sampleNumbers.length];
                    d = (double) ((long) track.getSamples().size());
                    d2 = (double) track6.getSamples().size();
                    Double.isNaN(d);
                    Double.isNaN(d2);
                    d /= d2;
                    while (i < jArr.length) {
                        d2 = (double) (sampleNumbers[i] - 1);
                        Double.isNaN(d2);
                        jArr[i] = ((long) Math.ceil(d2 * d)) + 1;
                        i++;
                    }
                    return jArr;
                }
            }
            throw new RuntimeException(str2);
        } else if (track.getSyncSamples() == null || track.getSyncSamples().length <= 0) {
            throw new RuntimeException("Video Tracks need sync samples. Only tracks other than video may have no sync samples.");
        } else {
            List syncSamplesTimestamps = getSyncSamplesTimestamps(syncSampleIntersectFinderImpl.movie, track2);
            return getCommonIndices(track.getSyncSamples(), getTimes(track2, syncSampleIntersectFinderImpl.movie), track.getTrackMetaData().getTimescale(), (long[][]) syncSamplesTimestamps.toArray(new long[syncSamplesTimestamps.size()][]));
        }
    }

    public static List<long[]> getSyncSamplesTimestamps(Movie movie, Track track) {
        List<long[]> linkedList = new LinkedList();
        for (Track track2 : movie.getTracks()) {
            if (track2.getHandler().equals(track.getHandler())) {
                long[] syncSamples = track2.getSyncSamples();
                if (syncSamples != null && syncSamples.length > 0) {
                    linkedList.add(getTimes(track2, movie));
                }
            }
        }
        return linkedList;
    }

    public long[] getCommonIndices(long[] jArr, long[] jArr2, long j, long[]... jArr3) {
        SyncSampleIntersectFinderImpl syncSampleIntersectFinderImpl = this;
        long[] jArr4 = jArr;
        long[] jArr5 = jArr2;
        long[][] jArr6 = jArr3;
        List linkedList = new LinkedList();
        List linkedList2 = new LinkedList();
        int i = 0;
        for (int i2 = 0; i2 < jArr5.length; i2++) {
            int i3 = 1;
            for (long[] binarySearch : jArr6) {
                i3 &= Arrays.binarySearch(binarySearch, jArr5[i2]) >= 0 ? 1 : 0;
            }
            if (i3 != 0) {
                linkedList.add(Long.valueOf(jArr4[i2]));
                linkedList2.add(Long.valueOf(jArr5[i2]));
            }
        }
        double size = (double) linkedList.size();
        double length = (double) jArr4.length;
        Double.isNaN(length);
        if (size < length * 0.25d) {
            String str;
            long longValue;
            StringBuilder stringBuilder = new StringBuilder();
            String str2 = "";
            stringBuilder.append(str2);
            stringBuilder.append(String.format("%5d - Common:  [", new Object[]{Integer.valueOf(linkedList.size())}));
            String stringBuilder2 = stringBuilder.toString();
            Iterator it = linkedList.iterator();
            while (true) {
                str = "%10d,";
                if (!it.hasNext()) {
                    break;
                }
                longValue = ((Long) it.next()).longValue();
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(stringBuilder2);
                stringBuilder3.append(String.format(str, new Object[]{Long.valueOf(longValue)}));
                stringBuilder2 = stringBuilder3.toString();
            }
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(stringBuilder2);
            stringBuilder2 = "]";
            stringBuilder4.append(stringBuilder2);
            LOG.warning(stringBuilder4.toString());
            stringBuilder4 = new StringBuilder();
            stringBuilder4.append(str2);
            stringBuilder4.append(String.format("%5d - In    :  [", new Object[]{Integer.valueOf(jArr4.length)}));
            str2 = stringBuilder4.toString();
            String str3 = str2;
            for (long longValue2 : jArr4) {
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append(str3);
                stringBuilder5.append(String.format(str, new Object[]{Long.valueOf(longValue2)}));
                str3 = stringBuilder5.toString();
            }
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append(str3);
            stringBuilder6.append(stringBuilder2);
            LOG.warning(stringBuilder6.toString());
            stringBuilder2 = "There are less than 25% of common sync samples in the given track.";
            LOG.warning(stringBuilder2);
            throw new RuntimeException(stringBuilder2);
        }
        size = (double) linkedList.size();
        length = (double) jArr4.length;
        Double.isNaN(length);
        if (size < length * 0.5d) {
            LOG.fine("There are less than 50% of common sync samples in the given track. This is implausible but I'm ok to continue.");
        } else if (linkedList.size() < jArr4.length) {
            Logger logger = LOG;
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append("Common SyncSample positions vs. this tracks SyncSample positions: ");
            stringBuilder7.append(linkedList.size());
            stringBuilder7.append(" vs. ");
            stringBuilder7.append(jArr4.length);
            logger.finest(stringBuilder7.toString());
        }
        List linkedList3 = new LinkedList();
        if (syncSampleIntersectFinderImpl.minFragmentDurationSeconds > 0) {
            Iterator it2 = linkedList.iterator();
            Iterator it3 = linkedList2.iterator();
            long j2 = -1;
            long j3 = -1;
            while (it2.hasNext() && it3.hasNext()) {
                long longValue3 = ((Long) it2.next()).longValue();
                long longValue4 = ((Long) it3.next()).longValue();
                if (j3 == j2 || (longValue4 - j3) / j >= ((long) syncSampleIntersectFinderImpl.minFragmentDurationSeconds)) {
                    linkedList3.add(Long.valueOf(longValue3));
                    j3 = longValue4;
                }
                j2 = -1;
            }
        } else {
            linkedList3 = linkedList;
        }
        jArr5 = new long[linkedList3.size()];
        while (i < jArr5.length) {
            jArr5[i] = ((Long) linkedList3.get(i)).longValue();
            i++;
        }
        return jArr5;
    }

    private static long[] getTimes(Track track, Movie movie) {
        long[] syncSamples = track.getSyncSamples();
        long[] jArr = new long[syncSamples.length];
        long calculateTracktimesScalingFactor = calculateTracktimesScalingFactor(movie, track);
        int i = 0;
        long j = 0;
        int i2 = 1;
        while (true) {
            long j2 = (long) i2;
            if (j2 > syncSamples[syncSamples.length - 1]) {
                return jArr;
            }
            if (j2 == syncSamples[i]) {
                int i3 = i + 1;
                jArr[i] = j * calculateTracktimesScalingFactor;
                i = i3;
            }
            j += track.getSampleDurations()[i2 - 1];
            i2++;
        }
    }

    private static long calculateTracktimesScalingFactor(Movie movie, Track track) {
        long j = 1;
        for (Track track2 : movie.getTracks()) {
            if (track2.getHandler().equals(track.getHandler()) && track2.getTrackMetaData().getTimescale() != track.getTrackMetaData().getTimescale()) {
                j = Math.lcm(j, track2.getTrackMetaData().getTimescale());
            }
        }
        return j;
    }
}
