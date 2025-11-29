package com.amazonaws.mobileconnectors.cognitoidentityprovider;

import com.amazonaws.services.cognitoidentityprovider.model.AttributeType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class CognitoUserAttributes {

    /* renamed from: a */
    private Map<String, String> f7166a;

    public CognitoUserAttributes() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CognitoUserAttributes(List<AttributeType> list) {
        this.f7166a = new HashMap();
        if (list != null) {
            for (AttributeType attributeType : list) {
                this.f7166a.put(attributeType.getName(), attributeType.getValue());
            }
        }
    }

    /* renamed from: a */
    public void m65144a(String str, String str2) {
        this.f7166a.put(str, str2);
    }

    /* renamed from: a */
    public Map<String, String> m65145a() {
        return this.f7166a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public List<AttributeType> m65143b() {
        ArrayList arrayList = new ArrayList();
        Map<String, String> map = this.f7166a;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                AttributeType attributeType = new AttributeType();
                attributeType.setName(entry.getKey());
                attributeType.setValue(entry.getValue());
                arrayList.add(attributeType);
            }
        }
        return arrayList;
    }
}
