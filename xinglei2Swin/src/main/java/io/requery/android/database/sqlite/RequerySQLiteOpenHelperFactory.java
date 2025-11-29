package io.requery.android.database.sqlite;

import android.content.Context;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteOpenHelper.Callback;
import androidx.sqlite.db.SupportSQLiteOpenHelper.Configuration;
import androidx.sqlite.db.SupportSQLiteOpenHelper.Factory;
import io.requery.android.database.DatabaseErrorHandler;
import java.util.Collections;

public final class RequerySQLiteOpenHelperFactory implements Factory {
    private final Iterable<ConfigurationOptions> configurationOptions;

    private static final class CallbackDatabaseErrorHandler implements DatabaseErrorHandler {
        private final Callback callback;

        CallbackDatabaseErrorHandler(Callback callback) {
            this.callback = callback;
        }

        public void onCorruption(SQLiteDatabase sQLiteDatabase) {
            this.callback.onCorruption(sQLiteDatabase);
        }
    }

    private static final class CallbackSQLiteOpenHelper extends SQLiteOpenHelper {
        private final Callback callback;
        private final Iterable<ConfigurationOptions> configurationOptions;

        CallbackSQLiteOpenHelper(Context context, String str, Callback callback, Iterable<ConfigurationOptions> iterable) {
            super(context, str, null, callback.version, new CallbackDatabaseErrorHandler(callback));
            this.callback = callback;
            this.configurationOptions = iterable;
        }

        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.callback.onConfigure(sQLiteDatabase);
        }

        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.callback.onCreate(sQLiteDatabase);
        }

        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.callback.onUpgrade(sQLiteDatabase, i, i2);
        }

        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.callback.onDowngrade(sQLiteDatabase, i, i2);
        }

        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            this.callback.onOpen(sQLiteDatabase);
        }

        protected SQLiteDatabaseConfiguration createConfiguration(String str, int i) {
            str = super.createConfiguration(str, i);
            for (ConfigurationOptions apply : this.configurationOptions) {
                str = apply.apply(str);
            }
            return str;
        }
    }

    public interface ConfigurationOptions {
        SQLiteDatabaseConfiguration apply(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration);
    }

    public RequerySQLiteOpenHelperFactory(Iterable<ConfigurationOptions> iterable) {
        this.configurationOptions = iterable;
    }

    public RequerySQLiteOpenHelperFactory() {
        this(Collections.emptyList());
    }

    public SupportSQLiteOpenHelper create(Configuration configuration) {
        return new CallbackSQLiteOpenHelper(configuration.context, configuration.name, configuration.callback, this.configurationOptions);
    }
}
