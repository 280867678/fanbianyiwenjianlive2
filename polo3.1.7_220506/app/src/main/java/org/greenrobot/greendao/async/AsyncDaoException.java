package org.greenrobot.greendao.async;

import org.greenrobot.greendao.DaoException;
import org1.greenrobot.greendao.p529g.AsyncOperation;

/* loaded from: classes2.dex */
public class AsyncDaoException extends DaoException {
    public static final long serialVersionUID = 5872157552005102382L;
    public final AsyncOperation failedOperation;

    public AsyncDaoException(AsyncOperation aVar, Throwable th) {
        super(th);
        this.failedOperation = aVar;
    }

    public AsyncOperation getFailedOperation() {
        return this.failedOperation;
    }
}
