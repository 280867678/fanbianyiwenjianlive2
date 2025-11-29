package com.amazonaws.transform;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.Base64;
import com.amazonaws.util.DateUtils;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.Date;

/* loaded from: classes2.dex */
public class SimpleTypeStaxUnmarshallers {

    /* renamed from: a */
    private static Log f9080a = LogFactory.m65837a(SimpleTypeStaxUnmarshallers.class);

    /* loaded from: classes2.dex */
    public static class StringStaxUnmarshaller implements Unmarshaller<String, StaxUnmarshallerContext> {

        /* renamed from: a */
        private static StringStaxUnmarshaller f9091a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public String mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
            return staxUnmarshallerContext.m62030a();
        }

        /* renamed from: a */
        public static StringStaxUnmarshaller m62035a() {
            if (f9091a == null) {
                f9091a = new StringStaxUnmarshaller();
            }
            return f9091a;
        }
    }

    /* loaded from: classes2.dex */
    public static class BigDecimalStaxUnmarshaller implements Unmarshaller<BigDecimal, StaxUnmarshallerContext> {

        /* renamed from: a */
        private static BigDecimalStaxUnmarshaller f9081a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public BigDecimal mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
            String a = staxUnmarshallerContext.m62030a();
            if (a == null) {
                return null;
            }
            return new BigDecimal(a);
        }

        /* renamed from: a */
        public static BigDecimalStaxUnmarshaller m62055a() {
            if (f9081a == null) {
                f9081a = new BigDecimalStaxUnmarshaller();
            }
            return f9081a;
        }
    }

    /* loaded from: classes2.dex */
    public static class BigIntegerStaxUnmarshaller implements Unmarshaller<BigInteger, StaxUnmarshallerContext> {

        /* renamed from: a */
        private static BigIntegerStaxUnmarshaller f9082a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public BigInteger mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
            String a = staxUnmarshallerContext.m62030a();
            if (a == null) {
                return null;
            }
            return new BigInteger(a);
        }

        /* renamed from: a */
        public static BigIntegerStaxUnmarshaller m62053a() {
            if (f9082a == null) {
                f9082a = new BigIntegerStaxUnmarshaller();
            }
            return f9082a;
        }
    }

    /* loaded from: classes2.dex */
    public static class DoubleStaxUnmarshaller implements Unmarshaller<Double, StaxUnmarshallerContext> {

        /* renamed from: a */
        private static DoubleStaxUnmarshaller f9087a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Double mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
            String a = staxUnmarshallerContext.m62030a();
            if (a == null) {
                return null;
            }
            return Double.valueOf(Double.parseDouble(a));
        }

        /* renamed from: a */
        public static DoubleStaxUnmarshaller m62043a() {
            if (f9087a == null) {
                f9087a = new DoubleStaxUnmarshaller();
            }
            return f9087a;
        }
    }

    /* loaded from: classes2.dex */
    public static class IntegerStaxUnmarshaller implements Unmarshaller<Integer, StaxUnmarshallerContext> {

        /* renamed from: a */
        private static IntegerStaxUnmarshaller f9089a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Integer mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
            String a = staxUnmarshallerContext.m62030a();
            if (a == null) {
                return null;
            }
            return Integer.valueOf(Integer.parseInt(a));
        }

        /* renamed from: a */
        public static IntegerStaxUnmarshaller m62039a() {
            if (f9089a == null) {
                f9089a = new IntegerStaxUnmarshaller();
            }
            return f9089a;
        }
    }

    /* loaded from: classes2.dex */
    public static class BooleanStaxUnmarshaller implements Unmarshaller<Boolean, StaxUnmarshallerContext> {

        /* renamed from: a */
        private static BooleanStaxUnmarshaller f9083a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Boolean mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
            String a = staxUnmarshallerContext.m62030a();
            if (a == null) {
                return null;
            }
            return Boolean.valueOf(Boolean.parseBoolean(a));
        }

        /* renamed from: a */
        public static BooleanStaxUnmarshaller m62051a() {
            if (f9083a == null) {
                f9083a = new BooleanStaxUnmarshaller();
            }
            return f9083a;
        }
    }

    /* loaded from: classes2.dex */
    public static class FloatStaxUnmarshaller implements Unmarshaller<Float, StaxUnmarshallerContext> {

        /* renamed from: a */
        private static FloatStaxUnmarshaller f9088a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Float mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
            String a = staxUnmarshallerContext.m62030a();
            if (a == null) {
                return null;
            }
            return Float.valueOf(a);
        }

        /* renamed from: a */
        public static FloatStaxUnmarshaller m62041a() {
            if (f9088a == null) {
                f9088a = new FloatStaxUnmarshaller();
            }
            return f9088a;
        }
    }

    /* loaded from: classes2.dex */
    public static class LongStaxUnmarshaller implements Unmarshaller<Long, StaxUnmarshallerContext> {

        /* renamed from: a */
        private static LongStaxUnmarshaller f9090a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Long mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
            String a = staxUnmarshallerContext.m62030a();
            if (a == null) {
                return null;
            }
            return Long.valueOf(Long.parseLong(a));
        }

        /* renamed from: a */
        public static LongStaxUnmarshaller m62037a() {
            if (f9090a == null) {
                f9090a = new LongStaxUnmarshaller();
            }
            return f9090a;
        }
    }

    /* loaded from: classes2.dex */
    public static class ByteStaxUnmarshaller implements Unmarshaller<Byte, StaxUnmarshallerContext> {

        /* renamed from: a */
        private static ByteStaxUnmarshaller f9085a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Byte mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
            String a = staxUnmarshallerContext.m62030a();
            if (a == null) {
                return null;
            }
            return Byte.valueOf(a);
        }

        /* renamed from: a */
        public static ByteStaxUnmarshaller m62047a() {
            if (f9085a == null) {
                f9085a = new ByteStaxUnmarshaller();
            }
            return f9085a;
        }
    }

    /* loaded from: classes2.dex */
    public static class DateStaxUnmarshaller implements Unmarshaller<Date, StaxUnmarshallerContext> {

        /* renamed from: a */
        private static DateStaxUnmarshaller f9086a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Date mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
            String a = staxUnmarshallerContext.m62030a();
            if (a == null) {
                return null;
            }
            try {
                return DateUtils.m61956a(a);
            } catch (Exception e) {
                Log log = SimpleTypeStaxUnmarshallers.f9080a;
                log.mo65843d("Unable to parse date '" + a + "':  " + e.getMessage(), e);
                return null;
            }
        }

        /* renamed from: a */
        public static DateStaxUnmarshaller m62045a() {
            if (f9086a == null) {
                f9086a = new DateStaxUnmarshaller();
            }
            return f9086a;
        }
    }

    /* loaded from: classes2.dex */
    public static class ByteBufferStaxUnmarshaller implements Unmarshaller<ByteBuffer, StaxUnmarshallerContext> {

        /* renamed from: a */
        private static ByteBufferStaxUnmarshaller f9084a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public ByteBuffer mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
            return ByteBuffer.wrap(Base64.decode(staxUnmarshallerContext.m62030a()));
        }

        /* renamed from: a */
        public static ByteBufferStaxUnmarshaller m62049a() {
            if (f9084a == null) {
                f9084a = new ByteBufferStaxUnmarshaller();
            }
            return f9084a;
        }
    }
}
