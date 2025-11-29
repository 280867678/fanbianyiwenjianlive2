package com.hex.wanshiwu.v2.nidongde.p364sg.p365db;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.dao.SGDao;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SGRoomDatabase.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.db.SGRoomDatabase */
/* loaded from: classes2.dex */
public abstract class SGRoomDatabase extends RoomDatabase {
    @NotNull

    /* renamed from: n */
    public static final Companion f31225n = new Companion(null);
    @Nullable

    /* renamed from: o */
    public static volatile SGRoomDatabase f31226o;

    /* compiled from: SGRoomDatabase.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.sg.db.SGRoomDatabase$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static final InputStream m11340b(Context context) {
            Intrinsics.m3923c(context, "$context");
            ZipInputStream zipInputStream = new ZipInputStream(context.getAssets().open("sg/sg_xrk_830.db.zip"));
            zipInputStream.getNextEntry();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = zipInputStream.read(bArr);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                    byteArrayOutputStream.close();
                    zipInputStream.closeEntry();
                    zipInputStream.close();
                    return byteArrayInputStream;
                }
            }
        }

        @NotNull
        /* renamed from: a */
        public final SGRoomDatabase m11341a(@NotNull final Context context) {
            Intrinsics.m3923c(context, "context");
            SGRoomDatabase sGRoomDatabase = SGRoomDatabase.f31226o;
            if (sGRoomDatabase == null) {
                synchronized (this) {
                    RoomDatabase a = Room.m36883a(context.getApplicationContext(), SGRoomDatabase.class, "sg_database.db").m36865a(new Callable() { // from class: c.c.a.g.c.z.a.a
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return SGRoomDatabase.Companion.m11340b(context);
                        }
                    }).m36864b().m36866a();
                    Intrinsics.m3926b(a, "databaseBuilder(\n                    context.applicationContext,\n                    SGRoomDatabase::class.java,\n                    \"sg_database.db\"\n                ).createFromInputStream {\n                    //从 assert 中加载使用 zip 压缩过的数据库源文件\n                    val zis = ZipInputStream(context.assets.open(\"sg/sg_xrk_830.db.zip\"))\n                    //解压 zip 创建 InputStream 给预填充数据时使用.\n                    zis.nextEntry\n                    val unZipData = ByteArrayOutputStream()\n                    val buffer = ByteArray(1024)\n                    var len: Int\n                    while (zis.read(buffer).also { len = it } > 0) {\n                        unZipData.write(buffer, 0, len)\n                    }\n                    val unZipStream = ByteArrayInputStream(unZipData.toByteArray())\n                    unZipData.close()\n                    zis.closeEntry()\n                    zis.close()\n                    // 返回预填充数据\n                    unZipStream\n                }\n                    // 数据库进行更新时,无更新方案时,\n                    // 执行破坏性迁移方案,将原数据库删除,使用新的预填充数据\n                    // 重新构造数据库\n                    .fallbackToDestructiveMigration()\n                    .build()");
                    sGRoomDatabase = (SGRoomDatabase) a;
                    Companion companion = SGRoomDatabase.f31225n;
                    SGRoomDatabase.f31226o = sGRoomDatabase;
                }
            }
            return sGRoomDatabase;
        }
    }

    @NotNull
    /* renamed from: n */
    public abstract SGDao mo11325n();
}
