package org.dom4j.swing;

import java.io.PrintStream;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;
import org.dom4j.AbstractC20447s;

/* renamed from: org.dom4j.swing.d */
/* loaded from: classes.dex */
public class C20453d extends AbstractTableModel {

    /* renamed from: a */
    private XMLTableDefinition f63000a;

    /* renamed from: b */
    private Object f63001b;

    /* renamed from: c */
    private List<AbstractC20441m> f63002c;

    public C20453d(AbstractC20395i iVar, Object obj) {
        this(XMLTableDefinition.load(iVar), obj);
    }

    public C20453d(AbstractC20392f fVar, Object obj) {
        this(XMLTableDefinition.load(fVar), obj);
    }

    public C20453d(XMLTableDefinition xMLTableDefinition, Object obj) {
        this.f63000a = xMLTableDefinition;
        this.f63001b = obj;
    }

    /* renamed from: a */
    public Object m6127a(int i) {
        return m6128a().get(i);
    }

    /* renamed from: a */
    public List<AbstractC20441m> m6128a() {
        if (this.f63002c == null) {
            this.f63002c = this.f63000a.getRowXPath().selectNodes(this.f63001b);
        }
        return this.f63002c;
    }

    /* renamed from: b */
    public Class<?> m6121b(int i) {
        return this.f63000a.getColumnClass(i);
    }

    /* renamed from: b */
    public int m6122b() {
        return this.f63000a.getColumnCount();
    }

    /* renamed from: c */
    public String m6119c(int i) {
        AbstractC20447s columnNameXPath = this.f63000a.getColumnNameXPath(i);
        if (columnNameXPath == null) {
            return this.f63000a.getColumnName(i);
        }
        PrintStream printStream = System.out;
        printStream.println("Evaluating column xpath: " + columnNameXPath + " value: " + columnNameXPath.valueOf(this.f63001b));
        return columnNameXPath.valueOf(this.f63001b);
    }

    /* renamed from: a */
    public Object m6126a(int i, int i2) {
        try {
            return this.f63000a.getValueAt(m6127a(i), i2);
        } catch (Exception e) {
            m6125a(e);
            return null;
        }
    }

    /* renamed from: c */
    public int m6120c() {
        return m6128a().size();
    }

    /* renamed from: d */
    public XMLTableDefinition m6118d() {
        return this.f63000a;
    }

    /* renamed from: a */
    public void m6123a(XMLTableDefinition xMLTableDefinition) {
        this.f63000a = xMLTableDefinition;
    }

    /* renamed from: e */
    public Object m6117e() {
        return this.f63001b;
    }

    /* renamed from: a */
    public void m6124a(Object obj) {
        this.f63001b = obj;
        this.f63002c = null;
    }

    /* renamed from: a */
    protected void m6125a(Exception exc) {
        PrintStream printStream = System.out;
        printStream.println("Caught: " + exc);
    }
}
