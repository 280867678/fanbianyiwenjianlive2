package org.fourthline.cling.model.types;

import com.coremedia.iso.boxes.UserBox;
import com.slzhibo.library.analytics.AopConstants;
import com.slzhibo.library.ui.view.widget.matisse.internal.loader.AlbumLoader;
import java.net.URI;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public interface Datatype<V> {

    public enum Builtin {
        UI1("ui1", new UnsignedIntegerOneByteDatatype()),
        UI2("ui2", new UnsignedIntegerTwoBytesDatatype()),
        UI4("ui4", new UnsignedIntegerFourBytesDatatype()),
        I1("i1", new IntegerDatatype(1)),
        I2(r6, new IntegerDatatype(2)),
        I2_SHORT(r6, new ShortDatatype()),
        I4("i4", new IntegerDatatype(4)),
        INT("int", new IntegerDatatype(4)),
        R4("r4", new FloatDatatype()),
        R8("r8", new DoubleDatatype()),
        NUMBER("number", new DoubleDatatype()),
        FIXED144("fixed.14.4", new DoubleDatatype()),
        FLOAT("float", new DoubleDatatype()),
        CHAR("char", new CharacterDatatype()),
        STRING("string", new StringDatatype()),
        DATE("date", new DateTimeDatatype(new String[]{r13}, r13)),
        DATETIME("dateTime", new DateTimeDatatype(new String[]{r13, r12}, r12)),
        DATETIME_TZ("dateTime.tz", new DateTimeDatatype(new String[]{r13, r12, "yyyy-MM-dd'T'HH:mm:ssZ"}, "yyyy-MM-dd'T'HH:mm:ssZ")),
        TIME(AopConstants.TIME_KEY, new DateTimeDatatype(new String[]{r11}, r11)),
        TIME_TZ("time.tz", new DateTimeDatatype(new String[]{"HH:mm:ssZ", r11}, "HH:mm:ssZ")),
        BOOLEAN("boolean", new BooleanDatatype()),
        BIN_BASE64("bin.base64", new Base64Datatype()),
        BIN_HEX("bin.hex", new BinHexDatatype()),
        URI(AlbumLoader.COLUMN_URI, new URIDatatype()),
        UUID(UserBox.TYPE, new StringDatatype());
        
        private static Map<String, Builtin> byName;
        private Datatype datatype;
        private String descriptorName;

        static {
            byName = new HashMap<String, Builtin>() {
                {
                    for (Builtin builtin : Builtin.values()) {
                        if (!containsKey(builtin.getDescriptorName().toLowerCase(Locale.ROOT))) {
                            put(builtin.getDescriptorName().toLowerCase(Locale.ROOT), builtin);
                        }
                    }
                }
            };
        }

        private <VT> Builtin(String str, AbstractDatatype<VT> abstractDatatype) {
            abstractDatatype.setBuiltin(this);
            this.descriptorName = str;
            this.datatype = abstractDatatype;
        }

        public String getDescriptorName() {
            return this.descriptorName;
        }

        public Datatype getDatatype() {
            return this.datatype;
        }

        public static Builtin getByDescriptorName(String str) {
            return str == null ? null : (Builtin) byName.get(str.toLowerCase(Locale.ROOT));
        }

        public static boolean isNumeric(Builtin builtin) {
            return (builtin == null || !(builtin.equals(UI1) || builtin.equals(UI2) || builtin.equals(UI4) || builtin.equals(I1) || builtin.equals(I2) || builtin.equals(I4) || builtin.equals(INT) != null)) ? null : true;
        }
    }

    public enum Default {
        BOOLEAN(Boolean.class, Builtin.BOOLEAN),
        BOOLEAN_PRIMITIVE(Boolean.TYPE, Builtin.BOOLEAN),
        SHORT(Short.class, r2),
        SHORT_PRIMITIVE(Short.TYPE, Builtin.I2_SHORT),
        INTEGER(Integer.class, Builtin.I4),
        INTEGER_PRIMITIVE(Integer.TYPE, Builtin.I4),
        UNSIGNED_INTEGER_ONE_BYTE(UnsignedIntegerOneByte.class, Builtin.UI1),
        UNSIGNED_INTEGER_TWO_BYTES(UnsignedIntegerTwoBytes.class, Builtin.UI2),
        UNSIGNED_INTEGER_FOUR_BYTES(UnsignedIntegerFourBytes.class, Builtin.UI4),
        FLOAT(Float.class, Builtin.R4),
        FLOAT_PRIMITIVE(Float.TYPE, Builtin.R4),
        DOUBLE(Double.class, Builtin.FLOAT),
        DOUBLE_PRIMTIIVE(Double.TYPE, Builtin.FLOAT),
        CHAR(Character.class, Builtin.CHAR),
        CHAR_PRIMITIVE(Character.TYPE, Builtin.CHAR),
        STRING(String.class, Builtin.STRING),
        CALENDAR(Calendar.class, Builtin.DATETIME),
        BYTES(byte[].class, Builtin.BIN_BASE64),
        URI(URI.class, Builtin.URI);
        
        private Builtin builtinType;
        private Class javaType;

        private Default(Class cls, Builtin builtin) {
            this.javaType = cls;
            this.builtinType = builtin;
        }

        public Class getJavaType() {
            return this.javaType;
        }

        public Builtin getBuiltinType() {
            return this.builtinType;
        }

        public static Default getByJavaType(Class cls) {
            for (Default defaultR : values()) {
                if (defaultR.getJavaType().equals(cls)) {
                    return defaultR;
                }
            }
            return null;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getJavaType());
            stringBuilder.append(" => ");
            stringBuilder.append(getBuiltinType());
            return stringBuilder.toString();
        }
    }

    Builtin getBuiltin();

    String getDisplayString();

    String getString(V v) throws InvalidValueException;

    boolean isHandlingJavaType(Class cls);

    boolean isValid(V v);

    V valueOf(String str) throws InvalidValueException;
}
