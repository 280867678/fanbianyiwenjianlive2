package com.slzhibo.library.utils.litepal.tablemanager.model;

import android.text.TextUtils;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;

public class ColumnModel {
    private String columnName;
    private String columnType;
    private String defaultValue = "";
    private boolean isNullable = true;
    private boolean isUnique = false;

    public String getColumnName() {
        return this.columnName;
    }

    public void setColumnName(String str) {
        this.columnName = str;
    }

    public String getColumnType() {
        return this.columnType;
    }

    public void setColumnType(String str) {
        this.columnType = str;
    }

    public boolean isNullable() {
        return this.isNullable;
    }

    public void setNullable(boolean z) {
        this.isNullable = z;
    }

    public boolean isUnique() {
        return this.isUnique;
    }

    public void setUnique(boolean z) {
        this.isUnique = z;
    }

    public String getDefaultValue() {
        return this.defaultValue;
    }

    public void setDefaultValue(String str) {
        if (!"text".equalsIgnoreCase(this.columnType)) {
            this.defaultValue = str;
        } else if (!TextUtils.isEmpty(str)) {
            StringBuilder stringBuilder = new StringBuilder();
            String str2 = "'";
            stringBuilder.append(str2);
            stringBuilder.append(str);
            stringBuilder.append(str2);
            this.defaultValue = stringBuilder.toString();
        }
    }

    public boolean isIdColumn() {
        if (!TransferTable.COLUMN_ID.equalsIgnoreCase(this.columnName)) {
            if (!"id".equalsIgnoreCase(this.columnName)) {
                return false;
            }
        }
        return true;
    }
}
