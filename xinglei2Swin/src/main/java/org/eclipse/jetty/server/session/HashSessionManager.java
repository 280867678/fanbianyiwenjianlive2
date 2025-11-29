package org.eclipse.jetty.server.session;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import org.eclipse.jetty.server.handler.ContextHandler;
import org.eclipse.jetty.util.IO;
import org.eclipse.jetty.util.log.Logger;

public class HashSessionManager extends AbstractSessionManager {
    private static int __id;
    static final Logger __log = SessionHandler.LOG;
    private boolean _deleteUnrestorableSessions = false;
    long _idleSavePeriodMs = 0;
    private boolean _lazyLoad = false;
    long _savePeriodMs = 0;
    private TimerTask _saveTask;
    long _scavengePeriodMs = 30000;
    protected final ConcurrentMap<String, HashedSession> _sessions = new ConcurrentHashMap();
    private volatile boolean _sessionsLoaded = false;
    File _storeDir;
    private TimerTask _task;
    private Timer _timer;
    private boolean _timerStop = false;

    protected class ClassLoadingObjectInputStream extends ObjectInputStream {
        public ClassLoadingObjectInputStream(InputStream inputStream) throws IOException {
            super(inputStream);
        }

        public java.lang.Class<?> resolveClass(java.io.ObjectStreamClass r4) throws java.io.IOException, java.lang.ClassNotFoundException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r3 = this;
            r0 = r4.getName();	 Catch:{ ClassNotFoundException -> 0x0012 }
            r1 = 0;	 Catch:{ ClassNotFoundException -> 0x0012 }
            r2 = java.lang.Thread.currentThread();	 Catch:{ ClassNotFoundException -> 0x0012 }
            r2 = r2.getContextClassLoader();	 Catch:{ ClassNotFoundException -> 0x0012 }
            r4 = java.lang.Class.forName(r0, r1, r2);	 Catch:{ ClassNotFoundException -> 0x0012 }
            return r4;
        L_0x0012:
            r4 = super.resolveClass(r4);
            return r4;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.session.HashSessionManager.ClassLoadingObjectInputStream.resolveClass(java.io.ObjectStreamClass):java.lang.Class<?>");
        }
    }

    public void doStart() throws Exception {
        super.doStart();
        this._timerStop = false;
        ServletContext currentContext = ContextHandler.getCurrentContext();
        if (currentContext != null) {
            this._timer = (Timer) currentContext.getAttribute("org.eclipse.jetty.server.session.timer");
        }
        if (this._timer == null) {
            this._timerStop = true;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("HashSessionScavenger-");
            int i = __id;
            __id = i + 1;
            stringBuilder.append(i);
            this._timer = new Timer(stringBuilder.toString(), true);
        }
        setScavengePeriod(getScavengePeriod());
        File file = this._storeDir;
        if (file != null) {
            if (!file.exists()) {
                this._storeDir.mkdirs();
            }
            if (!this._lazyLoad) {
                restoreSessions();
            }
        }
        setSavePeriod(getSavePeriod());
    }

    public void doStop() throws Exception {
        synchronized (this) {
            if (this._saveTask != null) {
                this._saveTask.cancel();
            }
            this._saveTask = null;
            if (this._task != null) {
                this._task.cancel();
            }
            this._task = null;
            if (this._timer != null && this._timerStop) {
                this._timer.cancel();
            }
            this._timer = null;
        }
        super.doStop();
        this._sessions.clear();
    }

    public int getScavengePeriod() {
        return (int) (this._scavengePeriodMs / 1000);
    }

    public int getSessions() {
        int sessions = super.getSessions();
        if (__log.isDebugEnabled() && this._sessions.size() != sessions) {
            Logger logger = __log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("sessions: ");
            stringBuilder.append(this._sessions.size());
            stringBuilder.append("!=");
            stringBuilder.append(sessions);
            logger.warn(stringBuilder.toString(), new Object[0]);
        }
        return sessions;
    }

    public int getIdleSavePeriod() {
        long j = this._idleSavePeriodMs;
        if (j <= 0) {
            return 0;
        }
        return (int) (j / 1000);
    }

    public void setIdleSavePeriod(int i) {
        this._idleSavePeriodMs = ((long) i) * 1000;
    }

    public void setMaxInactiveInterval(int i) {
        super.setMaxInactiveInterval(i);
        i = this._dftMaxIdleSecs;
        if (i > 0 && this._scavengePeriodMs > ((long) i) * 1000) {
            setScavengePeriod((i + 9) / 10);
        }
    }

    public void setSavePeriod(int i) {
        long j = ((long) i) * 1000;
        if (j < 0) {
            j = 0;
        }
        this._savePeriodMs = j;
        if (this._timer != 0) {
            synchronized (this) {
                if (this._saveTask != 0) {
                    this._saveTask.cancel();
                }
                if (this._savePeriodMs > 0 && this._storeDir != 0) {
                    this._saveTask = new TimerTask() {
                        public void run() {
                            try {
                                HashSessionManager.this.saveSessions(true);
                            } catch (Throwable e) {
                                HashSessionManager.__log.warn(e);
                            }
                        }
                    };
                    this._timer.schedule(this._saveTask, this._savePeriodMs, this._savePeriodMs);
                }
            }
        }
    }

    public int getSavePeriod() {
        long j = this._savePeriodMs;
        if (j <= 0) {
            return 0;
        }
        return (int) (j / 1000);
    }

    public void setScavengePeriod(int i) {
        if (i == 0) {
            i = 60;
        }
        long j = this._scavengePeriodMs;
        long j2 = ((long) i) * 1000;
        if (j2 > 60000) {
            j2 = 60000;
        }
        if (j2 < 1000) {
            j2 = 1000;
        }
        this._scavengePeriodMs = j2;
        if (this._timer == 0) {
            return;
        }
        if (j2 != j || this._task == 0) {
            synchronized (this) {
                if (this._task != 0) {
                    this._task.cancel();
                }
                this._task = new TimerTask() {
                    public void run() {
                        HashSessionManager.this.scavenge();
                    }
                };
                this._timer.schedule(this._task, this._scavengePeriodMs, this._scavengePeriodMs);
            }
        }
    }

    protected void scavenge() {
        if (!isStopping()) {
            if (!isStopped()) {
                Thread currentThread = Thread.currentThread();
                ClassLoader contextClassLoader = currentThread.getContextClassLoader();
                if (this._loader != null) {
                    currentThread.setContextClassLoader(this._loader);
                }
                long currentTimeMillis = System.currentTimeMillis();
                for (HashedSession hashedSession : this._sessions.values()) {
                    long maxInactiveInterval = ((long) hashedSession.getMaxInactiveInterval()) * 1000;
                    if (maxInactiveInterval > 0 && hashedSession.getAccessed() + maxInactiveInterval < currentTimeMillis) {
                        try {
                            hashedSession.timeout();
                        } catch (Throwable e) {
                            __log.warn("Problem scavenging sessions", e);
                        } catch (Throwable th) {
                            currentThread.setContextClassLoader(contextClassLoader);
                        }
                    } else if (this._idleSavePeriodMs > 0 && hashedSession.getAccessed() + this._idleSavePeriodMs < currentTimeMillis) {
                        try {
                            hashedSession.idle();
                        } catch (Throwable e2) {
                            Logger logger = __log;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Problem idling session ");
                            stringBuilder.append(hashedSession.getId());
                            logger.warn(stringBuilder.toString(), e2);
                        }
                    }
                }
                currentThread.setContextClassLoader(contextClassLoader);
            }
        }
    }

    protected void addSession(AbstractSession abstractSession) {
        if (isRunning()) {
            this._sessions.put(abstractSession.getClusterId(), (HashedSession) abstractSession);
        }
    }

    public AbstractSession getSession(String str) {
        if (this._lazyLoad && !this._sessionsLoaded) {
            try {
                restoreSessions();
            } catch (Throwable e) {
                __log.warn(e);
            }
        }
        Map map = this._sessions;
        if (map == null) {
            return null;
        }
        AbstractSession abstractSession = (HashedSession) map.get(str);
        if (abstractSession == null && this._lazyLoad) {
            abstractSession = restoreSession(str);
        }
        if (abstractSession == null) {
            return null;
        }
        if (this._idleSavePeriodMs != 0) {
            abstractSession.deIdle();
        }
        return abstractSession;
    }

    protected void invalidateSessions() throws Exception {
        ArrayList arrayList = new ArrayList(this._sessions.values());
        int i = 100;
        while (arrayList.size() > 0) {
            int i2 = i - 1;
            if (i > 0) {
                Iterator it;
                if (isStopping()) {
                    File file = this._storeDir;
                    if (file != null && file.exists() && this._storeDir.canWrite()) {
                        it = arrayList.iterator();
                        while (it.hasNext()) {
                            AbstractSession abstractSession = (HashedSession) it.next();
                            abstractSession.save(false);
                            removeSession(abstractSession, false);
                        }
                        arrayList = new ArrayList(this._sessions.values());
                        i = i2;
                    }
                }
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((HashedSession) it.next()).invalidate();
                }
                arrayList = new ArrayList(this._sessions.values());
                i = i2;
            } else {
                return;
            }
        }
    }

    protected AbstractSession newSession(HttpServletRequest httpServletRequest) {
        return new HashedSession(this, httpServletRequest);
    }

    protected AbstractSession newSession(long j, long j2, String str) {
        return new HashedSession(this, j, j2, str);
    }

    protected boolean removeSession(String str) {
        return this._sessions.remove(str) != null ? true : null;
    }

    public void setStoreDirectory(File file) throws IOException {
        this._storeDir = file.getCanonicalFile();
    }

    public File getStoreDirectory() {
        return this._storeDir;
    }

    public void setLazyLoad(boolean z) {
        this._lazyLoad = z;
    }

    public boolean isLazyLoad() {
        return this._lazyLoad;
    }

    public boolean isDeleteUnrestorableSessions() {
        return this._deleteUnrestorableSessions;
    }

    public void setDeleteUnrestorableSessions(boolean z) {
        this._deleteUnrestorableSessions = z;
    }

    public void restoreSessions() throws Exception {
        this._sessionsLoaded = true;
        File file = this._storeDir;
        if (file != null) {
            if (file.exists()) {
                int i = 0;
                if (this._storeDir.canRead()) {
                    String[] list = this._storeDir.list();
                    while (list != null && i < list.length) {
                        restoreSession(list[i]);
                        i++;
                    }
                } else {
                    Logger logger = __log;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to restore Sessions: Cannot read from Session storage directory ");
                    stringBuilder.append(this._storeDir.getAbsolutePath());
                    logger.warn(stringBuilder.toString(), new Object[0]);
                }
            }
        }
    }

    protected synchronized HashedSession restoreSession(String str) {
        InputStream fileInputStream;
        Throwable e;
        Logger logger;
        StringBuilder stringBuilder;
        File file = new File(this._storeDir, str);
        InputStream inputStream = null;
        try {
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    AbstractSession restoreSession = restoreSession(fileInputStream, null);
                    addSession(restoreSession, false);
                    restoreSession.didActivate();
                    IO.close(fileInputStream);
                    file.delete();
                    return restoreSession;
                } catch (Exception e2) {
                    e = e2;
                    if (fileInputStream != null) {
                        IO.close(fileInputStream);
                    }
                    if (!isDeleteUnrestorableSessions()) {
                    }
                    logger = __log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Problem restoring session ");
                    stringBuilder.append(str);
                    logger.warn(stringBuilder.toString(), e);
                    return null;
                } catch (Throwable th) {
                    str = th;
                    inputStream = fileInputStream;
                    if (inputStream != null) {
                        IO.close(inputStream);
                    }
                    file.delete();
                    throw str;
                }
            }
            file.delete();
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
            if (fileInputStream != null) {
                IO.close(fileInputStream);
            }
            if (!isDeleteUnrestorableSessions() && file.exists() && file.getParentFile().equals(this._storeDir)) {
                file.delete();
                logger = __log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Deleting file for unrestorable session ");
                stringBuilder.append(str);
                logger.warn(stringBuilder.toString(), e);
            } else {
                logger = __log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Problem restoring session ");
                stringBuilder.append(str);
                logger.warn(stringBuilder.toString(), e);
            }
            return null;
        } catch (Throwable th2) {
            str = th2;
            if (inputStream != null) {
                IO.close(inputStream);
            }
            file.delete();
            throw str;
        }
    }

    public void saveSessions(boolean z) throws Exception {
        z = this._storeDir;
        if (z) {
            if (z.exists()) {
                if (this._storeDir.canWrite()) {
                    for (HashedSession save : this._sessions.values()) {
                        save.save(true);
                    }
                } else {
                    z = __log;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to save Sessions: Session persistence storage directory ");
                    stringBuilder.append(this._storeDir.getAbsolutePath());
                    stringBuilder.append(" is not writeable");
                    z.warn(stringBuilder.toString(), new Object[0]);
                }
            }
        }
    }

    public org.eclipse.jetty.server.session.HashedSession restoreSession(java.io.InputStream r8, org.eclipse.jetty.server.session.HashedSession r9) throws java.lang.Exception {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Assign predecessor not found for B:7:0x002a from B:28:?
	at jadx.core.dex.visitors.ssa.EliminatePhiNodes.replaceMerge(EliminatePhiNodes.java:102)
	at jadx.core.dex.visitors.ssa.EliminatePhiNodes.replaceMergeInstructions(EliminatePhiNodes.java:68)
	at jadx.core.dex.visitors.ssa.EliminatePhiNodes.visit(EliminatePhiNodes.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r7 = this;
        r0 = new java.io.DataInputStream;
        r0.<init>(r8);
        r6 = r0.readUTF();	 Catch:{ all -> 0x004c }
        r0.readUTF();	 Catch:{ all -> 0x004c }
        r2 = r0.readLong();	 Catch:{ all -> 0x004c }
        r4 = r0.readLong();	 Catch:{ all -> 0x004c }
        r8 = r0.readInt();	 Catch:{ all -> 0x004c }
        if (r9 != 0) goto L_0x0021;	 Catch:{ all -> 0x004c }
    L_0x001a:
        r1 = r7;	 Catch:{ all -> 0x004c }
        r9 = r1.newSession(r2, r4, r6);	 Catch:{ all -> 0x004c }
        r9 = (org.eclipse.jetty.server.session.HashedSession) r9;	 Catch:{ all -> 0x004c }
    L_0x0021:
        r9.setRequests(r8);	 Catch:{ all -> 0x004c }
        r8 = r0.readInt();	 Catch:{ all -> 0x004c }
        if (r8 <= 0) goto L_0x0048;	 Catch:{ all -> 0x004c }
    L_0x002a:
        r1 = new org.eclipse.jetty.server.session.HashSessionManager$ClassLoadingObjectInputStream;	 Catch:{ all -> 0x004c }
        r1.<init>(r0);	 Catch:{ all -> 0x004c }
        r2 = 0;
    L_0x0030:
        if (r2 >= r8) goto L_0x0045;
    L_0x0032:
        r3 = r1.readUTF();	 Catch:{ all -> 0x0040 }
        r4 = r1.readObject();	 Catch:{ all -> 0x0040 }
        r9.setAttribute(r3, r4);	 Catch:{ all -> 0x0040 }
        r2 = r2 + 1;
        goto L_0x0030;
    L_0x0040:
        r8 = move-exception;
        org.eclipse.jetty.util.IO.close(r1);	 Catch:{ all -> 0x004c }
        throw r8;	 Catch:{ all -> 0x004c }
    L_0x0045:
        org.eclipse.jetty.util.IO.close(r1);	 Catch:{ all -> 0x004c }
    L_0x0048:
        org.eclipse.jetty.util.IO.close(r0);
        return r9;
    L_0x004c:
        r8 = move-exception;
        org.eclipse.jetty.util.IO.close(r0);
        goto L_0x0052;
    L_0x0051:
        throw r8;
    L_0x0052:
        goto L_0x0051;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.session.HashSessionManager.restoreSession(java.io.InputStream, org.eclipse.jetty.server.session.HashedSession):org.eclipse.jetty.server.session.HashedSession");
    }
}
