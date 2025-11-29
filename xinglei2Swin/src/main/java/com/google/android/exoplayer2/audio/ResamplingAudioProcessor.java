package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor.UnhandledFormatException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

final class ResamplingAudioProcessor implements AudioProcessor {
    private ByteBuffer buffer;
    private int channelCount = -1;
    private int encoding = 0;
    private boolean inputEnded;
    private ByteBuffer outputBuffer;
    private int sampleRateHz = -1;

    public int getOutputEncoding() {
        return 2;
    }

    public ResamplingAudioProcessor() {
        ByteBuffer byteBuffer = AudioProcessor.EMPTY_BUFFER;
        this.buffer = byteBuffer;
        this.outputBuffer = byteBuffer;
    }

    public boolean configure(int i, int i2, int i3) throws UnhandledFormatException {
        if (!(i3 == 3 || i3 == 2 || i3 == Integer.MIN_VALUE)) {
            if (i3 != 1073741824) {
                throw new UnhandledFormatException(i, i2, i3);
            }
        }
        if (this.sampleRateHz == i && this.channelCount == i2 && this.encoding == i3) {
            return false;
        }
        this.sampleRateHz = i;
        this.channelCount = i2;
        this.encoding = i3;
        return true;
    }

    public boolean isActive() {
        int i = this.encoding;
        return (i == 0 || i == 2) ? false : true;
    }

    public int getOutputChannelCount() {
        return this.channelCount;
    }

    public int getOutputSampleRateHz() {
        return this.sampleRateHz;
    }

    public void queueInput(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        int i2 = this.encoding;
        if (i2 == Integer.MIN_VALUE) {
            i /= 3;
        } else if (i2 != 3) {
            if (i2 == 1073741824) {
                i /= 2;
                if (this.buffer.capacity() >= i) {
                    this.buffer = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
                } else {
                    this.buffer.clear();
                }
                i = this.encoding;
                if (i != Integer.MIN_VALUE) {
                    while (position < limit) {
                        this.buffer.put(byteBuffer.get(position + 1));
                        this.buffer.put(byteBuffer.get(position + 2));
                        position += 3;
                    }
                } else if (i != 3) {
                    while (position < limit) {
                        this.buffer.put((byte) 0);
                        this.buffer.put((byte) ((byteBuffer.get(position) & 255) - 128));
                        position++;
                    }
                } else if (i != 1073741824) {
                    while (position < limit) {
                        this.buffer.put(byteBuffer.get(position + 2));
                        this.buffer.put(byteBuffer.get(position + 3));
                        position += 4;
                    }
                } else {
                    throw new IllegalStateException();
                }
                byteBuffer.position(byteBuffer.limit());
                this.buffer.flip();
                this.outputBuffer = this.buffer;
            }
            throw new IllegalStateException();
        }
        i *= 2;
        if (this.buffer.capacity() >= i) {
            this.buffer.clear();
        } else {
            this.buffer = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        }
        i = this.encoding;
        if (i != Integer.MIN_VALUE) {
            while (position < limit) {
                this.buffer.put(byteBuffer.get(position + 1));
                this.buffer.put(byteBuffer.get(position + 2));
                position += 3;
            }
        } else if (i != 3) {
            while (position < limit) {
                this.buffer.put((byte) 0);
                this.buffer.put((byte) ((byteBuffer.get(position) & 255) - 128));
                position++;
            }
        } else if (i != 1073741824) {
            throw new IllegalStateException();
        } else {
            while (position < limit) {
                this.buffer.put(byteBuffer.get(position + 2));
                this.buffer.put(byteBuffer.get(position + 3));
                position += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        this.buffer.flip();
        this.outputBuffer = this.buffer;
    }

    public void queueEndOfStream() {
        this.inputEnded = true;
    }

    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.outputBuffer;
        this.outputBuffer = AudioProcessor.EMPTY_BUFFER;
        return byteBuffer;
    }

    public boolean isEnded() {
        return this.inputEnded && this.outputBuffer == AudioProcessor.EMPTY_BUFFER;
    }

    public void flush() {
        this.outputBuffer = AudioProcessor.EMPTY_BUFFER;
        this.inputEnded = false;
    }

    public void reset() {
        flush();
        this.sampleRateHz = -1;
        this.channelCount = -1;
        this.encoding = 0;
        this.buffer = AudioProcessor.EMPTY_BUFFER;
    }
}
