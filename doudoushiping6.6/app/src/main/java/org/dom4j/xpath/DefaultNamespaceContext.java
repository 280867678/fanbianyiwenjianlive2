package org.dom4j.xpath;

import java.io.Serializable;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;
import org.dom4j.Namespace;
import org.jaxen.NamespaceContext;

/* loaded from: classes.dex */
public class DefaultNamespaceContext implements Serializable, NamespaceContext {
    private final AbstractC20395i element;

    public DefaultNamespaceContext(AbstractC20395i iVar) {
        this.element = iVar;
    }

    public static DefaultNamespaceContext create(Object obj) {
        AbstractC20395i iVar;
        if (obj instanceof AbstractC20395i) {
            iVar = (AbstractC20395i) obj;
        } else if (obj instanceof AbstractC20392f) {
            iVar = ((AbstractC20392f) obj).getRootElement();
        } else {
            iVar = obj instanceof AbstractC20441m ? ((AbstractC20441m) obj).getParent() : null;
        }
        if (iVar != null) {
            return new DefaultNamespaceContext(iVar);
        }
        return null;
    }

    public String translateNamespacePrefixToUri(String str) {
        Namespace namespaceForPrefix;
        if (str == null || str.length() <= 0 || (namespaceForPrefix = this.element.getNamespaceForPrefix(str)) == null) {
            return null;
        }
        return namespaceForPrefix.getURI();
    }
}
