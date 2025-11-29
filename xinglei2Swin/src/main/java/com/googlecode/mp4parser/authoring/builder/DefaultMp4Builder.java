package com.googlecode.mp4parser.authoring.builder;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.DataEntryUrlBox;
import com.coremedia.iso.boxes.DataInformationBox;
import com.coremedia.iso.boxes.DataReferenceBox;
import com.coremedia.iso.boxes.EditBox;
import com.coremedia.iso.boxes.EditListBox;
import com.coremedia.iso.boxes.EditListBox$Entry;
import com.coremedia.iso.boxes.FileTypeBox;
import com.coremedia.iso.boxes.HandlerBox;
import com.coremedia.iso.boxes.HintMediaHeaderBox;
import com.coremedia.iso.boxes.MediaBox;
import com.coremedia.iso.boxes.MediaHeaderBox;
import com.coremedia.iso.boxes.MediaInformationBox;
import com.coremedia.iso.boxes.MovieBox;
import com.coremedia.iso.boxes.MovieHeaderBox;
import com.coremedia.iso.boxes.NullMediaHeaderBox;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleSizeBox;
import com.coremedia.iso.boxes.SampleTableBox;
import com.coremedia.iso.boxes.SampleToChunkBox;
import com.coremedia.iso.boxes.SampleToChunkBox$Entry;
import com.coremedia.iso.boxes.SoundMediaHeaderBox;
import com.coremedia.iso.boxes.StaticChunkOffsetBox;
import com.coremedia.iso.boxes.SubtitleMediaHeaderBox;
import com.coremedia.iso.boxes.SyncSampleBox;
import com.coremedia.iso.boxes.TimeToSampleBox;
import com.coremedia.iso.boxes.TimeToSampleBox$Entry;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.TrackHeaderBox;
import com.coremedia.iso.boxes.TrackReferenceTypeBox;
import com.coremedia.iso.boxes.VideoMediaHeaderBox;
import com.coremedia.iso.boxes.mdat.MediaDataBox;
import com.coremedia.iso.boxes.sampleentry.VisualSampleEntry;
import com.google.android.exoplayer2.C;
import com.googlecode.mp4parser.BasicContainer;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.Edit;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.tracks.CencEncryptedTrack;
import com.googlecode.mp4parser.boxes.dece.SampleEncryptionBox;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleToGroupBox;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleToGroupBox$Entry;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Path;
import com.mp4parser.iso14496.part12.SampleAuxiliaryInformationOffsetsBox;
import com.mp4parser.iso14496.part12.SampleAuxiliaryInformationSizesBox;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DefaultMp4Builder implements Mp4Builder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static Logger LOG = Logger.getLogger(DefaultMp4Builder.class.getName());
    Set<StaticChunkOffsetBox> chunkOffsetBoxes = new HashSet();
    private FragmentIntersectionFinder intersectionFinder;
    Set<SampleAuxiliaryInformationOffsetsBox> sampleAuxiliaryInformationOffsetsBoxes = new HashSet();
    HashMap<Track, List<Sample>> track2Sample = new HashMap();
    HashMap<Track, long[]> track2SampleSizes = new HashMap();

    private class InterleaveChunkMdat implements Box {
        List<List<Sample>> chunkList;
        long contentSize;
        Container parent;
        List<Track> tracks;

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        public String getType() {
            return MediaDataBox.TYPE;
        }

        public void parse(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) throws IOException {
        }

        private InterleaveChunkMdat(Movie movie, Map<Track, int[]> map, long j) {
            this.chunkList = new ArrayList();
            this.contentSize = j;
            this.tracks = movie.getTracks();
            for (j = null; j < ((int[]) map.values().iterator().next()).length; j++) {
                for (Track track : this.tracks) {
                    int[] iArr = (int[]) map.get(track);
                    long j2 = 0;
                    for (int i = 0; i < j; i++) {
                        j2 += (long) iArr[i];
                    }
                    this.chunkList.add(((List) DefaultMp4Builder.this.track2Sample.get(track)).subList(CastUtils.l2i(j2), CastUtils.l2i(j2 + ((long) iArr[j]))));
                }
            }
        }

        public Container getParent() {
            return this.parent;
        }

        public void setParent(Container container) {
            this.parent = container;
        }

        public long getOffset() {
            throw new RuntimeException("Doesn't have any meaning for programmatically created boxes");
        }

        public long getDataOffset() {
            long j = 16;
            Container container = this;
            while (container instanceof Box) {
                Box box = (Box) container;
                for (Object obj : box.getParent().getBoxes()) {
                    if (container == obj) {
                        break;
                    }
                    j += obj.getSize();
                }
                container = box.getParent();
            }
            return j;
        }

        public long getSize() {
            return this.contentSize + 16;
        }

        public void getBox(WritableByteChannel writableByteChannel) throws IOException {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                IsoTypeWriter.writeUInt32(allocate, size);
            } else {
                IsoTypeWriter.writeUInt32(allocate, 1);
            }
            allocate.put(IsoFile.fourCCtoBytes(MediaDataBox.TYPE));
            if (isSmallBox(size)) {
                allocate.put(new byte[8]);
            } else {
                IsoTypeWriter.writeUInt64(allocate, size);
            }
            allocate.rewind();
            writableByteChannel.write(allocate);
            for (List<Sample> it : this.chunkList) {
                for (Sample writeTo : it) {
                    writeTo.writeTo(writableByteChannel);
                }
            }
        }
    }

    protected Box createUdta(Movie movie) {
        return null;
    }

    private static long sum(int[] iArr) {
        long j = 0;
        for (int i : iArr) {
            j += (long) i;
        }
        return j;
    }

    private static long sum(long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        return j;
    }

    public static long gcd(long j, long j2) {
        return j2 == 0 ? j : gcd(j2, j % j2);
    }

    public void setIntersectionFinder(FragmentIntersectionFinder fragmentIntersectionFinder) {
        this.intersectionFinder = fragmentIntersectionFinder;
    }

    public Container build(Movie movie) {
        if (this.intersectionFinder == null) {
            this.intersectionFinder = new TwoSecondIntersectionFinder(movie, 2);
        }
        Logger logger = LOG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Creating movie ");
        stringBuilder.append(movie);
        logger.fine(stringBuilder.toString());
        Iterator it = movie.getTracks().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Track track = (Track) it.next();
            List samples = track.getSamples();
            putSamples(track, samples);
            Object obj = new long[samples.size()];
            for (int i = 0; i < obj.length; i++) {
                obj[i] = ((Sample) samples.get(i)).getSize();
            }
            this.track2SampleSizes.put(track, obj);
        }
        Container basicContainer = new BasicContainer();
        basicContainer.addBox(createFileTypeBox(movie));
        Map hashMap = new HashMap();
        for (Track track2 : movie.getTracks()) {
            hashMap.put(track2, getChunkSizes(track2, movie));
        }
        Box createMovieBox = createMovieBox(movie, hashMap);
        basicContainer.addBox(createMovieBox);
        long j = 0;
        for (SampleSizeBox sampleSizes : Path.getPaths(createMovieBox, "trak/mdia/minf/stbl/stsz")) {
            j += sum(sampleSizes.getSampleSizes());
        }
        InterleaveChunkMdat interleaveChunkMdat = new InterleaveChunkMdat(movie, hashMap, j);
        basicContainer.addBox(interleaveChunkMdat);
        long dataOffset = interleaveChunkMdat.getDataOffset();
        for (StaticChunkOffsetBox chunkOffsets : this.chunkOffsetBoxes) {
            long[] chunkOffsets2 = chunkOffsets.getChunkOffsets();
            for (int i2 = 0; i2 < chunkOffsets2.length; i2++) {
                chunkOffsets2[i2] = chunkOffsets2[i2] + dataOffset;
            }
        }
        for (SampleAuxiliaryInformationOffsetsBox sampleAuxiliaryInformationOffsetsBox : this.sampleAuxiliaryInformationOffsetsBoxes) {
            long size = sampleAuxiliaryInformationOffsetsBox.getSize() + 44;
            Box box = sampleAuxiliaryInformationOffsetsBox;
            while (true) {
                Container parent = box.getParent();
                for (Box box2 : parent.getBoxes()) {
                    if (box2 == box) {
                        break;
                    }
                    size += box2.getSize();
                }
                if (!(parent instanceof Box)) {
                    break;
                }
                Object obj2 = parent;
            }
            long[] offsets = sampleAuxiliaryInformationOffsetsBox.getOffsets();
            for (int i3 = 0; i3 < offsets.length; i3++) {
                offsets[i3] = offsets[i3] + size;
            }
            sampleAuxiliaryInformationOffsetsBox.setOffsets(offsets);
        }
        return basicContainer;
    }

    protected List<Sample> putSamples(Track track, List<Sample> list) {
        return (List) this.track2Sample.put(track, list);
    }

    protected FileTypeBox createFileTypeBox(Movie movie) {
        movie = new LinkedList();
        String str = "isom";
        movie.add(str);
        movie.add("iso2");
        movie.add(VisualSampleEntry.TYPE3);
        return new FileTypeBox(str, 0, movie);
    }

    protected MovieBox createMovieBox(Movie movie, Map<Track, int[]> map) {
        DefaultMp4Builder defaultMp4Builder;
        Movie movie2;
        BasicContainer movieBox = new MovieBox();
        Box movieHeaderBox = new MovieHeaderBox();
        movieHeaderBox.setCreationTime(new Date());
        movieHeaderBox.setModificationTime(new Date());
        movieHeaderBox.setMatrix(movie.getMatrix());
        long timescale = getTimescale(movie);
        long j = 0;
        long j2 = 0;
        for (Track track : movie.getTracks()) {
            long j3;
            if (track.getEdits() != null) {
                if (!track.getEdits().isEmpty()) {
                    j3 = 0;
                    for (Edit segmentDuration : track.getEdits()) {
                        j3 += (long) segmentDuration.getSegmentDuration();
                    }
                    j3 *= getTimescale(movie);
                    if (j3 > j2) {
                        j2 = j3;
                    }
                }
            }
            j3 = (track.getDuration() * getTimescale(movie)) / track.getTrackMetaData().getTimescale();
            if (j3 > j2) {
                j2 = j3;
            }
        }
        movieHeaderBox.setDuration(j2);
        movieHeaderBox.setTimescale(timescale);
        for (Track track2 : movie.getTracks()) {
            if (j < track2.getTrackMetaData().getTrackId()) {
                j = track2.getTrackMetaData().getTrackId();
            }
        }
        movieHeaderBox.setNextTrackId(j + 1);
        movieBox.addBox(movieHeaderBox);
        for (Track createTrackBox : movie.getTracks()) {
            defaultMp4Builder = this;
            movie2 = movie;
            movieBox.addBox(createTrackBox(createTrackBox, movie, map));
        }
        defaultMp4Builder = this;
        movie2 = movie;
        movieHeaderBox = createUdta(movie);
        if (movieHeaderBox != null) {
            movieBox.addBox(movieHeaderBox);
        }
        return movieBox;
    }

    protected TrackBox createTrackBox(Track track, Movie movie, Map<Track, int[]> map) {
        BasicContainer mediaBox;
        Box mediaHeaderBox;
        Object handlerBox;
        Object dataInformationBox;
        Object dataReferenceBox;
        Box dataEntryUrlBox;
        BasicContainer trackBox = new TrackBox();
        Box trackHeaderBox = new TrackHeaderBox();
        trackHeaderBox.setEnabled(true);
        trackHeaderBox.setInMovie(true);
        trackHeaderBox.setInPreview(true);
        trackHeaderBox.setInPoster(true);
        trackHeaderBox.setMatrix(track.getTrackMetaData().getMatrix());
        trackHeaderBox.setAlternateGroup(track.getTrackMetaData().getGroup());
        trackHeaderBox.setCreationTime(track.getTrackMetaData().getCreationTime());
        if (track.getEdits() != null) {
            if (!track.getEdits().isEmpty()) {
                long j = 0;
                for (Edit segmentDuration : track.getEdits()) {
                    j += (long) segmentDuration.getSegmentDuration();
                }
                trackHeaderBox.setDuration(j * track.getTrackMetaData().getTimescale());
                trackHeaderBox.setHeight(track.getTrackMetaData().getHeight());
                trackHeaderBox.setWidth(track.getTrackMetaData().getWidth());
                trackHeaderBox.setLayer(track.getTrackMetaData().getLayer());
                trackHeaderBox.setModificationTime(new Date());
                trackHeaderBox.setTrackId(track.getTrackMetaData().getTrackId());
                trackHeaderBox.setVolume(track.getTrackMetaData().getVolume());
                trackBox.addBox(trackHeaderBox);
                trackBox.addBox(createEdts(track, movie));
                mediaBox = new MediaBox();
                trackBox.addBox(mediaBox);
                mediaHeaderBox = new MediaHeaderBox();
                mediaHeaderBox.setCreationTime(track.getTrackMetaData().getCreationTime());
                mediaHeaderBox.setDuration(track.getDuration());
                mediaHeaderBox.setTimescale(track.getTrackMetaData().getTimescale());
                mediaHeaderBox.setLanguage(track.getTrackMetaData().getLanguage());
                mediaBox.addBox(mediaHeaderBox);
                handlerBox = new HandlerBox();
                mediaBox.addBox(handlerBox);
                handlerBox.setHandlerType(track.getHandler());
                handlerBox = new MediaInformationBox();
                if (track.getHandler().equals("vide")) {
                    handlerBox.addBox(new VideoMediaHeaderBox());
                } else if (track.getHandler().equals("soun")) {
                    handlerBox.addBox(new SoundMediaHeaderBox());
                } else if (track.getHandler().equals("text")) {
                    handlerBox.addBox(new NullMediaHeaderBox());
                } else if (track.getHandler().equals("subt")) {
                    handlerBox.addBox(new SubtitleMediaHeaderBox());
                } else if (track.getHandler().equals(TrackReferenceTypeBox.TYPE1)) {
                    handlerBox.addBox(new HintMediaHeaderBox());
                } else if (track.getHandler().equals("sbtl")) {
                    handlerBox.addBox(new NullMediaHeaderBox());
                }
                dataInformationBox = new DataInformationBox();
                dataReferenceBox = new DataReferenceBox();
                dataInformationBox.addBox(dataReferenceBox);
                dataEntryUrlBox = new DataEntryUrlBox();
                dataEntryUrlBox.setFlags(1);
                dataReferenceBox.addBox(dataEntryUrlBox);
                handlerBox.addBox(dataInformationBox);
                handlerBox.addBox(createStbl(track, movie, map));
                mediaBox.addBox(handlerBox);
                return trackBox;
            }
        }
        trackHeaderBox.setDuration((track.getDuration() * getTimescale(movie)) / track.getTrackMetaData().getTimescale());
        trackHeaderBox.setHeight(track.getTrackMetaData().getHeight());
        trackHeaderBox.setWidth(track.getTrackMetaData().getWidth());
        trackHeaderBox.setLayer(track.getTrackMetaData().getLayer());
        trackHeaderBox.setModificationTime(new Date());
        trackHeaderBox.setTrackId(track.getTrackMetaData().getTrackId());
        trackHeaderBox.setVolume(track.getTrackMetaData().getVolume());
        trackBox.addBox(trackHeaderBox);
        trackBox.addBox(createEdts(track, movie));
        mediaBox = new MediaBox();
        trackBox.addBox(mediaBox);
        mediaHeaderBox = new MediaHeaderBox();
        mediaHeaderBox.setCreationTime(track.getTrackMetaData().getCreationTime());
        mediaHeaderBox.setDuration(track.getDuration());
        mediaHeaderBox.setTimescale(track.getTrackMetaData().getTimescale());
        mediaHeaderBox.setLanguage(track.getTrackMetaData().getLanguage());
        mediaBox.addBox(mediaHeaderBox);
        handlerBox = new HandlerBox();
        mediaBox.addBox(handlerBox);
        handlerBox.setHandlerType(track.getHandler());
        handlerBox = new MediaInformationBox();
        if (track.getHandler().equals("vide")) {
            handlerBox.addBox(new VideoMediaHeaderBox());
        } else if (track.getHandler().equals("soun")) {
            handlerBox.addBox(new SoundMediaHeaderBox());
        } else if (track.getHandler().equals("text")) {
            handlerBox.addBox(new NullMediaHeaderBox());
        } else if (track.getHandler().equals("subt")) {
            handlerBox.addBox(new SubtitleMediaHeaderBox());
        } else if (track.getHandler().equals(TrackReferenceTypeBox.TYPE1)) {
            handlerBox.addBox(new HintMediaHeaderBox());
        } else if (track.getHandler().equals("sbtl")) {
            handlerBox.addBox(new NullMediaHeaderBox());
        }
        dataInformationBox = new DataInformationBox();
        dataReferenceBox = new DataReferenceBox();
        dataInformationBox.addBox(dataReferenceBox);
        dataEntryUrlBox = new DataEntryUrlBox();
        dataEntryUrlBox.setFlags(1);
        dataReferenceBox.addBox(dataEntryUrlBox);
        handlerBox.addBox(dataInformationBox);
        handlerBox.addBox(createStbl(track, movie, map));
        mediaBox.addBox(handlerBox);
        return trackBox;
    }

    protected Box createEdts(Track track, Movie movie) {
        if (track.getEdits() == null || track.getEdits().size() <= 0) {
            return null;
        }
        Box editListBox = new EditListBox();
        editListBox.setVersion(1);
        List arrayList = new ArrayList();
        for (Edit edit : track.getEdits()) {
            double segmentDuration = edit.getSegmentDuration();
            double timescale = (double) movie.getTimescale();
            Double.isNaN(timescale);
            arrayList.add(new EditListBox$Entry(editListBox, Math.round(segmentDuration * timescale), (edit.getMediaTime() * track.getTrackMetaData().getTimescale()) / edit.getTimeScale(), edit.getMediaRate()));
        }
        editListBox.setEntries(arrayList);
        track = new EditBox();
        track.addBox(editListBox);
        return track;
    }

    protected Box createStbl(Track track, Movie movie, Map<Track, int[]> map) {
        Object sampleTableBox = new SampleTableBox();
        createStsd(track, sampleTableBox);
        createStts(track, sampleTableBox);
        createCtts(track, sampleTableBox);
        createStss(track, sampleTableBox);
        createSdtp(track, sampleTableBox);
        createStsc(track, map, sampleTableBox);
        createStsz(track, sampleTableBox);
        createStco(track, movie, map, sampleTableBox);
        movie = new HashMap();
        for (Entry entry : track.getSampleGroups().entrySet()) {
            String type = ((GroupEntry) entry.getKey()).getType();
            List list = (List) movie.get(type);
            if (list == null) {
                list = new ArrayList();
                movie.put(type, list);
            }
            list.add(entry.getKey());
        }
        for (Entry entry2 : movie.entrySet()) {
            Box sampleGroupDescriptionBox = new SampleGroupDescriptionBox();
            type = (String) entry2.getKey();
            sampleGroupDescriptionBox.setGroupEntries((List) entry2.getValue());
            Box sampleToGroupBox = new SampleToGroupBox();
            sampleToGroupBox.setGroupingType(type);
            SampleToGroupBox$Entry sampleToGroupBox$Entry = null;
            for (int i = 0; i < track.getSamples().size(); i++) {
                int i2 = 0;
                for (int i3 = 0; i3 < ((List) entry2.getValue()).size(); i3++) {
                    if (Arrays.binarySearch((long[]) track.getSampleGroups().get((GroupEntry) ((List) entry2.getValue()).get(i3)), (long) i) >= 0) {
                        i2 = i3 + 1;
                    }
                }
                if (sampleToGroupBox$Entry != null) {
                    if (sampleToGroupBox$Entry.getGroupDescriptionIndex() == i2) {
                        sampleToGroupBox$Entry.setSampleCount(sampleToGroupBox$Entry.getSampleCount() + 1);
                    }
                }
                sampleToGroupBox$Entry = new SampleToGroupBox$Entry(1, i2);
                sampleToGroupBox.getEntries().add(sampleToGroupBox$Entry);
            }
            sampleTableBox.addBox(sampleGroupDescriptionBox);
            sampleTableBox.addBox(sampleToGroupBox);
        }
        if ((track instanceof CencEncryptedTrack) != null) {
            createCencBoxes((CencEncryptedTrack) track, sampleTableBox, (int[]) map.get(track));
        }
        createSubs(track, sampleTableBox);
        return sampleTableBox;
    }

    protected void createSubs(Track track, SampleTableBox sampleTableBox) {
        if (track.getSubsampleInformationBox() != null) {
            sampleTableBox.addBox(track.getSubsampleInformationBox());
        }
    }

    protected void createCencBoxes(CencEncryptedTrack cencEncryptedTrack, SampleTableBox sampleTableBox, int[] iArr) {
        BasicContainer basicContainer = sampleTableBox;
        int[] iArr2 = iArr;
        Box sampleAuxiliaryInformationSizesBox = new SampleAuxiliaryInformationSizesBox();
        sampleAuxiliaryInformationSizesBox.setAuxInfoType(C.CENC_TYPE_cenc);
        sampleAuxiliaryInformationSizesBox.setFlags(1);
        List sampleEncryptionEntries = cencEncryptedTrack.getSampleEncryptionEntries();
        if (cencEncryptedTrack.hasSubSampleEncryption()) {
            short[] sArr = new short[sampleEncryptionEntries.size()];
            for (int i = 0; i < sArr.length; i++) {
                sArr[i] = (short) ((CencSampleAuxiliaryDataFormat) sampleEncryptionEntries.get(i)).getSize();
            }
            sampleAuxiliaryInformationSizesBox.setSampleInfoSizes(sArr);
        } else {
            sampleAuxiliaryInformationSizesBox.setDefaultSampleInfoSize(8);
            sampleAuxiliaryInformationSizesBox.setSampleCount(cencEncryptedTrack.getSamples().size());
        }
        Box sampleAuxiliaryInformationOffsetsBox = new SampleAuxiliaryInformationOffsetsBox();
        Box sampleEncryptionBox = new SampleEncryptionBox();
        sampleEncryptionBox.setSubSampleEncryption(cencEncryptedTrack.hasSubSampleEncryption());
        sampleEncryptionBox.setEntries(sampleEncryptionEntries);
        long[] jArr = new long[iArr2.length];
        long offsetToFirstIV = (long) sampleEncryptionBox.getOffsetToFirstIV();
        int i2 = 0;
        int i3 = 0;
        while (i2 < iArr2.length) {
            jArr[i2] = offsetToFirstIV;
            int i4 = i3;
            i3 = 0;
            while (i3 < iArr2[i2]) {
                offsetToFirstIV += (long) ((CencSampleAuxiliaryDataFormat) sampleEncryptionEntries.get(i4)).getSize();
                i3++;
                i4++;
            }
            i2++;
            i3 = i4;
        }
        sampleAuxiliaryInformationOffsetsBox.setOffsets(jArr);
        basicContainer.addBox(sampleAuxiliaryInformationSizesBox);
        basicContainer.addBox(sampleAuxiliaryInformationOffsetsBox);
        basicContainer.addBox(sampleEncryptionBox);
        this.sampleAuxiliaryInformationOffsetsBoxes.add(sampleAuxiliaryInformationOffsetsBox);
    }

    protected void createStsd(Track track, SampleTableBox sampleTableBox) {
        sampleTableBox.addBox(track.getSampleDescriptionBox());
    }

    protected void createStco(Track track, Movie movie, Map<Track, int[]> map, SampleTableBox sampleTableBox) {
        StaticChunkOffsetBox staticChunkOffsetBox;
        Track track2 = track;
        Map map2 = map;
        int[] iArr = (int[]) map2.get(track2);
        StaticChunkOffsetBox staticChunkOffsetBox2 = new StaticChunkOffsetBox();
        this.chunkOffsetBoxes.add(staticChunkOffsetBox2);
        long[] jArr = new long[iArr.length];
        String str = "Calculating chunk offsets for track_";
        if (LOG.isLoggable(Level.FINE)) {
            Logger logger = LOG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(track.getTrackMetaData().getTrackId());
            logger.fine(stringBuilder.toString());
        }
        int i = 0;
        long j = 0;
        while (i < iArr.length) {
            String str2;
            Map<Track, int[]> map3;
            int[] iArr2;
            long[] jArr2;
            if (LOG.isLoggable(Level.FINER)) {
                Logger logger2 = LOG;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str);
                str2 = str;
                stringBuilder2.append(track.getTrackMetaData().getTrackId());
                stringBuilder2.append(" chunk ");
                stringBuilder2.append(i);
                logger2.finer(stringBuilder2.toString());
            } else {
                str2 = str;
            }
            Iterator it = movie.getTracks().iterator();
            while (it.hasNext()) {
                Iterator it2;
                Track track3 = (Track) it.next();
                if (LOG.isLoggable(Level.FINEST)) {
                    logger2 = LOG;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Adding offsets of track_");
                    stringBuilder2.append(track3.getTrackMetaData().getTrackId());
                    logger2.finest(stringBuilder2.toString());
                }
                int[] iArr3 = (int[]) map2.get(track3);
                int i2 = 0;
                long j2 = 0;
                while (i2 < i) {
                    j2 += (long) iArr3[i2];
                    i2++;
                    map3 = map;
                    iArr = iArr;
                }
                iArr2 = iArr;
                if (track3 == track2) {
                    jArr[i] = j;
                }
                int l2i = CastUtils.l2i(j2);
                staticChunkOffsetBox = staticChunkOffsetBox2;
                while (true) {
                    jArr2 = jArr;
                    it2 = it;
                    if (((long) l2i) >= ((long) iArr3[i]) + j2) {
                        break;
                    }
                    j += ((long[]) r0.track2SampleSizes.get(track3))[l2i];
                    l2i++;
                    jArr = jArr2;
                    it = it2;
                }
                map3 = map;
                staticChunkOffsetBox2 = staticChunkOffsetBox;
                iArr = iArr2;
                jArr = jArr2;
                it = it2;
            }
            iArr2 = iArr;
            staticChunkOffsetBox = staticChunkOffsetBox2;
            jArr2 = jArr;
            i++;
            map3 = map;
            str = str2;
        }
        staticChunkOffsetBox = staticChunkOffsetBox2;
        staticChunkOffsetBox.setChunkOffsets(jArr);
        sampleTableBox.addBox(staticChunkOffsetBox);
    }

    protected void createStsz(Track track, SampleTableBox sampleTableBox) {
        Box sampleSizeBox = new SampleSizeBox();
        sampleSizeBox.setSampleSizes((long[]) this.track2SampleSizes.get(track));
        sampleTableBox.addBox(sampleSizeBox);
    }

    protected void createStsc(Track track, Map<Track, int[]> map, SampleTableBox sampleTableBox) {
        int[] iArr = (int[]) map.get(track);
        map = new SampleToChunkBox();
        map.setEntries(new LinkedList());
        long j = -2147483648L;
        for (int i = 0; i < iArr.length; i++) {
            if (j != ((long) iArr[i])) {
                map.getEntries().add(new SampleToChunkBox$Entry((long) (i + 1), (long) iArr[i], 1));
                j = (long) iArr[i];
            }
        }
        sampleTableBox.addBox(map);
    }

    protected void createSdtp(Track track, SampleTableBox sampleTableBox) {
        if (track.getSampleDependencies() != null && !track.getSampleDependencies().isEmpty()) {
            Box sampleDependencyTypeBox = new SampleDependencyTypeBox();
            sampleDependencyTypeBox.setEntries(track.getSampleDependencies());
            sampleTableBox.addBox(sampleDependencyTypeBox);
        }
    }

    protected void createStss(Track track, SampleTableBox sampleTableBox) {
        track = track.getSyncSamples();
        if (track != null && track.length > 0) {
            Box syncSampleBox = new SyncSampleBox();
            syncSampleBox.setSampleNumber(track);
            sampleTableBox.addBox(syncSampleBox);
        }
    }

    protected void createCtts(Track track, SampleTableBox sampleTableBox) {
        track = track.getCompositionTimeEntries();
        if (track != null && !track.isEmpty()) {
            Box compositionTimeToSample = new CompositionTimeToSample();
            compositionTimeToSample.setEntries(track);
            sampleTableBox.addBox(compositionTimeToSample);
        }
    }

    protected void createStts(Track track, SampleTableBox sampleTableBox) {
        List arrayList = new ArrayList();
        TimeToSampleBox$Entry timeToSampleBox$Entry = null;
        for (long j : track.getSampleDurations()) {
            if (timeToSampleBox$Entry == null || timeToSampleBox$Entry.getDelta() != j) {
                timeToSampleBox$Entry = new TimeToSampleBox$Entry(1, j);
                arrayList.add(timeToSampleBox$Entry);
            } else {
                timeToSampleBox$Entry.setCount(timeToSampleBox$Entry.getCount() + 1);
            }
        }
        track = new TimeToSampleBox();
        track.setEntries(arrayList);
        sampleTableBox.addBox(track);
    }

    int[] getChunkSizes(Track track, Movie movie) {
        movie = this.intersectionFinder.sampleNumbers(track);
        int[] iArr = new int[movie.length];
        int i = 0;
        while (i < movie.length) {
            long size;
            long j = movie[i] - 1;
            int i2 = i + 1;
            if (movie.length == i2) {
                size = (long) track.getSamples().size();
            } else {
                size = movie[i2] - 1;
            }
            iArr[i] = CastUtils.l2i(size - j);
            i = i2;
        }
        return iArr;
    }

    public long getTimescale(Movie movie) {
        long timescale = ((Track) movie.getTracks().iterator().next()).getTrackMetaData().getTimescale();
        for (Track trackMetaData : movie.getTracks()) {
            timescale = gcd(trackMetaData.getTrackMetaData().getTimescale(), timescale);
        }
        return timescale;
    }
}
