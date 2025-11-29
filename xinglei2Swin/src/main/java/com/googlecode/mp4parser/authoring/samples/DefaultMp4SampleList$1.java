package com.googlecode.mp4parser.authoring.samples;

import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

class DefaultMp4SampleList$1 implements Sample {
    final /* synthetic */ DefaultMp4SampleList this$0;
    final /* synthetic */ ByteBuffer val$finalCorrectPartOfChunk;
    final /* synthetic */ long val$finalOffsetWithInChunk;
    final /* synthetic */ long val$sampleSize;

    DefaultMp4SampleList$1(DefaultMp4SampleList defaultMp4SampleList, long j, ByteBuffer byteBuffer, long j2) {
        this.this$0 = defaultMp4SampleList;
        this.val$sampleSize = j;
        this.val$finalCorrectPartOfChunk = byteBuffer;
        this.val$finalOffsetWithInChunk = j2;
    }

    public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(asByteBuffer());
    }

    public long getSize() {
        return this.val$sampleSize;
    }

    public ByteBuffer asByteBuffer() {
        return (ByteBuffer) ((ByteBuffer) this.val$finalCorrectPartOfChunk.position(CastUtils.l2i(this.val$finalOffsetWithInChunk))).slice().limit(CastUtils.l2i(this.val$sampleSize));
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DefaultMp4Sample(size:");
        stringBuilder.append(this.val$sampleSize);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
