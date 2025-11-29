package com.slzhibo.library.utils.litepal.parser;

import android.content.res.AssetManager;
import com.slzhibo.library.utils.litepal.LitePalApplication;
import com.slzhibo.library.utils.litepal.exceptions.ParseConfigurationFileException;
import com.slzhibo.library.utils.litepal.util.Const.Config;
import java.io.IOException;
import java.io.InputStream;

public class LitePalParser {
    static final String ATTR_CLASS = "class";
    static final String ATTR_VALUE = "value";
    static final String NODE_CASES = "cases";
    static final String NODE_DB_NAME = "dbname";
    static final String NODE_LIST = "list";
    static final String NODE_MAPPING = "mapping";
    static final String NODE_STORAGE = "storage";
    static final String NODE_VERSION = "version";
    private static LitePalParser parser;

    public static LitePalConfig parseLitePalConfiguration() {
        if (parser == null) {
            parser = new LitePalParser();
        }
        return parser.usePullParse();
    }

    private void useSAXParser() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = javax.xml.parsers.SAXParserFactory.newInstance();	 Catch:{ NotFoundException -> 0x0039, SAXException -> 0x0031, ParserConfigurationException -> 0x0029, IOException -> 0x0021 }
        r0 = r0.newSAXParser();	 Catch:{ NotFoundException -> 0x0039, SAXException -> 0x0031, ParserConfigurationException -> 0x0029, IOException -> 0x0021 }
        r0 = r0.getXMLReader();	 Catch:{ NotFoundException -> 0x0039, SAXException -> 0x0031, ParserConfigurationException -> 0x0029, IOException -> 0x0021 }
        r1 = new com.slzhibo.library.utils.litepal.parser.LitePalContentHandler;	 Catch:{ NotFoundException -> 0x0039, SAXException -> 0x0031, ParserConfigurationException -> 0x0029, IOException -> 0x0021 }
        r1.<init>();	 Catch:{ NotFoundException -> 0x0039, SAXException -> 0x0031, ParserConfigurationException -> 0x0029, IOException -> 0x0021 }
        r0.setContentHandler(r1);	 Catch:{ NotFoundException -> 0x0039, SAXException -> 0x0031, ParserConfigurationException -> 0x0029, IOException -> 0x0021 }
        r1 = new org.xml.sax.InputSource;	 Catch:{ NotFoundException -> 0x0039, SAXException -> 0x0031, ParserConfigurationException -> 0x0029, IOException -> 0x0021 }
        r2 = r3.getConfigInputStream();	 Catch:{ NotFoundException -> 0x0039, SAXException -> 0x0031, ParserConfigurationException -> 0x0029, IOException -> 0x0021 }
        r1.<init>(r2);	 Catch:{ NotFoundException -> 0x0039, SAXException -> 0x0031, ParserConfigurationException -> 0x0029, IOException -> 0x0021 }
        r0.parse(r1);	 Catch:{ NotFoundException -> 0x0039, SAXException -> 0x0031, ParserConfigurationException -> 0x0029, IOException -> 0x0021 }
        return;
    L_0x0021:
        r0 = new com.slzhibo.library.utils.litepal.exceptions.ParseConfigurationFileException;
        r1 = "IO exception happened";
        r0.<init>(r1);
        throw r0;
    L_0x0029:
        r0 = new com.slzhibo.library.utils.litepal.exceptions.ParseConfigurationFileException;
        r1 = "parse configuration is failed";
        r0.<init>(r1);
        throw r0;
    L_0x0031:
        r0 = new com.slzhibo.library.utils.litepal.exceptions.ParseConfigurationFileException;
        r1 = "can not parse the litepal.xml, check if it's in correct format";
        r0.<init>(r1);
        throw r0;
    L_0x0039:
        r0 = new com.slzhibo.library.utils.litepal.exceptions.ParseConfigurationFileException;
        r1 = "litepal.xml file is missing. Please ensure it under assets folder.";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.litepal.parser.LitePalParser.useSAXParser():void");
    }

    private com.slzhibo.library.utils.litepal.parser.LitePalConfig usePullParse() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = new com.slzhibo.library.utils.litepal.parser.LitePalConfig;	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r0.<init>();	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r1 = org.xmlpull.v1.XmlPullParserFactory.newInstance();	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r1 = r1.newPullParser();	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r2 = r6.getConfigInputStream();	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r3 = "UTF-8";	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r1.setInput(r2, r3);	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r2 = r1.getEventType();	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
    L_0x001a:
        r3 = 1;	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        if (r2 == r3) goto L_0x0083;	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
    L_0x001d:
        r3 = r1.getName();	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r4 = 2;	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        if (r2 == r4) goto L_0x0025;	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
    L_0x0024:
        goto L_0x007e;	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
    L_0x0025:
        r2 = "dbname";	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r2 = r2.equals(r3);	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r4 = "value";
        r5 = "";
        if (r2 == 0) goto L_0x0039;
    L_0x0031:
        r2 = r1.getAttributeValue(r5, r4);	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r0.setDbName(r2);	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        goto L_0x007e;	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
    L_0x0039:
        r2 = "version";	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r2 = r2.equals(r3);	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        if (r2 == 0) goto L_0x004d;	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
    L_0x0041:
        r2 = r1.getAttributeValue(r5, r4);	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r2 = java.lang.Integer.parseInt(r2);	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r0.setVersion(r2);	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        goto L_0x007e;	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
    L_0x004d:
        r2 = "mapping";	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r2 = r2.equals(r3);	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        if (r2 == 0) goto L_0x005f;	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
    L_0x0055:
        r2 = "class";	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r2 = r1.getAttributeValue(r5, r2);	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r0.addClassName(r2);	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        goto L_0x007e;	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
    L_0x005f:
        r2 = "cases";	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r2 = r2.equals(r3);	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        if (r2 == 0) goto L_0x006f;	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
    L_0x0067:
        r2 = r1.getAttributeValue(r5, r4);	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r0.setCases(r2);	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        goto L_0x007e;	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
    L_0x006f:
        r2 = "storage";	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r2 = r2.equals(r3);	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        if (r2 == 0) goto L_0x007e;	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
    L_0x0077:
        r2 = r1.getAttributeValue(r5, r4);	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        r0.setStorage(r2);	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
    L_0x007e:
        r2 = r1.next();	 Catch:{ XmlPullParserException -> 0x008c, IOException -> 0x0084 }
        goto L_0x001a;
    L_0x0083:
        return r0;
    L_0x0084:
        r0 = new com.slzhibo.library.utils.litepal.exceptions.ParseConfigurationFileException;
        r1 = "IO exception happened";
        r0.<init>(r1);
        throw r0;
    L_0x008c:
        r0 = new com.slzhibo.library.utils.litepal.exceptions.ParseConfigurationFileException;
        r1 = "can not parse the litepal.xml, check if it's in correct format";
        r0.<init>(r1);
        goto L_0x0095;
    L_0x0094:
        throw r0;
    L_0x0095:
        goto L_0x0094;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.litepal.parser.LitePalParser.usePullParse():com.slzhibo.library.utils.litepal.parser.LitePalConfig");
    }

    private InputStream getConfigInputStream() throws IOException {
        AssetManager assets = LitePalApplication.getContext().getAssets();
        String[] list = assets.list("");
        if (list != null && list.length > 0) {
            for (String str : list) {
                if (Config.CONFIGURATION_FILE_NAME.equalsIgnoreCase(str)) {
                    return assets.open(str, 3);
                }
            }
        }
        throw new ParseConfigurationFileException(ParseConfigurationFileException.CAN_NOT_FIND_LITEPAL_FILE);
    }
}
