package com.tencent.cos.xml.model.tag.eventstreaming;

import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import com.tencent.cos.xml.s3.Base64;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Date;
import java.util.UUID;

/* loaded from: classes2.dex */
public abstract class HeaderValue {

    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6279a = new int[HeaderType.values().length];

        static {
            try {
                f6279a[HeaderType.TRUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6279a[HeaderType.FALSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6279a[HeaderType.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6279a[HeaderType.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6279a[HeaderType.INTEGER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6279a[HeaderType.LONG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6279a[HeaderType.BYTE_ARRAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6279a[HeaderType.STRING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6279a[HeaderType.TIMESTAMP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6279a[HeaderType.UUID.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends HeaderValue {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f6280a;

        public /* synthetic */ b(boolean z, a aVar) {
            this(z);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public void encodeValue(DataOutputStream dataOutputStream) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && b.class == obj.getClass() && this.f6280a == ((b) obj).f6280a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public boolean getBoolean() {
            return this.f6280a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public HeaderType getType() {
            if (this.f6280a) {
                return HeaderType.TRUE;
            }
            return HeaderType.FALSE;
        }

        public int hashCode() {
            return this.f6280a ? 1 : 0;
        }

        public String toString() {
            return String.valueOf(this.f6280a);
        }

        public b(boolean z) {
            this.f6280a = z;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c extends HeaderValue {

        /* renamed from: a  reason: collision with root package name */
        public final byte[] f6281a;

        public /* synthetic */ c(byte[] bArr, a aVar) {
            this(bArr);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public void encodeValue(DataOutputStream dataOutputStream) throws IOException {
            e.u.b.a.a.b.a.d.a(dataOutputStream, this.f6281a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return Arrays.equals(this.f6281a, ((c) obj).f6281a);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public byte[] getByteArray() {
            return this.f6281a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public HeaderType getType() {
            return HeaderType.BYTE_ARRAY;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f6281a);
        }

        public String toString() {
            return Base64.encodeAsString(this.f6281a);
        }

        public c(byte[] bArr) {
            this.f6281a = (byte[]) ValidationUtils.assertNotNull(bArr, LitePalParser.ATTR_VALUE);
        }
    }

    /* loaded from: classes2.dex */
    public static final class d extends HeaderValue {

        /* renamed from: a  reason: collision with root package name */
        public final byte f6282a;

        public /* synthetic */ d(byte b2, a aVar) {
            this(b2);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public void encodeValue(DataOutputStream dataOutputStream) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && d.class == obj.getClass() && this.f6282a == ((d) obj).f6282a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public byte getByte() {
            return this.f6282a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public HeaderType getType() {
            return HeaderType.BYTE;
        }

        public int hashCode() {
            return this.f6282a;
        }

        public String toString() {
            return String.valueOf((int) this.f6282a);
        }

        public d(byte b2) {
            this.f6282a = b2;
        }
    }

    /* loaded from: classes2.dex */
    public static final class e extends HeaderValue {

        /* renamed from: a  reason: collision with root package name */
        public final int f6283a;

        public /* synthetic */ e(int i2, a aVar) {
            this(i2);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public void encodeValue(DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeInt(this.f6283a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && e.class == obj.getClass() && this.f6283a == ((e) obj).f6283a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public int getInteger() {
            return this.f6283a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public HeaderType getType() {
            return HeaderType.INTEGER;
        }

        public int hashCode() {
            return this.f6283a;
        }

        public String toString() {
            return String.valueOf(this.f6283a);
        }

        public e(int i2) {
            this.f6283a = i2;
        }
    }

    /* loaded from: classes2.dex */
    public static final class f extends HeaderValue {

        /* renamed from: a  reason: collision with root package name */
        public final long f6284a;

        public /* synthetic */ f(long j, a aVar) {
            this(j);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public void encodeValue(DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeLong(this.f6284a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && f.class == obj.getClass() && this.f6284a == ((f) obj).f6284a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public long getLong() {
            return this.f6284a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public HeaderType getType() {
            return HeaderType.LONG;
        }

        public int hashCode() {
            long j = this.f6284a;
            return (int) (j ^ (j >>> 32));
        }

        public String toString() {
            return String.valueOf(this.f6284a);
        }

        public f(long j) {
            this.f6284a = j;
        }
    }

    /* loaded from: classes2.dex */
    public static final class g extends HeaderValue {

        /* renamed from: a  reason: collision with root package name */
        public final short f6285a;

        public /* synthetic */ g(short s, a aVar) {
            this(s);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public void encodeValue(DataOutputStream dataOutputStream) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && g.class == obj.getClass() && this.f6285a == ((g) obj).f6285a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public short getShort() {
            return this.f6285a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public HeaderType getType() {
            return HeaderType.SHORT;
        }

        public int hashCode() {
            return this.f6285a;
        }

        public String toString() {
            return String.valueOf((int) this.f6285a);
        }

        public g(short s) {
            this.f6285a = s;
        }
    }

    /* loaded from: classes2.dex */
    public static final class h extends HeaderValue {

        /* renamed from: a  reason: collision with root package name */
        public final String f6286a;

        public /* synthetic */ h(String str, a aVar) {
            this(str);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public void encodeValue(DataOutputStream dataOutputStream) throws IOException {
            e.u.b.a.a.b.a.d.b(dataOutputStream, this.f6286a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || h.class != obj.getClass()) {
                return false;
            }
            return this.f6286a.equals(((h) obj).f6286a);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public String getString() {
            return this.f6286a;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public HeaderType getType() {
            return HeaderType.STRING;
        }

        public int hashCode() {
            return this.f6286a.hashCode();
        }

        public String toString() {
            return '\"' + this.f6286a + '\"';
        }

        public h(String str) {
            this.f6286a = (String) ValidationUtils.assertNotNull(str, LitePalParser.ATTR_VALUE);
        }
    }

    /* loaded from: classes2.dex */
    public static final class i extends HeaderValue {

        /* renamed from: a  reason: collision with root package name */
        public final Date f6287a;

        public /* synthetic */ i(Date date, a aVar) {
            this(date);
        }

        public static i decode(ByteBuffer byteBuffer) {
            return new i(new Date(byteBuffer.getLong()));
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public void encodeValue(DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeLong(this.f6287a.getTime());
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || i.class != obj.getClass()) {
                return false;
            }
            return this.f6287a.equals(((i) obj).f6287a);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public long getTimestamp() {
            return this.f6287a.getTime();
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public HeaderType getType() {
            return HeaderType.TIMESTAMP;
        }

        public int hashCode() {
            return this.f6287a.hashCode();
        }

        public String toString() {
            return this.f6287a.toString();
        }

        public i(Date date) {
            this.f6287a = (Date) ValidationUtils.assertNotNull(date, LitePalParser.ATTR_VALUE);
        }
    }

    /* loaded from: classes2.dex */
    public static final class j extends HeaderValue {

        /* renamed from: a  reason: collision with root package name */
        public final UUID f6288a;

        public /* synthetic */ j(UUID uuid, a aVar) {
            this(uuid);
        }

        public static j decode(ByteBuffer byteBuffer) {
            return new j(new UUID(byteBuffer.getLong(), byteBuffer.getLong()));
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public void encodeValue(DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeLong(this.f6288a.getMostSignificantBits());
            dataOutputStream.writeLong(this.f6288a.getLeastSignificantBits());
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || j.class != obj.getClass()) {
                return false;
            }
            return this.f6288a.equals(((j) obj).f6288a);
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public HeaderType getType() {
            return HeaderType.UUID;
        }

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.HeaderValue
        public UUID getUuid() {
            return this.f6288a;
        }

        public int hashCode() {
            return this.f6288a.hashCode();
        }

        public String toString() {
            return this.f6288a.toString();
        }

        public j(UUID uuid) {
            this.f6288a = (UUID) ValidationUtils.assertNotNull(uuid, LitePalParser.ATTR_VALUE);
        }
    }

    public static HeaderValue decode(ByteBuffer byteBuffer) {
        switch (a.f6279a[HeaderType.fromTypeId(byteBuffer.get()).ordinal()]) {
            case 1:
                return new b(true, null);
            case 2:
                return new b(false, null);
            case 3:
                return new d(byteBuffer.get(), null);
            case 4:
                return new g(byteBuffer.getShort(), null);
            case 5:
                return fromInteger(byteBuffer.getInt());
            case 6:
                return new f(byteBuffer.getLong(), null);
            case 7:
                return fromByteArray(e.u.b.a.a.b.a.d.a(byteBuffer));
            case 8:
                try {
                    return fromString(e.u.b.a.a.b.a.d.c(byteBuffer));
                } catch (UnsupportedEncodingException e2) {
                    e2.printStackTrace();
                    throw new IllegalStateException();
                }
            case 9:
                return i.decode(byteBuffer);
            case 10:
                return j.decode(byteBuffer);
            default:
                throw new IllegalStateException();
        }
    }

    public static HeaderValue fromBoolean(boolean z) {
        return new b(z, null);
    }

    public static HeaderValue fromByte(byte b2) {
        return new d(b2, null);
    }

    public static HeaderValue fromByteArray(byte[] bArr) {
        return new c(bArr, null);
    }

    public static HeaderValue fromByteBuffer(ByteBuffer byteBuffer) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        byte[] bArr = new byte[duplicate.remaining()];
        duplicate.get(bArr);
        return fromByteArray(bArr);
    }

    public static HeaderValue fromDate(Date date) {
        return new i(date, null);
    }

    public static HeaderValue fromInteger(int i2) {
        return new e(i2, null);
    }

    public static HeaderValue fromLong(long j2) {
        return new f(j2, null);
    }

    public static HeaderValue fromShort(short s) {
        return new g(s, null);
    }

    public static HeaderValue fromString(String str) {
        return new h(str, null);
    }

    public static HeaderValue fromTimestamp(long j2) {
        return new i(new Date(j2), null);
    }

    public static HeaderValue fromUuid(UUID uuid) {
        return new j(uuid, null);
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
