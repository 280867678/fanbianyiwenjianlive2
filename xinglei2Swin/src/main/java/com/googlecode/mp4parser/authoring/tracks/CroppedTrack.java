package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.CompositionTimeToSample$Entry;
import com.coremedia.iso.boxes.SampleDependencyTypeBox$Entry;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.coremedia.iso.boxes.TimeToSampleBox$Entry;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class CroppedTrack extends AbstractTrack {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private int fromSample;
    Track origTrack;
    private int toSample;

    static {
        Class cls = CroppedTrack.class;
    }

    public CroppedTrack(Track track, long j, long j2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("crop(");
        stringBuilder.append(track.getName());
        stringBuilder.append(")");
        super(stringBuilder.toString());
        this.origTrack = track;
        this.fromSample = (int) j;
        this.toSample = (int) j2;
    }

    public void close() throws IOException {
        this.origTrack.close();
    }

    public List<Sample> getSamples() {
        return this.origTrack.getSamples().subList(this.fromSample, this.toSample);
    }

    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.origTrack.getSampleDescriptionBox();
    }

    public synchronized long[] getSampleDurations() {
        Object obj;
        obj = new long[(this.toSample - this.fromSample)];
        System.arraycopy(this.origTrack.getSampleDurations(), this.fromSample, obj, 0, obj.length);
        return obj;
    }

    static List<TimeToSampleBox$Entry> getDecodingTimeEntries(List<TimeToSampleBox$Entry> list, long j, long j2) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        long j3 = 0;
        list = list.listIterator();
        List linkedList = new LinkedList();
        while (true) {
            TimeToSampleBox$Entry timeToSampleBox$Entry = (TimeToSampleBox$Entry) list.next();
            if (timeToSampleBox$Entry.getCount() + j3 > j) {
                break;
            }
            j3 += timeToSampleBox$Entry.getCount();
        }
        if (timeToSampleBox$Entry.getCount() + j3 >= j2) {
            linkedList.add(new TimeToSampleBox$Entry(j2 - j, timeToSampleBox$Entry.getDelta()));
            return linkedList;
        }
        linkedList.add(new TimeToSampleBox$Entry((timeToSampleBox$Entry.getCount() + j3) - j, timeToSampleBox$Entry.getDelta()));
        j = timeToSampleBox$Entry.getCount();
        while (true) {
            j3 += j;
            if (list.hasNext() == null) {
                break;
            }
            timeToSampleBox$Entry = (TimeToSampleBox$Entry) list.next();
            if (timeToSampleBox$Entry.getCount() + j3 >= j2) {
                break;
            }
            linkedList.add(timeToSampleBox$Entry);
            j = timeToSampleBox$Entry.getCount();
        }
        linkedList.add(new TimeToSampleBox$Entry(j2 - j3, timeToSampleBox$Entry.getDelta()));
        return linkedList;
    }

    public List<CompositionTimeToSample$Entry> getCompositionTimeEntries() {
        return getCompositionTimeEntries(this.origTrack.getCompositionTimeEntries(), (long) this.fromSample, (long) this.toSample);
    }

    static List<CompositionTimeToSample$Entry> getCompositionTimeEntries(List<CompositionTimeToSample$Entry> list, long j, long j2) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        long j3 = 0;
        list = list.listIterator();
        List arrayList = new ArrayList();
        while (true) {
            CompositionTimeToSample$Entry compositionTimeToSample$Entry = (CompositionTimeToSample$Entry) list.next();
            if (((long) compositionTimeToSample$Entry.getCount()) + j3 > j) {
                break;
            }
            j3 += (long) compositionTimeToSample$Entry.getCount();
        }
        if (((long) compositionTimeToSample$Entry.getCount()) + j3 >= j2) {
            arrayList.add(new CompositionTimeToSample$Entry((int) (j2 - j), compositionTimeToSample$Entry.getOffset()));
            return arrayList;
        }
        arrayList.add(new CompositionTimeToSample$Entry((int) ((((long) compositionTimeToSample$Entry.getCount()) + j3) - j), compositionTimeToSample$Entry.getOffset()));
        j = compositionTimeToSample$Entry.getCount();
        while (true) {
            j3 += (long) j;
            if (list.hasNext() == null) {
                break;
            }
            compositionTimeToSample$Entry = (CompositionTimeToSample$Entry) list.next();
            if (((long) compositionTimeToSample$Entry.getCount()) + j3 >= j2) {
                break;
            }
            arrayList.add(compositionTimeToSample$Entry);
            j = compositionTimeToSample$Entry.getCount();
        }
        arrayList.add(new CompositionTimeToSample$Entry((int) (j2 - j3), compositionTimeToSample$Entry.getOffset()));
        return arrayList;
    }

    public synchronized long[] getSyncSamples() {
        if (this.origTrack.getSyncSamples() == null) {
            return null;
        }
        long[] syncSamples = this.origTrack.getSyncSamples();
        int length = syncSamples.length;
        int i = 0;
        while (i < syncSamples.length && syncSamples[i] < ((long) this.fromSample)) {
            i++;
        }
        while (length > 0 && ((long) this.toSample) < syncSamples[length - 1]) {
            length--;
        }
        syncSamples = Arrays.copyOfRange(this.origTrack.getSyncSamples(), i, length);
        for (int i2 = 0; i2 < syncSamples.length; i2++) {
            syncSamples[i2] = syncSamples[i2] - ((long) this.fromSample);
        }
        return syncSamples;
    }

    public List<SampleDependencyTypeBox$Entry> getSampleDependencies() {
        return (this.origTrack.getSampleDependencies() == null || this.origTrack.getSampleDependencies().isEmpty()) ? null : this.origTrack.getSampleDependencies().subList(this.fromSample, this.toSample);
    }

    public TrackMetaData getTrackMetaData() {
        return this.origTrack.getTrackMetaData();
    }

    public String getHandler() {
        return this.origTrack.getHandler();
    }

    public SubSampleInformationBox getSubsampleInformationBox() {
        return this.origTrack.getSubsampleInformationBox();
    }
}
