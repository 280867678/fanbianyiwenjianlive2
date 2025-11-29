package com.amazonaws.auth;

import android.support.v4.media.session.PlaybackStateCompat;
import com.amazonaws.AmazonClientException;
import com.amazonaws.internal.SdkInputStream;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.BinaryUtils;
import com.amazonaws.util.StringUtils;
import com.seven.movie.common.utils.IOUtils;
import java.io.IOException;
import java.io.InputStream;

public final class AwsChunkedEncodingInputStream extends SdkInputStream {
    private static final int BIT_MASK = 255;
    private static final String CHUNK_SIGNATURE_HEADER = ";chunk-signature=";
    private static final String CHUNK_STRING_TO_SIGN_PREFIX = "AWS4-HMAC-SHA256-PAYLOAD";
    private static final String CLRF = "\r\n";
    private static final int DEFAULT_BUFFER_SIZE = 262144;
    private static final int DEFAULT_CHUNK_SIZE = 131072;
    protected static final String DEFAULT_ENCODING = "UTF-8";
    private static final byte[] FINAL_CHUNK = new byte[0];
    private static final int SIGNATURE_LENGTH = 64;
    private static final Log log = LogFactory.getLog(AwsChunkedEncodingInputStream.class);
    private final AWS4Signer aws4Signer;
    private ChunkContentIterator currentChunkIterator;
    private final String dateTime;
    private DecodedStreamBuffer decodedStreamBuffer;
    private final String headerSignature;
    private InputStream is;
    private boolean isAtStart;
    private boolean isTerminating;
    private final byte[] kSigning;
    private final String keyPath;
    private final int maxBufferSize;
    private String priorChunkSignature;

    public boolean markSupported() {
        return true;
    }

    public AwsChunkedEncodingInputStream(InputStream inputStream, byte[] bArr, String str, String str2, String str3, AWS4Signer aWS4Signer) {
        this(inputStream, 262144, bArr, str, str2, str3, aWS4Signer);
    }

    public AwsChunkedEncodingInputStream(InputStream inputStream, int i, byte[] bArr, String str, String str2, String str3, AWS4Signer aWS4Signer) {
        this.is = null;
        this.isAtStart = true;
        this.isTerminating = false;
        if (inputStream instanceof AwsChunkedEncodingInputStream) {
            AwsChunkedEncodingInputStream awsChunkedEncodingInputStream = (AwsChunkedEncodingInputStream) inputStream;
            i = Math.max(awsChunkedEncodingInputStream.maxBufferSize, i);
            this.is = awsChunkedEncodingInputStream.is;
            this.decodedStreamBuffer = awsChunkedEncodingInputStream.decodedStreamBuffer;
        } else {
            this.is = inputStream;
            this.decodedStreamBuffer = null;
        }
        if (i >= 131072) {
            this.maxBufferSize = i;
            this.kSigning = bArr;
            this.dateTime = str;
            this.keyPath = str2;
            this.headerSignature = str3;
            this.priorChunkSignature = str3;
            this.aws4Signer = aWS4Signer;
            return;
        }
        throw new IllegalArgumentException("Max buffer size should not be less than chunk size");
    }

    public int read() throws IOException {
        byte[] bArr = new byte[1];
        int read = read(bArr, 0, 1);
        if (read == -1) {
            return read;
        }
        if (log.isDebugEnabled()) {
            log.debug("One byte read from the stream.");
        }
        return bArr[0] & 255;
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        abortIfNeeded();
        if (bArr == null) {
            throw new NullPointerException();
        } else if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        } else if (i2 == 0) {
            return 0;
        } else {
            ChunkContentIterator chunkContentIterator = this.currentChunkIterator;
            if (chunkContentIterator == null || !chunkContentIterator.hasNext()) {
                if (this.isTerminating) {
                    return -1;
                }
                this.isTerminating = setUpNextChunk();
            }
            bArr = this.currentChunkIterator.read(bArr, i, i2);
            if (bArr > null) {
                this.isAtStart = false;
                if (log.isDebugEnabled() != 0) {
                    i = log;
                    i2 = new StringBuilder();
                    i2.append(bArr);
                    i2.append(" byte read from the stream.");
                    i.debug(i2.toString());
                }
            }
            return bArr;
        }
    }

    public long skip(long j) throws IOException {
        if (j <= 0) {
            return 0;
        }
        int min = (int) Math.min(PlaybackStateCompat.ACTION_SET_REPEAT_MODE, j);
        byte[] bArr = new byte[min];
        long j2 = j;
        while (j2 > 0) {
            int read = read(bArr, 0, min);
            if (read < 0) {
                break;
            }
            j2 -= (long) read;
        }
        return j - j2;
    }

    public synchronized void mark(int i) {
        abortIfNeeded();
        if (this.isAtStart == 0) {
            throw new UnsupportedOperationException("Chunk-encoded stream only supports mark() at the start of the stream.");
        } else if (this.is.markSupported() != 0) {
            if (log.isDebugEnabled() != 0) {
                log.debug("AwsChunkedEncodingInputStream marked at the start of the stream (will directly mark the wrapped stream since it's mark-supported).");
            }
            this.is.mark(Integer.MAX_VALUE);
        } else {
            if (log.isDebugEnabled() != 0) {
                log.debug("AwsChunkedEncodingInputStream marked at the start of the stream (initializing the buffer since the wrapped stream is not mark-supported).");
            }
            this.decodedStreamBuffer = new DecodedStreamBuffer(this.maxBufferSize);
        }
    }

    public synchronized void reset() throws IOException {
        abortIfNeeded();
        this.currentChunkIterator = null;
        this.priorChunkSignature = this.headerSignature;
        if (this.is.markSupported()) {
            if (log.isDebugEnabled()) {
                log.debug("AwsChunkedEncodingInputStream reset (will reset the wrapped stream because it is mark-supported).");
            }
            this.is.reset();
        } else {
            if (log.isDebugEnabled()) {
                log.debug("AwsChunkedEncodingInputStream reset (will use the buffer of the decoded stream).");
            }
            if (this.decodedStreamBuffer != null) {
                this.decodedStreamBuffer.startReadBuffer();
            } else {
                throw new IOException("Cannot reset the stream because the mark is not set.");
            }
        }
        this.currentChunkIterator = null;
        this.isAtStart = true;
        this.isTerminating = false;
    }

    public static long calculateStreamContentLength(long j) {
        if (j >= 0) {
            long j2 = j / 131072;
            j %= 131072;
            return ((j2 * calculateSignedChunkLength(131072)) + (j > 0 ? calculateSignedChunkLength(j) : 0)) + calculateSignedChunkLength(0);
        }
        throw new IllegalArgumentException("Nonnegative content length expected.");
    }

    private static long calculateSignedChunkLength(long j) {
        return (((long) (((Long.toHexString(j).length() + 17) + 64) + 2)) + j) + ((long) 2);
    }

    private boolean setUpNextChunk() throws IOException {
        Object obj = new byte[131072];
        int i = 0;
        while (i < 131072) {
            DecodedStreamBuffer decodedStreamBuffer = this.decodedStreamBuffer;
            int read;
            if (decodedStreamBuffer == null || !decodedStreamBuffer.hasNext()) {
                read = this.is.read(obj, i, 131072 - i);
                if (read == -1) {
                    break;
                }
                DecodedStreamBuffer decodedStreamBuffer2 = this.decodedStreamBuffer;
                if (decodedStreamBuffer2 != null) {
                    decodedStreamBuffer2.buffer(obj, i, read);
                }
                i += read;
            } else {
                read = i + 1;
                obj[i] = this.decodedStreamBuffer.next();
                i = read;
            }
        }
        if (i == 0) {
            this.currentChunkIterator = new ChunkContentIterator(createSignedChunk(FINAL_CHUNK));
            return true;
        }
        byte[] bArr;
        if (i < obj.length) {
            bArr = new byte[i];
            System.arraycopy(obj, 0, bArr, 0, i);
        } else {
            bArr = obj;
        }
        this.currentChunkIterator = new ChunkContentIterator(createSignedChunk(bArr));
        return false;
    }

    private byte[] createSignedChunk(byte[] bArr) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Integer.toHexString(bArr.length));
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("AWS4-HMAC-SHA256-PAYLOAD\n");
        stringBuilder2.append(this.dateTime);
        String str = IOUtils.LINE_SEPARATOR_UNIX;
        stringBuilder2.append(str);
        stringBuilder2.append(this.keyPath);
        stringBuilder2.append(str);
        stringBuilder2.append(this.priorChunkSignature);
        stringBuilder2.append(str);
        stringBuilder2.append(BinaryUtils.toHex(this.aws4Signer.hash("")));
        stringBuilder2.append(str);
        stringBuilder2.append(BinaryUtils.toHex(this.aws4Signer.hash(bArr)));
        String toHex = BinaryUtils.toHex(this.aws4Signer.sign(stringBuilder2.toString(), this.kSigning, SigningAlgorithm.HmacSHA256));
        this.priorChunkSignature = toHex;
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(CHUNK_SIGNATURE_HEADER);
        stringBuilder3.append(toHex);
        stringBuilder.append(stringBuilder3.toString());
        toHex = "\r\n";
        stringBuilder.append(toHex);
        try {
            Object bytes = stringBuilder.toString().getBytes(StringUtils.UTF8);
            Object bytes2 = toHex.getBytes(StringUtils.UTF8);
            Object obj = new byte[((bytes.length + bArr.length) + bytes2.length)];
            System.arraycopy(bytes, 0, obj, 0, bytes.length);
            System.arraycopy(bArr, 0, obj, bytes.length, bArr.length);
            System.arraycopy(bytes2, 0, obj, bytes.length + bArr.length, bytes2.length);
            return obj;
        } catch (byte[] bArr2) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Unable to sign the chunked data. ");
            stringBuilder2.append(bArr2.getMessage());
            throw new AmazonClientException(stringBuilder2.toString(), bArr2);
        }
    }

    protected InputStream getWrappedInputStream() {
        return this.is;
    }
}
