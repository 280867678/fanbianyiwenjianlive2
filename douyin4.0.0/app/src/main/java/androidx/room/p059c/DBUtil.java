package androidx.room.p059c;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.Build;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.p046h.p047a.SupportSQLiteDatabase;
import androidx.p046h.p047a.SupportSQLiteQuery;
import androidx.room.RoomDatabase;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.room.c.c */
/* loaded from: classes.dex */
public class DBUtil {
    @NonNull
    @Deprecated
    /* renamed from: a */
    public static Cursor m35959a(RoomDatabase roomDatabase, SupportSQLiteQuery fVar, boolean z) {
        return m35958a(roomDatabase, fVar, z, null);
    }

    @NonNull
    /* renamed from: a */
    public static Cursor m35958a(@NonNull RoomDatabase roomDatabase, @NonNull SupportSQLiteQuery fVar, boolean z, @Nullable CancellationSignal cancellationSignal) {
        Cursor query = roomDatabase.query(fVar, cancellationSignal);
        if (z && (query instanceof AbstractWindowedCursor)) {
            AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) query;
            int count = abstractWindowedCursor.getCount();
            int numRows = abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count;
            if (Build.VERSION.SDK_INT < 23 || numRows < count) {
                return CursorUtil.m35964a(abstractWindowedCursor);
            }
        }
        return query;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public static void m35960a(SupportSQLiteDatabase cVar) {
        ArrayList<String> arrayList = new ArrayList();
        Cursor b = cVar.mo37269b("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (b.moveToNext()) {
            try {
                arrayList.add(b.getString(0));
            } catch (Throwable th) {
                b.close();
                throw th;
            }
        }
        b.close();
        for (String str : arrayList) {
            if (str.startsWith("room_fts_content_sync_")) {
                cVar.mo37264c("DROP TRIGGER IF EXISTS " + str);
            }
        }
    }

    /* renamed from: a */
    public static int m35957a(@NonNull File file) throws IOException {
        Throwable th;
        FileChannel fileChannel = null;
        try {
            ByteBuffer allocate = ByteBuffer.allocate(4);
            fileChannel = new FileInputStream(file).getChannel();
            try {
                fileChannel.tryLock(60L, 4L, true);
                fileChannel.position(60L);
                if (fileChannel.read(allocate) == 4) {
                    allocate.rewind();
                    int i = allocate.getInt();
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                    return i;
                }
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            } catch (Throwable th2) {
                th = th2;
                if (fileChannel != null) {
                    fileChannel.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Nullable
    /* renamed from: a */
    public static CancellationSignal m35961a() {
        if (Build.VERSION.SDK_INT >= 16) {
            return new CancellationSignal();
        }
        return null;
    }

    private DBUtil() {
    }
}
