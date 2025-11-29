package org.eclipse.jetty.server.session;

import java.security.SecureRandom;
import java.util.Random;
import javax.servlet.http.HttpServletRequest;
import org.eclipse.jetty.server.SessionIdManager;
import org.eclipse.jetty.util.component.AbstractLifeCycle;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public abstract class AbstractSessionIdManager extends AbstractLifeCycle implements SessionIdManager {
    private static final Logger LOG = Log.getLogger(AbstractSessionIdManager.class);
    private static final String __NEW_SESSION_ID = "org.eclipse.jetty.server.newSessionId";
    protected Random _random;
    protected long _reseed = 100000;
    protected boolean _weakRandom;
    protected String _workerName;

    protected void doStop() throws Exception {
    }

    public AbstractSessionIdManager(Random random) {
        this._random = random;
    }

    public long getReseed() {
        return this._reseed;
    }

    public void setReseed(long j) {
        this._reseed = j;
    }

    public String getWorkerName() {
        return this._workerName;
    }

    public void setWorkerName(String str) {
        if (str.contains(".")) {
            throw new IllegalArgumentException("Name cannot contain '.'");
        }
        this._workerName = str;
    }

    public Random getRandom() {
        return this._random;
    }

    public synchronized void setRandom(Random random) {
        this._random = random;
        this._weakRandom = null;
    }

    public String newSessionId(HttpServletRequest httpServletRequest, long j) {
        synchronized (this) {
            if (httpServletRequest != null) {
                j = httpServletRequest.getRequestedSessionId();
                if (j != null) {
                    j = getClusterId(j);
                    if (idInUse(j)) {
                        return j;
                    }
                }
                String str = (String) httpServletRequest.getAttribute(__NEW_SESSION_ID);
                if (str != null && idInUse(str)) {
                    return str;
                }
            }
            j = null;
            while (true) {
                if (!(j == null || j.length() == 0)) {
                    if (!idInUse(j)) {
                        httpServletRequest.setAttribute(__NEW_SESSION_ID, j);
                        return j;
                    }
                }
                long hashCode = this._weakRandom != null ? ((((long) hashCode()) ^ Runtime.getRuntime().freeMemory()) ^ ((long) this._random.nextInt())) ^ (((long) httpServletRequest.hashCode()) << 32) : this._random.nextLong();
                if (hashCode < 0) {
                    hashCode = -hashCode;
                }
                if (this._reseed > 0 && hashCode % this._reseed == 1) {
                    LOG.debug("Reseeding {}", new Object[]{this});
                    if ((this._random instanceof SecureRandom) != null) {
                        SecureRandom secureRandom = (SecureRandom) this._random;
                        secureRandom.setSeed(secureRandom.generateSeed(8));
                    } else {
                        this._random.setSeed(((this._random.nextLong() ^ System.currentTimeMillis()) ^ ((long) httpServletRequest.hashCode())) ^ Runtime.getRuntime().freeMemory());
                    }
                }
                j = this._weakRandom != null ? (((long) httpServletRequest.hashCode()) << 32) ^ ((((long) hashCode()) ^ Runtime.getRuntime().freeMemory()) ^ ((long) this._random.nextInt())) : this._random.nextLong();
                if (j < 0) {
                    j = -j;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(Long.toString(hashCode, 36));
                stringBuilder.append(Long.toString(j, 36));
                j = stringBuilder.toString();
                if (this._workerName != null) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(this._workerName);
                    stringBuilder2.append(j);
                    j = stringBuilder2.toString();
                }
            }
        }
    }

    protected void doStart() throws Exception {
        initRandom();
    }

    public void initRandom() {
        Random random = this._random;
        if (random == null) {
            try {
                this._random = new SecureRandom();
                return;
            } catch (Throwable e) {
                LOG.warn("Could not generate SecureRandom for session-id randomness", e);
                this._random = new Random();
                this._weakRandom = true;
                return;
            }
        }
        random.setSeed(((random.nextLong() ^ System.currentTimeMillis()) ^ ((long) hashCode())) ^ Runtime.getRuntime().freeMemory());
    }
}
