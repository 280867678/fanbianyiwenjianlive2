package org.dom4j.swing;

import javax.swing.tree.DefaultTreeModel;
import org.dom4j.AbstractC20392f;

/* renamed from: org.dom4j.swing.b */
/* loaded from: classes.dex */
public class C20450b extends DefaultTreeModel {

    /* renamed from: a */
    protected AbstractC20392f f62996a;

    public C20450b(AbstractC20392f fVar) {
        super(new C20448a(fVar));
        this.f62996a = fVar;
    }

    /* renamed from: a */
    public AbstractC20392f m6139a() {
        return this.f62996a;
    }

    /* renamed from: a */
    public void m6138a(AbstractC20392f fVar) {
        this.f62996a = fVar;
        setRoot(new C20448a(fVar));
    }
}
