package com.googlecode.mp4parser.authoring.tracks.mjpeg;

import com.googlecode.mp4parser.authoring.Sample;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel.MapMode;
import java.nio.channels.WritableByteChannel;

class OneJpegPerIframe$1$1 implements Sample {
    ByteBuffer sample = null;
    final /* synthetic */ OneJpegPerIframe$1 this$1;
    final /* synthetic */ int val$index;

    OneJpegPerIframe$1$1(OneJpegPerIframe$1 oneJpegPerIframe$1, int i) {
        this.this$1 = oneJpegPerIframe$1;
        this.val$index = i;
    }

    public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.this$1.this$0.jpegs[this.val$index], "r");
        randomAccessFile.getChannel().transferTo(0, randomAccessFile.length(), writableByteChannel);
        randomAccessFile.close();
    }

    public long getSize() {
        return this.this$1.this$0.jpegs[this.val$index].length();
    }

    public ByteBuffer asByteBuffer() {
        if (this.sample == null) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(this.this$1.this$0.jpegs[this.val$index], "r");
                this.sample = randomAccessFile.getChannel().map(MapMode.READ_ONLY, 0, randomAccessFile.length());
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
        return this.sample;
    }
}
