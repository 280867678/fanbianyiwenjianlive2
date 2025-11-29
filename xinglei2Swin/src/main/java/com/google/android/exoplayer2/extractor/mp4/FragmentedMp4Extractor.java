package com.google.android.exoplayer2.extractor.mp4;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmInitData.SchemeData;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekMap$Unseekable;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.TrackOutput.CryptoData;
import com.google.android.exoplayer2.text.cea.CeaUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.CencSampleEncryptionInformationGroupEntry;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public final class FragmentedMp4Extractor implements Extractor {
    private static final Format EMSG_FORMAT = Format.createSampleFormat(null, MimeTypes.APPLICATION_EMSG, Long.MAX_VALUE);
    public static final ExtractorsFactory FACTORY = new ExtractorsFactory() {
        public Extractor[] createExtractors() {
            return new Extractor[]{new FragmentedMp4Extractor()};
        }
    };
    public static final int FLAG_ENABLE_EMSG_TRACK = 4;
    private static final int FLAG_SIDELOADED = 8;
    public static final int FLAG_WORKAROUND_EVERY_VIDEO_FRAME_IS_SYNC_FRAME = 1;
    public static final int FLAG_WORKAROUND_IGNORE_EDIT_LISTS = 16;
    public static final int FLAG_WORKAROUND_IGNORE_TFDT_BOX = 2;
    private static final byte[] PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE = new byte[]{(byte) -94, (byte) 57, (byte) 79, (byte) 82, (byte) 90, (byte) -101, (byte) 79, (byte) 20, (byte) -94, (byte) 68, (byte) 108, (byte) 66, (byte) 124, (byte) 100, (byte) -115, (byte) -12};
    private static final int SAMPLE_GROUP_TYPE_seig = Util.getIntegerCodeForString(CencSampleEncryptionInformationGroupEntry.TYPE);
    private static final int STATE_READING_ATOM_HEADER = 0;
    private static final int STATE_READING_ATOM_PAYLOAD = 1;
    private static final int STATE_READING_ENCRYPTION_DATA = 2;
    private static final int STATE_READING_SAMPLE_CONTINUE = 4;
    private static final int STATE_READING_SAMPLE_START = 3;
    private static final String TAG = "FragmentedMp4Extractor";
    @Nullable
    private final TrackOutput additionalEmsgTrackOutput;
    private ParsableByteArray atomData;
    private final ParsableByteArray atomHeader;
    private int atomHeaderBytesRead;
    private long atomSize;
    private int atomType;
    private TrackOutput[] cea608TrackOutputs;
    private final List<Format> closedCaptionFormats;
    private final ArrayDeque<Atom$ContainerAtom> containerAtoms;
    private FragmentedMp4Extractor$TrackBundle currentTrackBundle;
    private long durationUs;
    private TrackOutput[] emsgTrackOutputs;
    private long endOfMdatPosition;
    private final byte[] extendedTypeScratch;
    private ExtractorOutput extractorOutput;
    private final int flags;
    private boolean haveOutputSeekMap;
    private final ParsableByteArray nalBuffer;
    private final ParsableByteArray nalPrefix;
    private final ParsableByteArray nalStartCode;
    private int parserState;
    private int pendingMetadataSampleBytes;
    private final ArrayDeque<FragmentedMp4Extractor$MetadataSampleInfo> pendingMetadataSampleInfos;
    private long pendingSeekTimeUs;
    private boolean processSeiNalUnitPayload;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private int sampleSize;
    private long segmentIndexEarliestPresentationTimeUs;
    @Nullable
    private final DrmInitData sideloadedDrmInitData;
    @Nullable
    private final Track sideloadedTrack;
    @Nullable
    private final TimestampAdjuster timestampAdjuster;
    private final SparseArray<FragmentedMp4Extractor$TrackBundle> trackBundles;

    public void release() {
    }

    public FragmentedMp4Extractor() {
        this(0);
    }

    public FragmentedMp4Extractor(int i) {
        this(i, null);
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster timestampAdjuster) {
        this(i, timestampAdjuster, null, null);
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster timestampAdjuster, @Nullable Track track, @Nullable DrmInitData drmInitData) {
        this(i, timestampAdjuster, track, drmInitData, Collections.emptyList());
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster timestampAdjuster, @Nullable Track track, @Nullable DrmInitData drmInitData, List<Format> list) {
        this(i, timestampAdjuster, track, drmInitData, list, null);
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster timestampAdjuster, @Nullable Track track, @Nullable DrmInitData drmInitData, List<Format> list, @Nullable TrackOutput trackOutput) {
        this.flags = i | (track != null ? 8 : 0);
        this.timestampAdjuster = timestampAdjuster;
        this.sideloadedTrack = track;
        this.sideloadedDrmInitData = drmInitData;
        this.closedCaptionFormats = Collections.unmodifiableList(list);
        this.additionalEmsgTrackOutput = trackOutput;
        this.atomHeader = new ParsableByteArray(16);
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalPrefix = new ParsableByteArray(5);
        this.nalBuffer = new ParsableByteArray();
        this.extendedTypeScratch = new byte[16];
        this.containerAtoms = new ArrayDeque();
        this.pendingMetadataSampleInfos = new ArrayDeque();
        this.trackBundles = new SparseArray();
        this.durationUs = C.TIME_UNSET;
        this.pendingSeekTimeUs = C.TIME_UNSET;
        this.segmentIndexEarliestPresentationTimeUs = C.TIME_UNSET;
        enterReadingAtomHeaderState();
    }

    public boolean sniff(ExtractorInput extractorInput) throws IOException, InterruptedException {
        return Sniffer.sniffFragmented(extractorInput);
    }

    public void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = extractorOutput;
        Track track = this.sideloadedTrack;
        if (track != null) {
            FragmentedMp4Extractor$TrackBundle fragmentedMp4Extractor$TrackBundle = new FragmentedMp4Extractor$TrackBundle(extractorOutput.track(0, track.type));
            fragmentedMp4Extractor$TrackBundle.init(this.sideloadedTrack, new DefaultSampleValues(0, 0, 0, 0));
            this.trackBundles.put(0, fragmentedMp4Extractor$TrackBundle);
            maybeInitExtraTracks();
            this.extractorOutput.endTracks();
        }
    }

    public void seek(long j, long j2) {
        j = this.trackBundles.size();
        for (int i = 0; i < j; i++) {
            ((FragmentedMp4Extractor$TrackBundle) this.trackBundles.valueAt(i)).reset();
        }
        this.pendingMetadataSampleInfos.clear();
        this.pendingMetadataSampleBytes = 0;
        this.pendingSeekTimeUs = j2;
        this.containerAtoms.clear();
        enterReadingAtomHeaderState();
    }

    public int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException, InterruptedException {
        while (true) {
            positionHolder = this.parserState;
            if (positionHolder != null) {
                if (positionHolder == 1) {
                    readAtomPayload(extractorInput);
                } else if (positionHolder == 2) {
                    readEncryptionData(extractorInput);
                } else if (readSample(extractorInput) != null) {
                    return null;
                }
            } else if (readAtomHeader(extractorInput) == null) {
                return -1;
            }
        }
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
            int size;
            j = extractorInput.getPosition() - ((long) this.atomHeaderBytesRead);
            if (this.atomType == Atom.TYPE_moof) {
                size = this.trackBundles.size();
                for (int i = 0; i < size; i++) {
                    TrackFragment trackFragment = ((FragmentedMp4Extractor$TrackBundle) this.trackBundles.valueAt(i)).fragment;
                    trackFragment.atomPosition = j;
                    trackFragment.auxiliaryDataPosition = j;
                    trackFragment.dataPosition = j;
                }
            }
            size = this.atomType;
            if (size == Atom.TYPE_mdat) {
                this.currentTrackBundle = null;
                this.endOfMdatPosition = this.atomSize + j;
                if (this.haveOutputSeekMap == null) {
                    this.extractorOutput.seekMap(new SeekMap$Unseekable(this.durationUs, j));
                    this.haveOutputSeekMap = true;
                }
                this.parserState = 2;
                return true;
            }
            if (shouldParseContainerAtom(size)) {
                long position = (extractorInput.getPosition() + this.atomSize) - 8;
                this.containerAtoms.push(new Atom$ContainerAtom(this.atomType, position));
                if (this.atomSize == ((long) this.atomHeaderBytesRead)) {
                    processAtomEnded(position);
                } else {
                    enterReadingAtomHeaderState();
                }
            } else if (shouldParseLeafAtom(this.atomType) != null) {
                if (this.atomHeaderBytesRead == 8) {
                    long j2 = this.atomSize;
                    if (j2 <= 2147483647L) {
                        this.atomData = new ParsableByteArray((int) j2);
                        System.arraycopy(this.atomHeader.data, 0, this.atomData.data, 0, 8);
                        this.parserState = 1;
                    } else {
                        throw new ParserException("Leaf atom with length > 2147483647 (unsupported).");
                    }
                }
                throw new ParserException("Leaf atom defines extended atom size (unsupported).");
            } else if (this.atomSize <= 2147483647L) {
                this.atomData = null;
                this.parserState = 1;
            } else {
                throw new ParserException("Skipping atom with length > 2147483647 (unsupported).");
            }
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    private void readAtomPayload(ExtractorInput extractorInput) throws IOException, InterruptedException {
        int i = ((int) this.atomSize) - this.atomHeaderBytesRead;
        ParsableByteArray parsableByteArray = this.atomData;
        if (parsableByteArray != null) {
            extractorInput.readFully(parsableByteArray.data, 8, i);
            onLeafAtomRead(new Atom$LeafAtom(this.atomType, this.atomData), extractorInput.getPosition());
        } else {
            extractorInput.skipFully(i);
        }
        processAtomEnded(extractorInput.getPosition());
    }

    private void processAtomEnded(long j) throws ParserException {
        while (!this.containerAtoms.isEmpty() && ((Atom$ContainerAtom) this.containerAtoms.peek()).endPosition == j) {
            onContainerAtomRead((Atom$ContainerAtom) this.containerAtoms.pop());
        }
        enterReadingAtomHeaderState();
    }

    private void onLeafAtomRead(Atom$LeafAtom atom$LeafAtom, long j) throws ParserException {
        if (this.containerAtoms.isEmpty()) {
            int i = atom$LeafAtom.type;
            if (i == Atom.TYPE_sidx) {
                atom$LeafAtom = parseSidx(atom$LeafAtom.data, j);
                this.segmentIndexEarliestPresentationTimeUs = ((Long) atom$LeafAtom.first).longValue();
                this.extractorOutput.seekMap((SeekMap) atom$LeafAtom.second);
                this.haveOutputSeekMap = true;
                return;
            } else if (i == Atom.TYPE_emsg) {
                onEmsgLeafAtomRead(atom$LeafAtom.data);
                return;
            } else {
                return;
            }
        }
        ((Atom$ContainerAtom) this.containerAtoms.peek()).add(atom$LeafAtom);
    }

    private void onContainerAtomRead(Atom$ContainerAtom atom$ContainerAtom) throws ParserException {
        int i = atom$ContainerAtom.type;
        if (i == Atom.TYPE_moov) {
            onMoovContainerAtomRead(atom$ContainerAtom);
        } else if (i == Atom.TYPE_moof) {
            onMoofContainerAtomRead(atom$ContainerAtom);
        } else if (!this.containerAtoms.isEmpty()) {
            ((Atom$ContainerAtom) this.containerAtoms.peek()).add(atom$ContainerAtom);
        }
    }

    private void onMoovContainerAtomRead(Atom$ContainerAtom atom$ContainerAtom) throws ParserException {
        Atom$ContainerAtom atom$ContainerAtom2 = atom$ContainerAtom;
        boolean z = true;
        int i = 0;
        Assertions.checkState(this.sideloadedTrack == null, "Unexpected moov box.");
        DrmInitData drmInitData = r0.sideloadedDrmInitData;
        if (drmInitData == null) {
            drmInitData = getDrmInitDataFromAtoms(atom$ContainerAtom2.leafChildren);
        }
        Atom$ContainerAtom containerAtomOfType = atom$ContainerAtom2.getContainerAtomOfType(Atom.TYPE_mvex);
        SparseArray sparseArray = new SparseArray();
        int size = containerAtomOfType.leafChildren.size();
        long j = C.TIME_UNSET;
        for (int i2 = 0; i2 < size; i2++) {
            Atom$LeafAtom atom$LeafAtom = (Atom$LeafAtom) containerAtomOfType.leafChildren.get(i2);
            int i3 = atom$LeafAtom.type;
            if (i3 == Atom.TYPE_trex) {
                Pair parseTrex = parseTrex(atom$LeafAtom.data);
                sparseArray.put(((Integer) parseTrex.first).intValue(), parseTrex.second);
            } else if (i3 == Atom.TYPE_mehd) {
                j = parseMehd(atom$LeafAtom.data);
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = atom$ContainerAtom2.containerChildren.size();
        int i4 = 0;
        while (i4 < size2) {
            int i5;
            int i6;
            containerAtomOfType = (Atom$ContainerAtom) atom$ContainerAtom2.containerChildren.get(i4);
            if (containerAtomOfType.type == Atom.TYPE_trak) {
                i5 = i4;
                i6 = size2;
                Track parseTrak = AtomParsers.parseTrak(containerAtomOfType, atom$ContainerAtom2.getLeafAtomOfType(Atom.TYPE_mvhd), j, drmInitData, (r0.flags & 16) != 0, false);
                if (parseTrak != null) {
                    sparseArray2.put(parseTrak.id, parseTrak);
                }
            } else {
                i5 = i4;
                i6 = size2;
            }
            i4 = i5 + 1;
            size2 = i6;
        }
        int size3 = sparseArray2.size();
        if (r0.trackBundles.size() == 0) {
            while (i < size3) {
                Track track = (Track) sparseArray2.valueAt(i);
                FragmentedMp4Extractor$TrackBundle fragmentedMp4Extractor$TrackBundle = new FragmentedMp4Extractor$TrackBundle(r0.extractorOutput.track(i, track.type));
                fragmentedMp4Extractor$TrackBundle.init(track, getDefaultSampleValues(sparseArray, track.id));
                r0.trackBundles.put(track.id, fragmentedMp4Extractor$TrackBundle);
                r0.durationUs = Math.max(r0.durationUs, track.durationUs);
                i++;
            }
            maybeInitExtraTracks();
            r0.extractorOutput.endTracks();
            return;
        }
        if (r0.trackBundles.size() != size3) {
            z = false;
        }
        Assertions.checkState(z);
        while (i < size3) {
            track = (Track) sparseArray2.valueAt(i);
            ((FragmentedMp4Extractor$TrackBundle) r0.trackBundles.get(track.id)).init(track, getDefaultSampleValues(sparseArray, track.id));
            i++;
        }
    }

    private DefaultSampleValues getDefaultSampleValues(SparseArray<DefaultSampleValues> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return (DefaultSampleValues) sparseArray.valueAt(0);
        }
        return (DefaultSampleValues) Assertions.checkNotNull(sparseArray.get(i));
    }

    private void onMoofContainerAtomRead(Atom$ContainerAtom atom$ContainerAtom) throws ParserException {
        parseMoof(atom$ContainerAtom, this.trackBundles, this.flags, this.extendedTypeScratch);
        if (this.sideloadedDrmInitData != null) {
            atom$ContainerAtom = null;
        } else {
            atom$ContainerAtom = getDrmInitDataFromAtoms(atom$ContainerAtom.leafChildren);
        }
        if (atom$ContainerAtom != null) {
            int size = this.trackBundles.size();
            for (int i = 0; i < size; i++) {
                ((FragmentedMp4Extractor$TrackBundle) this.trackBundles.valueAt(i)).updateDrmInitData(atom$ContainerAtom);
            }
        }
        if (this.pendingSeekTimeUs != C.TIME_UNSET) {
            atom$ContainerAtom = this.trackBundles.size();
            for (int i2 = 0; i2 < atom$ContainerAtom; i2++) {
                ((FragmentedMp4Extractor$TrackBundle) this.trackBundles.valueAt(i2)).seek(this.pendingSeekTimeUs);
            }
            this.pendingSeekTimeUs = C.TIME_UNSET;
        }
    }

    private void maybeInitExtraTracks() {
        TrackOutput trackOutput;
        int i = 0;
        if (this.emsgTrackOutputs == null) {
            int i2;
            this.emsgTrackOutputs = new TrackOutput[2];
            trackOutput = this.additionalEmsgTrackOutput;
            if (trackOutput != null) {
                this.emsgTrackOutputs[0] = trackOutput;
                i2 = 1;
            } else {
                i2 = 0;
            }
            if ((this.flags & 4) != 0) {
                int i3 = i2 + 1;
                this.emsgTrackOutputs[i2] = this.extractorOutput.track(this.trackBundles.size(), 4);
                i2 = i3;
            }
            this.emsgTrackOutputs = (TrackOutput[]) Arrays.copyOf(this.emsgTrackOutputs, i2);
            for (TrackOutput format : this.emsgTrackOutputs) {
                format.format(EMSG_FORMAT);
            }
        }
        if (this.cea608TrackOutputs == null) {
            this.cea608TrackOutputs = new TrackOutput[this.closedCaptionFormats.size()];
            while (i < this.cea608TrackOutputs.length) {
                trackOutput = this.extractorOutput.track((this.trackBundles.size() + 1) + i, 3);
                trackOutput.format((Format) this.closedCaptionFormats.get(i));
                this.cea608TrackOutputs[i] = trackOutput;
                i++;
            }
        }
    }

    private void onEmsgLeafAtomRead(ParsableByteArray parsableByteArray) {
        TrackOutput[] trackOutputArr = this.emsgTrackOutputs;
        if (trackOutputArr == null) {
            return;
        }
        if (trackOutputArr.length != 0) {
            parsableByteArray.setPosition(12);
            int bytesLeft = parsableByteArray.bytesLeft();
            parsableByteArray.readNullTerminatedString();
            parsableByteArray.readNullTerminatedString();
            long scaleLargeTimestamp = Util.scaleLargeTimestamp(parsableByteArray.readUnsignedInt(), 1000000, parsableByteArray.readUnsignedInt());
            for (TrackOutput trackOutput : this.emsgTrackOutputs) {
                parsableByteArray.setPosition(12);
                trackOutput.sampleData(parsableByteArray, bytesLeft);
            }
            if (this.segmentIndexEarliestPresentationTimeUs != C.TIME_UNSET) {
                for (TrackOutput sampleMetadata : this.emsgTrackOutputs) {
                    sampleMetadata.sampleMetadata(this.segmentIndexEarliestPresentationTimeUs + scaleLargeTimestamp, 1, bytesLeft, 0, null);
                }
                return;
            }
            this.pendingMetadataSampleInfos.addLast(new FragmentedMp4Extractor$MetadataSampleInfo(scaleLargeTimestamp, bytesLeft));
            this.pendingMetadataSampleBytes += bytesLeft;
        }
    }

    private static Pair<Integer, DefaultSampleValues> parseTrex(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(12);
        return Pair.create(Integer.valueOf(parsableByteArray.readInt()), new DefaultSampleValues(parsableByteArray.readUnsignedIntToInt() - 1, parsableByteArray.readUnsignedIntToInt(), parsableByteArray.readUnsignedIntToInt(), parsableByteArray.readInt()));
    }

    private static long parseMehd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        return Atom.parseFullAtomVersion(parsableByteArray.readInt()) == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
    }

    private static void parseMoof(Atom$ContainerAtom atom$ContainerAtom, SparseArray<FragmentedMp4Extractor$TrackBundle> sparseArray, int i, byte[] bArr) throws ParserException {
        int size = atom$ContainerAtom.containerChildren.size();
        for (int i2 = 0; i2 < size; i2++) {
            Atom$ContainerAtom atom$ContainerAtom2 = (Atom$ContainerAtom) atom$ContainerAtom.containerChildren.get(i2);
            if (atom$ContainerAtom2.type == Atom.TYPE_traf) {
                parseTraf(atom$ContainerAtom2, sparseArray, i, bArr);
            }
        }
    }

    private static void parseTraf(Atom$ContainerAtom atom$ContainerAtom, SparseArray<FragmentedMp4Extractor$TrackBundle> sparseArray, int i, byte[] bArr) throws ParserException {
        sparseArray = parseTfhd(atom$ContainerAtom.getLeafAtomOfType(Atom.TYPE_tfhd).data, sparseArray);
        if (sparseArray != null) {
            TrackFragment trackFragment = sparseArray.fragment;
            long j = trackFragment.nextFragmentDecodeTime;
            sparseArray.reset();
            if (atom$ContainerAtom.getLeafAtomOfType(Atom.TYPE_tfdt) != null && (i & 2) == 0) {
                j = parseTfdt(atom$ContainerAtom.getLeafAtomOfType(Atom.TYPE_tfdt).data);
            }
            parseTruns(atom$ContainerAtom, sparseArray, j, i);
            sparseArray = sparseArray.track.getSampleDescriptionEncryptionBox(trackFragment.header.sampleDescriptionIndex);
            i = atom$ContainerAtom.getLeafAtomOfType(Atom.TYPE_saiz);
            if (i != 0) {
                parseSaiz(sparseArray, i.data, trackFragment);
            }
            i = atom$ContainerAtom.getLeafAtomOfType(Atom.TYPE_saio);
            if (i != 0) {
                parseSaio(i.data, trackFragment);
            }
            i = atom$ContainerAtom.getLeafAtomOfType(Atom.TYPE_senc);
            if (i != 0) {
                parseSenc(i.data, trackFragment);
            }
            i = atom$ContainerAtom.getLeafAtomOfType(Atom.TYPE_sbgp);
            Atom$LeafAtom leafAtomOfType = atom$ContainerAtom.getLeafAtomOfType(Atom.TYPE_sgpd);
            if (!(i == 0 || leafAtomOfType == null)) {
                parseSgpd(i.data, leafAtomOfType.data, sparseArray != null ? sparseArray.schemeType : null, trackFragment);
            }
            sparseArray = atom$ContainerAtom.leafChildren.size();
            for (i = 0; i < sparseArray; i++) {
                leafAtomOfType = (Atom$LeafAtom) atom$ContainerAtom.leafChildren.get(i);
                if (leafAtomOfType.type == Atom.TYPE_uuid) {
                    parseUuid(leafAtomOfType.data, trackFragment, bArr);
                }
            }
        }
    }

    private static void parseTruns(Atom$ContainerAtom atom$ContainerAtom, FragmentedMp4Extractor$TrackBundle fragmentedMp4Extractor$TrackBundle, long j, int i) {
        atom$ContainerAtom = atom$ContainerAtom.leafChildren;
        int size = atom$ContainerAtom.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            Atom$LeafAtom atom$LeafAtom = (Atom$LeafAtom) atom$ContainerAtom.get(i5);
            if (atom$LeafAtom.type == Atom.TYPE_trun) {
                ParsableByteArray parsableByteArray = atom$LeafAtom.data;
                parsableByteArray.setPosition(12);
                int readUnsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
                if (readUnsignedIntToInt > 0) {
                    i4 += readUnsignedIntToInt;
                    i3++;
                }
            }
        }
        fragmentedMp4Extractor$TrackBundle.currentTrackRunIndex = 0;
        fragmentedMp4Extractor$TrackBundle.currentSampleInTrackRun = 0;
        fragmentedMp4Extractor$TrackBundle.currentSampleIndex = 0;
        fragmentedMp4Extractor$TrackBundle.fragment.initTables(i3, i4);
        i3 = 0;
        int i6 = 0;
        while (i2 < size) {
            Atom$LeafAtom atom$LeafAtom2 = (Atom$LeafAtom) atom$ContainerAtom.get(i2);
            if (atom$LeafAtom2.type == Atom.TYPE_trun) {
                int i7 = i3 + 1;
                i6 = parseTrun(fragmentedMp4Extractor$TrackBundle, i3, j, i, atom$LeafAtom2.data, i6);
                i3 = i7;
            }
            i2++;
        }
    }

    private static void parseSaiz(TrackEncryptionBox trackEncryptionBox, ParsableByteArray parsableByteArray, TrackFragment trackFragment) throws ParserException {
        trackEncryptionBox = trackEncryptionBox.initializationVectorSize;
        parsableByteArray.setPosition(8);
        boolean z = true;
        if ((Atom.parseFullAtomFlags(parsableByteArray.readInt()) & 1) == 1) {
            parsableByteArray.skipBytes(8);
        }
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        int readUnsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        if (readUnsignedIntToInt == trackFragment.sampleCount) {
            int i;
            if (readUnsignedByte == 0) {
                boolean[] zArr = trackFragment.sampleHasSubsampleEncryptionTable;
                i = 0;
                for (int i2 = 0; i2 < readUnsignedIntToInt; i2++) {
                    int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
                    i += readUnsignedByte2;
                    zArr[i2] = readUnsignedByte2 > trackEncryptionBox;
                }
            } else {
                if (readUnsignedByte <= trackEncryptionBox) {
                    z = false;
                }
                i = (readUnsignedByte * readUnsignedIntToInt) + 0;
                Arrays.fill(trackFragment.sampleHasSubsampleEncryptionTable, 0, readUnsignedIntToInt, z);
            }
            trackFragment.initEncryptionData(i);
            return;
        }
        parsableByteArray = new StringBuilder();
        parsableByteArray.append("Length mismatch: ");
        parsableByteArray.append(readUnsignedIntToInt);
        parsableByteArray.append(", ");
        parsableByteArray.append(trackFragment.sampleCount);
        throw new ParserException(parsableByteArray.toString());
    }

    private static void parseSaio(ParsableByteArray parsableByteArray, TrackFragment trackFragment) throws ParserException {
        parsableByteArray.setPosition(8);
        int readInt = parsableByteArray.readInt();
        if ((Atom.parseFullAtomFlags(readInt) & 1) == 1) {
            parsableByteArray.skipBytes(8);
        }
        int readUnsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        if (readUnsignedIntToInt == 1) {
            long readUnsignedInt;
            readUnsignedIntToInt = Atom.parseFullAtomVersion(readInt);
            long j = trackFragment.auxiliaryDataPosition;
            if (readUnsignedIntToInt == 0) {
                readUnsignedInt = parsableByteArray.readUnsignedInt();
            } else {
                readUnsignedInt = parsableByteArray.readUnsignedLongToLong();
            }
            trackFragment.auxiliaryDataPosition = j + readUnsignedInt;
            return;
        }
        trackFragment = new StringBuilder();
        trackFragment.append("Unexpected saio entry count: ");
        trackFragment.append(readUnsignedIntToInt);
        throw new ParserException(trackFragment.toString());
    }

    private static FragmentedMp4Extractor$TrackBundle parseTfhd(ParsableByteArray parsableByteArray, SparseArray<FragmentedMp4Extractor$TrackBundle> sparseArray) {
        parsableByteArray.setPosition(8);
        int parseFullAtomFlags = Atom.parseFullAtomFlags(parsableByteArray.readInt());
        sparseArray = getTrackBundle(sparseArray, parsableByteArray.readInt());
        if (sparseArray == null) {
            return null;
        }
        if ((parseFullAtomFlags & 1) != 0) {
            long readUnsignedLongToLong = parsableByteArray.readUnsignedLongToLong();
            TrackFragment trackFragment = sparseArray.fragment;
            trackFragment.dataPosition = readUnsignedLongToLong;
            trackFragment.auxiliaryDataPosition = readUnsignedLongToLong;
        }
        DefaultSampleValues defaultSampleValues = sparseArray.defaultSampleValues;
        sparseArray.fragment.header = new DefaultSampleValues((parseFullAtomFlags & 2) != 0 ? parsableByteArray.readUnsignedIntToInt() - 1 : defaultSampleValues.sampleDescriptionIndex, (parseFullAtomFlags & 8) != 0 ? parsableByteArray.readUnsignedIntToInt() : defaultSampleValues.duration, (parseFullAtomFlags & 16) != 0 ? parsableByteArray.readUnsignedIntToInt() : defaultSampleValues.size, (parseFullAtomFlags & 32) != 0 ? parsableByteArray.readUnsignedIntToInt() : defaultSampleValues.flags);
        return sparseArray;
    }

    @Nullable
    private static FragmentedMp4Extractor$TrackBundle getTrackBundle(SparseArray<FragmentedMp4Extractor$TrackBundle> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return (FragmentedMp4Extractor$TrackBundle) sparseArray.valueAt(0);
        }
        return (FragmentedMp4Extractor$TrackBundle) sparseArray.get(i);
    }

    private static long parseTfdt(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        return Atom.parseFullAtomVersion(parsableByteArray.readInt()) == 1 ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
    }

    private static int parseTrun(FragmentedMp4Extractor$TrackBundle fragmentedMp4Extractor$TrackBundle, int i, long j, int i2, ParsableByteArray parsableByteArray, int i3) {
        FragmentedMp4Extractor$TrackBundle fragmentedMp4Extractor$TrackBundle2 = fragmentedMp4Extractor$TrackBundle;
        parsableByteArray.setPosition(8);
        int parseFullAtomFlags = Atom.parseFullAtomFlags(parsableByteArray.readInt());
        Track track = fragmentedMp4Extractor$TrackBundle2.track;
        TrackFragment trackFragment = fragmentedMp4Extractor$TrackBundle2.fragment;
        DefaultSampleValues defaultSampleValues = trackFragment.header;
        trackFragment.trunLength[i] = parsableByteArray.readUnsignedIntToInt();
        long[] jArr = trackFragment.trunDataPosition;
        jArr[i] = trackFragment.dataPosition;
        if ((parseFullAtomFlags & 1) != 0) {
            jArr[i] = jArr[i] + ((long) parsableByteArray.readInt());
        }
        Object obj = (parseFullAtomFlags & 4) != 0 ? 1 : null;
        int i4 = defaultSampleValues.flags;
        if (obj != null) {
            i4 = parsableByteArray.readUnsignedIntToInt();
        }
        Object obj2 = (parseFullAtomFlags & 256) != 0 ? 1 : null;
        Object obj3 = (parseFullAtomFlags & 512) != 0 ? 1 : null;
        Object obj4 = (parseFullAtomFlags & 1024) != 0 ? 1 : null;
        Object obj5 = (parseFullAtomFlags & 2048) != 0 ? 1 : null;
        long[] jArr2 = track.editListDurations;
        long j2 = 0;
        if (jArr2 != null && jArr2.length == 1 && jArr2[0] == 0) {
            j2 = Util.scaleLargeTimestamp(track.editListMediaTimes[0], 1000, track.timescale);
        }
        int[] iArr = trackFragment.sampleSizeTable;
        int[] iArr2 = trackFragment.sampleCompositionTimeOffsetTable;
        long[] jArr3 = trackFragment.sampleDecodingTimeTable;
        boolean[] zArr = trackFragment.sampleIsSyncFrameTable;
        int i5 = i4;
        Object obj6 = (track.type != 2 || (i2 & 1) == 0) ? null : 1;
        int i6 = i3 + trackFragment.trunLength[i];
        long j3 = j2;
        boolean[] zArr2 = zArr;
        long j4 = track.timescale;
        i2 = zArr2;
        long[] jArr4 = jArr3;
        i = i > 0 ? trackFragment.nextFragmentDecodeTime : j;
        int i7 = i3;
        while (i7 < i6) {
            Object obj7;
            int readUnsignedIntToInt;
            Object obj8;
            int i8;
            Object obj9;
            Object obj10;
            Object obj11;
            int readUnsignedIntToInt2 = obj2 != null ? parsableByteArray.readUnsignedIntToInt() : defaultSampleValues.duration;
            if (obj3 != null) {
                obj7 = obj2;
                readUnsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            } else {
                obj7 = obj2;
                readUnsignedIntToInt = defaultSampleValues.size;
            }
            if (i7 == 0 && obj != null) {
                obj8 = obj;
                i8 = i5;
            } else if (obj4 != null) {
                obj8 = obj;
                i8 = parsableByteArray.readInt();
            } else {
                obj8 = obj;
                i8 = defaultSampleValues.flags;
            }
            if (obj5 != null) {
                obj9 = obj5;
                obj10 = obj3;
                obj11 = obj4;
                iArr2[i7] = (int) ((((long) parsableByteArray.readInt()) * 1000) / j4);
            } else {
                obj9 = obj5;
                obj10 = obj3;
                obj11 = obj4;
                iArr2[i7] = 0;
            }
            jArr4[i7] = Util.scaleLargeTimestamp(i, 1000, j4) - j3;
            iArr[i7] = readUnsignedIntToInt;
            boolean z = ((i8 >> 16) & 1) == 0 && (obj6 == null || i7 == 0);
            i2[i7] = z;
            i7++;
            i += (long) readUnsignedIntToInt2;
            obj2 = obj7;
            obj = obj8;
            obj5 = obj9;
            obj3 = obj10;
            obj4 = obj11;
            i6 = i6;
        }
        fragmentedMp4Extractor$TrackBundle = i6;
        trackFragment.nextFragmentDecodeTime = i;
        return fragmentedMp4Extractor$TrackBundle;
    }

    private static void parseUuid(ParsableByteArray parsableByteArray, TrackFragment trackFragment, byte[] bArr) throws ParserException {
        parsableByteArray.setPosition(8);
        parsableByteArray.readBytes(bArr, 0, 16);
        if (Arrays.equals(bArr, PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE) != null) {
            parseSenc(parsableByteArray, 16, trackFragment);
        }
    }

    private static void parseSenc(ParsableByteArray parsableByteArray, TrackFragment trackFragment) throws ParserException {
        parseSenc(parsableByteArray, 0, trackFragment);
    }

    private static void parseSenc(ParsableByteArray parsableByteArray, int i, TrackFragment trackFragment) throws ParserException {
        parsableByteArray.setPosition(i + 8);
        i = Atom.parseFullAtomFlags(parsableByteArray.readInt());
        if ((i & 1) == 0) {
            i = (i & 2) != 0 ? 1 : 0;
            int readUnsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            if (readUnsignedIntToInt == trackFragment.sampleCount) {
                Arrays.fill(trackFragment.sampleHasSubsampleEncryptionTable, 0, readUnsignedIntToInt, i);
                trackFragment.initEncryptionData(parsableByteArray.bytesLeft());
                trackFragment.fillEncryptionData(parsableByteArray);
                return;
            }
            i = new StringBuilder();
            i.append("Length mismatch: ");
            i.append(readUnsignedIntToInt);
            i.append(", ");
            i.append(trackFragment.sampleCount);
            throw new ParserException(i.toString());
        }
        throw new ParserException("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    private static void parseSgpd(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, String str, TrackFragment trackFragment) throws ParserException {
        parsableByteArray.setPosition(8);
        int readInt = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == SAMPLE_GROUP_TYPE_seig) {
            if (Atom.parseFullAtomVersion(readInt) == 1) {
                parsableByteArray.skipBytes(4);
            }
            if (parsableByteArray.readInt() == 1) {
                parsableByteArray2.setPosition(8);
                parsableByteArray = parsableByteArray2.readInt();
                if (parsableByteArray2.readInt() == SAMPLE_GROUP_TYPE_seig) {
                    parsableByteArray = Atom.parseFullAtomVersion(parsableByteArray);
                    if (parsableByteArray == 1) {
                        if (parsableByteArray2.readUnsignedInt() == 0) {
                            throw new ParserException("Variable length description in sgpd found (unsupported)");
                        }
                    } else if (parsableByteArray >= 2) {
                        parsableByteArray2.skipBytes(4);
                    }
                    if (parsableByteArray2.readUnsignedInt() == 1) {
                        parsableByteArray2.skipBytes(1);
                        parsableByteArray = parsableByteArray2.readUnsignedByte();
                        int i = (parsableByteArray & 240) >> 4;
                        int i2 = parsableByteArray & 15;
                        boolean z = parsableByteArray2.readUnsignedByte() == 1;
                        if (z) {
                            byte[] bArr;
                            int readUnsignedByte = parsableByteArray2.readUnsignedByte();
                            byte[] bArr2 = new byte[16];
                            parsableByteArray2.readBytes(bArr2, 0, bArr2.length);
                            if (z && readUnsignedByte == 0) {
                                parsableByteArray = parsableByteArray2.readUnsignedByte();
                                byte[] bArr3 = new byte[parsableByteArray];
                                parsableByteArray2.readBytes(bArr3, 0, parsableByteArray);
                                bArr = bArr3;
                            } else {
                                bArr = null;
                            }
                            trackFragment.definesEncryptionData = true;
                            trackFragment.trackEncryptionBox = new TrackEncryptionBox(z, str, readUnsignedByte, bArr2, i, i2, bArr);
                            return;
                        }
                        return;
                    }
                    throw new ParserException("Entry count in sgpd != 1 (unsupported).");
                }
                return;
            }
            throw new ParserException("Entry count in sbgp != 1 (unsupported).");
        }
    }

    private static Pair<Long, ChunkIndex> parseSidx(ParsableByteArray parsableByteArray, long j) throws ParserException {
        long readUnsignedInt;
        long readUnsignedInt2;
        ParsableByteArray parsableByteArray2 = parsableByteArray;
        parsableByteArray2.setPosition(8);
        int parseFullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray2.skipBytes(4);
        long readUnsignedInt3 = parsableByteArray.readUnsignedInt();
        if (parseFullAtomVersion == 0) {
            readUnsignedInt = parsableByteArray.readUnsignedInt();
            readUnsignedInt2 = parsableByteArray.readUnsignedInt();
        } else {
            readUnsignedInt = parsableByteArray.readUnsignedLongToLong();
            readUnsignedInt2 = parsableByteArray.readUnsignedLongToLong();
        }
        long j2 = readUnsignedInt;
        long j3 = j + readUnsignedInt2;
        long scaleLargeTimestamp = Util.scaleLargeTimestamp(j2, 1000000, readUnsignedInt3);
        parsableByteArray2.skipBytes(2);
        parseFullAtomVersion = parsableByteArray.readUnsignedShort();
        int[] iArr = new int[parseFullAtomVersion];
        long[] jArr = new long[parseFullAtomVersion];
        long[] jArr2 = new long[parseFullAtomVersion];
        long[] jArr3 = new long[parseFullAtomVersion];
        long j4 = j2;
        readUnsignedInt = scaleLargeTimestamp;
        int i = 0;
        while (i < parseFullAtomVersion) {
            int readInt = parsableByteArray.readInt();
            if ((readInt & Integer.MIN_VALUE) == 0) {
                long readUnsignedInt4 = parsableByteArray.readUnsignedInt();
                iArr[i] = readInt & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = readUnsignedInt;
                j4 += readUnsignedInt4;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                j = parseFullAtomVersion;
                int[] iArr2 = iArr;
                long[] jArr6 = jArr;
                readUnsignedInt = Util.scaleLargeTimestamp(j4, 1000000, readUnsignedInt3);
                jArr4[i] = readUnsignedInt - jArr5[i];
                parsableByteArray2.skipBytes(4);
                j3 += (long) iArr2[i];
                i++;
                iArr = iArr2;
                jArr3 = jArr5;
                jArr2 = jArr4;
                jArr = jArr6;
                parseFullAtomVersion = j;
            } else {
                throw new ParserException("Unhandled indirect reference");
            }
        }
        return Pair.create(Long.valueOf(scaleLargeTimestamp), new ChunkIndex(iArr, jArr, jArr2, jArr3));
    }

    private void readEncryptionData(ExtractorInput extractorInput) throws IOException, InterruptedException {
        int size = this.trackBundles.size();
        FragmentedMp4Extractor$TrackBundle fragmentedMp4Extractor$TrackBundle = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            TrackFragment trackFragment = ((FragmentedMp4Extractor$TrackBundle) this.trackBundles.valueAt(i)).fragment;
            if (trackFragment.sampleEncryptionDataNeedsFill) {
                long j2 = trackFragment.auxiliaryDataPosition;
                if (j2 < j) {
                    fragmentedMp4Extractor$TrackBundle = (FragmentedMp4Extractor$TrackBundle) this.trackBundles.valueAt(i);
                    j = j2;
                }
            }
        }
        if (fragmentedMp4Extractor$TrackBundle == null) {
            this.parserState = 3;
            return;
        }
        size = (int) (j - extractorInput.getPosition());
        if (size >= 0) {
            extractorInput.skipFully(size);
            fragmentedMp4Extractor$TrackBundle.fragment.fillEncryptionData(extractorInput);
            return;
        }
        throw new ParserException("Offset to encryption data was negative.");
    }

    private boolean readSample(ExtractorInput extractorInput) throws IOException, InterruptedException {
        FragmentedMp4Extractor$TrackBundle nextFragmentRun;
        int position;
        int i;
        CryptoData cryptoData;
        ExtractorInput extractorInput2 = extractorInput;
        int i2 = 4;
        int i3 = 1;
        int i4 = 0;
        if (this.parserState == 3) {
            if (r0.currentTrackBundle == null) {
                nextFragmentRun = getNextFragmentRun(r0.trackBundles);
                if (nextFragmentRun == null) {
                    position = (int) (r0.endOfMdatPosition - extractorInput.getPosition());
                    if (position >= 0) {
                        extractorInput2.skipFully(position);
                        enterReadingAtomHeaderState();
                        return false;
                    }
                    throw new ParserException("Offset to end of mdat was negative.");
                }
                int position2 = (int) (nextFragmentRun.fragment.trunDataPosition[nextFragmentRun.currentTrackRunIndex] - extractorInput.getPosition());
                if (position2 < 0) {
                    Log.w(TAG, "Ignoring negative offset to sample data.");
                    position2 = 0;
                }
                extractorInput2.skipFully(position2);
                r0.currentTrackBundle = nextFragmentRun;
            }
            nextFragmentRun = r0.currentTrackBundle;
            int[] iArr = nextFragmentRun.fragment.sampleSizeTable;
            int i5 = nextFragmentRun.currentSampleIndex;
            r0.sampleSize = iArr[i5];
            if (i5 < nextFragmentRun.firstSampleToOutputIndex) {
                extractorInput2.skipFully(r0.sampleSize);
                FragmentedMp4Extractor$TrackBundle.access$000(r0.currentTrackBundle);
                if (!r0.currentTrackBundle.next()) {
                    r0.currentTrackBundle = null;
                }
                r0.parserState = 3;
                return true;
            }
            if (nextFragmentRun.track.sampleTransformation == 1) {
                r0.sampleSize -= 8;
                extractorInput2.skipFully(8);
            }
            r0.sampleBytesWritten = r0.currentTrackBundle.outputSampleEncryptionData();
            r0.sampleSize += r0.sampleBytesWritten;
            r0.parserState = 4;
            r0.sampleCurrentNalBytesRemaining = 0;
        }
        nextFragmentRun = r0.currentTrackBundle;
        TrackFragment trackFragment = nextFragmentRun.fragment;
        Track track = nextFragmentRun.track;
        TrackOutput trackOutput = nextFragmentRun.output;
        int i6 = nextFragmentRun.currentSampleIndex;
        int i7 = track.nalUnitLengthFieldLength;
        int i8;
        if (i7 == 0) {
            while (true) {
                position = r0.sampleBytesWritten;
                i8 = r0.sampleSize;
                if (position >= i8) {
                    break;
                }
                r0.sampleBytesWritten += trackOutput.sampleData(extractorInput2, i8 - position, false);
            }
        } else {
            byte[] bArr = r0.nalPrefix.data;
            bArr[0] = (byte) 0;
            bArr[1] = (byte) 0;
            bArr[2] = (byte) 0;
            int i9 = i7 + 1;
            i7 = 4 - i7;
            while (r0.sampleBytesWritten < r0.sampleSize) {
                position = r0.sampleCurrentNalBytesRemaining;
                if (position == 0) {
                    extractorInput2.readFully(bArr, i7, i9);
                    r0.nalPrefix.setPosition(i4);
                    r0.sampleCurrentNalBytesRemaining = r0.nalPrefix.readUnsignedIntToInt() - i3;
                    r0.nalStartCode.setPosition(i4);
                    trackOutput.sampleData(r0.nalStartCode, i2);
                    trackOutput.sampleData(r0.nalPrefix, i3);
                    boolean z = r0.cea608TrackOutputs.length > 0 && NalUnitUtil.isNalUnitSei(track.format.sampleMimeType, bArr[i2]);
                    r0.processSeiNalUnitPayload = z;
                    r0.sampleBytesWritten += 5;
                    r0.sampleSize += i7;
                } else {
                    if (r0.processSeiNalUnitPayload) {
                        r0.nalBuffer.reset(position);
                        extractorInput2.readFully(r0.nalBuffer.data, i4, r0.sampleCurrentNalBytesRemaining);
                        trackOutput.sampleData(r0.nalBuffer, r0.sampleCurrentNalBytesRemaining);
                        position = r0.sampleCurrentNalBytesRemaining;
                        ParsableByteArray parsableByteArray = r0.nalBuffer;
                        i8 = NalUnitUtil.unescapeStream(parsableByteArray.data, parsableByteArray.limit());
                        r0.nalBuffer.setPosition(MimeTypes.VIDEO_H265.equals(track.format.sampleMimeType));
                        r0.nalBuffer.setLimit(i8);
                        CeaUtil.consume(trackFragment.getSamplePresentationTime(i6) * 1000, r0.nalBuffer, r0.cea608TrackOutputs);
                    } else {
                        position = trackOutput.sampleData(extractorInput2, position, false);
                    }
                    r0.sampleBytesWritten += position;
                    r0.sampleCurrentNalBytesRemaining -= position;
                    i2 = 4;
                    i3 = 1;
                    i4 = 0;
                }
            }
        }
        long samplePresentationTime = trackFragment.getSamplePresentationTime(i6) * 1000;
        TimestampAdjuster timestampAdjuster = r0.timestampAdjuster;
        if (timestampAdjuster != null) {
            samplePresentationTime = timestampAdjuster.adjustSampleTimestamp(samplePresentationTime);
        }
        boolean z2 = trackFragment.sampleIsSyncFrameTable[i6];
        if (trackFragment.definesEncryptionData) {
            int i10 = z2 | 1073741824;
            TrackEncryptionBox trackEncryptionBox = trackFragment.trackEncryptionBox;
            if (trackEncryptionBox == null) {
                trackEncryptionBox = track.getSampleDescriptionEncryptionBox(trackFragment.header.sampleDescriptionIndex);
            }
            i = i10;
            cryptoData = trackEncryptionBox.cryptoData;
        } else {
            i = z2;
            cryptoData = null;
        }
        trackOutput.sampleMetadata(samplePresentationTime, i, r0.sampleSize, 0, cryptoData);
        outputPendingMetadataSamples(samplePresentationTime);
        if (!r0.currentTrackBundle.next()) {
            r0.currentTrackBundle = null;
        }
        r0.parserState = 3;
        return true;
    }

    private void outputPendingMetadataSamples(long j) {
        while (!this.pendingMetadataSampleInfos.isEmpty()) {
            FragmentedMp4Extractor$MetadataSampleInfo fragmentedMp4Extractor$MetadataSampleInfo = (FragmentedMp4Extractor$MetadataSampleInfo) this.pendingMetadataSampleInfos.removeFirst();
            this.pendingMetadataSampleBytes -= fragmentedMp4Extractor$MetadataSampleInfo.size;
            for (TrackOutput sampleMetadata : this.emsgTrackOutputs) {
                sampleMetadata.sampleMetadata(fragmentedMp4Extractor$MetadataSampleInfo.presentationTimeDeltaUs + j, 1, fragmentedMp4Extractor$MetadataSampleInfo.size, this.pendingMetadataSampleBytes, null);
            }
        }
    }

    private static FragmentedMp4Extractor$TrackBundle getNextFragmentRun(SparseArray<FragmentedMp4Extractor$TrackBundle> sparseArray) {
        int size = sparseArray.size();
        FragmentedMp4Extractor$TrackBundle fragmentedMp4Extractor$TrackBundle = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            FragmentedMp4Extractor$TrackBundle fragmentedMp4Extractor$TrackBundle2 = (FragmentedMp4Extractor$TrackBundle) sparseArray.valueAt(i);
            int i2 = fragmentedMp4Extractor$TrackBundle2.currentTrackRunIndex;
            TrackFragment trackFragment = fragmentedMp4Extractor$TrackBundle2.fragment;
            if (i2 != trackFragment.trunCount) {
                long j2 = trackFragment.trunDataPosition[i2];
                if (j2 < j) {
                    fragmentedMp4Extractor$TrackBundle = fragmentedMp4Extractor$TrackBundle2;
                    j = j2;
                }
            }
        }
        return fragmentedMp4Extractor$TrackBundle;
    }

    private static DrmInitData getDrmInitDataFromAtoms(List<Atom$LeafAtom> list) {
        int size = list.size();
        List list2 = null;
        for (int i = 0; i < size; i++) {
            Atom$LeafAtom atom$LeafAtom = (Atom$LeafAtom) list.get(i);
            if (atom$LeafAtom.type == Atom.TYPE_pssh) {
                if (list2 == null) {
                    list2 = new ArrayList();
                }
                byte[] bArr = atom$LeafAtom.data.data;
                UUID parseUuid = PsshAtomUtil.parseUuid(bArr);
                if (parseUuid == null) {
                    Log.w(TAG, "Skipped pssh atom (failed to extract uuid)");
                } else {
                    list2.add(new SchemeData(parseUuid, "video/mp4", bArr));
                }
            }
        }
        if (list2 == null) {
            return null;
        }
        return new DrmInitData(list2);
    }

    private static boolean shouldParseLeafAtom(int i) {
        if (!(i == Atom.TYPE_hdlr || i == Atom.TYPE_mdhd || i == Atom.TYPE_mvhd || i == Atom.TYPE_sidx || i == Atom.TYPE_stsd || i == Atom.TYPE_tfdt || i == Atom.TYPE_tfhd || i == Atom.TYPE_tkhd || i == Atom.TYPE_trex || i == Atom.TYPE_trun || i == Atom.TYPE_pssh || i == Atom.TYPE_saiz || i == Atom.TYPE_saio || i == Atom.TYPE_senc || i == Atom.TYPE_uuid || i == Atom.TYPE_sbgp || i == Atom.TYPE_sgpd || i == Atom.TYPE_elst || i == Atom.TYPE_mehd)) {
            if (i != Atom.TYPE_emsg) {
                return false;
            }
        }
        return true;
    }

    private static boolean shouldParseContainerAtom(int i) {
        if (!(i == Atom.TYPE_moov || i == Atom.TYPE_trak || i == Atom.TYPE_mdia || i == Atom.TYPE_minf || i == Atom.TYPE_stbl || i == Atom.TYPE_moof || i == Atom.TYPE_traf || i == Atom.TYPE_mvex)) {
            if (i != Atom.TYPE_edts) {
                return false;
            }
        }
        return true;
    }
}
