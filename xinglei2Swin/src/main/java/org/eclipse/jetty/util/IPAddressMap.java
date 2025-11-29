package org.eclipse.jetty.util;

import java.util.BitSet;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.StringTokenizer;
import org.apache.commons.cli.HelpFormatter;

public class IPAddressMap<TYPE> extends HashMap<String, TYPE> {
    private final HashMap<String, IPAddrPattern> _patterns = new HashMap();

    private static class IPAddrPattern {
        private final OctetPattern[] _octets = new OctetPattern[4];

        public IPAddrPattern(String str) throws IllegalArgumentException {
            String str2 = "Invalid IP address pattern: ";
            if (str == null || str.trim().length() == 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(str);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            try {
                StringTokenizer stringTokenizer = new StringTokenizer(str, ".");
                for (int i = 0; i < 4; i++) {
                    String str3 = "0-255";
                    String trim = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken().trim() : str3;
                    int length = trim.length();
                    if (length == 0) {
                        if (stringTokenizer.hasMoreTokens()) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(str2);
                            stringBuilder.append(str);
                            throw new IllegalArgumentException(stringBuilder.toString());
                        }
                    }
                    OctetPattern[] octetPatternArr = this._octets;
                    if (length == 0) {
                        trim = str3;
                    }
                    octetPatternArr[i] = new OctetPattern(trim);
                }
            } catch (Throwable e) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str2);
                stringBuilder2.append(str);
                throw new IllegalArgumentException(stringBuilder2.toString(), e);
            }
        }

        public boolean match(String str) throws IllegalArgumentException {
            String str2 = "Invalid IP address: ";
            if (str == null || str.trim().length() == 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(str);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            try {
                StringTokenizer stringTokenizer = new StringTokenizer(str, ".");
                int i = 0;
                boolean z = true;
                while (i < 4) {
                    if (stringTokenizer.hasMoreTokens()) {
                        z &= this._octets[i].match(stringTokenizer.nextToken());
                        if (!z) {
                            break;
                        }
                        i++;
                    } else {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str2);
                        stringBuilder.append(str);
                        throw new IllegalArgumentException(stringBuilder.toString());
                    }
                }
                return z;
            } catch (Throwable e) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str2);
                stringBuilder2.append(str);
                throw new IllegalArgumentException(stringBuilder2.toString(), e);
            }
        }
    }

    private static class OctetPattern extends BitSet {
        private final BitSet _mask = new BitSet(256);

        public OctetPattern(String str) throws IllegalArgumentException {
            String str2 = "Invalid octet spec: ";
            if (str != null) {
                try {
                    String trim = str.trim();
                    if (trim.length() == 0) {
                        this._mask.set(0, 255);
                        return;
                    }
                    StringTokenizer stringTokenizer = new StringTokenizer(trim, ",");
                    while (stringTokenizer.hasMoreTokens()) {
                        trim = stringTokenizer.nextToken().trim();
                        if (trim.length() > 0) {
                            if (trim.indexOf(45) < 0) {
                                this._mask.set(Integer.valueOf(trim).intValue());
                            } else {
                                String[] split = trim.split(HelpFormatter.DEFAULT_OPT_PREFIX, -2);
                                StringBuilder stringBuilder;
                                if (split.length == 2) {
                                    int parseInt = split[0].length() > 0 ? Integer.parseInt(split[0]) : 0;
                                    int parseInt2 = split[1].length() > 0 ? Integer.parseInt(split[1]) : 255;
                                    if (parseInt <= parseInt2) {
                                        this._mask.set(parseInt, parseInt2 + 1);
                                    } else {
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append(str2);
                                        stringBuilder.append(str);
                                        throw new IllegalArgumentException(stringBuilder.toString());
                                    }
                                }
                                stringBuilder = new StringBuilder();
                                stringBuilder.append(str2);
                                stringBuilder.append(str);
                                throw new IllegalArgumentException(stringBuilder.toString());
                            }
                        }
                    }
                } catch (Throwable e) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str2);
                    stringBuilder2.append(str);
                    throw new IllegalArgumentException(stringBuilder2.toString(), e);
                }
            }
        }

        public boolean match(java.lang.String r4) throws java.lang.IllegalArgumentException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r3 = this;
            r0 = "Invalid octet: ";
            if (r4 == 0) goto L_0x002c;
        L_0x0004:
            r1 = r4.trim();
            r1 = r1.length();
            if (r1 == 0) goto L_0x002c;
        L_0x000e:
            r1 = java.lang.Integer.parseInt(r4);	 Catch:{ NumberFormatException -> 0x0017 }
            r4 = r3.match(r1);	 Catch:{ NumberFormatException -> 0x0017 }
            return r4;
        L_0x0017:
            r1 = new java.lang.IllegalArgumentException;
            r2 = new java.lang.StringBuilder;
            r2.<init>();
            r2.append(r0);
            r2.append(r4);
            r4 = r2.toString();
            r1.<init>(r4);
            throw r1;
        L_0x002c:
            r1 = new java.lang.IllegalArgumentException;
            r2 = new java.lang.StringBuilder;
            r2.<init>();
            r2.append(r0);
            r2.append(r4);
            r4 = r2.toString();
            r1.<init>(r4);
            throw r1;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.IPAddressMap.OctetPattern.match(java.lang.String):boolean");
        }

        public boolean match(int i) throws IllegalArgumentException {
            if (i >= 0 && i <= 255) {
                return this._mask.get(i);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid octet: ");
            stringBuilder.append(i);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    public IPAddressMap() {
        super(11);
    }

    public IPAddressMap(int i) {
        super(i);
    }

    public TYPE put(String str, TYPE type) throws IllegalArgumentException {
        if (str == null || str.trim().length() == 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid IP address pattern: ");
            stringBuilder.append(str);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        str = str.trim();
        if (this._patterns.get(str) == null) {
            this._patterns.put(str, new IPAddrPattern(str));
        }
        return super.put(str, type);
    }

    public TYPE get(Object obj) {
        return super.get(obj);
    }

    public TYPE match(String str) {
        str = getMatch(str);
        if (str == null) {
            return null;
        }
        return str.getValue();
    }

    public Entry<String, TYPE> getMatch(String str) {
        if (str != null) {
            for (Entry<String, TYPE> entry : super.entrySet()) {
                if (((IPAddrPattern) this._patterns.get(entry.getKey())).match(str)) {
                    return entry;
                }
            }
        }
        return null;
    }

    public Object getLazyMatches(String str) {
        if (str == null) {
            return LazyList.getList(super.entrySet());
        }
        Object obj = null;
        for (Entry entry : super.entrySet()) {
            if (((IPAddrPattern) this._patterns.get(entry.getKey())).match(str)) {
                obj = LazyList.add(obj, entry);
            }
        }
        return obj;
    }
}
