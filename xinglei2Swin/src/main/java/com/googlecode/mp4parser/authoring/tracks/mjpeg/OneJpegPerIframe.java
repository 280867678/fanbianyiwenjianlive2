package com.googlecode.mp4parser.authoring.tracks.mjpeg;

import com.coremedia.iso.Hex;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.VisualSampleEntry;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Edit;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ObjectDescriptorFactory;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import javax.imageio.ImageIO;

public class OneJpegPerIframe extends AbstractTrack {
    File[] jpegs;
    long[] sampleDurations;
    SampleDescriptionBox stsd;
    long[] syncSamples;
    TrackMetaData trackMetaData = new TrackMetaData();

    public void close() throws IOException {
    }

    public String getHandler() {
        return "vide";
    }

    public OneJpegPerIframe(String str, File[] fileArr, Track track) throws IOException {
        File[] fileArr2 = fileArr;
        super(str);
        this.jpegs = fileArr2;
        if (track.getSyncSamples().length == fileArr2.length) {
            double timescale;
            BufferedImage read = ImageIO.read(fileArr2[0]);
            r0.trackMetaData.setWidth((double) read.getWidth());
            r0.trackMetaData.setHeight((double) read.getHeight());
            r0.trackMetaData.setTimescale(track.getTrackMetaData().getTimescale());
            long[] sampleDurations = track.getSampleDurations();
            long[] syncSamples = track.getSyncSamples();
            r0.sampleDurations = new long[syncSamples.length];
            int i = 1;
            long j = 0;
            int i2 = 1;
            int i3 = 1;
            while (i2 < sampleDurations.length) {
                if (i3 < syncSamples.length && ((long) i2) == syncSamples[i3]) {
                    r0.sampleDurations[i3 - 1] = j;
                    i3++;
                    j = 0;
                }
                j += sampleDurations[i2];
                i2++;
            }
            sampleDurations = r0.sampleDurations;
            sampleDurations[sampleDurations.length - 1] = j;
            r0.stsd = new SampleDescriptionBox();
            Object visualSampleEntry = new VisualSampleEntry(VisualSampleEntry.TYPE1);
            r0.stsd.addBox(visualSampleEntry);
            Box eSDescriptorBox = new ESDescriptorBox();
            String str2 = "038080801B000100048080800D6C11000000000A1CB4000A1CB4068080800102";
            eSDescriptorBox.setData(ByteBuffer.wrap(Hex.decodeHex(str2)));
            eSDescriptorBox.setEsDescriptor((ESDescriptor) ObjectDescriptorFactory.createFrom(-1, ByteBuffer.wrap(Hex.decodeHex(str2))));
            visualSampleEntry.addBox(eSDescriptorBox);
            r0.syncSamples = new long[fileArr2.length];
            int i4 = 0;
            while (true) {
                sampleDurations = r0.syncSamples;
                if (i4 >= sampleDurations.length) {
                    break;
                }
                int i5 = i4 + 1;
                sampleDurations[i4] = (long) i5;
                i4 = i5;
            }
            double d = 0.0d;
            Object obj = 1;
            for (Edit edit : track.getEdits()) {
                if (edit.getMediaTime() == -1) {
                    if (i == 0) {
                        throw new RuntimeException("Cannot accept edit list for processing (1)");
                    }
                }
                if (edit.getMediaTime() >= 0) {
                    if (obj == null) {
                        throw new RuntimeException("Cannot accept edit list for processing (2)");
                    }
                }
                if (edit.getMediaTime() == -1) {
                    d += edit.getSegmentDuration();
                } else {
                    double mediaTime = (double) edit.getMediaTime();
                    double timeScale = (double) edit.getTimeScale();
                    Double.isNaN(mediaTime);
                    Double.isNaN(timeScale);
                    d -= mediaTime / timeScale;
                    i = 0;
                    obj = null;
                }
            }
            if (track.getCompositionTimeEntries() != null && track.getCompositionTimeEntries().size() > 0) {
                int[] copyOfRange = Arrays.copyOfRange(CompositionTimeToSample.blowupCompositionTimes(track.getCompositionTimeEntries()), 0, 50);
                long j2 = 0;
                for (int i6 = 0; i6 < copyOfRange.length; i6++) {
                    copyOfRange[i6] = (int) (((long) copyOfRange[i6]) + j2);
                    j2 += track.getSampleDurations()[i6];
                }
                Arrays.sort(copyOfRange);
                double d2 = (double) copyOfRange[0];
                timescale = (double) track.getTrackMetaData().getTimescale();
                Double.isNaN(d2);
                Double.isNaN(timescale);
                d += d2 / timescale;
            }
            List edits;
            if (d < 0.0d) {
                edits = getEdits();
                double d3 = -d;
                timescale = (double) getTrackMetaData().getTimescale();
                Double.isNaN(timescale);
                long j3 = (long) (d3 * timescale);
                long timescale2 = getTrackMetaData().getTimescale();
                d3 = (double) getDuration();
                timescale = (double) getTrackMetaData().getTimescale();
                Double.isNaN(d3);
                Double.isNaN(timescale);
                edits.add(new Edit(j3, timescale2, 1.0d, d3 / timescale));
                return;
            } else if (d > 0.0d) {
                getEdits().add(new Edit(-1, getTrackMetaData().getTimescale(), 1.0d, d));
                edits = getEdits();
                long timescale3 = getTrackMetaData().getTimescale();
                d = (double) getDuration();
                double timescale4 = (double) getTrackMetaData().getTimescale();
                Double.isNaN(d);
                Double.isNaN(timescale4);
                edits.add(new Edit(0, timescale3, 1.0d, d / timescale4));
                return;
            } else {
                return;
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Number of sync samples doesn't match the number of stills (");
        stringBuilder.append(track.getSyncSamples().length);
        stringBuilder.append(" vs. ");
        stringBuilder.append(fileArr2.length);
        stringBuilder.append(")");
        throw new RuntimeException(stringBuilder.toString());
    }

    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.stsd;
    }

    public long[] getSampleDurations() {
        return this.sampleDurations;
    }

    public TrackMetaData getTrackMetaData() {
        return this.trackMetaData;
    }

    public long[] getSyncSamples() {
        return this.syncSamples;
    }

    public List<Sample> getSamples() {
        return new OneJpegPerIframe$1(this);
    }
}
