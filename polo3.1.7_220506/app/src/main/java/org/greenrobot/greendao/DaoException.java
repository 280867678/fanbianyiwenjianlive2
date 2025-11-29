package org.greenrobot.greendao;

import android.database.SQLException;
import org1.greenrobot.greendao.DaoLog;

/* loaded from: classes2.dex */
public class DaoException extends SQLException {
    public static final long serialVersionUID = -5877937327907457779L;

    public DaoException() {
    }

    public void safeInitCause(Throwable th) {
        try {
            initCause(th);
        } catch (Throwable th2) {
            DaoLog.m237a("Could not set initial cause", th2);
            DaoLog.m237a("Initial cause is:", th);
        }
    }

    public DaoException(String str) {
        super(str);
    }

    public DaoException(String str, Throwable th) {
        super(str);
        safeInitCause(th);
    }

    public DaoException(Throwable th) {
        safeInitCause(th);
    }
}
