package org.fourthline.cling.model.message;

import java.io.ByteArrayInputStream;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.message.header.UpnpHeader.Type;
import org.seamless.http.Headers;

public class UpnpHeaders extends Headers {
    private static final Logger log = Logger.getLogger(UpnpHeaders.class.getName());
    protected Map<Type, List<UpnpHeader>> parsedHeaders;

    public UpnpHeaders(Map<String, List<String>> map) {
        super(map);
    }

    public UpnpHeaders(ByteArrayInputStream byteArrayInputStream) {
        super(byteArrayInputStream);
    }

    public UpnpHeaders(boolean z) {
        super(z);
    }

    protected void parseHeaders() {
        this.parsedHeaders = new LinkedHashMap();
        if (log.isLoggable(Level.FINE)) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Parsing all HTTP headers for known UPnP headers: ");
            stringBuilder.append(size());
            logger.fine(stringBuilder.toString());
        }
        for (Entry entry : entrySet()) {
            if (entry.getKey() != null) {
                Type byHttpName = Type.getByHttpName((String) entry.getKey());
                if (byHttpName != null) {
                    for (String str : (List) entry.getValue()) {
                        UpnpHeader newInstance = UpnpHeader.newInstance(byHttpName, str);
                        if (newInstance != null) {
                            if (newInstance.getValue() != null) {
                                addParsedValue(byHttpName, newInstance);
                            }
                        }
                        if (log.isLoggable(Level.FINE)) {
                            Logger logger2 = log;
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("Ignoring known but irrelevant header (value violates the UDA specification?) '");
                            stringBuilder2.append(byHttpName.getHttpName());
                            stringBuilder2.append("': ");
                            stringBuilder2.append(str);
                            logger2.fine(stringBuilder2.toString());
                        }
                    }
                } else if (log.isLoggable(Level.FINE)) {
                    Logger logger3 = log;
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Ignoring non-UPNP HTTP header: ");
                    stringBuilder3.append((String) entry.getKey());
                    logger3.fine(stringBuilder3.toString());
                }
            }
        }
    }

    protected void addParsedValue(Type type, UpnpHeader upnpHeader) {
        if (log.isLoggable(Level.FINE)) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Adding parsed header: ");
            stringBuilder.append(upnpHeader);
            logger.fine(stringBuilder.toString());
        }
        List list = (List) this.parsedHeaders.get(type);
        if (list == null) {
            list = new LinkedList();
            this.parsedHeaders.put(type, list);
        }
        list.add(upnpHeader);
    }

    public List<String> put(String str, List<String> list) {
        this.parsedHeaders = null;
        return super.put(str, list);
    }

    public void add(String str, String str2) {
        this.parsedHeaders = null;
        super.add(str, str2);
    }

    public List<String> remove(Object obj) {
        this.parsedHeaders = null;
        return super.remove(obj);
    }

    public void clear() {
        this.parsedHeaders = null;
        super.clear();
    }

    public boolean containsKey(Type type) {
        if (this.parsedHeaders == null) {
            parseHeaders();
        }
        return this.parsedHeaders.containsKey(type);
    }

    public List<UpnpHeader> get(Type type) {
        if (this.parsedHeaders == null) {
            parseHeaders();
        }
        return (List) this.parsedHeaders.get(type);
    }

    public void add(Type type, UpnpHeader upnpHeader) {
        super.add(type.getHttpName(), upnpHeader.getString());
        if (this.parsedHeaders != null) {
            addParsedValue(type, upnpHeader);
        }
    }

    public void remove(Type type) {
        super.remove(type.getHttpName());
        Map map = this.parsedHeaders;
        if (map != null) {
            map.remove(type);
        }
    }

    public UpnpHeader[] getAsArray(Type type) {
        if (this.parsedHeaders == null) {
            parseHeaders();
        }
        return this.parsedHeaders.get(type) != null ? (UpnpHeader[]) ((List) this.parsedHeaders.get(type)).toArray(new UpnpHeader[((List) this.parsedHeaders.get(type)).size()]) : new UpnpHeader[null];
    }

    public UpnpHeader getFirstHeader(Type type) {
        return getAsArray(type).length > 0 ? getAsArray(type)[0] : null;
    }

    public <H extends UpnpHeader> H getFirstHeader(Type type, Class<H> cls) {
        type = getAsArray(type);
        if (type.length == 0) {
            return null;
        }
        for (H h : type) {
            if (cls.isAssignableFrom(h.getClass())) {
                return h;
            }
        }
        return null;
    }

    public String getFirstHeaderString(Type type) {
        type = getFirstHeader(type);
        return type != null ? type.getString() : null;
    }

    public void log() {
        if (log.isLoggable(Level.FINE)) {
            Logger logger;
            StringBuilder stringBuilder;
            Logger logger2;
            StringBuilder stringBuilder2;
            log.fine("############################ RAW HEADERS ###########################");
            for (Entry entry : entrySet()) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("=== NAME : ");
                stringBuilder.append((String) entry.getKey());
                logger.fine(stringBuilder.toString());
                for (String str : (List) entry.getValue()) {
                    logger2 = log;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("VALUE: ");
                    stringBuilder2.append(str);
                    logger2.fine(stringBuilder2.toString());
                }
            }
            Map map = this.parsedHeaders;
            if (map != null && map.size() > 0) {
                log.fine("########################## PARSED HEADERS ##########################");
                for (Entry entry2 : this.parsedHeaders.entrySet()) {
                    logger = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("=== TYPE: ");
                    stringBuilder.append(entry2.getKey());
                    logger.fine(stringBuilder.toString());
                    for (UpnpHeader upnpHeader : (List) entry2.getValue()) {
                        logger2 = log;
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("HEADER: ");
                        stringBuilder2.append(upnpHeader);
                        logger2.fine(stringBuilder2.toString());
                    }
                }
            }
            log.fine("####################################################################");
        }
    }
}
