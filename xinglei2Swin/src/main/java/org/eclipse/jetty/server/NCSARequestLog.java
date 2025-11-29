package org.eclipse.jetty.server;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.Locale;
import java.util.TimeZone;
import javax.servlet.http.Cookie;
import kotlin.text.Typography;
import org.eclipse.jetty.http.HttpHeaders;
import org.eclipse.jetty.http.PathMap;
import org.eclipse.jetty.server.Authentication.User;
import org.eclipse.jetty.util.DateCache;
import org.eclipse.jetty.util.RolloverFileOutputStream;
import org.eclipse.jetty.util.StringUtil;
import org.eclipse.jetty.util.component.AbstractLifeCycle;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class NCSARequestLog extends AbstractLifeCycle implements RequestLog {
    private static final Logger LOG = Log.getLogger(NCSARequestLog.class);
    private static ThreadLocal<StringBuilder> _buffers = new ThreadLocal<StringBuilder>() {
        protected StringBuilder initialValue() {
            return new StringBuilder(256);
        }
    };
    private boolean _append = true;
    private boolean _closeOut;
    private boolean _extended = true;
    private transient OutputStream _fileOut;
    private String _filename;
    private String _filenameDateFormat = null;
    private transient PathMap _ignorePathMap;
    private String[] _ignorePaths;
    private boolean _logCookies = false;
    private transient DateCache _logDateCache;
    private String _logDateFormat = "dd/MMM/yyyy:HH:mm:ss Z";
    private boolean _logDispatch = false;
    private boolean _logLatency = false;
    private Locale _logLocale = Locale.getDefault();
    private boolean _logServer = false;
    private String _logTimeZone = "GMT";
    private transient OutputStream _out;
    private boolean _preferProxiedForAddress;
    private int _retainDays = 31;
    private transient Writer _writer;

    public NCSARequestLog(String str) {
        setFilename(str);
    }

    public void setFilename(String str) {
        if (str != null) {
            str = str.trim();
            if (str.length() == 0) {
                str = null;
            }
        }
        this._filename = str;
    }

    public String getFilename() {
        return this._filename;
    }

    public String getDatedFilename() {
        OutputStream outputStream = this._fileOut;
        return outputStream instanceof RolloverFileOutputStream ? ((RolloverFileOutputStream) outputStream).getDatedFilename() : null;
    }

    public void setLogDateFormat(String str) {
        this._logDateFormat = str;
    }

    public String getLogDateFormat() {
        return this._logDateFormat;
    }

    public void setLogLocale(Locale locale) {
        this._logLocale = locale;
    }

    public Locale getLogLocale() {
        return this._logLocale;
    }

    public void setLogTimeZone(String str) {
        this._logTimeZone = str;
    }

    public String getLogTimeZone() {
        return this._logTimeZone;
    }

    public void setRetainDays(int i) {
        this._retainDays = i;
    }

    public int getRetainDays() {
        return this._retainDays;
    }

    public void setExtended(boolean z) {
        this._extended = z;
    }

    public boolean isExtended() {
        return this._extended;
    }

    public void setAppend(boolean z) {
        this._append = z;
    }

    public boolean isAppend() {
        return this._append;
    }

    public void setIgnorePaths(String[] strArr) {
        this._ignorePaths = strArr;
    }

    public String[] getIgnorePaths() {
        return this._ignorePaths;
    }

    public void setLogCookies(boolean z) {
        this._logCookies = z;
    }

    public boolean getLogCookies() {
        return this._logCookies;
    }

    public void setLogServer(boolean z) {
        this._logServer = z;
    }

    public boolean getLogServer() {
        return this._logServer;
    }

    public void setLogLatency(boolean z) {
        this._logLatency = z;
    }

    public boolean getLogLatency() {
        return this._logLatency;
    }

    public void setPreferProxiedForAddress(boolean z) {
        this._preferProxiedForAddress = z;
    }

    public boolean getPreferProxiedForAddress() {
        return this._preferProxiedForAddress;
    }

    public void setFilenameDateFormat(String str) {
        this._filenameDateFormat = str;
    }

    public String getFilenameDateFormat() {
        return this._filenameDateFormat;
    }

    public void setLogDispatch(boolean z) {
        this._logDispatch = z;
    }

    public boolean isLogDispatch() {
        return this._logDispatch;
    }

    public void log(Request request, Response response) {
        Request request2 = request;
        String str = " - ";
        try {
            if ((this._ignorePathMap == null || r1._ignorePathMap.getMatch(request.getRequestURI()) == null) && r1._fileOut != null) {
                StringBuilder stringBuilder = (StringBuilder) _buffers.get();
                int i = 0;
                stringBuilder.setLength(0);
                if (r1._logServer) {
                    stringBuilder.append(request.getServerName());
                    stringBuilder.append(' ');
                }
                String str2 = null;
                if (r1._preferProxiedForAddress) {
                    str2 = request2.getHeader(HttpHeaders.X_FORWARDED_FOR);
                }
                if (str2 == null) {
                    str2 = request.getRemoteAddr();
                }
                stringBuilder.append(str2);
                stringBuilder.append(str);
                Authentication authentication = request.getAuthentication();
                if (authentication instanceof User) {
                    stringBuilder.append(((User) authentication).getUserIdentity().getUserPrincipal().getName());
                } else {
                    stringBuilder.append(str);
                }
                stringBuilder.append(" [");
                if (r1._logDateCache != null) {
                    stringBuilder.append(r1._logDateCache.format(request.getTimeStamp()));
                } else {
                    stringBuilder.append(request.getTimeStampBuffer().toString());
                }
                stringBuilder.append("] \"");
                stringBuilder.append(request.getMethod());
                stringBuilder.append(' ');
                stringBuilder.append(request.getUri().toString());
                stringBuilder.append(' ');
                stringBuilder.append(request.getProtocol());
                stringBuilder.append("\" ");
                if (request.getAsyncContinuation().isInitial()) {
                    int status = response.getStatus();
                    if (status <= 0) {
                        status = 404;
                    }
                    stringBuilder.append((char) (((status / 100) % 10) + 48));
                    stringBuilder.append((char) (((status / 10) % 10) + 48));
                    stringBuilder.append((char) ((status % 10) + 48));
                } else {
                    stringBuilder.append("Async");
                }
                long contentCount = response.getContentCount();
                if (contentCount >= 0) {
                    stringBuilder.append(' ');
                    if (contentCount > 99999) {
                        stringBuilder.append(contentCount);
                    } else {
                        if (contentCount > 9999) {
                            stringBuilder.append((char) ((int) (((contentCount / 10000) % 10) + 48)));
                        }
                        if (contentCount > 999) {
                            stringBuilder.append((char) ((int) (((contentCount / 1000) % 10) + 48)));
                        }
                        if (contentCount > 99) {
                            stringBuilder.append((char) ((int) (((contentCount / 100) % 10) + 48)));
                        }
                        if (contentCount > 9) {
                            stringBuilder.append((char) ((int) (((contentCount / 10) % 10) + 48)));
                        }
                        stringBuilder.append((char) ((int) ((contentCount % 10) + 48)));
                    }
                    stringBuilder.append(' ');
                } else {
                    stringBuilder.append(str);
                }
                if (r1._extended) {
                    logExtended(request2, response, stringBuilder);
                }
                if (r1._logCookies) {
                    Cookie[] cookies = request.getCookies();
                    if (cookies != null) {
                        if (cookies.length != 0) {
                            stringBuilder.append(" \"");
                            while (i < cookies.length) {
                                if (i != 0) {
                                    stringBuilder.append(';');
                                }
                                stringBuilder.append(cookies[i].getName());
                                stringBuilder.append('=');
                                stringBuilder.append(cookies[i].getValue());
                                i++;
                            }
                            stringBuilder.append(Typography.quote);
                        }
                    }
                    stringBuilder.append(" -");
                }
                if (r1._logDispatch || r1._logLatency) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (r1._logDispatch) {
                        contentCount = request.getDispatchTime();
                        stringBuilder.append(' ');
                        if (contentCount == 0) {
                            contentCount = request.getTimeStamp();
                        }
                        stringBuilder.append(currentTimeMillis - contentCount);
                    }
                    if (r1._logLatency) {
                        stringBuilder.append(' ');
                        stringBuilder.append(currentTimeMillis - request.getTimeStamp());
                    }
                }
                stringBuilder.append(StringUtil.__LINE_SEPARATOR);
                write(stringBuilder.toString());
            }
        } catch (Throwable e) {
            LOG.warn(e);
        }
    }

    protected void write(String str) throws IOException {
        synchronized (this) {
            if (this._writer == null) {
                return;
            }
            this._writer.write(str);
            this._writer.flush();
        }
    }

    protected void logExtended(Request request, Response response, StringBuilder stringBuilder) throws IOException {
        response = request.getHeader(HttpHeaders.REFERER);
        String str = "\"-\" ";
        if (response == null) {
            stringBuilder.append(str);
        } else {
            stringBuilder.append(Typography.quote);
            stringBuilder.append(response);
            stringBuilder.append("\" ");
        }
        request = request.getHeader("User-Agent");
        if (request == null) {
            stringBuilder.append(str);
            return;
        }
        stringBuilder.append(Typography.quote);
        stringBuilder.append(request);
        stringBuilder.append(Typography.quote);
    }

    protected synchronized void doStart() throws Exception {
        if (this._logDateFormat != null) {
            this._logDateCache = new DateCache(this._logDateFormat, this._logLocale);
            this._logDateCache.setTimeZoneID(this._logTimeZone);
        }
        int i = 0;
        if (this._filename != null) {
            this._fileOut = new RolloverFileOutputStream(this._filename, this._append, this._retainDays, TimeZone.getTimeZone(this._logTimeZone), this._filenameDateFormat, null);
            this._closeOut = true;
            Logger logger = LOG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Opened ");
            stringBuilder.append(getDatedFilename());
            logger.info(stringBuilder.toString(), new Object[0]);
        } else {
            this._fileOut = System.err;
        }
        this._out = this._fileOut;
        if (this._ignorePaths == null || this._ignorePaths.length <= 0) {
            this._ignorePathMap = null;
        } else {
            this._ignorePathMap = new PathMap();
            while (i < this._ignorePaths.length) {
                this._ignorePathMap.put(this._ignorePaths[i], this._ignorePaths[i]);
                i++;
            }
        }
        synchronized (this) {
            this._writer = new OutputStreamWriter(this._out);
        }
        super.doStart();
    }

    protected void doStop() throws Exception {
        synchronized (this) {
            super.doStop();
            try {
                if (this._writer != null) {
                    this._writer.flush();
                }
            } catch (Throwable e) {
                LOG.ignore(e);
            }
            if (this._out != null && this._closeOut) {
                try {
                    this._out.close();
                } catch (Throwable e2) {
                    LOG.ignore(e2);
                }
            }
            this._out = null;
            this._fileOut = null;
            this._closeOut = false;
            this._logDateCache = null;
            this._writer = null;
        }
    }
}
