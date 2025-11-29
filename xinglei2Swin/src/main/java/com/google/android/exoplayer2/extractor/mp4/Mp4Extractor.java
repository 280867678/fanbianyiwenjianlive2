package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekMap.SeekPoints;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;

public final class Mp4Extractor implements Extractor, SeekMap {
    private static final int BRAND_QUICKTIME = Util.getIntegerCodeForString("qt  ");
    public static final ExtractorsFactory FACTORY = new ExtractorsFactory() {
        public Extractor[] createExtractors() {
            return new Extractor[]{new Mp4Extractor()};
        }
    };
    public static final int FLAG_WORKAROUND_IGNORE_EDIT_LISTS = 1;
    private static final long MAXIMUM_READ_AHEAD_BYTES_STREAM = 10485760;
    private static final long RELOAD_MINIMUM_SEEK_DISTANCE = 262144;
    private static final int STATE_READING_ATOM_HEADER = 0;
    private static final int STATE_READING_ATOM_PAYLOAD = 1;
    private static final int STATE_READING_SAMPLE = 2;
    private long[][] accumulatedSampleSizes;
    private ParsableByteArray atomData;
    private final ParsableByteArray atomHeader;
    private int atomHeaderBytesRead;
    private long atomSize;
    private int atomType;
    private final ArrayDeque<Atom$ContainerAtom> containerAtoms;
    private long durationUs;
    private ExtractorOutput extractorOutput;
    private int firstVideoTrackIndex;
    private final int flags;
    private boolean isQuickTime;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private int parserState;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private int sampleTrackIndex;
    private Mp4Extractor$Mp4Track[] tracks;

    public boolean isSeekable() {
        return true;
    }

    public void release() {
    }

    public Mp4Extractor() {
        this(0);
    }

    public Mp4Extractor(int i) {
        this.flags = i;
        this.atomHeader = new ParsableByteArray(16);
        this.containerAtoms = new ArrayDeque();
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalLength = new ParsableByteArray(4);
        this.sampleTrackIndex = -1;
    }

    public boolean sniff(ExtractorInput extractorInput) throws IOException, InterruptedException {
        return Sniffer.sniffUnfragmented(extractorInput);
    }

    public void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = extractorOutput;
    }

    public void seek(long j, long j2) {
        this.containerAtoms.clear();
        this.atomHeaderBytesRead = 0;
        this.sampleTrackIndex = -1;
        this.sampleBytesWritten = 0;
        this.sampleCurrentNalBytesRemaining = 0;
        if (j == 0) {
            enterReadingAtomHeaderState();
        } else if (this.tracks != null) {
            updateSampleIndices(j2);
        }
    }

    public int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException, InterruptedException {
        while (true) {
            int i = this.parserState;
            if (i != 0) {
                if (i != 1) {
                    break;
                } else if (readAtomPayload(extractorInput, positionHolder)) {
                    return 1;
                }
            } else if (!readAtomHeader(extractorInput)) {
                return -1;
            }
        }
        if (i == 2) {
            return readSample(extractorInput, positionHolder);
        }
        throw new IllegalStateException();
    }

    public long getDurationUs() {
        return this.durationUs;
    }

    public SeekPoints getSeekPoints(long j) {
        Mp4Extractor$Mp4Track[] mp4Extractor$Mp4TrackArr = this.tracks;
        if (mp4Extractor$Mp4TrackArr.length == 0) {
            return new SeekPoints(SeekPoint.START);
        }
        long j2;
        long j3;
        long j4;
        long j5;
        int i = this.firstVideoTrackIndex;
        if (i != -1) {
            TrackSampleTable trackSampleTable = mp4Extractor$Mp4TrackArr[i].sampleTable;
            i = getSynchronizationSampleIndex(trackSampleTable, j);
            if (i == -1) {
                return new SeekPoints(SeekPoint.START);
            }
            j2 = trackSampleTable.timestampsUs[i];
            j3 = trackSampleTable.offsets[i];
            if (j2 < j && i < trackSampleTable.sampleCount - 1) {
                j = trackSampleTable.getIndexOfLaterOrEqualSynchronizationSample(j);
                if (!(j == -1 || j == i)) {
                    j4 = trackSampleTable.timestampsUs[j];
                    j = trackSampleTable.offsets[j];
                    j5 = j;
                    j = j2;
                }
            }
            j = -1;
            j4 = C.TIME_UNSET;
            j5 = j;
            j = j2;
        } else {
            j3 = Long.MAX_VALUE;
            j5 = -1;
            j4 = C.TIME_UNSET;
        }
        int i2 = 0;
        while (true) {
            Mp4Extractor$Mp4Track[] mp4Extractor$Mp4TrackArr2 = this.tracks;
            if (i2 >= mp4Extractor$Mp4TrackArr2.length) {
                break;
            }
            if (i2 != this.firstVideoTrackIndex) {
                TrackSampleTable trackSampleTable2 = mp4Extractor$Mp4TrackArr2[i2].sampleTable;
                j2 = maybeAdjustSeekOffset(trackSampleTable2, j, j3);
                if (j4 != C.TIME_UNSET) {
                    j5 = maybeAdjustSeekOffset(trackSampleTable2, j4, j5);
                }
                j3 = j2;
            }
            i2++;
        }
        SeekPoint seekPoint = new SeekPoint(j, j3);
        if (j4 == C.TIME_UNSET) {
            return new SeekPoints(seekPoint);
        }
        return new SeekPoints(seekPoint, new SeekPoint(j4, j5));
    }

    private void enterReadingAtomHeaderState() {
        this.parserState = 0;
        this.atomHeaderBytesRead = 0;
    }

    private boolean readAtomHeader(ExtractorInput extractorInput) throws IOException, InterruptedException {
        if (this.atomHeaderBytesRead == 0) {
            if (!extractorInput.readFully(this.atomHeader.data, 0, 8, true)) {
                return false;
            }
            this.atomHeaderBytesRead = 8;
            this.atomHeader.setPosition(0);
            this.atomSize = this.atomHeader.readUnsignedInt();
            this.atomType = this.atomHeader.readInt();
        }
        long j = this.atomSize;
        if (j == 1) {
            extractorInput.readFully(this.atomHeader.data, 8, 8);
            this.atomHeaderBytesRead += 8;
            this.atomSize = this.atomHeader.readUnsignedLongToLong();
        } else if (j == 0) {
            j = extractorInput.getLength();
            if (j == -1 && !this.containerAtoms.isEmpty()) {
                j = ((Atom$ContainerAtom) this.containerAtoms.peek()).endPosition;
            }
            if (j != -1) {
                this.atomSize = (j - extractorInput.getPosition()) + ((long) this.atomHeaderBytesRead);
            }
        }
        if (this.atomSize >= ((long) this.atomHeaderBytesRead)) {
            if (shouldParseContainerAtom(this.atomType)) {
                long position = (extractorInput.getPosition() + this.atomSize) - ((long) this.atomHeaderBytesRead);
                this.containerAtoms.push(new Atom$ContainerAtom(this.atomType, position));
                if (this.atomSize == ((long) this.atomHeaderBytesRead)) {
                    processAtomEnded(position);
                } else {
                    enterReadingAtomHeaderState();
                }
            } else if (shouldParseLeafAtom(this.atomType) != null) {
                Assertions.checkState(this.atomHeaderBytesRead == 8 ? true : null);
                Assertions.checkState(this.atomSize <= 2147483647L ? true : null);
                this.atomData = new ParsableByteArray((int) this.atomSize);
                System.arraycopy(this.atomHeader.data, 0, this.atomData.data, 0, 8);
                this.parserState = 1;
            } else {
                this.atomData = null;
                this.parserState = 1;
            }
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    private boolean readAtomPayload(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException, InterruptedException {
        long j = this.atomSize - ((long) this.atomHeaderBytesRead);
        long position = extractorInput.getPosition() + j;
        ParsableByteArray parsableByteArray = this.atomData;
        if (parsableByteArray != null) {
            extractorInput.readFully(parsableByteArray.data, this.atomHeaderBytesRead, (int) j);
            if (this.atomType == Atom.TYPE_ftyp) {
                this.isQuickTime = processFtypAtom(this.atomData);
            } else if (this.containerAtoms.isEmpty() == null) {
                ((Atom$ContainerAtom) this.containerAtoms.peek()).add(new Atom$LeafAtom(this.atomType, this.atomData));
            }
        } else if (j < 262144) {
            extractorInput.skipFully((int) j);
        } else {
            positionHolder.position = extractorInput.getPosition() + j;
            extractorInput = true;
            processAtomEnded(position);
            if (extractorInput != null || this.parserState == 2) {
                return false;
            }
            return true;
        }
        extractorInput = null;
        processAtomEnded(position);
        if (extractorInput != null) {
        }
        return false;
    }

    private void processAtomEnded(long j) throws ParserException {
        while (!this.containerAtoms.isEmpty() && ((Atom$ContainerAtom) this.containerAtoms.peek()).endPosition == j) {
            Atom$ContainerAtom atom$ContainerAtom = (Atom$ContainerAtom) this.containerAtoms.pop();
            if (atom$ContainerAtom.type == Atom.TYPE_moov) {
                processMoovAtom(atom$ContainerAtom);
                this.containerAtoms.clear();
                this.parserState = 2;
            } else if (!this.containerAtoms.isEmpty()) {
                ((Atom$ContainerAtom) this.containerAtoms.peek()).add(atom$ContainerAtom);
            }
        }
        if (this.parserState != 2) {
            enterReadingAtomHeaderState();
        }
    }

    private void processMoovAtom(com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r19) throws com.google.android.exoplayer2.ParserException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r18 = this;
        r0 = r18;
        r1 = r19;
        r2 = new java.util.ArrayList;
        r2.<init>();
        r3 = new com.google.android.exoplayer2.extractor.GaplessInfoHolder;
        r3.<init>();
        r4 = com.google.android.exoplayer2.extractor.mp4.Atom.TYPE_udta;
        r4 = r1.getLeafAtomOfType(r4);
        if (r4 == 0) goto L_0x0022;
    L_0x0016:
        r5 = r0.isQuickTime;
        r4 = com.google.android.exoplayer2.extractor.mp4.AtomParsers.parseUdta(r4, r5);
        if (r4 == 0) goto L_0x0023;
    L_0x001e:
        r3.setFromMetadata(r4);
        goto L_0x0023;
    L_0x0022:
        r4 = 0;
    L_0x0023:
        r5 = r0.flags;
        r6 = 1;
        r5 = r5 & r6;
        r7 = 0;
        if (r5 == 0) goto L_0x002c;
    L_0x002a:
        r5 = 1;
        goto L_0x002d;
    L_0x002c:
        r5 = 0;
    L_0x002d:
        r1 = r0.getTrackSampleTables(r1, r3, r5);	 Catch:{ AtomParsers$UnhandledEditListException -> 0x0032 }
        goto L_0x003b;
    L_0x0032:
        r3 = new com.google.android.exoplayer2.extractor.GaplessInfoHolder;
        r3.<init>();
        r1 = r0.getTrackSampleTables(r1, r3, r6);
    L_0x003b:
        r5 = r1.size();
        r11 = -1;
        r12 = -9223372036854775807; // 0x8000000000000001 float:1.4E-45 double:-4.9E-324;
    L_0x0045:
        if (r7 >= r5) goto L_0x00ab;
    L_0x0047:
        r14 = r1.get(r7);
        r14 = (com.google.android.exoplayer2.extractor.mp4.TrackSampleTable) r14;
        r15 = r14.track;
        r10 = new com.google.android.exoplayer2.extractor.mp4.Mp4Extractor$Mp4Track;
        r8 = r0.extractorOutput;
        r9 = r15.type;
        r8 = r8.track(r7, r9);
        r10.<init>(r15, r14, r8);
        r8 = r14.maximumSize;
        r8 = r8 + 30;
        r9 = r15.format;
        r8 = r9.copyWithMaxInputSize(r8);
        r9 = r15.type;
        if (r9 != r6) goto L_0x007e;
    L_0x006a:
        r9 = r3.hasGaplessInfo();
        if (r9 == 0) goto L_0x0078;
    L_0x0070:
        r9 = r3.encoderDelay;
        r6 = r3.encoderPadding;
        r8 = r8.copyWithGaplessInfo(r9, r6);
    L_0x0078:
        if (r4 == 0) goto L_0x007e;
    L_0x007a:
        r8 = r8.copyWithMetadata(r4);
    L_0x007e:
        r6 = r10.trackOutput;
        r6.format(r8);
        r8 = r15.durationUs;
        r16 = -9223372036854775807; // 0x8000000000000001 float:1.4E-45 double:-4.9E-324;
        r6 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1));
        if (r6 == 0) goto L_0x008f;
    L_0x008e:
        goto L_0x0091;
    L_0x008f:
        r8 = r14.durationUs;
    L_0x0091:
        r12 = java.lang.Math.max(r12, r8);
        r6 = r15.type;
        r8 = 2;
        if (r6 != r8) goto L_0x00a3;
    L_0x009a:
        r6 = -1;
        if (r11 != r6) goto L_0x00a4;
    L_0x009d:
        r8 = r2.size();
        r11 = r8;
        goto L_0x00a4;
    L_0x00a3:
        r6 = -1;
    L_0x00a4:
        r2.add(r10);
        r7 = r7 + 1;
        r6 = 1;
        goto L_0x0045;
    L_0x00ab:
        r0.firstVideoTrackIndex = r11;
        r0.durationUs = r12;
        r1 = r2.size();
        r1 = new com.google.android.exoplayer2.extractor.mp4.Mp4Extractor$Mp4Track[r1];
        r1 = r2.toArray(r1);
        r1 = (com.google.android.exoplayer2.extractor.mp4.Mp4Extractor$Mp4Track[]) r1;
        r0.tracks = r1;
        r1 = r0.tracks;
        r1 = calculateAccumulatedSampleSizes(r1);
        r0.accumulatedSampleSizes = r1;
        r1 = r0.extractorOutput;
        r1.endTracks();
        r1 = r0.extractorOutput;
        r1.seekMap(r0);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.Mp4Extractor.processMoovAtom(com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom):void");
    }

    private ArrayList<TrackSampleTable> getTrackSampleTables(Atom$ContainerAtom atom$ContainerAtom, GaplessInfoHolder gaplessInfoHolder, boolean z) throws ParserException {
        ArrayList<TrackSampleTable> arrayList = new ArrayList();
        for (int i = 0; i < atom$ContainerAtom.containerChildren.size(); i++) {
            Atom$ContainerAtom atom$ContainerAtom2 = (Atom$ContainerAtom) atom$ContainerAtom.containerChildren.get(i);
            if (atom$ContainerAtom2.type == Atom.TYPE_trak) {
                Track parseTrak = AtomParsers.parseTrak(atom$ContainerAtom2, atom$ContainerAtom.getLeafAtomOfType(Atom.TYPE_mvhd), C.TIME_UNSET, null, z, this.isQuickTime);
                if (parseTrak != null) {
                    TrackSampleTable parseStbl = AtomParsers.parseStbl(parseTrak, atom$ContainerAtom2.getContainerAtomOfType(Atom.TYPE_mdia).getContainerAtomOfType(Atom.TYPE_minf).getContainerAtomOfType(Atom.TYPE_stbl), gaplessInfoHolder);
                    if (parseStbl.sampleCount != 0) {
                        arrayList.add(parseStbl);
                    }
                }
            }
        }
        return arrayList;
    }

    private int readSample(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException, InterruptedException {
        long position = extractorInput.getPosition();
        if (this.sampleTrackIndex == -1) {
            this.sampleTrackIndex = getTrackIndexOfNextReadSample(position);
            if (this.sampleTrackIndex == -1) {
                return -1;
            }
        }
        Mp4Extractor$Mp4Track mp4Extractor$Mp4Track = this.tracks[this.sampleTrackIndex];
        TrackOutput trackOutput = mp4Extractor$Mp4Track.trackOutput;
        int i = mp4Extractor$Mp4Track.sampleIndex;
        TrackSampleTable trackSampleTable = mp4Extractor$Mp4Track.sampleTable;
        long j = trackSampleTable.offsets[i];
        int i2 = trackSampleTable.sizes[i];
        position = (j - position) + ((long) this.sampleBytesWritten);
        if (position >= 0) {
            if (position < 262144) {
                int i3;
                if (mp4Extractor$Mp4Track.track.sampleTransformation == 1) {
                    position += 8;
                    i2 -= 8;
                }
                extractorInput.skipFully((int) position);
                positionHolder = mp4Extractor$Mp4Track.track.nalUnitLengthFieldLength;
                if (positionHolder == null) {
                    while (true) {
                        positionHolder = this.sampleBytesWritten;
                        if (positionHolder >= i2) {
                            break;
                        }
                        positionHolder = trackOutput.sampleData(extractorInput, i2 - positionHolder, false);
                        this.sampleBytesWritten += positionHolder;
                        this.sampleCurrentNalBytesRemaining -= positionHolder;
                    }
                } else {
                    byte[] bArr = this.nalLength.data;
                    bArr[0] = (byte) 0;
                    bArr[1] = (byte) 0;
                    bArr[2] = (byte) 0;
                    int i4 = 4 - positionHolder;
                    while (this.sampleBytesWritten < i2) {
                        i3 = this.sampleCurrentNalBytesRemaining;
                        if (i3 == 0) {
                            extractorInput.readFully(this.nalLength.data, i4, positionHolder);
                            this.nalLength.setPosition(0);
                            this.sampleCurrentNalBytesRemaining = this.nalLength.readUnsignedIntToInt();
                            this.nalStartCode.setPosition(0);
                            trackOutput.sampleData(this.nalStartCode, 4);
                            this.sampleBytesWritten += 4;
                            i2 += i4;
                        } else {
                            i3 = trackOutput.sampleData(extractorInput, i3, false);
                            this.sampleBytesWritten += i3;
                            this.sampleCurrentNalBytesRemaining -= i3;
                        }
                    }
                }
                i3 = i2;
                extractorInput = mp4Extractor$Mp4Track.sampleTable;
                trackOutput.sampleMetadata(extractorInput.timestampsUs[i], extractorInput.flags[i], i3, 0, null);
                mp4Extractor$Mp4Track.sampleIndex += 1;
                this.sampleTrackIndex = -1;
                this.sampleBytesWritten = 0;
                this.sampleCurrentNalBytesRemaining = 0;
                return 0;
            }
        }
        positionHolder.position = j;
        return 1;
    }

    private int getTrackIndexOfNextReadSample(long j) {
        Mp4Extractor mp4Extractor = this;
        int i = 0;
        long j2 = Long.MAX_VALUE;
        Object obj = 1;
        long j3 = Long.MAX_VALUE;
        int i2 = -1;
        int i3 = -1;
        Object obj2 = 1;
        long j4 = Long.MAX_VALUE;
        while (true) {
            Mp4Extractor$Mp4Track[] mp4Extractor$Mp4TrackArr = mp4Extractor.tracks;
            if (i >= mp4Extractor$Mp4TrackArr.length) {
                break;
            }
            Mp4Extractor$Mp4Track mp4Extractor$Mp4Track = mp4Extractor$Mp4TrackArr[i];
            int i4 = mp4Extractor$Mp4Track.sampleIndex;
            TrackSampleTable trackSampleTable = mp4Extractor$Mp4Track.sampleTable;
            if (i4 != trackSampleTable.sampleCount) {
                Object obj3;
                long j5 = trackSampleTable.offsets[i4];
                long j6 = mp4Extractor.accumulatedSampleSizes[i][i4];
                j5 -= j;
                if (j5 >= 0) {
                    if (j5 < 262144) {
                        obj3 = null;
                        if ((obj3 == null && r13 != null) || (obj3 == r13 && j5 < r14)) {
                            obj2 = obj3;
                            i3 = i;
                            j4 = j5;
                            j3 = j6;
                        }
                        if (j6 < j2) {
                            obj = obj3;
                            i2 = i;
                            j2 = j6;
                        }
                    }
                }
                obj3 = 1;
                obj2 = obj3;
                i3 = i;
                j4 = j5;
                j3 = j6;
                if (j6 < j2) {
                    obj = obj3;
                    i2 = i;
                    j2 = j6;
                }
            }
            i++;
        }
        return (j2 == Long.MAX_VALUE || obj == null || j3 < j2 + 10485760) ? i3 : i2;
    }

    private void updateSampleIndices(long j) {
        for (Mp4Extractor$Mp4Track mp4Extractor$Mp4Track : this.tracks) {
            TrackSampleTable trackSampleTable = mp4Extractor$Mp4Track.sampleTable;
            int indexOfEarlierOrEqualSynchronizationSample = trackSampleTable.getIndexOfEarlierOrEqualSynchronizationSample(j);
            if (indexOfEarlierOrEqualSynchronizationSample == -1) {
                indexOfEarlierOrEqualSynchronizationSample = trackSampleTable.getIndexOfLaterOrEqualSynchronizationSample(j);
            }
            mp4Extractor$Mp4Track.sampleIndex = indexOfEarlierOrEqualSynchronizationSample;
        }
    }

    private static long[][] calculateAccumulatedSampleSizes(Mp4Extractor$Mp4Track[] mp4Extractor$Mp4TrackArr) {
        int i;
        long[][] jArr = new long[mp4Extractor$Mp4TrackArr.length][];
        int[] iArr = new int[mp4Extractor$Mp4TrackArr.length];
        long[] jArr2 = new long[mp4Extractor$Mp4TrackArr.length];
        boolean[] zArr = new boolean[mp4Extractor$Mp4TrackArr.length];
        for (i = 0; i < mp4Extractor$Mp4TrackArr.length; i++) {
            jArr[i] = new long[mp4Extractor$Mp4TrackArr[i].sampleTable.sampleCount];
            jArr2[i] = mp4Extractor$Mp4TrackArr[i].sampleTable.timestampsUs[0];
        }
        long j = 0;
        i = 0;
        while (i < mp4Extractor$Mp4TrackArr.length) {
            int i2 = -1;
            long j2 = Long.MAX_VALUE;
            int i3 = 0;
            while (i3 < mp4Extractor$Mp4TrackArr.length) {
                if (!zArr[i3] && jArr2[i3] <= r11) {
                    j2 = jArr2[i3];
                    i2 = i3;
                }
                i3++;
            }
            i3 = iArr[i2];
            jArr[i2][i3] = j;
            j += (long) mp4Extractor$Mp4TrackArr[i2].sampleTable.sizes[i3];
            i3++;
            iArr[i2] = i3;
            if (i3 < jArr[i2].length) {
                jArr2[i2] = mp4Extractor$Mp4TrackArr[i2].sampleTable.timestampsUs[i3];
            } else {
                zArr[i2] = true;
                i++;
            }
        }
        return jArr;
    }

    private static long maybeAdjustSeekOffset(TrackSampleTable trackSampleTable, long j, long j2) {
        j = getSynchronizationSampleIndex(trackSampleTable, j);
        if (j == -1) {
            return j2;
        }
        return Math.min(trackSampleTable.offsets[j], j2);
    }

    private static int getSynchronizationSampleIndex(TrackSampleTable trackSampleTable, long j) {
        int indexOfEarlierOrEqualSynchronizationSample = trackSampleTable.getIndexOfEarlierOrEqualSynchronizationSample(j);
        return indexOfEarlierOrEqualSynchronizationSample == -1 ? trackSampleTable.getIndexOfLaterOrEqualSynchronizationSample(j) : indexOfEarlierOrEqualSynchronizationSample;
    }

    private static boolean processFtypAtom(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        if (parsableByteArray.readInt() == BRAND_QUICKTIME) {
            return true;
        }
        parsableByteArray.skipBytes(4);
        while (parsableByteArray.bytesLeft() > 0) {
            if (parsableByteArray.readInt() == BRAND_QUICKTIME) {
                return true;
            }
        }
        return null;
    }

    private static boolean shouldParseLeafAtom(int i) {
        if (!(i == Atom.TYPE_mdhd || i == Atom.TYPE_mvhd || i == Atom.TYPE_hdlr || i == Atom.TYPE_stsd || i == Atom.TYPE_stts || i == Atom.TYPE_stss || i == Atom.TYPE_ctts || i == Atom.TYPE_elst || i == Atom.TYPE_stsc || i == Atom.TYPE_stsz || i == Atom.TYPE_stz2 || i == Atom.TYPE_stco || i == Atom.TYPE_co64 || i == Atom.TYPE_tkhd || i == Atom.TYPE_ftyp)) {
            if (i != Atom.TYPE_udta) {
                return false;
            }
        }
        return true;
    }

    private static boolean shouldParseContainerAtom(int i) {
        if (!(i == Atom.TYPE_moov || i == Atom.TYPE_trak || i == Atom.TYPE_mdia || i == Atom.TYPE_minf || i == Atom.TYPE_stbl)) {
            if (i != Atom.TYPE_edts) {
                return false;
            }
        }
        return true;
    }
}
