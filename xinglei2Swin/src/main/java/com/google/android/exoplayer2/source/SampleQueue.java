package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.CryptoInfo;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.TrackOutput.CryptoData;
import com.google.android.exoplayer2.source.SampleMetadataQueue.SampleExtrasHolder;
import com.google.android.exoplayer2.upstream.Allocation;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;

public final class SampleQueue implements TrackOutput {
    public static final int ADVANCE_FAILED = -1;
    private static final int INITIAL_SCRATCH_SIZE = 32;
    private final int allocationLength;
    private final Allocator allocator;
    private Format downstreamFormat;
    private final SampleExtrasHolder extrasHolder = new SampleExtrasHolder();
    private SampleQueue$AllocationNode firstAllocationNode = new SampleQueue$AllocationNode(0, this.allocationLength);
    private Format lastUnadjustedFormat;
    private final SampleMetadataQueue metadataQueue = new SampleMetadataQueue();
    private boolean pendingFormatAdjustment;
    private boolean pendingSplice;
    private SampleQueue$AllocationNode readAllocationNode;
    private long sampleOffsetUs;
    private final ParsableByteArray scratch = new ParsableByteArray(32);
    private long totalBytesWritten;
    private SampleQueue$UpstreamFormatChangedListener upstreamFormatChangeListener;
    private SampleQueue$AllocationNode writeAllocationNode;

    public SampleQueue(Allocator allocator) {
        this.allocator = allocator;
        this.allocationLength = allocator.getIndividualAllocationLength();
        allocator = this.firstAllocationNode;
        this.readAllocationNode = allocator;
        this.writeAllocationNode = allocator;
    }

    public void reset() {
        reset(false);
    }

    public void reset(boolean z) {
        this.metadataQueue.reset(z);
        clearAllocationNodes(this.firstAllocationNode);
        this.firstAllocationNode = new SampleQueue$AllocationNode(0, this.allocationLength);
        z = this.firstAllocationNode;
        this.readAllocationNode = z;
        this.writeAllocationNode = z;
        this.totalBytesWritten = 0;
        this.allocator.trim();
    }

    public void sourceId(int i) {
        this.metadataQueue.sourceId(i);
    }

    public void splice() {
        this.pendingSplice = true;
    }

    public int getWriteIndex() {
        return this.metadataQueue.getWriteIndex();
    }

    public void discardUpstreamSamples(int i) {
        this.totalBytesWritten = this.metadataQueue.discardUpstreamSamples(i);
        long j = this.totalBytesWritten;
        if (j != 0) {
            i = this.firstAllocationNode;
            if (j != i.startPosition) {
                while (this.totalBytesWritten > i.endPosition) {
                    i = i.next;
                }
                SampleQueue$AllocationNode sampleQueue$AllocationNode = i.next;
                clearAllocationNodes(sampleQueue$AllocationNode);
                i.next = new SampleQueue$AllocationNode(i.endPosition, this.allocationLength);
                this.writeAllocationNode = this.totalBytesWritten == i.endPosition ? i.next : i;
                if (this.readAllocationNode == sampleQueue$AllocationNode) {
                    this.readAllocationNode = i.next;
                    return;
                }
                return;
            }
        }
        clearAllocationNodes(this.firstAllocationNode);
        this.firstAllocationNode = new SampleQueue$AllocationNode(this.totalBytesWritten, this.allocationLength);
        i = this.firstAllocationNode;
        this.readAllocationNode = i;
        this.writeAllocationNode = i;
    }

    public boolean hasNextSample() {
        return this.metadataQueue.hasNextSample();
    }

    public int getFirstIndex() {
        return this.metadataQueue.getFirstIndex();
    }

    public int getReadIndex() {
        return this.metadataQueue.getReadIndex();
    }

    public int peekSourceId() {
        return this.metadataQueue.peekSourceId();
    }

    public Format getUpstreamFormat() {
        return this.metadataQueue.getUpstreamFormat();
    }

    public long getLargestQueuedTimestampUs() {
        return this.metadataQueue.getLargestQueuedTimestampUs();
    }

    public long getFirstTimestampUs() {
        return this.metadataQueue.getFirstTimestampUs();
    }

    public void rewind() {
        this.metadataQueue.rewind();
        this.readAllocationNode = this.firstAllocationNode;
    }

    public void discardTo(long j, boolean z, boolean z2) {
        discardDownstreamTo(this.metadataQueue.discardTo(j, z, z2));
    }

    public void discardToRead() {
        discardDownstreamTo(this.metadataQueue.discardToRead());
    }

    public void discardToEnd() {
        discardDownstreamTo(this.metadataQueue.discardToEnd());
    }

    public int advanceToEnd() {
        return this.metadataQueue.advanceToEnd();
    }

    public int advanceTo(long j, boolean z, boolean z2) {
        return this.metadataQueue.advanceTo(j, z, z2);
    }

    public boolean setReadPosition(int i) {
        return this.metadataQueue.setReadPosition(i);
    }

    public int read(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, boolean z, boolean z2, long j) {
        z = this.metadataQueue.read(formatHolder, decoderInputBuffer, z, z2, this.downstreamFormat, this.extrasHolder);
        if (z) {
            this.downstreamFormat = formatHolder.format;
            return -5;
        } else if (z) {
            if (!decoderInputBuffer.isEndOfStream()) {
                if (decoderInputBuffer.timeUs < j) {
                    decoderInputBuffer.addFlag(true);
                }
                if (decoderInputBuffer.isEncrypted()) {
                    readEncryptionData(decoderInputBuffer, this.extrasHolder);
                }
                decoderInputBuffer.ensureSpaceForWrite(this.extrasHolder.size);
                z = this.extrasHolder;
                readData(z.offset, decoderInputBuffer.data, z.size);
            }
            return -4;
        } else if (z) {
            return -3;
        } else {
            throw new IllegalStateException();
        }
    }

    private void readEncryptionData(DecoderInputBuffer decoderInputBuffer, SampleExtrasHolder sampleExtrasHolder) {
        int readUnsignedShort;
        DecoderInputBuffer decoderInputBuffer2 = decoderInputBuffer;
        SampleExtrasHolder sampleExtrasHolder2 = sampleExtrasHolder;
        long j = sampleExtrasHolder2.offset;
        this.scratch.reset(1);
        readData(j, this.scratch.data, 1);
        j++;
        int i = 0;
        byte b = this.scratch.data[0];
        Object obj = (b & 128) != 0 ? 1 : null;
        int i2 = b & 127;
        CryptoInfo cryptoInfo = decoderInputBuffer2.cryptoInfo;
        if (cryptoInfo.iv == null) {
            cryptoInfo.iv = new byte[16];
        }
        readData(j, decoderInputBuffer2.cryptoInfo.iv, i2);
        j += (long) i2;
        if (obj != null) {
            r0.scratch.reset(2);
            readData(j, r0.scratch.data, 2);
            j += 2;
            readUnsignedShort = r0.scratch.readUnsignedShort();
        } else {
            readUnsignedShort = 1;
        }
        int[] iArr = decoderInputBuffer2.cryptoInfo.numBytesOfClearData;
        if (iArr == null || iArr.length < readUnsignedShort) {
            iArr = new int[readUnsignedShort];
        }
        int[] iArr2 = iArr;
        iArr = decoderInputBuffer2.cryptoInfo.numBytesOfEncryptedData;
        if (iArr == null || iArr.length < readUnsignedShort) {
            iArr = new int[readUnsignedShort];
        }
        int[] iArr3 = iArr;
        if (obj != null) {
            i2 = readUnsignedShort * 6;
            r0.scratch.reset(i2);
            readData(j, r0.scratch.data, i2);
            j += (long) i2;
            r0.scratch.setPosition(0);
            while (i < readUnsignedShort) {
                iArr2[i] = r0.scratch.readUnsignedShort();
                iArr3[i] = r0.scratch.readUnsignedIntToInt();
                i++;
            }
        } else {
            iArr2[0] = 0;
            iArr3[0] = sampleExtrasHolder2.size - ((int) (j - sampleExtrasHolder2.offset));
        }
        CryptoData cryptoData = sampleExtrasHolder2.cryptoData;
        cryptoInfo = decoderInputBuffer2.cryptoInfo;
        cryptoInfo.set(readUnsignedShort, iArr2, iArr3, cryptoData.encryptionKey, cryptoInfo.iv, cryptoData.cryptoMode, cryptoData.encryptedBlocks, cryptoData.clearBlocks);
        long j2 = sampleExtrasHolder2.offset;
        int i3 = (int) (j - j2);
        sampleExtrasHolder2.offset = j2 + ((long) i3);
        sampleExtrasHolder2.size -= i3;
    }

    private void readData(long j, ByteBuffer byteBuffer, int i) {
        advanceReadTo(j);
        while (i > 0) {
            int min = Math.min(i, (int) (this.readAllocationNode.endPosition - j));
            SampleQueue$AllocationNode sampleQueue$AllocationNode = this.readAllocationNode;
            byteBuffer.put(sampleQueue$AllocationNode.allocation.data, sampleQueue$AllocationNode.translateOffset(j), min);
            i -= min;
            j += (long) min;
            SampleQueue$AllocationNode sampleQueue$AllocationNode2 = this.readAllocationNode;
            if (j == sampleQueue$AllocationNode2.endPosition) {
                this.readAllocationNode = sampleQueue$AllocationNode2.next;
            }
        }
    }

    private void readData(long j, byte[] bArr, int i) {
        advanceReadTo(j);
        long j2 = j;
        j = i;
        while (j > null) {
            int min = Math.min(j, (int) (this.readAllocationNode.endPosition - j2));
            SampleQueue$AllocationNode sampleQueue$AllocationNode = this.readAllocationNode;
            System.arraycopy(sampleQueue$AllocationNode.allocation.data, sampleQueue$AllocationNode.translateOffset(j2), bArr, i - j, min);
            j -= min;
            j2 += (long) min;
            SampleQueue$AllocationNode sampleQueue$AllocationNode2 = this.readAllocationNode;
            if (j2 == sampleQueue$AllocationNode2.endPosition) {
                this.readAllocationNode = sampleQueue$AllocationNode2.next;
            }
        }
    }

    private void advanceReadTo(long j) {
        while (true) {
            SampleQueue$AllocationNode sampleQueue$AllocationNode = this.readAllocationNode;
            if (j >= sampleQueue$AllocationNode.endPosition) {
                this.readAllocationNode = sampleQueue$AllocationNode.next;
            } else {
                return;
            }
        }
    }

    private void discardDownstreamTo(long j) {
        if (j != -1) {
            SampleQueue$AllocationNode sampleQueue$AllocationNode;
            while (true) {
                sampleQueue$AllocationNode = this.firstAllocationNode;
                if (j < sampleQueue$AllocationNode.endPosition) {
                    break;
                }
                this.allocator.release(sampleQueue$AllocationNode.allocation);
                this.firstAllocationNode = this.firstAllocationNode.clear();
            }
            if (this.readAllocationNode.startPosition < sampleQueue$AllocationNode.startPosition) {
                this.readAllocationNode = sampleQueue$AllocationNode;
            }
        }
    }

    public void setUpstreamFormatChangeListener(SampleQueue$UpstreamFormatChangedListener sampleQueue$UpstreamFormatChangedListener) {
        this.upstreamFormatChangeListener = sampleQueue$UpstreamFormatChangedListener;
    }

    public void setSampleOffsetUs(long j) {
        if (this.sampleOffsetUs != j) {
            this.sampleOffsetUs = j;
            this.pendingFormatAdjustment = 1;
        }
    }

    public void format(Format format) {
        Format adjustedSampleFormat = getAdjustedSampleFormat(format, this.sampleOffsetUs);
        boolean format2 = this.metadataQueue.format(adjustedSampleFormat);
        this.lastUnadjustedFormat = format;
        this.pendingFormatAdjustment = null;
        format = this.upstreamFormatChangeListener;
        if (format != null && format2) {
            format.onUpstreamFormatChanged(adjustedSampleFormat);
        }
    }

    public int sampleData(ExtractorInput extractorInput, int i, boolean z) throws IOException, InterruptedException {
        i = preAppend(i);
        SampleQueue$AllocationNode sampleQueue$AllocationNode = this.writeAllocationNode;
        extractorInput = extractorInput.read(sampleQueue$AllocationNode.allocation.data, sampleQueue$AllocationNode.translateOffset(this.totalBytesWritten), i);
        if (extractorInput != -1) {
            postAppend(extractorInput);
            return extractorInput;
        } else if (z) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    public void sampleData(ParsableByteArray parsableByteArray, int i) {
        while (i > 0) {
            int preAppend = preAppend(i);
            SampleQueue$AllocationNode sampleQueue$AllocationNode = this.writeAllocationNode;
            parsableByteArray.readBytes(sampleQueue$AllocationNode.allocation.data, sampleQueue$AllocationNode.translateOffset(this.totalBytesWritten), preAppend);
            i -= preAppend;
            postAppend(preAppend);
        }
    }

    public void sampleMetadata(long j, int i, int i2, int i3, CryptoData cryptoData) {
        long j2 = j;
        if (this.pendingFormatAdjustment) {
            format(r0.lastUnadjustedFormat);
        }
        if (r0.pendingSplice) {
            if ((i & 1) != 0) {
                if (r0.metadataQueue.attemptSplice(j)) {
                    r0.pendingSplice = false;
                }
            }
            return;
        }
        r0.metadataQueue.commitSample(j2 + r0.sampleOffsetUs, i, (r0.totalBytesWritten - ((long) i2)) - ((long) i3), i2, cryptoData);
    }

    private void clearAllocationNodes(SampleQueue$AllocationNode sampleQueue$AllocationNode) {
        if (sampleQueue$AllocationNode.wasInitialized) {
            SampleQueue$AllocationNode sampleQueue$AllocationNode2 = this.writeAllocationNode;
            Allocation[] allocationArr = new Allocation[(sampleQueue$AllocationNode2.wasInitialized + (((int) (sampleQueue$AllocationNode2.startPosition - sampleQueue$AllocationNode.startPosition)) / this.allocationLength))];
            for (int i = 0; i < allocationArr.length; i++) {
                allocationArr[i] = sampleQueue$AllocationNode.allocation;
                sampleQueue$AllocationNode = sampleQueue$AllocationNode.clear();
            }
            this.allocator.release(allocationArr);
        }
    }

    private int preAppend(int i) {
        SampleQueue$AllocationNode sampleQueue$AllocationNode = this.writeAllocationNode;
        if (!sampleQueue$AllocationNode.wasInitialized) {
            sampleQueue$AllocationNode.initialize(this.allocator.allocate(), new SampleQueue$AllocationNode(this.writeAllocationNode.endPosition, this.allocationLength));
        }
        return Math.min(i, (int) (this.writeAllocationNode.endPosition - this.totalBytesWritten));
    }

    private void postAppend(int i) {
        this.totalBytesWritten += (long) i;
        long j = this.totalBytesWritten;
        i = this.writeAllocationNode;
        if (j == i.endPosition) {
            this.writeAllocationNode = i.next;
        }
    }

    private static Format getAdjustedSampleFormat(Format format, long j) {
        if (format == null) {
            return null;
        }
        if (j != 0) {
            long j2 = format.subsampleOffsetUs;
            if (j2 != Long.MAX_VALUE) {
                format = format.copyWithSubsampleOffsetUs(j2 + j);
            }
        }
        return format;
    }
}
