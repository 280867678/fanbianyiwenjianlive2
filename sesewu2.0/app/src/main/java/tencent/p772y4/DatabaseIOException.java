package tencent.p772y4;

import android.database.SQLException;
import java.io.IOException;

/* renamed from: tencent.y4.a */
/* loaded from: classes.dex */
public final class DatabaseIOException extends IOException {
    public DatabaseIOException(SQLException sQLException) {
        super(sQLException);
    }
}
