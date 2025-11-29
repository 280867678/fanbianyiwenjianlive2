package org.fourthline.cling.transport.impl;

import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.enterprise.inject.Alternative;
import kotlin.text.Typography;
import org.fourthline.cling.model.XMLUtil;
import org.fourthline.cling.transport.spi.GENAEventProcessor;
import org.seamless.xml.XmlPullParserUtils;

@Alternative
public class RecoveringGENAEventProcessorImpl extends PullGENAEventProcessorImpl {
    private static Logger log = Logger.getLogger(GENAEventProcessor.class.getName());

    public void readBody(org.fourthline.cling.model.message.gena.IncomingEventRequestMessage r1) throws org.fourthline.cling.model.UnsupportedDataException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.fourthline.cling.transport.impl.RecoveringGENAEventProcessorImpl.readBody(org.fourthline.cling.model.message.gena.IncomingEventRequestMessage):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        super.readBody(r5);
        goto L_0x004d;
    L_0x0004:
        r0 = move-exception;
        r1 = r5.isBodyNonEmptyString();
        if (r1 == 0) goto L_0x004f;
        r1 = log;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Trying to recover from invalid GENA XML event: ";
        r2.append(r3);
        r2.append(r0);
        r2 = r2.toString();
        r1.warning(r2);
        r1 = r5.getStateVariableValues();
        r1.clear();
        r1 = r4.getMessageBody(r5);
        r1 = org.seamless.xml.XmlPullParserUtils.fixXMLEntities(r1);
        r1 = r4.fixXMLEncodedLastChange(r1);
        r5.setBody(r1);
        super.readBody(r5);
        goto L_0x004d;
        r5 = r5.getStateVariableValues();
        r5 = r5.isEmpty();
        if (r5 != 0) goto L_0x004e;
        r5 = log;
        r0 = "Partial read of GENA event properties (probably due to truncated XML)";
        r5.warning(r0);
        return;
        throw r0;
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.transport.impl.RecoveringGENAEventProcessorImpl.readBody(org.fourthline.cling.model.message.gena.IncomingEventRequestMessage):void");
    }

    protected String fixXMLEncodedLastChange(String str) {
        Matcher matcher = Pattern.compile("<LastChange>(.*)</LastChange>", 32).matcher(str);
        if (matcher.find() && matcher.groupCount() == 1) {
            String group = matcher.group(1);
            if (XmlPullParserUtils.isNullOrEmpty(group)) {
                return str;
            }
            group = group.trim();
            String encodeText = group.charAt(0) == Typography.less ? XMLUtil.encodeText(group) : group;
            if (encodeText.equals(group)) {
                return str;
            }
            str = new StringBuilder();
            str.append("<?xml version=\"1.0\" encoding=\"utf-8\"?><e:propertyset xmlns:e=\"urn:schemas-upnp-org:event-1-0\"><e:property><LastChange>");
            str.append(encodeText);
            str.append("</LastChange>");
            str.append("</e:property>");
            str.append("</e:propertyset>");
            str = str.toString();
        }
        return str;
    }
}
