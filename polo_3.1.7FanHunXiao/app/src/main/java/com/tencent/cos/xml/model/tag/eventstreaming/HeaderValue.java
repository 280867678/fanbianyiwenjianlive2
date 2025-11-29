package com.tencent.cos.xml.model.tag.eventstreaming;

import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import com.tencent.cos.xml.p039s3.Base64;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Date;
import java.util.UUID;
import p067e.p452u.p455b.p456a.p457a.p459b.p460a.C6077d;

/* loaded from: classes2.dex */
public abstract class HeaderValue {

    /* renamed from: com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue$a */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C3353a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f10254a = new int[HeaderType.values().length];

        static {
            try {
                f10254a[HeaderType.TRUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10254a[HeaderType.FALSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10254a[HeaderType.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10254a[HeaderType.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10254a[HeaderType.INTEGER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10254a[HeaderType.LONG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10254a[HeaderType.BYTE_ARRAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10254a[HeaderType.STRING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10254a[HeaderType.TIMESTAMP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10254a[HeaderType.UUID.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue$b */
    /* loaded from: classes2.dex */
    public static final class C3354b extends HeaderValue {

        /* renamed from: a */
        public final boolean f10255a;

        public /* synthetic */ C3354b(boolean z, C3353a aVar) {
            this(z);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public void encodeValue(DataOutputStream dataOutputStream) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && C3354b.class == obj.getClass() && this.f10255a == ((C3354b) obj).f10255a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public boolean getBoolean() {
            return this.f10255a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public HeaderType getType() {
            if (this.f10255a) {
                return HeaderType.TRUE;
            }
            return HeaderType.FALSE;
        }

        public int hashCode() {
            return this.f10255a ? 1 : 0;
        }

        public String toString() {
            return String.valueOf(this.f10255a);
        }

        public C3354b(boolean z) {
            this.f10255a = z;
        }
    }

    /* renamed from: com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue$c */
    /* loaded from: classes2.dex */
    public static final class C3355c extends HeaderValue {

        /* renamed from: a */
        public final byte[] f10256a;

        public /* synthetic */ C3355c(byte[] bArr, C3353a aVar) {
            this(bArr);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public void encodeValue(DataOutputStream dataOutputStream) throws IOException {
            C6077d.m961a(dataOutputStream, this.f10256a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C3355c.class != obj.getClass()) {
                return false;
            }
            return Arrays.equals(this.f10256a, ((C3355c) obj).f10256a);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public byte[] getByteArray() {
            return this.f10256a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public HeaderType getType() {
            return HeaderType.BYTE_ARRAY;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f10256a);
        }

        public String toString() {
            return Base64.encodeAsString(this.f10256a);
        }

        public C3355c(byte[] bArr) {
            this.f10256a = (byte[]) ValidationUtils.assertNotNull(bArr, LitePalParser.ATTR_VALUE);
        }
    }

    /* renamed from: com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue$d */
    /* loaded from: classes2.dex */
    public static final class C3356d extends HeaderValue {

        /* renamed from: a */
        public final byte f10257a;

        public /* synthetic */ C3356d(byte b, C3353a aVar) {
            this(b);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public void encodeValue(DataOutputStream dataOutputStream) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && C3356d.class == obj.getClass() && this.f10257a == ((C3356d) obj).f10257a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public byte getByte() {
            return this.f10257a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public HeaderType getType() {
            return HeaderType.BYTE;
        }

        public int hashCode() {
            return this.f10257a;
        }

        public String toString() {
            return String.valueOf((int) this.f10257a);
        }

        public C3356d(byte b) {
            this.f10257a = b;
        }
    }

    /* renamed from: com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue$e */
    /* loaded from: classes2.dex */
    public static final class C3357e extends HeaderValue {

        /* renamed from: a */
        public final int f10258a;

        public /* synthetic */ C3357e(int i, C3353a aVar) {
            this(i);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public void encodeValue(DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeInt(this.f10258a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && C3357e.class == obj.getClass() && this.f10258a == ((C3357e) obj).f10258a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public int getInteger() {
            return this.f10258a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public HeaderType getType() {
            return HeaderType.INTEGER;
        }

        public int hashCode() {
            return this.f10258a;
        }

        public String toString() {
            return String.valueOf(this.f10258a);
        }

        public C3357e(int i) {
            this.f10258a = i;
        }
    }

    /* renamed from: com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue$f */
    /* loaded from: classes2.dex */
    public static final class C3358f extends HeaderValue {

        /* renamed from: a */
        public final long f10259a;

        public /* synthetic */ C3358f(long j, C3353a aVar) {
            this(j);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public void encodeValue(DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeLong(this.f10259a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && C3358f.class == obj.getClass() && this.f10259a == ((C3358f) obj).f10259a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public long getLong() {
            return this.f10259a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public HeaderType getType() {
            return HeaderType.LONG;
        }

        public int hashCode() {
            long j = this.f10259a;
            return (int) (j ^ (j >>> 32));
        }

        public String toString() {
            return String.valueOf(this.f10259a);
        }

        public C3358f(long j) {
            this.f10259a = j;
        }
    }

    /* renamed from: com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue$g */
    /* loaded from: classes2.dex */
    public static final class C3359g extends HeaderValue {

        /* renamed from: a */
        public final short f10260a;

        public /* synthetic */ C3359g(short s, C3353a aVar) {
            this(s);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public void encodeValue(DataOutputStream dataOutputStream) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && C3359g.class == obj.getClass() && this.f10260a == ((C3359g) obj).f10260a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public short getShort() {
            return this.f10260a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public HeaderType getType() {
            return HeaderType.SHORT;
        }

        public int hashCode() {
            return this.f10260a;
        }

        public String toString() {
            return String.valueOf((int) this.f10260a);
        }

        public C3359g(short s) {
            this.f10260a = s;
        }
    }

    /* renamed from: com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue$h */
    /* loaded from: classes2.dex */
    public static final class C3360h extends HeaderValue {

        /* renamed from: a */
        public final String f10261a;

        public /* synthetic */ C3360h(String str, C3353a aVar) {
            this(str);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public void encodeValue(DataOutputStream dataOutputStream) throws IOException {
            C6077d.m958b(dataOutputStream, this.f10261a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C3360h.class != obj.getClass()) {
                return false;
            }
            return this.f10261a.equals(((C3360h) obj).f10261a);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public String getString() {
            return this.f10261a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public HeaderType getType() {
            return HeaderType.STRING;
        }

        public int hashCode() {
            return this.f10261a.hashCode();
        }

        public String toString() {
            return '\"' + this.f10261a + '\"';
        }

        public C3360h(String str) {
            this.f10261a = (String) ValidationUtils.assertNotNull(str, LitePalParser.ATTR_VALUE);
        }
    }

    /* renamed from: com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue$i */
    /* loaded from: classes2.dex */
    public static final class C3361i extends HeaderValue {

        /* renamed from: a */
        public final Date f10262a;

        public /* synthetic */ C3361i(Date date, C3353a aVar) {
            this(date);
        }

        public static C3361i decode(ByteBuffer byteBuffer) {
            return new C3361i(new Date(byteBuffer.getLong()));
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public void encodeValue(DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeLong(this.f10262a.getTime());
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C3361i.class != obj.getClass()) {
                return false;
            }
            return this.f10262a.equals(((C3361i) obj).f10262a);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public long getTimestamp() {
            return this.f10262a.getTime();
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public HeaderType getType() {
            return HeaderType.TIMESTAMP;
        }

        public int hashCode() {
            return this.f10262a.hashCode();
        }

        public String toString() {
            return this.f10262a.toString();
        }

        public C3361i(Date date) {
            this.f10262a = (Date) ValidationUtils.assertNotNull(date, LitePalParser.ATTR_VALUE);
        }
    }

    /* renamed from: com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue$j */
    /* loaded from: classes2.dex */
    public static final class C3362j extends HeaderValue {

        /* renamed from: a */
        public final UUID f10263a;

        public /* synthetic */ C3362j(UUID uuid, C3353a aVar) {
            this(uuid);
        }

        public static C3362j decode(ByteBuffer byteBuffer) {
            return new C3362j(new UUID(byteBuffer.getLong(), byteBuffer.getLong()));
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public void encodeValue(DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeLong(this.f10263a.getMostSignificantBits());
            dataOutputStream.writeLong(this.f10263a.getLeastSignificantBits());
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C3362j.class != obj.getClass()) {
                return false;
            }
            return this.f10263a.equals(((C3362j) obj).f10263a);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public HeaderType getType() {
            return HeaderType.UUID;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public UUID getUuid() {
            return this.f10263a;
        }

        public int hashCode() {
            return this.f10263a.hashCode();
        }

        public String toString() {
            return this.f10263a.toString();
        }

        public C3362j(UUID uuid) {
            this.f10263a = (UUID) ValidationUtils.assertNotNull(uuid, LitePalParser.ATTR_VALUE);
        }
    }

    public static HeaderValue decode(ByteBuffer byteBuffer) {
        switch (C3353a.f10254a[HeaderType.fromTypeId(byteBuffer.get()).ordinal()]) {
            case 1:
                return new C3354b(true, null);
            case 2:
                return new C3354b(false, null);
            case 3:
                return new C3356d(byteBuffer.get(), null);
            case 4:
                return new C3359g(byteBuffer.getShort(), null);
            case 5:
                return fromInteger(byteBuffer.getInt());
            case 6:
                return new C3358f(byteBuffer.getLong(), null);
            case 7:
                return fromByteArray(C6077d.m960a(byteBuffer));
            case 8:
                try {
                    return fromString(C6077d.m956c(byteBuffer));
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                    throw new IllegalStateException();
                }
            case 9:
                return C3361i.decode(byteBuffer);
            case 10:
                return C3362j.decode(byteBuffer);
            default:
                throw new IllegalStateException();
        }
    }

    public static HeaderValue fromBoolean(boolean z) {
        return new C3354b(z, null);
    }

    public static HeaderValue fromByte(byte b) {
        return new C3356d(b, null);
    }

    public static HeaderValue fromByteArray(byte[] bArr) {
        return new C3355c(bArr, null);
    }

    public static HeaderValue fromByteBuffer(ByteBuffer byteBuffer) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        byte[] bArr = new byte[duplicate.remaining()];
        duplicate.get(bArr);
        return fromByteArray(bArr);
    }

    public static HeaderValue fromDate(Date date) {
        return new C3361i(date, null);
    }

    public static HeaderValue fromInteger(int i) {
        return new C3357e(i, null);
    }

    public static HeaderValue fromLong(long j) {
        return new C3358f(j, null);
    }

    public static HeaderValue fromShort(short s) {
        return new C3359g(s, null);
    }

    public static HeaderValue fromString(String str) {
        return new C3360h(str, null);
    }

    public static HeaderValue fromTimestamp(long j) {
        return new C3361i(new Date(j), null);
    }

    public static HeaderValue fromUuid(UUID uuid) {
        return new C3362j(uuid, null);
    }

    public void encode(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(getType().headerTypeId);
        encodeValue(dataOutputStream);
    }

    public abstract void encodeValue(DataOutputStream dataOutputStream) throws IOException;

    public boolean getBoolean() {
        throw new IllegalStateException();
    }

    public byte getByte() {
        throw new IllegalStateException("Expected byte, but type was " + getType().name());
    }

    public byte[] getByteArray() {
        throw new IllegalStateException();
    }

    public final ByteBuffer getByteBuffer() {
        return ByteBuffer.wrap(getByteArray());
    }

    public Date getDate() {
        return new Date(getTimestamp());
    }

    public int getInteger() {
        throw new IllegalStateException("Expected integer, but type was " + getType().name());
    }

    public long getLong() {
        throw new IllegalStateException("Expected long, but type was " + getType().name());
    }

    public short getShort() {
        throw new IllegalStateException("Expected short, but type was " + getType().name());
    }

    public String getString() {
        throw new IllegalStateException();
    }

    public long getTimestamp() {
        throw new IllegalStateException("Expected timestamp, but type was " + getType().name());
    }

    public abstract HeaderType getType();

    public UUID getUuid() {
        throw new IllegalStateException("Expected UUID, but type was " + getType().name());
    }
}
