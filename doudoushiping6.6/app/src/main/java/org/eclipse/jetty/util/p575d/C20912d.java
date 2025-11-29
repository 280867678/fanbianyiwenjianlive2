package org.eclipse.jetty.util.p575d;

import javax.xml.parsers.DocumentBuilderFactory;

/* renamed from: org.eclipse.jetty.util.d.d */
/* loaded from: classes.dex */
public class C20912d extends AbstractC20910b {
    @Override // org.eclipse.jetty.util.p575d.AbstractC20910b
    /* renamed from: a */
    public void mo3375a(ClassLoader classLoader) {
        try {
            DocumentBuilderFactory.newInstance().newDocumentBuilder();
        } catch (Exception e) {
            f65120a.mo3407a(e);
        }
    }
}
