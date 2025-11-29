package com.amazonaws.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.util.Base64;
import com.umeng.socialize.net.utils.C16443b;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes2.dex */
public class SimpleTypeJsonUnmarshallers {

    /* loaded from: classes2.dex */
    public static class StringJsonUnmarshaller implements Unmarshaller<String, JsonUnmarshallerContext> {

        /* renamed from: a */
        private static StringJsonUnmarshaller f9079a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public String mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
            return jsonUnmarshallerContext.m62088a().mo61796h();
        }

        /* renamed from: a */
        public static StringJsonUnmarshaller m62058a() {
            if (f9079a == null) {
                f9079a = new StringJsonUnmarshaller();
            }
            return f9079a;
        }
    }

    /* loaded from: classes2.dex */
    public static class DoubleJsonUnmarshaller implements Unmarshaller<Double, JsonUnmarshallerContext> {

        /* renamed from: a */
        private static DoubleJsonUnmarshaller f9075a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Double mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
            String h = jsonUnmarshallerContext.m62088a().mo61796h();
            if (h == null) {
                return null;
            }
            return Double.valueOf(Double.parseDouble(h));
        }

        /* renamed from: a */
        public static DoubleJsonUnmarshaller m62066a() {
            if (f9075a == null) {
                f9075a = new DoubleJsonUnmarshaller();
            }
            return f9075a;
        }
    }

    /* loaded from: classes2.dex */
    public static class IntegerJsonUnmarshaller implements Unmarshaller<Integer, JsonUnmarshallerContext> {

        /* renamed from: a */
        private static IntegerJsonUnmarshaller f9077a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Integer mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
            String h = jsonUnmarshallerContext.m62088a().mo61796h();
            if (h == null) {
                return null;
            }
            return Integer.valueOf(Integer.parseInt(h));
        }

        /* renamed from: a */
        public static IntegerJsonUnmarshaller m62062a() {
            if (f9077a == null) {
                f9077a = new IntegerJsonUnmarshaller();
            }
            return f9077a;
        }
    }

    /* loaded from: classes2.dex */
    public static class BigIntegerJsonUnmarshaller implements Unmarshaller<BigInteger, JsonUnmarshallerContext> {

        /* renamed from: a */
        private static BigIntegerJsonUnmarshaller f9069a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public BigInteger mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
            String h = jsonUnmarshallerContext.m62088a().mo61796h();
            if (h == null) {
                return null;
            }
            return new BigInteger(h);
        }

        /* renamed from: a */
        public static BigIntegerJsonUnmarshaller m62076a() {
            if (f9069a == null) {
                f9069a = new BigIntegerJsonUnmarshaller();
            }
            return f9069a;
        }
    }

    /* loaded from: classes2.dex */
    public static class BigDecimalJsonUnmarshaller implements Unmarshaller<BigDecimal, JsonUnmarshallerContext> {

        /* renamed from: a */
        private static BigDecimalJsonUnmarshaller f9068a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public BigDecimal mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
            String h = jsonUnmarshallerContext.m62088a().mo61796h();
            if (h == null) {
                return null;
            }
            return new BigDecimal(h);
        }

        /* renamed from: a */
        public static BigDecimalJsonUnmarshaller m62078a() {
            if (f9068a == null) {
                f9068a = new BigDecimalJsonUnmarshaller();
            }
            return f9068a;
        }
    }

    /* loaded from: classes2.dex */
    public static class BooleanJsonUnmarshaller implements Unmarshaller<Boolean, JsonUnmarshallerContext> {

        /* renamed from: a */
        private static BooleanJsonUnmarshaller f9070a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Boolean mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
            String h = jsonUnmarshallerContext.m62088a().mo61796h();
            if (h == null) {
                return null;
            }
            return Boolean.valueOf(Boolean.parseBoolean(h));
        }

        /* renamed from: a */
        public static BooleanJsonUnmarshaller m62074a() {
            if (f9070a == null) {
                f9070a = new BooleanJsonUnmarshaller();
            }
            return f9070a;
        }
    }

    /* loaded from: classes2.dex */
    public static class FloatJsonUnmarshaller implements Unmarshaller<Float, JsonUnmarshallerContext> {

        /* renamed from: a */
        private static FloatJsonUnmarshaller f9076a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Float mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
            String h = jsonUnmarshallerContext.m62088a().mo61796h();
            if (h == null) {
                return null;
            }
            return Float.valueOf(h);
        }

        /* renamed from: a */
        public static FloatJsonUnmarshaller m62064a() {
            if (f9076a == null) {
                f9076a = new FloatJsonUnmarshaller();
            }
            return f9076a;
        }
    }

    /* loaded from: classes2.dex */
    public static class LongJsonUnmarshaller implements Unmarshaller<Long, JsonUnmarshallerContext> {

        /* renamed from: a */
        private static LongJsonUnmarshaller f9078a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Long mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
            String h = jsonUnmarshallerContext.m62088a().mo61796h();
            if (h == null) {
                return null;
            }
            return Long.valueOf(Long.parseLong(h));
        }

        /* renamed from: a */
        public static LongJsonUnmarshaller m62060a() {
            if (f9078a == null) {
                f9078a = new LongJsonUnmarshaller();
            }
            return f9078a;
        }
    }

    /* loaded from: classes2.dex */
    public static class ByteJsonUnmarshaller implements Unmarshaller<Byte, JsonUnmarshallerContext> {

        /* renamed from: a */
        private static ByteJsonUnmarshaller f9072a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Byte mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
            String h = jsonUnmarshallerContext.m62088a().mo61796h();
            if (h == null) {
                return null;
            }
            return Byte.valueOf(h);
        }

        /* renamed from: a */
        public static ByteJsonUnmarshaller m62070a() {
            if (f9072a == null) {
                f9072a = new ByteJsonUnmarshaller();
            }
            return f9072a;
        }
    }

    /* loaded from: classes2.dex */
    public static class DateJsonUnmarshaller implements Unmarshaller<Date, JsonUnmarshallerContext> {

        /* renamed from: a */
        private static final int f9073a = 1000;

        /* renamed from: b */
        private static DateJsonUnmarshaller f9074b;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Date mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
            String h = jsonUnmarshallerContext.m62088a().mo61796h();
            if (h == null) {
                return null;
            }
            try {
                return new Date(NumberFormat.getInstance(new Locale(C16443b.f51497i)).parse(h).longValue() * 1000);
            } catch (ParseException e) {
                throw new AmazonClientException("Unable to parse date '" + h + "':  " + e.getMessage(), e);
            }
        }

        /* renamed from: a */
        public static DateJsonUnmarshaller m62068a() {
            if (f9074b == null) {
                f9074b = new DateJsonUnmarshaller();
            }
            return f9074b;
        }
    }

    /* loaded from: classes2.dex */
    public static class ByteBufferJsonUnmarshaller implements Unmarshaller<ByteBuffer, JsonUnmarshallerContext> {

        /* renamed from: a */
        private static ByteBufferJsonUnmarshaller f9071a;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public ByteBuffer mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
            return ByteBuffer.wrap(Base64.decode(jsonUnmarshallerContext.m62088a().mo61796h()));
        }

        /* renamed from: a */
        public static ByteBufferJsonUnmarshaller m62072a() {
            if (f9071a == null) {
                f9071a = new ByteBufferJsonUnmarshaller();
            }
            return f9071a;
        }
    }
}
