package com.slzhibo.library.utils.litepal.parser;

import org.seamless.xhtml.XHTML.ATTR;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class LitePalContentHandler extends DefaultHandler {
    private LitePalAttr litePalAttr;

    public void characters(char[] cArr, int i, int i2) throws SAXException {
    }

    public void endDocument() throws SAXException {
    }

    public void endElement(String str, String str2, String str3) throws SAXException {
    }

    public void startDocument() throws SAXException {
        this.litePalAttr = LitePalAttr.getInstance();
        this.litePalAttr.getClassNames().clear();
    }

    public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
        str3 = "value";
        int i = 0;
        if ("dbname".equalsIgnoreCase(str2) != null) {
            while (i < attributes.getLength()) {
                if (str3.equalsIgnoreCase(attributes.getLocalName(i)) != null) {
                    this.litePalAttr.setDbName(attributes.getValue(i).trim());
                }
                i++;
            }
        } else if ("version".equalsIgnoreCase(str2) != null) {
            while (i < attributes.getLength()) {
                if (str3.equalsIgnoreCase(attributes.getLocalName(i)) != null) {
                    this.litePalAttr.setVersion(Integer.parseInt(attributes.getValue(i).trim()));
                }
                i++;
            }
        } else if ("mapping".equalsIgnoreCase(str2) != null) {
            while (i < attributes.getLength()) {
                if (ATTR.CLASS.equalsIgnoreCase(attributes.getLocalName(i)) != null) {
                    this.litePalAttr.addClassName(attributes.getValue(i).trim());
                }
                i++;
            }
        } else if ("cases".equalsIgnoreCase(str2) != null) {
            while (i < attributes.getLength()) {
                if (str3.equalsIgnoreCase(attributes.getLocalName(i)) != null) {
                    this.litePalAttr.setCases(attributes.getValue(i).trim());
                }
                i++;
            }
        } else if ("storage".equalsIgnoreCase(str2) != null) {
            while (i < attributes.getLength()) {
                if (str3.equalsIgnoreCase(attributes.getLocalName(i)) != null) {
                    this.litePalAttr.setStorage(attributes.getValue(i).trim());
                }
                i++;
            }
        }
    }
}
