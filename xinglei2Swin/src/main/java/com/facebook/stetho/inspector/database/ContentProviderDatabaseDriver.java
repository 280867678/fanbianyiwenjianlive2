package com.facebook.stetho.inspector.database;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver.ExecuteResultHandler;
import com.facebook.stetho.inspector.protocol.module.Database.ExecuteSQLResponse;
import com.facebook.stetho.inspector.protocol.module.DatabaseDriver2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.concurrent.ThreadSafe;

@ThreadSafe
public class ContentProviderDatabaseDriver extends DatabaseDriver2<ContentProviderDatabaseDriver$ContentProviderDatabaseDescriptor> {
    private static final String sDatabaseName = "content-providers";
    private final ContentProviderSchema[] mContentProviderSchemas;
    private List<String> mTableNames;

    public ContentProviderDatabaseDriver(Context context, ContentProviderSchema... contentProviderSchemaArr) {
        super(context);
        this.mContentProviderSchemas = contentProviderSchemaArr;
    }

    public List<ContentProviderDatabaseDriver$ContentProviderDatabaseDescriptor> getDatabaseNames() {
        return Collections.singletonList(new ContentProviderDatabaseDriver$ContentProviderDatabaseDescriptor());
    }

    public List<String> getTableNames(ContentProviderDatabaseDriver$ContentProviderDatabaseDescriptor contentProviderDatabaseDriver$ContentProviderDatabaseDescriptor) {
        if (this.mTableNames == null) {
            this.mTableNames = new ArrayList();
            for (ContentProviderSchema tableName : this.mContentProviderSchemas) {
                this.mTableNames.add(tableName.getTableName());
            }
        }
        return this.mTableNames;
    }

    public ExecuteSQLResponse executeSQL(ContentProviderDatabaseDriver$ContentProviderDatabaseDescriptor contentProviderDatabaseDriver$ContentProviderDatabaseDescriptor, String str, ExecuteResultHandler<ExecuteSQLResponse> executeResultHandler) throws SQLiteException {
        contentProviderDatabaseDriver$ContentProviderDatabaseDescriptor = this.mContentProviderSchemas[this.mTableNames.indexOf(fetchTableName(str))];
        contentProviderDatabaseDriver$ContentProviderDatabaseDescriptor = this.mContext.getContentResolver().query(contentProviderDatabaseDriver$ContentProviderDatabaseDescriptor.getUri(), contentProviderDatabaseDriver$ContentProviderDatabaseDescriptor.getProjection(), null, null, null);
        try {
            ExecuteSQLResponse executeSQLResponse = (ExecuteSQLResponse) executeResultHandler.handleSelect(contentProviderDatabaseDriver$ContentProviderDatabaseDescriptor);
            return executeSQLResponse;
        } finally {
            contentProviderDatabaseDriver$ContentProviderDatabaseDescriptor.close();
        }
    }

    private String fetchTableName(String str) {
        for (String str2 : this.mTableNames) {
            if (str.contains(str2)) {
                return str2;
            }
        }
        return "";
    }
}
