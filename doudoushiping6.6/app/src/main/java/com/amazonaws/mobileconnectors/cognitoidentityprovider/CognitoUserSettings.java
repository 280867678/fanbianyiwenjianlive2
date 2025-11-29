package com.amazonaws.mobileconnectors.cognitoidentityprovider;

import com.amazonaws.services.cognitoidentityprovider.model.MFAOptionType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class CognitoUserSettings {

    /* renamed from: a */
    private Map<String, String> f7200a;

    public CognitoUserSettings() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CognitoUserSettings(List<MFAOptionType> list) {
        this.f7200a = new HashMap();
        if (list != null) {
            for (MFAOptionType mFAOptionType : list) {
                this.f7200a.put(mFAOptionType.getAttributeName().toString(), mFAOptionType.getDeliveryMedium().toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public List<MFAOptionType> m65116a() {
        ArrayList arrayList = new ArrayList();
        Map<String, String> map = this.f7200a;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                MFAOptionType mFAOptionType = new MFAOptionType();
                mFAOptionType.setAttributeName(entry.getKey());
                mFAOptionType.setDeliveryMedium(entry.getValue());
                arrayList.add(mFAOptionType);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public Map<String, String> m65114b() {
        return this.f7200a;
    }

    /* renamed from: a */
    public void m65115a(String str, String str2) {
        this.f7200a.put(str, str2);
    }
}
