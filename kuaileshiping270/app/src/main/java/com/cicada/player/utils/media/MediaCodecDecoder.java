package com.cicada.player.utils.media;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.text.TextUtils;
import android.view.Surface;
import com.cicada.player.utils.Logger;
import com.cicada.player.utils.NativeUsed;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.video.MediaCodecVideoRenderer;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@NativeUsed
/* loaded from: classes3.dex */
public class MediaCodecDecoder {
    public static int CODEC_CATEGORY_AUDIO = 1;
    public static int CODEC_CATEGORY_VIDEO = 0;
    public static final int ERROR = -1;
    public static final String TAG = "MediaCodecDecoder";
    public static final int TRY_AGAIN = -11;
    public String mMime;
    public static final Object queLock = new Object();
    public static List<String> blackCodecPrefix = new ArrayList();
    public static List<String> blackCodecSuffix = new ArrayList();
    public Map<String, byte[]> mCodecSpecificDataMap = new LinkedHashMap();
    public int mCodecCateGory = CODEC_CATEGORY_VIDEO;
    public MediaCodec mMediaCodec = null;
    public MediaCrypto mediaCrypto = null;
    public boolean forceInsecureDecoder = false;
    public ByteBuffer[] mInputBuffers = null;
    public ByteBuffer[] mOutputBuffers = null;
    public MediaCodec.BufferInfo mBufferInfo = null;
    public boolean started = false;

    private void addCsdInfo(MediaFormat mediaFormat) {
        if (!this.mCodecSpecificDataMap.isEmpty()) {
            for (String str : this.mCodecSpecificDataMap.keySet()) {
                byte[] bArr = this.mCodecSpecificDataMap.get(str);
                if (bArr != null) {
                    ByteBuffer allocate = ByteBuffer.allocate(bArr.length);
                    allocate.put(bArr);
                    allocate.flip();
                    mediaFormat.setByteBuffer(str, allocate);
                }
            }
        }
    }

    private MediaCodec.CryptoInfo createCryptoInfo(EncryptionInfo encryptionInfo) {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        cryptoInfo.key = encryptionInfo.key_id;
        cryptoInfo.iv = encryptionInfo.f114iv;
        List<SubsampleEncryptionInfo> list = encryptionInfo.subsamples;
        if (list != null) {
            int size = list.size();
            cryptoInfo.numSubSamples = size;
            cryptoInfo.numBytesOfClearData = new int[size];
            cryptoInfo.numBytesOfEncryptedData = new int[size];
            for (int i = 0; i < encryptionInfo.subsamples.size(); i++) {
                SubsampleEncryptionInfo subsampleEncryptionInfo = encryptionInfo.subsamples.get(i);
                cryptoInfo.numBytesOfClearData[i] = subsampleEncryptionInfo.bytes_of_clear_data;
                cryptoInfo.numBytesOfEncryptedData[i] = subsampleEncryptionInfo.bytes_of_protected_data;
            }
        }
        if ("cenc".equals(encryptionInfo.scheme) || C1080C.CENC_TYPE_cens.equals(encryptionInfo.scheme)) {
            cryptoInfo.mode = 1;
        } else if (C1080C.CENC_TYPE_cbc1.equals(encryptionInfo.scheme) || C1080C.CENC_TYPE_cbcs.equals(encryptionInfo.scheme)) {
            cryptoInfo.mode = 2;
        }
        if (Build.VERSION.SDK_INT >= 24 && (C1080C.CENC_TYPE_cens.equals(encryptionInfo.scheme) || C1080C.CENC_TYPE_cbcs.equals(encryptionInfo.scheme))) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(encryptionInfo.crypt_byte_block, encryptionInfo.skip_byte_block));
        }
        return cryptoInfo;
    }

    private OutputBufferInfo fillDecodeBufferInfo(int i) {
        OutputBufferInfo outputBufferInfo = new OutputBufferInfo();
        boolean z = false;
        outputBufferInfo.type = 0;
        outputBufferInfo.index = i;
        MediaCodec.BufferInfo bufferInfo = this.mBufferInfo;
        outputBufferInfo.pts = bufferInfo.presentationTimeUs;
        if ((bufferInfo.flags & 4) != 0) {
            z = true;
        }
        outputBufferInfo.eos = z;
        MediaCodec.BufferInfo bufferInfo2 = this.mBufferInfo;
        outputBufferInfo.bufferSize = bufferInfo2.size;
        outputBufferInfo.bufferOffset = bufferInfo2.offset;
        return outputBufferInfo;
    }

    private OutputBufferInfo fillFormatOutputBufferInfo() {
        try {
            MediaFormat outputFormat = this.mMediaCodec.getOutputFormat();
            OutputBufferInfo outputBufferInfo = new OutputBufferInfo();
            outputBufferInfo.type = 1;
            outputBufferInfo.eos = false;
            if (this.mCodecCateGory == CODEC_CATEGORY_VIDEO) {
                outputBufferInfo.videoCropBottom = getFormatInteger(outputFormat, MediaCodecVideoRenderer.KEY_CROP_BOTTOM);
                outputBufferInfo.videoCropLeft = getFormatInteger(outputFormat, MediaCodecVideoRenderer.KEY_CROP_LEFT);
                outputBufferInfo.videoCropRight = getFormatInteger(outputFormat, MediaCodecVideoRenderer.KEY_CROP_RIGHT);
                outputBufferInfo.videoCropTop = getFormatInteger(outputFormat, MediaCodecVideoRenderer.KEY_CROP_TOP);
                outputBufferInfo.videoHeight = getFormatInteger(outputFormat, "width");
                outputBufferInfo.videoWidth = getFormatInteger(outputFormat, "height");
                outputBufferInfo.videoPixelFormat = getFormatInteger(outputFormat, "color-format");
                outputBufferInfo.videoSliceHeight = getFormatInteger(outputFormat, "slice-height");
                outputBufferInfo.videoStride = getFormatInteger(outputFormat, "stride");
            } else {
                outputBufferInfo.audioChannelCount = getFormatInteger(outputFormat, "channel-count");
                outputBufferInfo.audioChannelMask = getFormatInteger(outputFormat, "channel-mask");
                outputBufferInfo.audioSampleRate = getFormatInteger(outputFormat, "sample-rate");
                outputBufferInfo.audioFormat = getFormatInteger(outputFormat, "pcm-encoding");
            }
            return outputBufferInfo;
        } catch (Exception unused) {
            return null;
        }
    }

    private String findDecoderName(MediaFormat mediaFormat) {
        MediaCrypto mediaCrypto = this.mediaCrypto;
        boolean z = false;
        if (mediaCrypto != null && !this.forceInsecureDecoder && mediaCrypto.requiresSecureDecoderComponent(this.mMime)) {
            z = true;
        }
        String decoderName = getDecoderName(mediaFormat, z);
        String str = TAG;
        Logger.m1026d(str, "findDecoderName : " + decoderName + " , secure = " + z);
        return decoderName;
    }

    private String getDecoderName(MediaFormat mediaFormat, boolean z) {
        List<MediaCodecInfo> codecInfos = MediaCodecUtils.getCodecInfos(this.mMime, z, mediaFormat);
        String notBlackCodecName = getNotBlackCodecName(codecInfos);
        return (this.mediaCrypto == null || !TextUtils.isEmpty(notBlackCodecName) || codecInfos.isEmpty()) ? notBlackCodecName : codecInfos.get(0).getName();
    }

    public static int getFormatInteger(MediaFormat mediaFormat, String str) {
        if (mediaFormat.containsKey(str)) {
            return mediaFormat.getInteger(str);
        }
        return -1;
    }

    private String getNotBlackCodecName(List<MediaCodecInfo> list) {
        if (!list.isEmpty()) {
            for (MediaCodecInfo mediaCodecInfo : list) {
                if (!isBlackCodec(mediaCodecInfo)) {
                    return mediaCodecInfo.getName();
                }
            }
        }
        return null;
    }

    public static boolean isBlackCodec(MediaCodecInfo mediaCodecInfo) {
        if (blackCodecPrefix.isEmpty()) {
            blackCodecPrefix.add("OMX.PV.");
            blackCodecPrefix.add("OMX.google.");
            blackCodecPrefix.add("OMX.ARICENT.");
            blackCodecPrefix.add("OMX.SEC.WMV.Decoder");
            blackCodecPrefix.add("OMX.SEC.MP3.Decoder");
            blackCodecPrefix.add("OMX.MTK.VIDEO.DECODER.VC1");
            blackCodecPrefix.add("OMX.SEC.vp8.dec");
        }
        if (blackCodecSuffix.isEmpty()) {
            blackCodecSuffix.add(".sw.dec");
            blackCodecSuffix.add(".hevcswvdec");
        }
        String name = mediaCodecInfo.getName();
        for (String str : blackCodecPrefix) {
            if (name.startsWith(str)) {
                return true;
            }
        }
        for (String str2 : blackCodecSuffix) {
            if (name.endsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    private int queueInputBufferInner(int i, byte[] bArr, long j, boolean z, boolean z2, Object obj) {
        ByteBuffer byteBuffer;
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            return -1;
        }
        ByteBuffer byteBuffer2 = null;
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                byteBuffer = mediaCodec.getInputBuffer(i);
            } else {
                byteBuffer = this.mInputBuffers[i];
            }
            byteBuffer2 = byteBuffer;
        } catch (Exception e) {
            String str = TAG;
            Logger.m1025e(str, "getInputBuffer fail " + e.getMessage());
        }
        if (byteBuffer2 == null) {
            return -1;
        }
        byteBuffer2.clear();
        if (bArr != null) {
            byteBuffer2.put(bArr, 0, bArr.length);
            byteBuffer2.flip();
        }
        int i2 = z ? 2 : 0;
        if (bArr == null) {
            i2 |= 4;
        }
        int i3 = i2;
        try {
            if (z2 && bArr != null) {
                MediaCodec.CryptoInfo createCryptoInfo = createCryptoInfo((EncryptionInfo) obj);
                synchronized (queLock) {
                    this.mMediaCodec.queueSecureInputBuffer(i, 0, createCryptoInfo, j, i3);
                }
            } else if ((i3 & 4) == 4) {
                this.mMediaCodec.queueInputBuffer(i, 0, 0, 0L, i3);
            } else {
                this.mMediaCodec.queueInputBuffer(i, 0, byteBuffer2.limit(), j, i3);
            }
            return 0;
        } catch (Exception e2) {
            String str2 = TAG;
            Logger.m1025e(str2, "queueInputBufferInner  fail " + e2.getLocalizedMessage());
            return -1;
        }
    }

    @NativeUsed
    public int configureAudio(String str, int i, int i2, int i3) {
        String str2 = TAG;
        Logger.m1026d(str2, "--> configureAudio start " + str + i + " , " + i2);
        this.mCodecCateGory = CODEC_CATEGORY_AUDIO;
        this.mMime = str;
        MediaFormat createAudioFormat = MediaFormat.createAudioFormat(str, i, i2);
        createAudioFormat.setInteger("is-adts", i3);
        addCsdInfo(createAudioFormat);
        String findDecoderName = findDecoderName(createAudioFormat);
        if (TextUtils.isEmpty(findDecoderName)) {
            String str3 = TAG;
            Logger.m1025e(str3, "not found codec : " + str);
            return -12;
        }
        try {
            this.mMediaCodec = MediaCodec.createByCodecName(findDecoderName);
        } catch (IOException unused) {
        }
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            String str4 = TAG;
            Logger.m1025e(str4, "createByCodecName fail : " + findDecoderName);
            return -13;
        }
        try {
            mediaCodec.configure(createAudioFormat, (Surface) null, this.mediaCrypto, 0);
            return 0;
        } catch (Exception e) {
            String str5 = TAG;
            Logger.m1025e(str5, "configure fail : " + e.getMessage());
            return -14;
        }
    }

    @NativeUsed
    public int configureVideo(String str, int i, int i2, int i3, Object obj) {
        String str2 = TAG;
        Logger.m1026d(str2, "--> configureVideo start " + str + ", " + i + ", " + i2 + ", " + obj);
        this.mCodecCateGory = CODEC_CATEGORY_VIDEO;
        this.mMime = str;
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat(str, i, i2);
        addCsdInfo(createVideoFormat);
        if (i3 != 0) {
            createVideoFormat.setInteger("rotation-degrees", i3);
        }
        String findDecoderName = findDecoderName(createVideoFormat);
        if (TextUtils.isEmpty(findDecoderName)) {
            String str3 = TAG;
            Logger.m1025e(str3, "not found video codec : " + str);
            return -12;
        }
        try {
            this.mMediaCodec = MediaCodec.createByCodecName(findDecoderName);
        } catch (IOException unused) {
        }
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            String str4 = TAG;
            Logger.m1025e(str4, "createByCodecName fail : " + findDecoderName);
            return -13;
        }
        try {
            if (obj instanceof Surface) {
                mediaCodec.configure(createVideoFormat, (Surface) obj, this.mediaCrypto, 0);
            } else {
                mediaCodec.configure(createVideoFormat, (Surface) null, this.mediaCrypto, 0);
            }
            return 0;
        } catch (Exception e) {
            String str5 = TAG;
            Logger.m1025e(str5, "configure fail : " + e.getMessage());
            return -14;
        }
    }

    @NativeUsed
    public int dequeueInputBufferIndex(long j) {
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            return -1;
        }
        try {
            int dequeueInputBuffer = mediaCodec.dequeueInputBuffer(j);
            if (dequeueInputBuffer >= 0) {
                return dequeueInputBuffer;
            }
            return -11;
        } catch (Exception e) {
            String str = TAG;
            Logger.m1025e(str, "dequeueInputBufferIndex fail " + e.getMessage());
            return -1;
        }
    }

    @NativeUsed
    public int dequeueOutputBufferIndex(long j) {
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            return -1;
        }
        try {
            int dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(this.mBufferInfo, j);
            if (dequeueOutputBuffer >= 0) {
                return dequeueOutputBuffer;
            }
            if (dequeueOutputBuffer == -1) {
                return -11;
            }
            if (dequeueOutputBuffer == -2) {
                return dequeueOutputBuffer;
            }
            if (dequeueOutputBuffer != -3) {
                return -1;
            }
            if (Build.VERSION.SDK_INT < 21) {
                this.mOutputBuffers = this.mMediaCodec.getOutputBuffers();
            }
            return dequeueOutputBuffer;
        } catch (Exception e) {
            String str = TAG;
            Logger.m1025e(str, "dequeueOutputBufferIndex fail " + e.getMessage());
            return -1;
        }
    }

    @NativeUsed
    public int flush() {
        Logger.m1026d(TAG, "--> flush start");
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            Logger.m1025e(TAG, "mMediaCodec  null ");
            return -1;
        }
        try {
            mediaCodec.flush();
            return 0;
        } catch (Exception e) {
            String str = TAG;
            Logger.m1025e(str, "flush  fail " + e.getMessage());
            return 0;
        }
    }

    @NativeUsed
    public Object getOutBuffer(int i) {
        ByteBuffer byteBuffer;
        if (i < 0) {
            return null;
        }
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                byteBuffer = this.mMediaCodec.getOutputBuffer(i);
            } else {
                byteBuffer = this.mOutputBuffers[i];
            }
            return byteBuffer;
        } catch (Exception e) {
            String str = TAG;
            Logger.m1025e(str, "getOutBuffer fail " + e.getMessage());
            return null;
        }
    }

    @NativeUsed
    public Object getOutputBufferInfo(int i) {
        if (i == -2) {
            return fillFormatOutputBufferInfo();
        }
        if (i >= 0) {
            return fillDecodeBufferInfo(i);
        }
        return null;
    }

    @NativeUsed
    public int queueInputBuffer(int i, byte[] bArr, long j, boolean z) {
        return queueInputBufferInner(i, bArr, j, z, false, null);
    }

    @NativeUsed
    public int queueSecureInputBuffer(int i, byte[] bArr, Object obj, long j, boolean z) {
        return queueInputBufferInner(i, bArr, j, z, true, obj);
    }

    @NativeUsed
    public int release() {
        Logger.m1026d(TAG, "--> release ");
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            return -1;
        }
        mediaCodec.release();
        this.mMediaCodec = null;
        MediaCrypto mediaCrypto = this.mediaCrypto;
        if (mediaCrypto == null) {
            return 0;
        }
        mediaCrypto.release();
        return 0;
    }

    @NativeUsed
    public int releaseOutputBuffer(int i, boolean z) {
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            return -1;
        }
        try {
            mediaCodec.releaseOutputBuffer(i, z);
            return 0;
        } catch (Exception e) {
            String str = TAG;
            Logger.m1025e(str, "releaseOutputBuffer fail " + e.getMessage());
            return -1;
        }
    }

    @NativeUsed
    public void setCodecSpecificData(Object obj) {
        String str = TAG;
        Logger.m1026d(str, "--> setCodecSpecificData datas " + obj);
        this.mCodecSpecificDataMap.clear();
        if (obj != null) {
            this.mCodecSpecificDataMap.putAll((LinkedHashMap) obj);
        }
    }

    @NativeUsed
    public boolean setDrmInfo(String str, byte[] bArr) {
        String str2 = TAG;
        Logger.m1026d(str2, "--> setDrmInfo uuid " + str);
        try {
            this.mediaCrypto = new MediaCrypto(UUID.fromString(str), bArr);
            return true;
        } catch (Exception e) {
            String str3 = TAG;
            Logger.m1025e(str3, "createMediaCrypto failed: " + e.getMessage());
            return false;
        }
    }

    @NativeUsed
    public void setForceInsecureDecoder(boolean z) {
        String str = TAG;
        Logger.m1026d(str, "--> setForceInsecureDecoder  " + z);
        this.forceInsecureDecoder = z;
    }

    @NativeUsed
    public int start() {
        Logger.m1026d(TAG, "--> start ");
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            Logger.m1025e(TAG, "mMediaCodec  null ");
            return -1;
        }
        try {
            mediaCodec.start();
            this.started = true;
            if (Build.VERSION.SDK_INT < 21) {
                try {
                    this.mInputBuffers = this.mMediaCodec.getInputBuffers();
                } catch (Exception e) {
                    String str = TAG;
                    Logger.m1025e(str, "getInputBuffers  fail : " + e.getMessage());
                }
                try {
                    this.mOutputBuffers = this.mMediaCodec.getOutputBuffers();
                } catch (Exception e2) {
                    String str2 = TAG;
                    Logger.m1025e(str2, "getOutputBuffers  fail : " + e2.getMessage());
                }
            }
            this.mBufferInfo = new MediaCodec.BufferInfo();
            return 0;
        } catch (Exception e3) {
            String str3 = TAG;
            Logger.m1025e(str3, this.mMediaCodec.getName() + " start fail : " + e3.getMessage());
            return -1;
        }
    }

    public int stop() {
        Logger.m1026d(TAG, "--> stop start");
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            return -1;
        }
        if (!this.started) {
            return 0;
        }
        try {
            mediaCodec.stop();
            return 0;
        } catch (Exception e) {
            String str = TAG;
            Logger.m1025e(str, "stop fail " + e.getMessage());
            return -1;
        }
    }
}
