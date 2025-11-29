package org.eclipse.jetty.server.session;

import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSessionActivationListener;
import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionBindingListener;
import javax.servlet.http.HttpSessionContext;
import javax.servlet.http.HttpSessionEvent;
import org.eclipse.jetty.server.session.AbstractSessionManager.SessionIf;
import org.eclipse.jetty.util.log.Logger;

public abstract class AbstractSession implements SessionIf {
    static final Logger LOG = SessionHandler.LOG;
    private long _accessed;
    private final Map<String, Object> _attributes = new HashMap();
    private final String _clusterId;
    private long _cookieSet;
    private final long _created;
    private boolean _doInvalidate;
    private boolean _idChanged;
    private boolean _invalid;
    private long _lastAccessed;
    private final AbstractSessionManager _manager;
    private long _maxIdleMs;
    private boolean _newSession;
    private final String _nodeId;
    private int _requests;

    public AbstractSession getSession() {
        return this;
    }

    protected AbstractSession(AbstractSessionManager abstractSessionManager, HttpServletRequest httpServletRequest) {
        this._manager = abstractSessionManager;
        this._newSession = true;
        this._created = System.currentTimeMillis();
        this._clusterId = this._manager._sessionIdManager.newSessionId(httpServletRequest, this._created);
        this._nodeId = this._manager._sessionIdManager.getNodeId(this._clusterId, httpServletRequest);
        long j = this._created;
        this._accessed = j;
        this._lastAccessed = j;
        this._requests = 1;
        abstractSessionManager = this._manager._dftMaxIdleSecs;
        this._maxIdleMs = abstractSessionManager > null ? ((long) abstractSessionManager) * 1000 : -1;
        if (LOG.isDebugEnabled() != null) {
            abstractSessionManager = LOG;
            httpServletRequest = new StringBuilder();
            httpServletRequest.append("new session & id ");
            httpServletRequest.append(this._nodeId);
            httpServletRequest.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            httpServletRequest.append(this._clusterId);
            abstractSessionManager.debug(httpServletRequest.toString(), new Object[0]);
        }
    }

    protected AbstractSession(AbstractSessionManager abstractSessionManager, long j, long j2, String str) {
        this._manager = abstractSessionManager;
        this._created = j;
        this._clusterId = str;
        this._nodeId = this._manager._sessionIdManager.getNodeId(this._clusterId, null);
        this._accessed = j2;
        this._lastAccessed = j2;
        this._requests = 1;
        abstractSessionManager = this._manager._dftMaxIdleSecs;
        this._maxIdleMs = abstractSessionManager > null ? ((long) abstractSessionManager) * 1000 : -1;
        if (LOG.isDebugEnabled() != null) {
            abstractSessionManager = LOG;
            j = new StringBuilder();
            j.append("new session ");
            j.append(this._nodeId);
            j.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            j.append(this._clusterId);
            abstractSessionManager.debug(j.toString(), new Object[0]);
        }
    }

    protected void checkValid() throws IllegalStateException {
        if (this._invalid) {
            throw new IllegalStateException();
        }
    }

    public long getAccessed() {
        long j;
        synchronized (this) {
            j = this._accessed;
        }
        return j;
    }

    public Object getAttribute(String str) {
        synchronized (this) {
            checkValid();
            str = this._attributes.get(str);
        }
        return str;
    }

    public int getAttributes() {
        int size;
        synchronized (this) {
            checkValid();
            size = this._attributes.size();
        }
        return size;
    }

    public Enumeration<String> getAttributeNames() {
        Enumeration<String> enumeration;
        synchronized (this) {
            checkValid();
            enumeration = Collections.enumeration(this._attributes == null ? Collections.EMPTY_LIST : new ArrayList(this._attributes.keySet()));
        }
        return enumeration;
    }

    public Set<String> getNames() {
        Set hashSet;
        synchronized (this) {
            hashSet = new HashSet(this._attributes.keySet());
        }
        return hashSet;
    }

    public long getCookieSetTime() {
        return this._cookieSet;
    }

    public long getCreationTime() throws IllegalStateException {
        return this._created;
    }

    public String getId() throws IllegalStateException {
        return this._manager._nodeIdInSessionId ? this._nodeId : this._clusterId;
    }

    public String getNodeId() {
        return this._nodeId;
    }

    public String getClusterId() {
        return this._clusterId;
    }

    public long getLastAccessedTime() throws IllegalStateException {
        checkValid();
        return this._lastAccessed;
    }

    public void setLastAccessedTime(long j) {
        this._lastAccessed = j;
    }

    public int getMaxInactiveInterval() {
        checkValid();
        return (int) (this._maxIdleMs / 1000);
    }

    public ServletContext getServletContext() {
        return this._manager._context;
    }

    @Deprecated
    public HttpSessionContext getSessionContext() throws IllegalStateException {
        checkValid();
        return AbstractSessionManager.__nullSessionContext;
    }

    @Deprecated
    public Object getValue(String str) throws IllegalStateException {
        return getAttribute(str);
    }

    @Deprecated
    public String[] getValueNames() throws IllegalStateException {
        synchronized (this) {
            checkValid();
            if (this._attributes == null) {
                String[] strArr = new String[0];
                return strArr;
            }
            strArr = (String[]) this._attributes.keySet().toArray(new String[this._attributes.size()]);
            return strArr;
        }
    }

    protected Map<String, Object> getAttributeMap() {
        return this._attributes;
    }

    protected void addAttributes(Map<String, Object> map) {
        this._attributes.putAll(map);
    }

    protected boolean access(long j) {
        synchronized (this) {
            if (this._invalid) {
                return false;
            }
            this._newSession = false;
            this._lastAccessed = this._accessed;
            this._accessed = j;
            if (this._maxIdleMs <= 0 || this._lastAccessed <= 0 || this._lastAccessed + this._maxIdleMs >= j) {
                this._requests++;
                return true;
            }
            invalidate();
            return false;
        }
    }

    protected void complete() {
        synchronized (this) {
            this._requests--;
            if (this._doInvalidate && this._requests <= 0) {
                doInvalidate();
            }
        }
    }

    protected void timeout() throws IllegalStateException {
        boolean z = true;
        this._manager.removeSession(this, true);
        synchronized (this) {
            if (!this._invalid) {
                if (this._requests <= 0) {
                } else {
                    this._doInvalidate = true;
                }
            }
            z = false;
        }
        if (z) {
            doInvalidate();
        }
    }

    public void invalidate() throws IllegalStateException {
        this._manager.removeSession(this, true);
        doInvalidate();
    }

    protected void doInvalidate() throws IllegalStateException {
        try {
            LOG.debug("invalidate {}", new Object[]{this._clusterId});
            if (isValid()) {
                clearAttributes();
            }
            synchronized (this) {
                this._invalid = true;
            }
        } catch (Throwable th) {
            synchronized (this) {
                this._invalid = true;
            }
        }
    }

    public void clearAttributes() {
        Map map;
        while (true) {
            map = this._attributes;
            if (map == null || map.size() <= 0) {
                map = this._attributes;
            } else {
                ArrayList arrayList;
                synchronized (this) {
                    arrayList = new ArrayList(this._attributes.keySet());
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object doPutOrRemove;
                    String str = (String) it.next();
                    synchronized (this) {
                        doPutOrRemove = doPutOrRemove(str, null);
                    }
                    unbindValue(str, doPutOrRemove);
                    this._manager.doSessionAttributeListeners(this, str, doPutOrRemove, null);
                }
            }
        }
        map = this._attributes;
        if (map != null) {
            map.clear();
        }
    }

    public boolean isIdChanged() {
        return this._idChanged;
    }

    public boolean isNew() throws IllegalStateException {
        checkValid();
        return this._newSession;
    }

    @Deprecated
    public void putValue(String str, Object obj) throws IllegalStateException {
        setAttribute(str, obj);
    }

    public void removeAttribute(String str) {
        setAttribute(str, null);
    }

    @Deprecated
    public void removeValue(String str) throws IllegalStateException {
        removeAttribute(str);
    }

    protected Object doPutOrRemove(String str, Object obj) {
        return obj == null ? this._attributes.remove(str) : this._attributes.put(str, obj);
    }

    protected Object doGet(String str) {
        return this._attributes.get(str);
    }

    public void setAttribute(String str, Object obj) {
        synchronized (this) {
            checkValid();
            Object doPutOrRemove = doPutOrRemove(str, obj);
        }
        if (obj == null || !obj.equals(doPutOrRemove)) {
            if (doPutOrRemove != null) {
                unbindValue(str, doPutOrRemove);
            }
            if (obj != null) {
                bindValue(str, obj);
            }
            this._manager.doSessionAttributeListeners(this, str, doPutOrRemove, obj);
        }
    }

    public void setIdChanged(boolean z) {
        this._idChanged = z;
    }

    public void setMaxInactiveInterval(int i) {
        this._maxIdleMs = ((long) i) * 1000;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getClass().getName());
        stringBuilder.append(":");
        stringBuilder.append(getId());
        stringBuilder.append("@");
        stringBuilder.append(hashCode());
        return stringBuilder.toString();
    }

    public void bindValue(String str, Object obj) {
        if (obj != null && (obj instanceof HttpSessionBindingListener)) {
            ((HttpSessionBindingListener) obj).valueBound(new HttpSessionBindingEvent(this, str));
        }
    }

    public boolean isValid() {
        return this._invalid ^ 1;
    }

    protected void cookieSet() {
        synchronized (this) {
            this._cookieSet = this._accessed;
        }
    }

    public int getRequests() {
        int i;
        synchronized (this) {
            i = this._requests;
        }
        return i;
    }

    public void setRequests(int i) {
        synchronized (this) {
            this._requests = i;
        }
    }

    public void unbindValue(String str, Object obj) {
        if (obj != null && (obj instanceof HttpSessionBindingListener)) {
            ((HttpSessionBindingListener) obj).valueUnbound(new HttpSessionBindingEvent(this, str));
        }
    }

    public void willPassivate() {
        synchronized (this) {
            HttpSessionEvent httpSessionEvent = new HttpSessionEvent(this);
            for (Object next : this._attributes.values()) {
                if (next instanceof HttpSessionActivationListener) {
                    ((HttpSessionActivationListener) next).sessionWillPassivate(httpSessionEvent);
                }
            }
        }
    }

    public void didActivate() {
        synchronized (this) {
            HttpSessionEvent httpSessionEvent = new HttpSessionEvent(this);
            for (Object next : this._attributes.values()) {
                if (next instanceof HttpSessionActivationListener) {
                    ((HttpSessionActivationListener) next).sessionDidActivate(httpSessionEvent);
                }
            }
        }
    }
}
