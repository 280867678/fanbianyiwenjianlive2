package com.googlecode.mp4parser.authoring.samples;

import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.MovieBox;
import com.coremedia.iso.boxes.SampleSizeBox;
import com.coremedia.iso.boxes.SampleToChunkBox;
import com.coremedia.iso.boxes.TrackBox;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class DefaultMp4SampleList extends AbstractList<Sample> {
    private static final long MAX_MAP_SIZE = 268435456;
    ByteBuffer[][] cache;
    int[] chunkNumsStartSampleNum;
    long[] chunkOffsets;
    long[] chunkSizes;
    int lastChunk = 0;
    long[][] sampleOffsetsWithinChunks;
    SampleSizeBox ssb;
    Container topLevel;
    TrackBox trackBox;

    public DefaultMp4SampleList(long j, Container container) {
        int i;
        this.trackBox = null;
        this.cache = null;
        int i2 = 0;
        this.topLevel = container;
        for (TrackBox trackBox : ((MovieBox) container.getBoxes(MovieBox.class).get(0)).getBoxes(TrackBox.class)) {
            if (trackBox.getTrackHeaderBox().getTrackId() == j) {
                this.trackBox = trackBox;
            }
        }
        TrackBox trackBox2 = this.trackBox;
        if (trackBox2 != null) {
            this.chunkOffsets = trackBox2.getSampleTableBox().getChunkOffsetBox().getChunkOffsets();
            long[] jArr = this.chunkOffsets;
            this.chunkSizes = new long[jArr.length];
            this.cache = new ByteBuffer[jArr.length];
            this.sampleOffsetsWithinChunks = new long[jArr.length];
            this.ssb = this.trackBox.getSampleTableBox().getSampleSizeBox();
            List<SampleToChunkBox.Entry> entries = this.trackBox.getSampleTableBox().getSampleToChunkBox().getEntries();
            SampleToChunkBox.Entry[] entryArr = (SampleToChunkBox.Entry[]) entries.toArray(new SampleToChunkBox.Entry[entries.size()]);
            SampleToChunkBox.Entry entry = entryArr[0];
            long firstChunk = entry.getFirstChunk();
            int l2i = CastUtils.l2i(entry.getSamplesPerChunk());
            int size = size();
            int i3 = 0;
            int i4 = 1;
            int i5 = 0;
            int i6 = 1;
            do {
                i3++;
                if (i3 == firstChunk) {
                    if (entryArr.length > i4) {
                        i4++;
                        SampleToChunkBox.Entry entry2 = entryArr[i4];
                        l2i = CastUtils.l2i(entry2.getSamplesPerChunk());
                        i5 = l2i;
                        firstChunk = entry2.getFirstChunk();
                    } else {
                        i5 = l2i;
                        l2i = -1;
                        firstChunk = Long.MAX_VALUE;
                    }
                }
                this.sampleOffsetsWithinChunks[i3 - 1] = new long[i5];
                i6 += i5;
            } while (i6 <= size);
            this.chunkNumsStartSampleNum = new int[i3 + 1];
            SampleToChunkBox.Entry entry3 = entryArr[0];
            long firstChunk2 = entry3.getFirstChunk();
            int l2i2 = CastUtils.l2i(entry3.getSamplesPerChunk());
            long j2 = firstChunk2;
            int i7 = 1;
            int i8 = 1;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                i = i10 + 1;
                this.chunkNumsStartSampleNum[i10] = i7;
                if (i == j2) {
                    if (entryArr.length > i8) {
                        i8++;
                        SampleToChunkBox.Entry entry4 = entryArr[i8];
                        l2i2 = CastUtils.l2i(entry4.getSamplesPerChunk());
                        j2 = entry4.getFirstChunk();
                        i9 = l2i2;
                    } else {
                        i9 = l2i2;
                        l2i2 = -1;
                        j2 = Long.MAX_VALUE;
                    }
                }
                i7 += i9;
                if (i7 > size) {
                    break;
                }
                i10 = i;
            }
            this.chunkNumsStartSampleNum[i] = Integer.MAX_VALUE;
            long j3 = 0;
            for (int i11 = 1; i11 <= this.ssb.getSampleCount(); i11++) {
                while (i11 == this.chunkNumsStartSampleNum[i2]) {
                    i2++;
                    j3 = 0;
                }
                long[] jArr2 = this.chunkSizes;
                int i12 = i2 - 1;
                int i13 = i11 - 1;
                jArr2[i12] = jArr2[i12] + this.ssb.getSampleSizeAtIndex(i13);
                this.sampleOffsetsWithinChunks[i12][i11 - this.chunkNumsStartSampleNum[i12]] = j3;
                j3 += this.ssb.getSampleSizeAtIndex(i13);
            }
            return;
        }
        throw new RuntimeException("This MP4 does not contain track " + j);
    }

    synchronized int getChunkForSample(int i) {
        int i2 = i + 1;
        if (i2 >= this.chunkNumsStartSampleNum[this.lastChunk] && i2 < this.chunkNumsStartSampleNum[this.lastChunk + 1]) {
            return this.lastChunk;
        } else if (i2 < this.chunkNumsStartSampleNum[this.lastChunk]) {
            this.lastChunk = 0;
            while (this.chunkNumsStartSampleNum[this.lastChunk + 1] <= i2) {
                this.lastChunk++;
            }
            return this.lastChunk;
        } else {
            this.lastChunk++;
            while (this.chunkNumsStartSampleNum[this.lastChunk + 1] <= i2) {
                this.lastChunk++;
            }
            return this.lastChunk;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public Sample get(int i) {
        final long j;
        if (i < this.ssb.getSampleCount()) {
            int chunkForSample = getChunkForSample(i);
            int i2 = this.chunkNumsStartSampleNum[chunkForSample] - 1;
            long j2 = chunkForSample;
            long j3 = this.chunkOffsets[CastUtils.l2i(j2)];
            long[] jArr = this.sampleOffsetsWithinChunks[CastUtils.l2i(j2)];
            long j4 = jArr[i - i2];
            ByteBuffer[] byteBufferArr = this.cache[CastUtils.l2i(j2)];
            if (byteBufferArr == null) {
                ArrayList arrayList = new ArrayList();
                long j5 = 0;
                int i3 = 0;
                while (i3 < jArr.length) {
                    try {
                        if ((jArr[i3] + this.ssb.getSampleSizeAtIndex(i3 + i2)) - j5 > MAX_MAP_SIZE) {
                            arrayList.add(this.topLevel.getByteBuffer(j3 + j5, jArr[i3] - j5));
                            j5 = jArr[i3];
                        }
                        i3++;
                        j4 = j4;
                    } catch (IOException e) {
                        throw new IndexOutOfBoundsException(e.getMessage());
                    }
                }
                j = j4;
                arrayList.add(this.topLevel.getByteBuffer(j3 + j5, (-j5) + jArr[jArr.length - 1] + this.ssb.getSampleSizeAtIndex((i2 + jArr.length) - 1)));
                byteBufferArr = (ByteBuffer[]) arrayList.toArray(new ByteBuffer[arrayList.size()]);
                this.cache[CastUtils.l2i(j2)] = byteBufferArr;
            } else {
                j = j4;
            }
            final ByteBuffer byteBuffer = null;
            int length = byteBufferArr.length;
            for (int i4 = 0; i4 < length; i4++) {
                byteBuffer = byteBufferArr[i4];
                if (j < byteBuffer.limit()) {
                    break;
                }
                j -= byteBuffer.limit();
            }
            final long sampleSizeAtIndex = this.ssb.getSampleSizeAtIndex(i);
            return new Sample() { // from class: com.googlecode.mp4parser.authoring.samples.DefaultMp4SampleList.1
                @Override // com.googlecode.mp4parser.authoring.Sample
                public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
                    writableByteChannel.write(asByteBuffer());
                }

                @Override // com.googlecode.mp4parser.authoring.Sample
                public long getSize() {
                    return sampleSizeAtIndex;
                }

                @Override // com.googlecode.mp4parser.authoring.Sample
                public ByteBuffer asByteBuffer() {
                    return (ByteBuffer) ((ByteBuffer) byteBuffer.position(CastUtils.l2i(j))).slice().limit(CastUtils.l2i(sampleSizeAtIndex));
                }

                public String toString() {
                    return "DefaultMp4Sample(size:" + sampleSizeAtIndex + ")";
                }
            };
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return CastUtils.l2i(this.trackBox.getSampleTableBox().getSampleSizeBox().getSampleCount());
    }
}
