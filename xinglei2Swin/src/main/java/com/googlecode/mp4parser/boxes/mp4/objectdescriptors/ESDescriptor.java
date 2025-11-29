package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@Descriptor(tags = {3})
public class ESDescriptor extends BaseDescriptor {
    private static Logger log = Logger.getLogger(ESDescriptor.class.getName());
    int URLFlag;
    int URLLength = 0;
    String URLString;
    DecoderConfigDescriptor decoderConfigDescriptor;
    int dependsOnEsId;
    int esId;
    int oCREsId;
    int oCRstreamFlag;
    List<BaseDescriptor> otherDescriptors = new ArrayList();
    int remoteODFlag;
    SLConfigDescriptor slConfigDescriptor;
    int streamDependenceFlag;
    int streamPriority;

    public void parseDetail(ByteBuffer byteBuffer) throws IOException {
        BaseDescriptor createFrom;
        long position;
        this.esId = IsoTypeReader.readUInt16(byteBuffer);
        int readUInt8 = IsoTypeReader.readUInt8(byteBuffer);
        this.streamDependenceFlag = readUInt8 >>> 7;
        this.URLFlag = (readUInt8 >>> 6) & 1;
        this.oCRstreamFlag = (readUInt8 >>> 5) & 1;
        this.streamPriority = readUInt8 & 31;
        if (this.streamDependenceFlag == 1) {
            this.dependsOnEsId = IsoTypeReader.readUInt16(byteBuffer);
        }
        if (this.URLFlag == 1) {
            this.URLLength = IsoTypeReader.readUInt8(byteBuffer);
            this.URLString = IsoTypeReader.readString(byteBuffer, this.URLLength);
        }
        if (this.oCRstreamFlag == 1) {
            this.oCREsId = IsoTypeReader.readUInt16(byteBuffer);
        }
        int i = 0;
        readUInt8 = ((((getSizeBytes() + 1) + 2) + 1) + (this.streamDependenceFlag == 1 ? 2 : 0)) + (this.URLFlag == 1 ? this.URLLength + 1 : 0);
        if (this.oCRstreamFlag == 1) {
            i = 2;
        }
        readUInt8 += i;
        int position2 = byteBuffer.position();
        String str = ", size: ";
        if (getSize() > readUInt8 + 2) {
            createFrom = ObjectDescriptorFactory.createFrom(-1, byteBuffer);
            position = (long) (byteBuffer.position() - position2);
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(createFrom);
            stringBuilder.append(" - ESDescriptor1 read: ");
            stringBuilder.append(position);
            stringBuilder.append(str);
            stringBuilder.append(createFrom != null ? Integer.valueOf(createFrom.getSize()) : null);
            logger.finer(stringBuilder.toString());
            if (createFrom != null) {
                i = createFrom.getSize();
                byteBuffer.position(position2 + i);
                readUInt8 += i;
            } else {
                readUInt8 = (int) (((long) readUInt8) + position);
            }
            if (createFrom instanceof DecoderConfigDescriptor) {
                this.decoderConfigDescriptor = (DecoderConfigDescriptor) createFrom;
            }
        }
        position2 = byteBuffer.position();
        if (getSize() > readUInt8 + 2) {
            createFrom = ObjectDescriptorFactory.createFrom(-1, byteBuffer);
            position = (long) (byteBuffer.position() - position2);
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append(createFrom);
            stringBuilder.append(" - ESDescriptor2 read: ");
            stringBuilder.append(position);
            stringBuilder.append(str);
            stringBuilder.append(createFrom != null ? Integer.valueOf(createFrom.getSize()) : null);
            logger.finer(stringBuilder.toString());
            if (createFrom != null) {
                i = createFrom.getSize();
                byteBuffer.position(position2 + i);
                readUInt8 += i;
            } else {
                readUInt8 = (int) (((long) readUInt8) + position);
            }
            if (createFrom instanceof SLConfigDescriptor) {
                this.slConfigDescriptor = (SLConfigDescriptor) createFrom;
            }
        } else {
            log.warning("SLConfigDescriptor is missing!");
        }
        while (getSize() - readUInt8 > 2) {
            position2 = byteBuffer.position();
            createFrom = ObjectDescriptorFactory.createFrom(-1, byteBuffer);
            position = (long) (byteBuffer.position() - position2);
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append(createFrom);
            stringBuilder.append(" - ESDescriptor3 read: ");
            stringBuilder.append(position);
            stringBuilder.append(str);
            stringBuilder.append(createFrom != null ? Integer.valueOf(createFrom.getSize()) : null);
            logger.finer(stringBuilder.toString());
            if (createFrom != null) {
                i = createFrom.getSize();
                byteBuffer.position(position2 + i);
                readUInt8 += i;
            } else {
                readUInt8 = (int) (((long) readUInt8) + position);
            }
            this.otherDescriptors.add(createFrom);
        }
    }

    public int serializedSize() {
        int i = this.streamDependenceFlag > 0 ? 7 : 5;
        if (this.URLFlag > 0) {
            i += this.URLLength + 1;
        }
        if (this.oCRstreamFlag > 0) {
            i += 2;
        }
        return (i + this.decoderConfigDescriptor.serializedSize()) + this.slConfigDescriptor.serializedSize();
    }

    public ByteBuffer serialize() {
        ByteBuffer allocate = ByteBuffer.allocate(serializedSize());
        IsoTypeWriter.writeUInt8(allocate, 3);
        IsoTypeWriter.writeUInt8(allocate, serializedSize() - 2);
        IsoTypeWriter.writeUInt16(allocate, this.esId);
        IsoTypeWriter.writeUInt8(allocate, (((this.streamDependenceFlag << 7) | (this.URLFlag << 6)) | (this.oCRstreamFlag << 5)) | (this.streamPriority & 31));
        if (this.streamDependenceFlag > 0) {
            IsoTypeWriter.writeUInt16(allocate, this.dependsOnEsId);
        }
        if (this.URLFlag > 0) {
            IsoTypeWriter.writeUInt8(allocate, this.URLLength);
            IsoTypeWriter.writeUtf8String(allocate, this.URLString);
        }
        if (this.oCRstreamFlag > 0) {
            IsoTypeWriter.writeUInt16(allocate, this.oCREsId);
        }
        ByteBuffer serialize = this.decoderConfigDescriptor.serialize();
        ByteBuffer serialize2 = this.slConfigDescriptor.serialize();
        allocate.put(serialize.array());
        allocate.put(serialize2.array());
        return allocate;
    }

    public DecoderConfigDescriptor getDecoderConfigDescriptor() {
        return this.decoderConfigDescriptor;
    }

    public SLConfigDescriptor getSlConfigDescriptor() {
        return this.slConfigDescriptor;
    }

    public void setDecoderConfigDescriptor(DecoderConfigDescriptor decoderConfigDescriptor) {
        this.decoderConfigDescriptor = decoderConfigDescriptor;
    }

    public void setSlConfigDescriptor(SLConfigDescriptor sLConfigDescriptor) {
        this.slConfigDescriptor = sLConfigDescriptor;
    }

    public List<BaseDescriptor> getOtherDescriptors() {
        return this.otherDescriptors;
    }

    public int getoCREsId() {
        return this.oCREsId;
    }

    public void setoCREsId(int i) {
        this.oCREsId = i;
    }

    public int getEsId() {
        return this.esId;
    }

    public void setEsId(int i) {
        this.esId = i;
    }

    public int getStreamDependenceFlag() {
        return this.streamDependenceFlag;
    }

    public void setStreamDependenceFlag(int i) {
        this.streamDependenceFlag = i;
    }

    public int getURLFlag() {
        return this.URLFlag;
    }

    public void setURLFlag(int i) {
        this.URLFlag = i;
    }

    public int getoCRstreamFlag() {
        return this.oCRstreamFlag;
    }

    public void setoCRstreamFlag(int i) {
        this.oCRstreamFlag = i;
    }

    public int getStreamPriority() {
        return this.streamPriority;
    }

    public void setStreamPriority(int i) {
        this.streamPriority = i;
    }

    public int getURLLength() {
        return this.URLLength;
    }

    public void setURLLength(int i) {
        this.URLLength = i;
    }

    public String getURLString() {
        return this.URLString;
    }

    public void setURLString(String str) {
        this.URLString = str;
    }

    public int getRemoteODFlag() {
        return this.remoteODFlag;
    }

    public void setRemoteODFlag(int i) {
        this.remoteODFlag = i;
    }

    public int getDependsOnEsId() {
        return this.dependsOnEsId;
    }

    public void setDependsOnEsId(int i) {
        this.dependsOnEsId = i;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ESDescriptor");
        stringBuilder.append("{esId=");
        stringBuilder.append(this.esId);
        stringBuilder.append(", streamDependenceFlag=");
        stringBuilder.append(this.streamDependenceFlag);
        stringBuilder.append(", URLFlag=");
        stringBuilder.append(this.URLFlag);
        stringBuilder.append(", oCRstreamFlag=");
        stringBuilder.append(this.oCRstreamFlag);
        stringBuilder.append(", streamPriority=");
        stringBuilder.append(this.streamPriority);
        stringBuilder.append(", URLLength=");
        stringBuilder.append(this.URLLength);
        stringBuilder.append(", URLString='");
        stringBuilder.append(this.URLString);
        stringBuilder.append('\'');
        stringBuilder.append(", remoteODFlag=");
        stringBuilder.append(this.remoteODFlag);
        stringBuilder.append(", dependsOnEsId=");
        stringBuilder.append(this.dependsOnEsId);
        stringBuilder.append(", oCREsId=");
        stringBuilder.append(this.oCREsId);
        stringBuilder.append(", decoderConfigDescriptor=");
        stringBuilder.append(this.decoderConfigDescriptor);
        stringBuilder.append(", slConfigDescriptor=");
        stringBuilder.append(this.slConfigDescriptor);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r5) {
        /*
        r4 = this;
        r0 = 1;
        if (r4 != r5) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = 0;
        if (r5 == 0) goto L_0x0099;
    L_0x0007:
        r2 = com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor.class;
        r3 = r5.getClass();
        if (r2 == r3) goto L_0x0011;
    L_0x000f:
        goto L_0x0099;
    L_0x0011:
        r5 = (com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor) r5;
        r2 = r4.URLFlag;
        r3 = r5.URLFlag;
        if (r2 == r3) goto L_0x001a;
    L_0x0019:
        return r1;
    L_0x001a:
        r2 = r4.URLLength;
        r3 = r5.URLLength;
        if (r2 == r3) goto L_0x0021;
    L_0x0020:
        return r1;
    L_0x0021:
        r2 = r4.dependsOnEsId;
        r3 = r5.dependsOnEsId;
        if (r2 == r3) goto L_0x0028;
    L_0x0027:
        return r1;
    L_0x0028:
        r2 = r4.esId;
        r3 = r5.esId;
        if (r2 == r3) goto L_0x002f;
    L_0x002e:
        return r1;
    L_0x002f:
        r2 = r4.oCREsId;
        r3 = r5.oCREsId;
        if (r2 == r3) goto L_0x0036;
    L_0x0035:
        return r1;
    L_0x0036:
        r2 = r4.oCRstreamFlag;
        r3 = r5.oCRstreamFlag;
        if (r2 == r3) goto L_0x003d;
    L_0x003c:
        return r1;
    L_0x003d:
        r2 = r4.remoteODFlag;
        r3 = r5.remoteODFlag;
        if (r2 == r3) goto L_0x0044;
    L_0x0043:
        return r1;
    L_0x0044:
        r2 = r4.streamDependenceFlag;
        r3 = r5.streamDependenceFlag;
        if (r2 == r3) goto L_0x004b;
    L_0x004a:
        return r1;
    L_0x004b:
        r2 = r4.streamPriority;
        r3 = r5.streamPriority;
        if (r2 == r3) goto L_0x0052;
    L_0x0051:
        return r1;
    L_0x0052:
        r2 = r4.URLString;
        if (r2 == 0) goto L_0x005f;
    L_0x0056:
        r3 = r5.URLString;
        r2 = r2.equals(r3);
        if (r2 != 0) goto L_0x0064;
    L_0x005e:
        goto L_0x0063;
    L_0x005f:
        r2 = r5.URLString;
        if (r2 == 0) goto L_0x0064;
    L_0x0063:
        return r1;
    L_0x0064:
        r2 = r4.decoderConfigDescriptor;
        if (r2 == 0) goto L_0x0071;
    L_0x0068:
        r3 = r5.decoderConfigDescriptor;
        r2 = r2.equals(r3);
        if (r2 != 0) goto L_0x0076;
    L_0x0070:
        goto L_0x0075;
    L_0x0071:
        r2 = r5.decoderConfigDescriptor;
        if (r2 == 0) goto L_0x0076;
    L_0x0075:
        return r1;
    L_0x0076:
        r2 = r4.otherDescriptors;
        if (r2 == 0) goto L_0x0083;
    L_0x007a:
        r3 = r5.otherDescriptors;
        r2 = r2.equals(r3);
        if (r2 != 0) goto L_0x0088;
    L_0x0082:
        goto L_0x0087;
    L_0x0083:
        r2 = r5.otherDescriptors;
        if (r2 == 0) goto L_0x0088;
    L_0x0087:
        return r1;
    L_0x0088:
        r2 = r4.slConfigDescriptor;
        r5 = r5.slConfigDescriptor;
        if (r2 == 0) goto L_0x0095;
    L_0x008e:
        r5 = r2.equals(r5);
        if (r5 != 0) goto L_0x0098;
    L_0x0094:
        goto L_0x0097;
    L_0x0095:
        if (r5 == 0) goto L_0x0098;
    L_0x0097:
        return r1;
    L_0x0098:
        return r0;
    L_0x0099:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int i = ((((((((((this.esId * 31) + this.streamDependenceFlag) * 31) + this.URLFlag) * 31) + this.oCRstreamFlag) * 31) + this.streamPriority) * 31) + this.URLLength) * 31;
        String str = this.URLString;
        int i2 = 0;
        i = (((((((i + (str != null ? str.hashCode() : 0)) * 31) + this.remoteODFlag) * 31) + this.dependsOnEsId) * 31) + this.oCREsId) * 31;
        DecoderConfigDescriptor decoderConfigDescriptor = this.decoderConfigDescriptor;
        i = (i + (decoderConfigDescriptor != null ? decoderConfigDescriptor.hashCode() : 0)) * 31;
        SLConfigDescriptor sLConfigDescriptor = this.slConfigDescriptor;
        i = (i + (sLConfigDescriptor != null ? sLConfigDescriptor.hashCode() : 0)) * 31;
        List list = this.otherDescriptors;
        if (list != null) {
            i2 = list.hashCode();
        }
        return i + i2;
    }
}
