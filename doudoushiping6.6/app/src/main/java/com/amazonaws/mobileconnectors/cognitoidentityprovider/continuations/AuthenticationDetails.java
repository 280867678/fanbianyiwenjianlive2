package com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoServiceConstants;
import com.amazonaws.services.cognitoidentityprovider.model.AttributeType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class AuthenticationDetails {

    /* renamed from: a */
    private String f7213a;

    /* renamed from: b */
    private final String f7214b;

    /* renamed from: c */
    private String f7215c;

    /* renamed from: d */
    private List<AttributeType> f7216d;

    /* renamed from: e */
    private Map<String, String> f7217e;

    public AuthenticationDetails(String str, String str2, Map<String, String> map) {
        this.f7213a = CognitoServiceConstants.f7338i;
        this.f7214b = str;
        this.f7215c = str2;
        m65101b(map);
    }

    public AuthenticationDetails(String str, String str2, Map<String, String> map, Map<String, String> map2) {
        this.f7214b = str;
        this.f7215c = str2;
        if (map != null) {
            this.f7213a = CognitoServiceConstants.f7339j;
            this.f7217e = map;
            m65105a("USERNAME", str);
            m65099c("SRP_A");
            m65101b(map2);
            return;
        }
        this.f7213a = null;
    }

    public AuthenticationDetails(String str, Map<String, String> map, Map<String, String> map2) {
        this.f7214b = str;
        if (map != null) {
            this.f7213a = CognitoServiceConstants.f7339j;
            this.f7217e = map;
            m65101b(map2);
            return;
        }
        this.f7213a = null;
    }

    /* renamed from: a */
    public void m65106a(String str) {
        this.f7213a = str;
        if (CognitoServiceConstants.f7338i.equals(this.f7213a) || CognitoServiceConstants.f7343n.equals(this.f7213a)) {
            this.f7217e = null;
        } else if (CognitoServiceConstants.f7339j.equals(this.f7213a)) {
            this.f7215c = null;
        }
    }

    /* renamed from: b */
    public void m65102b(String str) {
        this.f7215c = str;
    }

    /* renamed from: a */
    public String m65107a() {
        return this.f7215c;
    }

    /* renamed from: b */
    public String m65103b() {
        return this.f7214b;
    }

    /* renamed from: c */
    public List<AttributeType> m65100c() {
        return this.f7216d;
    }

    /* renamed from: d */
    public String m65098d() {
        return this.f7213a;
    }

    /* renamed from: e */
    public Map<String, String> m65097e() {
        return this.f7217e;
    }

    /* renamed from: c */
    public void m65099c(String str) {
        if (CognitoServiceConstants.f7338i.equals(this.f7213a) || CognitoServiceConstants.f7343n.equals(this.f7213a)) {
            throw new CognitoParameterInvalidException(String.format("Cannot set custom challenge when the authentication type is %s.", this.f7213a));
        }
        this.f7213a = CognitoServiceConstants.f7339j;
        m65105a(CognitoServiceConstants.f7350u, str);
    }

    /* renamed from: f */
    public String m65096f() {
        return this.f7217e.get(CognitoServiceConstants.f7350u);
    }

    /* renamed from: b */
    private void m65101b(Map<String, String> map) {
        if (map != null) {
            this.f7216d = new ArrayList();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                AttributeType attributeType = new AttributeType();
                attributeType.setName(entry.getKey());
                attributeType.setValue(entry.getValue());
                this.f7216d.add(attributeType);
            }
            return;
        }
        this.f7216d = null;
    }

    /* renamed from: a */
    public void m65104a(Map<String, String> map) {
        this.f7217e = map;
    }

    /* renamed from: a */
    public void m65105a(String str, String str2) {
        if (str != null) {
            if (this.f7217e == null) {
                this.f7217e = new HashMap();
            }
            this.f7217e.put(str, str2);
            return;
        }
        throw new CognitoParameterInvalidException("A null key was used to add a new authentications parameter.");
    }
}
