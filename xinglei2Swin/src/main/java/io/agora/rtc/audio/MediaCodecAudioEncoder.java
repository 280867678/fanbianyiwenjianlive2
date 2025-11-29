package io.agora.rtc.audio;

import android.media.MediaCodec;
import android.media.MediaCodec.BufferInfo;
import android.media.MediaFormat;
import android.os.Build.VERSION;
import com.facebook.stetho.dumpapp.Framer;
import com.google.android.exoplayer2.util.MimeTypes;
import io.agora.rtc.internal.Logging;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;

public class MediaCodecAudioEncoder {
    private String TAG = "MediaCodec Audio Encoder";
    private ByteBuffer mAACEncodedBuffer = ByteBuffer.allocateDirect(1024);
    private MediaCodec mAACEncoder = null;
    private MediaFormat mAACFormat = null;
    private ByteBuffer[] mAACInputBuffers;
    private ByteBuffer[] mAACOutputBuffers;
    private String mCodecString = null;
    private ByteBuffer[] mInputBuffers;
    private MediaCodec mMediaCodec = null;
    private ByteBuffer[] mOutputBuffers;
    private MediaFormat mTrackFormat = null;
    private File outputFile = null;
    private BufferedOutputStream outputStream = null;

    public boolean createStreaming(String str, int i, int i2, int i3) {
        MediaCodecAudioEncoder mediaCodecAudioEncoder = this;
        String str2 = str;
        int i4 = i;
        int i5 = i2;
        int i6 = i3;
        String str3 = MimeTypes.AUDIO_AAC;
        try {
            String str4 = mediaCodecAudioEncoder.TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Recording aac with fs = ");
            stringBuilder.append(i4);
            stringBuilder.append(", ch = ");
            stringBuilder.append(i5);
            stringBuilder.append(", quality = ");
            stringBuilder.append(i6);
            Logging.i(str4, stringBuilder.toString());
            str4 = str2.substring(str.length() - 3);
            boolean equalsIgnoreCase = str4.equalsIgnoreCase("3gp");
            String str5 = "bitrate";
            String str6 = MimeTypes.AUDIO_AMR_WB;
            String str7 = "audio/3gpp";
            if (!equalsIgnoreCase) {
                if (!str4.equalsIgnoreCase("amr")) {
                    if (!str4.equalsIgnoreCase("aac")) {
                        return false;
                    }
                    i6 = i6 != 0 ? i6 != 1 ? 50000 : 25000 : 16000;
                    mediaCodecAudioEncoder.mMediaCodec = MediaCodec.createEncoderByType(str3);
                    mediaCodecAudioEncoder.mTrackFormat = MediaFormat.createAudioFormat(str3, i4, i5);
                    int[] iArr = new int[]{2, 5, 39};
                    mediaCodecAudioEncoder.mTrackFormat.setInteger("aac-profile", 2);
                    mediaCodecAudioEncoder.mTrackFormat.setInteger("sample-rate", i4);
                    mediaCodecAudioEncoder.mTrackFormat.setInteger("channel-count", i5);
                    mediaCodecAudioEncoder.mTrackFormat.setInteger(str5, i6);
                    mediaCodecAudioEncoder.mCodecString = str3;
                    mediaCodecAudioEncoder.mMediaCodec.configure(mediaCodecAudioEncoder.mTrackFormat, null, null, 1);
                    if (mediaCodecAudioEncoder.mMediaCodec != null) {
                        mediaCodecAudioEncoder.mMediaCodec.start();
                    }
                    mediaCodecAudioEncoder.outputFile = new File(str2);
                    touch(mediaCodecAudioEncoder.outputFile);
                    mediaCodecAudioEncoder.outputStream = new BufferedOutputStream(new FileOutputStream(mediaCodecAudioEncoder.outputFile));
                    Logging.i(mediaCodecAudioEncoder.TAG, "outputStream initialized");
                    if (mediaCodecAudioEncoder.mCodecString == str7) {
                        mediaCodecAudioEncoder.outputStream.write(new byte[]{(byte) 35, Framer.ENTER_FRAME_PREFIX, (byte) 65, (byte) 77, (byte) 82, (byte) 10});
                    } else if (mediaCodecAudioEncoder.mCodecString == str6) {
                        mediaCodecAudioEncoder.outputStream.write(new byte[]{(byte) 35, Framer.ENTER_FRAME_PREFIX, (byte) 65, (byte) 77, (byte) 82, Framer.STDIN_FRAME_PREFIX, (byte) 87, (byte) 66, (byte) 10});
                    }
                    return true;
                }
            }
            if (i4 == 8000) {
                mediaCodecAudioEncoder.mMediaCodec = MediaCodec.createEncoderByType(str7);
                mediaCodecAudioEncoder.mTrackFormat = MediaFormat.createAudioFormat(str7, i4, i5);
                mediaCodecAudioEncoder.mTrackFormat.setInteger(str5, 12200);
                mediaCodecAudioEncoder.mCodecString = str7;
            } else if (i4 == 16000) {
                mediaCodecAudioEncoder.mMediaCodec = MediaCodec.createEncoderByType(str6);
                mediaCodecAudioEncoder.mTrackFormat = MediaFormat.createAudioFormat(str6, i4, i5);
                mediaCodecAudioEncoder.mTrackFormat.setInteger(str5, 23850);
                mediaCodecAudioEncoder.mCodecString = str6;
            }
            mediaCodecAudioEncoder.mMediaCodec.configure(mediaCodecAudioEncoder.mTrackFormat, null, null, 1);
            if (mediaCodecAudioEncoder.mMediaCodec != null) {
                mediaCodecAudioEncoder.mMediaCodec.start();
            }
            mediaCodecAudioEncoder.outputFile = new File(str2);
            touch(mediaCodecAudioEncoder.outputFile);
            try {
                mediaCodecAudioEncoder.outputStream = new BufferedOutputStream(new FileOutputStream(mediaCodecAudioEncoder.outputFile));
                Logging.i(mediaCodecAudioEncoder.TAG, "outputStream initialized");
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (mediaCodecAudioEncoder.mCodecString == str7) {
                mediaCodecAudioEncoder.outputStream.write(new byte[]{(byte) 35, Framer.ENTER_FRAME_PREFIX, (byte) 65, (byte) 77, (byte) 82, (byte) 10});
            } else if (mediaCodecAudioEncoder.mCodecString == str6) {
                mediaCodecAudioEncoder.outputStream.write(new byte[]{(byte) 35, Framer.ENTER_FRAME_PREFIX, (byte) 65, (byte) 77, (byte) 82, Framer.STDIN_FRAME_PREFIX, (byte) 87, (byte) 66, (byte) 10});
            }
            return true;
        } catch (Exception e2) {
            Logging.e(mediaCodecAudioEncoder.TAG, "Error when creating aac file encoder");
            e2.printStackTrace();
            return false;
        }
    }

    public void setChannelCount(int i) {
        try {
            this.mTrackFormat.setInteger("channel-count", i);
        } catch (int i2) {
            Logging.e(this.TAG, "Error when setting aac file encoder channel count");
            i2.printStackTrace();
        }
    }

    public void setSampleRate(int i) {
        try {
            this.mTrackFormat.setInteger("sample-rate", i);
        } catch (int i2) {
            Logging.e(this.TAG, "Error when setting aac file encoder sample rate");
            i2.printStackTrace();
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
            Logging.e(this.TAG, "Error when releasing aac file encoder");
            e.printStackTrace();
        }
    }

    public void encodeFrame(byte[] bArr) {
        try {
            int dequeueInputBuffer = this.mMediaCodec.dequeueInputBuffer(2000);
            if (dequeueInputBuffer != -1) {
                ByteBuffer inputBuffer;
                if (VERSION.SDK_INT >= 21) {
                    inputBuffer = this.mMediaCodec.getInputBuffer(dequeueInputBuffer);
                } else {
                    this.mInputBuffers = this.mMediaCodec.getInputBuffers();
                    inputBuffer = this.mInputBuffers[dequeueInputBuffer];
                }
                inputBuffer.clear();
                inputBuffer.put(bArr);
                this.mMediaCodec.queueInputBuffer(dequeueInputBuffer, 0, bArr.length, 0, 0);
            }
            bArr = new BufferInfo();
            int dequeueOutputBuffer = this.mMediaCodec.dequeueOutputBuffer(bArr, 0);
            while (dequeueOutputBuffer >= 0) {
                ByteBuffer outputBuffer;
                dequeueInputBuffer = bArr.size;
                if (VERSION.SDK_INT >= 21) {
                    outputBuffer = this.mMediaCodec.getOutputBuffer(dequeueOutputBuffer);
                } else {
                    this.mOutputBuffers = this.mMediaCodec.getOutputBuffers();
                    outputBuffer = this.mOutputBuffers[dequeueOutputBuffer];
                }
                outputBuffer.position(bArr.offset);
                outputBuffer.limit(bArr.offset + dequeueInputBuffer);
                if (this.mCodecString == MimeTypes.AUDIO_AAC) {
                    int i = dequeueInputBuffer + 7;
                    byte[] bArr2 = new byte[i];
                    addADTStoPacket(bArr2, i);
                    outputBuffer.get(bArr2, 7, dequeueInputBuffer);
                    outputBuffer.position(bArr.offset);
                    this.outputStream.write(bArr2, 0, bArr2.length);
                } else if (this.mCodecString == "audio/3gpp" || this.mCodecString == MimeTypes.AUDIO_AMR_WB) {
                    byte[] bArr3 = new byte[dequeueInputBuffer];
                    outputBuffer.get(bArr3, 0, dequeueInputBuffer);
                    outputBuffer.position(bArr.offset);
                    this.outputStream.write(bArr3, 0, bArr3.length);
                }
                this.mMediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                dequeueOutputBuffer = this.mMediaCodec.dequeueOutputBuffer(bArr, 0);
            }
        } catch (byte[] bArr4) {
            Logging.e(this.TAG, "Error when encoding aac file");
            bArr4.printStackTrace();
        }
    }

    private void addADTStoPacket(byte[] bArr, int i) {
        bArr[0] = (byte) -1;
        bArr[1] = (byte) -7;
        bArr[2] = (byte) 84;
        bArr[3] = (byte) (64 + (i >> 11));
        bArr[4] = (byte) ((i & 2047) >> 3);
        bArr[5] = (byte) (((i & 7) << 5) + 31);
        bArr[6] = (byte) -4;
    }

    private void touch(File file) {
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (File file2) {
            file2.printStackTrace();
        }
    }

    public boolean createAACStreaming(int i, int i2, int i3) {
        String str = MimeTypes.AUDIO_AAC;
        try {
            String str2 = this.TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Encoding aac with fs = ");
            stringBuilder.append(i);
            stringBuilder.append(", bitrate = ");
            stringBuilder.append(i3);
            Logging.i(str2, stringBuilder.toString());
            this.mAACEncoder = MediaCodec.createEncoderByType(str);
            this.mAACFormat = MediaFormat.createAudioFormat(str, i, i2);
            int[] iArr = new int[]{2, 5, 39};
            this.mAACFormat.setInteger("aac-profile", 2);
            this.mAACFormat.setInteger("sample-rate", i);
            this.mAACFormat.setInteger("channel-count", i2);
            this.mAACFormat.setInteger("bitrate", i3);
            this.mAACEncoder.configure(this.mAACFormat, null, null, 1);
            if (this.mAACEncoder != 0) {
                this.mAACEncoder.start();
            }
            return true;
        } catch (int i4) {
            Logging.e(this.TAG, "Error when creating aac encode stream");
            i4.printStackTrace();
            return false;
        }
    }

    public boolean setAACEncodeBitrate(int i) {
        String str = this.TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Set hw aac bitrate = ");
        stringBuilder.append(i);
        Logging.w(str, stringBuilder.toString());
        try {
            if (this.mAACEncoder != null) {
                this.mAACEncoder.stop();
                this.mAACFormat.setInteger("bitrate", i);
                this.mAACEncoder.configure(this.mAACFormat, null, null, 1);
                this.mAACEncoder.start();
            }
            return true;
        } catch (int i2) {
            Logging.e(this.TAG, "Error when setting aac encode bitrate");
            i2.printStackTrace();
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
            Logging.e(this.TAG, "Error when releasing aac encode stream");
            e.printStackTrace();
        }
    }

    public int encodeAACFrame(byte[] bArr) {
        int i = 0;
        try {
            int dequeueInputBuffer = this.mAACEncoder.dequeueInputBuffer(2000);
            if (dequeueInputBuffer != -1) {
                ByteBuffer inputBuffer;
                if (VERSION.SDK_INT >= 21) {
                    inputBuffer = this.mAACEncoder.getInputBuffer(dequeueInputBuffer);
                } else {
                    this.mAACInputBuffers = this.mAACEncoder.getInputBuffers();
                    inputBuffer = this.mAACInputBuffers[dequeueInputBuffer];
                }
                inputBuffer.clear();
                inputBuffer.put(bArr);
                this.mAACEncoder.queueInputBuffer(dequeueInputBuffer, 0, bArr.length, 0, 0);
            }
            bArr = new BufferInfo();
            int dequeueOutputBuffer = this.mAACEncoder.dequeueOutputBuffer(bArr, 0);
            if (dequeueOutputBuffer < 0) {
                return 0;
            }
            ByteBuffer outputBuffer;
            int i2;
            int i3 = bArr.size;
            if (VERSION.SDK_INT >= 21) {
                outputBuffer = this.mAACEncoder.getOutputBuffer(dequeueOutputBuffer);
            } else {
                this.mAACOutputBuffers = this.mAACEncoder.getOutputBuffers();
                outputBuffer = this.mAACOutputBuffers[dequeueOutputBuffer];
            }
            if ((bArr.flags & 2) == 2) {
                i2 = 0;
            } else {
                i2 = bArr.size;
            }
            try {
                outputBuffer.position(bArr.offset);
                outputBuffer.limit(bArr.offset + i3);
                this.mAACEncodedBuffer.position(0);
                this.mAACEncodedBuffer.put(outputBuffer);
                this.mAACEncoder.releaseOutputBuffer(dequeueOutputBuffer, false);
                return i2;
            } catch (Exception e) {
                bArr = e;
                i = i2;
                Logging.e(this.TAG, "Error when encoding aac stream");
                bArr.printStackTrace();
                return i;
            }
        } catch (Exception e2) {
            bArr = e2;
            Logging.e(this.TAG, "Error when encoding aac stream");
            bArr.printStackTrace();
            return i;
        }
    }
}
