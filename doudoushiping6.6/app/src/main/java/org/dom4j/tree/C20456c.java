package org.dom4j.tree;

import java.util.Iterator;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;

/* renamed from: org.dom4j.tree.c */
/* loaded from: classes.dex */
public class C20456c extends AbstractC20458e<AbstractC20441m> {

    /* renamed from: b */
    private String f63009b;

    public C20456c(Iterator<AbstractC20441m> it2, String str) {
        super(it2);
        this.f63009b = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo6103a(AbstractC20441m mVar) {
        if (mVar instanceof AbstractC20395i) {
            return this.f63009b.equals(((AbstractC20395i) mVar).getName());
        }
        return false;
    }
}
