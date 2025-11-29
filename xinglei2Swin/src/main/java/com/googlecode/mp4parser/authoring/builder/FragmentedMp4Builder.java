package com.googlecode.mp4parser.authoring.builder;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample$Entry;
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
import com.coremedia.iso.boxes.SampleDependencyTypeBox$Entry;
import com.coremedia.iso.boxes.SampleSizeBox;
import com.coremedia.iso.boxes.SampleTableBox;
import com.coremedia.iso.boxes.SampleToChunkBox;
import com.coremedia.iso.boxes.SchemeTypeBox;
import com.coremedia.iso.boxes.SoundMediaHeaderBox;
import com.coremedia.iso.boxes.StaticChunkOffsetBox;
import com.coremedia.iso.boxes.SubtitleMediaHeaderBox;
import com.coremedia.iso.boxes.TimeToSampleBox;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.TrackHeaderBox;
import com.coremedia.iso.boxes.TrackReferenceTypeBox;
import com.coremedia.iso.boxes.VideoMediaHeaderBox;
import com.coremedia.iso.boxes.fragment.MovieExtendsBox;
import com.coremedia.iso.boxes.fragment.MovieExtendsHeaderBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentHeaderBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentRandomAccessBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentRandomAccessOffsetBox;
import com.coremedia.iso.boxes.fragment.SampleFlags;
import com.coremedia.iso.boxes.fragment.TrackExtendsBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBaseMediaDecodeTimeBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox$Entry;
import com.coremedia.iso.boxes.fragment.TrackRunBox;
import com.coremedia.iso.boxes.fragment.TrackRunBox$Entry;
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
import com.mp4parser.iso23001.part7.TrackEncryptionBox;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.logging.Logger;

public class FragmentedMp4Builder implements Mp4Builder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Logger LOG = Logger.getLogger(FragmentedMp4Builder.class.getName());
    protected FragmentIntersectionFinder intersectionFinder;

    public Date getDate() {
        return new Date();
    }

    public Box createFtyp(Movie movie) {
        movie = new LinkedList();
        String str = "isom";
        movie.add(str);
        movie.add("iso2");
        movie.add(VisualSampleEntry.TYPE3);
        return new FileTypeBox(str, 0, movie);
    }

    protected List<Track> sortTracksInSequence(List<Track> list, int i, Map<Track, long[]> map) {
        List<Track> linkedList = new LinkedList(list);
        Collections.sort(linkedList, new FragmentedMp4Builder$1(this, map, i));
        return linkedList;
    }

    protected List<Box> createMoofMdat(Movie movie) {
        List linkedList = new LinkedList();
        Object hashMap = new HashMap();
        int i = 0;
        for (Track track : movie.getTracks()) {
            Object sampleNumbers = this.intersectionFinder.sampleNumbers(track);
            hashMap.put(track, sampleNumbers);
            i = Math.max(i, sampleNumbers.length);
        }
        int i2 = 1;
        int i3 = 0;
        while (i3 < i) {
            int i4 = i2;
            for (Track track2 : sortTracksInSequence(movie.getTracks(), i3, hashMap)) {
                i4 = createFragment(linkedList, track2, (long[]) hashMap.get(track2), i3, i4);
            }
            i3++;
            i2 = i4;
        }
        return linkedList;
    }

    protected int createFragment(List<Box> list, Track track, long[] jArr, int i, int i2) {
        if (i >= jArr.length) {
            return i2;
        }
        long j = jArr[i];
        i++;
        jArr = i < jArr.length ? jArr[i] : (long) (track.getSamples().size() + 1);
        if (j == jArr) {
            return i2;
        }
        long j2 = j;
        long j3 = jArr;
        Track track2 = track;
        int i3 = i2;
        list.add(createMoof(j2, j3, track2, i3));
        int i4 = i2 + 1;
        list.add(createMdat(j2, j3, track2, i3));
        return i4;
    }

    public Container build(Movie movie) {
        Logger logger = LOG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Creating movie ");
        stringBuilder.append(movie);
        logger.fine(stringBuilder.toString());
        if (this.intersectionFinder == null) {
            Track track = null;
            for (Track track2 : movie.getTracks()) {
                if (track2.getHandler().equals("vide")) {
                    track = track2;
                    break;
                }
            }
            this.intersectionFinder = new SyncSampleIntersectFinderImpl(movie, track, -1);
        }
        Container basicContainer = new BasicContainer();
        basicContainer.addBox(createFtyp(movie));
        basicContainer.addBox(createMoov(movie));
        for (Box addBox : createMoofMdat(movie)) {
            basicContainer.addBox(addBox);
        }
        basicContainer.addBox(createMfra(movie, basicContainer));
        return basicContainer;
    }

    protected Box createMdat(long j, long j2, Track track, int i) {
        final long j3 = j;
        final long j4 = j2;
        final Track track2 = track;
        final int i2 = i;
        return new Box() {
            Container parent;
            long size_ = -1;

            public String getType() {
                return MediaDataBox.TYPE;
            }

            public void parse(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) throws IOException {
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

            public long getSize() {
                long j = this.size_;
                if (j != -1) {
                    return j;
                }
                j = 8;
                for (Sample size : FragmentedMp4Builder.this.getSamples(j3, j4, track2, i2)) {
                    j += size.getSize();
                }
                this.size_ = j;
                return j;
            }

            public void getBox(WritableByteChannel writableByteChannel) throws IOException {
                ByteBuffer allocate = ByteBuffer.allocate(8);
                IsoTypeWriter.writeUInt32(allocate, (long) CastUtils.l2i(getSize()));
                allocate.put(IsoFile.fourCCtoBytes(getType()));
                allocate.rewind();
                writableByteChannel.write(allocate);
                for (Sample writeTo : FragmentedMp4Builder.this.getSamples(j3, j4, track2, i2)) {
                    writeTo.writeTo(writableByteChannel);
                }
            }
        };
    }

    protected void createTfhd(long j, long j2, Track track, int i, TrackFragmentBox trackFragmentBox) {
        j = new TrackFragmentHeaderBox();
        j.setDefaultSampleFlags(new SampleFlags());
        j.setBaseDataOffset(-1);
        j.setTrackId(track.getTrackMetaData().getTrackId());
        j.setDefaultBaseIsMoof(true);
        trackFragmentBox.addBox(j);
    }

    protected void createMfhd(long j, long j2, Track track, int i, MovieFragmentBox movieFragmentBox) {
        j = new MovieFragmentHeaderBox();
        j.setSequenceNumber((long) i);
        movieFragmentBox.addBox(j);
    }

    protected void createTraf(long j, long j2, Track track, int i, MovieFragmentBox movieFragmentBox) {
        long j3 = j;
        Track track2 = track;
        BasicContainer trackFragmentBox = new TrackFragmentBox();
        movieFragmentBox.addBox(trackFragmentBox);
        long j4 = j;
        long j5 = j2;
        Track track3 = track;
        int i2 = i;
        BasicContainer basicContainer = trackFragmentBox;
        createTfhd(j4, j5, track3, i2, basicContainer);
        createTfdt(j3, track2, trackFragmentBox);
        createTrun(j4, j5, track3, i2, basicContainer);
        if (track2 instanceof CencEncryptedTrack) {
            j4 = j;
            j5 = j2;
            CencEncryptedTrack cencEncryptedTrack = (CencEncryptedTrack) track2;
            i2 = i;
            basicContainer = trackFragmentBox;
            createSaiz(j4, j5, cencEncryptedTrack, i2, basicContainer);
            createSenc(j4, j5, cencEncryptedTrack, i2, basicContainer);
            createSaio(j4, j5, cencEncryptedTrack, i2, basicContainer);
        }
        Map hashMap = new HashMap();
        for (Entry entry : track.getSampleGroups().entrySet()) {
            String type = ((GroupEntry) entry.getKey()).getType();
            List list = (List) hashMap.get(type);
            if (list == null) {
                list = new ArrayList();
                hashMap.put(type, list);
            }
            list.add(entry.getKey());
        }
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            Iterator it2;
            Entry entry2 = (Entry) it.next();
            Box sampleGroupDescriptionBox = new SampleGroupDescriptionBox();
            type = (String) entry2.getKey();
            sampleGroupDescriptionBox.setGroupEntries((List) entry2.getValue());
            Box sampleToGroupBox = new SampleToGroupBox();
            sampleToGroupBox.setGroupingType(type);
            SampleToGroupBox$Entry sampleToGroupBox$Entry = null;
            long j6 = 1;
            int l2i = CastUtils.l2i(j3 - 1);
            while (l2i < CastUtils.l2i(j2 - j6)) {
                Entry entry3;
                long j7;
                long j8;
                int i3 = 0;
                int i4 = 0;
                while (i3 < ((List) entry2.getValue()).size()) {
                    it2 = it;
                    entry3 = entry2;
                    if (Arrays.binarySearch((long[]) track.getSampleGroups().get((GroupEntry) ((List) entry2.getValue()).get(i3)), (long) l2i) >= 0) {
                        i4 = i3 + 1;
                    }
                    i3++;
                    it = it2;
                    entry2 = entry3;
                }
                it2 = it;
                entry3 = entry2;
                if (sampleToGroupBox$Entry != null) {
                    if (sampleToGroupBox$Entry.getGroupDescriptionIndex() == i4) {
                        sampleToGroupBox$Entry.setSampleCount(sampleToGroupBox$Entry.getSampleCount() + 1);
                        j7 = 1;
                        l2i++;
                        j8 = j7;
                        it = it2;
                        j6 = j8;
                        entry2 = entry3;
                    }
                }
                j7 = 1;
                sampleToGroupBox$Entry = new SampleToGroupBox$Entry(1, i4);
                sampleToGroupBox.getEntries().add(sampleToGroupBox$Entry);
                l2i++;
                j8 = j7;
                it = it2;
                j6 = j8;
                entry2 = entry3;
            }
            it2 = it;
            trackFragmentBox.addBox(sampleGroupDescriptionBox);
            trackFragmentBox.addBox(sampleToGroupBox);
        }
    }

    protected void createSenc(long j, long j2, CencEncryptedTrack cencEncryptedTrack, int i, TrackFragmentBox trackFragmentBox) {
        i = new SampleEncryptionBox();
        i.setSubSampleEncryption(cencEncryptedTrack.hasSubSampleEncryption());
        i.setEntries(cencEncryptedTrack.getSampleEncryptionEntries().subList(CastUtils.l2i(j - 1), CastUtils.l2i(j2 - 1)));
        trackFragmentBox.addBox(i);
    }

    protected void createSaio(long j, long j2, CencEncryptedTrack cencEncryptedTrack, int i, TrackFragmentBox trackFragmentBox) {
        SchemeTypeBox schemeTypeBox = (SchemeTypeBox) Path.getPath(cencEncryptedTrack.getSampleDescriptionBox(), "enc.[0]/sinf[0]/schm[0]");
        j = new SampleAuxiliaryInformationOffsetsBox();
        trackFragmentBox.addBox(j);
        j.setAuxInfoType(C.CENC_TYPE_cenc);
        j.setFlags(1);
        j2 = 8;
        for (Box box : trackFragmentBox.getBoxes()) {
            if (box instanceof SampleEncryptionBox) {
                j2 += (long) ((SampleEncryptionBox) box).getOffsetToFirstIV();
                break;
            }
            j2 += box.getSize();
        }
        j2 += 16;
        for (Object obj : ((MovieFragmentBox) trackFragmentBox.getParent()).getBoxes()) {
            if (obj == trackFragmentBox) {
                break;
            }
            j2 += obj.getSize();
        }
        j.setOffsets(new long[]{j2});
    }

    protected void createSaiz(long j, long j2, CencEncryptedTrack cencEncryptedTrack, int i, TrackFragmentBox trackFragmentBox) {
        i = cencEncryptedTrack.getSampleDescriptionBox();
        SchemeTypeBox schemeTypeBox = (SchemeTypeBox) Path.getPath(i, "enc.[0]/sinf[0]/schm[0]");
        TrackEncryptionBox trackEncryptionBox = (TrackEncryptionBox) Path.getPath(i, "enc.[0]/sinf[0]/schi[0]/tenc[0]");
        Box sampleAuxiliaryInformationSizesBox = new SampleAuxiliaryInformationSizesBox();
        sampleAuxiliaryInformationSizesBox.setAuxInfoType(C.CENC_TYPE_cenc);
        sampleAuxiliaryInformationSizesBox.setFlags(1);
        if (cencEncryptedTrack.hasSubSampleEncryption()) {
            i = new short[CastUtils.l2i(j2 - j)];
            j = cencEncryptedTrack.getSampleEncryptionEntries().subList(CastUtils.l2i(j - 1), CastUtils.l2i(j2 - 1));
            for (int i2 = 0; i2 < i.length; i2++) {
                i[i2] = (short) ((CencSampleAuxiliaryDataFormat) j.get(i2)).getSize();
            }
            sampleAuxiliaryInformationSizesBox.setSampleInfoSizes(i);
        } else {
            sampleAuxiliaryInformationSizesBox.setDefaultSampleInfoSize(trackEncryptionBox.getDefaultIvSize());
            sampleAuxiliaryInformationSizesBox.setSampleCount(CastUtils.l2i(j2 - j));
        }
        trackFragmentBox.addBox(sampleAuxiliaryInformationSizesBox);
    }

    protected List<Sample> getSamples(long j, long j2, Track track, int i) {
        return track.getSamples().subList(CastUtils.l2i(j) - 1, CastUtils.l2i(j2) - 1);
    }

    protected long[] getSampleSizes(long j, long j2, Track track, int i) {
        j = getSamples(j, j2, track, i);
        long[] jArr = new long[j.size()];
        for (j2 = null; j2 < jArr.length; j2++) {
            jArr[j2] = ((Sample) j.get(j2)).getSize();
        }
        return jArr;
    }

    protected void createTfdt(long j, Track track, TrackFragmentBox trackFragmentBox) {
        Box trackFragmentBaseMediaDecodeTimeBox = new TrackFragmentBaseMediaDecodeTimeBox();
        int i = 1;
        trackFragmentBaseMediaDecodeTimeBox.setVersion(1);
        track = track.getSampleDurations();
        long j2 = 0;
        while (((long) i) < j) {
            j2 += track[i - 1];
            i++;
        }
        trackFragmentBaseMediaDecodeTimeBox.setBaseMediaDecodeTime(j2);
        trackFragmentBox.addBox(trackFragmentBaseMediaDecodeTimeBox);
    }

    protected void createTrun(long j, long j2, Track track, int i, TrackFragmentBox trackFragmentBox) {
        Box trackRunBox = new TrackRunBox();
        trackRunBox.setVersion(1);
        long[] sampleSizes = getSampleSizes(j, j2, track, i);
        trackRunBox.setSampleDurationPresent(true);
        trackRunBox.setSampleSizePresent(true);
        List arrayList = new ArrayList(CastUtils.l2i(j2 - j));
        List compositionTimeEntries = track.getCompositionTimeEntries();
        CompositionTimeToSample$Entry[] compositionTimeToSample$EntryArr = (compositionTimeEntries == null || compositionTimeEntries.size() <= 0) ? null : (CompositionTimeToSample$Entry[]) compositionTimeEntries.toArray(new CompositionTimeToSample$Entry[compositionTimeEntries.size()]);
        long count = compositionTimeToSample$EntryArr != null ? (long) compositionTimeToSample$EntryArr[0].getCount() : -1;
        trackRunBox.setSampleCompositionTimeOffsetPresent(count > 0);
        long j3 = count;
        int i2 = 0;
        for (count = 1; count < j; count++) {
            if (compositionTimeToSample$EntryArr != null) {
                j3--;
                if (j3 == 0 && compositionTimeToSample$EntryArr.length - i2 > 1) {
                    i2++;
                    j3 = (long) compositionTimeToSample$EntryArr[i2].getCount();
                }
            }
        }
        boolean z = ((track.getSampleDependencies() == null || track.getSampleDependencies().isEmpty()) && (track.getSyncSamples() == null || track.getSyncSamples().length == 0)) ? false : true;
        trackRunBox.setSampleFlagsPresent(z);
        int i3 = 0;
        while (i3 < sampleSizes.length) {
            TrackRunBox$Entry trackRunBox$Entry = new TrackRunBox$Entry();
            trackRunBox$Entry.setSampleSize(sampleSizes[i3]);
            if (z) {
                SampleFlags sampleFlags = new SampleFlags();
                if (!(track.getSampleDependencies() == null || track.getSampleDependencies().isEmpty())) {
                    SampleDependencyTypeBox$Entry sampleDependencyTypeBox$Entry = (SampleDependencyTypeBox$Entry) track.getSampleDependencies().get(i3);
                    sampleFlags.setSampleDependsOn(sampleDependencyTypeBox$Entry.getSampleDependsOn());
                    sampleFlags.setSampleIsDependedOn(sampleDependencyTypeBox$Entry.getSampleIsDependentOn());
                    sampleFlags.setSampleHasRedundancy(sampleDependencyTypeBox$Entry.getSampleHasRedundancy());
                }
                if (track.getSyncSamples() != null && track.getSyncSamples().length > 0) {
                    if (Arrays.binarySearch(track.getSyncSamples(), j + ((long) i3)) >= 0) {
                        sampleFlags.setSampleIsDifferenceSample(false);
                        sampleFlags.setSampleDependsOn(2);
                    } else {
                        sampleFlags.setSampleIsDifferenceSample(true);
                        sampleFlags.setSampleDependsOn(1);
                    }
                }
                trackRunBox$Entry.setSampleFlags(sampleFlags);
            }
            trackRunBox$Entry.setSampleDuration(track.getSampleDurations()[CastUtils.l2i((j + ((long) i3)) - 1)]);
            if (compositionTimeToSample$EntryArr != null) {
                trackRunBox$Entry.setSampleCompositionTimeOffset(compositionTimeToSample$EntryArr[i2].getOffset());
                j3--;
                if (j3 == 0 && compositionTimeToSample$EntryArr.length - i2 > 1) {
                    i2++;
                    j3 = (long) compositionTimeToSample$EntryArr[i2].getCount();
                }
            }
            arrayList.add(trackRunBox$Entry);
            i3++;
            long j4 = 1;
        }
        trackRunBox.setEntries(arrayList);
        trackFragmentBox.addBox(trackRunBox);
    }

    protected Box createMoof(long j, long j2, Track track, int i) {
        Box movieFragmentBox = new MovieFragmentBox();
        long j3 = j;
        long j4 = j2;
        Track track2 = track;
        int i2 = i;
        Box box = movieFragmentBox;
        createMfhd(j3, j4, track2, i2, box);
        createTraf(j3, j4, track2, i2, box);
        TrackRunBox trackRunBox = (TrackRunBox) movieFragmentBox.getTrackRunBoxes().get(0);
        trackRunBox.setDataOffset(1);
        trackRunBox.setDataOffset((int) (movieFragmentBox.getSize() + 8));
        return movieFragmentBox;
    }

    protected Box createMvhd(Movie movie) {
        Box movieHeaderBox = new MovieHeaderBox();
        movieHeaderBox.setVersion(1);
        movieHeaderBox.setCreationTime(getDate());
        movieHeaderBox.setModificationTime(getDate());
        long j = 0;
        movieHeaderBox.setDuration(0);
        movieHeaderBox.setTimescale(movie.getTimescale());
        for (Track track : movie.getTracks()) {
            if (j < track.getTrackMetaData().getTrackId()) {
                j = track.getTrackMetaData().getTrackId();
            }
        }
        movieHeaderBox.setNextTrackId(j + 1);
        return movieHeaderBox;
    }

    protected Box createMoov(Movie movie) {
        Object movieBox = new MovieBox();
        movieBox.addBox(createMvhd(movie));
        for (Track createTrak : movie.getTracks()) {
            movieBox.addBox(createTrak(createTrak, movie));
        }
        movieBox.addBox(createMvex(movie));
        return movieBox;
    }

    protected Box createTfra(Track track, Container container) {
        Box trackFragmentRandomAccessBox = new TrackFragmentRandomAccessBox();
        trackFragmentRandomAccessBox.setVersion(1);
        List linkedList = new LinkedList();
        TrackExtendsBox trackExtendsBox = null;
        for (TrackExtendsBox trackExtendsBox2 : Path.getPaths(container, "moov/mvex/trex")) {
            if (trackExtendsBox2.getTrackId() == track.getTrackMetaData().getTrackId()) {
                trackExtendsBox = trackExtendsBox2;
            }
        }
        Iterator it = container.getBoxes().iterator();
        long j = 0;
        long j2 = 0;
        while (it.hasNext()) {
            Box box = (Box) it.next();
            if (box instanceof MovieFragmentBox) {
                List boxes = ((MovieFragmentBox) box).getBoxes(TrackFragmentBox.class);
                int i = 0;
                while (i < boxes.size()) {
                    TrackFragmentBox trackFragmentBox = (TrackFragmentBox) boxes.get(i);
                    if (trackFragmentBox.getTrackFragmentHeaderBox().getTrackId() == track.getTrackMetaData().getTrackId()) {
                        List boxes2 = trackFragmentBox.getBoxes(TrackRunBox.class);
                        int i2 = 0;
                        while (i2 < boxes2.size()) {
                            Box box2;
                            List list;
                            Iterator it2;
                            Box box3;
                            TrackExtendsBox trackExtendsBox3;
                            long j3;
                            int i3;
                            int i4;
                            List list2;
                            LinkedList linkedList2 = new LinkedList();
                            TrackRunBox trackRunBox = (TrackRunBox) boxes2.get(i2);
                            long j4 = j2;
                            int i5 = 0;
                            while (i5 < trackRunBox.getEntries().size()) {
                                SampleFlags firstSampleFlags;
                                int i6;
                                List list3;
                                Object obj;
                                List list4;
                                TrackRunBox$Entry trackRunBox$Entry = (TrackRunBox$Entry) trackRunBox.getEntries().get(i5);
                                if (i5 == 0 && trackRunBox.isFirstSampleFlagsPresent()) {
                                    firstSampleFlags = trackRunBox.getFirstSampleFlags();
                                } else if (trackRunBox.isSampleFlagsPresent()) {
                                    firstSampleFlags = trackRunBox$Entry.getSampleFlags();
                                } else {
                                    firstSampleFlags = trackExtendsBox.getDefaultSampleFlags();
                                }
                                if (firstSampleFlags == null) {
                                    if (track.getHandler().equals("vide")) {
                                        throw new RuntimeException("Cannot find SampleFlags for video track but it's required to build tfra");
                                    }
                                }
                                if (firstSampleFlags != null) {
                                    if (firstSampleFlags.getSampleDependsOn() != 2) {
                                        box2 = trackFragmentRandomAccessBox;
                                        list = linkedList;
                                        it2 = it;
                                        box3 = box;
                                        trackExtendsBox3 = trackExtendsBox;
                                        j3 = j;
                                        i6 = i5;
                                        i3 = i2;
                                        list3 = linkedList2;
                                        i4 = i;
                                        list2 = boxes2;
                                        container = boxes;
                                        j4 += trackRunBox$Entry.getSampleDuration();
                                        i5 = i6 + 1;
                                        obj = container;
                                        list4 = list3;
                                        it = it2;
                                        box = box3;
                                        trackFragmentRandomAccessBox = box2;
                                        linkedList = list;
                                        i2 = i3;
                                        trackExtendsBox = trackExtendsBox3;
                                        i = i4;
                                        boxes2 = list2;
                                        j = j3;
                                    }
                                }
                                int i7 = i;
                                it2 = it;
                                box3 = box;
                                long j5 = (long) (i2 + 1);
                                box2 = trackFragmentRandomAccessBox;
                                list = linkedList;
                                i6 = i5;
                                trackExtendsBox3 = trackExtendsBox;
                                i3 = i2;
                                list3 = linkedList2;
                                long j6 = j;
                                i4 = i7;
                                list2 = boxes2;
                                j3 = j;
                                container = boxes;
                                TrackFragmentRandomAccessBox$Entry trackFragmentRandomAccessBox$Entry = r7;
                                TrackFragmentRandomAccessBox$Entry trackFragmentRandomAccessBox$Entry2 = new TrackFragmentRandomAccessBox$Entry(j4, j6, (long) (i + 1), j5, (long) (i5 + 1));
                                list3.add(trackFragmentRandomAccessBox$Entry);
                                j4 += trackRunBox$Entry.getSampleDuration();
                                i5 = i6 + 1;
                                obj = container;
                                list4 = list3;
                                it = it2;
                                box = box3;
                                trackFragmentRandomAccessBox = box2;
                                linkedList = list;
                                i2 = i3;
                                trackExtendsBox = trackExtendsBox3;
                                i = i4;
                                boxes2 = list2;
                                j = j3;
                            }
                            box2 = trackFragmentRandomAccessBox;
                            list = linkedList;
                            it2 = it;
                            box3 = box;
                            trackExtendsBox3 = trackExtendsBox;
                            j3 = j;
                            i3 = i2;
                            LinkedList linkedList3 = linkedList2;
                            i4 = i;
                            list2 = boxes2;
                            List list5 = boxes;
                            if (linkedList3.size() != trackRunBox.getEntries().size() || trackRunBox.getEntries().size() <= 0) {
                                linkedList = list;
                                linkedList.addAll(linkedList3);
                            } else {
                                linkedList = list;
                                linkedList.add(linkedList3.get(0));
                            }
                            i2 = i3 + 1;
                            boxes = list5;
                            j2 = j4;
                            it = it2;
                            box = box3;
                            trackFragmentRandomAccessBox = box2;
                            trackExtendsBox = trackExtendsBox3;
                            i = i4;
                            boxes2 = list2;
                            j = j3;
                        }
                        continue;
                    }
                    i++;
                    boxes = boxes;
                    it = it;
                    box = box;
                    trackFragmentRandomAccessBox = trackFragmentRandomAccessBox;
                    trackExtendsBox = trackExtendsBox;
                    j = j;
                }
                continue;
            }
            j += box.getSize();
            it = it;
            trackFragmentRandomAccessBox = trackFragmentRandomAccessBox;
            trackExtendsBox = trackExtendsBox;
        }
        trackFragmentRandomAccessBox.setEntries(linkedList);
        trackFragmentRandomAccessBox.setTrackId(track.getTrackMetaData().getTrackId());
        return trackFragmentRandomAccessBox;
    }

    protected Box createMfra(Movie movie, Container container) {
        Object movieFragmentRandomAccessBox = new MovieFragmentRandomAccessBox();
        for (Track createTfra : movie.getTracks()) {
            movieFragmentRandomAccessBox.addBox(createTfra(createTfra, container));
        }
        movie = new MovieFragmentRandomAccessOffsetBox();
        movieFragmentRandomAccessBox.addBox(movie);
        movie.setMfraSize(movieFragmentRandomAccessBox.getSize());
        return movieFragmentRandomAccessBox;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected com.coremedia.iso.boxes.Box createTrex(com.googlecode.mp4parser.authoring.Movie r4, com.googlecode.mp4parser.authoring.Track r5) {
        /*
        r3 = this;
        r4 = new com.coremedia.iso.boxes.fragment.TrackExtendsBox;
        r4.<init>();
        r0 = r5.getTrackMetaData();
        r0 = r0.getTrackId();
        r4.setTrackId(r0);
        r0 = 1;
        r4.setDefaultSampleDescriptionIndex(r0);
        r0 = 0;
        r4.setDefaultSampleDuration(r0);
        r4.setDefaultSampleSize(r0);
        r0 = new com.coremedia.iso.boxes.fragment.SampleFlags;
        r0.<init>();
        r1 = r5.getHandler();
        r2 = "soun";
        r1 = r2.equals(r1);
        if (r1 != 0) goto L_0x003a;
    L_0x002e:
        r5 = r5.getHandler();
        r1 = "subt";
        r5 = r1.equals(r5);
        if (r5 == 0) goto L_0x0041;
    L_0x003a:
        r5 = 2;
        r0.setSampleDependsOn(r5);
        r0.setSampleIsDependedOn(r5);
    L_0x0041:
        r4.setDefaultSampleFlags(r0);
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.googlecode.mp4parser.authoring.builder.FragmentedMp4Builder.createTrex(com.googlecode.mp4parser.authoring.Movie, com.googlecode.mp4parser.authoring.Track):com.coremedia.iso.boxes.Box");
    }

    protected Box createMvex(Movie movie) {
        Object movieExtendsBox = new MovieExtendsBox();
        Box movieExtendsHeaderBox = new MovieExtendsHeaderBox();
        movieExtendsHeaderBox.setVersion(1);
        for (Track trackDuration : movie.getTracks()) {
            long trackDuration2 = getTrackDuration(movie, trackDuration);
            if (movieExtendsHeaderBox.getFragmentDuration() < trackDuration2) {
                movieExtendsHeaderBox.setFragmentDuration(trackDuration2);
            }
        }
        movieExtendsBox.addBox(movieExtendsHeaderBox);
        for (Track createTrex : movie.getTracks()) {
            movieExtendsBox.addBox(createTrex(movie, createTrex));
        }
        return movieExtendsBox;
    }

    protected Box createTkhd(Movie movie, Track track) {
        movie = new TrackHeaderBox();
        movie.setVersion(1);
        movie.setFlags(7);
        movie.setAlternateGroup(track.getTrackMetaData().getGroup());
        movie.setCreationTime(track.getTrackMetaData().getCreationTime());
        movie.setDuration(0);
        movie.setHeight(track.getTrackMetaData().getHeight());
        movie.setWidth(track.getTrackMetaData().getWidth());
        movie.setLayer(track.getTrackMetaData().getLayer());
        movie.setModificationTime(getDate());
        movie.setTrackId(track.getTrackMetaData().getTrackId());
        movie.setVolume(track.getTrackMetaData().getVolume());
        return movie;
    }

    private long getTrackDuration(Movie movie, Track track) {
        return (track.getDuration() * movie.getTimescale()) / track.getTrackMetaData().getTimescale();
    }

    protected Box createMdhd(Movie movie, Track track) {
        movie = new MediaHeaderBox();
        movie.setCreationTime(track.getTrackMetaData().getCreationTime());
        movie.setModificationTime(getDate());
        movie.setDuration(0);
        movie.setTimescale(track.getTrackMetaData().getTimescale());
        movie.setLanguage(track.getTrackMetaData().getLanguage());
        return movie;
    }

    protected Box createStbl(Movie movie, Track track) {
        movie = new SampleTableBox();
        createStsd(track, movie);
        movie.addBox(new TimeToSampleBox());
        movie.addBox(new SampleToChunkBox());
        movie.addBox(new SampleSizeBox());
        movie.addBox(new StaticChunkOffsetBox());
        return movie;
    }

    protected void createStsd(Track track, SampleTableBox sampleTableBox) {
        sampleTableBox.addBox(track.getSampleDescriptionBox());
    }

    protected Box createMinf(Track track, Movie movie) {
        Object mediaInformationBox = new MediaInformationBox();
        if (track.getHandler().equals("vide")) {
            mediaInformationBox.addBox(new VideoMediaHeaderBox());
        } else if (track.getHandler().equals("soun")) {
            mediaInformationBox.addBox(new SoundMediaHeaderBox());
        } else if (track.getHandler().equals("text")) {
            mediaInformationBox.addBox(new NullMediaHeaderBox());
        } else if (track.getHandler().equals("subt")) {
            mediaInformationBox.addBox(new SubtitleMediaHeaderBox());
        } else if (track.getHandler().equals(TrackReferenceTypeBox.TYPE1)) {
            mediaInformationBox.addBox(new HintMediaHeaderBox());
        } else if (track.getHandler().equals("sbtl")) {
            mediaInformationBox.addBox(new NullMediaHeaderBox());
        }
        mediaInformationBox.addBox(createDinf(movie, track));
        mediaInformationBox.addBox(createStbl(movie, track));
        return mediaInformationBox;
    }

    protected Box createMdiaHdlr(Track track, Movie movie) {
        movie = new HandlerBox();
        movie.setHandlerType(track.getHandler());
        return movie;
    }

    protected Box createMdia(Track track, Movie movie) {
        Object mediaBox = new MediaBox();
        mediaBox.addBox(createMdhd(movie, track));
        mediaBox.addBox(createMdiaHdlr(track, movie));
        mediaBox.addBox(createMinf(track, movie));
        return mediaBox;
    }

    protected Box createTrak(Track track, Movie movie) {
        Logger logger = LOG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Creating Track ");
        stringBuilder.append(track);
        logger.fine(stringBuilder.toString());
        Object trackBox = new TrackBox();
        trackBox.addBox(createTkhd(movie, track));
        Box createEdts = createEdts(track, movie);
        if (createEdts != null) {
            trackBox.addBox(createEdts);
        }
        trackBox.addBox(createMdia(track, movie));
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

    protected DataInformationBox createDinf(Movie movie, Track track) {
        movie = new DataInformationBox();
        track = new DataReferenceBox();
        movie.addBox(track);
        Box dataEntryUrlBox = new DataEntryUrlBox();
        dataEntryUrlBox.setFlags(1);
        track.addBox(dataEntryUrlBox);
        return movie;
    }

    public FragmentIntersectionFinder getFragmentIntersectionFinder() {
        return this.intersectionFinder;
    }

    public void setIntersectionFinder(FragmentIntersectionFinder fragmentIntersectionFinder) {
        this.intersectionFinder = fragmentIntersectionFinder;
    }
}
