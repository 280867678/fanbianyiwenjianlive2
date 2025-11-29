package org.eclipse.jetty.server.session;

import com.seven.movie.common.utils.IOUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import org.eclipse.jetty.server.SessionIdManager;
import org.eclipse.jetty.server.handler.ContextHandler.Context;
import org.eclipse.jetty.util.StringUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class JDBCSessionManager extends AbstractSessionManager {
    private static final Logger LOG = Log.getLogger(JDBCSessionManager.class);
    protected JDBCSessionIdManager _jdbcSessionIdMgr = null;
    protected long _saveIntervalSec = 60;
    private ConcurrentHashMap<String, AbstractSession> _sessions;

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
            throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.session.JDBCSessionManager.ClassLoadingObjectInputStream.resolveClass(java.io.ObjectStreamClass):java.lang.Class<?>");
        }
    }

    public class Session extends AbstractSession {
        private static final long serialVersionUID = 5208464051134226143L;
        private String _canonicalContext;
        private long _cookieSet;
        private boolean _dirty = null;
        private long _expiryTime;
        private String _lastNode;
        private long _lastSaved;
        private String _rowId;
        private String _virtualHost;

        protected Session(HttpServletRequest httpServletRequest) {
            long j;
            super(JDBCSessionManager.this, httpServletRequest);
            httpServletRequest = getMaxInactiveInterval();
            if (httpServletRequest <= null) {
                j = 0;
            } else {
                j = System.currentTimeMillis() + (((long) httpServletRequest) * 1000);
            }
            this._expiryTime = j;
            this._virtualHost = JDBCSessionManager.getVirtualHost(JDBCSessionManager.this._context);
            this._canonicalContext = JDBCSessionManager.canonicalize(JDBCSessionManager.this._context.getContextPath());
            this._lastNode = JDBCSessionManager.this.getSessionIdManager().getWorkerName();
        }

        protected Session(String str, String str2, long j, long j2) {
            super(JDBCSessionManager.this, j, j2, str);
            this._rowId = str2;
        }

        protected synchronized String getRowId() {
            return this._rowId;
        }

        protected synchronized void setRowId(String str) {
            this._rowId = str;
        }

        public synchronized void setVirtualHost(String str) {
            this._virtualHost = str;
        }

        public synchronized String getVirtualHost() {
            return this._virtualHost;
        }

        public synchronized long getLastSaved() {
            return this._lastSaved;
        }

        public synchronized void setLastSaved(long j) {
            this._lastSaved = j;
        }

        public synchronized void setExpiryTime(long j) {
            this._expiryTime = j;
        }

        public synchronized long getExpiryTime() {
            return this._expiryTime;
        }

        public synchronized void setCanonicalContext(String str) {
            this._canonicalContext = str;
        }

        public synchronized String getCanonicalContext() {
            return this._canonicalContext;
        }

        public void setCookieSet(long j) {
            this._cookieSet = j;
        }

        public synchronized long getCookieSet() {
            return this._cookieSet;
        }

        public synchronized void setLastNode(String str) {
            this._lastNode = str;
        }

        public synchronized String getLastNode() {
            return this._lastNode;
        }

        public void setAttribute(String str, Object obj) {
            super.setAttribute(str, obj);
            this._dirty = true;
        }

        public void removeAttribute(String str) {
            super.removeAttribute(str);
            this._dirty = true;
        }

        protected void cookieSet() {
            this._cookieSet = getAccessed();
        }

        protected boolean access(long j) {
            synchronized (this) {
                if (super.access(j)) {
                    int maxInactiveInterval = getMaxInactiveInterval();
                    this._expiryTime = maxInactiveInterval <= 0 ? 0 : j + (((long) maxInactiveInterval) * 1000);
                    return 1;
                }
                return 0;
            }
        }

        protected void complete() {
            synchronized (this) {
                super.complete();
                try {
                    if (isValid()) {
                        if (this._dirty) {
                            willPassivate();
                            JDBCSessionManager.this.updateSession(this);
                            didActivate();
                        } else if (getAccessed() - this._lastSaved >= JDBCSessionManager.this.getSaveInterval() * 1000) {
                            JDBCSessionManager.this.updateSessionAccessTime(this);
                        }
                    }
                } catch (Throwable e) {
                    try {
                        Logger logger = AbstractSession.LOG;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Problem persisting changed session data id=");
                        stringBuilder.append(getId());
                        logger.warn(stringBuilder.toString(), e);
                    } catch (Throwable th) {
                        this._dirty = false;
                    }
                }
                this._dirty = false;
            }
        }

        protected void timeout() throws IllegalStateException {
            if (AbstractSession.LOG.isDebugEnabled()) {
                Logger logger = AbstractSession.LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Timing out session id=");
                stringBuilder.append(getClusterId());
                logger.debug(stringBuilder.toString(), new Object[0]);
            }
            super.timeout();
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Session rowId=");
            stringBuilder.append(this._rowId);
            stringBuilder.append(",id=");
            stringBuilder.append(getId());
            stringBuilder.append(",lastNode=");
            stringBuilder.append(this._lastNode);
            stringBuilder.append(",created=");
            stringBuilder.append(getCreationTime());
            stringBuilder.append(",accessed=");
            stringBuilder.append(getAccessed());
            stringBuilder.append(",lastAccessed=");
            stringBuilder.append(getLastAccessedTime());
            stringBuilder.append(",cookieSet=");
            stringBuilder.append(this._cookieSet);
            stringBuilder.append(",lastSaved=");
            stringBuilder.append(this._lastSaved);
            stringBuilder.append(",expiry=");
            stringBuilder.append(this._expiryTime);
            return stringBuilder.toString();
        }
    }

    private void updateSessionAccessTime(org.eclipse.jetty.server.session.JDBCSessionManager.Session r8) throws java.lang.Exception {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Can't find block by offset: 0x0076 in list [B:6:0x0073]
	at jadx.core.utils.BlockUtils.getBlockByOffset(BlockUtils.java:43)
	at jadx.core.dex.instructions.IfNode.initBlocks(IfNode.java:60)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.initBlocksInIfNodes(BlockFinish.java:48)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.visit(BlockFinish.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r7 = this;
        r0 = r7.getConnection();
        r1 = java.lang.System.currentTimeMillis();	 Catch:{ all -> 0x0077 }
        r3 = 1;	 Catch:{ all -> 0x0077 }
        r0.setAutoCommit(r3);	 Catch:{ all -> 0x0077 }
        r4 = r7._jdbcSessionIdMgr;	 Catch:{ all -> 0x0077 }
        r4 = r4._updateSessionAccessTime;	 Catch:{ all -> 0x0077 }
        r4 = r0.prepareStatement(r4);	 Catch:{ all -> 0x0077 }
        r5 = r7.getSessionIdManager();	 Catch:{ all -> 0x0077 }
        r5 = r5.getWorkerName();	 Catch:{ all -> 0x0077 }
        r4.setString(r3, r5);	 Catch:{ all -> 0x0077 }
        r3 = 2;	 Catch:{ all -> 0x0077 }
        r5 = r8.getAccessed();	 Catch:{ all -> 0x0077 }
        r4.setLong(r3, r5);	 Catch:{ all -> 0x0077 }
        r3 = 3;	 Catch:{ all -> 0x0077 }
        r5 = r8.getLastAccessedTime();	 Catch:{ all -> 0x0077 }
        r4.setLong(r3, r5);	 Catch:{ all -> 0x0077 }
        r3 = 4;	 Catch:{ all -> 0x0077 }
        r4.setLong(r3, r1);	 Catch:{ all -> 0x0077 }
        r3 = 5;	 Catch:{ all -> 0x0077 }
        r5 = r8.getExpiryTime();	 Catch:{ all -> 0x0077 }
        r4.setLong(r3, r5);	 Catch:{ all -> 0x0077 }
        r3 = 6;	 Catch:{ all -> 0x0077 }
        r5 = r8.getRowId();	 Catch:{ all -> 0x0077 }
        r4.setString(r3, r5);	 Catch:{ all -> 0x0077 }
        r4.executeUpdate();	 Catch:{ all -> 0x0077 }
        r8.setLastSaved(r1);	 Catch:{ all -> 0x0077 }
        r4.close();	 Catch:{ all -> 0x0077 }
        r1 = LOG;	 Catch:{ all -> 0x0077 }
        r1 = r1.isDebugEnabled();	 Catch:{ all -> 0x0077 }
        if (r1 == 0) goto L_0x0071;	 Catch:{ all -> 0x0077 }
    L_0x0054:
        r1 = LOG;	 Catch:{ all -> 0x0077 }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0077 }
        r2.<init>();	 Catch:{ all -> 0x0077 }
        r3 = "Updated access time session id=";	 Catch:{ all -> 0x0077 }
        r2.append(r3);	 Catch:{ all -> 0x0077 }
        r8 = r8.getId();	 Catch:{ all -> 0x0077 }
        r2.append(r8);	 Catch:{ all -> 0x0077 }
        r8 = r2.toString();	 Catch:{ all -> 0x0077 }
        r2 = 0;	 Catch:{ all -> 0x0077 }
        r2 = new java.lang.Object[r2];	 Catch:{ all -> 0x0077 }
        r1.debug(r8, r2);	 Catch:{ all -> 0x0077 }
    L_0x0071:
        if (r0 == 0) goto L_0x0076;
    L_0x0073:
        r0.close();
    L_0x0076:
        return;
    L_0x0077:
        r8 = move-exception;
        if (r0 == 0) goto L_0x007d;
    L_0x007a:
        r0.close();
    L_0x007d:
        throw r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.session.JDBCSessionManager.updateSessionAccessTime(org.eclipse.jetty.server.session.JDBCSessionManager$Session):void");
    }

    public void cacheInvalidate(Session session) {
    }

    protected void deleteSession(org.eclipse.jetty.server.session.JDBCSessionManager.Session r5) throws java.lang.Exception {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Can't find block by offset: 0x0040 in list [B:6:0x003d]
	at jadx.core.utils.BlockUtils.getBlockByOffset(BlockUtils.java:43)
	at jadx.core.dex.instructions.IfNode.initBlocks(IfNode.java:60)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.initBlocksInIfNodes(BlockFinish.java:48)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.visit(BlockFinish.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r4 = this;
        r0 = r4.getConnection();
        r1 = 1;
        r0.setAutoCommit(r1);	 Catch:{ all -> 0x0041 }
        r2 = r4._jdbcSessionIdMgr;	 Catch:{ all -> 0x0041 }
        r2 = r2._deleteSession;	 Catch:{ all -> 0x0041 }
        r2 = r0.prepareStatement(r2);	 Catch:{ all -> 0x0041 }
        r3 = r5.getRowId();	 Catch:{ all -> 0x0041 }
        r2.setString(r1, r3);	 Catch:{ all -> 0x0041 }
        r2.executeUpdate();	 Catch:{ all -> 0x0041 }
        r1 = LOG;	 Catch:{ all -> 0x0041 }
        r1 = r1.isDebugEnabled();	 Catch:{ all -> 0x0041 }
        if (r1 == 0) goto L_0x003b;	 Catch:{ all -> 0x0041 }
    L_0x0022:
        r1 = LOG;	 Catch:{ all -> 0x0041 }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0041 }
        r2.<init>();	 Catch:{ all -> 0x0041 }
        r3 = "Deleted Session ";	 Catch:{ all -> 0x0041 }
        r2.append(r3);	 Catch:{ all -> 0x0041 }
        r2.append(r5);	 Catch:{ all -> 0x0041 }
        r5 = r2.toString();	 Catch:{ all -> 0x0041 }
        r2 = 0;	 Catch:{ all -> 0x0041 }
        r2 = new java.lang.Object[r2];	 Catch:{ all -> 0x0041 }
        r1.debug(r5, r2);	 Catch:{ all -> 0x0041 }
    L_0x003b:
        if (r0 == 0) goto L_0x0040;
    L_0x003d:
        r0.close();
    L_0x0040:
        return;
    L_0x0041:
        r5 = move-exception;
        if (r0 == 0) goto L_0x0047;
    L_0x0044:
        r0.close();
    L_0x0047:
        throw r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.session.JDBCSessionManager.deleteSession(org.eclipse.jetty.server.session.JDBCSessionManager$Session):void");
    }

    protected void invalidateSessions() {
    }

    protected void updateSessionNode(org.eclipse.jetty.server.session.JDBCSessionManager.Session r6) throws java.lang.Exception {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Can't find block by offset: 0x005b in list [B:6:0x0058]
	at jadx.core.utils.BlockUtils.getBlockByOffset(BlockUtils.java:43)
	at jadx.core.dex.instructions.IfNode.initBlocks(IfNode.java:60)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.initBlocksInIfNodes(BlockFinish.java:48)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.visit(BlockFinish.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r5 = this;
        r0 = r5.getSessionIdManager();
        r0 = r0.getWorkerName();
        r1 = r5.getConnection();
        r2 = 1;
        r1.setAutoCommit(r2);	 Catch:{ all -> 0x005c }
        r3 = r5._jdbcSessionIdMgr;	 Catch:{ all -> 0x005c }
        r3 = r3._updateSessionNode;	 Catch:{ all -> 0x005c }
        r3 = r1.prepareStatement(r3);	 Catch:{ all -> 0x005c }
        r3.setString(r2, r0);	 Catch:{ all -> 0x005c }
        r2 = 2;	 Catch:{ all -> 0x005c }
        r4 = r6.getRowId();	 Catch:{ all -> 0x005c }
        r3.setString(r2, r4);	 Catch:{ all -> 0x005c }
        r3.executeUpdate();	 Catch:{ all -> 0x005c }
        r3.close();	 Catch:{ all -> 0x005c }
        r2 = LOG;	 Catch:{ all -> 0x005c }
        r2 = r2.isDebugEnabled();	 Catch:{ all -> 0x005c }
        if (r2 == 0) goto L_0x0056;	 Catch:{ all -> 0x005c }
    L_0x0031:
        r2 = LOG;	 Catch:{ all -> 0x005c }
        r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x005c }
        r3.<init>();	 Catch:{ all -> 0x005c }
        r4 = "Updated last node for session id=";	 Catch:{ all -> 0x005c }
        r3.append(r4);	 Catch:{ all -> 0x005c }
        r6 = r6.getId();	 Catch:{ all -> 0x005c }
        r3.append(r6);	 Catch:{ all -> 0x005c }
        r6 = ", lastNode = ";	 Catch:{ all -> 0x005c }
        r3.append(r6);	 Catch:{ all -> 0x005c }
        r3.append(r0);	 Catch:{ all -> 0x005c }
        r6 = r3.toString();	 Catch:{ all -> 0x005c }
        r0 = 0;	 Catch:{ all -> 0x005c }
        r0 = new java.lang.Object[r0];	 Catch:{ all -> 0x005c }
        r2.debug(r6, r0);	 Catch:{ all -> 0x005c }
    L_0x0056:
        if (r1 == 0) goto L_0x005b;
    L_0x0058:
        r1.close();
    L_0x005b:
        return;
    L_0x005c:
        r6 = move-exception;
        if (r1 == 0) goto L_0x0062;
    L_0x005f:
        r1.close();
    L_0x0062:
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.session.JDBCSessionManager.updateSessionNode(org.eclipse.jetty.server.session.JDBCSessionManager$Session):void");
    }

    public void setSaveInterval(long j) {
        this._saveIntervalSec = j;
    }

    public long getSaveInterval() {
        return this._saveIntervalSec;
    }

    public Session getSession(String str) {
        Session session;
        AbstractSession abstractSession = (Session) this._sessions.get(str);
        synchronized (this) {
            AbstractSession loadSession;
            long currentTimeMillis = System.currentTimeMillis();
            if (LOG.isDebugEnabled()) {
                Logger logger;
                StringBuilder stringBuilder;
                if (abstractSession == null) {
                    logger = LOG;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("getSession(");
                    stringBuilder.append(str);
                    stringBuilder.append("): not in session map,");
                    stringBuilder.append(" now=");
                    stringBuilder.append(currentTimeMillis);
                    stringBuilder.append(" lastSaved=");
                    stringBuilder.append(abstractSession == null ? 0 : abstractSession._lastSaved);
                    stringBuilder.append(" interval=");
                    stringBuilder.append(this._saveIntervalSec * 1000);
                    logger.debug(stringBuilder.toString(), new Object[0]);
                } else {
                    logger = LOG;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("getSession(");
                    stringBuilder.append(str);
                    stringBuilder.append("): in session map, ");
                    stringBuilder.append(" now=");
                    stringBuilder.append(currentTimeMillis);
                    stringBuilder.append(" lastSaved=");
                    stringBuilder.append(abstractSession == null ? 0 : abstractSession._lastSaved);
                    stringBuilder.append(" interval=");
                    stringBuilder.append(this._saveIntervalSec * 1000);
                    stringBuilder.append(" lastNode=");
                    stringBuilder.append(abstractSession._lastNode);
                    stringBuilder.append(" thisNode=");
                    stringBuilder.append(getSessionIdManager().getWorkerName());
                    stringBuilder.append(" difference=");
                    stringBuilder.append(currentTimeMillis - abstractSession._lastSaved);
                    logger.debug(stringBuilder.toString(), new Object[0]);
                }
            }
            session = null;
            Logger logger2;
            StringBuilder stringBuilder2;
            if (abstractSession == null) {
                try {
                    logger2 = LOG;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("getSession(");
                    stringBuilder2.append(str);
                    stringBuilder2.append("): no session in session map. Reloading session data from db.");
                    logger2.debug(stringBuilder2.toString(), new Object[0]);
                    loadSession = loadSession(str, canonicalize(this._context.getContextPath()), getVirtualHost(this._context));
                } catch (Throwable e) {
                    Logger logger3 = LOG;
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Unable to load session ");
                    stringBuilder3.append(str);
                    logger3.warn(stringBuilder3.toString(), e);
                    return null;
                }
            } else if (currentTimeMillis - abstractSession._lastSaved >= this._saveIntervalSec * 1000) {
                logger2 = LOG;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("getSession(");
                stringBuilder2.append(str);
                stringBuilder2.append("): stale session. Reloading session data from db.");
                logger2.debug(stringBuilder2.toString(), new Object[0]);
                loadSession = loadSession(str, canonicalize(this._context.getContextPath()), getVirtualHost(this._context));
            } else {
                logger2 = LOG;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("getSession(");
                stringBuilder2.append(str);
                stringBuilder2.append("): session in session map");
                logger2.debug(stringBuilder2.toString(), new Object[0]);
                loadSession = abstractSession;
            }
            if (loadSession != null) {
                if (loadSession.getLastNode().equals(getSessionIdManager().getWorkerName())) {
                    if (abstractSession != null) {
                        LOG.debug("getSession({}): Session not stale {}", new Object[]{str, loadSession});
                    }
                }
                if (loadSession._expiryTime > 0) {
                    if (loadSession._expiryTime <= currentTimeMillis) {
                        LOG.debug("getSession ({}): Session has expired", new Object[]{str});
                    }
                }
                if (LOG.isDebugEnabled()) {
                    Logger logger4 = LOG;
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("getSession(");
                    stringBuilder4.append(str);
                    stringBuilder4.append("): lastNode=");
                    stringBuilder4.append(loadSession.getLastNode());
                    stringBuilder4.append(" thisNode=");
                    stringBuilder4.append(getSessionIdManager().getWorkerName());
                    logger4.debug(stringBuilder4.toString(), new Object[0]);
                }
                loadSession.setLastNode(getSessionIdManager().getWorkerName());
                this._sessions.put(str, loadSession);
                try {
                    updateSessionNode(loadSession);
                    loadSession.didActivate();
                } catch (Throwable e2) {
                    logger3 = LOG;
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Unable to update freshly loaded session ");
                    stringBuilder3.append(str);
                    logger3.warn(stringBuilder3.toString(), e2);
                    return null;
                }
            }
            LOG.debug("getSession({}): No session in database matching id={}", new Object[]{str, str});
            session = loadSession;
        }
        return session;
    }

    public int getSessions() {
        int size;
        synchronized (this) {
            size = this._sessions.size();
        }
        return size;
    }

    public void doStart() throws Exception {
        SessionIdManager sessionIdManager = this._sessionIdManager;
        if (sessionIdManager != null) {
            this._jdbcSessionIdMgr = (JDBCSessionIdManager) sessionIdManager;
            this._sessions = new ConcurrentHashMap();
            super.doStart();
            return;
        }
        throw new IllegalStateException("No session id manager defined");
    }

    public void doStop() throws Exception {
        this._sessions.clear();
        this._sessions = null;
        super.doStop();
    }

    protected void invalidateSession(String str) {
        synchronized (this) {
            Session session = (Session) this._sessions.get(str);
        }
        if (session != null) {
            session.invalidate();
        }
    }

    protected boolean removeSession(String str) {
        synchronized (this) {
            Session session = (Session) this._sessions.remove(str);
            if (session != null) {
                try {
                    deleteSession(session);
                } catch (Throwable e) {
                    Logger logger = LOG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Problem deleting session id=");
                    stringBuilder.append(str);
                    logger.warn(stringBuilder.toString(), e);
                }
            }
            str = session != null ? true : null;
        }
        return str;
    }

    protected void addSession(AbstractSession abstractSession) {
        if (abstractSession != null) {
            synchronized (this) {
                this._sessions.put(abstractSession.getClusterId(), abstractSession);
            }
            try {
                synchronized (abstractSession) {
                    abstractSession.willPassivate();
                    storeSession((Session) abstractSession);
                    abstractSession.didActivate();
                }
            } catch (Throwable e) {
                Logger logger = LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to store new session id=");
                stringBuilder.append(abstractSession.getId());
                logger.warn(stringBuilder.toString(), e);
            }
        }
    }

    protected AbstractSession newSession(HttpServletRequest httpServletRequest) {
        return new Session(httpServletRequest);
    }

    public void removeSession(AbstractSession abstractSession, boolean z) {
        Object obj;
        synchronized (this) {
            if (getSession(abstractSession.getClusterId()) != null) {
                obj = 1;
                removeSession(abstractSession.getClusterId());
            } else {
                obj = null;
            }
        }
        if (obj != null) {
            this._sessionIdManager.removeSession(abstractSession);
            if (z) {
                this._sessionIdManager.invalidateAll(abstractSession.getClusterId());
            }
            if (z && !this._sessionListeners.isEmpty()) {
                HttpSessionEvent httpSessionEvent = new HttpSessionEvent(abstractSession);
                for (HttpSessionListener sessionDestroyed : this._sessionListeners) {
                    sessionDestroyed.sessionDestroyed(httpSessionEvent);
                }
            }
            if (!z) {
                abstractSession.willPassivate();
            }
        }
    }

    protected void expire(List<?> list) {
        if (!isStopping()) {
            if (!isStopped()) {
                Thread currentThread = Thread.currentThread();
                ClassLoader contextClassLoader = currentThread.getContextClassLoader();
                list = list.listIterator();
                while (list.hasNext()) {
                    try {
                        Logger logger;
                        StringBuilder stringBuilder;
                        String str = (String) list.next();
                        if (LOG.isDebugEnabled()) {
                            logger = LOG;
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Expiring session id ");
                            stringBuilder.append(str);
                            logger.debug(stringBuilder.toString(), new Object[0]);
                        }
                        Session session = (Session) this._sessions.get(str);
                        if (session != null) {
                            session.timeout();
                            list.remove();
                        } else if (LOG.isDebugEnabled()) {
                            logger = LOG;
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Unrecognized session id=");
                            stringBuilder.append(str);
                            logger.debug(stringBuilder.toString(), new Object[0]);
                        }
                    } catch (Throwable th) {
                        currentThread.setContextClassLoader(contextClassLoader);
                    }
                }
                currentThread.setContextClassLoader(contextClassLoader);
            }
        }
    }

    protected Session loadSession(String str, String str2, String str3) throws Exception {
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        final String str4 = str;
        final String str5 = str2;
        final String str6 = str3;
        final AtomicReference atomicReference3 = atomicReference;
        final AtomicReference atomicReference4 = atomicReference2;
        Runnable anonymousClass1 = new Runnable() {
            public void run() {
                Throwable e;
                Object obj = null;
                Connection access$600;
                try {
                    access$600 = JDBCSessionManager.this.getConnection();
                    try {
                        ResultSet executeQuery = JDBCSessionManager.this._jdbcSessionIdMgr._dbAdaptor.getLoadStatement(access$600, str4, str5, str6).executeQuery();
                        if (executeQuery.next()) {
                            Session session = new Session(str4, executeQuery.getString(JDBCSessionManager.this._jdbcSessionIdMgr._sessionTableRowId), executeQuery.getLong("createTime"), executeQuery.getLong("accessTime"));
                            session.setCookieSet(executeQuery.getLong("cookieTime"));
                            session.setLastAccessedTime(executeQuery.getLong("lastAccessTime"));
                            session.setLastNode(executeQuery.getString("lastNode"));
                            session.setLastSaved(executeQuery.getLong("lastSavedTime"));
                            session.setExpiryTime(executeQuery.getLong("expiryTime"));
                            session.setCanonicalContext(executeQuery.getString("contextPath"));
                            session.setVirtualHost(executeQuery.getString("virtualHost"));
                            ObjectInputStream classLoadingObjectInputStream = new ClassLoadingObjectInputStream(((JDBCSessionIdManager) JDBCSessionManager.this.getSessionIdManager())._dbAdaptor.getBlobInputStream(executeQuery, "map"));
                            session.addAttributes((Map) classLoadingObjectInputStream.readObject());
                            classLoadingObjectInputStream.close();
                            if (JDBCSessionManager.LOG.isDebugEnabled()) {
                                Logger access$700 = JDBCSessionManager.LOG;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("LOADED session ");
                                stringBuilder.append(session);
                                access$700.debug(stringBuilder.toString(), new Object[0]);
                            }
                        }
                        atomicReference3.set(obj);
                        if (access$600 != null) {
                            try {
                                access$600.close();
                            } catch (Throwable e2) {
                                JDBCSessionManager.LOG.warn(e2);
                            }
                        }
                    } catch (Exception e3) {
                        obj = e3;
                        try {
                            atomicReference4.set(obj);
                            if (access$600 != null) {
                                access$600.close();
                            }
                        } catch (Throwable th) {
                            e2 = th;
                            if (access$600 != null) {
                                try {
                                    access$600.close();
                                } catch (Throwable e4) {
                                    JDBCSessionManager.LOG.warn(e4);
                                }
                            }
                            throw e2;
                        }
                    }
                } catch (Exception e5) {
                    Exception exception = e5;
                    access$600 = null;
                    obj = exception;
                    atomicReference4.set(obj);
                    if (access$600 != null) {
                        access$600.close();
                    }
                } catch (Throwable e42) {
                    Throwable th2 = e42;
                    access$600 = null;
                    e2 = th2;
                    if (access$600 != null) {
                        access$600.close();
                    }
                    throw e2;
                }
            }
        };
        str2 = this._context;
        if (str2 == null) {
            anonymousClass1.run();
        } else {
            str2.getContextHandler().handle(anonymousClass1);
        }
        if (atomicReference2.get() == null) {
            return (Session) atomicReference.get();
        }
        this._jdbcSessionIdMgr.removeSession(str);
        throw ((Exception) atomicReference2.get());
    }

    protected void storeSession(Session session) throws Exception {
        if (session != null) {
            Connection connection = getConnection();
            try {
                String calculateRowId = calculateRowId(session);
                long currentTimeMillis = System.currentTimeMillis();
                connection.setAutoCommit(true);
                PreparedStatement prepareStatement = connection.prepareStatement(this._jdbcSessionIdMgr._insertSession);
                prepareStatement.setString(1, calculateRowId);
                prepareStatement.setString(2, session.getId());
                prepareStatement.setString(3, session.getCanonicalContext());
                prepareStatement.setString(4, session.getVirtualHost());
                prepareStatement.setString(5, getSessionIdManager().getWorkerName());
                prepareStatement.setLong(6, session.getAccessed());
                prepareStatement.setLong(7, session.getLastAccessedTime());
                prepareStatement.setLong(8, session.getCreationTime());
                prepareStatement.setLong(9, session.getCookieSet());
                prepareStatement.setLong(10, currentTimeMillis);
                prepareStatement.setLong(11, session.getExpiryTime());
                OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                new ObjectOutputStream(byteArrayOutputStream).writeObject(session.getAttributeMap());
                byte[] toByteArray = byteArrayOutputStream.toByteArray();
                prepareStatement.setBinaryStream(12, new ByteArrayInputStream(toByteArray), toByteArray.length);
                prepareStatement.executeUpdate();
                session.setRowId(calculateRowId);
                session.setLastSaved(currentTimeMillis);
                if (LOG.isDebugEnabled()) {
                    Logger logger = LOG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Stored session ");
                    stringBuilder.append(session);
                    logger.debug(stringBuilder.toString(), new Object[0]);
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (Throwable th) {
                if (connection != null) {
                    connection.close();
                }
            }
        }
    }

    protected void updateSession(Session session) throws Exception {
        if (session != null) {
            Connection connection = getConnection();
            try {
                long currentTimeMillis = System.currentTimeMillis();
                connection.setAutoCommit(true);
                PreparedStatement prepareStatement = connection.prepareStatement(this._jdbcSessionIdMgr._updateSession);
                prepareStatement.setString(1, getSessionIdManager().getWorkerName());
                prepareStatement.setLong(2, session.getAccessed());
                prepareStatement.setLong(3, session.getLastAccessedTime());
                prepareStatement.setLong(4, currentTimeMillis);
                prepareStatement.setLong(5, session.getExpiryTime());
                OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                new ObjectOutputStream(byteArrayOutputStream).writeObject(session.getAttributeMap());
                byte[] toByteArray = byteArrayOutputStream.toByteArray();
                prepareStatement.setBinaryStream(6, new ByteArrayInputStream(toByteArray), toByteArray.length);
                prepareStatement.setString(7, session.getRowId());
                prepareStatement.executeUpdate();
                session.setLastSaved(currentTimeMillis);
                if (LOG.isDebugEnabled()) {
                    Logger logger = LOG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Updated session ");
                    stringBuilder.append(session);
                    logger.debug(stringBuilder.toString(), new Object[0]);
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (Throwable th) {
                if (connection != null) {
                    connection.close();
                }
            }
        }
    }

    private Connection getConnection() throws SQLException {
        return ((JDBCSessionIdManager) getSessionIdManager()).getConnection();
    }

    private String calculateRowId(Session session) {
        String canonicalize = canonicalize(this._context.getContextPath());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(canonicalize);
        canonicalize = "_";
        stringBuilder.append(canonicalize);
        stringBuilder.append(getVirtualHost(this._context));
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(stringBuilder2);
        stringBuilder3.append(canonicalize);
        stringBuilder3.append(session.getId());
        return stringBuilder3.toString();
    }

    private static String getVirtualHost(Context context) {
        String str = StringUtil.ALL_INTERFACES;
        if (context == null) {
            return str;
        }
        context = context.getContextHandler().getVirtualHosts();
        if (!(context == null || context.length == 0)) {
            if (context[0] != null) {
                return context[0];
            }
        }
        return str;
    }

    private static String canonicalize(String str) {
        return str == null ? "" : str.replace(IOUtils.DIR_SEPARATOR_UNIX, '_').replace('.', '_').replace(IOUtils.DIR_SEPARATOR_WINDOWS, '_');
    }
}
