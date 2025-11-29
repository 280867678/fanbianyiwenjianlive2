package org.dom4j;

import java.util.Map;

/* renamed from: org.dom4j.o */
/* loaded from: classes.dex */
public interface AbstractC20443o extends AbstractC20441m {
    String getTarget();

    @Override // org.dom4j.AbstractC20441m
    String getText();

    String getValue(String str);

    Map<String, String> getValues();

    boolean removeValue(String str);

    void setTarget(String str);

    void setValue(String str, String str2);

    void setValues(Map<String, String> map);
}
