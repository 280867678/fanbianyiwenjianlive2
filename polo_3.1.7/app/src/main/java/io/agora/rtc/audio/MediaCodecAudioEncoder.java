package io.agora.rtc.audio;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import io.agora.rtc.internal.Logging;
import java.io.BufferedOutputStream;
import java.io.File;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class MediaCodecAudioEncoder {
    public ByteBuffer[] mAACInputBuffers;
    public ByteBuffer[] mAACOutputBuffers;
    public ByteBuffer[] mInputBuffers;
    public ByteBuffer[] mOutputBuffers;
    public MediaCodec mMediaCodec = null;
    public MediaFormat mTrackFormat = null;
    public String mCodecString = null;
    public File outputFile = null;
    public BufferedOutputStream outputStream = null;
    public MediaCodec mAACEncoder = null;
    public MediaFormat mAACFormat = null;
    public ByteBuffer mAACEncodedBuffer = ByteBuffer.allocateDirect(1024);
    public String TAG = "MediaCodec Audio Encoder";

    private void addADTStoPacket(byte[] bArr, int i2) {
        bArr[0] = -1;
        bArr[1] = -7;
        bArr[2] = (byte) 84;
        bArr[3] = (byte) (64 + (i2 >> 11));
        bArr[4] = (byte) ((i2 & 2047) >> 3);
        bArr[5] = (byte) (((i2 & 7) << 5) + 31);
        bArr[6] = -4;
    }

    private void touch(File file) {
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public boolean createAACStreaming(int i2, int i3, int i4) {
        try {
            String str = this.TAG;
            Logging.i(str, "Encoding aac with fs = " + i2 + ", bitrate = " + i4);
            this.mAACEncoder = MediaCodec.createEncoderByType("audio/mp4a-latm");
            this.mAACFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", i2, i3);
            int[] iArr = {2, 5, 39};
            this.mAACFormat.setInteger("aac-profile", 2);
            this.mAACFormat.setInteger("sample-rate", i2);
            this.mAACFormat.setInteger("channel-count", i3);
            this.mAACFormat.setInteger("bitrate", i4);
            this.mAACEncoder.configure(this.mAACFormat, (Surface) null, (MediaCrypto) null, 1);
            if (this.mAACEncoder != null) {
                this.mAACEncoder.start();
            }
            return true;
        } catch (Exception e2) {
            Logging.e(this.TAG, "Error when creating aac encode stream");
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:41|3|4|(2:9|(10:(1:(1:13)(1:14))(1:15)|16|24|(1:26)|27|42|28|31|(1:33)(2:34|(1:36))|37)(1:17))|18|(1:20)(2:21|(1:23))|24|(0)|27|42|28|31|(0)(0)|37) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0106, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0107, code lost:
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00df A[Catch: Exception -> 0x0160, TryCatch #0 {Exception -> 0x0160, blocks: (B:3:0x000d, B:6:0x004e, B:9:0x0057, B:16:0x006c, B:20:0x00a4, B:23:0x00be, B:24:0x00d3, B:26:0x00df, B:27:0x00e4, B:30:0x0107, B:31:0x010a, B:33:0x0115, B:34:0x0130, B:36:0x0134, B:28:0x00f0), top: B:41:0x000d, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0115 A[Catch: Exception -> 0x0160, TryCatch #0 {Exception -> 0x0160, blocks: (B:3:0x000d, B:6:0x004e, B:9:0x0057, B:16:0x006c, B:20:0x00a4, B:23:0x00be, B:24:0x00d3, B:26:0x00df, B:27:0x00e4, B:30:0x0107, B:31:0x010a, B:33:0x0115, B:34:0x0130, B:36:0x0134, B:28:0x00f0), top: B:41:0x000d, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0130 A[Catch: Exception -> 0x0160, TryCatch #0 {Exception -> 0x0160, blocks: (B:3:0x000d, B:6:0x004e, B:9:0x0057, B:16:0x006c, B:20:0x00a4, B:23:0x00be, B:24:0x00d3, B:26:0x00df, B:27:0x00e4, B:30:0x0107, B:31:0x010a, B:33:0x0115, B:34:0x0130, B:36:0x0134, B:28:0x00f0), top: B:41:0x000d, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean createStreaming(java.lang.String r17, int r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.audio.MediaCodecAudioEncoder.createStreaming(java.lang.String, int, int, int):boolean");
    }

    public int encodeAACFrame(byte[] bArr) {
        Exception e2;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        int i2 = 0;
        try {
            int dequeueInputBuffer = this.mAACEncoder.dequeueInputBuffer(2000L);
            if (dequeueInputBuffer != -1) {
                if (Build.VERSION.SDK_INT >= 21) {
                    byteBuffer2 = this.mAACEncoder.getInputBuffer(dequeueInputBuffer);
                } else {
                    this.mAACInputBuffers = this.mAACEncoder.getInputBuffers();
                    byteBuffer2 = this.mAACInputBuffers[dequeueInputBuffer];
                }
                byteBuffer2.clear();
                byteBuffer2.put(bArr);
                this.mAACEncoder.queueInputBuffer(dequeueInputBuffer, 0, bArr.length, 0L, 0);
            }
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int dequeueOutputBuffer = this.mAACEncoder.dequeueOutputBuffer(bufferInfo, 0L);
            if (dequeueOutputBuffer < 0) {
                return 0;
            }
            int i3 = bufferInfo.size;
            if (Build.VERSION.SDK_INT >= 21) {
                byteBuffer = this.mAACEncoder.getOutputBuffer(dequeueOutputBuffer);
            } else {
                this.mAACOutputBuffers = this.mAACEncoder.getOutputBuffers();
                byteBuffer = this.mAACOutputBuffers[dequeueOutputBuffer];
            }
            int i4 = (bufferInfo.flags & 2) == 2 ? 0 : bufferInfo.size;
            try {
                byteBuffer.position(bufferInfo.offset);
                byteBuffer.limit(bufferInfo.offset + i3);
                this.mAACEncodedBuffer.position(0);
                this.mAACEncodedBuffer.put(byteBuffer);
                this.mAACEncoder.releaseOutputBuffer(dequeueOutputBuffer, false);
                return i4;
            } catch (Exception e3) {
                e2 = e3;
                i2 = i4;
                Logging.e(this.TAG, "Error when encoding aac stream");
                e2.printStackTrace();
                return i2;
            }
        } catch (Exception e4) {
            e2 = e4;
        }
    }

    public void encodeFrame(byte[] bArr) {
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        try {
            int dequeueInputBuffer = this.mMediaCodec.dequeueInputBuffer(2000L);
            if (dequeueInputBuffer != -1) {
                if (Build.VERSION.SDK_INT >= 21) {
                    byteBuffer2 = this.mMediaCodec.getInputBuffer(dequeueInputBuffer);
                } else {
                    this.mInputBuffers = this.mMediaCodec.getInputBuffers();
                    byteBuffer2 = this.mInputBuffers[dequeueInputBuffer];
                }
                byteBuffer2.clear();
                byteBuffer2.put(bArr);
                this.mMediaCodec.queueInputBuffer(dequeueInputBuffer, 0, bArr.length, 0L, 0);
            }
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int dequeueOutputBuffer = this.mMediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            while (dequeueOutputBuffer >= 0) {
                int i2 = bufferInfo.size;
                if (Build.VERSION.SDK_INT >= 21) {
                    byteBuffer = this.mMediaCodec.getOutputBuffer(dequeueOutputBuffer);
                } else {
                    this.mOutputBuffers = this.mMediaCodec.getOutputBuffers();
                    byteBuffer = this.mOutputBuffers[dequeueOutputBuffer];
                }
                byteBuffer.position(bufferInfo.offset);
                byteBuffer.limit(bufferInfo.offset + i2);
                if (this.mCodecString == "audio/mp4a-latm") {
                    int i3 = i2 + 7;
                    byte[] bArr2 = new byte[i3];
                    addADTStoPacket(bArr2, i3);
                    byteBuffer.get(bArr2, 7, i2);
                    byteBuffer.position(bufferInfo.offset);
                    this.outputStream.write(bArr2, 0, bArr2.length);
                } else if (this.mCodecString == "audio/3gpp" || this.mCodecString == "audio/amr-wb") {
                    byte[] bArr3 = new byte[i2];
                    byteBuffer.get(bArr3, 0, i2);
                    byteBuffer.position(bufferInfo.offset);
                    this.outputStream.write(bArr3, 0, bArr3.length);
                }
                this.mMediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                dequeueOutputBuffer = this.mMediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            }
        } catch (Exception e2) {
            Logging.e(this.TAG, "Error when encoding aac file");
            e2.printStackTrace();
        }
    }

    public void releaseAACStreaming() {
        try {
            if (this.mAACEncoder != null) {
                this.mAACEncoder.stop();
                this.mAACEncoder.release();
                this.mAACEncoder = null;
            }
        } catch (Exception e2) {
            Logging.e(this.TAG, "Error when releasing aac encode stream");
            e2.printStackTrace();
        }
    }

    public void releaseStreaming() {
        try {
            if (this.mMediaCodec != null) {
                this.mMediaCodec.stop();
                this.mMediaCodec.release();
                this.mMediaCodec = null;
            }
            if (this.outputStream != null) {
                this.outputStream.flush();
                this.outputStream.close();
                this.outputStream = null;
            }
        } catch (Exception e2) {
            Logging.e(this.TAG, "Error when releasing aac file encoder");
            e2.printStackTrace();
        }
    }

    public boolean setAACEncodeBitrate(int i2) {
        String str = this.TAG;
        Logging.w(str, "Set hw aac bitrate = " + i2);
        try {
            if (this.mAACEncoder != null) {
                this.mAACEncoder.stop();
                this.mAACFormat.setInteger("bitrate", i2);
                this.mAACEncoder.configure(this.mAACFormat, (Surface) null, (MediaCrypto) null, 1);
                this.mAACEncoder.start();
            }
            return true;
        } catch (Exception e2) {
            Logging.e(this.TAG, "Error when setting aac encode bitrate");
            e2.printStackTrace();
            return false;
        }
    }

    public void setChannelCount(int i2) {
        try {
            this.mTrackFormat.setInteger("channel-count", i2);
        } catch (Exception e2) {
            Logging.e(this.TAG, "Error when setting aac file encoder channel count");
            e2.printStackTrace();
        }
    }

    public void setSampleRate(int i2) {
        try {
            this.mTrackFormat.setInteger("sample-rate", i2);
        } catch (Exception e2) {
            Logging.e(this.TAG, "Error when setting aac file encoder sample rate");
            e2.printStackTrace();
        }
    }
}
