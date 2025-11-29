package org.fourthline.cling.model.message.header;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class CallbackHeader extends UpnpHeader<List<URL>> {
    private static final Logger log = Logger.getLogger(CallbackHeader.class.getName());

    public CallbackHeader() {
        setValue(new ArrayList());
    }

    public CallbackHeader(List<URL> list) {
        this();
        ((List) getValue()).addAll(list);
    }

    public CallbackHeader(URL url) {
        this();
        ((List) getValue()).add(url);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setString(java.lang.String r11) throws org.fourthline.cling.model.message.header.InvalidHeaderException {
        /*
        r10 = this;
        r0 = r11.length();
        if (r0 != 0) goto L_0x0007;
    L_0x0006:
        return;
    L_0x0007:
        r0 = "<";
        r1 = r11.contains(r0);
        if (r1 == 0) goto L_0x009b;
    L_0x000f:
        r1 = ">";
        r2 = r11.contains(r1);
        if (r2 == 0) goto L_0x009b;
    L_0x0017:
        r2 = "";
        r11 = r11.replaceAll(r0, r2);
        r0 = r11.split(r1);
        r1 = new java.util.ArrayList;	 Catch:{ MalformedURLException -> 0x007b }
        r1.<init>();	 Catch:{ MalformedURLException -> 0x007b }
        r2 = r0.length;	 Catch:{ MalformedURLException -> 0x007b }
        r3 = 0;
    L_0x0028:
        if (r3 >= r2) goto L_0x0077;
    L_0x002a:
        r4 = r0[r3];	 Catch:{ MalformedURLException -> 0x007b }
        r4 = r4.trim();	 Catch:{ MalformedURLException -> 0x007b }
        r5 = "http://";
        r5 = r4.startsWith(r5);	 Catch:{ MalformedURLException -> 0x007b }
        if (r5 != 0) goto L_0x004f;
    L_0x0038:
        r5 = log;	 Catch:{ MalformedURLException -> 0x007b }
        r6 = new java.lang.StringBuilder;	 Catch:{ MalformedURLException -> 0x007b }
        r6.<init>();	 Catch:{ MalformedURLException -> 0x007b }
        r7 = "Discarding non-http callback URL: ";
        r6.append(r7);	 Catch:{ MalformedURLException -> 0x007b }
        r6.append(r4);	 Catch:{ MalformedURLException -> 0x007b }
        r4 = r6.toString();	 Catch:{ MalformedURLException -> 0x007b }
        r5.warning(r4);	 Catch:{ MalformedURLException -> 0x007b }
        goto L_0x0074;
    L_0x004f:
        r5 = new java.net.URL;	 Catch:{ MalformedURLException -> 0x007b }
        r5.<init>(r4);	 Catch:{ MalformedURLException -> 0x007b }
        r5.toURI();	 Catch:{ URISyntaxException -> 0x005b }
        r1.add(r5);	 Catch:{ MalformedURLException -> 0x007b }
        goto L_0x0074;
    L_0x005b:
        r4 = move-exception;
        r6 = log;	 Catch:{ MalformedURLException -> 0x007b }
        r7 = java.util.logging.Level.WARNING;	 Catch:{ MalformedURLException -> 0x007b }
        r8 = new java.lang.StringBuilder;	 Catch:{ MalformedURLException -> 0x007b }
        r8.<init>();	 Catch:{ MalformedURLException -> 0x007b }
        r9 = "Discarding callback URL, not a valid URI on this platform: ";
        r8.append(r9);	 Catch:{ MalformedURLException -> 0x007b }
        r8.append(r5);	 Catch:{ MalformedURLException -> 0x007b }
        r5 = r8.toString();	 Catch:{ MalformedURLException -> 0x007b }
        r6.log(r7, r5, r4);	 Catch:{ MalformedURLException -> 0x007b }
    L_0x0074:
        r3 = r3 + 1;
        goto L_0x0028;
    L_0x0077:
        r10.setValue(r1);	 Catch:{ MalformedURLException -> 0x007b }
        return;
    L_0x007b:
        r0 = move-exception;
        r1 = new org.fourthline.cling.model.message.header.InvalidHeaderException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Can't parse callback URLs from '";
        r2.append(r3);
        r2.append(r11);
        r11 = "': ";
        r2.append(r11);
        r2.append(r0);
        r11 = r2.toString();
        r1.<init>(r11);
        throw r1;
    L_0x009b:
        r0 = new org.fourthline.cling.model.message.header.InvalidHeaderException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "URLs not in brackets: ";
        r1.append(r2);
        r1.append(r11);
        r11 = r1.toString();
        r0.<init>(r11);
        goto L_0x00b3;
    L_0x00b2:
        throw r0;
    L_0x00b3:
        goto L_0x00b2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.message.header.CallbackHeader.setString(java.lang.String):void");
    }

    public String getString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (URL url : (List) getValue()) {
            stringBuilder.append("<");
            stringBuilder.append(url.toString());
            stringBuilder.append(">");
        }
        return stringBuilder.toString();
    }
}
