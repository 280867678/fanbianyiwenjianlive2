package org.dom4j.util;

import java.util.Comparator;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20368b;
import org.dom4j.AbstractC20382c;
import org.dom4j.AbstractC20384d;
import org.dom4j.AbstractC20391e;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20394h;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20440l;
import org.dom4j.AbstractC20441m;
import org.dom4j.AbstractC20443o;
import org.dom4j.AbstractC20444p;
import org.dom4j.Namespace;
import org.dom4j.QName;

/* renamed from: org.dom4j.util.b */
/* loaded from: classes.dex */
public class C20464b implements Comparator<AbstractC20441m> {
    /* renamed from: a */
    public int compare(AbstractC20441m mVar, AbstractC20441m mVar2) {
        short nodeType = mVar.getNodeType();
        int nodeType2 = nodeType - mVar2.getNodeType();
        if (nodeType2 != 0) {
            return nodeType2;
        }
        switch (nodeType) {
            case 1:
                return m6054a((AbstractC20395i) mVar, (AbstractC20395i) mVar2);
            case 2:
                return m6059a((AbstractC20362a) mVar, (AbstractC20362a) mVar2);
            case 3:
                return m6057a((AbstractC20384d) ((AbstractC20444p) mVar), (AbstractC20384d) ((AbstractC20444p) mVar2));
            case 4:
                return m6057a((AbstractC20384d) ((AbstractC20382c) mVar), (AbstractC20384d) ((AbstractC20382c) mVar2));
            case 5:
                return m6053a((AbstractC20440l) mVar, (AbstractC20440l) mVar2);
            case 6:
            case 11:
            case 12:
            default:
                throw new RuntimeException("Invalid node types. node1: " + mVar + " and node2: " + mVar2);
            case 7:
                return m6051a((AbstractC20443o) mVar, (AbstractC20443o) mVar2);
            case 8:
                return m6057a((AbstractC20384d) ((AbstractC20391e) mVar), (AbstractC20384d) ((AbstractC20391e) mVar2));
            case 9:
                return m6056a((AbstractC20392f) mVar, (AbstractC20392f) mVar2);
            case 10:
                return m6055a((AbstractC20394h) mVar, (AbstractC20394h) mVar2);
            case 13:
                return m6061a((Namespace) mVar, (Namespace) mVar2);
        }
    }

    /* renamed from: a */
    public int m6056a(AbstractC20392f fVar, AbstractC20392f fVar2) {
        int a = m6055a(fVar.getDocType(), fVar2.getDocType());
        return a == 0 ? m6058a((AbstractC20368b) fVar, (AbstractC20368b) fVar2) : a;
    }

    /* renamed from: a */
    public int m6054a(AbstractC20395i iVar, AbstractC20395i iVar2) {
        int a = m6060a(iVar.getQName(), iVar2.getQName());
        if (a != 0) {
            return a;
        }
        int attributeCount = iVar.attributeCount();
        int attributeCount2 = attributeCount - iVar2.attributeCount();
        if (attributeCount2 != 0) {
            return attributeCount2;
        }
        for (int i = 0; i < attributeCount; i++) {
            AbstractC20362a attribute = iVar.attribute(i);
            int a2 = m6059a(attribute, iVar2.attribute(attribute.getQName()));
            if (a2 != 0) {
                return a2;
            }
        }
        return m6058a((AbstractC20368b) iVar, (AbstractC20368b) iVar2);
    }

    /* renamed from: a */
    public int m6059a(AbstractC20362a aVar, AbstractC20362a aVar2) {
        int a = m6060a(aVar.getQName(), aVar2.getQName());
        return a == 0 ? m6062a(aVar.getValue(), aVar2.getValue()) : a;
    }

    /* renamed from: a */
    public int m6060a(QName qName, QName qName2) {
        int a = m6062a(qName.getNamespaceURI(), qName2.getNamespaceURI());
        return a == 0 ? m6062a(qName.getQualifiedName(), qName2.getQualifiedName()) : a;
    }

    /* renamed from: a */
    public int m6061a(Namespace namespace, Namespace namespace2) {
        int a = m6062a(namespace.getURI(), namespace2.getURI());
        return a == 0 ? m6062a(namespace.getPrefix(), namespace2.getPrefix()) : a;
    }

    /* renamed from: a */
    public int m6057a(AbstractC20384d dVar, AbstractC20384d dVar2) {
        return m6062a(dVar.getText(), dVar2.getText());
    }

    /* renamed from: a */
    public int m6055a(AbstractC20394h hVar, AbstractC20394h hVar2) {
        if (hVar == hVar2) {
            return 0;
        }
        if (hVar == null) {
            return -1;
        }
        if (hVar2 == null) {
            return 1;
        }
        int a = m6062a(hVar.getPublicID(), hVar2.getPublicID());
        if (a != 0) {
            return a;
        }
        int a2 = m6062a(hVar.getSystemID(), hVar2.getSystemID());
        return a2 == 0 ? m6062a(hVar.getName(), hVar2.getName()) : a2;
    }

    /* renamed from: a */
    public int m6053a(AbstractC20440l lVar, AbstractC20440l lVar2) {
        int a = m6062a(lVar.getName(), lVar2.getName());
        return a == 0 ? m6062a(lVar.getText(), lVar2.getText()) : a;
    }

    /* renamed from: a */
    public int m6051a(AbstractC20443o oVar, AbstractC20443o oVar2) {
        int a = m6062a(oVar.getTarget(), oVar2.getTarget());
        return a == 0 ? m6062a(oVar.getText(), oVar2.getText()) : a;
    }

    /* renamed from: a */
    public int m6058a(AbstractC20368b bVar, AbstractC20368b bVar2) {
        int nodeCount = bVar.nodeCount();
        int nodeCount2 = nodeCount - bVar2.nodeCount();
        if (nodeCount2 == 0) {
            for (int i = 0; i < nodeCount; i++) {
                nodeCount2 = compare(bVar.node(i), bVar2.node(i));
                if (nodeCount2 != 0) {
                    break;
                }
            }
        }
        return nodeCount2;
    }

    /* renamed from: a */
    public int m6062a(String str, String str2) {
        if (str == str2) {
            return 0;
        }
        if (str == null) {
            return -1;
        }
        if (str2 == null) {
            return 1;
        }
        return str.compareTo(str2);
    }
}
