package com.gg.ssp.net.x.n.db.converter;

import android.database.Cursor;
import com.gg.ssp.net.x.n.db.sqlite.ColumnDbType;

public interface ColumnConverter<T> {
    Object fieldValue2DbValue(T t);

    ColumnDbType getColumnDbType();

    T getFieldValue(Cursor cursor, int i);
}
