package org.dom4j.tree;

import java.util.Iterator;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;
import org.dom4j.QName;

/* renamed from: org.dom4j.tree.d */
/* loaded from: classes.dex */
public class C20457d extends AbstractC20458e<AbstractC20441m> {

    /* renamed from: b */
    private QName f63010b;

    public C20457d(Iterator<AbstractC20441m> it2, QName qName) {
        super(it2);
        this.f63010b = qName;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo6103a(AbstractC20441m mVar) {
        if (mVar instanceof AbstractC20395i) {
            return this.f63010b.equals(((AbstractC20395i) mVar).getQName());
        }
        return false;
    }
}
