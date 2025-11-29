package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.IsoTypeReaderVariable;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample$Entry;
import com.coremedia.iso.boxes.SampleDependencyTypeBox$Entry;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.google.android.exoplayer2.C;
import com.googlecode.mp4parser.authoring.Edit;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.cenc.CencEncryptingSampleList;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.CencSampleEncryptionInformationGroupEntry;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.RangeStartMap;
import com.mp4parser.iso14496.part15.AvcConfigurationBox;
import com.mp4parser.iso14496.part15.HevcConfigurationBox;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.UUID;
import javax.crypto.SecretKey;

public class CencEncryptingTrackImpl implements CencEncryptedTrack {
    List<CencSampleAuxiliaryDataFormat> cencSampleAuxiliaryData;
    UUID defaultKeyId;
    boolean dummyIvs;
    private final String encryptionAlgo;
    RangeStartMap<Integer, SecretKey> indexToKey;
    Map<UUID, SecretKey> keys;
    Map<GroupEntry, long[]> sampleGroups;
    List<Sample> samples;
    Track source;
    SampleDescriptionBox stsd;
    boolean subSampleEncryption;

    public CencEncryptingTrackImpl(Track track, UUID uuid, SecretKey secretKey, boolean z) {
        this(track, uuid, Collections.singletonMap(uuid, secretKey), null, C.CENC_TYPE_cenc, z);
    }

    public CencEncryptingTrackImpl(Track track, UUID uuid, Map<UUID, SecretKey> map, Map<CencSampleEncryptionInformationGroupEntry, long[]> map2, String str, boolean z) {
        this(track, uuid, map, map2, str, z, false);
    }

    public CencEncryptingTrackImpl(Track track, UUID uuid, Map<UUID, SecretKey> map, Map<CencSampleEncryptionInformationGroupEntry, long[]> map2, String str, boolean z, boolean z2) {
        int i;
        UUID uuid2 = uuid;
        Map<UUID, SecretKey> map3 = map;
        boolean z3 = z;
        this.keys = new HashMap();
        this.dummyIvs = false;
        this.subSampleEncryption = false;
        this.stsd = null;
        this.source = track;
        this.keys = map3;
        this.defaultKeyId = uuid2;
        this.dummyIvs = z3;
        this.encryptionAlgo = str;
        this.sampleGroups = new HashMap();
        for (Entry entry : track.getSampleGroups().entrySet()) {
            if (!(entry.getKey() instanceof CencSampleEncryptionInformationGroupEntry)) {
                r0.sampleGroups.put(entry.getKey(), entry.getValue());
            }
        }
        if (map2 != null) {
            for (Entry entry2 : map2.entrySet()) {
                r0.sampleGroups.put(entry2.getKey(), entry2.getValue());
            }
        }
        r0.sampleGroups = new CencEncryptingTrackImpl$1(r0, r0.sampleGroups);
        r0.samples = track.getSamples();
        r0.cencSampleAuxiliaryData = new ArrayList();
        BigInteger bigInteger = new BigInteger("1");
        byte[] bArr = new byte[]{(byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0};
        if (!z3) {
            new SecureRandom().nextBytes(bArr);
        }
        BigInteger bigInteger2 = new BigInteger(1, bArr);
        List arrayList = new ArrayList();
        if (map2 != null) {
            arrayList.addAll(map2.keySet());
        }
        r0.indexToKey = new RangeStartMap();
        int i2 = -1;
        for (i = 0; i < track.getSamples().size(); i++) {
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                if (Arrays.binarySearch((long[]) getSampleGroups().get((GroupEntry) arrayList.get(i4)), (long) i) >= 0) {
                    i3 = i4 + 1;
                }
            }
            if (i2 != i3) {
                if (i3 == 0) {
                    r0.indexToKey.put(Integer.valueOf(i), map3.get(uuid2));
                } else {
                    int i5 = i3 - 1;
                    if (((CencSampleEncryptionInformationGroupEntry) arrayList.get(i5)).getKid() != null) {
                        SecretKey secretKey = (SecretKey) map3.get(((CencSampleEncryptionInformationGroupEntry) arrayList.get(i5)).getKid());
                        if (secretKey != null) {
                            r0.indexToKey.put(Integer.valueOf(i), secretKey);
                        } else {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Key ");
                            stringBuilder.append(((CencSampleEncryptionInformationGroupEntry) arrayList.get(i5)).getKid());
                            stringBuilder.append(" was not supplied for decryption");
                            throw new RuntimeException(stringBuilder.toString());
                        }
                    }
                    r0.indexToKey.put(Integer.valueOf(i), null);
                }
                i2 = i3;
            }
        }
        int i6 = -1;
        for (Box box : track.getSampleDescriptionBox().getSampleEntry().getBoxes()) {
            boolean z4;
            if (box instanceof AvcConfigurationBox) {
                AvcConfigurationBox avcConfigurationBox = (AvcConfigurationBox) box;
                z4 = true;
                r0.subSampleEncryption = true;
                i6 = avcConfigurationBox.getLengthSizeMinusOne() + 1;
            } else {
                z4 = true;
            }
            if (box instanceof HevcConfigurationBox) {
                HevcConfigurationBox hevcConfigurationBox = (HevcConfigurationBox) box;
                r0.subSampleEncryption = z4;
                i6 = hevcConfigurationBox.getLengthSizeMinusOne() + z4;
            }
        }
        for (int i7 = 0; i7 < r0.samples.size(); i7++) {
            Sample sample = (Sample) r0.samples.get(i7);
            CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat = new CencSampleAuxiliaryDataFormat();
            r0.cencSampleAuxiliaryData.add(cencSampleAuxiliaryDataFormat);
            if (r0.indexToKey.get(Integer.valueOf(i7)) != null) {
                Object toByteArray = bigInteger2.toByteArray();
                Object obj = new byte[]{(byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0};
                System.arraycopy(toByteArray, toByteArray.length - 8 > 0 ? toByteArray.length - 8 : 0, obj, 8 - toByteArray.length < 0 ? 0 : 8 - toByteArray.length, toByteArray.length > 8 ? 8 : toByteArray.length);
                cencSampleAuxiliaryDataFormat.iv = obj;
                ByteBuffer byteBuffer = (ByteBuffer) sample.asByteBuffer().rewind();
                if (r0.subSampleEncryption) {
                    if (z2) {
                        cencSampleAuxiliaryDataFormat.pairs = new Pair[]{cencSampleAuxiliaryDataFormat.createPair(byteBuffer.remaining(), 0)};
                    } else {
                        arrayList = new ArrayList(5);
                        while (byteBuffer.remaining() > 0) {
                            int l2i = CastUtils.l2i(IsoTypeReaderVariable.read(byteBuffer, i6));
                            i = l2i + i6;
                            i2 = i >= 112 ? (i % 16) + 96 : i;
                            arrayList.add(cencSampleAuxiliaryDataFormat.createPair(i2, (long) (i - i2)));
                            byteBuffer.position(byteBuffer.position() + l2i);
                        }
                        cencSampleAuxiliaryDataFormat.pairs = (Pair[]) arrayList.toArray(new Pair[arrayList.size()]);
                    }
                }
                bigInteger2 = bigInteger2.add(bigInteger);
            }
        }
        System.err.println("");
    }

    public UUID getDefaultKeyId() {
        return this.defaultKeyId;
    }

    public boolean hasSubSampleEncryption() {
        return this.subSampleEncryption;
    }

    public List<CencSampleAuxiliaryDataFormat> getSampleEncryptionEntries() {
        return this.cencSampleAuxiliaryData;
    }

    public synchronized com.coremedia.iso.boxes.SampleDescriptionBox getSampleDescriptionBox() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        monitor-enter(r6);
        r0 = r6.stsd;	 Catch:{ all -> 0x00f9 }
        if (r0 != 0) goto L_0x00f5;	 Catch:{ all -> 0x00f9 }
    L_0x0005:
        r0 = new java.io.ByteArrayOutputStream;	 Catch:{ all -> 0x00f9 }
        r0.<init>();	 Catch:{ all -> 0x00f9 }
        r1 = r6.source;	 Catch:{ IOException -> 0x00ed }
        r1 = r1.getSampleDescriptionBox();	 Catch:{ IOException -> 0x00ed }
        r2 = java.nio.channels.Channels.newChannel(r0);	 Catch:{ IOException -> 0x00ed }
        r1.getBox(r2);	 Catch:{ IOException -> 0x00ed }
        r1 = new com.coremedia.iso.IsoFile;	 Catch:{ IOException -> 0x00ed }
        r2 = new com.googlecode.mp4parser.MemoryDataSourceImpl;	 Catch:{ IOException -> 0x00ed }
        r0 = r0.toByteArray();	 Catch:{ IOException -> 0x00ed }
        r2.<init>(r0);	 Catch:{ IOException -> 0x00ed }
        r1.<init>(r2);	 Catch:{ IOException -> 0x00ed }
        r0 = r1.getBoxes();	 Catch:{ IOException -> 0x00ed }
        r1 = 0;	 Catch:{ IOException -> 0x00ed }
        r0 = r0.get(r1);	 Catch:{ IOException -> 0x00ed }
        r0 = (com.coremedia.iso.boxes.SampleDescriptionBox) r0;	 Catch:{ IOException -> 0x00ed }
        r6.stsd = r0;	 Catch:{ IOException -> 0x00ed }
        r0 = new com.coremedia.iso.boxes.OriginalFormatBox;	 Catch:{ all -> 0x00f9 }
        r0.<init>();	 Catch:{ all -> 0x00f9 }
        r2 = r6.stsd;	 Catch:{ all -> 0x00f9 }
        r2 = r2.getSampleEntry();	 Catch:{ all -> 0x00f9 }
        r2 = r2.getType();	 Catch:{ all -> 0x00f9 }
        r0.setDataFormat(r2);	 Catch:{ all -> 0x00f9 }
        r2 = r6.stsd;	 Catch:{ all -> 0x00f9 }
        r2 = r2.getSampleEntry();	 Catch:{ all -> 0x00f9 }
        r2 = r2 instanceof com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;	 Catch:{ all -> 0x00f9 }
        if (r2 == 0) goto L_0x005c;	 Catch:{ all -> 0x00f9 }
    L_0x004e:
        r2 = r6.stsd;	 Catch:{ all -> 0x00f9 }
        r2 = r2.getSampleEntry();	 Catch:{ all -> 0x00f9 }
        r2 = (com.coremedia.iso.boxes.sampleentry.AudioSampleEntry) r2;	 Catch:{ all -> 0x00f9 }
        r3 = "enca";	 Catch:{ all -> 0x00f9 }
        r2.setType(r3);	 Catch:{ all -> 0x00f9 }
        goto L_0x0073;	 Catch:{ all -> 0x00f9 }
    L_0x005c:
        r2 = r6.stsd;	 Catch:{ all -> 0x00f9 }
        r2 = r2.getSampleEntry();	 Catch:{ all -> 0x00f9 }
        r2 = r2 instanceof com.coremedia.iso.boxes.sampleentry.VisualSampleEntry;	 Catch:{ all -> 0x00f9 }
        if (r2 == 0) goto L_0x00cc;	 Catch:{ all -> 0x00f9 }
    L_0x0066:
        r2 = r6.stsd;	 Catch:{ all -> 0x00f9 }
        r2 = r2.getSampleEntry();	 Catch:{ all -> 0x00f9 }
        r2 = (com.coremedia.iso.boxes.sampleentry.VisualSampleEntry) r2;	 Catch:{ all -> 0x00f9 }
        r3 = "encv";	 Catch:{ all -> 0x00f9 }
        r2.setType(r3);	 Catch:{ all -> 0x00f9 }
    L_0x0073:
        r2 = new com.coremedia.iso.boxes.ProtectionSchemeInformationBox;	 Catch:{ all -> 0x00f9 }
        r2.<init>();	 Catch:{ all -> 0x00f9 }
        r2.addBox(r0);	 Catch:{ all -> 0x00f9 }
        r0 = new com.coremedia.iso.boxes.SchemeTypeBox;	 Catch:{ all -> 0x00f9 }
        r0.<init>();	 Catch:{ all -> 0x00f9 }
        r3 = r6.encryptionAlgo;	 Catch:{ all -> 0x00f9 }
        r0.setSchemeType(r3);	 Catch:{ all -> 0x00f9 }
        r3 = 65536; // 0x10000 float:9.18355E-41 double:3.2379E-319;	 Catch:{ all -> 0x00f9 }
        r0.setSchemeVersion(r3);	 Catch:{ all -> 0x00f9 }
        r2.addBox(r0);	 Catch:{ all -> 0x00f9 }
        r0 = new com.coremedia.iso.boxes.SchemeInformationBox;	 Catch:{ all -> 0x00f9 }
        r0.<init>();	 Catch:{ all -> 0x00f9 }
        r3 = new com.mp4parser.iso23001.part7.TrackEncryptionBox;	 Catch:{ all -> 0x00f9 }
        r3.<init>();	 Catch:{ all -> 0x00f9 }
        r4 = r6.defaultKeyId;	 Catch:{ all -> 0x00f9 }
        if (r4 != 0) goto L_0x009d;	 Catch:{ all -> 0x00f9 }
    L_0x009b:
        r4 = 0;	 Catch:{ all -> 0x00f9 }
        goto L_0x009f;	 Catch:{ all -> 0x00f9 }
    L_0x009d:
        r4 = 8;	 Catch:{ all -> 0x00f9 }
    L_0x009f:
        r3.setDefaultIvSize(r4);	 Catch:{ all -> 0x00f9 }
        r4 = r6.defaultKeyId;	 Catch:{ all -> 0x00f9 }
        if (r4 != 0) goto L_0x00a7;	 Catch:{ all -> 0x00f9 }
    L_0x00a6:
        goto L_0x00a8;	 Catch:{ all -> 0x00f9 }
    L_0x00a7:
        r1 = 1;	 Catch:{ all -> 0x00f9 }
    L_0x00a8:
        r3.setDefaultAlgorithmId(r1);	 Catch:{ all -> 0x00f9 }
        r1 = r6.defaultKeyId;	 Catch:{ all -> 0x00f9 }
        if (r1 != 0) goto L_0x00b7;	 Catch:{ all -> 0x00f9 }
    L_0x00af:
        r1 = new java.util.UUID;	 Catch:{ all -> 0x00f9 }
        r4 = 0;	 Catch:{ all -> 0x00f9 }
        r1.<init>(r4, r4);	 Catch:{ all -> 0x00f9 }
        goto L_0x00b9;	 Catch:{ all -> 0x00f9 }
    L_0x00b7:
        r1 = r6.defaultKeyId;	 Catch:{ all -> 0x00f9 }
    L_0x00b9:
        r3.setDefault_KID(r1);	 Catch:{ all -> 0x00f9 }
        r0.addBox(r3);	 Catch:{ all -> 0x00f9 }
        r2.addBox(r0);	 Catch:{ all -> 0x00f9 }
        r0 = r6.stsd;	 Catch:{ all -> 0x00f9 }
        r0 = r0.getSampleEntry();	 Catch:{ all -> 0x00f9 }
        r0.addBox(r2);	 Catch:{ all -> 0x00f9 }
        goto L_0x00f5;	 Catch:{ all -> 0x00f9 }
    L_0x00cc:
        r0 = new java.lang.RuntimeException;	 Catch:{ all -> 0x00f9 }
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00f9 }
        r1.<init>();	 Catch:{ all -> 0x00f9 }
        r2 = "I don't know how to cenc ";	 Catch:{ all -> 0x00f9 }
        r1.append(r2);	 Catch:{ all -> 0x00f9 }
        r2 = r6.stsd;	 Catch:{ all -> 0x00f9 }
        r2 = r2.getSampleEntry();	 Catch:{ all -> 0x00f9 }
        r2 = r2.getType();	 Catch:{ all -> 0x00f9 }
        r1.append(r2);	 Catch:{ all -> 0x00f9 }
        r1 = r1.toString();	 Catch:{ all -> 0x00f9 }
        r0.<init>(r1);	 Catch:{ all -> 0x00f9 }
        throw r0;	 Catch:{ all -> 0x00f9 }
    L_0x00ed:
        r0 = new java.lang.RuntimeException;	 Catch:{ all -> 0x00f9 }
        r1 = "Dumping stsd to memory failed";	 Catch:{ all -> 0x00f9 }
        r0.<init>(r1);	 Catch:{ all -> 0x00f9 }
        throw r0;	 Catch:{ all -> 0x00f9 }
    L_0x00f5:
        r0 = r6.stsd;	 Catch:{ all -> 0x00f9 }
        monitor-exit(r6);
        return r0;
    L_0x00f9:
        r0 = move-exception;
        monitor-exit(r6);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.googlecode.mp4parser.authoring.tracks.CencEncryptingTrackImpl.getSampleDescriptionBox():com.coremedia.iso.boxes.SampleDescriptionBox");
    }

    public long[] getSampleDurations() {
        return this.source.getSampleDurations();
    }

    public long getDuration() {
        return this.source.getDuration();
    }

    public List<CompositionTimeToSample$Entry> getCompositionTimeEntries() {
        return this.source.getCompositionTimeEntries();
    }

    public long[] getSyncSamples() {
        return this.source.getSyncSamples();
    }

    public List<SampleDependencyTypeBox$Entry> getSampleDependencies() {
        return this.source.getSampleDependencies();
    }

    public TrackMetaData getTrackMetaData() {
        return this.source.getTrackMetaData();
    }

    public String getHandler() {
        return this.source.getHandler();
    }

    public List<Sample> getSamples() {
        return new CencEncryptingSampleList(this.indexToKey, this.source.getSamples(), this.cencSampleAuxiliaryData, this.encryptionAlgo);
    }

    public SubSampleInformationBox getSubsampleInformationBox() {
        return this.source.getSubsampleInformationBox();
    }

    public void close() throws IOException {
        this.source.close();
    }

    public String getName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("enc(");
        stringBuilder.append(this.source.getName());
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public List<Edit> getEdits() {
        return this.source.getEdits();
    }

    public Map<GroupEntry, long[]> getSampleGroups() {
        return this.sampleGroups;
    }
}
