package io.agora.rtc.audio;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import com.facebook.stetho.dumpapp.Framer;
import com.google.android.exoplayer2.util.MimeTypes;
import io.agora.rtc.internal.Logging;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public class MediaCodecAudioEncoder {
    private ByteBuffer[] mAACInputBuffers;
    private ByteBuffer[] mAACOutputBuffers;
    private ByteBuffer[] mInputBuffers;
    private ByteBuffer[] mOutputBuffers;
    private MediaCodec mMediaCodec = null;
    private MediaFormat mTrackFormat = null;
    private String mCodecString = null;
    private File outputFile = null;
    private BufferedOutputStream outputStream = null;
    private MediaCodec mAACEncoder = null;
    private MediaFormat mAACFormat = null;
    private ByteBuffer mAACEncodedBuffer = ByteBuffer.allocateDirect(1024);
    private String TAG = "MediaCodec Audio Encoder";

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
    */
    public boolean createStreaming(String str, int i, int i2, int i3) {
        try {
            String str2 = this.TAG;
            Logging.m122i(str2, "Recording aac with fs = " + i + ", ch = " + i2 + ", quality = " + i3);
            String substring = str.substring(str.length() - 3);
            if (!substring.equalsIgnoreCase("3gp") && !substring.equalsIgnoreCase("amr")) {
                if (!substring.equalsIgnoreCase("aac")) {
                    return false;
                }
                int i4 = i3 != 0 ? i3 != 1 ? 50000 : 25000 : 16000;
                this.mMediaCodec = MediaCodec.createEncoderByType(MimeTypes.AUDIO_AAC);
                this.mTrackFormat = MediaFormat.createAudioFormat(MimeTypes.AUDIO_AAC, i, i2);
                int[] iArr = {2, 5, 39};
                this.mTrackFormat.setInteger("aac-profile", 2);
                this.mTrackFormat.setInteger("sample-rate", i);
                this.mTrackFormat.setInteger("channel-count", i2);
                this.mTrackFormat.setInteger("bitrate", i4);
                this.mCodecString = MimeTypes.AUDIO_AAC;
                this.mMediaCodec.configure(this.mTrackFormat, (Surface) null, (MediaCrypto) null, 1);
                if (this.mMediaCodec != null) {
                    this.mMediaCodec.start();
                }
                this.outputFile = new File(str);
                touch(this.outputFile);
                this.outputStream = new BufferedOutputStream(new FileOutputStream(this.outputFile));
                Logging.m122i(this.TAG, "outputStream initialized");
                if (this.mCodecString != "audio/3gpp") {
                    this.outputStream.write(new byte[]{35, Framer.ENTER_FRAME_PREFIX, 65, 77, 82, 10});
                } else if (this.mCodecString == MimeTypes.AUDIO_AMR_WB) {
                    this.outputStream.write(new byte[]{35, Framer.ENTER_FRAME_PREFIX, 65, 77, 82, Framer.STDIN_FRAME_PREFIX, 87, 66, 10});
                }
                return true;
            }
            if (i == 8000) {
                this.mMediaCodec = MediaCodec.createEncoderByType("audio/3gpp");
                this.mTrackFormat = MediaFormat.createAudioFormat("audio/3gpp", i, i2);
                this.mTrackFormat.setInteger("bitrate", 12200);
                this.mCodecString = "audio/3gpp";
            } else if (i == 16000) {
                this.mMediaCodec = MediaCodec.createEncoderByType(MimeTypes.AUDIO_AMR_WB);
                this.mTrackFormat = MediaFormat.createAudioFormat(MimeTypes.AUDIO_AMR_WB, i, i2);
                this.mTrackFormat.setInteger("bitrate", 23850);
                this.mCodecString = MimeTypes.AUDIO_AMR_WB;
            }
            this.mMediaCodec.configure(this.mTrackFormat, (Surface) null, (MediaCrypto) null, 1);
            if (this.mMediaCodec != null) {
            }
            this.outputFile = new File(str);
            touch(this.outputFile);
            this.outputStream = new BufferedOutputStream(new FileOutputStream(this.outputFile));
            Logging.m122i(this.TAG, "outputStream initialized");
            if (this.mCodecString != "audio/3gpp") {
            }
            return true;
        } catch (Exception e) {
            Logging.m125e(this.TAG, "Error when creating aac file encoder");
            e.printStackTrace();
            return false;
        }
    }

    public void setChannelCount(int i) {
        try {
            this.mTrackFormat.setInteger("channel-count", i);
        } catch (Exception e) {
            Logging.m125e(this.TAG, "Error when setting aac file encoder channel count");
            e.printStackTrace();
        }
    }

    public void setSampleRate(int i) {
        try {
            this.mTrackFormat.setInteger("sample-rate", i);
        } catch (Exception e) {
            Logging.m125e(this.TAG, "Error when setting aac file encoder sample rate");
            e.printStackTrace();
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
        } catch (Exception e) {
            Logging.m125e(this.TAG, "Error when releasing aac file encoder");
            e.printStackTrace();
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
                int i = bufferInfo.size;
                if (Build.VERSION.SDK_INT >= 21) {
                    byteBuffer = this.mMediaCodec.getOutputBuffer(dequeueOutputBuffer);
                } else {
                    this.mOutputBuffers = this.mMediaCodec.getOutputBuffers();
                    byteBuffer = this.mOutputBuffers[dequeueOutputBuffer];
                }
                byteBuffer.position(bufferInfo.offset);
                byteBuffer.limit(bufferInfo.offset + i);
                if (this.mCodecString == MimeTypes.AUDIO_AAC) {
                    int i2 = i + 7;
                    byte[] bArr2 = new byte[i2];
                    addADTStoPacket(bArr2, i2);
                    byteBuffer.get(bArr2, 7, i);
                    byteBuffer.position(bufferInfo.offset);
                    this.outputStream.write(bArr2, 0, bArr2.length);
                } else if (this.mCodecString == "audio/3gpp" || this.mCodecString == MimeTypes.AUDIO_AMR_WB) {
                    byte[] bArr3 = new byte[i];
                    byteBuffer.get(bArr3, 0, i);
                    byteBuffer.position(bufferInfo.offset);
                    this.outputStream.write(bArr3, 0, bArr3.length);
                }
                this.mMediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                dequeueOutputBuffer = this.mMediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            }
        } catch (Exception e) {
            Logging.m125e(this.TAG, "Error when encoding aac file");
            e.printStackTrace();
        }
    }

    private void addADTStoPacket(byte[] bArr, int i) {
        bArr[0] = -1;
        bArr[1] = -7;
        bArr[2] = (byte) 84;
        bArr[3] = (byte) (64 + (i >> 11));
        bArr[4] = (byte) ((i & 2047) >> 3);
        bArr[5] = (byte) (((i & 7) << 5) + 31);
        bArr[6] = -4;
    }

    private void touch(File file) {
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean createAACStreaming(int i, int i2, int i3) {
        try {
            String str = this.TAG;
            Logging.m122i(str, "Encoding aac with fs = " + i + ", bitrate = " + i3);
            this.mAACEncoder = MediaCodec.createEncoderByType(MimeTypes.AUDIO_AAC);
            this.mAACFormat = MediaFormat.createAudioFormat(MimeTypes.AUDIO_AAC, i, i2);
            int[] iArr = {2, 5, 39};
            this.mAACFormat.setInteger("aac-profile", 2);
            this.mAACFormat.setInteger("sample-rate", i);
            this.mAACFormat.setInteger("channel-count", i2);
            this.mAACFormat.setInteger("bitrate", i3);
            this.mAACEncoder.configure(this.mAACFormat, (Surface) null, (MediaCrypto) null, 1);
            if (this.mAACEncoder != null) {
                this.mAACEncoder.start();
            }
            return true;
        } catch (Exception e) {
            Logging.m125e(this.TAG, "Error when creating aac encode stream");
            e.printStackTrace();
            return false;
        }
    }

    public boolean setAACEncodeBitrate(int i) {
        String str = this.TAG;
        Logging.m120w(str, "Set hw aac bitrate = " + i);
        try {
            if (this.mAACEncoder != null) {
                this.mAACEncoder.stop();
                this.mAACFormat.setInteger("bitrate", i);
                this.mAACEncoder.configure(this.mAACFormat, (Surface) null, (MediaCrypto) null, 1);
                this.mAACEncoder.start();
            }
            return true;
        } catch (Exception e) {
            Logging.m125e(this.TAG, "Error when setting aac encode bitrate");
            e.printStackTrace();
            return false;
        }
    }

    public void releaseAACStreaming() {
        try {
            if (this.mAACEncoder != null) {
                this.mAACEncoder.stop();
                this.mAACEncoder.release();
                this.mAACEncoder = null;
            }
        } catch (Exception e) {
            Logging.m125e(this.TAG, "Error when releasing aac encode stream");
            e.printStackTrace();
        }
    }

    public int encodeAACFrame(byte[] bArr) {
        Exception e;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        int i = 0;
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
            int i2 = bufferInfo.size;
            if (Build.VERSION.SDK_INT >= 21) {
                byteBuffer = this.mAACEncoder.getOutputBuffer(dequeueOutputBuffer);
            } else {
                this.mAACOutputBuffers = this.mAACEncoder.getOutputBuffers();
                byteBuffer = this.mAACOutputBuffers[dequeueOutputBuffer];
            }
            int i3 = (bufferInfo.flags & 2) == 2 ? 0 : bufferInfo.size;
            try {
                byteBuffer.position(bufferInfo.offset);
                byteBuffer.limit(bufferInfo.offset + i2);
                this.mAACEncodedBuffer.position(0);
                this.mAACEncodedBuffer.put(byteBuffer);
                this.mAACEncoder.releaseOutputBuffer(dequeueOutputBuffer, false);
                return i3;
            } catch (Exception e2) {
                e = e2;
                i = i3;
                Logging.m125e(this.TAG, "Error when encoding aac stream");
                e.printStackTrace();
                return i;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
