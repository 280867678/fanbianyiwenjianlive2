package com.googlecode.mp4parser.authoring.builder;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.OriginalFormatBox;
import com.coremedia.iso.boxes.sampleentry.AbstractSampleEntry;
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

    public SyncSampleIntersectFinderImpl(Movie movie2, Track track, int i) {
        this.movie = movie2;
        this.referenceTrack = track;
        this.minFragmentDurationSeconds = i;
    }

    static String getFormat(Track track) {
        AbstractSampleEntry sampleEntry = track.getSampleDescriptionBox().getSampleEntry();
        String type = sampleEntry.getType();
        return (type.equals(VisualSampleEntry.TYPE_ENCRYPTED) || type.equals(AudioSampleEntry.TYPE_ENCRYPTED) || type.equals(VisualSampleEntry.TYPE_ENCRYPTED)) ? ((OriginalFormatBox) Path.getPath((Box) sampleEntry, "sinf/frma")).getDataFormat() : type;
    }

    @Override // com.googlecode.mp4parser.authoring.builder.FragmentIntersectionFinder
    public long[] sampleNumbers(Track track) {
        if (!"vide".equals(track.getHandler())) {
            long j = 1;
            int i = 0;
            if ("soun".equals(track.getHandler())) {
                if (this.referenceTrack == null) {
                    for (Track track2 : this.movie.getTracks()) {
                        if (track2.getSyncSamples() != null && "vide".equals(track2.getHandler()) && track2.getSyncSamples().length > 0) {
                            this.referenceTrack = track2;
                        }
                    }
                }
                Track track3 = this.referenceTrack;
                if (track3 != null) {
                    long[] sampleNumbers = sampleNumbers(track3);
                    int size = this.referenceTrack.getSamples().size();
                    long[] jArr = new long[sampleNumbers.length];
                    long j2 = 192000;
                    Iterator<Track> it2 = this.movie.getTracks().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Track next = it2.next();
                        if (getFormat(track).equals(getFormat(next))) {
                            AudioSampleEntry audioSampleEntry = (AudioSampleEntry) next.getSampleDescriptionBox().getSampleEntry();
                            if (audioSampleEntry.getSampleRate() < 192000) {
                                j2 = audioSampleEntry.getSampleRate();
                                double size2 = (double) ((long) next.getSamples().size());
                                double d = (double) size;
                                Double.isNaN(size2);
                                Double.isNaN(d);
                                double d2 = size2 / d;
                                long j3 = next.getSampleDurations()[0];
                                int i2 = 0;
                                while (i2 < jArr.length) {
                                    double d3 = (double) (sampleNumbers[i2] - j);
                                    Double.isNaN(d3);
                                    double d4 = (double) j3;
                                    Double.isNaN(d4);
                                    jArr[i2] = (long) Math.ceil(d3 * d2 * d4);
                                    i2++;
                                    j = 1;
                                }
                            }
                        }
                        j = 1;
                    }
                    long j4 = track.getSampleDurations()[0];
                    double sampleRate = (double) ((AudioSampleEntry) track.getSampleDescriptionBox().getSampleEntry()).getSampleRate();
                    double d5 = (double) j2;
                    Double.isNaN(sampleRate);
                    Double.isNaN(d5);
                    double d6 = sampleRate / d5;
                    if (d6 == Math.rint(d6)) {
                        while (i < jArr.length) {
                            double d7 = (double) jArr[i];
                            Double.isNaN(d7);
                            double d8 = (double) j4;
                            Double.isNaN(d8);
                            jArr[i] = (long) (((d7 * d6) / d8) + 1.0d);
                            i++;
                        }
                        return jArr;
                    }
                    throw new RuntimeException("Sample rates must be a multiple of the lowest sample rate to create a correct file!");
                }
                throw new RuntimeException("There was absolutely no Track with sync samples. I can't work with that!");
            }
            for (Track track4 : this.movie.getTracks()) {
                if (track4.getSyncSamples() != null && track4.getSyncSamples().length > 0) {
                    long[] sampleNumbers2 = sampleNumbers(track4);
                    int size3 = track4.getSamples().size();
                    long[] jArr2 = new long[sampleNumbers2.length];
                    double size4 = (double) ((long) track.getSamples().size());
                    double d9 = (double) size3;
                    Double.isNaN(size4);
                    Double.isNaN(d9);
                    double d10 = size4 / d9;
                    while (i < jArr2.length) {
                        double d11 = (double) (sampleNumbers2[i] - 1);
                        Double.isNaN(d11);
                        jArr2[i] = ((long) Math.ceil(d11 * d10)) + 1;
                        i++;
                    }
                    return jArr2;
                }
            }
            throw new RuntimeException("There was absolutely no Track with sync samples. I can't work with that!");
        } else if (track.getSyncSamples() == null || track.getSyncSamples().length <= 0) {
            throw new RuntimeException("Video Tracks need sync samples. Only tracks other than video may have no sync samples.");
        } else {
            List<long[]> syncSamplesTimestamps = getSyncSamplesTimestamps(this.movie, track);
            return getCommonIndices(track.getSyncSamples(), getTimes(track, this.movie), track.getTrackMetaData().getTimescale(), (long[][]) syncSamplesTimestamps.toArray(new long[syncSamplesTimestamps.size()][]));
        }
    }

    public static List<long[]> getSyncSamplesTimestamps(Movie movie2, Track track) {
        long[] syncSamples;
        LinkedList linkedList = new LinkedList();
        for (Track track2 : movie2.getTracks()) {
            if (track2.getHandler().equals(track.getHandler()) && (syncSamples = track2.getSyncSamples()) != null && syncSamples.length > 0) {
                linkedList.add(getTimes(track2, movie2));
            }
        }
        return linkedList;
    }

    public long[] getCommonIndices(long[] jArr, long[] jArr2, long j, long[]... jArr3) {
        LinkedList<Long> linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        for (int i = 0; i < jArr2.length; i++) {
            int length = jArr3.length;
            boolean z = true;
            for (int i2 = 0; i2 < length; i2++) {
                z &= Arrays.binarySearch(jArr3[i2], jArr2[i]) >= 0;
            }
            if (z) {
                linkedList.add(Long.valueOf(jArr[i]));
                linkedList2.add(Long.valueOf(jArr2[i]));
            }
        }
        double length2 = (double) jArr.length;
        Double.isNaN(length2);
        if (((double) linkedList.size()) < length2 * 0.25d) {
            String str = "" + String.format("%5d - Common:  [", Integer.valueOf(linkedList.size()));
            for (Long l : linkedList) {
                long longValue = l.longValue();
                str = str + String.format("%10d,", Long.valueOf(longValue));
            }
            LOG.warning(str + "]");
            String str2 = "" + String.format("%5d - In    :  [", Integer.valueOf(jArr.length));
            for (long j2 : jArr) {
                str2 = str2 + String.format("%10d,", Long.valueOf(j2));
            }
            LOG.warning(str2 + "]");
            LOG.warning("There are less than 25% of common sync samples in the given track.");
            throw new RuntimeException("There are less than 25% of common sync samples in the given track.");
        }
        double length3 = (double) jArr.length;
        Double.isNaN(length3);
        if (((double) linkedList.size()) < length3 * 0.5d) {
            LOG.fine("There are less than 50% of common sync samples in the given track. This is implausible but I'm ok to continue.");
        } else if (linkedList.size() < jArr.length) {
            LOG.finest("Common SyncSample positions vs. this tracks SyncSample positions: " + linkedList.size() + " vs. " + jArr.length);
        }
        LinkedList linkedList3 = new LinkedList();
        if (this.minFragmentDurationSeconds > 0) {
            Iterator it2 = linkedList.iterator();
            Iterator it3 = linkedList2.iterator();
            long j3 = -1;
            long j4 = -1;
            while (it2.hasNext() && it3.hasNext()) {
                long longValue2 = ((Long) it2.next()).longValue();
                long longValue3 = ((Long) it3.next()).longValue();
                if (j4 == j3 || (longValue3 - j4) / j >= ((long) this.minFragmentDurationSeconds)) {
                    linkedList3.add(Long.valueOf(longValue2));
                    j4 = longValue3;
                }
                j3 = -1;
            }
        } else {
            linkedList3 = linkedList;
        }
        long[] jArr4 = new long[linkedList3.size()];
        for (int i3 = 0; i3 < jArr4.length; i3++) {
            jArr4[i3] = ((Long) linkedList3.get(i3)).longValue();
        }
        return jArr4;
    }

    private static long[] getTimes(Track track, Movie movie2) {
        long[] syncSamples = track.getSyncSamples();
        long[] jArr = new long[syncSamples.length];
        long calculateTracktimesScalingFactor = calculateTracktimesScalingFactor(movie2, track);
        int i = 0;
        long j = 0;
        int i2 = 1;
        while (true) {
            long j2 = (long) i2;
            if (j2 > syncSamples[syncSamples.length - 1]) {
                return jArr;
            }
            if (j2 == syncSamples[i]) {
                jArr[i] = j * calculateTracktimesScalingFactor;
                i++;
            }
            j += track.getSampleDurations()[i2 - 1];
            i2++;
        }
    }

    private static long calculateTracktimesScalingFactor(Movie movie2, Track track) {
        long j = 1;
        for (Track track2 : movie2.getTracks()) {
            if (track2.getHandler().equals(track.getHandler()) && track2.getTrackMetaData().getTimescale() != track.getTrackMetaData().getTimescale()) {
                j = Math.lcm(j, track2.getTrackMetaData().getTimescale());
            }
        }
        return j;
    }
}
