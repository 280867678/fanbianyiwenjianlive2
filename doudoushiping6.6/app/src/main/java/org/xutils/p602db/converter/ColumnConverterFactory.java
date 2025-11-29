package org.xutils.p602db.converter;

import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import org.xutils.common.util.LogUtil;
import org.xutils.p602db.sqlite.ColumnDbType;

/* renamed from: org.xutils.db.converter.ColumnConverterFactory */
/* loaded from: classes3.dex */
public final class ColumnConverterFactory {

    /* renamed from: a */
    private static final ConcurrentHashMap<String, ColumnConverter> f66876a = new ConcurrentHashMap<>();

    private ColumnConverterFactory() {
    }

    public static ColumnConverter getColumnConverter(Class cls) {
        ColumnConverter columnConverter;
        if (f66876a.containsKey(cls.getName())) {
            columnConverter = f66876a.get(cls.getName());
        } else {
            if (ColumnConverter.class.isAssignableFrom(cls)) {
                try {
                    columnConverter = (ColumnConverter) cls.newInstance();
                    if (columnConverter != null) {
                        f66876a.put(cls.getName(), columnConverter);
                    }
                } catch (Throwable th) {
                    LogUtil.m973e(th.getMessage(), th);
                }
            }
            columnConverter = null;
        }
        if (columnConverter != null) {
            return columnConverter;
        }
        throw new RuntimeException("Database Column Not Support: " + cls.getName() + ", please impl ColumnConverter or use ColumnConverterFactory#registerColumnConverter(...)");
    }

    public static ColumnDbType getDbColumnType(Class cls) {
        return getColumnConverter(cls).getColumnDbType();
    }

    public static void registerColumnConverter(Class cls, ColumnConverter columnConverter) {
        f66876a.put(cls.getName(), columnConverter);
    }

    public static boolean isSupportColumnConverter(Class cls) {
        if (f66876a.containsKey(cls.getName())) {
            return true;
        }
        if (ColumnConverter.class.isAssignableFrom(cls)) {
            try {
                ColumnConverter columnConverter = (ColumnConverter) cls.newInstance();
                if (columnConverter != null) {
                    f66876a.put(cls.getName(), columnConverter);
                }
                return columnConverter == null;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    static {
        BooleanColumnConverter booleanColumnConverter = new BooleanColumnConverter();
        f66876a.put(Boolean.TYPE.getName(), booleanColumnConverter);
        f66876a.put(Boolean.class.getName(), booleanColumnConverter);
        f66876a.put(byte[].class.getName(), new ByteArrayColumnConverter());
        ByteColumnConverter byteColumnConverter = new ByteColumnConverter();
        f66876a.put(Byte.TYPE.getName(), byteColumnConverter);
        f66876a.put(Byte.class.getName(), byteColumnConverter);
        CharColumnConverter charColumnConverter = new CharColumnConverter();
        f66876a.put(Character.TYPE.getName(), charColumnConverter);
        f66876a.put(Character.class.getName(), charColumnConverter);
        f66876a.put(Date.class.getName(), new DateColumnConverter());
        DoubleColumnConverter doubleColumnConverter = new DoubleColumnConverter();
        f66876a.put(Double.TYPE.getName(), doubleColumnConverter);
        f66876a.put(Double.class.getName(), doubleColumnConverter);
        FloatColumnConverter floatColumnConverter = new FloatColumnConverter();
        f66876a.put(Float.TYPE.getName(), floatColumnConverter);
        f66876a.put(Float.class.getName(), floatColumnConverter);
        IntegerColumnConverter integerColumnConverter = new IntegerColumnConverter();
        f66876a.put(Integer.TYPE.getName(), integerColumnConverter);
        f66876a.put(Integer.class.getName(), integerColumnConverter);
        LongColumnConverter longColumnConverter = new LongColumnConverter();
        f66876a.put(Long.TYPE.getName(), longColumnConverter);
        f66876a.put(Long.class.getName(), longColumnConverter);
        ShortColumnConverter shortColumnConverter = new ShortColumnConverter();
        f66876a.put(Short.TYPE.getName(), shortColumnConverter);
        f66876a.put(Short.class.getName(), shortColumnConverter);
        f66876a.put(java.sql.Date.class.getName(), new SqlDateColumnConverter());
        f66876a.put(String.class.getName(), new StringColumnConverter());
    }
}
