package org.eclipse.jetty.server.session;

import com.seven.movie.common.utils.IOUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import org.eclipse.jetty.server.SessionIdManager;
import org.eclipse.jetty.server.handler.ContextHandler;
import org.eclipse.jetty.util.StringUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

/* loaded from: classes10.dex */
public class JDBCSessionManager extends AbstractSessionManager {
    private static final Logger LOG = Log.getLogger(JDBCSessionManager.class);
    protected JDBCSessionIdManager _jdbcSessionIdMgr = null;
    protected long _saveIntervalSec = 60;
    private ConcurrentHashMap<String, AbstractSession> _sessions;

    public void cacheInvalidate(Session session) {
    }

    @Override // org.eclipse.jetty.server.session.AbstractSessionManager
    protected void invalidateSessions() {
    }

    /* loaded from: classes10.dex */
    public class Session extends AbstractSession {
        private static final long serialVersionUID = 5208464051134226143L;
        private String _canonicalContext;
        private long _cookieSet;
        private boolean _dirty = false;
        private long _expiryTime;
        private String _lastNode;
        private long _lastSaved;
        private String _rowId;
        private String _virtualHost;

        protected Session(HttpServletRequest httpServletRequest) {
            super(JDBCSessionManager.this, httpServletRequest);
            int maxInactiveInterval = getMaxInactiveInterval();
            this._expiryTime = maxInactiveInterval <= 0 ? 0L : System.currentTimeMillis() + (maxInactiveInterval * 1000);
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

        @Override // org.eclipse.jetty.server.session.AbstractSession, javax.servlet.http.HttpSession
        public void setAttribute(String str, Object obj) {
            super.setAttribute(str, obj);
            this._dirty = true;
        }

        @Override // org.eclipse.jetty.server.session.AbstractSession, javax.servlet.http.HttpSession
        public void removeAttribute(String str) {
            super.removeAttribute(str);
            this._dirty = true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.eclipse.jetty.server.session.AbstractSession
        public void cookieSet() {
            this._cookieSet = getAccessed();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.eclipse.jetty.server.session.AbstractSession
        public boolean access(long j) {
            synchronized (this) {
                if (!super.access(j)) {
                    return false;
                }
                int maxInactiveInterval = getMaxInactiveInterval();
                this._expiryTime = maxInactiveInterval <= 0 ? 0L : j + (maxInactiveInterval * 1000);
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.eclipse.jetty.server.session.AbstractSession
        public void complete() {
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
                } catch (Exception e) {
                    Logger logger = AbstractSession.LOG;
                    logger.warn("Problem persisting changed session data id=" + getId(), e);
                }
                this._dirty = false;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.eclipse.jetty.server.session.AbstractSession
        public void timeout() throws IllegalStateException {
            if (AbstractSession.LOG.isDebugEnabled()) {
                Logger logger = AbstractSession.LOG;
                logger.debug("Timing out session id=" + getClusterId(), new Object[0]);
            }
            super.timeout();
        }

        @Override // org.eclipse.jetty.server.session.AbstractSession
        public String toString() {
            return "Session rowId=" + this._rowId + ",id=" + getId() + ",lastNode=" + this._lastNode + ",created=" + getCreationTime() + ",accessed=" + getAccessed() + ",lastAccessed=" + getLastAccessedTime() + ",cookieSet=" + this._cookieSet + ",lastSaved=" + this._lastSaved + ",expiry=" + this._expiryTime;
        }
    }

    /* loaded from: classes10.dex */
    protected class ClassLoadingObjectInputStream extends ObjectInputStream {
        public ClassLoadingObjectInputStream(InputStream inputStream) throws IOException {
            super(inputStream);
        }

        public ClassLoadingObjectInputStream() throws IOException {
        }

        @Override // java.io.ObjectInputStream
        public Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws IOException, ClassNotFoundException {
            try {
                return Class.forName(objectStreamClass.getName(), false, Thread.currentThread().getContextClassLoader());
            } catch (ClassNotFoundException unused) {
                return super.resolveClass(objectStreamClass);
            }
        }
    }

    public void setSaveInterval(long j) {
        this._saveIntervalSec = j;
    }

    public long getSaveInterval() {
        return this._saveIntervalSec;
    }

    @Override // org.eclipse.jetty.server.session.AbstractSessionManager
    public Session getSession(String str) {
        Session session;
        Session session2;
        Session session3 = (Session) this._sessions.get(str);
        synchronized (this) {
            long currentTimeMillis = System.currentTimeMillis();
            if (LOG.isDebugEnabled()) {
                if (session3 == null) {
                    Logger logger = LOG;
                    StringBuilder sb = new StringBuilder();
                    sb.append("getSession(");
                    sb.append(str);
                    sb.append("): not in session map,");
                    sb.append(" now=");
                    sb.append(currentTimeMillis);
                    sb.append(" lastSaved=");
                    sb.append(session3 == null ? 0L : session3._lastSaved);
                    sb.append(" interval=");
                    sb.append(this._saveIntervalSec * 1000);
                    logger.debug(sb.toString(), new Object[0]);
                } else {
                    Logger logger2 = LOG;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("getSession(");
                    sb2.append(str);
                    sb2.append("): in session map, ");
                    sb2.append(" now=");
                    sb2.append(currentTimeMillis);
                    sb2.append(" lastSaved=");
                    sb2.append(session3 == null ? 0L : session3._lastSaved);
                    sb2.append(" interval=");
                    sb2.append(this._saveIntervalSec * 1000);
                    sb2.append(" lastNode=");
                    sb2.append(session3._lastNode);
                    sb2.append(" thisNode=");
                    sb2.append(getSessionIdManager().getWorkerName());
                    sb2.append(" difference=");
                    sb2.append(currentTimeMillis - session3._lastSaved);
                    logger2.debug(sb2.toString(), new Object[0]);
                }
            }
            session = null;
            try {
                if (session3 == null) {
                    Logger logger3 = LOG;
                    logger3.debug("getSession(" + str + "): no session in session map. Reloading session data from db.", new Object[0]);
                    session2 = loadSession(str, canonicalize(this._context.getContextPath()), getVirtualHost(this._context));
                } else if (currentTimeMillis - session3._lastSaved >= this._saveIntervalSec * 1000) {
                    Logger logger4 = LOG;
                    logger4.debug("getSession(" + str + "): stale session. Reloading session data from db.", new Object[0]);
                    session2 = loadSession(str, canonicalize(this._context.getContextPath()), getVirtualHost(this._context));
                } else {
                    Logger logger5 = LOG;
                    logger5.debug("getSession(" + str + "): session in session map", new Object[0]);
                    session2 = session3;
                }
                if (session2 != null) {
                    if (session2.getLastNode().equals(getSessionIdManager().getWorkerName()) && session3 != null) {
                        LOG.debug("getSession({}): Session not stale {}", str, session2);
                    }
                    try {
                        if (session2._expiryTime > 0 && session2._expiryTime <= currentTimeMillis) {
                            LOG.debug("getSession ({}): Session has expired", str);
                        }
                        updateSessionNode(session2);
                        session2.didActivate();
                    } catch (Exception e) {
                        Logger logger6 = LOG;
                        logger6.warn("Unable to update freshly loaded session " + str, e);
                        return null;
                    }
                    if (LOG.isDebugEnabled()) {
                        Logger logger7 = LOG;
                        logger7.debug("getSession(" + str + "): lastNode=" + session2.getLastNode() + " thisNode=" + getSessionIdManager().getWorkerName(), new Object[0]);
                    }
                    session2.setLastNode(getSessionIdManager().getWorkerName());
                    this._sessions.put(str, session2);
                } else {
                    LOG.debug("getSession({}): No session in database matching id={}", str, str);
                }
                session = session2;
            } catch (Exception e2) {
                Logger logger8 = LOG;
                logger8.warn("Unable to load session " + str, e2);
                return null;
            }
        }
        return session;
    }

    @Override // org.eclipse.jetty.server.session.AbstractSessionManager
    public int getSessions() {
        int size;
        synchronized (this) {
            size = this._sessions.size();
        }
        return size;
    }

    @Override // org.eclipse.jetty.server.session.AbstractSessionManager, org.eclipse.jetty.util.component.AbstractLifeCycle
    public void doStart() throws Exception {
        SessionIdManager sessionIdManager = this._sessionIdManager;
        if (sessionIdManager != null) {
            this._jdbcSessionIdMgr = (JDBCSessionIdManager) sessionIdManager;
            this._sessions = new ConcurrentHashMap<>();
            super.doStart();
            return;
        }
        throw new IllegalStateException("No session id manager defined");
    }

    @Override // org.eclipse.jetty.server.session.AbstractSessionManager, org.eclipse.jetty.util.component.AbstractLifeCycle
    public void doStop() throws Exception {
        this._sessions.clear();
        this._sessions = null;
        super.doStop();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void invalidateSession(String str) {
        Session session;
        synchronized (this) {
            session = (Session) this._sessions.get(str);
        }
        if (session != null) {
            session.invalidate();
        }
    }

    @Override // org.eclipse.jetty.server.session.AbstractSessionManager
    protected boolean removeSession(String str) {
        boolean z;
        synchronized (this) {
            Session session = (Session) this._sessions.remove(str);
            if (session != null) {
                try {
                    deleteSession(session);
                } catch (Exception e) {
                    Logger logger = LOG;
                    logger.warn("Problem deleting session id=" + str, e);
                }
            }
            z = session != null;
        }
        return z;
    }

    @Override // org.eclipse.jetty.server.session.AbstractSessionManager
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
            } catch (Exception e) {
                Logger logger = LOG;
                logger.warn("Unable to store new session id=" + abstractSession.getId(), e);
            }
        }
    }

    @Override // org.eclipse.jetty.server.session.AbstractSessionManager
    protected AbstractSession newSession(HttpServletRequest httpServletRequest) {
        return new Session(httpServletRequest);
    }

    @Override // org.eclipse.jetty.server.session.AbstractSessionManager
    public void removeSession(AbstractSession abstractSession, boolean z) {
        boolean z2;
        synchronized (this) {
            if (getSession(abstractSession.getClusterId()) != null) {
                z2 = true;
                removeSession(abstractSession.getClusterId());
            } else {
                z2 = false;
            }
        }
        if (z2) {
            this._sessionIdManager.removeSession(abstractSession);
            if (z) {
                this._sessionIdManager.invalidateAll(abstractSession.getClusterId());
            }
            if (z && !this._sessionListeners.isEmpty()) {
                HttpSessionEvent httpSessionEvent = new HttpSessionEvent(abstractSession);
                for (HttpSessionListener httpSessionListener : this._sessionListeners) {
                    httpSessionListener.sessionDestroyed(httpSessionEvent);
                }
            }
            if (!z) {
                abstractSession.willPassivate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void expire(List<?> list) {
        if (!isStopping() && !isStopped()) {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            ListIterator<?> listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                try {
                    String str = (String) listIterator.next();
                    if (LOG.isDebugEnabled()) {
                        Logger logger = LOG;
                        logger.debug("Expiring session id " + str, new Object[0]);
                    }
                    Session session = (Session) this._sessions.get(str);
                    if (session != null) {
                        session.timeout();
                        listIterator.remove();
                    } else if (LOG.isDebugEnabled()) {
                        Logger logger2 = LOG;
                        logger2.debug("Unrecognized session id=" + str, new Object[0]);
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
    }

    protected Session loadSession(final String str, final String str2, final String str3) throws Exception {
        final AtomicReference atomicReference = new AtomicReference();
        final AtomicReference atomicReference2 = new AtomicReference();
        Runnable runnable = new Runnable() { // from class: org.eclipse.jetty.server.session.JDBCSessionManager.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:30:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                Throwable th;
                Connection connection;
                Exception e;
                Connection connection2 = null;
                try {
                    try {
                        try {
                            connection = JDBCSessionManager.this.getConnection();
                            try {
                                ResultSet executeQuery = JDBCSessionManager.this._jdbcSessionIdMgr._dbAdaptor.getLoadStatement(connection, str, str2, str3).executeQuery();
                                if (executeQuery.next()) {
                                    Session session = new Session(str, executeQuery.getString(JDBCSessionManager.this._jdbcSessionIdMgr._sessionTableRowId), executeQuery.getLong("createTime"), executeQuery.getLong("accessTime"));
                                    session.setCookieSet(executeQuery.getLong("cookieTime"));
                                    session.setLastAccessedTime(executeQuery.getLong("lastAccessTime"));
                                    session.setLastNode(executeQuery.getString("lastNode"));
                                    session.setLastSaved(executeQuery.getLong("lastSavedTime"));
                                    session.setExpiryTime(executeQuery.getLong("expiryTime"));
                                    session.setCanonicalContext(executeQuery.getString("contextPath"));
                                    session.setVirtualHost(executeQuery.getString("virtualHost"));
                                    ClassLoadingObjectInputStream classLoadingObjectInputStream = new ClassLoadingObjectInputStream(((JDBCSessionIdManager) JDBCSessionManager.this.getSessionIdManager())._dbAdaptor.getBlobInputStream(executeQuery, "map"));
                                    session.addAttributes((Map) classLoadingObjectInputStream.readObject());
                                    classLoadingObjectInputStream.close();
                                    connection2 = session;
                                    if (JDBCSessionManager.LOG.isDebugEnabled()) {
                                        JDBCSessionManager.LOG.debug("LOADED session " + session, new Object[0]);
                                        connection2 = session;
                                    }
                                }
                                atomicReference.set(connection2);
                            } catch (Exception e2) {
                                e = e2;
                                atomicReference2.set(e);
                                if (connection != null) {
                                    connection.close();
                                }
                                return;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (0 != 0) {
                                try {
                                    connection2.close();
                                } catch (Exception e3) {
                                    JDBCSessionManager.LOG.warn(e3);
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        connection = null;
                    } catch (Throwable th3) {
                        th = th3;
                        if (0 != 0) {
                        }
                        throw th;
                    }
                    if (connection != null) {
                        connection.close();
                    }
                } catch (Exception e5) {
                    JDBCSessionManager.LOG.warn(e5);
                }
            }
        };
        ContextHandler.Context context = this._context;
        if (context == null) {
            runnable.run();
        } else {
            context.getContextHandler().handle(runnable);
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
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                new ObjectOutputStream(byteArrayOutputStream).writeObject(session.getAttributeMap());
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                prepareStatement.setBinaryStream(12, (InputStream) new ByteArrayInputStream(byteArray), byteArray.length);
                prepareStatement.executeUpdate();
                session.setRowId(calculateRowId);
                session.setLastSaved(currentTimeMillis);
                if (LOG.isDebugEnabled()) {
                    Logger logger = LOG;
                    logger.debug("Stored session " + session, new Object[0]);
                }
            } finally {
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
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                new ObjectOutputStream(byteArrayOutputStream).writeObject(session.getAttributeMap());
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                prepareStatement.setBinaryStream(6, (InputStream) new ByteArrayInputStream(byteArray), byteArray.length);
                prepareStatement.setString(7, session.getRowId());
                prepareStatement.executeUpdate();
                session.setLastSaved(currentTimeMillis);
                if (LOG.isDebugEnabled()) {
                    Logger logger = LOG;
                    logger.debug("Updated session " + session, new Object[0]);
                }
            } finally {
                if (connection != null) {
                    connection.close();
                }
            }
        }
    }

    protected void updateSessionNode(Session session) throws Exception {
        String workerName = getSessionIdManager().getWorkerName();
        Connection connection = getConnection();
        try {
            connection.setAutoCommit(true);
            PreparedStatement prepareStatement = connection.prepareStatement(this._jdbcSessionIdMgr._updateSessionNode);
            prepareStatement.setString(1, workerName);
            prepareStatement.setString(2, session.getRowId());
            prepareStatement.executeUpdate();
            prepareStatement.close();
            if (LOG.isDebugEnabled()) {
                Logger logger = LOG;
                logger.debug("Updated last node for session id=" + session.getId() + ", lastNode = " + workerName, new Object[0]);
            }
        } finally {
            if (connection != null) {
                connection.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSessionAccessTime(Session session) throws Exception {
        Connection connection = getConnection();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            connection.setAutoCommit(true);
            PreparedStatement prepareStatement = connection.prepareStatement(this._jdbcSessionIdMgr._updateSessionAccessTime);
            prepareStatement.setString(1, getSessionIdManager().getWorkerName());
            prepareStatement.setLong(2, session.getAccessed());
            prepareStatement.setLong(3, session.getLastAccessedTime());
            prepareStatement.setLong(4, currentTimeMillis);
            prepareStatement.setLong(5, session.getExpiryTime());
            prepareStatement.setString(6, session.getRowId());
            prepareStatement.executeUpdate();
            session.setLastSaved(currentTimeMillis);
            prepareStatement.close();
            if (LOG.isDebugEnabled()) {
                Logger logger = LOG;
                logger.debug("Updated access time session id=" + session.getId(), new Object[0]);
            }
        } finally {
            if (connection != null) {
                connection.close();
            }
        }
    }

    protected void deleteSession(Session session) throws Exception {
        Connection connection = getConnection();
        try {
            connection.setAutoCommit(true);
            PreparedStatement prepareStatement = connection.prepareStatement(this._jdbcSessionIdMgr._deleteSession);
            prepareStatement.setString(1, session.getRowId());
            prepareStatement.executeUpdate();
            if (LOG.isDebugEnabled()) {
                Logger logger = LOG;
                logger.debug("Deleted Session " + session, new Object[0]);
            }
        } finally {
            if (connection != null) {
                connection.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Connection getConnection() throws SQLException {
        return ((JDBCSessionIdManager) getSessionIdManager()).getConnection();
    }

    private String calculateRowId(Session session) {
        return (canonicalize(this._context.getContextPath()) + "_" + getVirtualHost(this._context)) + "_" + session.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getVirtualHost(ContextHandler.Context context) {
        String[] virtualHosts;
        if (context == null || (virtualHosts = context.getContextHandler().getVirtualHosts()) == null || virtualHosts.length == 0 || virtualHosts[0] == null) {
            return StringUtil.ALL_INTERFACES;
        }
        return virtualHosts[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String canonicalize(String str) {
        return str == null ? "" : str.replace(IOUtils.DIR_SEPARATOR_UNIX, '_').replace('.', '_').replace(IOUtils.DIR_SEPARATOR_WINDOWS, '_');
    }
}
