package com.googlecode.mp4parser.boxes.cenc;

import com.google.android.exoplayer2.C;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.util.CastUtils;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

class CencEncryptingSampleList$EncryptedSampleImpl implements Sample {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final SecretKey cek;
    private final CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat;
    private final Cipher cipher;
    private final Sample clearSample;
    final /* synthetic */ CencEncryptingSampleList this$0;

    static {
        Class cls = CencEncryptingSampleList.class;
    }

    private CencEncryptingSampleList$EncryptedSampleImpl(CencEncryptingSampleList cencEncryptingSampleList, Sample sample, CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat, Cipher cipher, SecretKey secretKey) {
        this.this$0 = cencEncryptingSampleList;
        this.clearSample = sample;
        this.cencSampleAuxiliaryDataFormat = cencSampleAuxiliaryDataFormat;
        this.cipher = cipher;
        this.cek = secretKey;
    }

    public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
        ByteBuffer byteBuffer = (ByteBuffer) this.clearSample.asByteBuffer().rewind();
        this.this$0.initCipher(this.cencSampleAuxiliaryDataFormat.iv, this.cek);
        try {
            int i = 0;
            byte[] bArr;
            int length;
            if (this.cencSampleAuxiliaryDataFormat.pairs == null || this.cencSampleAuxiliaryDataFormat.pairs.length <= 0) {
                bArr = new byte[byteBuffer.limit()];
                byteBuffer.get(bArr);
                if (C.CENC_TYPE_cbc1.equals(CencEncryptingSampleList.access$100(this.this$0))) {
                    length = (bArr.length / 16) * 16;
                    writableByteChannel.write(ByteBuffer.wrap(this.cipher.doFinal(bArr, 0, length)));
                    writableByteChannel.write(ByteBuffer.wrap(bArr, length, bArr.length - length));
                } else if (C.CENC_TYPE_cenc.equals(CencEncryptingSampleList.access$100(this.this$0))) {
                    writableByteChannel.write(ByteBuffer.wrap(this.cipher.doFinal(bArr)));
                }
            } else {
                bArr = new byte[byteBuffer.limit()];
                byteBuffer.get(bArr);
                Pair[] pairArr = this.cencSampleAuxiliaryDataFormat.pairs;
                int length2 = pairArr.length;
                length = 0;
                while (i < length2) {
                    Pair pair = pairArr[i];
                    int clear = length + pair.clear();
                    if (pair.encrypted() > 0) {
                        this.cipher.update(bArr, clear, CastUtils.l2i(pair.encrypted()), bArr, clear);
                        length = (int) (((long) clear) + pair.encrypted());
                    } else {
                        length = clear;
                    }
                    i++;
                }
                writableByteChannel.write(ByteBuffer.wrap(bArr));
            }
            byteBuffer.rewind();
        } catch (WritableByteChannel writableByteChannel2) {
            throw new RuntimeException(writableByteChannel2);
        } catch (WritableByteChannel writableByteChannel22) {
            throw new RuntimeException(writableByteChannel22);
        } catch (WritableByteChannel writableByteChannel222) {
            throw new RuntimeException(writableByteChannel222);
        }
    }

    public long getSize() {
        return this.clearSample.getSize();
    }

    public ByteBuffer asByteBuffer() {
        ByteBuffer byteBuffer = (ByteBuffer) this.clearSample.asByteBuffer().rewind();
        ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.limit());
        CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat = this.cencSampleAuxiliaryDataFormat;
        this.this$0.initCipher(cencSampleAuxiliaryDataFormat.iv, this.cek);
        try {
            int i = 0;
            int length;
            if (cencSampleAuxiliaryDataFormat.pairs != null) {
                Pair[] pairArr = cencSampleAuxiliaryDataFormat.pairs;
                length = pairArr.length;
                while (i < length) {
                    Pair pair = pairArr[i];
                    byte[] bArr = new byte[pair.clear()];
                    byteBuffer.get(bArr);
                    allocate.put(bArr);
                    if (pair.encrypted() > 0) {
                        byte[] bArr2 = new byte[CastUtils.l2i(pair.encrypted())];
                        byteBuffer.get(bArr2);
                        allocate.put(this.cipher.update(bArr2));
                    }
                    i++;
                }
            } else {
                byte[] bArr3 = new byte[byteBuffer.limit()];
                byteBuffer.get(bArr3);
                if (C.CENC_TYPE_cbc1.equals(CencEncryptingSampleList.access$100(this.this$0))) {
                    length = (bArr3.length / 16) * 16;
                    allocate.put(this.cipher.doFinal(bArr3, 0, length));
                    allocate.put(bArr3, length, bArr3.length - length);
                } else if (C.CENC_TYPE_cenc.equals(CencEncryptingSampleList.access$100(this.this$0))) {
                    allocate.put(this.cipher.doFinal(bArr3));
                }
            }
            byteBuffer.rewind();
            allocate.rewind();
            return allocate;
        } catch (Throwable e) {
            throw new RuntimeException(e);
        } catch (Throwable e2) {
            throw new RuntimeException(e2);
        }
    }
}
