package com.googlecode.mp4parser.authoring.builder;

import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Track;
import java.util.Arrays;

public class TwoSecondIntersectionFinder implements FragmentIntersectionFinder {
    private int fragmentLength = 2;
    private Movie movie;

    public TwoSecondIntersectionFinder(Movie movie, int i) {
        this.movie = movie;
        this.fragmentLength = i;
    }

    public long[] sampleNumbers(Track track) {
        double duration;
        int length;
        int timescale;
        double d = 0.0d;
        for (Track track2 : this.movie.getTracks()) {
            duration = (double) (track2.getDuration() / track2.getTrackMetaData().getTimescale());
            if (d < duration) {
                d = duration;
            }
        }
        duration = (double) r0.fragmentLength;
        Double.isNaN(duration);
        int min = Math.min(((int) Math.ceil(d / duration)) - 1, track.getSamples().size());
        if (min < 1) {
            min = 1;
        }
        long[] jArr = new long[min];
        Arrays.fill(jArr, -1);
        jArr[0] = 1;
        long j = 0;
        int i = 0;
        for (long j2 : track.getSampleDurations()) {
            timescale = ((int) ((j / track.getTrackMetaData().getTimescale()) / ((long) r0.fragmentLength))) + 1;
            if (timescale >= jArr.length) {
                break;
            }
            i++;
            jArr[timescale] = (long) i;
            j += j2;
        }
        long j3 = (long) (i + 1);
        for (length = jArr.length - 1; length >= 0; length--) {
            if (jArr[length] == -1) {
                jArr[length] = j3;
            }
            j3 = jArr[length];
        }
        timescale = 0;
        long[] jArr2 = new long[0];
        length = jArr.length;
        while (timescale < length) {
            long j4 = jArr[timescale];
            if (jArr2.length == 0 || jArr2[jArr2.length - 1] != j4) {
                jArr2 = Arrays.copyOf(jArr2, jArr2.length + 1);
                jArr2[jArr2.length - 1] = j4;
            }
            timescale++;
        }
        return jArr2;
    }
}
