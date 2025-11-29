package com.googlecode.mp4parser.authoring;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample$Entry;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.EditListBox;
import com.coremedia.iso.boxes.EditListBox$Entry;
import com.coremedia.iso.boxes.MediaHeaderBox;
import com.coremedia.iso.boxes.MovieHeaderBox;
import com.coremedia.iso.boxes.SampleDependencyTypeBox$Entry;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.coremedia.iso.boxes.SubSampleInformationBox$SubSampleEntry;
import com.coremedia.iso.boxes.TimeToSampleBox;
import com.coremedia.iso.boxes.TimeToSampleBox$Entry;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.TrackHeaderBox;
import com.coremedia.iso.boxes.fragment.MovieExtendsBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentBox;
import com.coremedia.iso.boxes.fragment.SampleFlags;
import com.coremedia.iso.boxes.fragment.TrackExtendsBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox;
import com.coremedia.iso.boxes.fragment.TrackRunBox;
import com.coremedia.iso.boxes.fragment.TrackRunBox$Entry;
import com.coremedia.iso.boxes.mdat.SampleList;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.BasicContainer;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleToGroupBox;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleToGroupBox$Entry;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Path;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Mp4TrackImpl extends AbstractTrack {
    private List<CompositionTimeToSample$Entry> compositionTimeEntries;
    private long[] decodingTimes;
    IsoFile[] fragments;
    private String handler;
    private List<SampleDependencyTypeBox$Entry> sampleDependencies;
    private SampleDescriptionBox sampleDescriptionBox;
    private List<Sample> samples;
    private SubSampleInformationBox subSampleInformationBox = null;
    private long[] syncSamples = new long[0];
    TrackBox trackBox;
    private TrackMetaData trackMetaData = new TrackMetaData();

    public Mp4TrackImpl(String str, TrackBox trackBox, IsoFile... isoFileArr) {
        int i;
        Iterator it;
        AbstractContainerBox abstractContainerBox = trackBox;
        IsoFile[] isoFileArr2 = isoFileArr;
        super(str);
        int i2 = 0;
        long trackId = trackBox.getTrackHeaderBox().getTrackId();
        this.samples = new SampleList(abstractContainerBox, isoFileArr2);
        BasicContainer sampleTableBox = trackBox.getMediaBox().getMediaInformationBox().getSampleTableBox();
        this.handler = trackBox.getMediaBox().getHandlerBox().getHandlerType();
        List arrayList = new ArrayList();
        this.compositionTimeEntries = new ArrayList();
        this.sampleDependencies = new ArrayList();
        arrayList.addAll(sampleTableBox.getTimeToSampleBox().getEntries());
        if (sampleTableBox.getCompositionTimeToSample() != null) {
            r0.compositionTimeEntries.addAll(sampleTableBox.getCompositionTimeToSample().getEntries());
        }
        if (sampleTableBox.getSampleDependencyTypeBox() != null) {
            r0.sampleDependencies.addAll(sampleTableBox.getSampleDependencyTypeBox().getEntries());
        }
        if (sampleTableBox.getSyncSampleBox() != null) {
            r0.syncSamples = sampleTableBox.getSyncSampleBox().getSampleNumber();
        }
        String str2 = SubSampleInformationBox.TYPE;
        r0.subSampleInformationBox = (SubSampleInformationBox) Path.getPath(sampleTableBox, str2);
        List<MovieFragmentBox> arrayList2 = new ArrayList();
        arrayList2.addAll(((Box) trackBox.getParent()).getParent().getBoxes(MovieFragmentBox.class));
        for (BasicContainer boxes : isoFileArr2) {
            arrayList2.addAll(boxes.getBoxes(MovieFragmentBox.class));
        }
        r0.sampleDescriptionBox = sampleTableBox.getSampleDescriptionBox();
        List boxes2 = trackBox.getParent().getBoxes(MovieExtendsBox.class);
        if (boxes2.size() > 0) {
            long j;
            Iterator it2 = boxes2.iterator();
            while (it2.hasNext()) {
                Iterator it3 = ((MovieExtendsBox) it2.next()).getBoxes(TrackExtendsBox.class).iterator();
                while (it3.hasNext()) {
                    Iterator it4;
                    Iterator it5;
                    TrackExtendsBox trackExtendsBox = (TrackExtendsBox) it3.next();
                    if (trackExtendsBox.getTrackId() == trackId) {
                        if (Path.getPaths(((Box) trackBox.getParent()).getParent(), "/moof/traf/subs").size() > 0) {
                            r0.subSampleInformationBox = new SubSampleInformationBox();
                        }
                        List<Long> linkedList = new LinkedList();
                        Iterator it6 = arrayList2.iterator();
                        long j2 = 1;
                        while (it6.hasNext()) {
                            Iterator it7 = ((MovieFragmentBox) it6.next()).getBoxes(TrackFragmentBox.class).iterator();
                            while (it7.hasNext()) {
                                TrackFragmentBox trackFragmentBox = (TrackFragmentBox) it7.next();
                                if (trackFragmentBox.getTrackFragmentHeaderBox().getTrackId() == trackId) {
                                    SubSampleInformationBox subSampleInformationBox = (SubSampleInformationBox) Path.getPath(trackFragmentBox, str2);
                                    if (subSampleInformationBox != null) {
                                        str = it6;
                                        isoFileArr = it7;
                                        long j3 = (j2 - ((long) i2)) - 1;
                                        for (SubSampleInformationBox$SubSampleEntry subSampleInformationBox$SubSampleEntry : subSampleInformationBox.getEntries()) {
                                            SubSampleInformationBox$SubSampleEntry subSampleInformationBox$SubSampleEntry2 = new SubSampleInformationBox$SubSampleEntry();
                                            it4 = it2;
                                            it5 = it3;
                                            subSampleInformationBox$SubSampleEntry2.getSubsampleEntries().addAll(subSampleInformationBox$SubSampleEntry.getSubsampleEntries());
                                            long j4 = 0;
                                            if (j3 != 0) {
                                                subSampleInformationBox$SubSampleEntry2.setSampleDelta(j3 + subSampleInformationBox$SubSampleEntry.getSampleDelta());
                                            } else {
                                                j4 = j3;
                                                subSampleInformationBox$SubSampleEntry2.setSampleDelta(subSampleInformationBox$SubSampleEntry.getSampleDelta());
                                            }
                                            j3 = j4;
                                            r0.subSampleInformationBox.getEntries().add(subSampleInformationBox$SubSampleEntry2);
                                            it2 = it4;
                                            it3 = it5;
                                        }
                                        it4 = it2;
                                        it5 = it3;
                                    } else {
                                        it4 = it2;
                                        it5 = it3;
                                        str = it6;
                                        isoFileArr = it7;
                                    }
                                    it2 = trackFragmentBox.getBoxes(TrackRunBox.class).iterator();
                                    while (it2.hasNext()) {
                                        TrackRunBox trackRunBox = (TrackRunBox) it2.next();
                                        TrackFragmentHeaderBox trackFragmentHeaderBox = ((TrackFragmentBox) trackRunBox.getParent()).getTrackFragmentHeaderBox();
                                        int i3 = 1;
                                        Object obj = 1;
                                        for (TrackRunBox$Entry trackRunBox$Entry : trackRunBox.getEntries()) {
                                            Iterator it8;
                                            Object obj2;
                                            SampleFlags sampleFlags;
                                            if (trackRunBox.isSampleDurationPresent()) {
                                                if (arrayList.size() != 0) {
                                                    it8 = it2;
                                                    if (((TimeToSampleBox$Entry) arrayList.get(arrayList.size() - 1)).getDelta() == trackRunBox$Entry.getSampleDuration()) {
                                                        TimeToSampleBox$Entry timeToSampleBox$Entry = (TimeToSampleBox$Entry) arrayList.get(arrayList.size() - i3);
                                                        j = trackId;
                                                        obj2 = obj;
                                                        timeToSampleBox$Entry.setCount(timeToSampleBox$Entry.getCount() + 1);
                                                    }
                                                } else {
                                                    it8 = it2;
                                                }
                                                j = trackId;
                                                obj2 = obj;
                                                arrayList.add(new TimeToSampleBox$Entry(1, trackRunBox$Entry.getSampleDuration()));
                                            } else {
                                                it8 = it2;
                                                j = trackId;
                                                obj2 = obj;
                                                if (trackFragmentHeaderBox.hasDefaultSampleDuration()) {
                                                    arrayList.add(new TimeToSampleBox$Entry(1, trackFragmentHeaderBox.getDefaultSampleDuration()));
                                                } else {
                                                    arrayList.add(new TimeToSampleBox$Entry(1, trackExtendsBox.getDefaultSampleDuration()));
                                                }
                                            }
                                            if (trackRunBox.isSampleCompositionTimeOffsetPresent()) {
                                                int i4;
                                                if (r0.compositionTimeEntries.size() != 0) {
                                                    boxes2 = r0.compositionTimeEntries;
                                                    i4 = 1;
                                                    if (((long) ((CompositionTimeToSample$Entry) boxes2.get(boxes2.size() - 1)).getOffset()) == trackRunBox$Entry.getSampleCompositionTimeOffset()) {
                                                        boxes2 = r0.compositionTimeEntries;
                                                        CompositionTimeToSample$Entry compositionTimeToSample$Entry = (CompositionTimeToSample$Entry) boxes2.get(boxes2.size() - 1);
                                                        compositionTimeToSample$Entry.setCount(compositionTimeToSample$Entry.getCount() + 1);
                                                    }
                                                } else {
                                                    i4 = 1;
                                                }
                                                r0.compositionTimeEntries.add(new CompositionTimeToSample$Entry(i4, CastUtils.l2i(trackRunBox$Entry.getSampleCompositionTimeOffset())));
                                            }
                                            if (trackRunBox.isSampleFlagsPresent()) {
                                                sampleFlags = trackRunBox$Entry.getSampleFlags();
                                            } else if (obj2 != null && trackRunBox.isFirstSampleFlagsPresent()) {
                                                sampleFlags = trackRunBox.getFirstSampleFlags();
                                            } else if (trackFragmentHeaderBox.hasDefaultSampleFlags()) {
                                                sampleFlags = trackFragmentHeaderBox.getDefaultSampleFlags();
                                            } else {
                                                sampleFlags = trackExtendsBox.getDefaultSampleFlags();
                                            }
                                            if (!(sampleFlags == null || sampleFlags.isSampleIsDifferenceSample())) {
                                                linkedList.add(Long.valueOf(j2));
                                            }
                                            j2++;
                                            it2 = it8;
                                            trackId = j;
                                            i3 = 1;
                                            obj = null;
                                        }
                                    }
                                    j = trackId;
                                } else {
                                    it4 = it2;
                                    j = trackId;
                                    it5 = it3;
                                    str = it6;
                                    isoFileArr = it7;
                                }
                                Object obj3 = str;
                                it7 = isoFileArr;
                                it2 = it4;
                                it3 = it5;
                                trackId = j;
                                i2 = 0;
                            }
                        }
                        it4 = it2;
                        j = trackId;
                        it5 = it3;
                        Object obj4 = r0.syncSamples;
                        r0.syncSamples = new long[(obj4.length + linkedList.size())];
                        System.arraycopy(obj4, 0, r0.syncSamples, 0, obj4.length);
                        int length = obj4.length;
                        for (Long longValue : linkedList) {
                            i = length + 1;
                            r0.syncSamples[length] = longValue.longValue();
                            length = i;
                        }
                    } else {
                        it4 = it2;
                        j = trackId;
                        it5 = it3;
                    }
                    it2 = it4;
                    it3 = it5;
                    trackId = j;
                    i2 = 0;
                }
            }
            j = trackId;
            ArrayList arrayList3 = new ArrayList();
            arrayList3 = new ArrayList();
            for (MovieFragmentBox boxes3 : arrayList2) {
                for (TrackFragmentBox trackFragmentBox2 : boxes3.getBoxes(TrackFragmentBox.class)) {
                    if (trackFragmentBox2.getTrackFragmentHeaderBox().getTrackId() == j) {
                        r0.sampleGroups = getSampleGroups(Path.getPaths(trackFragmentBox2, SampleGroupDescriptionBox.TYPE), Path.getPaths(trackFragmentBox2, SampleToGroupBox.TYPE), r0.sampleGroups);
                    }
                }
            }
        } else {
            r0.sampleGroups = getSampleGroups(sampleTableBox.getBoxes(SampleGroupDescriptionBox.class), sampleTableBox.getBoxes(SampleToGroupBox.class), r0.sampleGroups);
        }
        r0.decodingTimes = TimeToSampleBox.blowupTimeToSamples(arrayList);
        MediaHeaderBox mediaHeaderBox = trackBox.getMediaBox().getMediaHeaderBox();
        TrackHeaderBox trackHeaderBox = trackBox.getTrackHeaderBox();
        r0.trackMetaData.setTrackId(trackHeaderBox.getTrackId());
        r0.trackMetaData.setCreationTime(mediaHeaderBox.getCreationTime());
        r0.trackMetaData.setLanguage(mediaHeaderBox.getLanguage());
        r0.trackMetaData.setModificationTime(mediaHeaderBox.getModificationTime());
        r0.trackMetaData.setTimescale(mediaHeaderBox.getTimescale());
        r0.trackMetaData.setHeight(trackHeaderBox.getHeight());
        r0.trackMetaData.setWidth(trackHeaderBox.getWidth());
        r0.trackMetaData.setLayer(trackHeaderBox.getLayer());
        r0.trackMetaData.setMatrix(trackHeaderBox.getMatrix());
        EditListBox editListBox = (EditListBox) Path.getPath(abstractContainerBox, "edts/elst");
        MovieHeaderBox movieHeaderBox = (MovieHeaderBox) Path.getPath(abstractContainerBox, "../mvhd");
        if (editListBox != null) {
            it = editListBox.getEntries().iterator();
            while (it.hasNext()) {
                EditListBox$Entry editListBox$Entry = (EditListBox$Entry) it.next();
                List list = r0.edits;
                long mediaTime = editListBox$Entry.getMediaTime();
                long timescale = mediaHeaderBox.getTimescale();
                double mediaRate = editListBox$Entry.getMediaRate();
                double segmentDuration = (double) editListBox$Entry.getSegmentDuration();
                MediaHeaderBox mediaHeaderBox2 = mediaHeaderBox;
                Iterator it9 = it;
                double timescale2 = (double) movieHeaderBox.getTimescale();
                Double.isNaN(segmentDuration);
                Double.isNaN(timescale2);
                list.add(new Edit(mediaTime, timescale, mediaRate, segmentDuration / timescale2));
                mediaHeaderBox = mediaHeaderBox2;
                it = it9;
            }
        }
    }

    private Map<GroupEntry, long[]> getSampleGroups(List<SampleGroupDescriptionBox> list, List<SampleToGroupBox> list2, Map<GroupEntry, long[]> map) {
        Map<GroupEntry, long[]> map2 = map;
        for (SampleGroupDescriptionBox sampleGroupDescriptionBox : list) {
            Object obj = null;
            for (SampleToGroupBox sampleToGroupBox : list2) {
                if (sampleToGroupBox.getGroupingType().equals(((GroupEntry) sampleGroupDescriptionBox.getGroupEntries().get(0)).getType())) {
                    int i = 0;
                    for (SampleToGroupBox$Entry sampleToGroupBox$Entry : sampleToGroupBox.getEntries()) {
                        if (sampleToGroupBox$Entry.getGroupDescriptionIndex() > 0) {
                            GroupEntry groupEntry = (GroupEntry) sampleGroupDescriptionBox.getGroupEntries().get(sampleToGroupBox$Entry.getGroupDescriptionIndex() - 1);
                            Object obj2 = (long[]) map2.get(groupEntry);
                            if (obj2 == null) {
                                obj2 = new long[0];
                            }
                            Object obj3 = new long[(CastUtils.l2i(sampleToGroupBox$Entry.getSampleCount()) + obj2.length)];
                            System.arraycopy(obj2, 0, obj3, 0, obj2.length);
                            for (int i2 = 0; ((long) i2) < sampleToGroupBox$Entry.getSampleCount(); i2++) {
                                obj3[obj2.length + i2] = (long) (i + i2);
                            }
                            map2.put(groupEntry, obj3);
                        }
                        i = (int) (((long) i) + sampleToGroupBox$Entry.getSampleCount());
                    }
                    obj = 1;
                }
            }
            if (obj == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Could not find SampleToGroupBox for ");
                stringBuilder.append(((GroupEntry) sampleGroupDescriptionBox.getGroupEntries().get(0)).getType());
                stringBuilder.append(".");
                throw new RuntimeException(stringBuilder.toString());
            }
        }
        return map2;
    }

    public void close() throws IOException {
        Container parent = this.trackBox.getParent();
        if (parent instanceof BasicContainer) {
            ((BasicContainer) parent).close();
        }
        for (IsoFile close : this.fragments) {
            close.close();
        }
    }

    public List<Sample> getSamples() {
        return this.samples;
    }

    public synchronized long[] getSampleDurations() {
        return this.decodingTimes;
    }

    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.sampleDescriptionBox;
    }

    public List<CompositionTimeToSample$Entry> getCompositionTimeEntries() {
        return this.compositionTimeEntries;
    }

    public long[] getSyncSamples() {
        if (this.syncSamples.length == this.samples.size()) {
            return null;
        }
        return this.syncSamples;
    }

    public List<SampleDependencyTypeBox$Entry> getSampleDependencies() {
        return this.sampleDependencies;
    }

    public TrackMetaData getTrackMetaData() {
        return this.trackMetaData;
    }

    public String getHandler() {
        return this.handler;
    }

    public SubSampleInformationBox getSubsampleInformationBox() {
        return this.subSampleInformationBox;
    }
}
