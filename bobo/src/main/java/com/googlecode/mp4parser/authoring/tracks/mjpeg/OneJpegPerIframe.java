package com.googlecode.mp4parser.authoring.tracks.mjpeg;

import com.coremedia.iso.Hex;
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
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import javax.imageio.ImageIO;

public class OneJpegPerIframe extends AbstractTrack {
    File[] jpegs;
    long[] sampleDurations;
    SampleDescriptionBox stsd;
    long[] syncSamples;
    TrackMetaData trackMetaData = new TrackMetaData();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public String getHandler() {
        return "vide";
    }

    public OneJpegPerIframe(String str, File[] fileArr, Track track) throws IOException {
        super(str);
        this.jpegs = fileArr;
        if (track.getSyncSamples().length == fileArr.length) {
            BufferedImage read = ImageIO.read(fileArr[0]);
            this.trackMetaData.setWidth((double) read.getWidth());
            this.trackMetaData.setHeight((double) read.getHeight());
            this.trackMetaData.setTimescale(track.getTrackMetaData().getTimescale());
            long[] sampleDurations2 = track.getSampleDurations();
            long[] syncSamples2 = track.getSyncSamples();
            this.sampleDurations = new long[syncSamples2.length];
            boolean z = true;
            long j = 0;
            int i = 1;
            for (int i2 = 1; i2 < sampleDurations2.length; i2++) {
                if (i < syncSamples2.length && ((long) i2) == syncSamples2[i]) {
                    this.sampleDurations[i - 1] = j;
                    i++;
                    j = 0;
                }
                j += sampleDurations2[i2];
            }
            long[] jArr = this.sampleDurations;
            jArr[jArr.length - 1] = j;
            this.stsd = new SampleDescriptionBox();
            VisualSampleEntry visualSampleEntry = new VisualSampleEntry(VisualSampleEntry.TYPE1);
            this.stsd.addBox(visualSampleEntry);
            ESDescriptorBox eSDescriptorBox = new ESDescriptorBox();
            eSDescriptorBox.setData(ByteBuffer.wrap(Hex.decodeHex("038080801B000100048080800D6C11000000000A1CB4000A1CB4068080800102")));
            eSDescriptorBox.setEsDescriptor((ESDescriptor) ObjectDescriptorFactory.createFrom(-1, ByteBuffer.wrap(Hex.decodeHex("038080801B000100048080800D6C11000000000A1CB4000A1CB4068080800102"))));
            visualSampleEntry.addBox(eSDescriptorBox);
            this.syncSamples = new long[fileArr.length];
            int i3 = 0;
            while (true) {
                long[] jArr2 = this.syncSamples;
                if (i3 >= jArr2.length) {
                    break;
                }
                int i4 = i3 + 1;
                jArr2[i3] = (long) i4;
                i3 = i4;
            }
            double d = 0.0d;
            boolean z2 = true;
            for (Edit edit : track.getEdits()) {
                if (edit.getMediaTime() == -1 && !z) {
                    throw new RuntimeException("Cannot accept edit list for processing (1)");
                } else if (edit.getMediaTime() >= 0 && !z2) {
                    throw new RuntimeException("Cannot accept edit list for processing (2)");
                } else if (edit.getMediaTime() == -1) {
                    d += edit.getSegmentDuration();
                } else {
                    double mediaTime = (double) edit.getMediaTime();
                    double timeScale = (double) edit.getTimeScale();
                    Double.isNaN(mediaTime);
                    Double.isNaN(timeScale);
                    d -= mediaTime / timeScale;
                    z = false;
                    z2 = false;
                }
            }
            if (track.getCompositionTimeEntries() != null && track.getCompositionTimeEntries().size() > 0) {
                int[] copyOfRange = Arrays.copyOfRange(CompositionTimeToSample.blowupCompositionTimes(track.getCompositionTimeEntries()), 0, 50);
                long j2 = 0;
                for (int i5 = 0; i5 < copyOfRange.length; i5++) {
                    copyOfRange[i5] = (int) (((long) copyOfRange[i5]) + j2);
                    j2 += track.getSampleDurations()[i5];
                }
                Arrays.sort(copyOfRange);
                double d2 = (double) copyOfRange[0];
                double timescale = (double) track.getTrackMetaData().getTimescale();
                Double.isNaN(d2);
                Double.isNaN(timescale);
                d += d2 / timescale;
            }
            if (d < 0.0d) {
                List<Edit> edits = getEdits();
                double timescale2 = (double) getTrackMetaData().getTimescale();
                Double.isNaN(timescale2);
                long j3 = (long) ((-d) * timescale2);
                long timescale3 = getTrackMetaData().getTimescale();
                double duration = (double) getDuration();
                double timescale4 = (double) getTrackMetaData().getTimescale();
                Double.isNaN(duration);
                Double.isNaN(timescale4);
                edits.add(new Edit(j3, timescale3, 1.0d, duration / timescale4));
            } else if (d > 0.0d) {
                getEdits().add(new Edit(-1, getTrackMetaData().getTimescale(), 1.0d, d));
                List<Edit> edits2 = getEdits();
                long timescale5 = getTrackMetaData().getTimescale();
                double duration2 = (double) getDuration();
                double timescale6 = (double) getTrackMetaData().getTimescale();
                Double.isNaN(duration2);
                Double.isNaN(timescale6);
                edits2.add(new Edit(0, timescale5, 1.0d, duration2 / timescale6));
            }
        } else {
            throw new RuntimeException("Number of sync samples doesn't match the number of stills (" + track.getSyncSamples().length + " vs. " + fileArr.length + ")");
        }
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.stsd;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public long[] getSampleDurations() {
        return this.sampleDurations;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public TrackMetaData getTrackMetaData() {
        return this.trackMetaData;
    }

    @Override // com.googlecode.mp4parser.authoring.Track, com.googlecode.mp4parser.authoring.AbstractTrack
    public long[] getSyncSamples() {
        return this.syncSamples;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<Sample> getSamples() {
        return new AbstractList<Sample>() {
            /* class com.googlecode.mp4parser.authoring.tracks.mjpeg.OneJpegPerIframe.AnonymousClass1 */

            public int size() {
                return OneJpegPerIframe.this.jpegs.length;
            }

            @Override // java.util.List, java.util.AbstractList
            public Sample get(final int i) {
                return new Sample() {
                    /* class com.googlecode.mp4parser.authoring.tracks.mjpeg.OneJpegPerIframe.AnonymousClass1.AnonymousClass1 */
                    ByteBuffer sample = null;

                    @Override // com.googlecode.mp4parser.authoring.Sample
                    public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
                        RandomAccessFile randomAccessFile = new RandomAccessFile(OneJpegPerIframe.this.jpegs[i], "r");
                        randomAccessFile.getChannel().transferTo(0, randomAccessFile.length(), writableByteChannel);
                        randomAccessFile.close();
                    }

                    @Override // com.googlecode.mp4parser.authoring.Sample
                    public long getSize() {
                        return OneJpegPerIframe.this.jpegs[i].length();
                    }

                    @Override // com.googlecode.mp4parser.authoring.Sample
                    public ByteBuffer asByteBuffer() {
                        if (this.sample == null) {
                            try {
                                RandomAccessFile randomAccessFile = new RandomAccessFile(OneJpegPerIframe.this.jpegs[i], "r");
                                this.sample = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0, randomAccessFile.length());
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                        return this.sample;
                    }
                };
            }
        };
    }
}
