package com.j256.ormlite.p075db;

import com.j256.ormlite.field.DataPersister;
import com.j256.ormlite.field.FieldConverter;
import com.j256.ormlite.field.FieldType;
import com.j256.ormlite.field.SqlType;
import com.j256.ormlite.field.types.BigDecimalStringType;
import com.j256.ormlite.p075db.BaseDatabaseType;
import java.util.List;

/* renamed from: com.j256.ormlite.db.BaseSqliteDatabaseType */
public abstract class BaseSqliteDatabaseType extends BaseDatabaseType {
    public static final FieldConverter booleanConverter = new BaseDatabaseType.BooleanNumberFieldConverter();

    /* access modifiers changed from: package-private */
    /* renamed from: com.j256.ormlite.db.BaseSqliteDatabaseType$1 */
    public static /* synthetic */ class C21201 {
        public static final /* synthetic */ int[] $SwitchMap$com$j256$ormlite$field$SqlType = new int[SqlType.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        static {
            $SwitchMap$com$j256$ormlite$field$SqlType[SqlType.BOOLEAN.ordinal()] = 1;
            $SwitchMap$com$j256$ormlite$field$SqlType[SqlType.BIG_DECIMAL.ordinal()] = 2;
        }
    }

    @Override // com.j256.ormlite.p075db.DatabaseType, com.j256.ormlite.p075db.BaseDatabaseType
    public void appendInsertNoColumns(StringBuilder sb) {
        sb.append("DEFAULT VALUES");
    }

    @Override // com.j256.ormlite.p075db.BaseDatabaseType
    public void appendLongType(StringBuilder sb, FieldType fieldType, int i) {
        sb.append((fieldType.getSqlType() != SqlType.LONG || !fieldType.isGeneratedId()) ? "BIGINT" : "INTEGER");
    }

    @Override // com.j256.ormlite.p075db.BaseDatabaseType
    public void configureGeneratedId(String str, StringBuilder sb, FieldType fieldType, List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        if (fieldType.getSqlType() == SqlType.INTEGER || fieldType.getSqlType() == SqlType.LONG) {
            sb.append("PRIMARY KEY AUTOINCREMENT ");
            return;
        }
        throw new IllegalArgumentException("Sqlite requires that auto-increment generated-id be integer or long type");
    }

    @Override // com.j256.ormlite.p075db.BaseDatabaseType
    public boolean generatedIdSqlAtEnd() {
        return false;
    }

    @Override // com.j256.ormlite.p075db.DatabaseType, com.j256.ormlite.p075db.BaseDatabaseType
    public FieldConverter getFieldConverter(DataPersister dataPersister) {
        int i = C21201.$SwitchMap$com$j256$ormlite$field$SqlType[dataPersister.getSqlType().ordinal()];
        return i != 1 ? i != 2 ? super.getFieldConverter(dataPersister) : BigDecimalStringType.getSingleton() : booleanConverter;
    }

    @Override // com.j256.ormlite.p075db.DatabaseType, com.j256.ormlite.p075db.BaseDatabaseType
    public boolean isCreateIfNotExistsSupported() {
        return true;
    }

    @Override // com.j256.ormlite.p075db.DatabaseType, com.j256.ormlite.p075db.BaseDatabaseType
    public boolean isCreateTableReturnsZero() {
        return false;
    }

    @Override // com.j256.ormlite.p075db.DatabaseType, com.j256.ormlite.p075db.BaseDatabaseType
    public boolean isVarcharFieldWidthSupported() {
        return false;
    }
}
