package org.dom4j.util;

import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20395i;
import org.dom4j.QName;

/* renamed from: org.dom4j.util.a */
/* loaded from: classes.dex */
public class C20463a {
    protected C20463a() {
    }

    /* renamed from: a */
    public static boolean m6064a(AbstractC20395i iVar, String str) {
        return m6065a(iVar.attribute(str));
    }

    /* renamed from: a */
    public static boolean m6063a(AbstractC20395i iVar, QName qName) {
        return m6065a(iVar.attribute(qName));
    }

    /* renamed from: a */
    protected static boolean m6065a(AbstractC20362a aVar) {
        Object data;
        if (aVar == null || (data = aVar.getData()) == null) {
            return false;
        }
        if (data instanceof Boolean) {
            return ((Boolean) data).booleanValue();
        }
        return "true".equalsIgnoreCase(data.toString());
    }
}
