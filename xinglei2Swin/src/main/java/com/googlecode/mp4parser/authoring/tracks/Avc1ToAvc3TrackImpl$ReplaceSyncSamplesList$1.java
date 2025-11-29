package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.IsoTypeWriterVariable;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

class Avc1ToAvc3TrackImpl$ReplaceSyncSamplesList$1 implements Sample {
    final /* synthetic */ Avc1ToAvc3TrackImpl$ReplaceSyncSamplesList this$1;
    final /* synthetic */ ByteBuffer val$buf;
    final /* synthetic */ int val$len;
    final /* synthetic */ Sample val$orignalSample;

    Avc1ToAvc3TrackImpl$ReplaceSyncSamplesList$1(Avc1ToAvc3TrackImpl$ReplaceSyncSamplesList avc1ToAvc3TrackImpl$ReplaceSyncSamplesList, ByteBuffer byteBuffer, int i, Sample sample) {
        this.this$1 = avc1ToAvc3TrackImpl$ReplaceSyncSamplesList;
        this.val$buf = byteBuffer;
        this.val$len = i;
        this.val$orignalSample = sample;
    }

    public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
        for (byte[] bArr : this.this$1.this$0.avcC.getSequenceParameterSets()) {
            IsoTypeWriterVariable.write((long) bArr.length, (ByteBuffer) this.val$buf.rewind(), this.val$len);
            writableByteChannel.write((ByteBuffer) this.val$buf.rewind());
            writableByteChannel.write(ByteBuffer.wrap(bArr));
        }
        for (byte[] bArr2 : this.this$1.this$0.avcC.getSequenceParameterSetExts()) {
            IsoTypeWriterVariable.write((long) bArr2.length, (ByteBuffer) this.val$buf.rewind(), this.val$len);
            writableByteChannel.write((ByteBuffer) this.val$buf.rewind());
            writableByteChannel.write(ByteBuffer.wrap(bArr2));
        }
        for (byte[] bArr22 : this.this$1.this$0.avcC.getPictureParameterSets()) {
            IsoTypeWriterVariable.write((long) bArr22.length, (ByteBuffer) this.val$buf.rewind(), this.val$len);
            writableByteChannel.write((ByteBuffer) this.val$buf.rewind());
            writableByteChannel.write(ByteBuffer.wrap(bArr22));
        }
        this.val$orignalSample.writeTo(writableByteChannel);
    }

    public long getSize() {
        int i = 0;
        for (byte[] length : this.this$1.this$0.avcC.getSequenceParameterSets()) {
            i += this.val$len + length.length;
        }
        for (byte[] length2 : this.this$1.this$0.avcC.getSequenceParameterSetExts()) {
            i += this.val$len + length2.length;
        }
        for (byte[] length22 : this.this$1.this$0.avcC.getPictureParameterSets()) {
            i += this.val$len + length22.length;
        }
        return this.val$orignalSample.getSize() + ((long) i);
    }

    public ByteBuffer asByteBuffer() {
        int i = 0;
        for (byte[] length : this.this$1.this$0.avcC.getSequenceParameterSets()) {
            i += this.val$len + length.length;
        }
        for (byte[] length2 : this.this$1.this$0.avcC.getSequenceParameterSetExts()) {
            i += this.val$len + length2.length;
        }
        for (byte[] length22 : this.this$1.this$0.avcC.getPictureParameterSets()) {
            i += this.val$len + length22.length;
        }
        ByteBuffer allocate = ByteBuffer.allocate(CastUtils.l2i(this.val$orignalSample.getSize()) + i);
        for (byte[] length222 : this.this$1.this$0.avcC.getSequenceParameterSets()) {
            IsoTypeWriterVariable.write((long) length222.length, allocate, this.val$len);
            allocate.put(length222);
        }
        for (byte[] length2222 : this.this$1.this$0.avcC.getSequenceParameterSetExts()) {
            IsoTypeWriterVariable.write((long) length2222.length, allocate, this.val$len);
            allocate.put(length2222);
        }
        for (byte[] length22222 : this.this$1.this$0.avcC.getPictureParameterSets()) {
            IsoTypeWriterVariable.write((long) length22222.length, allocate, this.val$len);
            allocate.put(length22222);
        }
        allocate.put(this.val$orignalSample.asByteBuffer());
        return (ByteBuffer) allocate.rewind();
    }
}
