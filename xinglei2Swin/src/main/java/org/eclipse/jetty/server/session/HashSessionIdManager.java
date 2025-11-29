package org.eclipse.jetty.server.session;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

public class HashSessionIdManager extends AbstractSessionIdManager {
    private final Map<String, Set<WeakReference<HttpSession>>> _sessions = new HashMap();

    public HashSessionIdManager(Random random) {
        super(random);
    }

    public Collection<String> getSessions() {
        return Collections.unmodifiableCollection(this._sessions.keySet());
    }

    public Collection<HttpSession> getSession(String str) {
        Collection arrayList = new ArrayList();
        Set<WeakReference> set = (Set) this._sessions.get(str);
        if (set != null) {
            for (WeakReference weakReference : set) {
                HttpSession httpSession = (HttpSession) weakReference.get();
                if (httpSession != null) {
                    arrayList.add(httpSession);
                }
            }
        }
        return arrayList;
    }

    public String getNodeId(String str, HttpServletRequest httpServletRequest) {
        httpServletRequest = httpServletRequest == null ? null : (String) httpServletRequest.getAttribute("org.eclipse.jetty.ajp.JVMRoute");
        if (httpServletRequest != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append('.');
            stringBuilder.append(httpServletRequest);
            return stringBuilder.toString();
        }
        if (this._workerName != null) {
            httpServletRequest = new StringBuilder();
            httpServletRequest.append(str);
            httpServletRequest.append('.');
            httpServletRequest.append(this._workerName);
            str = httpServletRequest.toString();
        }
        return str;
    }

    public String getClusterId(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return lastIndexOf > 0 ? str.substring(0, lastIndexOf) : str;
    }

    protected void doStart() throws Exception {
        super.doStart();
    }

    protected void doStop() throws Exception {
        this._sessions.clear();
        super.doStop();
    }

    public boolean idInUse(String str) {
        synchronized (this) {
            str = this._sessions.containsKey(str);
        }
        return str;
    }

    public void addSession(HttpSession httpSession) {
        String clusterId = getClusterId(httpSession.getId());
        WeakReference weakReference = new WeakReference(httpSession);
        synchronized (this) {
            httpSession = (Set) this._sessions.get(clusterId);
            if (httpSession == null) {
                httpSession = new HashSet();
                this._sessions.put(clusterId, httpSession);
            }
            httpSession.add(weakReference);
        }
    }

    public void removeSession(HttpSession httpSession) {
        String clusterId = getClusterId(httpSession.getId());
        synchronized (this) {
            Collection collection = (Collection) this._sessions.get(clusterId);
            if (collection != null) {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    HttpSession httpSession2 = (HttpSession) ((WeakReference) it.next()).get();
                    if (httpSession2 == null) {
                        it.remove();
                    } else if (httpSession2 == httpSession) {
                        it.remove();
                        break;
                    }
                }
                if (collection.isEmpty() != null) {
                    this._sessions.remove(clusterId);
                }
            }
        }
    }

    public void invalidateAll(String str) {
        synchronized (this) {
            Collection<WeakReference> collection = (Collection) this._sessions.remove(str);
        }
        if (collection != null) {
            for (WeakReference weakReference : collection) {
                AbstractSession abstractSession = (AbstractSession) weakReference.get();
                if (abstractSession != null && abstractSession.isValid()) {
                    abstractSession.invalidate();
                }
            }
            collection.clear();
        }
    }
}
