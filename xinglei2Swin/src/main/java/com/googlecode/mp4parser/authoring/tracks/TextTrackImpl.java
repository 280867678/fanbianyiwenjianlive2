package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample$Entry;
import com.coremedia.iso.boxes.SampleDependencyTypeBox$Entry;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.coremedia.iso.boxes.sampleentry.TextSampleEntry;
import com.coremedia.iso.boxes.sampleentry.TextSampleEntry$BoxRecord;
import com.coremedia.iso.boxes.sampleentry.TextSampleEntry$StyleRecord;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.threegpp26245.FontTableBox;
import com.googlecode.mp4parser.boxes.threegpp26245.FontTableBox$FontRecord;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

public class TextTrackImpl extends AbstractTrack {
    SampleDescriptionBox sampleDescriptionBox = new SampleDescriptionBox();
    List<TextTrackImpl$Line> subs = new LinkedList();
    TrackMetaData trackMetaData = new TrackMetaData();

    public void close() throws IOException {
    }

    public List<CompositionTimeToSample$Entry> getCompositionTimeEntries() {
        return null;
    }

    public String getHandler() {
        return "sbtl";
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

    public List<TextTrackImpl$Line> getSubs() {
        return this.subs;
    }

    public TextTrackImpl() {
        super("subtiles");
        Object textSampleEntry = new TextSampleEntry(TextSampleEntry.TYPE1);
        textSampleEntry.setDataReferenceIndex(1);
        textSampleEntry.setStyleRecord(new TextSampleEntry$StyleRecord());
        textSampleEntry.setBoxRecord(new TextSampleEntry$BoxRecord());
        this.sampleDescriptionBox.addBox(textSampleEntry);
        Box fontTableBox = new FontTableBox();
        fontTableBox.setEntries(Collections.singletonList(new FontTableBox$FontRecord(1, "Serif")));
        textSampleEntry.addBox(fontTableBox);
        this.trackMetaData.setCreationTime(new Date());
        this.trackMetaData.setModificationTime(new Date());
        this.trackMetaData.setTimescale(1000);
    }

    public java.util.List<com.googlecode.mp4parser.authoring.Sample> getSamples() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r10 = this;
        r0 = "UTF-8";
        r1 = new java.util.LinkedList;
        r1.<init>();
        r2 = r10.subs;
        r2 = r2.iterator();
        r3 = 0;
        r5 = r3;
    L_0x0010:
        r7 = r2.hasNext();
        if (r7 == 0) goto L_0x007d;
    L_0x0016:
        r7 = r2.next();
        r7 = (com.googlecode.mp4parser.authoring.tracks.TextTrackImpl$Line) r7;
        r8 = r7.from;
        r8 = r8 - r5;
        r5 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1));
        if (r5 <= 0) goto L_0x0036;
    L_0x0023:
        r5 = new com.googlecode.mp4parser.authoring.SampleImpl;
        r6 = 2;
        r6 = new byte[r6];
        r6 = {0, 0};
        r6 = java.nio.ByteBuffer.wrap(r6);
        r5.<init>(r6);
        r1.add(r5);
        goto L_0x003a;
    L_0x0036:
        r5 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1));
        if (r5 < 0) goto L_0x0075;
    L_0x003a:
        r5 = new java.io.ByteArrayOutputStream;
        r5.<init>();
        r6 = new java.io.DataOutputStream;
        r6.<init>(r5);
        r8 = r7.text;	 Catch:{ IOException -> 0x006d }
        r8 = r8.getBytes(r0);	 Catch:{ IOException -> 0x006d }
        r8 = r8.length;	 Catch:{ IOException -> 0x006d }
        r6.writeShort(r8);	 Catch:{ IOException -> 0x006d }
        r8 = r7.text;	 Catch:{ IOException -> 0x006d }
        r8 = r8.getBytes(r0);	 Catch:{ IOException -> 0x006d }
        r6.write(r8);	 Catch:{ IOException -> 0x006d }
        r6.close();	 Catch:{ IOException -> 0x006d }
        r6 = new com.googlecode.mp4parser.authoring.SampleImpl;
        r5 = r5.toByteArray();
        r5 = java.nio.ByteBuffer.wrap(r5);
        r6.<init>(r5);
        r1.add(r6);
        r5 = r7.to;
        goto L_0x0010;
    L_0x006d:
        r0 = new java.lang.Error;
        r1 = "VM is broken. Does not support UTF-8";
        r0.<init>(r1);
        throw r0;
    L_0x0075:
        r0 = new java.lang.Error;
        r1 = "Subtitle display times may not intersect";
        r0.<init>(r1);
        throw r0;
    L_0x007d:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.googlecode.mp4parser.authoring.tracks.TextTrackImpl.getSamples():java.util.List<com.googlecode.mp4parser.authoring.Sample>");
    }

    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.sampleDescriptionBox;
    }

    public long[] getSampleDurations() {
        List<Long> arrayList = new ArrayList();
        long j = 0;
        for (TextTrackImpl$Line textTrackImpl$Line : this.subs) {
            long j2 = textTrackImpl$Line.from - j;
            if (j2 > 0) {
                arrayList.add(Long.valueOf(j2));
            } else if (j2 < 0) {
                throw new Error("Subtitle display times may not intersect");
            }
            arrayList.add(Long.valueOf(textTrackImpl$Line.to - textTrackImpl$Line.from));
            j = textTrackImpl$Line.to;
        }
        long[] jArr = new long[arrayList.size()];
        int i = 0;
        for (Long longValue : arrayList) {
            int i2 = i + 1;
            jArr[i] = longValue.longValue();
            i = i2;
        }
        return jArr;
    }

    public TrackMetaData getTrackMetaData() {
        return this.trackMetaData;
    }
}
