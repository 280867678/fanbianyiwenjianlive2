package com.fasterxml.jackson.annotation;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Locale;
import java.util.TimeZone;

@AbstractC4736a
@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes3.dex */
public @interface JsonFormat {

    /* renamed from: a */
    public static final String f13889a = "##default";

    /* renamed from: b */
    public static final String f13890b = "##default";

    /* loaded from: classes3.dex */
    public enum Feature {
        ACCEPT_SINGLE_VALUE_AS_ARRAY,
        ACCEPT_CASE_INSENSITIVE_PROPERTIES,
        WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS,
        WRITE_DATES_WITH_ZONE_ID,
        WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED,
        WRITE_SORTED_MAP_ENTRIES,
        ADJUST_DATES_TO_CONTEXT_TIME_ZONE
    }

    /* renamed from: a */
    String m54910a() default "";

    /* renamed from: b */
    Shape m54909b() default Shape.ANY;

    /* renamed from: c */
    String m54908c() default "##default";

    /* renamed from: d */
    String m54907d() default "##default";

    /* renamed from: e */
    OptBoolean m54906e() default OptBoolean.DEFAULT;

    /* renamed from: f */
    Feature[] m54905f() default {};

    /* renamed from: g */
    Feature[] m54904g() default {};

    /* loaded from: classes3.dex */
    public enum Shape {
        ANY,
        NATURAL,
        SCALAR,
        ARRAY,
        OBJECT,
        NUMBER,
        NUMBER_FLOAT,
        NUMBER_INT,
        STRING,
        BOOLEAN;

        public boolean isNumeric() {
            return this == NUMBER || this == NUMBER_INT || this == NUMBER_FLOAT;
        }

        public boolean isStructured() {
            return this == OBJECT || this == ARRAY;
        }
    }

    /* renamed from: com.fasterxml.jackson.annotation.JsonFormat$a */
    /* loaded from: classes3.dex */
    public static class C4732a {

        /* renamed from: c */
        private static final C4732a f13895c = new C4732a(0, 0);

        /* renamed from: a */
        private final int f13896a;

        /* renamed from: b */
        private final int f13897b;

        private C4732a(int i, int i2) {
            this.f13896a = i;
            this.f13897b = i2;
        }

        /* renamed from: a */
        public static C4732a m54902a() {
            return f13895c;
        }

        /* renamed from: a */
        public static C4732a m54899a(JsonFormat jsonFormat) {
            return m54897a(jsonFormat.m54905f(), jsonFormat.m54904g());
        }

        /* renamed from: a */
        public static C4732a m54897a(Feature[] featureArr, Feature[] featureArr2) {
            int i = 0;
            for (Feature feature : featureArr) {
                i |= 1 << feature.ordinal();
            }
            int i2 = 0;
            for (Feature feature2 : featureArr2) {
                i2 |= 1 << feature2.ordinal();
            }
            return new C4732a(i, i2);
        }

        /* renamed from: a */
        public C4732a m54900a(C4732a aVar) {
            if (aVar == null) {
                return this;
            }
            int i = aVar.f13897b;
            int i2 = aVar.f13896a;
            if (i == 0 && i2 == 0) {
                return this;
            }
            if (this.f13896a == 0 && this.f13897b == 0) {
                return aVar;
            }
            int i3 = this.f13896a;
            int i4 = ((i ^ (-1)) & i3) | i2;
            int i5 = this.f13897b;
            int i6 = i | ((i2 ^ (-1)) & i5);
            return (i4 == i3 && i6 == i5) ? this : new C4732a(i4, i6);
        }

        /* renamed from: a */
        public C4732a m54898a(Feature... featureArr) {
            int i = this.f13896a;
            for (Feature feature : featureArr) {
                i |= 1 << feature.ordinal();
            }
            return i == this.f13896a ? this : new C4732a(i, this.f13897b);
        }

        /* renamed from: b */
        public C4732a m54896b(Feature... featureArr) {
            int i = this.f13897b;
            for (Feature feature : featureArr) {
                i |= 1 << feature.ordinal();
            }
            return i == this.f13897b ? this : new C4732a(this.f13896a, i);
        }

        /* renamed from: a */
        public Boolean m54901a(Feature feature) {
            int ordinal = 1 << feature.ordinal();
            if ((this.f13897b & ordinal) != 0) {
                return Boolean.FALSE;
            }
            if ((ordinal & this.f13896a) != 0) {
                return Boolean.TRUE;
            }
            return null;
        }

        public String toString() {
            return this == f13895c ? "EMPTY" : String.format("(enabled=0x%x,disabled=0x%x)", Integer.valueOf(this.f13896a), Integer.valueOf(this.f13897b));
        }

        public int hashCode() {
            return this.f13897b + this.f13896a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            C4732a aVar = (C4732a) obj;
            return aVar.f13896a == this.f13896a && aVar.f13897b == this.f13897b;
        }
    }

    /* loaded from: classes3.dex */
    public static class Value implements AbstractC4740b<JsonFormat>, Serializable {

        /* renamed from: a */
        private static final Value f13893a = new Value();
        private static final long serialVersionUID = 1;
        private final C4732a _features;
        private final Boolean _lenient;
        private final Locale _locale;
        private final String _pattern;
        private final Shape _shape;
        private final String _timezoneStr;

        /* renamed from: b */
        private transient TimeZone f13894b;

        public Value() {
            this("", Shape.ANY, "", "", C4732a.m54902a(), (Boolean) null);
        }

        public Value(JsonFormat jsonFormat) {
            this(jsonFormat.m54910a(), jsonFormat.m54909b(), jsonFormat.m54908c(), jsonFormat.m54907d(), C4732a.m54899a(jsonFormat), jsonFormat.m54906e().asBoolean());
        }

        public Value(String str, Shape shape, String str2, String str3, C4732a aVar, Boolean bool) {
            this(str, shape, (str2 == null || str2.length() == 0 || "##default".equals(str2)) ? null : new Locale(str2), (str3 == null || str3.length() == 0 || "##default".equals(str3)) ? null : str3, null, aVar, bool);
        }

        public Value(String str, Shape shape, Locale locale, TimeZone timeZone, C4732a aVar, Boolean bool) {
            this._pattern = str;
            this._shape = shape == null ? Shape.ANY : shape;
            this._locale = locale;
            this.f13894b = timeZone;
            this._timezoneStr = null;
            this._features = aVar == null ? C4732a.m54902a() : aVar;
            this._lenient = bool;
        }

        public Value(String str, Shape shape, Locale locale, String str2, TimeZone timeZone, C4732a aVar, Boolean bool) {
            this._pattern = str;
            this._shape = shape == null ? Shape.ANY : shape;
            this._locale = locale;
            this.f13894b = timeZone;
            this._timezoneStr = str2;
            this._features = aVar == null ? C4732a.m54902a() : aVar;
            this._lenient = bool;
        }

        @Deprecated
        public Value(String str, Shape shape, Locale locale, String str2, TimeZone timeZone, C4732a aVar) {
            this(str, shape, locale, str2, timeZone, aVar, null);
        }

        @Deprecated
        public Value(String str, Shape shape, String str2, String str3, C4732a aVar) {
            this(str, shape, str2, str3, aVar, (Boolean) null);
        }

        @Deprecated
        public Value(String str, Shape shape, Locale locale, TimeZone timeZone, C4732a aVar) {
            this(str, shape, locale, timeZone, aVar, (Boolean) null);
        }

        public static final Value empty() {
            return f13893a;
        }

        public static Value merge(Value value, Value value2) {
            return value == null ? value2 : value.withOverrides(value2);
        }

        public static Value mergeAll(Value... valueArr) {
            Value value = null;
            for (Value value2 : valueArr) {
                if (value2 != null) {
                    if (value != null) {
                        value2 = value.withOverrides(value2);
                    }
                    value = value2;
                }
            }
            return value;
        }

        public static final Value from(JsonFormat jsonFormat) {
            return jsonFormat == null ? f13893a : new Value(jsonFormat);
        }

        public final Value withOverrides(Value value) {
            Value value2;
            C4732a aVar;
            TimeZone timeZone;
            String str;
            if (value == null || value == (value2 = f13893a) || value == this) {
                return this;
            }
            if (this == value2) {
                return value;
            }
            String str2 = value._pattern;
            if (str2 == null || str2.isEmpty()) {
                str2 = this._pattern;
            }
            String str3 = str2;
            Shape shape = value._shape;
            if (shape == Shape.ANY) {
                shape = this._shape;
            }
            Shape shape2 = shape;
            Locale locale = value._locale;
            if (locale == null) {
                locale = this._locale;
            }
            Locale locale2 = locale;
            C4732a aVar2 = this._features;
            if (aVar2 == null) {
                aVar = value._features;
            } else {
                aVar = aVar2.m54900a(value._features);
            }
            C4732a aVar3 = aVar;
            Boolean bool = value._lenient;
            if (bool == null) {
                bool = this._lenient;
            }
            Boolean bool2 = bool;
            String str4 = value._timezoneStr;
            if (str4 == null || str4.isEmpty()) {
                str = this._timezoneStr;
                timeZone = this.f13894b;
            } else {
                timeZone = value.f13894b;
                str = str4;
            }
            return new Value(str3, shape2, locale2, str, timeZone, aVar3, bool2);
        }

        public static Value forPattern(String str) {
            return new Value(str, null, null, null, null, C4732a.m54902a(), null);
        }

        public static Value forShape(Shape shape) {
            return new Value(null, shape, null, null, null, C4732a.m54902a(), null);
        }

        public static Value forLeniency(boolean z) {
            return new Value(null, null, null, null, null, C4732a.m54902a(), Boolean.valueOf(z));
        }

        public Value withPattern(String str) {
            return new Value(str, this._shape, this._locale, this._timezoneStr, this.f13894b, this._features, this._lenient);
        }

        public Value withShape(Shape shape) {
            return shape == this._shape ? this : new Value(this._pattern, shape, this._locale, this._timezoneStr, this.f13894b, this._features, this._lenient);
        }

        public Value withLocale(Locale locale) {
            return new Value(this._pattern, this._shape, locale, this._timezoneStr, this.f13894b, this._features, this._lenient);
        }

        public Value withTimeZone(TimeZone timeZone) {
            return new Value(this._pattern, this._shape, this._locale, null, timeZone, this._features, this._lenient);
        }

        public Value withLenient(Boolean bool) {
            return bool == this._lenient ? this : new Value(this._pattern, this._shape, this._locale, this._timezoneStr, this.f13894b, this._features, bool);
        }

        public Value withFeature(Feature feature) {
            C4732a a = this._features.m54898a(feature);
            return a == this._features ? this : new Value(this._pattern, this._shape, this._locale, this._timezoneStr, this.f13894b, a, this._lenient);
        }

        public Value withoutFeature(Feature feature) {
            C4732a b = this._features.m54896b(feature);
            return b == this._features ? this : new Value(this._pattern, this._shape, this._locale, this._timezoneStr, this.f13894b, b, this._lenient);
        }

        @Override // com.fasterxml.jackson.annotation.AbstractC4740b
        public Class<JsonFormat> valueFor() {
            return JsonFormat.class;
        }

        public String getPattern() {
            return this._pattern;
        }

        public Shape getShape() {
            return this._shape;
        }

        public Locale getLocale() {
            return this._locale;
        }

        public Boolean getLenient() {
            return this._lenient;
        }

        public boolean isLenient() {
            return Boolean.TRUE.equals(this._lenient);
        }

        public String timeZoneAsString() {
            TimeZone timeZone = this.f13894b;
            if (timeZone != null) {
                return timeZone.getID();
            }
            return this._timezoneStr;
        }

        public TimeZone getTimeZone() {
            TimeZone timeZone = this.f13894b;
            if (timeZone != null) {
                return timeZone;
            }
            String str = this._timezoneStr;
            if (str == null) {
                return null;
            }
            TimeZone timeZone2 = TimeZone.getTimeZone(str);
            this.f13894b = timeZone2;
            return timeZone2;
        }

        public boolean hasShape() {
            return this._shape != Shape.ANY;
        }

        public boolean hasPattern() {
            String str = this._pattern;
            return str != null && str.length() > 0;
        }

        public boolean hasLocale() {
            return this._locale != null;
        }

        public boolean hasTimeZone() {
            String str;
            return this.f13894b != null || ((str = this._timezoneStr) != null && !str.isEmpty());
        }

        public boolean hasLenient() {
            return this._lenient != null;
        }

        public Boolean getFeature(Feature feature) {
            return this._features.m54901a(feature);
        }

        public C4732a getFeatures() {
            return this._features;
        }

        public String toString() {
            return String.format("JsonFormat.Value(pattern=%s,shape=%s,lenient=%s,locale=%s,timezone=%s,features=%s)", this._pattern, this._shape, this._lenient, this._locale, this._timezoneStr, this._features);
        }

        public int hashCode() {
            String str = this._timezoneStr;
            int hashCode = str == null ? 1 : str.hashCode();
            String str2 = this._pattern;
            if (str2 != null) {
                hashCode ^= str2.hashCode();
            }
            int hashCode2 = hashCode + this._shape.hashCode();
            Boolean bool = this._lenient;
            if (bool != null) {
                hashCode2 ^= bool.hashCode();
            }
            Locale locale = this._locale;
            if (locale != null) {
                hashCode2 += locale.hashCode();
            }
            return hashCode2 ^ this._features.hashCode();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            Value value = (Value) obj;
            return this._shape == value._shape && this._features.equals(value._features) && m54903a(this._lenient, value._lenient) && m54903a(this._timezoneStr, value._timezoneStr) && m54903a(this._pattern, value._pattern) && m54903a(this.f13894b, value.f13894b) && m54903a(this._locale, value._locale);
        }

        /* renamed from: a */
        private static <T> boolean m54903a(T t, T t2) {
            if (t == null) {
                return t2 == null;
            }
            if (t2 == null) {
                return false;
            }
            return t.equals(t2);
        }
    }
}
