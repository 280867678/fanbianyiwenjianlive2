package io.agora.rtc.audio;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCodec.BufferInfo;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build.VERSION;
import com.google.android.exoplayer2.util.MimeTypes;
import io.agora.rtc.internal.Logging;
import java.nio.ByteBuffer;

public class MediaCodecAudioDecoder {
    private static int HTTP_REQUEST_TIMEOUT = 400;
    private static int MAX_DECODER_RETRY_COUNT = 300;
    private String TAG = "MediaCodec Audio Decoder";
    private boolean eoInputStream = false;
    private boolean eoOutputStream = false;
    private MediaCodec mAACDecoder = null;
    private ByteBuffer mAACOutputBuffer = ByteBuffer.allocateDirect(4096);
    private int mChannels = 2;
    private Context mContext = null;
    private boolean mDecodedDataReady = false;
    private ByteBuffer mDecodedRAWBuffer;
    private MediaExtractor mExtractor = null;
    private long mFileLength;
    private ByteBuffer[] mInputBuffers;
    private MediaCodec mMediaCodec = null;
    private ByteBuffer[] mOutputBuffers;
    private int mRetryCount = 0;
    private int mSampleRate = 44100;
    private MediaFormat mTrackFormat = null;

    public boolean createStreaming(java.lang.String r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r7 = this;
        r0 = 0;
        r1 = r7.TAG;	 Catch:{ Exception -> 0x0139 }
        r2 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0139 }
        r2.<init>();	 Catch:{ Exception -> 0x0139 }
        r3 = "Try to decode audio file : ";	 Catch:{ Exception -> 0x0139 }
        r2.append(r3);	 Catch:{ Exception -> 0x0139 }
        r2.append(r8);	 Catch:{ Exception -> 0x0139 }
        r2 = r2.toString();	 Catch:{ Exception -> 0x0139 }
        io.agora.rtc.internal.Logging.i(r1, r2);	 Catch:{ Exception -> 0x0139 }
        r7.mRetryCount = r0;	 Catch:{ Exception -> 0x0139 }
        r1 = "/assets/";	 Catch:{ Exception -> 0x0139 }
        r1 = r8.startsWith(r1);	 Catch:{ Exception -> 0x0139 }
        r2 = r8.toLowerCase();	 Catch:{ Exception -> 0x0139 }
        r3 = "http";	 Catch:{ Exception -> 0x0139 }
        r2 = r2.startsWith(r3);	 Catch:{ Exception -> 0x0139 }
        r3 = new android.media.MediaExtractor;	 Catch:{ Exception -> 0x0139 }
        r3.<init>();	 Catch:{ Exception -> 0x0139 }
        r7.mExtractor = r3;	 Catch:{ Exception -> 0x0139 }
        if (r1 == 0) goto L_0x0059;	 Catch:{ Exception -> 0x0139 }
    L_0x0032:
        r1 = r7.mContext;	 Catch:{ Exception -> 0x0139 }
        if (r1 != 0) goto L_0x0037;	 Catch:{ Exception -> 0x0139 }
    L_0x0036:
        return r0;	 Catch:{ Exception -> 0x0139 }
    L_0x0037:
        r1 = r7.mContext;	 Catch:{ Exception -> 0x0139 }
        r1 = r1.getAssets();	 Catch:{ Exception -> 0x0139 }
        r2 = 8;	 Catch:{ Exception -> 0x0139 }
        r8 = r8.substring(r2);	 Catch:{ Exception -> 0x0139 }
        r8 = r1.openFd(r8);	 Catch:{ Exception -> 0x0139 }
        r1 = r7.mExtractor;	 Catch:{ Exception -> 0x0139 }
        r2 = r8.getFileDescriptor();	 Catch:{ Exception -> 0x0139 }
        r3 = r8.getStartOffset();	 Catch:{ Exception -> 0x0139 }
        r5 = r8.getLength();	 Catch:{ Exception -> 0x0139 }
        r1.setDataSource(r2, r3, r5);	 Catch:{ Exception -> 0x0139 }
        goto L_0x00b8;
    L_0x0059:
        if (r2 == 0) goto L_0x00b3;
    L_0x005b:
        java.net.HttpURLConnection.setFollowRedirects(r0);	 Catch:{ SocketTimeoutException -> 0x009c, IOException -> 0x0085 }
        r1 = new java.net.URL;	 Catch:{ SocketTimeoutException -> 0x009c, IOException -> 0x0085 }
        r1.<init>(r8);	 Catch:{ SocketTimeoutException -> 0x009c, IOException -> 0x0085 }
        r1 = r1.openConnection();	 Catch:{ SocketTimeoutException -> 0x009c, IOException -> 0x0085 }
        r1 = (java.net.HttpURLConnection) r1;	 Catch:{ SocketTimeoutException -> 0x009c, IOException -> 0x0085 }
        r2 = HTTP_REQUEST_TIMEOUT;	 Catch:{ SocketTimeoutException -> 0x009c, IOException -> 0x0085 }
        r1.setConnectTimeout(r2);	 Catch:{ SocketTimeoutException -> 0x009c, IOException -> 0x0085 }
        r2 = HTTP_REQUEST_TIMEOUT;	 Catch:{ SocketTimeoutException -> 0x009c, IOException -> 0x0085 }
        r1.setReadTimeout(r2);	 Catch:{ SocketTimeoutException -> 0x009c, IOException -> 0x0085 }
        r1.connect();	 Catch:{ SocketTimeoutException -> 0x009c, IOException -> 0x0085 }
        r1 = r1.getResponseCode();	 Catch:{ SocketTimeoutException -> 0x009c, IOException -> 0x0085 }
        r2 = 200; // 0xc8 float:2.8E-43 double:9.9E-322;	 Catch:{ SocketTimeoutException -> 0x009c, IOException -> 0x0085 }
        if (r1 != r2) goto L_0x0084;	 Catch:{ SocketTimeoutException -> 0x009c, IOException -> 0x0085 }
    L_0x007e:
        r1 = r7.mExtractor;	 Catch:{ SocketTimeoutException -> 0x009c, IOException -> 0x0085 }
        r1.setDataSource(r8);	 Catch:{ SocketTimeoutException -> 0x009c, IOException -> 0x0085 }
        goto L_0x00b8;
    L_0x0084:
        return r0;
    L_0x0085:
        r1 = r7.TAG;	 Catch:{ Exception -> 0x0139 }
        r2 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0139 }
        r2.<init>();	 Catch:{ Exception -> 0x0139 }
        r3 = "Connect IOException on URL : ";	 Catch:{ Exception -> 0x0139 }
        r2.append(r3);	 Catch:{ Exception -> 0x0139 }
        r2.append(r8);	 Catch:{ Exception -> 0x0139 }
        r8 = r2.toString();	 Catch:{ Exception -> 0x0139 }
        io.agora.rtc.internal.Logging.e(r1, r8);	 Catch:{ Exception -> 0x0139 }
        return r0;	 Catch:{ Exception -> 0x0139 }
    L_0x009c:
        r1 = r7.TAG;	 Catch:{ Exception -> 0x0139 }
        r2 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0139 }
        r2.<init>();	 Catch:{ Exception -> 0x0139 }
        r3 = "Connect timeout on URL : ";	 Catch:{ Exception -> 0x0139 }
        r2.append(r3);	 Catch:{ Exception -> 0x0139 }
        r2.append(r8);	 Catch:{ Exception -> 0x0139 }
        r8 = r2.toString();	 Catch:{ Exception -> 0x0139 }
        io.agora.rtc.internal.Logging.e(r1, r8);	 Catch:{ Exception -> 0x0139 }
        return r0;	 Catch:{ Exception -> 0x0139 }
    L_0x00b3:
        r1 = r7.mExtractor;	 Catch:{ Exception -> 0x0139 }
        r1.setDataSource(r8);	 Catch:{ Exception -> 0x0139 }
    L_0x00b8:
        r8 = r7.mExtractor;	 Catch:{ Exception -> 0x0139 }
        r8 = r8.getTrackCount();	 Catch:{ Exception -> 0x0139 }
        r1 = 0;	 Catch:{ Exception -> 0x0139 }
    L_0x00bf:
        if (r1 >= r8) goto L_0x00c9;	 Catch:{ Exception -> 0x0139 }
    L_0x00c1:
        r2 = r7.mExtractor;	 Catch:{ Exception -> 0x0139 }
        r2.unselectTrack(r1);	 Catch:{ Exception -> 0x0139 }
        r1 = r1 + 1;	 Catch:{ Exception -> 0x0139 }
        goto L_0x00bf;	 Catch:{ Exception -> 0x0139 }
    L_0x00c9:
        r1 = 0;	 Catch:{ Exception -> 0x0139 }
    L_0x00ca:
        if (r1 >= r8) goto L_0x00fb;	 Catch:{ Exception -> 0x0139 }
    L_0x00cc:
        r2 = r7.mExtractor;	 Catch:{ Exception -> 0x0139 }
        r2 = r2.getTrackFormat(r1);	 Catch:{ Exception -> 0x0139 }
        r7.mTrackFormat = r2;	 Catch:{ Exception -> 0x0139 }
        r2 = r7.mTrackFormat;	 Catch:{ Exception -> 0x0139 }
        r3 = "mime";	 Catch:{ Exception -> 0x0139 }
        r2 = r2.getString(r3);	 Catch:{ Exception -> 0x0139 }
        r3 = "audio/";	 Catch:{ Exception -> 0x0139 }
        r3 = r2.contains(r3);	 Catch:{ Exception -> 0x0139 }
        if (r3 == 0) goto L_0x00f8;	 Catch:{ Exception -> 0x0139 }
    L_0x00e4:
        r8 = r7.mExtractor;	 Catch:{ Exception -> 0x0139 }
        r8.selectTrack(r1);	 Catch:{ Exception -> 0x0139 }
        r8 = android.media.MediaCodec.createDecoderByType(r2);	 Catch:{ Exception -> 0x0139 }
        r7.mMediaCodec = r8;	 Catch:{ Exception -> 0x0139 }
        r8 = r7.mMediaCodec;	 Catch:{ Exception -> 0x0139 }
        r1 = r7.mTrackFormat;	 Catch:{ Exception -> 0x0139 }
        r2 = 0;	 Catch:{ Exception -> 0x0139 }
        r8.configure(r1, r2, r2, r0);	 Catch:{ Exception -> 0x0139 }
        goto L_0x00fb;	 Catch:{ Exception -> 0x0139 }
    L_0x00f8:
        r1 = r1 + 1;	 Catch:{ Exception -> 0x0139 }
        goto L_0x00ca;	 Catch:{ Exception -> 0x0139 }
    L_0x00fb:
        r8 = r7.mMediaCodec;	 Catch:{ Exception -> 0x0139 }
        if (r8 == 0) goto L_0x0104;	 Catch:{ Exception -> 0x0139 }
    L_0x00ff:
        r8 = r7.mMediaCodec;	 Catch:{ Exception -> 0x0139 }
        r8.start();	 Catch:{ Exception -> 0x0139 }
    L_0x0104:
        r8 = r7.mTrackFormat;	 Catch:{ Exception -> 0x0139 }
        r1 = "channel-count";	 Catch:{ Exception -> 0x0139 }
        r8 = r8.getInteger(r1);	 Catch:{ Exception -> 0x0139 }
        r7.mChannels = r8;	 Catch:{ Exception -> 0x0139 }
        r8 = r7.mTrackFormat;	 Catch:{ Exception -> 0x0139 }
        r1 = "sample-rate";	 Catch:{ Exception -> 0x0139 }
        r8 = r8.getInteger(r1);	 Catch:{ Exception -> 0x0139 }
        r7.mSampleRate = r8;	 Catch:{ Exception -> 0x0139 }
        r8 = r7.mSampleRate;	 Catch:{ Exception -> 0x0139 }
        r1 = 22050; // 0x5622 float:3.0899E-41 double:1.0894E-319;	 Catch:{ Exception -> 0x0139 }
        if (r8 != r1) goto L_0x0123;	 Catch:{ Exception -> 0x0139 }
    L_0x011e:
        r8 = 22000; // 0x55f0 float:3.0829E-41 double:1.08694E-319;	 Catch:{ Exception -> 0x0139 }
        r7.mSampleRate = r8;	 Catch:{ Exception -> 0x0139 }
        goto L_0x012d;	 Catch:{ Exception -> 0x0139 }
    L_0x0123:
        r8 = r7.mSampleRate;	 Catch:{ Exception -> 0x0139 }
        r1 = 11025; // 0x2b11 float:1.545E-41 double:5.447E-320;	 Catch:{ Exception -> 0x0139 }
        if (r8 != r1) goto L_0x012d;	 Catch:{ Exception -> 0x0139 }
    L_0x0129:
        r8 = 11000; // 0x2af8 float:1.5414E-41 double:5.4347E-320;	 Catch:{ Exception -> 0x0139 }
        r7.mSampleRate = r8;	 Catch:{ Exception -> 0x0139 }
    L_0x012d:
        r8 = r7.mTrackFormat;	 Catch:{ Exception -> 0x0139 }
        r1 = "durationUs";	 Catch:{ Exception -> 0x0139 }
        r1 = r8.getLong(r1);	 Catch:{ Exception -> 0x0139 }
        r7.mFileLength = r1;	 Catch:{ Exception -> 0x0139 }
        r8 = 1;
        return r8;
    L_0x0139:
        r8 = move-exception;
        r1 = r7.TAG;
        r2 = "Error when creating aac audio file decoder";
        io.agora.rtc.internal.Logging.e(r1, r2);
        r8.printStackTrace();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.audio.MediaCodecAudioDecoder.createStreaming(java.lang.String):boolean");
    }

    public int getChannelCount() {
        return this.mChannels;
    }

    public int getSampleRate() {
        return this.mSampleRate;
    }

    public long getFileLength() {
        return this.mFileLength;
    }

    public long getCurrentFilePosition() {
        return this.mExtractor.getSampleTime();
    }

    public void setCurrentFilePosition(long j) {
        this.mExtractor.seekTo(j, 2);
    }

    public boolean getDecodeDataReadyFlag() {
        return this.mDecodedDataReady;
    }

    public void releaseStreaming() {
        try {
            if (this.mMediaCodec != null) {
                this.mMediaCodec.stop();
                this.mMediaCodec.release();
                this.mMediaCodec = null;
            }
            if (this.mExtractor != null) {
                this.mExtractor.release();
                this.mExtractor = null;
            }
        } catch (Exception e) {
            Logging.e(this.TAG, "Error when releasing audio file stream");
            e.printStackTrace();
        }
        this.eoOutputStream = false;
        this.eoInputStream = false;
    }

    public void rewindStreaming() {
        try {
            this.mExtractor.seekTo(0, 1);
            this.mMediaCodec.flush();
        } catch (Exception e) {
            Logging.e(this.TAG, "Error when rewinding audio file stream");
            e.printStackTrace();
        }
        this.eoInputStream = false;
        this.eoOutputStream = false;
        this.mDecodedDataReady = false;
    }

    public boolean decodeFrame() {
        try {
            if (!this.eoInputStream) {
                int dequeueInputBuffer = this.mMediaCodec.dequeueInputBuffer(0);
                if (dequeueInputBuffer >= 0) {
                    ByteBuffer inputBuffer;
                    int i;
                    if (VERSION.SDK_INT >= 21) {
                        inputBuffer = this.mMediaCodec.getInputBuffer(dequeueInputBuffer);
                    } else {
                        this.mInputBuffers = this.mMediaCodec.getInputBuffers();
                        inputBuffer = this.mInputBuffers[dequeueInputBuffer];
                    }
                    int readSampleData = this.mExtractor.readSampleData(inputBuffer, 0);
                    if (readSampleData <= 0) {
                        this.eoInputStream = true;
                        i = 0;
                    } else {
                        i = readSampleData;
                    }
                    long sampleTime = this.mExtractor.getSampleTime();
                    readSampleData = this.mExtractor.getSampleFlags();
                    if (this.eoInputStream) {
                        readSampleData |= 4;
                    }
                    this.mMediaCodec.queueInputBuffer(dequeueInputBuffer, 0, i, sampleTime, readSampleData);
                    this.mExtractor.advance();
                }
            }
            if (!this.eoOutputStream) {
                BufferInfo bufferInfo = new BufferInfo();
                int dequeueOutputBuffer = this.mMediaCodec.dequeueOutputBuffer(bufferInfo, 0);
                this.mDecodedDataReady = false;
                if (!(dequeueOutputBuffer == -3 || dequeueOutputBuffer == -2)) {
                    if (dequeueOutputBuffer != -1) {
                        this.mRetryCount = 0;
                        if (dequeueOutputBuffer >= 0) {
                            if ((bufferInfo.flags & 4) == 4) {
                                this.eoOutputStream = true;
                            }
                            if (VERSION.SDK_INT >= 21) {
                                cloneByteBuffer(this.mMediaCodec.getOutputBuffer(dequeueOutputBuffer));
                            } else {
                                this.mOutputBuffers = this.mMediaCodec.getOutputBuffers();
                                cloneByteBufferByLength(this.mOutputBuffers[dequeueOutputBuffer], bufferInfo.size);
                            }
                            this.mMediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                            this.mDecodedDataReady = true;
                        }
                    } else {
                        this.mRetryCount++;
                        if (this.mRetryCount >= MAX_DECODER_RETRY_COUNT) {
                            String str = this.TAG;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("EAGAIN count=");
                            stringBuilder.append(this.mRetryCount);
                            stringBuilder.append(" presentationTimeUs=");
                            stringBuilder.append(bufferInfo.presentationTimeUs);
                            stringBuilder.append(" totalUs=");
                            stringBuilder.append(this.mFileLength);
                            stringBuilder.append(" Force EOS");
                            Logging.e(str, stringBuilder.toString());
                            this.eoOutputStream = true;
                        }
                    }
                }
            }
        } catch (Exception e) {
            Logging.e(this.TAG, "Error when decoding audio file stream");
            e.printStackTrace();
        }
        return this.eoOutputStream;
    }

    private boolean checkInfoChange() {
        if (VERSION.SDK_INT < 19) {
            return false;
        }
        try {
            boolean z;
            MediaFormat outputFormat = this.mMediaCodec.getOutputFormat();
            int integer = outputFormat.getInteger("sample-rate");
            if (integer == 22050) {
                integer = 22000;
            } else if (integer == 11025) {
                integer = 11000;
            }
            int integer2 = outputFormat.getInteger("channel-count");
            if (this.mSampleRate == integer) {
                if (this.mChannels == integer2) {
                    z = false;
                    this.mSampleRate = integer;
                    this.mChannels = integer2;
                    return z;
                }
            }
            z = true;
            this.mSampleRate = integer;
            this.mChannels = integer2;
            return z;
        } catch (Exception e) {
            Logging.e(this.TAG, "Error when checking file's new format");
            e.printStackTrace();
            return false;
        }
    }

    private void cloneByteBuffer(ByteBuffer byteBuffer) {
        try {
            if (this.mDecodedRAWBuffer == null || this.mDecodedRAWBuffer.limit() != byteBuffer.limit()) {
                if (this.mDecodedRAWBuffer != null) {
                    this.mDecodedRAWBuffer.clear();
                    this.mDecodedRAWBuffer = null;
                }
                this.mDecodedRAWBuffer = ByteBuffer.allocateDirect(byteBuffer.limit());
            }
            this.mDecodedRAWBuffer.position(0);
            this.mDecodedRAWBuffer.put(byteBuffer);
        } catch (ByteBuffer byteBuffer2) {
            byteBuffer2.printStackTrace();
        }
    }

    private void cloneByteBufferByLength(ByteBuffer byteBuffer, int i) {
        try {
            if (this.mDecodedRAWBuffer == null || this.mDecodedRAWBuffer.capacity() < i) {
                if (this.mDecodedRAWBuffer != null) {
                    this.mDecodedRAWBuffer.clear();
                    this.mDecodedRAWBuffer = null;
                }
                this.mDecodedRAWBuffer = ByteBuffer.allocateDirect(i);
            }
            this.mDecodedRAWBuffer.position(0);
            byteBuffer.limit(i);
            this.mDecodedRAWBuffer.put(byteBuffer);
        } catch (ByteBuffer byteBuffer2) {
            byteBuffer2.printStackTrace();
        }
    }

    public boolean checkAACSupported() {
        boolean z = false;
        try {
            CharSequence charSequence = "nvidia";
            int i;
            if (VERSION.SDK_INT >= 21) {
                for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                    if (!mediaCodecInfo.isEncoder()) {
                        if (mediaCodecInfo.getName().toLowerCase().contains(charSequence)) {
                            break;
                        }
                    }
                }
            } else {
                int codecCount = MediaCodecList.getCodecCount();
                for (i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder()) {
                        if (codecInfoAt.getName().toLowerCase().contains(charSequence)) {
                            break;
                        }
                    }
                }
            }
            z = true;
            return z;
        } catch (Exception e) {
            Logging.e(this.TAG, "Error when checking aac codec availability");
            e.printStackTrace();
            return false;
        }
    }

    public boolean createAACStreaming(int i) {
        String str = MimeTypes.AUDIO_AAC;
        try {
            this.mAACDecoder = MediaCodec.createDecoderByType(str);
            MediaFormat createAudioFormat = MediaFormat.createAudioFormat(str, i, 1);
            createAudioFormat.setInteger("sample-rate", i);
            createAudioFormat.setInteger("channel-count", 1);
            String str2 = "csd-0";
            createAudioFormat.setByteBuffer(str2, ByteBuffer.wrap(new byte[]{(byte) 18, (byte) -120}));
            this.mAACDecoder.configure(createAudioFormat, null, null, 0);
            if (this.mAACDecoder != 0) {
                this.mAACDecoder.start();
            }
            return true;
        } catch (int i2) {
            Logging.e(this.TAG, "Error when creating aac decode stream");
            i2.printStackTrace();
            return false;
        }
    }

    public void releaseAACStreaming() {
        try {
            if (this.mAACDecoder != null) {
                this.mAACDecoder.stop();
                this.mAACDecoder.release();
                this.mAACDecoder = null;
            }
        } catch (Exception e) {
            Logging.e(this.TAG, "Error when releasing aac decode stream");
            e.printStackTrace();
        }
    }

    public int decodeAACFrame(byte[] bArr) {
        boolean z = false;
        try {
            int dequeueInputBuffer = this.mAACDecoder.dequeueInputBuffer(200);
            if (dequeueInputBuffer >= 0) {
                ByteBuffer inputBuffer;
                if (VERSION.SDK_INT >= 21) {
                    inputBuffer = this.mAACDecoder.getInputBuffer(dequeueInputBuffer);
                } else {
                    inputBuffer = this.mAACDecoder.getInputBuffers()[dequeueInputBuffer];
                }
                inputBuffer.clear();
                inputBuffer.put(bArr);
                this.mAACDecoder.queueInputBuffer(dequeueInputBuffer, 0, bArr.length, 0, 0);
            }
            bArr = new BufferInfo();
            int dequeueOutputBuffer = this.mAACDecoder.dequeueOutputBuffer(bArr, 0);
            if (dequeueOutputBuffer == -3 || dequeueOutputBuffer == -2 || dequeueOutputBuffer == -1 || dequeueOutputBuffer < 0) {
                return null;
            }
            ByteBuffer outputBuffer;
            if (VERSION.SDK_INT >= 21) {
                outputBuffer = this.mAACDecoder.getOutputBuffer(dequeueOutputBuffer);
            } else {
                outputBuffer = this.mAACDecoder.getOutputBuffers()[dequeueOutputBuffer];
            }
            bArr = bArr.size;
            try {
                this.mAACOutputBuffer.position(0);
                outputBuffer.limit(bArr);
                this.mAACOutputBuffer.put(outputBuffer);
                this.mAACDecoder.releaseOutputBuffer(dequeueOutputBuffer, false);
                return bArr;
            } catch (Exception e) {
                Exception exception = e;
                z = bArr;
                bArr = exception;
                Logging.e(this.TAG, "Error when decoding aac stream");
                bArr.printStackTrace();
                return z;
            }
        } catch (Exception e2) {
            bArr = e2;
            Logging.e(this.TAG, "Error when decoding aac stream");
            bArr.printStackTrace();
            return z;
        }
    }
}
