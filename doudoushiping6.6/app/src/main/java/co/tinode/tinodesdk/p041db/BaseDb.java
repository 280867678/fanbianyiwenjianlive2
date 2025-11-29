package co.tinode.tinodesdk.p041db;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import android.util.Log;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.model.Acs;
import co.tinode.tinodesdk.model.Defacs;
import com.alipay.sdk.util.C2794j;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.xiaomi.mipush.sdk.C16737c;

/* renamed from: co.tinode.tinodesdk.db.BaseDb */
/* loaded from: classes3.dex */
public class BaseDb extends SQLiteOpenHelper {
    public static final String CONTENT_AUTHORITY = "co.tinode.tindroid.provider";
    private static final String DATABASE_NAME = "base.db";
    private static final int DATABASE_VERSION = 7;
    public static final int STATUS_DELETED_HARD = 5;
    public static final int STATUS_DELETED_SOFT = 6;
    public static final int STATUS_DRAFT = 1;
    public static final int STATUS_FAILD = 8;
    public static final int STATUS_QUEUED = 2;
    public static final int STATUS_REJECTED = 7;
    public static final int STATUS_SENDING = 3;
    public static final int STATUS_SYNCED = 4;
    public static final int STATUS_UNDEFINED = 0;
    public static final int STATUS_VISIBLE = 4;
    private static final String TAG = "BaseDb";
    private StoredAccount mAcc = null;
    private SqlStore mStore = null;
    public static final Uri BASE_CONTENT_URI = Uri.parse("content://co.tinode.tindroid.provider");
    private static BaseDb sInstance = null;

    private BaseDb(Context context) {
        super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 7);
    }

    public static BaseDb getInstance() {
        if (sInstance == null) {
            sInstance = new BaseDb(JCCoreApplication.getAppContext());
            BaseDb baseDb = sInstance;
            baseDb.mAcc = AccountDb.getActiveAccount(baseDb.getReadableDatabase());
            BaseDb baseDb2 = sInstance;
            baseDb2.mStore = new SqlStore(baseDb2);
        }
        return sInstance;
    }

    public StoredAccount getmAcc() {
        return this.mAcc;
    }

    public static String serialize(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return obj.getClass().getCanonicalName() + C2794j.f5764b + Tinode.jsonSerialize(obj);
        } catch (JsonProcessingException e) {
            Log.e(TAG, "Failed to serialize", e);
            return null;
        }
    }

    public static <T> T deserialize(String str) {
        if (str == null) {
            return null;
        }
        try {
            String[] split = str.split(C2794j.f5764b, 2);
            return (T) Tinode.jsonDeserialize(split[1], split[0]);
        } catch (ClassCastException e) {
            Log.e(TAG, "Failed to de-serialize", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String serializeMode(Acs acs) {
        String str;
        if (acs == null) {
            return "";
        }
        String mode = acs.getMode();
        String str2 = C16737c.f52602r;
        if (mode != null) {
            str = mode + str2;
        } else {
            str = str2;
        }
        String want = acs.getWant();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (want != null) {
            str2 = want + str2;
        }
        sb.append(str2);
        String sb2 = sb.toString();
        String given = acs.getGiven();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(sb2);
        if (given == null) {
            given = "";
        }
        sb3.append(given);
        return sb3.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Acs deserializeMode(String str) {
        Acs acs = new Acs();
        if (str != null) {
            String[] split = str.split(C16737c.f52602r);
            if (split.length == 3) {
                acs.setMode(split[0]);
                acs.setWant(split[1]);
                acs.setGiven(split[2]);
            }
        }
        return acs;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String serializeDefacs(Defacs defacs) {
        if (defacs == null) {
            return "";
        }
        String auth = defacs.getAuth();
        String str = C16737c.f52602r;
        if (auth != null) {
            str = auth + str;
        }
        String anon = defacs.getAnon();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (anon == null) {
            anon = "";
        }
        sb.append(anon);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Defacs deserializeDefacs(String str) {
        if (str != null) {
            String[] split = str.split(C16737c.f52602r);
            if (split.length == 2) {
                return new Defacs(split[0], split[1]);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String serializeTags(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(str);
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String[] deserializeTags(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str.split(C16737c.f52602r);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean updateCounter(SQLiteDatabase sQLiteDatabase, String str, String str2, long j, int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(str2, Integer.valueOf(i));
        StringBuilder sb = new StringBuilder();
        sb.append("_id=");
        sb.append(j);
        sb.append(" AND ");
        sb.append(str2);
        sb.append("<");
        sb.append(i);
        return sQLiteDatabase.update(str, contentValues, sb.toString(), null) > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isMe(String str) {
        BaseDb baseDb;
        return (str == null || (baseDb = sInstance) == null || !str.equals(baseDb.getUid())) ? false : true;
    }

    public String getUid() {
        StoredAccount storedAccount = this.mAcc;
        if (storedAccount != null) {
            return storedAccount.uid;
        }
        return null;
    }

    public void setUid(String str) {
        if (str == null) {
            this.mAcc = null;
            return;
        }
        StoredAccount storedAccount = this.mAcc;
        if (storedAccount == null) {
            this.mAcc = AccountDb.addOrActivateAccount(sInstance.getReadableDatabase(), str);
        } else if (!storedAccount.uid.equals(str)) {
            AccountDb.deactivateAll(sInstance.getWritableDatabase());
            this.mAcc = AccountDb.addOrActivateAccount(sInstance.getReadableDatabase(), str);
        }
    }

    public void logout() {
        AccountDb.deactivateAll(sInstance.getWritableDatabase());
        setUid(null);
    }

    public void reload() {
        AccountDb.deactivateAll(sInstance.getWritableDatabase());
        setUid(null);
        sInstance = null;
    }

    public boolean isReady() {
        return this.mAcc != null;
    }

    public SqlStore getStore() {
        return this.mStore;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getAccountId() {
        if (this.mAcc == null) {
            this.mAcc = AccountDb.getActiveAccount(sInstance.getReadableDatabase());
        }
        return this.mAcc.f3950id.longValue();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE accounts (_id INTEGER PRIMARY KEY,uid TEXT,last_active INTEGER,device_id TEXT)");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX accounts_uid ON accounts (uid)");
        sQLiteDatabase.execSQL("CREATE INDEX accounts_active ON accounts (last_active)");
        sQLiteDatabase.execSQL("CREATE TABLE topics (_id INTEGER PRIMARY KEY,account_id REFERENCES accounts(_id),status INT,name TEXT,type INT,visible INT,created INT,updated INT,read INT,recv INT,seq INT,clear INT,max_del INT,mode TEXT,defacs TEXT,last_used INT,min_local_seq INT,max_local_seq INT,next_unsent_seq INT,tags TEXT,pub TEXT,priv TEXT,order_id TEXT,user_type INT,userId TEXT,work_order_id TEXT,read_local INT)");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX topic_account_name_orderId ON topics (account_id,name,order_id)");
        sQLiteDatabase.execSQL("CREATE TABLE users (_id INTEGER PRIMARY KEY,account_id REFERENCES accounts(_id),uid TEXT,updated INT,deleted INT,pub TEXT)");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX user_account_name ON users (account_id,uid)");
        sQLiteDatabase.execSQL("CREATE TABLE subscriptions (_id INTEGER PRIMARY KEY,topic_id REFERENCES topics(_id),user_id REFERENCES users(_id),status INT,mode TEXT,updated INT,deleted INT,read INT,recv INT,clear INT,last_seen INT,user_agent TEXT)");
        sQLiteDatabase.execSQL("CREATE INDEX subscription_topic_id ON subscriptions (topic_id)");
        sQLiteDatabase.execSQL("CREATE TABLE messages (_id INTEGER PRIMARY KEY,topic_id REFERENCES topics(_id),user_id REFERENCES users(_id),status INT,sender TEXT,ts INT,seq INT,content TEXT,order_id TEXT,type INT,work_order_id TEXT)");
        sQLiteDatabase.execSQL("CREATE INDEX message_topic_id_seq ON messages (topic_id,ts DESC)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("DROP INDEX IF EXISTS message_topic_id_seq");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS messages");
        sQLiteDatabase.execSQL("DROP INDEX IF EXISTS subscription_topic_id");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS subscriptions");
        sQLiteDatabase.execSQL("DROP INDEX IF EXISTS user_account_name");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS users");
        sQLiteDatabase.execSQL("DROP INDEX IF EXISTS topic_account_name_orderId");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS topics");
        sQLiteDatabase.execSQL("DROP INDEX IF EXISTS accounts_active");
        sQLiteDatabase.execSQL("DROP INDEX IF EXISTS accounts_uid");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS accounts");
        onCreate(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }
}
