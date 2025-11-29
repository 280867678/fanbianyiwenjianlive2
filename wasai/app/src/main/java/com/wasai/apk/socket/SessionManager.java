package com.wasai.apk.socket;

import org.apache.mina.core.session.IoSession;

/* loaded from: classes2.dex */
public class SessionManager {
    private static SessionManager mInstance;
    private IoSession ioSession;

    static SessionManager getInstance() {
        if (mInstance == null) {
            synchronized (SessionManager.class) {
                if (mInstance == null) {
                    mInstance = new SessionManager();
                }
            }
        }
        return mInstance;
    }

    private SessionManager() {
    }

    public void setIoSession(IoSession ioSession) {
        this.ioSession = ioSession;
    }

    public void writeToServer(Object obj) {
        IoSession ioSession = this.ioSession;
        if (ioSession != null) {
            ioSession.write(obj);
        }
    }

    public void closeSession() {
        IoSession ioSession = this.ioSession;
        if (ioSession != null) {
            ioSession.closeOnFlush();
        }
    }

    public void removeSession() {
        this.ioSession = null;
    }
}
