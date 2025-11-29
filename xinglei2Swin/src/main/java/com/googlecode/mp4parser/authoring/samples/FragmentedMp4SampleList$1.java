package com.googlecode.mp4parser.authoring.samples;

import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

class FragmentedMp4SampleList$1 implements Sample {
    final /* synthetic */ FragmentedMp4SampleList this$0;
    final /* synthetic */ int val$finalOffset;
    final /* synthetic */ ByteBuffer val$finalTrunData;
    final /* synthetic */ long val$sampleSize;

    FragmentedMp4SampleList$1(FragmentedMp4SampleList fragmentedMp4SampleList, long j, ByteBuffer byteBuffer, int i) {
        this.this$0 = fragmentedMp4SampleList;
        this.val$sampleSize = j;
        this.val$finalTrunData = byteBuffer;
        this.val$finalOffset = i;
    }

    public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(asByteBuffer());
    }

    public long getSize() {
        return this.val$sampleSize;
    }

    public ByteBuffer asByteBuffer() {
        return (ByteBuffer) ((ByteBuffer) this.val$finalTrunData.position(this.val$finalOffset)).slice().limit(CastUtils.l2i(this.val$sampleSize));
    }
}
