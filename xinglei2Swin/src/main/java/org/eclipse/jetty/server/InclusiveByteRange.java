package org.eclipse.jetty.server;

import java.util.Enumeration;
import java.util.List;
import java.util.StringTokenizer;
import org.apache.commons.cli.HelpFormatter;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.fourthline.cling.model.message.header.ContentRangeHeader;

public class InclusiveByteRange {
    private static final Logger LOG = Log.getLogger(InclusiveByteRange.class);
    long first = 0;
    long last = 0;

    public InclusiveByteRange(long j, long j2) {
        this.first = j;
        this.last = j2;
    }

    public long getFirst() {
        return this.first;
    }

    public long getLast() {
        return this.last;
    }

    public static List satisfiableRanges(Enumeration enumeration, long j) {
        String str = "Bad range format: {}";
        Object obj = null;
        while (enumeration.hasMoreElements()) {
            StringTokenizer stringTokenizer = new StringTokenizer((String) enumeration.nextElement(), "=,", false);
            Object obj2 = obj;
            String str2 = null;
            while (stringTokenizer.hasMoreTokens()) {
                try {
                    str2 = stringTokenizer.nextToken().trim();
                    int indexOf = str2.indexOf(45);
                    if (indexOf >= 0) {
                        int i = indexOf + 1;
                        if (str2.indexOf(HelpFormatter.DEFAULT_OPT_PREFIX, i) < 0) {
                            long parseLong;
                            long j2;
                            if (indexOf == 0) {
                                if (i < str2.length()) {
                                    parseLong = Long.parseLong(str2.substring(i).trim());
                                    j2 = -1;
                                } else {
                                    LOG.warn(str, new Object[]{str2});
                                }
                            } else if (i < str2.length()) {
                                parseLong = Long.parseLong(str2.substring(0, indexOf).trim());
                                j2 = parseLong;
                                parseLong = Long.parseLong(str2.substring(i).trim());
                            } else {
                                j2 = Long.parseLong(str2.substring(0, indexOf).trim());
                                parseLong = -1;
                            }
                            if (j2 != -1 || parseLong != -1) {
                                if (j2 != -1 && parseLong != -1 && j2 > parseLong) {
                                    break;
                                } else if (j2 < j) {
                                    obj2 = LazyList.add(obj2, new InclusiveByteRange(j2, parseLong));
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    if (!HttpHeaderValues.BYTES.equals(str2)) {
                        LOG.warn(str, new Object[]{str2});
                        break;
                    }
                } catch (Throwable e) {
                    try {
                        LOG.warn(str, new Object[]{str2});
                        LOG.ignore(e);
                    } catch (Throwable e2) {
                        LOG.warn(str, new Object[]{str2});
                        LOG.ignore(e2);
                    }
                }
            }
            obj = obj2;
        }
        return LazyList.getList(obj, true);
    }

    public long getFirst(long j) {
        long j2 = this.first;
        if (j2 >= 0) {
            return j2;
        }
        j -= this.last;
        if (j < 0) {
            j = 0;
        }
        return j;
    }

    public long getLast(long j) {
        if (this.first < 0) {
            return j - 1;
        }
        long j2 = this.last;
        if (j2 >= 0) {
            if (j2 < j) {
                return j2;
            }
        }
        return j - 1;
    }

    public long getSize(long j) {
        return (getLast(j) - getFirst(j)) + 1;
    }

    public String toHeaderRangeString(long j) {
        StringBuilder stringBuilder = new StringBuilder(40);
        stringBuilder.append(ContentRangeHeader.PREFIX);
        stringBuilder.append(getFirst(j));
        stringBuilder.append('-');
        stringBuilder.append(getLast(j));
        stringBuilder.append("/");
        stringBuilder.append(j);
        return stringBuilder.toString();
    }

    public static String to416HeaderRangeString(long j) {
        StringBuilder stringBuilder = new StringBuilder(40);
        stringBuilder.append("bytes */");
        stringBuilder.append(j);
        return stringBuilder.toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(60);
        stringBuilder.append(Long.toString(this.first));
        stringBuilder.append(":");
        stringBuilder.append(Long.toString(this.last));
        return stringBuilder.toString();
    }
}
