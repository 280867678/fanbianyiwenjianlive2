package com.slzhibo.library.utils.litepal.tablemanager;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Environment;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.utils.litepal.LitePalApplication;
import com.slzhibo.library.utils.litepal.exceptions.DatabaseGenerateException;
import com.slzhibo.library.utils.litepal.parser.LitePalAttr;
import com.slzhibo.library.utils.litepal.util.BaseUtility;
import com.yanzhenjie.permission.Permission;
import java.io.File;

public class Connector {
    private static LitePalOpenHelper mLitePalHelper;

    public static synchronized SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase writableDatabase;
        synchronized (Connector.class) {
            writableDatabase = buildConnection().getWritableDatabase();
        }
        return writableDatabase;
    }

    public static SQLiteDatabase getDatabase() {
        return getWritableDatabase();
    }

    private static LitePalOpenHelper buildConnection() {
        LitePalAttr instance = LitePalAttr.getInstance();
        instance.checkSelfValid();
        if (mLitePalHelper == null) {
            String dbName = instance.getDbName();
            StringBuilder stringBuilder;
            if ("external".equalsIgnoreCase(instance.getStorage())) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(LitePalApplication.getContext().getExternalFilesDir(""));
                stringBuilder.append("/databases/");
                stringBuilder.append(dbName);
                dbName = stringBuilder.toString();
            } else {
                if (!("internal".equalsIgnoreCase(instance.getStorage()) || TextUtils.isEmpty(instance.getStorage()))) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(Environment.getExternalStorageDirectory().getPath());
                    Object obj = "/";
                    stringBuilder.append(obj);
                    stringBuilder.append(instance.getStorage());
                    String replace = stringBuilder.toString().replace("//", obj);
                    if (BaseUtility.isClassAndMethodExist("androidx.core.content.ContextCompat", "checkSelfPermission")) {
                        if (ContextCompat.checkSelfPermission(LitePalApplication.getContext(), Permission.WRITE_EXTERNAL_STORAGE) != 0) {
                            throw new DatabaseGenerateException(String.format(DatabaseGenerateException.EXTERNAL_STORAGE_PERMISSION_DENIED, new Object[]{replace}));
                        }
                    }
                    File file = new File(replace);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(replace);
                    stringBuilder2.append(obj);
                    stringBuilder2.append(dbName);
                    dbName = stringBuilder2.toString();
                }
            }
            mLitePalHelper = new LitePalOpenHelper(dbName, instance.getVersion());
        }
        return mLitePalHelper;
    }

    public static void clearLitePalOpenHelperInstance() {
        SQLiteOpenHelper sQLiteOpenHelper = mLitePalHelper;
        if (sQLiteOpenHelper != null) {
            sQLiteOpenHelper.getWritableDatabase().close();
            mLitePalHelper = null;
        }
    }
}
