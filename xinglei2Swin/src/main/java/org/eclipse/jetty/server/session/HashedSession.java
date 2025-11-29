package org.eclipse.jetty.server.session;

import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import javax.servlet.http.HttpServletRequest;
import org.eclipse.jetty.util.IO;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class HashedSession extends AbstractSession {
    private static final Logger LOG = Log.getLogger(HashedSession.class);
    private final HashSessionManager _hashSessionManager;
    private transient boolean _idled = false;
    private transient boolean _saveFailed = false;

    protected HashedSession(HashSessionManager hashSessionManager, HttpServletRequest httpServletRequest) {
        super(hashSessionManager, httpServletRequest);
        this._hashSessionManager = hashSessionManager;
    }

    protected HashedSession(HashSessionManager hashSessionManager, long j, long j2, String str) {
        super(hashSessionManager, j, j2, str);
        this._hashSessionManager = hashSessionManager;
    }

    protected void checkValid() {
        if (this._hashSessionManager._idleSavePeriodMs != 0) {
            deIdle();
        }
        super.checkValid();
    }

    public void setMaxInactiveInterval(int i) {
        super.setMaxInactiveInterval(i);
        if (getMaxInactiveInterval() > 0) {
            long maxInactiveInterval = (((long) getMaxInactiveInterval()) * 1000) / 10;
            HashSessionManager hashSessionManager = this._hashSessionManager;
            if (maxInactiveInterval < hashSessionManager._scavengePeriodMs) {
                hashSessionManager.setScavengePeriod((i + 9) / 10);
            }
        }
    }

    protected void doInvalidate() throws IllegalStateException {
        super.doInvalidate();
        if (this._hashSessionManager._storeDir != null && getId() != null) {
            new File(this._hashSessionManager._storeDir, getId()).delete();
        }
    }

    synchronized void save(boolean z) throws Exception {
        File file;
        if (!(isIdled() || this._saveFailed)) {
            if (LOG.isDebugEnabled()) {
                LOG.debug("Saving {} {}", new Object[]{super.getId(), Boolean.valueOf(z)});
            }
            OutputStream outputStream = null;
            try {
                file = new File(this._hashSessionManager._storeDir, super.getId());
                try {
                    if (file.exists()) {
                        file.delete();
                    }
                    file.createNewFile();
                    OutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        willPassivate();
                        save(fileOutputStream);
                        IO.close(fileOutputStream);
                        if (z) {
                            didActivate();
                        } else {
                            clearAttributes();
                        }
                    } catch (Exception e) {
                        z = e;
                        outputStream = fileOutputStream;
                        saveFailed();
                        if (outputStream != null) {
                            IO.close(outputStream);
                        }
                        if (file != null) {
                            file.delete();
                        }
                        throw z;
                    }
                } catch (Exception e2) {
                    z = e2;
                    saveFailed();
                    if (outputStream != null) {
                        IO.close(outputStream);
                    }
                    if (file != null) {
                        file.delete();
                    }
                    throw z;
                }
            } catch (Exception e3) {
                z = e3;
                file = null;
                saveFailed();
                if (outputStream != null) {
                    IO.close(outputStream);
                }
                if (file != null) {
                    file.delete();
                }
                throw z;
            }
        }
    }

    public synchronized void save(OutputStream outputStream) throws IOException {
        OutputStream dataOutputStream = new DataOutputStream(outputStream);
        dataOutputStream.writeUTF(getClusterId());
        dataOutputStream.writeUTF(getNodeId());
        dataOutputStream.writeLong(getCreationTime());
        dataOutputStream.writeLong(getAccessed());
        dataOutputStream.writeInt(getRequests());
        dataOutputStream.writeInt(getAttributes());
        outputStream = new ObjectOutputStream(dataOutputStream);
        Enumeration attributeNames = getAttributeNames();
        while (attributeNames.hasMoreElements()) {
            String str = (String) attributeNames.nextElement();
            outputStream.writeUTF(str);
            outputStream.writeObject(doGet(str));
        }
        outputStream.close();
    }

    public synchronized void deIdle() {
        Throwable th;
        Logger logger;
        StringBuilder stringBuilder;
        if (isIdled()) {
            access(System.currentTimeMillis());
            if (LOG.isDebugEnabled()) {
                Logger logger2 = LOG;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("De-idling ");
                stringBuilder2.append(super.getId());
                logger2.debug(stringBuilder2.toString(), new Object[0]);
            }
            InputStream inputStream = null;
            try {
                File file = new File(this._hashSessionManager._storeDir, super.getId());
                if (file.exists() && file.canRead()) {
                    InputStream fileInputStream = new FileInputStream(file);
                    try {
                        this._idled = false;
                        this._hashSessionManager.restoreSession(fileInputStream, this);
                        IO.close(fileInputStream);
                        didActivate();
                        if (this._hashSessionManager._savePeriodMs == 0) {
                            file.delete();
                        }
                    } catch (Throwable e) {
                        th = e;
                        inputStream = fileInputStream;
                        logger = LOG;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Problem de-idling session ");
                        stringBuilder.append(super.getId());
                        logger.warn(stringBuilder.toString(), th);
                        if (inputStream != null) {
                            IO.close(inputStream);
                        }
                        invalidate();
                    }
                }
                throw new FileNotFoundException(file.getName());
            } catch (Exception e2) {
                th = e2;
                logger = LOG;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Problem de-idling session ");
                stringBuilder.append(super.getId());
                logger.warn(stringBuilder.toString(), th);
                if (inputStream != null) {
                    IO.close(inputStream);
                }
                invalidate();
            }
        }
    }

    public synchronized void idle() throws Exception {
        save(false);
        this._idled = true;
    }

    public synchronized boolean isIdled() {
        return this._idled;
    }

    public synchronized boolean isSaveFailed() {
        return this._saveFailed;
    }

    public synchronized void saveFailed() {
        this._saveFailed = true;
    }
}
