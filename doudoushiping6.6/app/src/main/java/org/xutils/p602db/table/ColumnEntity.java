package org.xutils.p602db.table;

import android.database.Cursor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.xutils.common.util.LogUtil;
import org.xutils.p602db.annotation.Column;
import org.xutils.p602db.converter.ColumnConverter;
import org.xutils.p602db.converter.ColumnConverterFactory;
import org.xutils.p602db.sqlite.ColumnDbType;

/* renamed from: org.xutils.db.table.ColumnEntity */
/* loaded from: classes3.dex */
public final class ColumnEntity {

    /* renamed from: a */
    private final String f66884a;

    /* renamed from: b */
    private final boolean f66885b;

    /* renamed from: c */
    private final boolean f66886c;
    protected final ColumnConverter columnConverter;
    protected final Field columnField;
    protected final Method getMethod;
    protected final String name;
    protected final Method setMethod;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColumnEntity(Class<?> cls, Field field, Column column) {
        field.setAccessible(true);
        this.columnField = field;
        this.name = column.name();
        this.f66884a = column.property();
        this.f66885b = column.isId();
        Class<?> type = field.getType();
        this.f66886c = this.f66885b && column.autoGen() && ColumnUtils.isAutoIdType(type);
        this.columnConverter = ColumnConverterFactory.getColumnConverter(type);
        this.getMethod = ColumnUtils.m937a(cls, field);
        Method method = this.getMethod;
        if (method != null && !method.isAccessible()) {
            this.getMethod.setAccessible(true);
        }
        this.setMethod = ColumnUtils.m936b(cls, field);
        Method method2 = this.setMethod;
        if (method2 != null && !method2.isAccessible()) {
            this.setMethod.setAccessible(true);
        }
    }

    public void setValueFromCursor(Object obj, Cursor cursor, int i) {
        Object fieldValue = this.columnConverter.getFieldValue(cursor, i);
        if (fieldValue != null) {
            Method method = this.setMethod;
            if (method != null) {
                try {
                    method.invoke(obj, fieldValue);
                } catch (Throwable th) {
                    LogUtil.m973e(th.getMessage(), th);
                }
            } else {
                try {
                    this.columnField.set(obj, fieldValue);
                } catch (Throwable th2) {
                    LogUtil.m973e(th2.getMessage(), th2);
                }
            }
        }
    }

    public Object getColumnValue(Object obj) {
        Object fieldValue = getFieldValue(obj);
        if (!this.f66886c || (!fieldValue.equals(0L) && !fieldValue.equals(0))) {
            return this.columnConverter.fieldValue2DbValue(fieldValue);
        }
        return null;
    }

    public void setAutoIdValue(Object obj, long j) {
        Object valueOf = Long.valueOf(j);
        if (ColumnUtils.isInteger(this.columnField.getType())) {
            valueOf = Integer.valueOf((int) j);
        }
        Method method = this.setMethod;
        if (method != null) {
            try {
                method.invoke(obj, valueOf);
            } catch (Throwable th) {
                LogUtil.m973e(th.getMessage(), th);
            }
        } else {
            try {
                this.columnField.set(obj, valueOf);
            } catch (Throwable th2) {
                LogUtil.m973e(th2.getMessage(), th2);
            }
        }
    }

    public Object getFieldValue(Object obj) {
        if (obj != null) {
            Method method = this.getMethod;
            if (method != null) {
                try {
                    return method.invoke(obj, new Object[0]);
                } catch (Throwable th) {
                    LogUtil.m973e(th.getMessage(), th);
                }
            } else {
                try {
                    return this.columnField.get(obj);
                } catch (Throwable th2) {
                    LogUtil.m973e(th2.getMessage(), th2);
                }
            }
        }
        return null;
    }

    public String getName() {
        return this.name;
    }

    public String getProperty() {
        return this.f66884a;
    }

    public boolean isId() {
        return this.f66885b;
    }

    public boolean isAutoId() {
        return this.f66886c;
    }

    public Field getColumnField() {
        return this.columnField;
    }

    public ColumnConverter getColumnConverter() {
        return this.columnConverter;
    }

    public ColumnDbType getColumnDbType() {
        return this.columnConverter.getColumnDbType();
    }

    public String toString() {
        return this.name;
    }
}
