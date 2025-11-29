package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.CompositionTimeToSample$Entry;
import com.coremedia.iso.boxes.SampleDependencyTypeBox$Entry;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.facebook.stetho.dumpapp.Framer;
import com.googlecode.mp4parser.authoring.Edit;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.bouncycastle.math.ec.Tnaf;

public class SilenceTrackImpl implements Track {
    long[] decodingTimes;
    String name;
    List<Sample> samples = new LinkedList();
    Track source;

    public void close() throws IOException {
    }

    public List<CompositionTimeToSample$Entry> getCompositionTimeEntries() {
        return null;
    }

    public List<Edit> getEdits() {
        return null;
    }

    public List<SampleDependencyTypeBox$Entry> getSampleDependencies() {
        return null;
    }

    public SubSampleInformationBox getSubsampleInformationBox() {
        return null;
    }

    public long[] getSyncSamples() {
        return null;
    }

    public SilenceTrackImpl(Track track, long j) {
        this.source = track;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append(j);
        stringBuilder.append("ms silence");
        this.name = stringBuilder.toString();
        if (AudioSampleEntry.TYPE3.equals(track.getSampleDescriptionBox().getSampleEntry().getType())) {
            track = CastUtils.l2i(((getTrackMetaData().getTimescale() * j) / 1000) / 1024);
            this.decodingTimes = new long[track];
            Arrays.fill(this.decodingTimes, ((getTrackMetaData().getTimescale() * j) / ((long) track)) / 1000);
            while (true) {
                j = track - 1;
                if (track > null) {
                    this.samples.add(new SampleImpl((ByteBuffer) ByteBuffer.wrap(new byte[]{Framer.ENTER_FRAME_PREFIX, Tnaf.POW_2_WIDTH, (byte) 4, (byte) 96, (byte) -116, (byte) 28}).rewind()));
                    track = j;
                } else {
                    return;
                }
            }
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Tracks of type ");
        stringBuilder2.append(track.getClass().getSimpleName());
        stringBuilder2.append(" are not supported");
        throw new RuntimeException(stringBuilder2.toString());
    }

    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.source.getSampleDescriptionBox();
    }

    public long[] getSampleDurations() {
        return this.decodingTimes;
    }

    public long getDuration() {
        long j = 0;
        for (long j2 : this.decodingTimes) {
            j += j2;
        }
        return j;
    }

    public TrackMetaData getTrackMetaData() {
        return this.source.getTrackMetaData();
    }

    public String getHandler() {
        return this.source.getHandler();
    }

    public List<Sample> getSamples() {
        return this.samples;
    }

    public String getName() {
        return this.name;
    }

    public Map<GroupEntry, long[]> getSampleGroups() {
        return this.source.getSampleGroups();
    }
}
