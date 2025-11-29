package org.dom4j.swing;

import java.io.PrintStream;
import java.io.Serializable;
import org.dom4j.AbstractC20441m;
import org.dom4j.AbstractC20447s;
import org.dom4j.C20393g;

/* loaded from: classes.dex */
public class XMLTableColumnDefinition implements Serializable {
    public static final int NODE_TYPE = 3;
    public static final int NUMBER_TYPE = 2;
    public static final int OBJECT_TYPE = 0;
    public static final int STRING_TYPE = 1;
    private AbstractC20447s columnNameXPath;
    private String name;
    private int type;
    private AbstractC20447s xpath;

    public XMLTableColumnDefinition() {
    }

    public XMLTableColumnDefinition(String str, String str2, int i) {
        this.name = str;
        this.type = i;
        this.xpath = createXPath(str2);
    }

    public XMLTableColumnDefinition(String str, AbstractC20447s sVar, int i) {
        this.name = str;
        this.xpath = sVar;
        this.type = i;
    }

    public XMLTableColumnDefinition(AbstractC20447s sVar, AbstractC20447s sVar2, int i) {
        this.xpath = sVar2;
        this.columnNameXPath = sVar;
        this.type = i;
    }

    public static int parseType(String str) {
        if (str == null || str.length() <= 0) {
            return 0;
        }
        if (str.equals("string")) {
            return 1;
        }
        if (str.equals("number")) {
            return 2;
        }
        return str.equals("node") ? 3 : 0;
    }

    public Class<?> getColumnClass() {
        int i = this.type;
        if (i == 1) {
            return String.class;
        }
        if (i == 2) {
            return Number.class;
        }
        if (i != 3) {
            return Object.class;
        }
        return AbstractC20441m.class;
    }

    public Object getValue(Object obj) {
        int i = this.type;
        if (i == 1) {
            return this.xpath.valueOf(obj);
        }
        if (i == 2) {
            return this.xpath.numberValueOf(obj);
        }
        if (i != 3) {
            return this.xpath.evaluate(obj);
        }
        return this.xpath.selectSingleNode(obj);
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public AbstractC20447s getXPath() {
        return this.xpath;
    }

    public void setXPath(AbstractC20447s sVar) {
        this.xpath = sVar;
    }

    public AbstractC20447s getColumnNameXPath() {
        return this.columnNameXPath;
    }

    public void setColumnNameXPath(AbstractC20447s sVar) {
        this.columnNameXPath = sVar;
    }

    protected AbstractC20447s createXPath(String str) {
        return C20393g.m6654f(str);
    }

    protected void handleException(Exception exc) {
        PrintStream printStream = System.out;
        printStream.println("Caught: " + exc);
    }
}
