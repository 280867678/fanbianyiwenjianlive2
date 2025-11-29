package org.eclipse.jetty.server.handler;

import com.seven.movie.common.utils.IOUtils;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map.Entry;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.PathMap;
import org.eclipse.jetty.io.AbstractConnection;
import org.eclipse.jetty.io.EndPoint;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.util.IPAddressMap;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class IPAccessHandler extends HandlerWrapper {
    private static final Logger LOG = Log.getLogger(IPAccessHandler.class);
    IPAddressMap<PathMap> _black = new IPAddressMap();
    IPAddressMap<PathMap> _white = new IPAddressMap();

    public IPAccessHandler(String[] strArr, String[] strArr2) {
        if (strArr != null && strArr.length > 0) {
            setWhite(strArr);
        }
        if (strArr2 != null && strArr2.length > null) {
            setBlack(strArr2);
        }
    }

    public void addWhite(String str) {
        add(str, this._white);
    }

    public void addBlack(String str) {
        add(str, this._black);
    }

    public void setWhite(String[] strArr) {
        set(strArr, this._white);
    }

    public void setBlack(String[] strArr) {
        set(strArr, this._black);
    }

    public void handle(String str, Request request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        AbstractConnection connection = request.getConnection();
        if (connection != null) {
            EndPoint endPoint = connection.getEndPoint();
            if (endPoint != null) {
                String remoteAddr = endPoint.getRemoteAddr();
                if (!(remoteAddr == null || isAddrUriAllowed(remoteAddr, request.getPathInfo()))) {
                    httpServletResponse.sendError(403);
                    request.setHandled(true);
                    return;
                }
            }
        }
        getHandler().handle(str, request, httpServletRequest, httpServletResponse);
    }

    protected void add(String str, IPAddressMap<PathMap> iPAddressMap) {
        if (str != null && str.length() > 0) {
            int indexOf;
            Object obj;
            String substring;
            Object substring2;
            PathMap pathMap;
            StringBuilder stringBuilder;
            if (str.indexOf(124) > 0) {
                indexOf = str.indexOf(124);
            } else {
                indexOf = str.indexOf(47);
                if (indexOf >= 0) {
                    obj = 1;
                    substring = indexOf <= 0 ? str.substring(0, indexOf) : str;
                    substring2 = indexOf <= 0 ? str.substring(indexOf) : "/*";
                    if (substring.endsWith(".")) {
                        obj = 1;
                    }
                    if (substring2 != null && (substring2.startsWith("|") || substring2.startsWith("/*."))) {
                        substring2 = substring2.substring(1);
                    }
                    pathMap = (PathMap) iPAddressMap.get(substring);
                    if (pathMap == null) {
                        pathMap = new PathMap(true);
                        iPAddressMap.put(substring, (Object) pathMap);
                    }
                    if (substring2 != null && "".equals(substring2) == null) {
                        pathMap.put(substring2, substring2);
                    }
                    if (obj != null) {
                        iPAddressMap = LOG;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(toString());
                        stringBuilder.append(" - deprecated specification syntax: ");
                        stringBuilder.append(str);
                        iPAddressMap.debug(stringBuilder.toString(), new Object[0]);
                    }
                }
            }
            obj = null;
            if (indexOf <= 0) {
            }
            if (indexOf <= 0) {
            }
            if (substring.endsWith(".")) {
                obj = 1;
            }
            substring2 = substring2.substring(1);
            pathMap = (PathMap) iPAddressMap.get(substring);
            if (pathMap == null) {
                pathMap = new PathMap(true);
                iPAddressMap.put(substring, (Object) pathMap);
            }
            pathMap.put(substring2, substring2);
            if (obj != null) {
                iPAddressMap = LOG;
                stringBuilder = new StringBuilder();
                stringBuilder.append(toString());
                stringBuilder.append(" - deprecated specification syntax: ");
                stringBuilder.append(str);
                iPAddressMap.debug(stringBuilder.toString(), new Object[0]);
            }
        }
    }

    protected void set(String[] strArr, IPAddressMap<PathMap> iPAddressMap) {
        iPAddressMap.clear();
        if (strArr != null && strArr.length > 0) {
            for (String add : strArr) {
                add(add, iPAddressMap);
            }
        }
    }

    protected boolean isAddrUriAllowed(String str, String str2) {
        if (this._white.size() > 0) {
            Object obj;
            Object lazyMatches = this._white.getLazyMatches(str);
            if (lazyMatches != null) {
                obj = null;
                for (Entry value : lazyMatches instanceof List ? (List) lazyMatches : Collections.singletonList(lazyMatches)) {
                    PathMap pathMap = (PathMap) value.getValue();
                    if (pathMap == null || (pathMap.size() != 0 && pathMap.match(str2) == null)) {
                        obj = null;
                        continue;
                    } else {
                        obj = 1;
                        continue;
                    }
                    if (obj != null) {
                        break;
                    }
                }
            }
            obj = null;
            if (obj == null) {
                return false;
            }
        }
        if (this._black.size() > 0) {
            str = this._black.getLazyMatches(str);
            if (str != null) {
                for (Entry value2 : str instanceof List ? (List) str : Collections.singletonList(str)) {
                    PathMap pathMap2 = (PathMap) value2.getValue();
                    if (pathMap2 != null && (pathMap2.size() == 0 || pathMap2.match(str2) != null)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    protected void doStart() throws Exception {
        super.doStart();
        if (LOG.isDebugEnabled()) {
            System.err.println(dump());
        }
    }

    public String dump() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(toString());
        stringBuilder.append(" WHITELIST:\n");
        dump(stringBuilder, this._white);
        stringBuilder.append(toString());
        stringBuilder.append(" BLACKLIST:\n");
        dump(stringBuilder, this._black);
        return stringBuilder.toString();
    }

    protected void dump(StringBuilder stringBuilder, IPAddressMap<PathMap> iPAddressMap) {
        for (String str : iPAddressMap.keySet()) {
            for (Object next : ((PathMap) iPAddressMap.get(str)).values()) {
                stringBuilder.append("# ");
                stringBuilder.append(str);
                stringBuilder.append("|");
                stringBuilder.append(next);
                stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
    }
}
