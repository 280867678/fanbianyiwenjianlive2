package androidx.room.c2;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.Build;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.room.RoomDatabase;
import b.k.a.f;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;

/* compiled from: DBUtil.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class c {
    private c() {
    }

    @NonNull
    @Deprecated
    public static Cursor a(RoomDatabase roomDatabase, f fVar, boolean z) {
        return a(roomDatabase, fVar, z, null);
    }

    @NonNull
    public static Cursor a(@NonNull RoomDatabase roomDatabase, @NonNull f fVar, boolean z, @Nullable CancellationSignal cancellationSignal) {
        Cursor query = roomDatabase.query(fVar, cancellationSignal);
        if (!z || !(query instanceof AbstractWindowedCursor)) {
            return query;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) query;
        int count = abstractWindowedCursor.getCount();
        return (Build.VERSION.SDK_INT < 23 || (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count) ? b.a(abstractWindowedCursor) : query;
    }

    /* JADX WARN: Finally extract failed */
    public static void a(b.k.a.c cVar) {
        ArrayList<String> arrayList = new ArrayList();
        Cursor d2 = cVar.d("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (d2.moveToNext()) {
            try {
                arrayList.add(d2.getString(0));
            } catch (Throwable th) {
                d2.close();
                throw th;
            }
        }
        d2.close();
        for (String str : arrayList) {
            if (str.startsWith("room_fts_content_sync_")) {
                cVar.b("DROP TRIGGER IF EXISTS " + str);
            }
        }
    }

    public static int a(@NonNull File file) throws IOException {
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
    public static CancellationSignal a() {
        if (Build.VERSION.SDK_INT >= 16) {
            return new CancellationSignal();
        }
        return null;
    }
}
